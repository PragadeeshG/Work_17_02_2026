package com.test1;

public class TrainingKitConfigAccount {
	private Integer trainingKitConfigOwner;
	private String trainingKitConfigName;
	private String artifactName;
	private String orgName;
	private String emailAddress;
	private Integer locale;
	private String countryCode;
	private String isPrivileged;
	private String lastDownloaded;
	private Integer downloadFrequency;
	private String addressId;
	private String fileExt;
	private String requestType;

	public TrainingKitConfigAccount() {

	}

	public TrainingKitConfigAccount(Integer trainingKitConfigOwner, String trainingKitConfigName, String artifactName,
			String orgName, String emailAddress, Integer locale, String countryCode, String isPrivileged,
			String lastDownloaded, Integer downloadFrequency, String addressId, String fileExt, String requestType) {
		super();
		this.trainingKitConfigOwner = trainingKitConfigOwner;
		this.trainingKitConfigName = trainingKitConfigName;
		this.artifactName = artifactName;
		this.orgName = orgName;
		this.emailAddress = emailAddress;
		this.locale = locale;
		this.countryCode = countryCode;
		this.isPrivileged = isPrivileged;
		this.lastDownloaded = lastDownloaded;
		this.downloadFrequency = downloadFrequency;
		this.addressId = addressId;
		this.fileExt = fileExt;
		this.requestType = requestType;
	}

	public Integer getTrainingKitConfigOwner() {
		return trainingKitConfigOwner;
	}

	public void setTrainingKitConfigOwner(Integer trainingKitConfigOwner) {
		this.trainingKitConfigOwner = trainingKitConfigOwner;
	}

	public String getTrainingKitConfigName() {
		return trainingKitConfigName;
	}

	public void setTrainingKitConfigName(String trainingKitConfigName) {
		this.trainingKitConfigName = trainingKitConfigName;
	}

	public String getArtifactName() {
		return artifactName;
	}

	public void setArtifactName(String artifactName) {
		this.artifactName = artifactName;
	}

	public String getOrgName() {
		return orgName;
	}

	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public Integer getLocale() {
		return locale;
	}

	public void setLocale(Integer locale) {
		this.locale = locale;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getIsPrivileged() {
		return isPrivileged;
	}

	public void setIsPrivileged(String isPrivileged) {
		this.isPrivileged = isPrivileged;
	}

	public String getLastDownloaded() {
		return lastDownloaded;
	}

	public void setLastDownloaded(String lastDownloaded) {
		this.lastDownloaded = lastDownloaded;
	}

	public Integer getDownloadFrequency() {
		return downloadFrequency;
	}

	public void setDownloadFrequency(Integer downloadFrequency) {
		this.downloadFrequency = downloadFrequency;
	}

	public String getAddressId() {
		return addressId;
	}

	public void setAddressId(String addressId) {
		this.addressId = addressId;
	}

	public String getFileExt() {
		return fileExt;
	}

	public void setFileExt(String fileExt) {
		this.fileExt = fileExt;
	}

	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

}
