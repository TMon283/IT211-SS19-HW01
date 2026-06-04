# Phân tích
Trong đoạn code TokenService, hằng số:
private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.SECONDS.toMillis(30); // 30 giây
đã thiết lập thời gian sống của Access Token chỉ 30 giây. Điều này có nghĩa là sau khi người dùng đăng nhập, token sẽ hết hạn ngay sau 30 giây. Khi token hết hạn, mọi request tiếp theo đều bị từ chối, buộc người dùng phải đăng nhập lại. 
Đây chính là nguyên nhân gốc rễ khiến trải nghiệm bị gián đoạn.
