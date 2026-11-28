package com.apple.mediaservices.amskit.mediaapi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\n\u0010\u0010J\u000e\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J;\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010%\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014¨\u0006*"}, d2 = {"Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;", "", "token", "", "issueDate", "", "expiryDate", "refreshPercentage", "", "refreshTime", "<init>", "(Ljava/lang/String;JJDJ)V", "mediaToken", "Lcom/apple/mediaservices/amskit/bindings/MediaToken;", "properties", "Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;", "(Lcom/apple/mediaservices/amskit/bindings/MediaToken;Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;)V", "getToken", "()Ljava/lang/String;", "getIssueDate", "()J", "getExpiryDate", "getRefreshPercentage", "()D", "getRefreshTime", "lifetimeRemaining", "currentTime", "isExpiring", "", "now", "hasExpired", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaToken {
    private final long expiryDate;
    private final long issueDate;
    private final double refreshPercentage;
    private final long refreshTime;
    private final java.lang.String token;

    public MediaToken(com.apple.mediaservices.amskit.bindings.MediaToken r12, com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties r13) {
            r11 = this;
            java.lang.String r0 = "mediaToken"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "properties"
            kotlin.jvm.internal.l.g(r13, r0)
            org.bytedeco.javacpp.BytePointer r0 = r12.tokenString()
            if (r0 == 0) goto L19
            java.lang.String r0 = r0.getString()
            if (r0 != 0) goto L17
            goto L19
        L17:
            r2 = r0
            goto L1c
        L19:
            java.lang.String r0 = ""
            goto L17
        L1c:
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r0 = r12.getIssueDate()
            long r3 = r0.toSeconds()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r12 = r12.getExpiryDate()
            long r5 = r12.toSeconds()
            double r7 = r13.refreshPercentage()
            com.apple.mediaservices.amskit.bindings.Chrono$FloatSec r12 = r13.refreshTime()
            long r9 = r12.toSeconds()
            r1 = r11
            r1.<init>(r2, r3, r5, r7, r9)
            return
    }

    public MediaToken(java.lang.String r2, long r3, long r5, double r7, long r9) {
            r1 = this;
            java.lang.String r0 = "token"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.token = r2
            r1.issueDate = r3
            r1.expiryDate = r5
            r1.refreshPercentage = r7
            r1.refreshTime = r9
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.mediaapi.MediaToken copy$default(com.apple.mediaservices.amskit.mediaapi.MediaToken r0, java.lang.String r1, long r2, long r4, double r6, long r8, int r10, java.lang.Object r11) {
            r11 = r10 & 1
            if (r11 == 0) goto L6
            java.lang.String r1 = r0.token
        L6:
            r11 = r10 & 2
            if (r11 == 0) goto Lc
            long r2 = r0.issueDate
        Lc:
            r11 = r10 & 4
            if (r11 == 0) goto L12
            long r4 = r0.expiryDate
        L12:
            r11 = r10 & 8
            if (r11 == 0) goto L18
            double r6 = r0.refreshPercentage
        L18:
            r10 = r10 & 16
            if (r10 == 0) goto L1e
            long r8 = r0.refreshTime
        L1e:
            r10 = r8
            r8 = r6
            r6 = r4
            r4 = r2
            r2 = r0
            r3 = r1
            com.apple.mediaservices.amskit.mediaapi.MediaToken r0 = r2.copy(r3, r4, r6, r8, r10)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.token
            return r0
    }

    public final long component2() {
            r2 = this;
            long r0 = r2.issueDate
            return r0
    }

    public final long component3() {
            r2 = this;
            long r0 = r2.expiryDate
            return r0
    }

    public final double component4() {
            r2 = this;
            double r0 = r2.refreshPercentage
            return r0
    }

    public final long component5() {
            r2 = this;
            long r0 = r2.refreshTime
            return r0
    }

    public final com.apple.mediaservices.amskit.mediaapi.MediaToken copy(java.lang.String r11, long r12, long r14, double r16, long r18) {
            r10 = this;
            java.lang.String r10 = "token"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.mediaservices.amskit.mediaapi.MediaToken r0 = new com.apple.mediaservices.amskit.mediaapi.MediaToken
            r1 = r11
            r2 = r12
            r4 = r14
            r6 = r16
            r8 = r18
            r0.<init>(r1, r2, r4, r6, r8)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.apple.mediaservices.amskit.mediaapi.MediaToken
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.mediaapi.MediaToken r8 = (com.apple.mediaservices.amskit.mediaapi.MediaToken) r8
            java.lang.String r1 = r7.token
            java.lang.String r3 = r8.token
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.issueDate
            long r5 = r8.issueDate
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L20
            return r2
        L20:
            long r3 = r7.expiryDate
            long r5 = r8.expiryDate
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L29
            return r2
        L29:
            double r3 = r7.refreshPercentage
            double r5 = r8.refreshPercentage
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L34
            return r2
        L34:
            long r3 = r7.refreshTime
            long r7 = r8.refreshTime
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 == 0) goto L3d
            return r2
        L3d:
            return r0
    }

    public final long getExpiryDate() {
            r2 = this;
            long r0 = r2.expiryDate
            return r0
    }

    public final long getIssueDate() {
            r2 = this;
            long r0 = r2.issueDate
            return r0
    }

    public final double getRefreshPercentage() {
            r2 = this;
            double r0 = r2.refreshPercentage
            return r0
    }

    public final long getRefreshTime() {
            r2 = this;
            long r0 = r2.refreshTime
            return r0
    }

    public final java.lang.String getToken() {
            r0 = this;
            java.lang.String r0 = r0.token
            return r0
    }

    public final boolean hasExpired(long r3) {
            r2 = this;
            long r0 = r2.expiryDate
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 < 0) goto L8
            r2 = 1
            return r2
        L8:
            r2 = 0
            return r2
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.token
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.issueDate
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.expiryDate
            int r0 = F9.h.b(r0, r1, r2)
            double r2 = r4.refreshPercentage
            int r2 = java.lang.Double.hashCode(r2)
            int r2 = r2 + r0
            int r2 = r2 * r1
            long r0 = r4.refreshTime
            int r4 = java.lang.Long.hashCode(r0)
            int r4 = r4 + r2
            return r4
    }

    public final boolean isExpiring(long r7) {
            r6 = this;
            double r0 = r6.lifetimeRemaining(r7)
            double r2 = r6.refreshPercentage
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 > 0) goto Lc
            return r1
        Lc:
            long r2 = r6.expiryDate
            long r4 = r6.refreshTime
            long r2 = r2 - r4
            int r6 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r6 > 0) goto L16
            return r1
        L16:
            r6 = 0
            return r6
    }

    public final double lifetimeRemaining(long r5) {
            r4 = this;
            long r0 = r4.issueDate
            long r2 = r4.expiryDate
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto Lb
            r4 = 0
            return r4
        Lb:
            long r2 = r2 - r0
            double r2 = (double) r2
            long r5 = r5 - r0
            double r4 = (double) r5
            double r4 = r4 / r2
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 - r4
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MediaToken(token="
            r0.<init>(r1)
            java.lang.String r1 = r3.token
            r0.append(r1)
            java.lang.String r1 = ", issueDate="
            r0.append(r1)
            long r1 = r3.issueDate
            r0.append(r1)
            java.lang.String r1 = ", expiryDate="
            r0.append(r1)
            long r1 = r3.expiryDate
            r0.append(r1)
            java.lang.String r1 = ", refreshPercentage="
            r0.append(r1)
            double r1 = r3.refreshPercentage
            r0.append(r1)
            java.lang.String r1 = ", refreshTime="
            r0.append(r1)
            long r1 = r3.refreshTime
            r0.append(r1)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
