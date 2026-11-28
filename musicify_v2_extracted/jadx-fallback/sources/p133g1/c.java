package p133g1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58486a;

    public /* synthetic */ c(int r1) {
            r0 = this;
            r0.f58486a = r1
            r0.<init>()
            return
    }

    public static O1.d b() {
            O1.d r0 = new O1.d
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1, r1)
            return r0
    }

    public static final p129fi.a c(Qj.InterfaceC1833h r4, java.lang.Object r5, java.lang.Object r6, p150gi.c r7) {
            boolean r0 = r7 instanceof Qj.H
            if (r0 == 0) goto L13
            r0 = r7
            Qj.H r0 = (Qj.H) r0
            int r1 = r0.f15969c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15969c = r1
            goto L18
        L13:
            Qj.H r0 = new Qj.H
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f15968b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15969c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            java.lang.Object r6 = r0.f15967a
            p020ai.r.b(r7)
            goto L3f
        L31:
            p020ai.r.b(r7)
            r0.f15967a = r6
            r0.f15969c = r3
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L3f
            return r1
        L3f:
            Rj.a r4 = new Rj.a
            r4.<init>(r6)
            throw r4
    }

    public static void d(java.lang.String r0, boolean r1) {
            if (r1 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
    }

    public static void e(int r0) {
            if (r0 < 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
    }

    public static void f(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            throw r0
    }

    public static void g(java.lang.String r0, boolean r1) {
            if (r1 == 0) goto L3
            return
        L3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
    }

    public static final void h(p291o1.H r3) {
            r3.Z1()     // Catch: java.lang.Exception -> L4
            return
        L4:
            r3 = move-exception
            java.lang.String r0 = r3.getMessage()
            if (r0 != 0) goto Ld
            java.lang.String r0 = ""
        Ld:
            java.lang.String r1 = "mViewFlags"
            r2 = 0
            boolean r1 = Gj.A.F(r0, r1, r2)
            if (r1 != 0) goto L20
            java.lang.String r1 = "LayoutNode"
            boolean r0 = Gj.A.F(r0, r1, r2)
            if (r0 == 0) goto L1f
            goto L20
        L1f:
            throw r3
        L20:
            return
    }

    public static final long i(android.view.KeyEvent r2) {
            int r2 = r2.getKeyCode()
            long r0 = E1.M.b(r2)
            return r0
    }

    public static final int j(android.view.KeyEvent r1) {
            int r1 = r1.getAction()
            if (r1 == 0) goto Lc
            r0 = 1
            if (r1 == r0) goto Lb
            r1 = 0
            return r1
        Lb:
            return r0
        Lc:
            r1 = 2
            return r1
    }

    public static boolean k() {
            r0 = 0
            java.lang.String r1 = "android.app.Application"
            r2 = 0
            java.lang.Class.forName(r1, r0, r2)     // Catch: java.lang.Exception -> L8
            r0 = 1
        L8:
            return r0
    }

    public static final boolean l(p426uj.AbstractC6333z r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            uj.o0 r1 = r1.K0()
            boolean r0 = r1 instanceof wj.i
            if (r0 != 0) goto L1e
            boolean r0 = r1 instanceof p426uj.AbstractC6327t
            if (r0 == 0) goto L1c
            uj.t r1 = (p426uj.AbstractC6327t) r1
            uj.H r1 = r1.O0()
            boolean r1 = r1 instanceof wj.i
            if (r1 == 0) goto L1c
            goto L1e
        L1c:
            r1 = 0
            return r1
        L1e:
            r1 = 1
            return r1
    }

    public static final void m(p291o1.InterfaceC5565h r1, p308oi.l r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            z0.E1 r0 = p312p1.C5675o0.f67965g
            java.lang.Object r1 = p291o1.C5567i.a(r1, r0)
            V0.I r1 = (V0.I) r1
            Y0.e r0 = r1.c()
            r2.invoke(r0)     // Catch: java.lang.Throwable -> L18
            r1.a(r0)
            return
        L18:
            r2 = move-exception
            r1.a(r0)
            throw r2
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f58486a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.p0()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.H4 r2 = com.google.android.gms.internal.measurement.H4.f53450b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.G4 r2 = (com.google.android.gms.internal.measurement.G4) r2
            boolean r2 = r2.b()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
