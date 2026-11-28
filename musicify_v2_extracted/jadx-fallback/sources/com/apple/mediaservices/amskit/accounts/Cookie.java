package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JV\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0016¨\u0006%"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/Cookie;", "", "name", "", "value", "domain", "path", "expirationTimePoint", "", "isSecureOnly", "", "isSessionOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ZZ)V", "getName", "()Ljava/lang/String;", "getValue", "getDomain", "getPath", "getExpirationTimePoint", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ZZ)Lcom/apple/mediaservices/amskit/accounts/Cookie;", "equals", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Cookie {
    private final java.lang.String domain;
    private final java.lang.Long expirationTimePoint;
    private final boolean isSecureOnly;
    private final boolean isSessionOnly;
    private final java.lang.String name;
    private final java.lang.String path;
    private final java.lang.String value;

    public Cookie(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.Long r6, boolean r7, boolean r8) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "domain"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.name = r2
            r1.value = r3
            r1.domain = r4
            r1.path = r5
            r1.expirationTimePoint = r6
            r1.isSecureOnly = r7
            r1.isSessionOnly = r8
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.accounts.Cookie copy$default(com.apple.mediaservices.amskit.accounts.Cookie r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.Long r5, boolean r6, boolean r7, int r8, java.lang.Object r9) {
            r9 = r8 & 1
            if (r9 == 0) goto L6
            java.lang.String r1 = r0.name
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lc
            java.lang.String r2 = r0.value
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L12
            java.lang.String r3 = r0.domain
        L12:
            r9 = r8 & 8
            if (r9 == 0) goto L18
            java.lang.String r4 = r0.path
        L18:
            r9 = r8 & 16
            if (r9 == 0) goto L1e
            java.lang.Long r5 = r0.expirationTimePoint
        L1e:
            r9 = r8 & 32
            if (r9 == 0) goto L24
            boolean r6 = r0.isSecureOnly
        L24:
            r8 = r8 & 64
            if (r8 == 0) goto L2a
            boolean r7 = r0.isSessionOnly
        L2a:
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.mediaservices.amskit.accounts.Cookie r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.value
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.domain
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public final java.lang.Long component5() {
            r0 = this;
            java.lang.Long r0 = r0.expirationTimePoint
            return r0
    }

    public final boolean component6() {
            r0 = this;
            boolean r0 = r0.isSecureOnly
            return r0
    }

    public final boolean component7() {
            r0 = this;
            boolean r0 = r0.isSessionOnly
            return r0
    }

    public final com.apple.mediaservices.amskit.accounts.Cookie copy(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.Long r13, boolean r14, boolean r15) {
            r8 = this;
            java.lang.String r8 = "name"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.String r8 = "value"
            kotlin.jvm.internal.l.g(r10, r8)
            java.lang.String r8 = "domain"
            kotlin.jvm.internal.l.g(r11, r8)
            java.lang.String r8 = "path"
            kotlin.jvm.internal.l.g(r12, r8)
            com.apple.mediaservices.amskit.accounts.Cookie r0 = new com.apple.mediaservices.amskit.accounts.Cookie
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.accounts.Cookie
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.accounts.Cookie r5 = (com.apple.mediaservices.amskit.accounts.Cookie) r5
            java.lang.String r1 = r4.name
            java.lang.String r3 = r5.name
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.value
            java.lang.String r3 = r5.value
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.domain
            java.lang.String r3 = r5.domain
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.path
            java.lang.String r3 = r5.path
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Long r1 = r4.expirationTimePoint
            java.lang.Long r3 = r5.expirationTimePoint
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            boolean r1 = r4.isSecureOnly
            boolean r3 = r5.isSecureOnly
            if (r1 == r3) goto L4a
            return r2
        L4a:
            boolean r4 = r4.isSessionOnly
            boolean r5 = r5.isSessionOnly
            if (r4 == r5) goto L51
            return r2
        L51:
            return r0
    }

    public final java.lang.String getDomain() {
            r0 = this;
            java.lang.String r0 = r0.domain
            return r0
    }

    public final java.lang.Long getExpirationTimePoint() {
            r0 = this;
            java.lang.Long r0 = r0.expirationTimePoint
            return r0
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.lang.String getPath() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public final java.lang.String getValue() {
            r0 = this;
            java.lang.String r0 = r0.value
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.name
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.value
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.domain
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.path
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.Long r2 = r3.expirationTimePoint
            if (r2 != 0) goto L21
            r2 = 0
            goto L25
        L21:
            int r2 = r2.hashCode()
        L25:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r3.isSecureOnly
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.isSessionOnly
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final boolean isSecureOnly() {
            r0 = this;
            boolean r0 = r0.isSecureOnly
            return r0
    }

    public final boolean isSessionOnly() {
            r0 = this;
            boolean r0 = r0.isSessionOnly
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cookie(name="
            r0.<init>(r1)
            java.lang.String r1 = r2.name
            r0.append(r1)
            java.lang.String r1 = ", value="
            r0.append(r1)
            java.lang.String r1 = r2.value
            r0.append(r1)
            java.lang.String r1 = ", domain="
            r0.append(r1)
            java.lang.String r1 = r2.domain
            r0.append(r1)
            java.lang.String r1 = ", path="
            r0.append(r1)
            java.lang.String r1 = r2.path
            r0.append(r1)
            java.lang.String r1 = ", expirationTimePoint="
            r0.append(r1)
            java.lang.Long r1 = r2.expirationTimePoint
            r0.append(r1)
            java.lang.String r1 = ", isSecureOnly="
            r0.append(r1)
            boolean r1 = r2.isSecureOnly
            r0.append(r1)
            java.lang.String r1 = ", isSessionOnly="
            r0.append(r1)
            boolean r2 = r2.isSessionOnly
            r1 = 41
            java.lang.String r2 = I8.a.a(r0, r2, r1)
            return r2
    }
}
