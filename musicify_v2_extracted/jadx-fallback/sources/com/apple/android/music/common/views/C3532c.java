package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3532c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.f f42564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f42565b;

    public /* synthetic */ C3532c(androidx.recyclerview.widget.RecyclerView.f r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f42564a = r1
            r0.f42565b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r6 = r6 + r5
        Ld:
            if (r5 >= r6) goto L27
            if (r5 < 0) goto L24
            androidx.recyclerview.widget.RecyclerView$f r0 = r4.f42564a
            int r1 = r0.d()
            if (r5 >= r1) goto L24
            long r0 = r0.e(r5)
            long r2 = r4.f42565b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L24
            goto L28
        L24:
            int r5 = r5 + 1
            goto Ld
        L27:
            r5 = -1
        L28:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            return r4
    }
}
