package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ContentRating implements java.io.Serializable {
    private boolean isExplicit;

    @com.google.gson.annotations.Expose
    private java.lang.String name;

    @com.google.gson.annotations.Expose
    private java.lang.Integer rank;
    private java.lang.String ratingType;

    @com.google.gson.annotations.Expose
    private java.lang.String system;

    @com.google.gson.annotations.Expose
    private java.lang.Integer value;

    public ContentRating() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public java.lang.Integer getRank() {
            r0 = this;
            java.lang.Integer r0 = r0.rank
            return r0
    }

    public java.lang.String getRatingType() {
            r0 = this;
            java.lang.String r0 = r0.ratingType
            return r0
    }

    public java.lang.String getSystem() {
            r0 = this;
            java.lang.String r0 = r0.system
            return r0
    }

    public java.lang.Integer getValue() {
            r0 = this;
            java.lang.Integer r0 = r0.value
            return r0
    }

    public boolean isExplicit() {
            r0 = this;
            boolean r0 = r0.isExplicit
            return r0
    }

    public void setExplicit(boolean r1) {
            r0 = this;
            r0.isExplicit = r1
            return
    }

    public void setName(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }

    public void setRank(java.lang.Integer r1) {
            r0 = this;
            r0.rank = r1
            return
    }

    public void setRatingType(java.lang.String r1) {
            r0 = this;
            r0.ratingType = r1
            return
    }

    public void setSystem(java.lang.String r1) {
            r0 = this;
            r0.system = r1
            return
    }

    public void setValue(java.lang.Integer r1) {
            r0 = this;
            r0.value = r1
            return
    }
}
