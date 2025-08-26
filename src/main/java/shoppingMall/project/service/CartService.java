package shoppingMall.project.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.thymeleaf.util.StringUtils;
import shoppingMall.project.constant.OrderStatus;
import shoppingMall.project.domain.CartDetailDto;
import shoppingMall.project.domain.CartOrderDto;
import shoppingMall.project.domain.CartOrderOr;
import shoppingMall.project.domain.OrderDto;
import shoppingMall.project.entity.*;
import shoppingMall.project.repository.*;


import java.util.ArrayList;
import java.util.List;

@Service
public class CartService {
    @Autowired
    CartRepository cartRepository;
    @Autowired
    CartItemRepository cartItemRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    ItemRepository itemRepository;
    @Autowired
    OrderService orderService;
    @Autowired
    OrderRepository orderRepository;
    @Autowired
    ItemAtrRepository itemAtrRepository;


    //상품 장바구니에 추가 - 옵션이 하나라도 다르면 같은 주문으로 생각안함
    public void addCartItem(CartOrderDto dto, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(EntityNotFoundException::new);
        Cart cart =  cartRepository.findByUserId(user.getId());
        if (cart == null) {
            cartRepository.save(Cart.createCart(user));
            cart = cartRepository.findByUserId(user.getId());
        }
        Item item = itemRepository.findById(dto.getItemId()).orElseThrow(EntityNotFoundException::new);
        for(CartOrderDto dto1 : dto.getOpt_list()){
            ItemAtr atr = itemAtrRepository.findById(dto1.getItemId()).orElseThrow(EntityNotFoundException::new);
            CartItem cartItem = CartItem.createCartItem(item, dto1.getCount(), cart,atr);
            System.out.println("카트상품저장:"+cartItem.toString());
            cartItemRepository.save(cartItem);
        };

    }



    //장바구니 상품 리스트
    public List<CartDetailDto> cartItemList(String username) {
        List<CartDetailDto> cartDetailDtos = new ArrayList<>();
        User user = userRepository.findByUsername(username).orElseThrow(EntityNotFoundException::new);
        Cart cart = cartRepository.findByUserId(user.getId());
        if (cart == null) { //상품을 한 번도 주문한 적없으면 빈화면 출력
            return cartDetailDtos;
        }
        cartDetailDtos = cartItemRepository.findCartDetailDtoList(cart.getId());
        return cartDetailDtos;
      }

    //장바구니에 있는 상품 수량 변경
    public void updateCartItemCount(Long cartItemId, int count) {
        CartItem cartItem = cartItemRepository.findById(cartItemId).orElseThrow(EntityNotFoundException::new);
        cartItem.updateCount(cartItem.getCount(),count);
        cartItemRepository.save(cartItem);
    }

    //상품 삭제 -> 체크박스 사용안하고 단품으로 삭제
       public void deleteCartItem(Long cartItemId) {

        CartItem cartItem = cartItemRepository.findById(cartItemId).orElseThrow(EntityNotFoundException::new);
        cartItemRepository.delete(cartItem);
    }
//뷰 에서 체크박스로 선택한 상품들 모두 삭제
    public void deleteCartItemList(CartOrderOr or) {
        System.out.println("리스트 삭제");
        for (CartOrderOr o :or.getCartOrderOrList()){
            Long cartItemId = o.getCartItemId();
            CartItem cartItem = cartItemRepository.findById(cartItemId).orElseThrow(EntityNotFoundException::new);
            cartItemRepository.delete(cartItem);
        }
    }


    @Transactional(readOnly = true)
    public boolean checkVail(Long cartItemId, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(EntityNotFoundException::new);
        CartItem cartItem = cartItemRepository.findById(cartItemId).orElseThrow(EntityNotFoundException::new);
        User savedUser = cartItem.getCart().getUser();
        if (!StringUtils.equals(savedUser.getUsername(), user.getUsername())) {
            return false;
        }
        return true;
    }

    public void cartOrder(CartOrderOr cartOrderOrs, String username) throws Exception {
        System.out.println("주문서비스");

        //given -order객체 생성
        User user = userRepository.findByUsername(username).orElseThrow(EntityNotFoundException::new);
        Order order = new Order(user, OrderStatus.SOLD);
        //when - 넘어온 데이터에서 상품과 갯수를 구해 orderitem객체 생성 후 db에 저장
        List<OrderItem> orderItemList = new ArrayList<>();
        for (CartOrderOr or: cartOrderOrs.getCartOrderOrList()){
            CartItem cartItem = cartItemRepository.findById(or.getCartItemId()).orElseThrow(EntityNotFoundException::new);
            Item item=cartItem.getItem();
            int count = cartItem.getCount();
            ItemAtr atr = cartItem.getAtr();
            OrderItem orderItem = OrderItem.createOrderItem(item,count,order,atr);
            orderItemList.add(orderItem);
        }
        order.addTotalPrice(orderItemList);
        order.setOrderItems(orderItemList);
        orderRepository.save(order);
        //then - 장바구니에서 주문한 상품 삭제하기
        for (CartOrderOr or: cartOrderOrs.getCartOrderOrList()){
            CartItem cartItem = cartItemRepository.findById(or.getCartItemId()).orElseThrow(EntityNotFoundException::new);
            cartItemRepository.delete(cartItem);
        }

    }
}