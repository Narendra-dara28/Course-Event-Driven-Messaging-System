package com.narendra.Consumer.Model;

public class Course {

	private String courseId;
	public String getCourseId() {
		return courseId;
	}
	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getTrainer() {
		return trainer;
	}
	public void setTrainer(String trainer) {
		this.trainer = trainer;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	private String title;
	private String trainer;
	private String price;

	@Override
public String toString() {
    return "Course [courseId=" + courseId + ", title=" + title + ", trainer=" + trainer + ", price=" + price + "]";
}

}
