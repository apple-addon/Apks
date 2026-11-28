package com.apple.android.music.storeapi.modelprivate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0015\u001a\u00020\u0004H\u0016J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\\\u0010\u001b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006!"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Actions;", "", "headers", "", "", "body", "", "path", "params", "cookies", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getHeaders", "()Ljava/util/List;", "getBody", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPath", "()Ljava/lang/String;", "getParams", "getCookies", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/apple/android/music/storeapi/modelprivate/Actions;", "equals", "other", "hashCode", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Actions {
    private final java.lang.Boolean body;
    private final java.util.List<java.lang.String> cookies;
    private final java.util.List<java.lang.String> headers;
    private final java.util.List<java.lang.String> params;
    private final java.lang.String path;

    public Actions(java.util.List<java.lang.String> r1, java.lang.Boolean r2, java.lang.String r3, java.util.List<java.lang.String> r4, java.util.List<java.lang.String> r5) {
            r0 = this;
            r0.<init>()
            r0.headers = r1
            r0.body = r2
            r0.path = r3
            r0.params = r4
            r0.cookies = r5
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.modelprivate.Actions copy$default(com.apple.android.music.storeapi.modelprivate.Actions r0, java.util.List r1, java.lang.Boolean r2, java.lang.String r3, java.util.List r4, java.util.List r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L6
            java.util.List<java.lang.String> r1 = r0.headers
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            java.lang.Boolean r2 = r0.body
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L12
            java.lang.String r3 = r0.path
        L12:
            r7 = r6 & 8
            if (r7 == 0) goto L18
            java.util.List<java.lang.String> r4 = r0.params
        L18:
            r6 = r6 & 16
            if (r6 == 0) goto L1e
            java.util.List<java.lang.String> r5 = r0.cookies
        L1e:
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.storeapi.modelprivate.Actions r0 = r2.copy(r3, r4, r5, r6, r7)
            return r0
    }

    public final java.util.List<java.lang.String> component1() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.headers
            return r0
    }

    public final java.lang.Boolean component2() {
            r0 = this;
            java.lang.Boolean r0 = r0.body
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public final java.util.List<java.lang.String> component4() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.params
            return r0
    }

    public final java.util.List<java.lang.String> component5() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.cookies
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Actions copy(java.util.List<java.lang.String> r1, java.lang.Boolean r2, java.lang.String r3, java.util.List<java.lang.String> r4, java.util.List<java.lang.String> r5) {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Actions r0 = new com.apple.android.music.storeapi.modelprivate.Actions
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.modelprivate.Actions
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.modelprivate.Actions r5 = (com.apple.android.music.storeapi.modelprivate.Actions) r5
            java.util.List<java.lang.String> r1 = r4.headers
            java.util.List<java.lang.String> r3 = r5.headers
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Boolean r1 = r4.body
            java.lang.Boolean r3 = r5.body
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.path
            java.lang.String r3 = r5.path
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.util.List<java.lang.String> r1 = r4.params
            java.util.List<java.lang.String> r3 = r5.params
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.util.List<java.lang.String> r4 = r4.cookies
            java.util.List<java.lang.String> r5 = r5.cookies
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final java.lang.Boolean getBody() {
            r0 = this;
            java.lang.Boolean r0 = r0.body
            return r0
    }

    public final java.util.List<java.lang.String> getCookies() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.cookies
            return r0
    }

    public final java.util.List<java.lang.String> getHeaders() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.headers
            return r0
    }

    public final java.util.List<java.lang.String> getParams() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.params
            return r0
    }

    public final java.lang.String getPath() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.util.List<java.lang.String> r0 = r3.headers
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.body
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.path
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.List<java.lang.String> r2 = r3.params
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.List<java.lang.String> r3 = r3.cookies
            if (r3 != 0) goto L39
            goto L3d
        L39:
            int r1 = r3.hashCode()
        L3d:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            java.util.List<java.lang.String> r0 = r4.headers
            java.lang.Boolean r1 = r4.body
            java.util.List<java.lang.String> r2 = r4.params
            java.util.List<java.lang.String> r4 = r4.cookies
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r0 = " "
            r3.append(r0)
            r3.append(r1)
            r3.append(r0)
            r3.append(r2)
            r3.append(r0)
            r3.append(r4)
            java.lang.String r4 = r3.toString()
            return r4
    }
}
