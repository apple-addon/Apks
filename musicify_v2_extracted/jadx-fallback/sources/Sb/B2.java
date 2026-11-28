package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f19359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19360b;

    public B2(boolean r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f19359a = r1
            r0.f19360b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r15, java.lang.Integer r16) {
            r14 = this;
            r4 = r15
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            r0 = r16
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r0 = r0 & 3
            r1 = 2
            if (r0 != r1) goto L1c
            boolean r0 = r4.j()
            if (r0 != 0) goto L17
            goto L1c
        L17:
            r4.I()
            goto Lfa
        L1c:
            O0.i$a r5 = O0.i.a.f14365a
            r0 = 2131166477(0x7f07050d, float:1.79472E38)
            float r6 = E1.M.f(r4, r0)
            r7 = 0
            r10 = 14
            r8 = 0
            r9 = 0
            O0.i r0 = S.O0.j(r5, r6, r7, r8, r9, r10)
            r1 = 1033903856(0x3da01ef0, float:0.07818401)
            r4.P(r1)
            java.lang.Object r1 = r4.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L45
            Ck.J r1 = new Ck.J
            r3 = 3
            r1.<init>(r3)
            r4.t(r1)
        L45:
            oi.l r1 = (p308oi.l) r1
            r4.J()
            r3 = 0
            O0.i r0 = p447w1.v.b(r0, r3, r1)
            O0.e r1 = O0.c.a.f14339a
            m1.a0 r1 = S.C2076l.d(r1, r3)
            long r6 = r4.m()
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r4.q()
            O0.i r0 = O0.h.c(r0, r4)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r9 = r4.k()
            if (r9 == 0) goto Lfd
            r4.G()
            boolean r9 = r4.g()
            if (r9 == 0) goto L7f
            r4.H(r8)
            goto L82
        L7f:
            r4.r()
        L82:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r8, r4)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r1, r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r1, r6)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r4)
            java.lang.String r0 = "preference_radio_button"
            O0.i r0 = com.apple.android.music.utils.ExtensionsKt.b(r5, r0, r4)
            r1 = -255950082(0xfffffffff0be82fe, float:-4.716841E29)
            r4.P(r1)
            java.lang.Object r1 = r4.A()
            if (r1 != r2) goto Lba
            Sb.A2 r1 = new Sb.A2
            r2 = 0
            r1.<init>(r2)
            r4.t(r1)
        Lba:
            oi.l r1 = (p308oi.l) r1
            r4.J()
            O0.i r1 = p447w1.v.b(r0, r3, r1)
            w0.x3 r3 = new w0.x3
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r2 = r4.y(r0)
            bc.a r2 = (p036bc.a) r2
            long r6 = r2.f35623J
            java.lang.Object r2 = r4.y(r0)
            bc.a r2 = (p036bc.a) r2
            long r8 = r2.w
            java.lang.Object r2 = r4.y(r0)
            bc.a r2 = (p036bc.a) r2
            long r10 = r2.w
            java.lang.Object r0 = r4.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r12 = r0.w
            r5 = r3
            r5.<init>(r6, r8, r10, r12)
            r3 = r5
            r5 = 48
            r6 = 32
            boolean r0 = r14.f19359a
            boolean r2 = r14.f19360b
            p446w0.C6543z3.a(r0, r1, r2, r3, r4, r5, r6)
            r4.u()
        Lfa:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        Lfd:
            Nj.K.g()
            r14 = 0
            throw r14
    }
}
