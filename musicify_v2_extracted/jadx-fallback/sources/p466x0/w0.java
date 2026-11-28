package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<U0.f> f82723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w0.J5.b f82724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.T0 f82725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f82726d;

    public w0(p506z0.InterfaceC7000t0 r1, w0.J5.b r2, S.T0 r3, H0.h r4) {
            r0 = this;
            r0.<init>()
            r0.f82723a = r1
            r0.f82724b = r2
            r0.f82725c = r3
            r0.f82726d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r10 = this;
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            r0 = r12 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L11
            r0 = r3
            goto L12
        L11:
            r0 = r2
        L12:
            r12 = r12 & r3
            boolean r12 = r11.s(r12, r0)
            if (r12 == 0) goto Lab
            O0.i$a r12 = O0.i.a.f14365a
            java.lang.String r0 = "Container"
            O0.i r12 = p252m1.D.b(r12, r0)
            x0.v0 r4 = new x0.v0
            z0.t0<U0.f> r5 = r10.f82723a
            java.lang.Class<z0.t0> r6 = p506z0.InterfaceC7000t0.class
            java.lang.String r7 = "value"
            java.lang.String r8 = "getValue()Ljava/lang/Object;"
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            w0.J5$b r0 = r10.f82724b
            O0.c$b r0 = p466x0.G0.f(r0)
            float r1 = p446w0.C6432j3.f79286a
            w0.b3 r1 = new w0.b3
            S.T0 r5 = r10.f82725c
            r1.<init>(r4, r5, r0)
            O0.i r12 = S0.l.c(r12, r1)
            O0.e r0 = O0.c.a.f14339a
            m1.a0 r0 = S.C2076l.d(r0, r3)
            int r1 = r11.K()
            z0.J0 r3 = r11.q()
            O0.i r12 = O0.h.c(r12, r11)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r11.k()
            if (r5 == 0) goto La6
            r11.G()
            boolean r5 = r11.g()
            if (r5 == 0) goto L6e
            r11.H(r4)
            goto L71
        L6e:
            r11.r()
        L71:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r4, r11)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r0, r11)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r3 = r11.g()
            if (r3 != 0) goto L91
            java.lang.Object r3 = r11.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L94
        L91:
            F9.f.d(r1, r11, r1, r0)
        L94:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r0, r11)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
            H0.h r10 = r10.f82726d
            r10.invoke(r11, r12)
            r11.u()
            goto Lae
        La6:
            Nj.K.g()
            r10 = 0
            throw r10
        Lab:
            r11.I()
        Lae:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
