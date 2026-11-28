package p446w0;

/* JADX INFO: renamed from: w0.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6410g2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f79160a;

    public C6410g2(H0.h r1) {
            r0 = this;
            r0.<init>()
            r0.f79160a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r0 = r8 & 3
            r1 = 1
            r2 = 0
            r3 = 2
            if (r0 == r3) goto L11
            r0 = r1
            goto L12
        L11:
            r0 = r2
        L12:
            r8 = r8 & r1
            boolean r8 = r7.s(r8, r0)
            if (r8 == 0) goto L8b
            O0.i$a r8 = O0.i.a.f14365a
            float r0 = p486y0.y.f84789i
            r1 = 0
            O0.i r8 = S.C2062f1.b(r8, r0, r1, r3)
            O0.e r0 = O0.c.a.f14339a
            m1.a0 r0 = S.C2076l.d(r0, r2)
            int r1 = r7.K()
            z0.J0 r3 = r7.q()
            O0.i r8 = O0.h.c(r8, r7)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r7.k()
            if (r5 == 0) goto L86
            r7.G()
            boolean r5 = r7.g()
            if (r5 == 0) goto L4e
            r7.H(r4)
            goto L51
        L4e:
            r7.r()
        L51:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r4, r7)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r0, r7)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r3 = r7.g()
            if (r3 != 0) goto L71
            java.lang.Object r3 = r7.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L74
        L71:
            F9.f.d(r1, r7, r1, r0)
        L74:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r0, r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            H0.h r6 = r6.f79160a
            r6.invoke(r7, r8)
            r7.u()
            goto L8e
        L86:
            Nj.K.g()
            r6 = 0
            throw r6
        L8b:
            r7.I()
        L8e:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
