package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f78544a;

    public R2(p506z0.InterfaceC7000t0 r1) {
            r0 = this;
            r0.<init>()
            r0.f78544a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r0 = r8 & 3
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == r2) goto L11
            r0 = r3
            goto L12
        L11:
            r0 = r1
        L12:
            r8 = r8 & r3
            boolean r8 = r7.s(r8, r0)
            if (r8 == 0) goto La2
            O0.i$a r8 = O0.i.a.f14365a
            java.lang.Object r0 = r7.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r2) goto L2d
            com.apple.android.music.player2.A0 r0 = new com.apple.android.music.player2.A0
            r2 = 8
            r0.<init>(r2)
            r7.t(r0)
        L2d:
            oi.l r0 = (p308oi.l) r0
            O0.i r8 = p447w1.v.b(r8, r1, r0)
            O0.e r0 = O0.c.a.f14339a
            m1.a0 r0 = S.C2076l.d(r0, r1)
            int r2 = r7.K()
            z0.J0 r3 = r7.q()
            O0.i r8 = O0.h.c(r8, r7)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r7.k()
            if (r5 == 0) goto L9d
            r7.G()
            boolean r5 = r7.g()
            if (r5 == 0) goto L5f
            r7.H(r4)
            goto L62
        L5f:
            r7.r()
        L62:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r4, r7)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r0, r7)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r3 = r7.g()
            if (r3 != 0) goto L82
            java.lang.Object r3 = r7.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L85
        L82:
            F9.f.d(r2, r7, r2, r0)
        L85:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r0, r7)
            z0.t0 r6 = r6.f78544a
            java.lang.Object r6 = r6.getValue()
            oi.p r6 = (p308oi.p) r6
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            r6.invoke(r7, r8)
            r7.u()
            goto La5
        L9d:
            Nj.K.g()
            r6 = 0
            throw r6
        La2:
            r7.I()
        La5:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
