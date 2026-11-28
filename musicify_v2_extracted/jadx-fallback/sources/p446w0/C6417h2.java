package p446w0;

/* JADX INFO: renamed from: w0.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6417h2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f79198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f79199b;

    public C6417h2(H0.h r1, H0.h r2) {
            r0 = this;
            r0.<init>()
            r0.f79198a = r1
            r0.f79199b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r10 = this;
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            r0 = r12 & 3
            r1 = 1
            r2 = 2
            r3 = 0
            if (r0 == r2) goto L11
            r0 = r1
            goto L12
        L11:
            r0 = r3
        L12:
            r12 = r12 & r1
            boolean r12 = r11.s(r12, r0)
            if (r12 == 0) goto Lb1
            r12 = 1065353216(0x3f800000, float:1.0)
            double r4 = (double) r12
            r6 = 0
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 <= 0) goto L23
            goto L28
        L23:
            java.lang.String r0 = "invalid weight; must be greater than zero"
            T.a.a(r0)
        L28:
            S.x0 r4 = new S.x0
            r0 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L32
            r12 = r0
        L32:
            r4.<init>(r12, r1)
            H0.h r12 = r10.f79198a
            if (r12 == 0) goto L3d
            float r12 = p446w0.C6431j2.f79282c
        L3b:
            r5 = r12
            goto L3f
        L3d:
            float r12 = (float) r3
            goto L3b
        L3f:
            float r7 = (float) r3
            r8 = 0
            r9 = 10
            r6 = 0
            O0.i r12 = S.O0.j(r4, r5, r6, r7, r8, r9)
            O0.e r0 = O0.c.a.f14339a
            m1.a0 r0 = S.C2076l.d(r0, r3)
            int r1 = r11.K()
            z0.J0 r2 = r11.q()
            O0.i r12 = O0.h.c(r12, r11)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r11.k()
            if (r5 == 0) goto Lac
            r11.G()
            boolean r5 = r11.g()
            if (r5 == 0) goto L74
            r11.H(r4)
            goto L77
        L74:
            r11.r()
        L77:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r4, r11)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r11)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r2 = r11.g()
            if (r2 != 0) goto L97
            java.lang.Object r2 = r11.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 != 0) goto L9a
        L97:
            F9.f.d(r1, r11, r1, r0)
        L9a:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r0, r11)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            H0.h r10 = r10.f79199b
            r10.invoke(r11, r12)
            r11.u()
            goto Lb4
        Lac:
            Nj.K.g()
            r10 = 0
            throw r10
        Lb1:
            r11.I()
        Lb4:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
