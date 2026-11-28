package com.apple.android.music.model.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PageData {

    @com.google.gson.annotations.SerializedName("componentName")
    @com.google.gson.annotations.Expose
    private java.lang.String componentName;

    @com.google.gson.annotations.SerializedName("maxResultsCount")
    @com.google.gson.annotations.Expose
    private java.lang.Integer maxResultsCount;

    @com.google.gson.annotations.SerializedName("metrics")
    @com.google.gson.annotations.Expose
    public com.google.gson.internal.LinkedTreeMap<java.lang.String, java.lang.Object> metrics;

    @com.google.gson.annotations.SerializedName("metricsBase")
    @com.google.gson.annotations.Expose
    public com.apple.android.music.model.MetricsBase metricsBase;

    @com.google.gson.annotations.SerializedName("seeAllUrl")
    @com.google.gson.annotations.Expose
    private java.lang.String seeAllUrl;

    @com.google.gson.annotations.SerializedName("bubbles")
    @com.google.gson.annotations.Expose
    private java.util.List<com.apple.android.music.model.search.StoreResults> storeResults;

    @com.google.gson.annotations.SerializedName("swooshItemCount")
    @com.google.gson.annotations.Expose
    private java.lang.Integer swooshItemCount;

    @com.google.gson.annotations.SerializedName("term")
    @com.google.gson.annotations.Expose
    private java.lang.String term;

    public PageData() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.storeResults = r0
            return
    }

    public java.util.List<com.apple.android.music.model.search.StoreResults> getBubbles() {
            r0 = this;
            java.util.List<com.apple.android.music.model.search.StoreResults> r0 = r0.storeResults
            return r0
    }

    public java.lang.String getComponentName() {
            r0 = this;
            java.lang.String r0 = r0.componentName
            return r0
    }

    public java.lang.Integer getMaxResultsCount() {
            r0 = this;
            java.lang.Integer r0 = r0.maxResultsCount
            return r0
    }

    public com.apple.android.music.model.MetricsBase getMetricsBase() {
            r0 = this;
            com.apple.android.music.model.MetricsBase r0 = r0.metricsBase
            return r0
    }

    public java.lang.String getSeeAllUrl() {
            r0 = this;
            java.lang.String r0 = r0.seeAllUrl
            return r0
    }

    public java.lang.Integer getSwooshItemCount() {
            r0 = this;
            java.lang.Integer r0 = r0.swooshItemCount
            return r0
    }

    public java.lang.String getTerm() {
            r0 = this;
            java.lang.String r0 = r0.term
            return r0
    }

    public void setBubbles(java.util.List<com.apple.android.music.model.search.StoreResults> r1) {
            r0 = this;
            r0.storeResults = r1
            return
    }

    public void setComponentName(java.lang.String r1) {
            r0 = this;
            r0.componentName = r1
            return
    }

    public void setMaxResultsCount(java.lang.Integer r1) {
            r0 = this;
            r0.maxResultsCount = r1
            return
    }

    public void setSeeAllUrl(java.lang.String r1) {
            r0 = this;
            r0.seeAllUrl = r1
            return
    }

    public void setSwooshItemCount(java.lang.Integer r1) {
            r0 = this;
            r0.swooshItemCount = r1
            return
    }

    public void setTerm(java.lang.String r1) {
            r0 = this;
            r0.term = r1
            return
    }
}
