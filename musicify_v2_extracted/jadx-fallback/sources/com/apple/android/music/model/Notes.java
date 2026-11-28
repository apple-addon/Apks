package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Notes implements java.io.Serializable {

    @com.google.gson.annotations.SerializedName("short")
    private java.lang.String shortNotes;

    @com.google.gson.annotations.SerializedName("standard")
    private java.lang.String standardNotes;

    @com.google.gson.annotations.SerializedName("tagline")
    private java.lang.String tagline;

    public Notes() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getShortNotes() {
            r0 = this;
            java.lang.String r0 = r0.shortNotes
            return r0
    }

    public java.lang.String getStandardNotes() {
            r0 = this;
            java.lang.String r0 = r0.standardNotes
            return r0
    }

    public java.lang.String getTagline() {
            r0 = this;
            java.lang.String r0 = r0.tagline
            return r0
    }

    public void setShortNotes(java.lang.String r1) {
            r0 = this;
            r0.shortNotes = r1
            return
    }

    public void setStandardNotes(java.lang.String r1) {
            r0 = this;
            r0.standardNotes = r1
            return
    }

    public void setTagline(java.lang.String r1) {
            r0 = this;
            r0.tagline = r1
            return
    }
}
