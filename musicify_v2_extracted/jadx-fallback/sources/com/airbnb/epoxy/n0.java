package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.ViewGroup f37506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.ViewStub f37507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37508c;

    public n0(android.view.ViewGroup r2, android.view.ViewStub r3, int r4) {
            r1 = this;
            java.lang.String r0 = "viewStub"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f37506a = r2
            r1.f37507b = r3
            r1.f37508c = r4
            return
    }

    public final void a() {
            r3 = this;
            android.view.ViewGroup r0 = r3.f37506a
            int r3 = r3.f37508c
            android.view.View r1 = r0.getChildAt(r3)
            if (r1 == 0) goto Le
            r0.removeView(r1)
            return
        Le:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "No view exists at position "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }
}
