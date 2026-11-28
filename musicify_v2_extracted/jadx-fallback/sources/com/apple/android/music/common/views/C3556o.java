package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3556o extends androidx.recyclerview.widget.RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.f<java.lang.Object> f42618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.C3532c f42619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42620c;

    public C3556o(androidx.recyclerview.widget.RecyclerView.f r1, com.apple.android.music.common.views.C3532c r2, long r3, Nj.C1709l r5) {
            r0 = this;
            r0.f42618a = r1
            r0.f42619b = r2
            r0.f42620c = r5
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void a() {
            r2 = this;
            androidx.recyclerview.widget.RecyclerView$f<java.lang.Object> r0 = r2.f42618a
            int r0 = r0.d()
            r1 = 0
            r2.g(r1, r0)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void b(int r1, int r2) {
            r0 = this;
            r0.g(r1, r2)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void d(int r1, int r2) {
            r0 = this;
            r0.g(r1, r2)
            return
    }

    public final void g(int r2, int r3) {
            r1 = this;
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.android.music.common.views.c r0 = r1.f42619b
            java.lang.Object r2 = r0.invoke(r2, r3)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 < 0) goto L24
            androidx.recyclerview.widget.RecyclerView$f<java.lang.Object> r3 = r1.f42618a
            r3.v(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            Nj.l r1 = r1.f42620c
            r1.resumeWith(r2)
        L24:
            return
    }
}
