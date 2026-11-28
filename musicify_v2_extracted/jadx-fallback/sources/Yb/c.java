package Yb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Yb.e f26922a;

    public c(Yb.e r1) {
            r0 = this;
            r0.<init>()
            r0.f26922a = r1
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
            if (r8 != r0) goto L19
            boolean r8 = r7.j()
            if (r8 != 0) goto L14
            goto L19
        L14:
            r7.I()
            goto L98
        L19:
            O0.i$a r8 = O0.i.a.f14365a
            z0.E1 r0 = Rb.n.f17011f
            java.lang.Object r0 = r7.y(r0)
            bc.f r0 = (p036bc.f) r0
            a0.g r0 = r0.f35678c
            O0.i r8 = Kf.f.f(r8, r0)
            r0 = 2131099698(0x7f060032, float:1.7811757E38)
            long r0 = p411u1.a.a(r7, r0)
            V0.a0$a r2 = V0.a0.f23213a
            O0.i r8 = K.C1565w.b(r8, r0, r2)
            p1.M0 r0 = com.apple.android.music.library3.librarypin.q.n(r7)
            r1 = 0
            O0.i r8 = p154h1.f.a(r8, r0, r1)
            O0.e r0 = O0.c.a.f14339a
            r2 = 0
            m1.a0 r0 = S.C2076l.d(r0, r2)
            long r2 = r7.m()
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r7.q()
            O0.i r8 = O0.h.c(r8, r7)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r7.k()
            if (r5 == 0) goto L9b
            r7.G()
            boolean r1 = r7.g()
            if (r1 == 0) goto L70
            r7.H(r4)
            goto L73
        L70:
            r7.r()
        L73:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r1, r7)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r0, r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r0, r7)
            Yb.e r6 = r6.f26922a
            r6.d1(r7)
            r7.u()
        L98:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L9b:
            Nj.K.g()
            throw r1
    }
}
