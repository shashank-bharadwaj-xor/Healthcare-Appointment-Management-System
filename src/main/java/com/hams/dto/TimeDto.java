package com.hams.dto;
 
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
 
import java.util.Date;
 //import java.time.LocalDateTime;
public class TimeDto {
 
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm")
    private Date time;
 
    @JsonCreator
    public TimeDto(@JsonProperty("time") Date time) {
        this.time = time;
    }
 
    public Date getTime() {
        return time;
    }
 
    public void setTime(Date time) {
        this.time = time;
    }
//	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm")
//    private LocalDateTime time;
// 
//    @JsonCreator
//    public TimeDto(@JsonProperty("time") LocalDateTime time) {
//        this.time = time;
//    }
// 
//    public LocalDateTime getTime() {
//        return time;
//    }
// 
//    public void setTime(LocalDateTime time) {
//        this.time = time;
//    }
}