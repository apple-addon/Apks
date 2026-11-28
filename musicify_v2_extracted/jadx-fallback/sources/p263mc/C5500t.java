package p263mc;

/* JADX INFO: renamed from: mc.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5500t implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p263mc.AbstractC5499s f65419a;

    public C5500t(p263mc.AbstractC5499s r1) {
            r0 = this;
            r0.<init>()
            r0.f65419a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r8 = r8 & 3
            r0 = 2
            if (r8 != r0) goto L18
            boolean r8 = r7.j()
            if (r8 != 0) goto L14
            goto L18
        L14:
            r7.I()
            goto L76
        L18:
            O0.i$a r8 = O0.i.a.f14365a
            O0.e r0 = O0.c.a.f14339a
            r1 = 0
            m1.a0 r0 = S.C2076l.d(r0, r1)
            long r2 = r7.m()
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r7.q()
            O0.i r8 = O0.h.c(r8, r7)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r7.k()
            if (r5 == 0) goto L79
            r7.G()
            boolean r5 = r7.g()
            if (r5 == 0) goto L4b
            r7.H(r4)
            goto L4e
        L4b:
            r7.r()
        L4e:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r4, r7)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r0, r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r0, r2)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r0, r7)
            mc.s r6 = r6.f65419a
            r6.e1(r7, r1)
            r6.d1(r7, r1)
            r7.u()
        L76:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L79:
            Nj.K.g()
            r6 = 0
            throw r6
    }
}
