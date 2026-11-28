package p446w0;

/* JADX INFO: renamed from: w0.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6469o5 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f79560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V0.f0 f79561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f79562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f79563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K.M f79564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f79565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Q.k f79566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f79567h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f79568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f79569k;
    public final /* synthetic */ H0.h l;

    public C6469o5(O0.i r1, V0.f0 r2, long r3, float r5, K.M r6, boolean r7, Q.k r8, boolean r9, p308oi.a r10, float r11, H0.h r12) {
            r0 = this;
            r0.<init>()
            r0.f79560a = r1
            r0.f79561b = r2
            r0.f79562c = r3
            r0.f79563d = r5
            r0.f79564e = r6
            r0.f79565f = r7
            r0.f79566g = r8
            r0.f79567h = r9
            r0.f79568j = r10
            r0.f79569k = r11
            r0.l = r12
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r20 = this;
            r0 = r20
            r1 = r21
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r22
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = r2 & 3
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == r5) goto L17
            r3 = r6
            goto L18
        L17:
            r3 = r4
        L18:
            r2 = r2 & r6
            boolean r2 = r1.s(r2, r3)
            if (r2 == 0) goto Lce
            m1.o r2 = p446w0.W1.f78708a
            w0.k2 r2 = p446w0.C6438k2.f79316a
            O0.i r3 = r0.f79560a
            O0.i r7 = r3.d1(r2)
            long r2 = r0.f79562c
            float r5 = r0.f79563d
            long r9 = p446w0.C6455m5.e(r2, r5, r1)
            z0.E1 r2 = p312p1.C5675o0.f67966h
            java.lang.Object r2 = r1.y(r2)
            float r3 = r0.f79569k
            O1.c r2 = (O1.c) r2
            float r12 = r2.A1(r3)
            V0.f0 r8 = r0.f79561b
            K.M r11 = r0.f79564e
            O0.i r13 = p446w0.C6455m5.d(r7, r8, r9, r11, r12)
            r2 = 0
            r5 = 7
            r7 = 0
            w0.D3 r16 = p446w0.C3.a(r7, r5, r2, r4)
            Q.k r15 = r0.f79566g
            boolean r2 = r0.f79567h
            boolean r14 = r0.f79565f
            r18 = 0
            oi.a<kotlin.Unit> r3 = r0.f79568j
            r17 = r2
            r19 = r3
            O0.i r2 = Z.c.a(r13, r14, r15, r16, r17, r18, r19)
            O0.i r2 = Re.M.c(r2)
            O0.e r3 = O0.c.a.f14339a
            m1.a0 r3 = S.C2076l.d(r3, r6)
            int r5 = r1.K()
            z0.J0 r6 = r1.q()
            O0.i r2 = O0.h.c(r2, r1)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r1.k()
            if (r8 == 0) goto Lc9
            r1.G()
            boolean r8 = r1.g()
            if (r8 == 0) goto L91
            r1.H(r7)
            goto L94
        L91:
            r1.r()
        L94:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r7, r1)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r3, r1)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            boolean r6 = r1.g()
            if (r6 != 0) goto Lb4
            java.lang.Object r6 = r1.A()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 != 0) goto Lb7
        Lb4:
            F9.f.d(r5, r1, r5, r3)
        Lb7:
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r3, r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            H0.h r0 = r0.l
            r0.invoke(r1, r2)
            r1.u()
            goto Ld1
        Lc9:
            Nj.K.g()
            r0 = 0
            throw r0
        Lce:
            r1.I()
        Ld1:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
