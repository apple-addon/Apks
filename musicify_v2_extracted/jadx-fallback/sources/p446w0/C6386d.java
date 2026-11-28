package p446w0;

/* JADX INFO: renamed from: w0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6386d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f79030a;

    public C6386d(p308oi.p r1) {
            r0 = this;
            r0.<init>()
            r0.f79030a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r0 = r8 & 3
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L11
            r0 = r2
            goto L12
        L11:
            r0 = r3
        L12:
            r8 = r8 & r2
            boolean r8 = r7.s(r8, r0)
            if (r8 == 0) goto L95
            O0.i$a r8 = O0.i.a.f14365a
            S.T0 r0 = p446w0.C6442l.f79339f
            O0.i r8 = S.O0.e(r8, r0)
            O0.e$a r0 = O0.c.a.f14350m
            S.e0 r1 = new S.e0
            r1.<init>(r0)
            O0.i r8 = r8.d1(r1)
            O0.e r0 = O0.c.a.f14339a
            m1.a0 r0 = S.C2076l.d(r0, r3)
            int r1 = r7.K()
            z0.J0 r2 = r7.q()
            O0.i r8 = O0.h.c(r8, r7)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r7.k()
            if (r5 == 0) goto L90
            r7.G()
            boolean r5 = r7.g()
            if (r5 == 0) goto L58
            r7.H(r4)
            goto L5b
        L58:
            r7.r()
        L5b:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r4, r7)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r7)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r2 = r7.g()
            if (r2 != 0) goto L7b
            java.lang.Object r2 = r7.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 != 0) goto L7e
        L7b:
            F9.f.d(r1, r7, r1, r0)
        L7e:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r0, r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r6 = r6.f79030a
            r6.invoke(r7, r8)
            r7.u()
            goto L98
        L90:
            Nj.K.g()
            r6 = 0
            throw r6
        L95:
            r7.I()
        L98:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
