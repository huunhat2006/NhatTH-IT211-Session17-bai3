Phân tích

Nên ưu tiên sử dụng @PreAuthorize.
@Secured chỉ kiểm tra vai trò (role) đơn giản như ROLE_PO,
ROLE_SM và không hỗ trợ kiểm tra dữ liệu đầu vào của phương thức.

@PreAuthorize sử dụng biểu thức SpEL nên có thể kiểm tra cả vai trò
lẫn dữ liệu động như taskId, username, hoặc gọi trực tiếp các phương thức trong service. Vì yêu cầu "chỉ người tạo task mới được xóa task đó" cần kiểm tra người dùng hiện tại có phải chủ sở hữu của task hay không nên @PreAuthorize là lựa chọn phù hợp hơn.