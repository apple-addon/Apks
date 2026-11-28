package p268mh;

/* JADX INFO: renamed from: mh.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5523u extends O0.i.c implements p291o1.InterfaceC5565h, p291o1.InterfaceC5584t, p291o1.A, p291o1.r, p291o1.L0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final p268mh.C5510g f65602L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f65603M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p268mh.C5525w f65604Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p268mh.E f65605T;

    public C5523u(p268mh.C5525w r2, float r3) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            mh.g r0 = new mh.g
            r0.<init>()
            r1.f65602L = r0
            z0.z0 r0 = r0.f65556c
            r0.o(r3)
            r1.f65603M = r3
            r1.f65604Q = r2
            return
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p291o1.r
    public final void i(p291o1.H r6) {
            r5 = this;
            mh.g r0 = r5.f65602L
            r1 = 0
            r2 = 1
            r0.f65560g = r2     // Catch: java.lang.Throwable -> L49
            boolean r3 = r5.f14366H     // Catch: java.lang.Throwable -> L49
            if (r3 != 0) goto Ld
            r0.f65560g = r1
            return
        Ld:
            X0.a r3 = r6.f66522a     // Catch: java.lang.Throwable -> L49
            long r3 = r3.c()     // Catch: java.lang.Throwable -> L49
            float r3 = U0.f.c(r3)     // Catch: java.lang.Throwable -> L49
            int r3 = p347qi.a.b(r3)     // Catch: java.lang.Throwable -> L49
            if (r3 < r2) goto L4b
            z0.E1 r2 = p312p1.C5675o0.f67965g     // Catch: java.lang.Throwable -> L49
            java.lang.Object r5 = p291o1.C5567i.a(r5, r2)     // Catch: java.lang.Throwable -> L49
            V0.I r5 = (V0.I) r5     // Catch: java.lang.Throwable -> L49
            Y0.e r2 = r0.a()     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L34
            boolean r3 = r2.f26559s     // Catch: java.lang.Throwable -> L49
            if (r3 != 0) goto L30
            goto L31
        L30:
            r2 = 0
        L31:
            if (r2 == 0) goto L34
            goto L3d
        L34:
            Y0.e r2 = r5.c()     // Catch: java.lang.Throwable -> L49
            z0.C0 r5 = r0.f65559f     // Catch: java.lang.Throwable -> L49
            r5.setValue(r2)     // Catch: java.lang.Throwable -> L49
        L3d:
            Ba.a0 r5 = new Ba.a0     // Catch: java.lang.Throwable -> L49
            r5.<init>(r6, r2)     // Catch: java.lang.Throwable -> L49
            X0.e.t0(r6, r2, r5)     // Catch: java.lang.Throwable -> L49
            Y0.g.a(r6, r2)     // Catch: java.lang.Throwable -> L49
            goto L4e
        L49:
            r5 = move-exception
            goto L51
        L4b:
            p133g1.c.h(r6)     // Catch: java.lang.Throwable -> L49
        L4e:
            r0.f65560g = r1
            return
        L51:
            r0.f65560g = r1
            throw r5
    }

    @Override // p291o1.A
    public final void j(p252m1.A r9) {
            r8 = this;
            mh.g r0 = r8.f65602L
            java.lang.String r1 = "coordinates"
            kotlin.jvm.internal.l.g(r9, r1)
            M0.g r1 = M0.g.a.a()
            if (r1 == 0) goto L12
            oi.l r2 = r1.e()
            goto L13
        L12:
            r2 = 0
        L13:
            M0.g r3 = M0.g.a.b(r1)
            long r4 = r0.b()     // Catch: java.lang.Throwable -> L68
            r6 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r4 = r4 & r6
            r6 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L62
            boolean r4 = r8.f14366H     // Catch: java.lang.Throwable -> L68
            if (r4 != 0) goto L2f
            goto L62
        L2f:
            r4 = 0
            long r4 = r9.y(r4)     // Catch: java.lang.Throwable -> L68
            r0.getClass()     // Catch: java.lang.Throwable -> L68
            U0.c r6 = new U0.c     // Catch: java.lang.Throwable -> L68
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L68
            z0.C0 r4 = r0.f65554a     // Catch: java.lang.Throwable -> L68
            r4.setValue(r6)     // Catch: java.lang.Throwable -> L68
            long r4 = r9.a()     // Catch: java.lang.Throwable -> L68
            long r4 = O1.m.c(r4)     // Catch: java.lang.Throwable -> L68
            U0.f r9 = new U0.f     // Catch: java.lang.Throwable -> L68
            r9.<init>(r4)     // Catch: java.lang.Throwable -> L68
            z0.C0 r4 = r0.f65555b     // Catch: java.lang.Throwable -> L68
            r4.setValue(r9)     // Catch: java.lang.Throwable -> L68
            z0.E1 r9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f     // Catch: java.lang.Throwable -> L68
            java.lang.Object r8 = p291o1.C5567i.a(r8, r9)     // Catch: java.lang.Throwable -> L68
            android.view.View r8 = (android.view.View) r8     // Catch: java.lang.Throwable -> L68
            android.view.WindowId r8 = r8.getWindowId()     // Catch: java.lang.Throwable -> L68
            r0.f65557d = r8     // Catch: java.lang.Throwable -> L68
        L62:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L68
            M0.g.a.d(r1, r3, r2)
            return
        L68:
            r8 = move-exception
            M0.g.a.d(r1, r3, r2)
            throw r8
    }

    @Override // O0.i.c
    public final void j2() {
            r4 = this;
            mh.w r0 = r4.f65604Q
            r0.getClass()
            java.lang.String r1 = "area"
            mh.g r2 = r4.f65602L
            kotlin.jvm.internal.l.g(r2, r1)
            M0.q<mh.g> r0 = r0.f65610a
            r0.add(r2)
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = p291o1.C5567i.a(r4, r0)
            android.content.Context r0 = (android.content.Context) r0
        L19:
            boolean r1 = r0 instanceof p089e.i
            r2 = 0
            if (r1 == 0) goto L21
            e.i r0 = (p089e.i) r0
            goto L32
        L21:
            boolean r1 = r0 instanceof android.content.ContextWrapper
            if (r1 == 0) goto L31
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r0 = r0.getBaseContext()
            java.lang.String r1 = "getBaseContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            goto L19
        L31:
            r0 = r2
        L32:
            if (r0 != 0) goto L35
            goto L42
        L35:
            Nj.G r1 = r4.f2()
            mh.v r3 = new mh.v
            r3.<init>(r0, r4, r2)
            r0 = 3
            Nj.C1699g.c(r1, r2, r2, r3, r0)
        L42:
            mh.t r0 = new mh.t
            r0.<init>(r4)
            z0.E1 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
            java.lang.Object r1 = p291o1.C5567i.a(r4, r1)
            android.view.View r1 = (android.view.View) r1
            mh.D r2 = new mh.D
            r2.<init>(r0)
            android.view.ViewTreeObserver r0 = r1.getViewTreeObserver()
            r0.addOnPreDrawListener(r2)
            mh.E r3 = new mh.E
            r3.<init>(r0, r1, r2)
            r4.f65605T = r3
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r5 = this;
            mh.E r0 = r5.f65605T
            if (r0 == 0) goto L7
            r0.dispose()
        L7:
            mh.g r0 = r5.f65602L
            r0.getClass()
            U0.c r1 = new U0.c
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r1.<init>(r2)
            z0.C0 r4 = r0.f65554a
            r4.setValue(r1)
            U0.f r1 = new U0.f
            r1.<init>(r2)
            z0.C0 r2 = r0.f65555b
            r2.setValue(r1)
            r1 = 0
            r0.f65560g = r1
            Y0.e r1 = r0.a()
            if (r1 == 0) goto L39
            z0.E1 r2 = p312p1.C5675o0.f67965g
            java.lang.Object r2 = p291o1.C5567i.a(r5, r2)
            V0.I r2 = (V0.I) r2
            r2.a(r1)
        L39:
            z0.C0 r1 = r0.f65559f
            r2 = 0
            r1.setValue(r2)
            mh.w r5 = r5.f65604Q
            r5.getClass()
            M0.q<mh.g> r5 = r5.f65610a
            r5.remove(r0)
            return
    }

    @Override // O0.i.c
    public final void l2() {
            r4 = this;
            mh.g r4 = r4.f65602L
            r4.getClass()
            U0.c r0 = new U0.c
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r0.<init>(r1)
            z0.C0 r3 = r4.f65554a
            r3.setValue(r0)
            U0.f r0 = new U0.f
            r0.<init>(r1)
            z0.C0 r1 = r4.f65555b
            r1.setValue(r0)
            r0 = 0
            r4.f65560g = r0
            return
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(p291o1.AbstractC5558d0 r5) {
            r4 = this;
            boolean r0 = r4.f14366H
            if (r0 != 0) goto L5
            return
        L5:
            r0 = 0
            long r0 = r5.y(r0)
            mh.g r2 = r4.f65602L
            r2.getClass()
            U0.c r3 = new U0.c
            r3.<init>(r0)
            z0.C0 r0 = r2.f65554a
            r0.setValue(r3)
            long r0 = r5.a()
            long r0 = O1.m.c(r0)
            U0.f r5 = new U0.f
            r5.<init>(r0)
            z0.C0 r0 = r2.f65555b
            r0.setValue(r5)
            z0.E1 r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
            java.lang.Object r4 = p291o1.C5567i.a(r4, r5)
            android.view.View r4 = (android.view.View) r4
            android.view.WindowId r4 = r4.getWindowId()
            r2.f65557d = r4
            return
    }

    @Override // p291o1.L0
    public final java.lang.Object x() {
            r0 = this;
            mh.A r0 = p268mh.A.Source
            return r0
    }
}
