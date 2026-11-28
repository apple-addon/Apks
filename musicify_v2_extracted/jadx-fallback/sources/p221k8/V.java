package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V implements p245le.InterfaceC5409n, Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62221a;

    public /* synthetic */ V(int r1) {
            r0 = this;
            r0.f62221a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ V(Fe.a r1) {
            r0 = this;
            r1 = 2
            r0.f62221a = r1
            r0.<init>()
            return
    }

    public static final java.lang.Object b(Zf.q r2, kotlin.coroutines.Continuation r3) {
            r0 = 1
            boolean r1 = r2.isDone()     // Catch: java.util.concurrent.ExecutionException -> L2e
            if (r1 == 0) goto Lc
            java.lang.Object r2 = T1.b.r(r2)     // Catch: java.util.concurrent.ExecutionException -> L2e
            return r2
        Lc:
            Nj.l r1 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r1.<init>(r0, r3)
            N5.x r3 = new N5.x
            r3.<init>(r2, r1, r0)
            T1.d r0 = T1.d.INSTANCE
            r2.o(r3, r0)
            T1.e r3 = new T1.e
            r3.<init>(r2)
            r1.u(r3)
            java.lang.Object r2 = r1.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
        L2e:
            r2 = move-exception
            java.lang.Throwable r2 = r2.getCause()
            if (r2 == 0) goto L36
            throw r2
        L36:
            ai.i r2 = new ai.i
            r2.<init>()
            java.lang.Class<kotlin.jvm.internal.l> r3 = kotlin.jvm.internal.l.class
            java.lang.String r3 = r3.getName()
            kotlin.jvm.internal.l.k(r2, r3)
            throw r2
    }

    public static final void c(p506z0.o1 r2, p506z0.InterfaceC6959c r3, int r4) {
        L0:
            int r0 = r2.f86107v
            if (r4 <= r0) goto L8
            int r1 = r2.f86106u
            if (r4 < r1) goto Lc
        L8:
            if (r0 != 0) goto Ld
            if (r4 != 0) goto Ld
        Lc:
            return
        Ld:
            r2.O()
            int r0 = r2.f86107v
            boolean r0 = r2.y(r0)
            if (r0 == 0) goto L1b
            r3.l()
        L1b:
            r2.j()
            goto L0
    }

    public static final void d(android.os.Bundle r1, androidx.fragment.app.ComponentCallbacksC2867o r2, java.lang.String r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "requestKey"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.fragment.app.G r2 = r2.getParentFragmentManager()
            r2.g0(r3, r1)
            return
    }

    public static final void e(androidx.fragment.app.ComponentCallbacksC2867o r3, java.lang.String r4, p308oi.p r5) {
            androidx.fragment.app.G r0 = r3.getParentFragmentManager()
            J3.g r1 = new J3.g
            r2 = 4
            r1.<init>(r5, r2)
            r0.h0(r4, r3, r1)
            return
    }

    public static final java.lang.Object f(p150gi.c r7) {
            ei.e r0 = r7.getContext()
            Nj.C1727u0.i(r0)
            kotlin.coroutines.Continuation r7 = com.apple.android.music.library3.W.c(r7)
            boolean r1 = r7 instanceof Uj.C2508g
            if (r1 == 0) goto L12
            Uj.g r7 = (Uj.C2508g) r7
            goto L13
        L12:
            r7 = 0
        L13:
            if (r7 != 0) goto L19
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L8c
        L19:
            Nj.C r1 = r7.f22927d
            boolean r2 = Uj.C2509h.c(r1, r0)
            r3 = 1
            if (r2 == 0) goto L2c
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r7.f22929f = r2
            r7.f13592c = r3
            r1.l0(r0, r7)
            goto L8a
        L2c:
            Nj.X0 r2 = new Nj.X0
            r2.<init>()
            ei.e r0 = r0.plus(r2)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r7.f22929f = r4
            r7.f13592c = r3
            r1.l0(r0, r7)
            boolean r0 = r2.f13595a
            if (r0 == 0) goto L8a
            Nj.e0 r0 = Nj.N0.a()
            bi.l<Nj.W<?>> r1 = r0.f13619d
            if (r1 == 0) goto L4f
            boolean r1 = r1.isEmpty()
            goto L50
        L4f:
            r1 = r3
        L50:
            if (r1 == 0) goto L53
            goto L82
        L53:
            long r1 = r0.f13617b
            r5 = 4294967296(0x100000000, double:2.121995791E-314)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 < 0) goto L60
            r1 = r3
            goto L61
        L60:
            r1 = 0
        L61:
            if (r1 == 0) goto L6d
            r7.f22929f = r4
            r7.f13592c = r3
            r0.A0(r7)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            goto L8c
        L6d:
            r0.D0(r3)
            r7.run()     // Catch: java.lang.Throwable -> L7d
        L73:
            boolean r1 = r0.M0()     // Catch: java.lang.Throwable -> L7d
            if (r1 != 0) goto L73
        L79:
            r0.z0(r3)
            goto L82
        L7d:
            r1 = move-exception
            r7.i(r1)     // Catch: java.lang.Throwable -> L85
            goto L79
        L82:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L8c
        L85:
            r7 = move-exception
            r0.z0(r3)
            throw r7
        L8a:
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
        L8c:
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            if (r7 != r0) goto L91
            return r7
        L91:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            int r0 = r0.f62221a
            switch(r0) {
                case 4: goto L12;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r0 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.L4 r0 = (com.google.android.gms.internal.measurement.L4) r0
            java.lang.String r0 = r0.g0()
            return r0
        L12:
            com.google.android.gms.internal.measurement.L5 r0 = com.google.android.gms.internal.measurement.L5.f53551b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.P5 r0 = (com.google.android.gms.internal.measurement.P5) r0
            boolean r0 = r0.e()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            Fe.g r3 = (Fe.g) r3
            Ve.l r4 = (Ve.l) r4
            android.os.IInterface r2 = r3.z()
            Fe.e r2 = (Fe.e) r2
            Fe.h r3 = new Fe.h
            r3.<init>(r4)
            android.os.Parcel r4 = android.os.Parcel.obtain()
            java.lang.String r0 = "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService"
            r4.writeInterfaceToken(r0)
            int r0 = Fe.d.f4400a
            r4.writeStrongBinder(r3)
            android.os.Parcel r3 = android.os.Parcel.obtain()
            android.os.IBinder r2 = r2.f4401f     // Catch: java.lang.Throwable -> L32
            r0 = 0
            r1 = 1
            r2.transact(r1, r4, r3, r0)     // Catch: java.lang.Throwable -> L32
            r3.readException()     // Catch: java.lang.Throwable -> L32
            r4.recycle()
            r3.recycle()
            return
        L32:
            r2 = move-exception
            r4.recycle()
            r3.recycle()
            throw r2
    }
}
