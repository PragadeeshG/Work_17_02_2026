package com.test1;

public class TrainingKitConfigResponse {
	private Integer trainingKitConfigId;
	private String trainingKitConfigOwner;
	private boolean activeAccount;
	private Integer trainingKitConfigTypeId;
	private String trainingKitConfigType;
	private String trainingKitConfigStatus;
	private Integer trainingKitConfigDescription;
	private Integer authorizerCount;
	private String authCountry;
	private Integer authRegionCode;
	private String exceptions;
	private String status;
	private String remarks;

	public TrainingKitConfigResponse() {

	}

	public TrainingKitConfigResponse(Integer trainingKitConfigId, String trainingKitConfigOwner, boolean activeAccount,
			Integer trainingKitConfigTypeId, String trainingKitConfigType, String trainingKitConfigStatus,
			Integer trainingKitConfigDescription, Integer authorizerCount, String authCountry, Integer authRegionCode,
			String exceptions, String status, String remarks) {
		super();
		this.trainingKitConfigId = trainingKitConfigId;
		this.trainingKitConfigOwner = trainingKitConfigOwner;
		this.activeAccount = activeAccount;
		this.trainingKitConfigTypeId = trainingKitConfigTypeId;
		this.trainingKitConfigType = trainingKitConfigType;
		this.trainingKitConfigStatus = trainingKitConfigStatus;
		this.trainingKitConfigDescription = trainingKitConfigDescription;
		this.authorizerCount = authorizerCount;
		this.authCountry = authCountry;
		this.authRegionCode = authRegionCode;
		this.exceptions = exceptions;
		this.status = status;
		this.remarks = remarks;
	}

	public Integer getTrainingKitConfigId() {
		return trainingKitConfigId;
	}

	public void setTrainingKitConfigId(Integer trainingKitConfigId) {
		this.trainingKitConfigId = trainingKitConfigId;
	}

	public String getTrainingKitConfigOwner() {
		return trainingKitConfigOwner;
	}

	public void setTrainingKitConfigOwner(String trainingKitConfigOwner) {
		this.trainingKitConfigOwner = trainingKitConfigOwner;
	}

	public boolean isActiveAccount() {
		return activeAccount;
	}

	public void setActiveAccount(boolean activeAccount) {
		this.activeAccount = activeAccount;
	}

	public Integer getTrainingKitConfigTypeId() {
		return trainingKitConfigTypeId;
	}

	public void setTrainingKitConfigTypeId(Integer trainingKitConfigTypeId) {
		this.trainingKitConfigTypeId = trainingKitConfigTypeId;
	}

	public String getTrainingKitConfigType() {
		return trainingKitConfigType;
	}

	public void setTrainingKitConfigType(String trainingKitConfigType) {
		this.trainingKitConfigType = trainingKitConfigType;
	}

	public String getTrainingKitConfigStatus() {
		return trainingKitConfigStatus;
	}

	public void setTrainingKitConfigStatus(String trainingKitConfigStatus) {
		this.trainingKitConfigStatus = trainingKitConfigStatus;
	}

	public Integer getTrainingKitConfigDescription() {
		return trainingKitConfigDescription;
	}

	public void setTrainingKitConfigDescription(Integer trainingKitConfigDescription) {
		this.trainingKitConfigDescription = trainingKitConfigDescription;
	}

	public Integer getAuthorizerCount() {
		return authorizerCount;
	}

	public void setAuthorizerCount(Integer authorizerCount) {
		this.authorizerCount = authorizerCount;
	}

	public String getAuthCountry() {
		return authCountry;
	}

	public void setAuthCountry(String authCountry) {
		this.authCountry = authCountry;
	}

	public Integer getAuthRegionCode() {
		return authRegionCode;
	}

	public void setAuthRegionCode(Integer authRegionCode) {
		this.authRegionCode = authRegionCode;
	}

	public String getExceptions() {
		return exceptions;
	}

	public void setExceptions(String exceptions) {
		this.exceptions = exceptions;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
