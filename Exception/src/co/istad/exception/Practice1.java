package co.istad.exception;

import java.security.InvalidKeyException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Practice1 {
    public static void main(String[] args) {

        Map<String, Object> map = new HashMap<>();

        map.put("data", "My data");
        map.put("status", true);
        map.put("message", "Data is retrieved successfully");
        map.put("timeStamp", LocalDateTime.now());

        // ❌ test error
        // map.put("extra", 100);

        try {
            validateMap(map);
            System.out.println(map);
        } catch (InvalidKeyException e) {
            System.out.println("Invalid data: " + e.getMessage());
        }
    }

    static void validateMap(Map<String, Object> map)
            throws InvalidKeyException {

        Set<String> requiredKeys = Set.of(
                "data",
                "status",
                "message",
                "timeStamp"
        );

        // ❌ key ខ្វះ ឬ key បន្ថែម
        if (!map.keySet().equals(requiredKeys)) {
            throw new InvalidKeyException("Invalid or missing key!");
        }
    }
}
