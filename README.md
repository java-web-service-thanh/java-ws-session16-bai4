# BT4 - Hiện thực hóa UserDetailsService

## Nội dung đã hoàn thiện
- Tạo `UserDetailServiceCustom` implement `UserDetailsService`.
- Tìm user bằng `UserRepository`.
- Ném `UsernameNotFoundException` khi không tìm thấy tài khoản.
- Chuyển `role` sang `SimpleGrantedAuthority` với tiền tố `ROLE_`.
- Trả về `UserPrincipal`.

## Thành phần chính
- `entity/User.java`
- `repository/UserRepository.java`
- `security/UserPrincipal.java`
- `security/UserDetailServiceCustom.java`

## Ghi chú
- Project có seed sẵn một user `demo` để database không rỗng.
- Trọng tâm của bài là cách Spring Security gọi xuống database để lấy thông tin người dùng.
