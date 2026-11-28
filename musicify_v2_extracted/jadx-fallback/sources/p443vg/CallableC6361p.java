package p443vg;

/* JADX INFO: renamed from: vg.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC6361p implements java.util.concurrent.Callable<Ve.k<java.lang.Void>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f77827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Throwable f77828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Thread f77829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dg.h f77830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p443vg.u f77831e;

    public CallableC6361p(p443vg.u r1, long r2, java.lang.Throwable r4, java.lang.Thread r5, Dg.h r6) {
            r0 = this;
            r0.<init>()
            r0.f77831e = r1
            r0.f77827a = r2
            r0.f77828b = r4
            r0.f77829c = r5
            r0.f77830d = r6
            return
    }

    @Override // java.util.concurrent.Callable
    public final Ve.k<java.lang.Void> call() throws java.lang.Exception {
            r17 = this;
            r0 = r17
            r1 = 1000(0x3e8, double:4.94E-321)
            long r3 = r0.f77827a
            long r1 = r3 / r1
            vg.u r5 = r0.f77831e
            java.lang.String r6 = r5.e()
            r7 = 0
            if (r6 != 0) goto L16
            Ve.F r0 = Ve.n.e(r7)
            return r0
        L16:
            vg.A r8 = r5.f77840c
            r8.getClass()
            java.lang.String r9 = r8.f77743a     // Catch: java.io.IOException -> L2c
            Bg.g r8 = r8.f77744b     // Catch: java.io.IOException -> L2c
            r8.getClass()     // Catch: java.io.IOException -> L2c
            java.io.File r10 = new java.io.File     // Catch: java.io.IOException -> L2c
            java.io.File r8 = r8.f1436c     // Catch: java.io.IOException -> L2c
            r10.<init>(r8, r9)     // Catch: java.io.IOException -> L2c
            r10.createNewFile()     // Catch: java.io.IOException -> L2c
        L2c:
            vg.S r11 = r5.f77849m
            r11.getClass()
            java.lang.String r8 = "FirebaseCrashlytics"
            r9 = 2
            android.util.Log.isLoggable(r8, r9)
            xg.c r15 = new xg.c
            bi.y r8 = p042bi.y.f36259a
            r15.<init>(r6, r1, r8)
            java.lang.String r14 = "crash"
            r16 = 1
            java.lang.Throwable r12 = r0.f77828b
            java.lang.Thread r13 = r0.f77829c
            r11.e(r12, r13, r14, r15, r16)
            r5.d(r3)
            Dg.h r1 = r0.f77830d
            r2 = 0
            r5.b(r2, r1, r2)
            vg.g r2 = new vg.g
            r2.<init>()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            java.lang.String r2 = r2.f77816a
            r5.c(r2, r3)
            vg.E r2 = r5.f77839b
            boolean r2 = r2.b()
            if (r2 != 0) goto L6b
            Ve.F r0 = Ve.n.e(r7)
            return r0
        L6b:
            java.util.concurrent.atomic.AtomicReference<Ve.l<Dg.d>> r1 = r1.f2888i
            java.lang.Object r1 = r1.get()
            Ve.l r1 = (Ve.l) r1
            Ve.F r1 = r1.f24187a
            wg.i r2 = r5.f77842e
            wg.b r2 = r2.f82338a
            vg.o r3 = new vg.o
            r3.<init>(r0, r6)
            Ve.k r0 = r1.q(r2, r3)
            return r0
    }
}
