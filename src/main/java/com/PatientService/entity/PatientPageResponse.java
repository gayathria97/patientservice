package com.PatientService.entity;

import java.util.List;

import com.PatientService.dto.PatientDto;

public class PatientPageResponse {

	 private List<PatientDto> content;

	    private int pageNo;

	    private int pageSize;

	    private long totalElements;

	    private int totalPages;

	    private boolean last;

		public PatientPageResponse(List<PatientDto> content, int pageNo, int pageSize, long totalElements,
				int totalPages, boolean last) {
			super();
			this.content = content;
			this.pageNo = pageNo;
			this.pageSize = pageSize;
			this.totalElements = totalElements;
			this.totalPages = totalPages;
			this.last = last;
		}

		public List<PatientDto> getContent() {
			return content;
		}

		public void setContent(List<PatientDto> content) {
			this.content = content;
		}

		public int getPageNo() {
			return pageNo;
		}

		public void setPageNo(int pageNo) {
			this.pageNo = pageNo;
		}

		public int getPageSize() {
			return pageSize;
		}

		public void setPageSize(int pageSize) {
			this.pageSize = pageSize;
		}

		public long getTotalElements() {
			return totalElements;
		}

		public void setTotalElements(long totalElements) {
			this.totalElements = totalElements;
		}

		public int getTotalPages() {
			return totalPages;
		}

		public void setTotalPages(int totalPages) {
			this.totalPages = totalPages;
		}

		public boolean isLast() {
			return last;
		}

		public void setLast(boolean last) {
			this.last = last;
		}
}
