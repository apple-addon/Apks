package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements androidx.lifecycle.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.recyclerview.widget.RecyclerView.t f37496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.airbnb.epoxy.C3224a f37497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.ref.WeakReference<android.content.Context> f37498c;

    public j0(android.content.Context r2, androidx.recyclerview.widget.RecyclerView.t r3, com.airbnb.epoxy.C3224a r4) {
            r1 = this;
            java.lang.String r0 = "viewPool"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f37496a = r3
            r1.f37497b = r4
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r2)
            r1.f37498c = r3
            return
    }

    @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_DESTROY)
    public final void onContextDestroyed() {
            r2 = this;
            com.airbnb.epoxy.a r0 = r2.f37497b
            r0.getClass()
            java.lang.ref.WeakReference<android.content.Context> r1 = r2.f37498c
            java.lang.Object r1 = r1.get()
            android.content.Context r1 = (android.content.Context) r1
            boolean r1 = com.airbnb.epoxy.C3225b.a(r1)
            if (r1 == 0) goto L1d
            androidx.recyclerview.widget.RecyclerView$t r1 = r2.f37496a
            r1.a()
            java.util.ArrayList<com.airbnb.epoxy.j0> r0 = r0.f37460a
            r0.remove(r2)
        L1d:
            return
    }
}
