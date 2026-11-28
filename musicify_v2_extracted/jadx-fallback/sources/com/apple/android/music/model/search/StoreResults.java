package com.apple.android.music.model.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StoreResults {

    @com.google.gson.annotations.SerializedName("name")
    @com.google.gson.annotations.Expose
    private java.lang.String name;

    @com.google.gson.annotations.SerializedName("results")
    @com.google.gson.annotations.Expose
    private java.util.List<com.apple.android.music.model.search.Result> results;

    @com.google.gson.annotations.SerializedName("totalCount")
    @com.google.gson.annotations.Expose
    private java.lang.Integer totalCount;

    public StoreResults() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.results = r0
            return
    }

    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public java.util.List<com.apple.android.music.model.search.Result> getResults() {
            r0 = this;
            java.util.List<com.apple.android.music.model.search.Result> r0 = r0.results
            return r0
    }

    public java.lang.Integer getTotalCount() {
            r0 = this;
            java.lang.Integer r0 = r0.totalCount
            return r0
    }

    public void setName(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }

    public void setResults(java.util.List<com.apple.android.music.model.search.Result> r1) {
            r0 = this;
            r0.results = r1
            return
    }

    public void setTotalCount(java.lang.Integer r1) {
            r0 = this;
            r0.totalCount = r1
            return
    }
}
