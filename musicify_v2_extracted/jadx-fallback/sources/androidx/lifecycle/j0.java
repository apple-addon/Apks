package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.AbstractC2922u.b f31571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.AbstractC2922u f31572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f31573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<java.lang.Object> f31574d;

    public j0(androidx.lifecycle.AbstractC2922u.b r1, androidx.lifecycle.AbstractC2922u r2, Nj.C1709l r3, p308oi.a r4) {
            r0 = this;
            r0.<init>()
            r0.f31571a = r1
            r0.f31572b = r2
            r0.f31573c = r3
            r0.f31574d = r4
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r3, androidx.lifecycle.AbstractC2922u.a r4) {
            r2 = this;
            androidx.lifecycle.u$a$a r3 = androidx.lifecycle.AbstractC2922u.a.Companion
            r3.getClass()
            androidx.lifecycle.u$b r3 = r2.f31571a
            androidx.lifecycle.u$a r3 = androidx.lifecycle.AbstractC2922u.a.C0367a.c(r3)
            Nj.l r0 = r2.f31573c
            androidx.lifecycle.u r1 = r2.f31572b
            if (r4 != r3) goto L24
            r1.d(r2)
            oi.a<java.lang.Object> r2 = r2.f31574d
            java.lang.Object r2 = r2.invoke()     // Catch: java.lang.Throwable -> L1b
            goto L20
        L1b:
            r2 = move-exception
            ai.q$a r2 = p020ai.r.a(r2)
        L20:
            r0.resumeWith(r2)
            goto L38
        L24:
            androidx.lifecycle.u$a r3 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY
            if (r4 != r3) goto L38
            r1.d(r2)
            androidx.lifecycle.y r2 = new androidx.lifecycle.y
            r3 = 0
            r2.<init>(r3)
            ai.q$a r2 = p020ai.r.a(r2)
            r0.resumeWith(r2)
        L38:
            return
    }
}
