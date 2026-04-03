package com.imaginovate.interview;


import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
public class ProductController {

	@GetMapping("/products")
	public Map<String, List<Map.Entry<String, Integer>>> getAllProducts() {

		Map<String, Map<String, Integer>> products = new HashMap<>();

		Map<String, Integer> cameraVendors = new HashMap<>();
		cameraVendors.put("kodak", 30000);
		cameraVendors.put("Nikon", 90000);
		cameraVendors.put("Dslr", 45000);

		Map<String, Integer> computerVendors = new HashMap<>();
		computerVendors.put("Hp", 45000);
		computerVendors.put("Lenovo", 25000);
		computerVendors.put("Dell", 70000);

		products.put("camera", cameraVendors);
		products.put("computer", computerVendors);

		Map<String, List<Map.Entry<String, Integer>>> result = products.entrySet().stream()
				.sorted(Map.Entry.comparingByKey())
				.collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().entrySet().stream()
						.sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
						.collect(Collectors.toList()), (a, b) -> a, LinkedHashMap::new));

		 return result;
	}
}
