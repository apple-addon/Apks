package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2925x extends androidx.lifecycle.AbstractC2923v implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.AbstractC2922u f31597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f31598b;

    public C2925x(androidx.lifecycle.AbstractC2922u r2, p108ei.e r3) {
            r1 = this;
            java.lang.String r0 = "coroutineContext"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f31597a = r2
            r1.f31598b = r3
            androidx.lifecycle.u$b r1 = r2.b()
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r1 != r2) goto L18
            r1 = 0
            Nj.C1727u0.e(r3, r1)
        L18:
            return
    }

    @Override // Nj.G
    public final p108ei.e getCoroutineContext() {
            r0 = this;
            ei.e r0 = r0.f31598b
            return r0
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r2, androidx.lifecycle.AbstractC2922u.a r3) {
            r1 = this;
            androidx.lifecycle.u r2 = r1.f31597a
            androidx.lifecycle.u$b r3 = r2.b()
            androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            int r3 = r3.compareTo(r0)
            if (r3 > 0) goto L17
            r2.d(r1)
            r2 = 0
            ei.e r1 = r1.f31598b
            Nj.C1727u0.e(r1, r2)
        L17:
            return
    }
}
