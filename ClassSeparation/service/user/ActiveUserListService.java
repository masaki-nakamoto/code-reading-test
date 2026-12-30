// 問3.以下のクラスを適切に分割してください。
public class ActiveUserListService{
    private final UserMapper userMapper;
    // ユーザー一覧取得
    public List<User> getActiveUsers() {
        List<User> users = userMapper.findAll();
        List<User> result = new ArrayList<>();

        for (User user : users) {
            if (!user.isDeleted()) {
                result.add(user);
            }
        }
        return result;
    }
}