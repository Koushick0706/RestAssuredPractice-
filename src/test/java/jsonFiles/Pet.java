package jsonFiles;

import java.util.List;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class Pet {
	
	private int id;
	private Category category;
	private String name;
	private List<String> photoUrls;
	private List<Tag> tags;
	private String status;
	
	@Data
	public static class Category{
		private int id;
		private String name;
	}
	
	@Data
	public static class Tag{
		private int id;
		private String name;
	}

}
