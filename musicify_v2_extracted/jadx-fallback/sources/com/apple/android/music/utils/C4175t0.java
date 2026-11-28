package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4175t0<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f51435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.io.Serializable f51436b;

    public C4175t0(java.io.Serializable r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.f51435a = r2
            r0.f51436b = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof com.apple.android.music.utils.C4175t0
            if (r0 != 0) goto L8
            goto L1f
        L8:
            com.apple.android.music.utils.t0 r3 = (com.apple.android.music.utils.C4175t0) r3
            F r0 = r3.f51435a
            F r1 = r2.f51435a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            java.io.Serializable r2 = r2.f51436b
            java.io.Serializable r3 = r3.f51436b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            F r0 = r2.f51435a
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.io.Serializable r2 = r2.f51436b
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.io.Serializable r0 = r3.f51436b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MutablePair(first="
            r1.<init>(r2)
            F r3 = r3.f51435a
            r1.append(r3)
            java.lang.String r3 = ", second="
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
