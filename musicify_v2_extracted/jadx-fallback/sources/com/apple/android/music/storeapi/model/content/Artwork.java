package com.apple.android.music.storeapi.model.content;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006("}, d2 = {"Lcom/apple/android/music/storeapi/model/content/Artwork;", "", "url", "", "width", "", "height", "bgColor", "textColor1", "textColor2", "textColor3", "textColor4", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeight", "getBgColor", "getTextColor1", "getTextColor2", "getTextColor3", "getTextColor4", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/content/Artwork;", "equals", "", "other", "hashCode", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Artwork {
    private final java.lang.String bgColor;
    private final java.lang.Integer height;
    private final java.lang.String textColor1;
    private final java.lang.String textColor2;
    private final java.lang.String textColor3;
    private final java.lang.String textColor4;
    private final java.lang.String url;
    private final java.lang.Integer width;

    public Artwork() {
            r11 = this;
            r9 = 255(0xff, float:3.57E-43)
            r10 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public Artwork(java.lang.String r1, java.lang.Integer r2, java.lang.Integer r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
            r0 = this;
            r0.<init>()
            r0.url = r1
            r0.width = r2
            r0.height = r3
            r0.bgColor = r4
            r0.textColor1 = r5
            r0.textColor2 = r6
            r0.textColor3 = r7
            r0.textColor4 = r8
            return
    }

    public /* synthetic */ Artwork(java.lang.String r2, java.lang.Integer r3, java.lang.Integer r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, kotlin.jvm.internal.C5263g r11) {
            r1 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L6
            r2 = r0
        L6:
            r11 = r10 & 2
            if (r11 == 0) goto Lb
            r3 = r0
        Lb:
            r11 = r10 & 4
            if (r11 == 0) goto L10
            r4 = r0
        L10:
            r11 = r10 & 8
            if (r11 == 0) goto L15
            r5 = r0
        L15:
            r11 = r10 & 16
            if (r11 == 0) goto L1a
            r6 = r0
        L1a:
            r11 = r10 & 32
            if (r11 == 0) goto L1f
            r7 = r0
        L1f:
            r11 = r10 & 64
            if (r11 == 0) goto L24
            r8 = r0
        L24:
            r10 = r10 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L29
            r9 = r0
        L29:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.content.Artwork copy$default(com.apple.android.music.storeapi.model.content.Artwork r0, java.lang.String r1, java.lang.Integer r2, java.lang.Integer r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            java.lang.String r1 = r0.url
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            java.lang.Integer r2 = r0.width
        Lc:
            r10 = r9 & 4
            if (r10 == 0) goto L12
            java.lang.Integer r3 = r0.height
        L12:
            r10 = r9 & 8
            if (r10 == 0) goto L18
            java.lang.String r4 = r0.bgColor
        L18:
            r10 = r9 & 16
            if (r10 == 0) goto L1e
            java.lang.String r5 = r0.textColor1
        L1e:
            r10 = r9 & 32
            if (r10 == 0) goto L24
            java.lang.String r6 = r0.textColor2
        L24:
            r10 = r9 & 64
            if (r10 == 0) goto L2a
            java.lang.String r7 = r0.textColor3
        L2a:
            r9 = r9 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L30
            java.lang.String r8 = r0.textColor4
        L30:
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.android.music.storeapi.model.content.Artwork r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final java.lang.Integer component2() {
            r0 = this;
            java.lang.Integer r0 = r0.width
            return r0
    }

    public final java.lang.Integer component3() {
            r0 = this;
            java.lang.Integer r0 = r0.height
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.bgColor
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.textColor1
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.textColor2
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.textColor3
            return r0
    }

    public final java.lang.String component8() {
            r0 = this;
            java.lang.String r0 = r0.textColor4
            return r0
    }

    public final com.apple.android.music.storeapi.model.content.Artwork copy(java.lang.String r1, java.lang.Integer r2, java.lang.Integer r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
            r0 = this;
            com.apple.android.music.storeapi.model.content.Artwork r0 = new com.apple.android.music.storeapi.model.content.Artwork
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.content.Artwork
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.content.Artwork r5 = (com.apple.android.music.storeapi.model.content.Artwork) r5
            java.lang.String r1 = r4.url
            java.lang.String r3 = r5.url
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r1 = r4.width
            java.lang.Integer r3 = r5.width
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Integer r1 = r4.height
            java.lang.Integer r3 = r5.height
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.bgColor
            java.lang.String r3 = r5.bgColor
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.textColor1
            java.lang.String r3 = r5.textColor1
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r4.textColor2
            java.lang.String r3 = r5.textColor2
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r1 = r4.textColor3
            java.lang.String r3 = r5.textColor3
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.String r4 = r4.textColor4
            java.lang.String r5 = r5.textColor4
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L64
            return r2
        L64:
            return r0
    }

    public final java.lang.String getBgColor() {
            r0 = this;
            java.lang.String r0 = r0.bgColor
            return r0
    }

    public final java.lang.Integer getHeight() {
            r0 = this;
            java.lang.Integer r0 = r0.height
            return r0
    }

    public final java.lang.String getTextColor1() {
            r0 = this;
            java.lang.String r0 = r0.textColor1
            return r0
    }

    public final java.lang.String getTextColor2() {
            r0 = this;
            java.lang.String r0 = r0.textColor2
            return r0
    }

    public final java.lang.String getTextColor3() {
            r0 = this;
            java.lang.String r0 = r0.textColor3
            return r0
    }

    public final java.lang.String getTextColor4() {
            r0 = this;
            java.lang.String r0 = r0.textColor4
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final java.lang.Integer getWidth() {
            r0 = this;
            java.lang.Integer r0 = r0.width
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.url
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.width
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.height
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.bgColor
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.textColor1
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.textColor2
            if (r2 != 0) goto L47
            r2 = r1
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.textColor3
            if (r2 != 0) goto L54
            r2 = r1
            goto L58
        L54:
            int r2 = r2.hashCode()
        L58:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.textColor4
            if (r3 != 0) goto L60
            goto L64
        L60:
            int r1 = r3.hashCode()
        L64:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r9 = this;
            java.lang.String r0 = r9.url
            java.lang.Integer r1 = r9.width
            java.lang.Integer r2 = r9.height
            java.lang.String r3 = r9.bgColor
            java.lang.String r4 = r9.textColor1
            java.lang.String r5 = r9.textColor2
            java.lang.String r6 = r9.textColor3
            java.lang.String r9 = r9.textColor4
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Artwork(url="
            r7.<init>(r8)
            r7.append(r0)
            java.lang.String r0 = ", width="
            r7.append(r0)
            r7.append(r1)
            java.lang.String r0 = ", height="
            r7.append(r0)
            r7.append(r2)
            java.lang.String r0 = ", bgColor="
            r7.append(r0)
            r7.append(r3)
            java.lang.String r0 = ", textColor1="
            r7.append(r0)
            java.lang.String r0 = ", textColor2="
            java.lang.String r1 = ", textColor3="
            G4.A.c(r7, r4, r0, r5, r1)
            java.lang.String r0 = ", textColor4="
            java.lang.String r1 = ")"
            java.lang.String r9 = I3.C1283d.e(r7, r6, r0, r9, r1)
            return r9
    }
}
