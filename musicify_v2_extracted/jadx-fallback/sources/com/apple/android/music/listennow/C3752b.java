package com.apple.android.music.listennow;

/* JADX INFO: renamed from: com.apple.android.music.listennow.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3752b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f45216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p200j8.B f45217b;

    public C3752b(boolean r1, p200j8.B r2) {
            r0 = this;
            r0.<init>()
            r0.f45216a = r1
            r0.f45217b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.listennow.C3752b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.listennow.b r5 = (com.apple.android.music.listennow.C3752b) r5
            boolean r1 = r5.f45216a
            boolean r3 = r4.f45216a
            if (r3 == r1) goto L13
            return r2
        L13:
            j8.B r4 = r4.f45217b
            j8.B r5 = r5.f45217b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            boolean r0 = r1.f45216a
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            j8.B r1 = r1.f45217b
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ListenNowConfig(isMotionEnabled="
            r0.<init>(r1)
            boolean r1 = r2.f45216a
            r0.append(r1)
            java.lang.String r1 = ", concertLocation="
            r0.append(r1)
            j8.B r2 = r2.f45217b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
