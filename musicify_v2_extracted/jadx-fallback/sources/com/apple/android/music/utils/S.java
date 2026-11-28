package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class S implements com.apple.android.music.utils.V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f51168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<p496yb.d, kotlin.Unit> f51169b;

    public S(java.lang.String r1, p308oi.l<? super p496yb.d, kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.f51168a = r1
            r0.f51169b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.utils.S
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.utils.S r5 = (com.apple.android.music.utils.S) r5
            java.lang.String r1 = r5.f51168a
            java.lang.String r3 = r4.f51168a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            oi.l<yb.d, kotlin.Unit> r4 = r4.f51169b
            oi.l<yb.d, kotlin.Unit> r5 = r5.f51169b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f51168a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            oi.l<yb.d, kotlin.Unit> r1 = r1.f51169b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Show(url="
            r0.<init>(r1)
            java.lang.String r1 = r2.f51168a
            r0.append(r1)
            java.lang.String r1 = ", dialogActionCallback="
            r0.append(r1)
            oi.l<yb.d, kotlin.Unit> r2 = r2.f51169b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
