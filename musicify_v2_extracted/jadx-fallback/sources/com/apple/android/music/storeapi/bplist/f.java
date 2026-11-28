package com.apple.android.music.storeapi.bplist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50568a;

    public f(int r1) {
            r0 = this;
            r0.<init>()
            r0.f50568a = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L19
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.apple.android.music.storeapi.bplist.f> r3 = com.apple.android.music.storeapi.bplist.f.class
            if (r3 == r2) goto L10
            goto L19
        L10:
            com.apple.android.music.storeapi.bplist.f r5 = (com.apple.android.music.storeapi.bplist.f) r5
            int r4 = r4.f50568a
            int r5 = r5.f50568a
            if (r4 != r5) goto L19
            return r0
        L19:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f50568a
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            int r2 = r2.f50568a
            if (r2 != 0) goto L7
            java.lang.String r2 = "null"
            return r2
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "REF "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
