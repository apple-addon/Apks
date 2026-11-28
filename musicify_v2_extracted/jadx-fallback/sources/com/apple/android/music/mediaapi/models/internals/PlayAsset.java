package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;", "", "keyServerUrl", "", "url", "fairPlayKeyCertificateUrl", "bitRate", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getKeyServerUrl", "()Ljava/lang/String;", "getUrl", "getFairPlayKeyCertificateUrl", "getBitRate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;", "equals", "", "other", "hashCode", "toString", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayAsset {
    private final java.lang.Integer bitRate;
    private final java.lang.String fairPlayKeyCertificateUrl;
    private final java.lang.String keyServerUrl;
    private final java.lang.String url;

    public PlayAsset() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public PlayAsset(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.Integer r4) {
            r0 = this;
            r0.<init>()
            r0.keyServerUrl = r1
            r0.url = r2
            r0.fairPlayKeyCertificateUrl = r3
            r0.bitRate = r4
            return
    }

    public /* synthetic */ PlayAsset(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.Integer r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.models.internals.PlayAsset copy$default(com.apple.android.music.mediaapi.models.internals.PlayAsset r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.Integer r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.String r1 = r0.keyServerUrl
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.String r2 = r0.url
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.lang.String r3 = r0.fairPlayKeyCertificateUrl
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.lang.Integer r4 = r0.bitRate
        L18:
            com.apple.android.music.mediaapi.models.internals.PlayAsset r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.keyServerUrl
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.fairPlayKeyCertificateUrl
            return r0
    }

    public final java.lang.Integer component4() {
            r0 = this;
            java.lang.Integer r0 = r0.bitRate
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.PlayAsset copy(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.Integer r4) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.PlayAsset r0 = new com.apple.android.music.mediaapi.models.internals.PlayAsset
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.internals.PlayAsset
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.models.internals.PlayAsset r5 = (com.apple.android.music.mediaapi.models.internals.PlayAsset) r5
            java.lang.String r1 = r4.keyServerUrl
            java.lang.String r3 = r5.keyServerUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.url
            java.lang.String r3 = r5.url
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.fairPlayKeyCertificateUrl
            java.lang.String r3 = r5.fairPlayKeyCertificateUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Integer r4 = r4.bitRate
            java.lang.Integer r5 = r5.bitRate
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final java.lang.Integer getBitRate() {
            r0 = this;
            java.lang.Integer r0 = r0.bitRate
            return r0
    }

    public final java.lang.String getFairPlayKeyCertificateUrl() {
            r0 = this;
            java.lang.String r0 = r0.fairPlayKeyCertificateUrl
            return r0
    }

    public final java.lang.String getKeyServerUrl() {
            r0 = this;
            java.lang.String r0 = r0.keyServerUrl
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.keyServerUrl
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.url
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.fairPlayKeyCertificateUrl
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r3 = r3.bitRate
            if (r3 != 0) goto L2c
            goto L30
        L2c:
            int r1 = r3.hashCode()
        L30:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = r6.keyServerUrl
            java.lang.String r1 = r6.url
            java.lang.String r2 = r6.fairPlayKeyCertificateUrl
            java.lang.Integer r6 = r6.bitRate
            java.lang.String r3 = "PlayAsset(keyServerUrl="
            java.lang.String r4 = ", url="
            java.lang.String r5 = ", fairPlayKeyCertificateUrl="
            java.lang.StringBuilder r0 = A6.m.b(r3, r0, r4, r1, r5)
            r0.append(r2)
            java.lang.String r1 = ", bitRate="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = ")"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
