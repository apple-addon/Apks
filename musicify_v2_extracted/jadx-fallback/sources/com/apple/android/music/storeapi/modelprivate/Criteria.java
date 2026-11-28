package com.apple.android.music.storeapi.modelprivate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u001b\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003JI\u0010\u0016\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Criteria;", "", "action", "", "", "", "urlRegex", "host", "path", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/util/Map;", "getUrlRegex", "()Ljava/lang/String;", "getHost", "getPath", "toString", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Criteria {
    private final java.util.Map<java.lang.String, java.lang.String[]> action;
    private final java.lang.String host;
    private final java.lang.String path;
    private final java.lang.String urlRegex;

    public Criteria(java.util.Map<java.lang.String, java.lang.String[]> r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.action = r2
            r1.urlRegex = r3
            r1.host = r4
            r1.path = r5
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.modelprivate.Criteria copy$default(com.apple.android.music.storeapi.modelprivate.Criteria r0, java.util.Map r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.util.Map<java.lang.String, java.lang.String[]> r1 = r0.action
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.String r2 = r0.urlRegex
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.lang.String r3 = r0.host
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.lang.String r4 = r0.path
        L18:
            com.apple.android.music.storeapi.modelprivate.Criteria r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String[]> component1() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String[]> r0 = r0.action
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.urlRegex
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.host
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Criteria copy(java.util.Map<java.lang.String, java.lang.String[]> r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.storeapi.modelprivate.Criteria r0 = new com.apple.android.music.storeapi.modelprivate.Criteria
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.modelprivate.Criteria
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.modelprivate.Criteria r5 = (com.apple.android.music.storeapi.modelprivate.Criteria) r5
            java.util.Map<java.lang.String, java.lang.String[]> r1 = r4.action
            java.util.Map<java.lang.String, java.lang.String[]> r3 = r5.action
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.urlRegex
            java.lang.String r3 = r5.urlRegex
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.host
            java.lang.String r3 = r5.host
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r4 = r4.path
            java.lang.String r5 = r5.path
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String[]> getAction() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String[]> r0 = r0.action
            return r0
    }

    public final java.lang.String getHost() {
            r0 = this;
            java.lang.String r0 = r0.host
            return r0
    }

    public final java.lang.String getPath() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public final java.lang.String getUrlRegex() {
            r0 = this;
            java.lang.String r0 = r0.urlRegex
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.util.Map<java.lang.String, java.lang.String[]> r0 = r3.action
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r3.urlRegex
            r2 = 0
            if (r1 != 0) goto Lf
            r1 = r2
            goto L13
        Lf:
            int r1 = r1.hashCode()
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.host
            if (r1 != 0) goto L1c
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r3 = r3.path
            if (r3 != 0) goto L28
            goto L2c
        L28:
            int r2 = r3.hashCode()
        L2c:
            int r0 = r0 + r2
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            java.util.Map<java.lang.String, java.lang.String[]> r0 = r4.action
            java.lang.String r1 = r4.urlRegex
            java.lang.String r2 = r4.host
            java.lang.String r4 = r4.path
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r0 = " "
            r3.append(r0)
            r3.append(r1)
            r3.append(r0)
            r3.append(r2)
            java.lang.String r4 = J3.B.a(r3, r0, r4)
            return r4
    }
}
