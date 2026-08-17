package com.example.session03.service;

import com.example.session03.dto.MedicalAppointmentRecord;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class MedicalAppointmentService {
    private final ChatModel chatModel;
    public MedicalAppointmentRecord extractAppointment(String userMessage){
        // cau truc ai tra ve
        BeanOutputConverter<MedicalAppointmentRecord> converter = new BeanOutputConverter<>(MedicalAppointmentRecord.class);
        // prompt ai trich xuat du lieu
        String template = """
                Bạn là hệ thống xử lý yêu cầu đặt lịch khám bệnh.

                Hãy phân tích yêu cầu của người dùng và trích xuất:
                - Tên bệnh nhân
                - Địa chỉ
                - Số điện thoại
                - Tên bệnh viện
                - Chuyên khoa
                - Ngày khám
                - Thời gian khám

                Không tự bịa thêm dữ liệu.
                Ngày khám phải được chuẩn hóa theo định dạng yyyy-MM-dd.
                Thời gian khám phải được chuẩn hóa theo định dạng HH:mm.

                Yêu cầu của khách hàng:
                {userMessage}

                Hãy trả kết quả theo đúng cấu trúc sau:
                {format}
                """;
        Prompt prompt = new PromptTemplate(template).create(
                Map.of("userMessage", userMessage, "format", converter.getFormat()));
        // goi api
        String response = chatModel.call(prompt)
                .getResult()
                .getOutput()
                .getText();
        // convert ket qua tra ve thanh object
        MedicalAppointmentRecord result = converter.convert(response);
        if (result == null) {
            throw new RuntimeException("Không thể trích xuất thông tin từ phản hồi của AI.");
        }
        return result;
    }
}
