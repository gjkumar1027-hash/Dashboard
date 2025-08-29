package com.example.cib.model;

import java.util.List;

public class Client {
    private String clientId;
    private String name;
    private String cgRating;
    private double limits;
    private double exposure;
    private double rwa;
    private double revenue;
    private double roe;
    private List<String> recentNews;

    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCgRating() { return cgRating; }
    public void setCgRating(String cgRating) { this.cgRating = cgRating; }
    public double getLimits() { return limits; }
    public void setLimits(double limits) { this.limits = limits; }
    public double getExposure() { return exposure; }
    public void setExposure(double exposure) { this.exposure = exposure; }
    public double getRwa() { return rwa; }
    public void setRwa(double rwa) { this.rwa = rwa; }
    public double getRevenue() { return revenue; }
    public void setRevenue(double revenue) { this.revenue = revenue; }
    public double getRoe() { return roe; }
    public void setRoe(double roe) { this.roe = roe; }
    public List<String> getRecentNews() { return recentNews; }
    public void setRecentNews(List<String> recentNews) { this.recentNews = recentNews; }
}