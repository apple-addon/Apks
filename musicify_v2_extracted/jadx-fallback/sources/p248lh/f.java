package p248lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Dh.e, Rf.q, p522zh.o, p104ee.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f64508a;

    public f() {
            r1 = this;
            r1.<init>()
            V0.b r0 = new V0.b
            r0.<init>()
            r1.f64508a = r0
            return
    }

    public /* synthetic */ f(java.lang.Object r1) {
            r0 = this;
            r0.f64508a = r1
            r0.<init>()
            return
    }

    @Override // p522zh.o
    public void a(Ah.b r3) {
            r2 = this;
            java.lang.String r0 = "d"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r2 = r2.f64508a
            Nj.l r2 = (Nj.C1709l) r2
            M0.s r0 = new M0.s
            r1 = 10
            r0.<init>(r3, r1)
            r2.u(r0)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r2 = r2.f64508a
            E8.e r2 = (E8.e) r2
            s8.a r2 = r2.f3271d
            E8.i r0 = new E8.i
            java.lang.String r3 = r3.getMessage()
            java.lang.String r1 = "DownloadManagerV3 "
            java.lang.String r3 = A.b.e(r1, r3)
            r0.<init>(r3)
            r2.getClass()
            r0.getMessage()
            p080dc.c.c(r0)
            return
    }

    @Override // p104ee.a
    public void b(android.graphics.Bitmap r2) {
            r1 = this;
            java.lang.Object r1 = r1.f64508a
            ee.r r1 = (p104ee.r) r1
            r0 = 3
            r1.c(r2, r0)
            return
    }

    @Override // Rf.s
    public java.lang.Object o() {
            r0 = this;
            java.lang.Object r0 = r0.f64508a
            android.content.Context r0 = (android.content.Context) r0
            return r0
    }

    @Override // p522zh.o
    public void onError(java.lang.Throwable r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f64508a
            Nj.l r1 = (Nj.C1709l) r1
            boolean r0 = r1.isActive()
            if (r0 == 0) goto L17
            ai.q$a r2 = p020ai.r.a(r2)
            r1.resumeWith(r2)
            return
        L17:
            r2.getMessage()
            return
    }

    @Override // p522zh.o, Ve.g
    public void onSuccess(java.lang.Object r2) {
            r1 = this;
            java.lang.String r0 = "t"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f64508a
            Nj.l r1 = (Nj.C1709l) r1
            boolean r0 = r1.isActive()
            if (r0 == 0) goto L12
            r1.resumeWith(r2)
        L12:
            return
    }
}
