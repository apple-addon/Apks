package Sb;

/* JADX INFO: renamed from: Sb.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2204h2 implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings2.model.b.a f20187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O2.e f20188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p202ja.E0 f20189c;

    public C2204h2(com.apple.android.music.settings2.model.b.a r1, O2.e r2, p202ja.E0 r3) {
            r0 = this;
            r0.<init>()
            r0.f20187a = r1
            r0.f20188b = r2
            r0.f20189c = r3
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r19, java.lang.Integer r20, p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r18 = this;
            r0 = r18
            r1 = r19
            U.d r1 = (U.InterfaceC2404d) r1
            r2 = r20
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r7 = r21
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            r3 = r22
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$items"
            kotlin.jvm.internal.l.g(r1, r4)
            r1 = r3 & 48
            if (r1 != 0) goto L2f
            boolean r1 = r7.e(r2)
            if (r1 == 0) goto L2c
            r1 = 32
            goto L2e
        L2c:
            r1 = 16
        L2e:
            r3 = r3 | r1
        L2f:
            r1 = r3 & 145(0x91, float:2.03E-43)
            r3 = 144(0x90, float:2.02E-43)
            if (r1 != r3) goto L41
            boolean r1 = r7.j()
            if (r1 != 0) goto L3c
            goto L41
        L3c:
            r7.I()
            goto L151
        L41:
            r1 = 0
            r3 = 1
            if (r2 != 0) goto L47
            r4 = r3
            goto L48
        L47:
            r4 = r1
        L48:
            com.apple.android.music.settings2.model.b$a r10 = r0.f20187a
            java.util.List<com.apple.android.music.settings2.model.b$b> r5 = r10.f49937c
            int r5 = r5.size()
            int r5 = r5 - r3
            if (r2 != r5) goto L55
            r11 = r3
            goto L56
        L55:
            r11 = r1
        L56:
            r5 = 2131166597(0x7f070585, float:1.7947444E38)
            float r13 = E1.M.f(r7, r5)
            O0.i$a r12 = O0.i.a.f14365a
            r5 = 1416992204(0x547595cc, float:4.2191206E12)
            r7.P(r5)
            if (r4 == 0) goto L6a
            if (r11 == 0) goto L6a
            goto L6b
        L6a:
            r3 = r1
        L6b:
            r5 = 2131165400(0x7f0700d8, float:1.7945016E38)
            float r5 = E1.M.f(r7, r5)
            V0.a0$a r6 = V0.a0.f23213a
            if (r3 == 0) goto L7b
            a0.g r3 = p003a0.h.a(r5)
            goto L8e
        L7b:
            r3 = 0
            if (r4 == 0) goto L85
            r4 = 12
            a0.g r3 = p003a0.h.b(r5, r5, r3, r3, r4)
            goto L8e
        L85:
            if (r11 == 0) goto L8d
            r4 = 3
            a0.g r3 = p003a0.h.b(r3, r3, r5, r5, r4)
            goto L8e
        L8d:
            r3 = r6
        L8e:
            r7.J()
            O0.i r3 = Kf.f.f(r12, r3)
            z0.E1 r14 = Rb.n.f17009d
            java.lang.Object r4 = r7.y(r14)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35659q
            O0.i r6 = K.C1565w.b(r3, r4, r6)
            java.util.List<com.apple.android.music.settings2.model.b$b> r15 = r10.f49937c
            java.lang.Object r3 = r15.get(r2)
            com.apple.android.music.settings2.model.b$b r3 = (com.apple.android.music.settings2.model.b.AbstractC0601b) r3
            r8 = 0
            r9 = 0
            O2.e r4 = r0.f20188b
            ja.E0 r5 = r0.f20189c
            Sb.C2273r2.a(r3, r4, r5, r6, r7, r8, r9)
            if (r11 != 0) goto L151
            boolean r0 = r10.f49939e
            if (r0 == 0) goto L151
            java.lang.Object r0 = r15.get(r2)
            com.apple.android.music.settings2.model.b$b r0 = (com.apple.android.music.settings2.model.b.AbstractC0601b) r0
            boolean r0 = r0.b()
            if (r0 == 0) goto L151
            r0 = 2131165630(0x7f0701be, float:1.7945483E38)
            float r4 = E1.M.f(r7, r0)
            O0.i r0 = S.C2062f1.f(r12, r4)
            O0.e r2 = O0.c.a.f14339a
            m1.a0 r1 = S.C2076l.d(r2, r1)
            long r2 = r7.m()
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r7.q()
            O0.i r0 = O0.h.c(r0, r7)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r6 = r7.k()
            if (r6 == 0) goto L14c
            r7.G()
            boolean r6 = r7.g()
            if (r6 == 0) goto L101
            r7.H(r5)
            goto L104
        L101:
            r7.r()
        L104:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r5, r7)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r7)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r7)
            java.lang.Object r0 = r7.y(r14)
            bc.a r0 = (p036bc.a) r0
            long r5 = r0.f35659q
            r3 = 0
            r8 = 0
            r9 = 1
            p446w0.C1.a(r3, r4, r5, r7, r8, r9)
            r16 = 0
            r17 = 10
            r0 = r14
            r14 = 0
            float r15 = r10.f49940f
            O0.i r3 = S.O0.j(r12, r13, r14, r15, r16, r17)
            java.lang.Object r0 = r7.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r5 = r0.f35620G
            r8 = 0
            r9 = 0
            p446w0.C1.a(r3, r4, r5, r7, r8, r9)
            r7.u()
            goto L151
        L14c:
            Nj.K.g()
            r0 = 0
            throw r0
        L151:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
