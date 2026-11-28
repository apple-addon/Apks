package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements Dh.g, C3.C1004w.a, Tf.e, p521zg.a.InterfaceC0924a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4123a;

    public /* synthetic */ k(int r1) {
            r0 = this;
            r0.f4123a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ k(J3.InterfaceC1328b.a r1, p509z3.D r2) {
            r0 = this;
            r1 = 1
            r0.f4123a = r1
            r0.<init>()
            return
    }

    public static java.lang.String b(long r0, java.lang.String r2, java.lang.StringBuilder r3) {
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
            return r0
    }

    public static java.lang.String c(java.lang.StringBuilder r0, java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0.append(r1)
            r0.append(r2)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public static void d(int r0, java.util.HashMap r1, java.lang.String r2, int r3, java.lang.String r4) {
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.put(r2, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1.put(r4, r0)
            return
    }

    public static void e(int r0, p506z0.InterfaceC6988n r1, p291o1.InterfaceC5563g.a.b r2, p506z0.InterfaceC6988n r3, p291o1.InterfaceC5563g.a.C0784a r4) {
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            p506z0.H1.a(r1, r0, r2)
            p506z0.H1.b(r3, r4)
            return
    }

    public static void f(Re.c4 r1) {
            Re.O0 r0 = r1.k()
            r0.g()
            r1.j0()
            return
    }

    public static void g(p506z0.C6994q r0, boolean r1, boolean r2, boolean r3) {
            r0.Y(r1)
            r0.Y(r2)
            r0.Y(r3)
            return
    }

    @Override // p521zg.a.InterfaceC0924a
    public java.lang.Object a(android.util.JsonReader r1) {
            r0 = this;
            yg.s r0 = p521zg.a.a(r1)
            return r0
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r2) {
            r1 = this;
            int r1 = r1.f4123a
            switch(r1) {
                case 0: goto L20;
                default: goto L5;
            }
        L5:
            z3.v r2 = (p509z3.C7058v) r2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r0 = r2.f86981a
            r1.append(r0)
            java.lang.String r0 = ": "
            r1.append(r0)
            java.lang.String r2 = r2.f86982b
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            return r1
        L20:
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            com.apple.android.mediaservices.utils.b r1 = new com.apple.android.mediaservices.utils.b
            r1.<init>(r2)
            return r1
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
