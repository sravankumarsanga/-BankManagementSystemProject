package com.app.dto;

import java.time.LocalDateTime;

public class ErrorResponse {

	    private LocalDateTime time;
	    private int status;
	    private String error;
	    private String message;
	    private String path;
	    public ErrorResponse(LocalDateTime time, int status, String error, String message,String path) {
	        this.time = time;
	        this.status = status;
	        this.error = error;
	        this.message = message;
	        this.path=path;
	    }
	    public LocalDateTime getTime() {
	        return time;
	    }
	    public String getPath() {
			return path;
		}
		public void setPath(String path) {
			this.path = path;
		}
		public int getStatus() {
	        return status;
	    }
	    public String getError() {
	        return error;
	    }

	    public String getMessage() {
	        return message;
	    }
	}
