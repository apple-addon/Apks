package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements p308oi.q<S.InterfaceC2095v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f65409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K.p1 f65410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6996r0 f65411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6996r0 f65412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6996r0 f65413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p263mc.AbstractC5499s f65414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f65415g;

    public r(float r1, K.p1 r2, p506z0.InterfaceC6996r0 r3, p506z0.InterfaceC6996r0 r4, p506z0.InterfaceC6996r0 r5, p263mc.AbstractC5499s r6, float r7) {
            r0 = this;
            r0.<init>()
            r0.f65409a = r1
            r0.f65410b = r2
            r0.f65411c = r3
            r0.f65412d = r4
            r0.f65413e = r5
            r0.f65414f = r6
            r0.f65415g = r7
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2095v r23, p506z0.InterfaceC6988n r24, java.lang.Integer r25) {
            r22 = this;
            r0 = r22
            r1 = 2
            r2 = r23
            S.v r2 = (S.InterfaceC2095v) r2
            r6 = r24
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r3 = r25
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$BoxWithConstraints"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = r3 & 6
            if (r4 != 0) goto L26
            boolean r4 = r6.O(r2)
            if (r4 == 0) goto L24
            r4 = 4
            goto L25
        L24:
            r4 = r1
        L25:
            r3 = r3 | r4
        L26:
            r3 = r3 & 19
            r4 = 18
            if (r3 != r4) goto L38
            boolean r3 = r6.j()
            if (r3 != 0) goto L33
            goto L38
        L33:
            r6.I()
            goto L285
        L38:
            float r2 = r2.e()
            float r2 = com.apple.android.music.utils.ExtensionsKt.B(r2, r6)
            int r2 = p347qi.a.b(r2)
            float r3 = r0.f65409a
            float r3 = com.apple.android.music.utils.ExtensionsKt.B(r3, r6)
            int r3 = p347qi.a.b(r3)
            z0.r0 r4 = r0.f65411c
            int r5 = r4.p()
            r9 = 0
            z0.r0 r10 = r0.f65413e
            z0.r0 r11 = r0.f65412d
            if (r5 <= 0) goto L73
            int r5 = r11.p()
            if (r5 <= 0) goto L73
            int r2 = r2 - r3
            int r3 = r4.p()
            int r2 = r2 - r3
            int r3 = r10.p()
            int r2 = r2 - r3
            int r3 = r11.p()
            int r2 = r2 - r3
            if (r2 >= 0) goto L74
        L73:
            r2 = r9
        L74:
            int r1 = r2 / 2
            float r12 = com.apple.android.music.utils.ExtensionsKt.v(r6, r1)
            int r2 = r2 - r1
            float r1 = com.apple.android.music.utils.ExtensionsKt.v(r6, r2)
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r2, r3)
            r5 = 1
            K.p1 r7 = r0.f65410b
            O0.i r13 = K.i1.c(r3, r7, r5, r5)
            z0.E1 r3 = Rb.n.f17008c
            java.lang.Object r5 = r6.y(r3)
            bc.l r5 = (p036bc.l) r5
            float r14 = r5.f35817b
            java.lang.Object r3 = r6.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35817b
            r17 = 0
            r18 = 8
            float r15 = r0.f65409a
            r16 = r3
            O0.i r3 = S.O0.j(r13, r14, r15, r16, r17, r18)
            S.e$l r13 = S.C2057e.f18733c
            O0.e$a r14 = O0.c.a.f14350m
            S.z r5 = S.C2099x.a(r13, r14, r6, r9)
            long r7 = r6.m()
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r6.q()
            O0.i r3 = O0.h.c(r3, r6)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r16 = r6.k()
            r23 = r7
            if (r16 == 0) goto L297
            r6.G()
            boolean r16 = r6.g()
            if (r16 == 0) goto Le0
            r6.H(r15)
            goto Le3
        Le0:
            r6.r()
        Le3:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r7, r6)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r5, r6)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r23)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r8)
            r25 = r13
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r13, r6)
            r3 = 424059868(0x1946a3dc, float:1.0269451E-23)
            r6.P(r3)
            java.lang.Object r3 = r6.A()
            r16 = r14
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r14) goto L11f
            I.E0 r3 = new I.E0
            r17 = r11
            r11 = 8
            r3.<init>(r4, r11)
            r6.t(r3)
            goto L121
        L11f:
            r17 = r11
        L121:
            oi.l r3 = (p308oi.l) r3
            r6.J()
            O0.i r3 = p252m1.C5467r0.a(r2, r3)
            O0.e r11 = O0.c.a.f14339a
            r18 = r1
            r4 = 0
            m1.a0 r1 = S.C2076l.d(r11, r4)
            long r19 = r6.m()
            int r4 = java.lang.Long.hashCode(r19)
            r19 = r11
            z0.J0 r11 = r6.q()
            O0.i r3 = O0.h.c(r3, r6)
            z0.c r20 = r6.k()
            if (r20 == 0) goto L292
            r6.G()
            boolean r20 = r6.g()
            if (r20 == 0) goto L158
            r6.H(r15)
            goto L15b
        L158:
            r6.r()
        L15b:
            p506z0.H1.c(r1, r7, r6)
            p506z0.H1.c(r11, r5, r6)
            F9.k.e(r4, r6, r9, r6, r8)
            p506z0.H1.c(r3, r13, r6)
            Ba.C r3 = Ba.C.f988a
            mc.s r1 = r0.f65414f
            android.os.Bundle r4 = r1.getArguments()
            if (r4 == 0) goto L17c
            java.lang.String r11 = "toolbar-title"
            java.lang.String r4 = r4.getString(r11)
            if (r4 != 0) goto L17a
            goto L17c
        L17a:
            r11 = r5
            goto L17f
        L17c:
            java.lang.String r4 = ""
            goto L17a
        L17f:
            r5 = 0
            r20 = r7
            r7 = 384(0x180, float:5.38E-43)
            r21 = r8
            r8 = 2
            r0 = r11
            r11 = r20
            r20 = r1
            r1 = r21
            r3.d(r4, r5, r6, r7, r8)
            r6.u()
            O0.i r3 = S.C2062f1.f(r2, r12)
            E1.M.c(r3, r6)
            r3 = 424067358(0x1946c11e, float:1.027536E-23)
            r6.P(r3)
            java.lang.Object r3 = r6.A()
            if (r3 != r14) goto L1b1
            C9.k r3 = new C9.k
            r4 = 12
            r3.<init>(r10, r4)
            r6.t(r3)
        L1b1:
            oi.l r3 = (p308oi.l) r3
            r6.J()
            O0.i r3 = p252m1.C5467r0.a(r2, r3)
            r5 = r19
            r4 = 0
            m1.a0 r5 = S.C2076l.d(r5, r4)
            long r7 = r6.m()
            int r4 = java.lang.Long.hashCode(r7)
            z0.J0 r7 = r6.q()
            O0.i r3 = O0.h.c(r3, r6)
            z0.c r8 = r6.k()
            if (r8 == 0) goto L28d
            r6.G()
            boolean r8 = r6.g()
            if (r8 == 0) goto L1e4
            r6.H(r15)
            goto L1e7
        L1e4:
            r6.r()
        L1e7:
            p506z0.H1.c(r5, r11, r6)
            p506z0.H1.c(r7, r0, r6)
            F9.k.e(r4, r6, r9, r6, r1)
            p506z0.H1.c(r3, r13, r6)
            r3 = r20
            r4 = 0
            r3.f1(r6, r4)
            r6.u()
            r4 = r18
            O0.i r4 = S.C2062f1.f(r2, r4)
            E1.M.c(r4, r6)
            r4 = 424080895(0x1946f5ff, float:1.02860386E-23)
            r6.P(r4)
            java.lang.Object r4 = r6.A()
            if (r4 != r14) goto L21d
            Sb.K1 r4 = new Sb.K1
            r5 = 10
            r7 = r17
            r4.<init>(r7, r5)
            r6.t(r4)
        L21d:
            oi.l r4 = (p308oi.l) r4
            r6.J()
            O0.i r4 = p252m1.C5467r0.a(r2, r4)
            r7 = r25
            r8 = r16
            r5 = 0
            S.z r7 = S.C2099x.a(r7, r8, r6, r5)
            long r16 = r6.m()
            int r5 = java.lang.Long.hashCode(r16)
            z0.J0 r8 = r6.q()
            O0.i r4 = O0.h.c(r4, r6)
            z0.c r10 = r6.k()
            if (r10 == 0) goto L288
            r6.G()
            boolean r10 = r6.g()
            if (r10 == 0) goto L252
            r6.H(r15)
            goto L255
        L252:
            r6.r()
        L255:
            p506z0.H1.c(r7, r11, r6)
            p506z0.H1.c(r8, r0, r6)
            F9.k.e(r5, r6, r9, r6, r1)
            p506z0.H1.c(r4, r13, r6)
            java.util.ArrayList r0 = r3.h1(r6)
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r1 = r1.e()
            r3 = 0
            r4 = 0
            p263mc.L.b(r0, r1, r3, r6, r4)
            r0 = r22
            float r0 = r0.f65415g
            O0.i r0 = S.C2062f1.f(r2, r0)
            E1.M.c(r0, r6)
            r6.u()
            r6.u()
        L285:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L288:
            r3 = 0
            Nj.K.g()
            throw r3
        L28d:
            r3 = 0
            Nj.K.g()
            throw r3
        L292:
            r3 = 0
            Nj.K.g()
            throw r3
        L297:
            r3 = 0
            Nj.K.g()
            throw r3
    }
}
