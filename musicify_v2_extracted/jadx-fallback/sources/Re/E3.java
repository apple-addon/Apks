package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class E3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.F3 f17240a;

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            Re.F3 r7 = r7.f17240a
            Re.C3 r0 = r7.f17258c
            java.lang.Object r1 = r0.f17211b
            Re.B3 r1 = (Re.B3) r1
            r1.g()
            java.lang.Object r0 = r0.f17211b
            Re.B3 r0 = (Re.B3) r0
            Re.m0 r1 = r0.j()
            java.lang.String r2 = "Application going to the background"
            Re.o0 r1 = r1.f17997y
            r1.b(r2)
            Re.x0 r1 = r0.d()
            Re.w0 r1 = r1.f18190V
            r2 = 1
            r1.a(r2)
            r0.g()
            r0.f17191d = r2
            Re.R0 r1 = r0.f18141a
            Re.j r3 = r1.f17595g
            boolean r3 = r3.t()
            if (r3 != 0) goto L40
            long r3 = r7.f17257b
            Re.H3 r5 = r0.f17193f
            r6 = 0
            r5.a(r3, r6, r6)
            Re.G3 r3 = r5.f17294c
            r3.a()
        L40:
            Re.m0 r3 = r0.j()
            long r4 = r7.f17256a
            java.lang.Long r7 = java.lang.Long.valueOf(r4)
            Re.o0 r3 = r3.f17996x
            java.lang.String r4 = "Application backgrounded at: timestamp_millis"
            r3.a(r7, r4)
            Re.I1 r7 = r0.h()
            r7.g()
            r7.n()
            Re.R0 r7 = r7.f18141a
            Re.K2 r3 = J3.C1344j.d(r7)
            boolean r4 = r3.y()
            if (r4 != 0) goto L68
            goto L75
        L68:
            Re.o4 r3 = r3.e()
            int r3 = r3.n0()
            r4 = 242600(0x3b3a8, float:3.39955E-40)
            if (r3 < r4) goto L85
        L75:
            Re.K2 r7 = J3.C1344j.d(r7)
            Re.k4 r2 = r7.B(r2)
            Re.b3 r3 = new Re.b3
            r3.<init>(r7, r2)
            r7.t(r3)
        L85:
            Re.S<java.lang.Boolean> r7 = Re.I.f17331R0
            r2 = 0
            Re.j r3 = r1.f17595g
            boolean r7 = r3.r(r2, r7)
            if (r7 == 0) goto Lc5
            Re.o4 r7 = r0.e()
            android.content.Context r2 = r1.f17583a
            java.lang.String r4 = r2.getPackageName()
            java.lang.String r5 = r3.f17897c
            boolean r7 = r7.k0(r4, r5)
            if (r7 == 0) goto La5
            r2 = 1000(0x3e8, double:4.94E-321)
            goto Laf
        La5:
            java.lang.String r7 = r2.getPackageName()
            Re.S<java.lang.Long> r2 = Re.I.f17304E
            long r2 = r3.n(r7, r2)
        Laf:
            Re.m0 r7 = r0.j()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            Re.o0 r7 = r7.f17987H
            java.lang.String r4 = "[sgtm] Scheduling batch upload with minimum latency in millis"
            r7.a(r0, r4)
            Re.z2 r7 = r1.r()
            r7.p(r2)
        Lc5:
            return
    }
}
