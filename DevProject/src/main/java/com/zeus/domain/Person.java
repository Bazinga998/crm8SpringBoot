package com.zeus.domain;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Person {
	private final String name;
	private final int age;
	private final String phone;
	private List<String> hobbyList;
}
