package B5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p245le.InterfaceC5409n, Jd.b, p405tg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f898b;

    public /* synthetic */ c(Ee.d r1, Xd.e r2) {
            r0 = this;
            r1 = 1
            r0.f897a = r1
            r0.<init>()
            r0.f898b = r2
            return
    }

    public c(androidx.work.impl.WorkDatabase r2) {
            r1 = this;
            r0 = 4
            r1.f897a = r0
            java.lang.String r0 = "workDatabase"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f898b = r2
            return
    }

    public /* synthetic */ c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f897a = r2
            r0.f898b = r1
            r0.<init>()
            return
    }

    @Override // p405tg.a
    public void a(android.os.Bundle r3) {
            r2 = this;
            java.lang.Object r2 = r2.f898b
            mg.a r2 = (p267mg.a) r2
            java.lang.String r0 = "clx"
            java.lang.String r1 = "_ae"
            r2.a(r0, r1, r3)
            return
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            r0 = 1
            java.lang.Object r1 = r7.f898b
            int r7 = r7.f897a
            switch(r7) {
                case 1: goto L57;
                default: goto L8;
            }
        L8:
            Le.o r8 = (Le.o) r8
            Ve.l r9 = (Ve.l) r9
            Pe.a r1 = (Pe.C1817a) r1
            r1.getClass()
            je.d[] r7 = r8.n()
            je.d r2 = Pe.C.f15400a
            r3 = 0
            if (r7 == 0) goto L1c
            int r4 = r7.length
            goto L1d
        L1c:
            r4 = r3
        L1d:
            r5 = r3
        L1e:
            if (r5 >= r4) goto L2d
            r6 = r7[r5]
            boolean r6 = p283ne.C5537l.a(r6, r2)
            if (r6 == 0) goto L2b
            if (r5 < 0) goto L2d
            goto L2e
        L2b:
            int r5 = r5 + r0
            goto L1e
        L2d:
            r0 = r3
        L2e:
            Le.n r7 = r8.f11702h0
            if (r0 == 0) goto L44
            Le.v r7 = r7.f11698a
            Le.w r8 = r7.f11721a
            r8.r()
            Le.h r7 = r7.a()
            java.lang.String r8 = r1.f62868b
            android.location.Location r7 = r7.w0(r8)
            goto L53
        L44:
            Le.v r7 = r7.f11698a
            Le.w r8 = r7.f11721a
            r8.r()
            Le.h r7 = r7.a()
            android.location.Location r7 = r7.l()
        L53:
            r9.b(r7)
            return
        L57:
            Ee.t r8 = (Ee.t) r8
            Ve.l r9 = (Ve.l) r9
            Ee.c r7 = new Ee.c
            r7.<init>(r9)
            android.os.IInterface r8 = r8.z()
            Ee.v r8 = (Ee.v) r8
            Xd.e r1 = (Xd.e) r1
            android.os.Parcel r9 = r8.s()
            int r0 = Ee.q.f3384a
            r9.writeStrongBinder(r7)
            Ee.q.c(r9, r1)
            r7 = 2
            r8.A(r9, r7)
            return
    }

    @Override // Zh.a
    public java.lang.Object get() {
            r1 = this;
            java.lang.Object r1 = r1.f898b
            Jd.c r1 = (Jd.c) r1
            java.lang.Object r1 = r1.f9321a
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r1 = r1.getPackageName()
            if (r1 == 0) goto Lf
            return r1
        Lf:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "Cannot return null from a non-@Nullable @Provides method"
            r1.<init>(r0)
            throw r1
    }
}
