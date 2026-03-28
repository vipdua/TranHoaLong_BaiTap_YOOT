package com.example.blog_api.service;

import org.springframework.stereotype.Service;
import java.text.Normalizer;
import java.util.Map;
import java.util.regex.Pattern;

@Service
public class SlugService {

    // Map các ký tự đặc biệt
    private static final Map<String, String> SPECIAL_CHARS = Map.ofEntries(
            Map.entry("&", "va"),
            Map.entry("%", "phan-tram"),
            Map.entry("@", "at"),
            Map.entry("#", "hashtag"),
            Map.entry("$", "dollar"),
            Map.entry("^", "mu"),
            Map.entry("*", "sao"),
            Map.entry("+", "cong"),
            Map.entry("=", "bang"),
            Map.entry("!", "cam-than"),
            Map.entry("?", "hoi-cham"),
            Map.entry(".", ""),
            Map.entry(",", ""),
            Map.entry(":", ""),
            Map.entry(";", ""),
            Map.entry("\"", ""),
            Map.entry("'", ""),
            Map.entry("(", ""),
            Map.entry(")", "")
    );

    /**
     * Chuyển đổi chuỗi thành slug không dấu
     */
    public String toSlug(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "";
        }

        String slug = input.trim().toLowerCase();

        // Xử lý các ký tự đặc biệt
        for (Map.Entry<String, String> entry : SPECIAL_CHARS.entrySet()) {
            slug = slug.replace(entry.getKey(), entry.getValue());
        }

        // Loại bỏ dấu tiếng Việt
        slug = removeAccent(slug);

        // Chỉ giữ lại chữ cái, số và dấu gạch ngang
        slug = slug.replaceAll("[^a-z0-9\\s-]", "");

        // Thay thế khoảng trắng bằng dấu gạch ngang
        slug = slug.replaceAll("[\\s]+", "-");

        // Loại bỏ nhiều dấu gạch ngang liên tiếp
        slug = slug.replaceAll("-+", "-");

        // Loại bỏ dấu gạch ngang ở đầu và cuối
        slug = slug.replaceAll("^-+|-+$", "");

        return slug;
    }

    /**
     * Loại bỏ dấu tiếng Việt
     */
    private String removeAccent(String str) {
        String normalized = Normalizer.normalize(str, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        String withoutAccent = pattern.matcher(normalized).replaceAll("");
        return withoutAccent.replaceAll("đ", "d").replaceAll("Đ", "d");
    }

    /**
     * Tạo slug duy nhất
     */
    public String generateUniqueSlug(String title, SlugExistsFunction existsFunction) {
        String baseSlug = toSlug(title);

        // Nếu baseSlug rỗng, tạo slug mặc định
        if (baseSlug.isEmpty()) {
            baseSlug = "post";
        }

        String slug = baseSlug;
        int counter = 1;

        while (existsFunction.exists(slug)) {
            slug = baseSlug + "-" + counter;
            counter++;
        }

        return slug;
    }

    @FunctionalInterface
    public interface SlugExistsFunction {
        boolean exists(String slug);
    }
}