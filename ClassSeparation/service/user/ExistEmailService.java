// 問3.以下のクラスを適切に分割してください。
public class ExistEmailService {
    private final UserMapper userMapper;
    // メール存在チェック
    public boolean existsByEmail(String email) {
        return userMapper.findByEmail(email) != null;
    }
}