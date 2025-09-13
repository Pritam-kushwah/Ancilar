package org.ancilar.Entity;

import java.time.LocalDateTime;
import java.util.Date;

import lombok.Data;

@Data
public class Post {

	String id;
	String title;
	String content;
	LocalDateTime createdAt;
	
}