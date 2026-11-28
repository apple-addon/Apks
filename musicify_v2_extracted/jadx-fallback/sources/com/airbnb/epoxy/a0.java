package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends androidx.recyclerview.widget.RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37461a;

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void a() {
            r1 = this;
            boolean r1 = r1.f37461a
            if (r1 == 0) goto L5
            return
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot notify item changes directly. Call `requestModelBuild` instead."
            r1.<init>(r0)
            throw r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void b(int r1, int r2) {
            r0 = this;
            r0.a()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void c(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.a()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void d(int r1, int r2) {
            r0 = this;
            r0.a()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void e(int r1, int r2) {
            r0 = this;
            r0.a()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void f(int r1, int r2) {
            r0 = this;
            r0.a()
            return
    }
}
