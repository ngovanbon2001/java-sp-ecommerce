package chinese_learning_app.request;

public class BaseRequest {
    protected BaseRequest() {
    }

    // Bắt buộc / Rỗng
    public static final String NOT_NULL = "{field} không được để trống";
    public static final String NOT_BLANK = "{field} không được để trống";
    public static final String NOT_EMPTY = "{field} không được rỗng";
    public static final String NULL_VALUE = "{field} phải để trống";

    // Độ dài chuỗi / kích thước collection
    public static final String SIZE = "{field} phải từ {min} đến {max} ký tự";
    public static final String SIZE_BETWEEN = "{field} phải từ {min} đến {max} ký tự";
    public static final String MIN_LENGTH = "{field} tối thiểu {min} ký tự";
    public static final String MAX_LENGTH = "{field} tối đa {max} ký tự";

    // Số (Integer, Long, BigDecimal, Double...)
    public static final String MIN_VALUE = "{field} phải lớn hơn hoặc bằng {value}";
    public static final String MAX_VALUE = "{field} phải nhỏ hơn hoặc bằng {value}";
    public static final String POSITIVE = "{field} phải là số dương";
    public static final String POSITIVE_OR_ZERO = "{field} phải lớn hơn hoặc bằng 0";
    public static final String NEGATIVE = "{field} phải là số âm";
    public static final String NEGATIVE_OR_ZERO = "{field} phải nhỏ hơn hoặc bằng 0";
    public static final String DIGITS = "{field} chỉ được chứa tối đa {integer} chữ số nguyên và {fraction} chữ số thập phân";

    // Boolean
    public static final String ASSERT_TRUE = "{field} phải được chọn hoặc bật";
    public static final String ASSERT_FALSE = "{field} không được chọn hoặc bật";

    // Ngày tháng / Thời gian
    public static final String PAST = "{field} phải là thời điểm trong quá khứ";
    public static final String PAST_OR_PRESENT = "{field} không được là thời điểm trong tương lai";
    public static final String FUTURE = "{field} phải là thời điểm trong tương lai";
    public static final String FUTURE_OR_PRESENT = "{field} không được là thời điểm trong quá khứ";

    // Định dạng / Regex / Đặc thù
    public static final String EMAIL_INVALID = "Email không đúng định dạng";
    public static final String PHONE_INVALID = "Số điện thoại không hợp lệ";
    public static final String URL_INVALID = "Đường dẫn URL không hợp lệ";
    public static final String PATTERN_INVALID = "{field} không đúng định dạng";
}
