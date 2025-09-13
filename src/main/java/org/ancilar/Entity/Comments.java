package org.ancilar.Entity;

import java.util.Date;

import lombok.Data;

@Data
public class Comments {

	String id;
	String postId;
	String author;
	String text;
	Date createdAt;
}
