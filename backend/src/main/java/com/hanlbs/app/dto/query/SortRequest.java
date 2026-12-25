package com.hanlbs.app.dto.query;
 
 
import java.io.Serializable;

 
 public class SortRequest implements Serializable {

    private static final long serialVersionUID = 3194362295851723069L;

    private String key;

    public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public SortDirection getDirection() {
		return direction;
	}

	public void setDirection(SortDirection direction) {
		this.direction = direction;
	}

	private SortDirection direction;

}
