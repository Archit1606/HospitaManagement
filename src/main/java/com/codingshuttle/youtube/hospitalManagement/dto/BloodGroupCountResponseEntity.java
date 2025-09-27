package com.codingshuttle.youtube.hospitalManagement.dto;

import com.codingshuttle.youtube.hospitalManagement.entity.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BloodGroupCountResponseEntity {

    private BloodGroupType bloodGroupType;
    private Long count;
	public BloodGroupType getBloodGroupType() {
		return bloodGroupType;
	}
	public void setBloodGroupType(BloodGroupType bloodGroupType) {
		this.bloodGroupType = bloodGroupType;
	}
	public Long getCount() {
		return count;
	}
	public void setCount(Long count) {
		this.count = count;
	}
	@Override
	public String toString() {
		return "BloodGroupCountResponseEntity [bloodGroupType=" + bloodGroupType + ", count=" + count + "]";
	}
	public BloodGroupCountResponseEntity(BloodGroupType bloodGroupType, Long count) {
		super();
		this.bloodGroupType = bloodGroupType;
		this.count = count;
	}
}
