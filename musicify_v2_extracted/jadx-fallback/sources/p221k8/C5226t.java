package p221k8;

/* JADX INFO: renamed from: k8.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5226t {

    /* JADX INFO: renamed from: k8.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    public static final void a(int r22, int r23, O0.i r24, java.lang.String r25, java.lang.String r26, p506z0.InterfaceC6988n r27) {
            r4 = r25
            r0 = 279893715(0x10aed6d3, float:6.896189E-29)
            r1 = r27
            z0.q r0 = r1.i(r0)
            r1 = r23 & 1
            if (r1 == 0) goto L15
            r2 = r22 | 6
            r3 = r2
            r2 = r24
            goto L22
        L15:
            r2 = r24
            boolean r3 = r0.O(r2)
            if (r3 == 0) goto L1f
            r3 = 4
            goto L20
        L1f:
            r3 = 2
        L20:
            r3 = r22 | r3
        L22:
            boolean r5 = r0.O(r4)
            if (r5 == 0) goto L2b
            r5 = 32
            goto L2d
        L2b:
            r5 = 16
        L2d:
            r3 = r3 | r5
            r5 = r26
            boolean r6 = r0.O(r5)
            if (r6 == 0) goto L39
            r6 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r6 = 128(0x80, float:1.8E-43)
        L3b:
            r3 = r3 | r6
            r6 = r3 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r6 != r7) goto L50
            boolean r6 = r0.j()
            if (r6 != 0) goto L49
            goto L50
        L49:
            r0.I()
            r1 = r0
            r3 = r2
            goto L263
        L50:
            O0.i$a r6 = O0.i.a.f14365a
            if (r1 == 0) goto L55
            r2 = r6
        L55:
            r1 = -1473390599(0xffffffffa82dd7f9, float:-9.650261E-15)
            r0.P(r1)
            r1 = 0
            if (r4 == 0) goto L82
            int r7 = com.apple.android.music.utils.F.o(r4)
            long r7 = F3.m.c(r7)
            int r9 = com.apple.android.music.utils.F.o(r4)
            double r9 = p272n2.a.e(r9)
            float r9 = (float) r9
            r10 = 1053609165(0x3ecccccd, float:0.4)
            float r9 = r9 * r10
            kotlin.Pair r10 = new kotlin.Pair
            V0.y r11 = new V0.y
            r11.<init>(r7)
            java.lang.Float r7 = java.lang.Float.valueOf(r9)
            r10.<init>(r11, r7)
            goto L9a
        L82:
            kotlin.Pair r10 = new kotlin.Pair
            z0.E1 r7 = Rb.n.f17009d
            java.lang.Object r7 = r0.y(r7)
            bc.a r7 = (p036bc.a) r7
            long r7 = r7.f35658p
            V0.y r9 = new V0.y
            r9.<init>(r7)
            java.lang.Float r7 = java.lang.Float.valueOf(r1)
            r10.<init>(r9, r7)
        L9a:
            r7 = 0
            r0.Y(r7)
            java.lang.Object r8 = r10.component1()
            V0.y r8 = (V0.C2558y) r8
            long r8 = r8.f23313a
            java.lang.Object r10 = r10.component2()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            r11 = 1065353216(0x3f800000, float:1.0)
            O0.i r12 = S.C2062f1.d(r6, r11)
            O0.i r12 = r12.d1(r2)
            java.lang.String r13 = "concert_details_background"
            O0.i r12 = com.apple.android.music.utils.ExtensionsKt.b(r12, r13, r0)
            O0.e r13 = O0.c.a.f14339a
            m1.a0 r14 = S.C2076l.d(r13, r7)
            r24 = r2
            long r1 = r0.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r0.T()
            O0.i r12 = O0.h.c(r12, r0)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r11 = r0.f86139S
            if (r11 == 0) goto Le8
            r0.H(r15)
            goto Leb
        Le8:
            r0.r()
        Leb:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r14, r11, r0)
            o1.g$a$e r14 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r14, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r1)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r7, r0)
            androidx.lifecycle.g0 r12 = p393t3.a.a(r0)
            if (r12 == 0) goto L279
            boolean r4 = r12 instanceof androidx.lifecycle.InterfaceC2919q
            if (r4 == 0) goto L11a
            r4 = r12
            androidx.lifecycle.q r4 = (androidx.lifecycle.InterfaceC2919q) r4
            s3.a r4 = r4.getDefaultViewModelCreationExtras()
            goto L11c
        L11a:
            s3.a$a r4 = p374s3.a.C0822a.f75177b
        L11c:
            kotlin.jvm.internal.H r5 = kotlin.jvm.internal.G.f62970a
            r18 = r3
            java.lang.Class<com.apple.android.music.viewmodel.FloatingElementsViewModel> r3 = com.apple.android.music.viewmodel.FloatingElementsViewModel.class
            vi.d r3 = r5.b(r3)
            androidx.lifecycle.b0 r3 = p393t3.b.a(r3, r12, r4, r0)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r3
            V0.y r4 = new V0.y
            r4.<init>(r8)
            java.lang.Float r5 = java.lang.Float.valueOf(r10)
            r12 = 501511861(0x1de476b5, float:6.0473838E-21)
            r0.P(r12)
            boolean r12 = r0.C(r3)
            boolean r19 = r0.d(r10)
            r12 = r12 | r19
            boolean r19 = r0.f(r8)
            r12 = r12 | r19
            r19 = r12
            java.lang.Object r12 = r0.A()
            r20 = r7
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r19 != 0) goto L159
            if (r12 != r7) goto L161
        L159:
            k8.q r12 = new k8.q
            r12.<init>(r3, r10, r8)
            r0.t(r12)
        L161:
            oi.l r12 = (p308oi.l) r12
            r3 = 0
            r0.Y(r3)
            p506z0.V.a(r4, r5, r12, r0)
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.d(r6, r3)
            r3 = 501525148(0x1de4aa9c, float:6.0527503E-21)
            r0.P(r3)
            java.lang.Object r3 = r0.A()
            if (r3 != r7) goto L185
            I.W0 r3 = new I.W0
            r5 = 7
            r3.<init>(r5)
            r0.t(r3)
        L185:
            oi.l r3 = (p308oi.l) r3
            r5 = 0
            r0.Y(r5)
            O0.i r3 = V0.L.a(r4, r3)
            r4 = 501528281(0x1de4b6d9, float:6.0540158E-21)
            r0.P(r4)
            boolean r4 = r0.f(r8)
            boolean r5 = r0.d(r10)
            r4 = r4 | r5
            java.lang.Object r5 = r0.A()
            if (r4 != 0) goto L1a6
            if (r5 != r7) goto L1ae
        L1a6:
            k8.r r5 = new k8.r
            r5.<init>(r8, r10)
            r0.t(r5)
        L1ae:
            oi.l r5 = (p308oi.l) r5
            r4 = 0
            r0.Y(r4)
            r4 = 6
            H1.n.c(r3, r5, r0, r4)
            r3 = 501536206(0x1de4d5ce, float:6.0572166E-21)
            r0.P(r3)
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            r5 = 1
            if (r3 < r4) goto L258
            float[] r3 = V0.A.a()
            r4 = 1068708659(0x3fb33333, float:1.4)
            V0.A.b(r4, r3)
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.d(r6, r4)
            float r7 = p221k8.C5229u.f62529b
            r8 = 0
            O0.i r4 = F2.a.b(r4, r7, r7, r8)
            r7 = 0
            m1.a0 r8 = S.C2076l.d(r13, r7)
            long r9 = r0.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r0.T()
            O0.i r4 = O0.h.c(r4, r0)
            r0.G()
            boolean r12 = r0.f86139S
            if (r12 == 0) goto L1fa
            r0.H(r15)
            goto L1fd
        L1fa:
            r0.r()
        L1fd:
            p506z0.H1.c(r8, r11, r0)
            p506z0.H1.c(r10, r14, r0)
            J3.C1366x.f(r9, r0, r2, r0, r1)
            r1 = r20
            p506z0.H1.c(r4, r1, r0)
            float r1 = p221k8.C5229u.f62530c
            O0.i r1 = S.C2062f1.k(r6, r1)
            float r2 = p221k8.C5229u.f62528a
            r4 = 0
            O0.i r1 = S.D0.c(r1, r4, r2, r5)
            r2 = 1045220557(0x3e4ccccd, float:0.2)
            O0.i r1 = R6.b.d(r1, r2)
            j7.a r2 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r8 = r2.a()
            V0.B r12 = new V0.B
            r12.<init>(r3)
            l6.a r2 = new l6.a
            r2.<init>()
            java.util.List r14 = Bd.c.l(r2)
            r2 = r18
            r2 = r2 & 896(0x380, float:1.256E-42)
            r19 = r2 | 54
            r16 = 0
            r17 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r20 = 0
            r21 = 7536(0x1d70, float:1.056E-41)
            r18 = r0
            r0 = r5
            r3 = r7
            r7 = r26
            r5 = r1
            Sb.F0.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r1 = r18
            r1.Y(r0)
            goto L25b
        L258:
            r1 = r0
            r0 = r5
            r3 = 0
        L25b:
            r1.Y(r3)
            r1.Y(r0)
            r3 = r24
        L263:
            z0.S0 r6 = r1.a0()
            if (r6 == 0) goto L278
            k8.s r0 = new k8.s
            r1 = r22
            r2 = r23
            r4 = r25
            r5 = r26
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L278:
            return
        L279:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }
}
