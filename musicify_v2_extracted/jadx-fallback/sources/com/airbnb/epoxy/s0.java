package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s0 implements java.util.Iterator<android.view.View>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewGroup f37538b;

    public s0(android.view.ViewGroup r1) {
            r0 = this;
            r0.<init>()
            r0.f37538b = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f37537a
            android.view.ViewGroup r1 = r1.f37538b
            int r1 = r1.getChildCount()
            if (r0 >= r1) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final android.view.View next() {
            r2 = this;
            int r0 = r2.f37537a
            int r1 = r0 + 1
            r2.f37537a = r1
            android.view.ViewGroup r2 = r2.f37538b
            android.view.View r2 = r2.getChildAt(r0)
            if (r2 == 0) goto Lf
            return r2
        Lf:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            r2.<init>()
            throw r2
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            int r0 = r1.f37537a
            int r0 = r0 + (-1)
            r1.f37537a = r0
            android.view.ViewGroup r1 = r1.f37538b
            r1.removeViewAt(r0)
            return
    }
}
