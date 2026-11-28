package p383sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements p308oi.q<S.InterfaceC2095v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f75605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<p383sc.k> f75606b;

    public e(float r2, java.util.List r3) {
            r1 = this;
            float r0 = p302oc.b.f67331a
            r1.<init>()
            r1.f75605a = r2
            r1.f75606b = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2095v r18, p506z0.InterfaceC6988n r19, java.lang.Integer r20) {
            r17 = this;
            r0 = r17
            r1 = 1
            r2 = 6
            r3 = r18
            S.v r3 = (S.InterfaceC2095v) r3
            r4 = r19
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            r5 = r20
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.String r6 = "$this$BoxWithConstraints"
            kotlin.jvm.internal.l.g(r3, r6)
            r6 = r5 & 6
            if (r6 != 0) goto L27
            boolean r6 = r4.O(r3)
            if (r6 == 0) goto L25
            r6 = 4
            goto L26
        L25:
            r6 = 2
        L26:
            r5 = r5 | r6
        L27:
            r5 = r5 & 19
            r6 = 18
            if (r5 != r6) goto L39
            boolean r5 = r4.j()
            if (r5 != 0) goto L34
            goto L39
        L34:
            r4.I()
            goto L164
        L39:
            float r3 = r3.d()
            float r5 = r0.f75605a
            float r3 = r3 / r5
            int r3 = (int) r3
            r6 = 3
            int r3 = p425ui.j.h(r3, r1, r6)
            java.util.List<sc.k> r0 = r0.f75606b
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r0 = p042bi.v.S(r0, r3)
            O0.i$a r6 = O0.i.a.f14365a
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r8 = S.C2062f1.e(r6, r7)
            float r9 = p302oc.b.f67331a
            S.e$l r9 = S.C2057e.f18733c
            O0.e$a r10 = O0.c.a.f14350m
            r11 = 0
            S.z r9 = S.C2099x.a(r9, r10, r4, r11)
            long r12 = r4.m()
            int r10 = java.lang.Long.hashCode(r12)
            z0.J0 r12 = r4.q()
            O0.i r8 = O0.h.c(r8, r4)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r14 = r4.k()
            r15 = 0
            if (r14 == 0) goto L167
            r4.G()
            boolean r14 = r4.g()
            if (r14 == 0) goto L8c
            r4.H(r13)
            goto L8f
        L8c:
            r4.r()
        L8f:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r13, r4)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r9, r4)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r9, r10)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r9)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r9, r4)
            r8 = -1155528903(0xffffffffbb200739, float:-0.0024418368)
            r4.P(r8)
            java.util.Iterator r0 = r0.iterator()
        Lb6:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L15e
            java.lang.Object r8 = r0.next()
            java.util.List r8 = (java.util.List) r8
            O0.i r9 = S.C2062f1.e(r6, r7)
            S.e$c r10 = S.C2057e.f18735e
            O0.e$b r12 = O0.c.a.f14348j
            S.a1 r10 = S.Y0.a(r10, r12, r4, r2)
            long r12 = r4.m()
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r4.q()
            O0.i r9 = O0.h.c(r9, r4)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r16 = r4.k()
            if (r16 == 0) goto L15a
            r4.G()
            boolean r16 = r4.g()
            if (r16 == 0) goto Lf8
            r4.H(r14)
            goto Lfb
        Lf8:
            r4.r()
        Lfb:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r14, r4)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r10, r4)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r10, r12)
            o1.g$a$a r10 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r10)
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r10, r4)
            r9 = 1111753569(0x42440361, float:49.0033)
            r4.P(r9)
            r9 = r8
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L125:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L137
            java.lang.Object r10 = r9.next()
            sc.k r10 = (p383sc.k) r10
            r12 = 432(0x1b0, float:6.05E-43)
            p383sc.y.c(r10, r4, r12)
            goto L125
        L137:
            r4.J()
            int r8 = r8.size()
            int r8 = r3 - r8
            r9 = 1111767566(0x42443a0e, float:49.056694)
            r4.P(r9)
            r9 = r11
        L147:
            if (r9 >= r8) goto L152
            O0.i r10 = S.C2062f1.s(r6, r5)
            E1.M.c(r10, r4)
            int r9 = r9 + r1
            goto L147
        L152:
            r4.J()
            r4.u()
            goto Lb6
        L15a:
            Nj.K.g()
            throw r15
        L15e:
            r4.J()
            r4.u()
        L164:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L167:
            Nj.K.g()
            throw r15
    }
}
