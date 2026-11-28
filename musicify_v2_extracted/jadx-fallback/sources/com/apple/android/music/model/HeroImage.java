package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class HeroImage implements java.io.Serializable {
    private java.util.List<java.lang.String> cropCodes;
    private java.lang.String imageUrl;

    public HeroImage() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.cropCodes = r0
            return
    }

    public void addCropCode(java.lang.String r1) {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.cropCodes
            r0.add(r1)
            return
    }

    public java.util.List<java.lang.String> getCropCodes() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.cropCodes
            return r0
    }

    public java.lang.String getImageUrl() {
            r0 = this;
            java.lang.String r0 = r0.imageUrl
            return r0
    }

    public void setImageUrl(java.lang.String r1) {
            r0 = this;
            r0.imageUrl = r1
            return
    }
}
