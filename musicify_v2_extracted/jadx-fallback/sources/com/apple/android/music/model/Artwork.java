package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Artwork implements java.io.Serializable {
    private static final long serialVersionUID = 1;

    @com.google.gson.annotations.SerializedName("bgColor")
    public java.lang.String bgColor;

    @com.google.gson.annotations.SerializedName("height")
    public int height;

    @com.google.gson.annotations.SerializedName("textColor1")
    public java.lang.String textColor1;

    @com.google.gson.annotations.SerializedName("textColor2")
    public java.lang.String textColor2;

    @com.google.gson.annotations.SerializedName("textColor3")
    public java.lang.String textColor3;

    @com.google.gson.annotations.SerializedName("textColor4")
    public java.lang.String textColor4;

    @com.google.gson.annotations.SerializedName("url")
    public java.lang.String url;

    @com.google.gson.annotations.SerializedName("width")
    public int width;

    public Artwork() {
            r0 = this;
            r0.<init>()
            return
    }

    public float getAspectRatio() {
            r1 = this;
            int r0 = r1.height
            if (r0 <= 0) goto La
            int r1 = r1.width
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
            return r1
        La:
            r1 = 1065353216(0x3f800000, float:1.0)
            return r1
    }

    public int getBgColor() {
            r2 = this;
            java.lang.String r0 = r2.bgColor
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "#"
            r0.<init>(r1)
            java.lang.String r2 = r2.bgColor
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            int r2 = android.graphics.Color.parseColor(r2)
            return r2
        L1d:
            r2 = 0
            return r2
    }

    public java.lang.String[] getJoeColors() {
            r3 = this;
            java.lang.String r0 = r3.textColor1
            java.lang.String r1 = r3.textColor2
            java.lang.String r2 = r3.textColor3
            java.lang.String r3 = r3.textColor4
            java.lang.String[] r3 = new java.lang.String[]{r0, r1, r2, r3}
            return r3
    }

    public void setJoeColors(java.lang.String[] r3) {
            r2 = this;
            if (r3 == 0) goto L1a
            int r0 = r3.length
            r1 = 4
            if (r0 != r1) goto L1a
            r0 = 0
            r0 = r3[r0]
            r2.textColor1 = r0
            r0 = 1
            r0 = r3[r0]
            r2.textColor2 = r0
            r0 = 2
            r0 = r3[r0]
            r2.textColor3 = r0
            r0 = 3
            r3 = r3[r0]
            r2.textColor4 = r3
        L1a:
            return
    }

    public void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Artwork{url='"
            r0.<init>(r1)
            java.lang.String r1 = r2.url
            r0.append(r1)
            java.lang.String r1 = "', width="
            r0.append(r1)
            int r1 = r2.width
            r0.append(r1)
            java.lang.String r1 = ", height="
            r0.append(r1)
            int r1 = r2.height
            r0.append(r1)
            java.lang.String r1 = ", bgColor='"
            r0.append(r1)
            java.lang.String r2 = r2.bgColor
            java.lang.String r1 = "'}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
