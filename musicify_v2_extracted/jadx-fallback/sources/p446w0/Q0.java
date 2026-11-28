package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f78503a;

    public Q0(H0.h r1) {
            r0 = this;
            r0.<init>()
            r0.f78503a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r0 = r10 & 3
            r1 = 1
            r2 = 2
            r3 = 0
            if (r0 == r2) goto L11
            r0 = r1
            goto L12
        L11:
            r0 = r3
        L12:
            r10 = r10 & r1
            boolean r10 = r9.s(r10, r0)
            if (r10 == 0) goto L9e
            r10 = 1065353216(0x3f800000, float:1.0)
            double r4 = (double) r10
            r6 = 0
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 <= 0) goto L23
            goto L28
        L23:
            java.lang.String r0 = "invalid weight; must be greater than zero"
            T.a.a(r0)
        L28:
            S.x0 r0 = new S.x0
            r2 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r4 <= 0) goto L32
            r10 = r2
        L32:
            r0.<init>(r10, r1)
            O0.e r10 = O0.c.a.f14339a
            m1.a0 r10 = S.C2076l.d(r10, r3)
            int r1 = r9.K()
            z0.J0 r2 = r9.q()
            O0.i r0 = O0.h.c(r0, r9)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r9.k()
            if (r5 == 0) goto L99
            r9.G()
            boolean r5 = r9.g()
            if (r5 == 0) goto L61
            r9.H(r4)
            goto L64
        L61:
            r9.r()
        L64:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r4, r9)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r10, r9)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            boolean r2 = r9.g()
            if (r2 != 0) goto L84
            java.lang.Object r2 = r9.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 != 0) goto L87
        L84:
            F9.f.d(r1, r9, r1, r10)
        L87:
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r10, r9)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            H0.h r8 = r8.f78503a
            r8.invoke(r9, r10)
            r9.u()
            goto La1
        L99:
            Nj.K.g()
            r8 = 0
            throw r8
        L9e:
            r9.I()
        La1:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
