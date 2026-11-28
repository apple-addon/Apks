package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<H.U, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f80355a;

        public a(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.f80355a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(H.U r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                H.U r1 = (H.U) r1
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                r3.intValue()
                java.lang.String r3 = "$this$AnimatedVisibility"
                kotlin.jvm.internal.l.g(r1, r3)
                boolean r0 = r0.f80355a
                r1 = 0
                p453w7.Y.a(r0, r2, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(S.C2100x0 r48, p337q7.k r49, p337q7.j r50, H0.h r51, H0.h r52, kotlin.Pair r53, p308oi.a r54, p308oi.a r55, p308oi.p r56, p308oi.l r57, p506z0.InterfaceC6988n r58, int r59) {
            r1 = r48
            r6 = r49
            r8 = r50
            r7 = r54
            r11 = r55
            r0 = r56
            r9 = 0
            java.lang.String r10 = "playlistAudioPreviewState"
            kotlin.jvm.internal.l.g(r8, r10)
            java.lang.String r10 = "onMoveItemStarted"
            kotlin.jvm.internal.l.g(r7, r10)
            java.lang.String r10 = "onMoveItemEnd"
            kotlin.jvm.internal.l.g(r11, r10)
            java.lang.String r10 = "onMoveItem"
            kotlin.jvm.internal.l.g(r0, r10)
            r10 = 1494747542(0x59180996, float:2.674671E15)
            r12 = r58
            z0.q r15 = r12.i(r10)
            boolean r10 = r15.O(r1)
            if (r10 == 0) goto L32
            r10 = 4
            goto L33
        L32:
            r10 = 2
        L33:
            r10 = r59 | r10
            boolean r13 = r15.C(r6)
            if (r13 == 0) goto L3e
            r13 = 32
            goto L40
        L3e:
            r13 = 16
        L40:
            r10 = r10 | r13
            boolean r13 = r15.C(r8)
            if (r13 == 0) goto L4a
            r13 = 256(0x100, float:3.59E-43)
            goto L4c
        L4a:
            r13 = 128(0x80, float:1.8E-43)
        L4c:
            r10 = r10 | r13
            r13 = r53
            boolean r14 = r15.O(r13)
            if (r14 == 0) goto L58
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L5a
        L58:
            r14 = 65536(0x10000, float:9.1835E-41)
        L5a:
            r10 = r10 | r14
            boolean r14 = r15.C(r7)
            if (r14 == 0) goto L64
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto L66
        L64:
            r14 = 524288(0x80000, float:7.34684E-40)
        L66:
            r10 = r10 | r14
            boolean r14 = r15.C(r11)
            if (r14 == 0) goto L70
            r14 = 8388608(0x800000, float:1.1754944E-38)
            goto L72
        L70:
            r14 = 4194304(0x400000, float:5.877472E-39)
        L72:
            r10 = r10 | r14
            r14 = r57
            boolean r16 = r15.C(r14)
            if (r16 == 0) goto L7e
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto L80
        L7e:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        L80:
            r10 = r10 | r16
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r10 & r16
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r2) goto L98
            boolean r2 = r15.j()
            if (r2 != 0) goto L93
            goto L98
        L93:
            r15.I()
            goto L681
        L98:
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            androidx.lifecycle.g0 r3 = p393t3.a.a(r15)
            if (r3 == 0) goto L6a5
            r24 = 1
            boolean r5 = r3 instanceof androidx.lifecycle.InterfaceC2919q
            if (r5 == 0) goto Lae
            r5 = r3
            androidx.lifecycle.q r5 = (androidx.lifecycle.InterfaceC2919q) r5
            s3.a r5 = r5.getDefaultViewModelCreationExtras()
            goto Lb0
        Lae:
            s3.a$a r5 = p374s3.a.C0822a.f75177b
        Lb0:
            kotlin.jvm.internal.H r12 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r4 = r12.b(r4)
            androidx.lifecycle.b0 r3 = p393t3.b.a(r4, r3, r5, r15)
            r5 = r3
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r5 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r5
            Qj.x0 r3 = r5.getShaderState()
            z0.t0 r25 = C4.f.c(r3, r15)
            Qj.x0 r3 = r5.getFirstTrackColor()
            z0.t0 r3 = C4.f.c(r3, r15)
            r4 = -824020438(0xffffffffcee2722a, float:-1.8995663E9)
            r15.P(r4)
            java.lang.Object r4 = r15.A()
            r12 = 0
            if (r4 != r2) goto Le4
            z0.z0 r4 = new z0.z0
            r4.<init>(r12)
            r15.t(r4)
        Le4:
            z0.q0 r4 = (p506z0.InterfaceC6995q0) r4
            r12 = -824016886(0xffffffffcee2800a, float:-1.900021E9)
            java.lang.Object r12 = J3.C.d(r12, r15, r9)
            if (r12 != r2) goto Lf9
            z0.z0 r12 = new z0.z0
            r9 = 0
            r12.<init>(r9)
            r15.t(r12)
            goto Lfa
        Lf9:
            r9 = 0
        Lfa:
            z0.q0 r12 = (p506z0.InterfaceC6995q0) r12
            r9 = -824012246(0xffffffffcee2922a, float:-1.9006149E9)
            r7 = 0
            java.lang.Object r9 = J3.C.d(r9, r15, r7)
            if (r9 != r2) goto L110
            z0.z0 r9 = new z0.z0
            r7 = 0
            r9.<init>(r7)
            r15.t(r9)
            goto L111
        L110:
            r7 = 0
        L111:
            z0.q0 r9 = (p506z0.InterfaceC6995q0) r9
            r7 = -824007222(0xffffffffcee2a5ca, float:-1.901258E9)
            r26 = r9
            r9 = 0
            java.lang.Object r7 = J3.C.d(r7, r15, r9)
            if (r7 != r2) goto L129
            z0.z0 r7 = new z0.z0
            r9 = 0
            r7.<init>(r9)
            r15.t(r7)
            goto L12a
        L129:
            r9 = 0
        L12a:
            z0.q0 r7 = (p506z0.InterfaceC6995q0) r7
            r9 = 0
            r15.Y(r9)
            float r9 = r26.a()
            float r18 = r7.a()
            float r9 = r9 - r18
            float r18 = r4.a()
            r27 = r10
            float r10 = r18 - r9
            java.lang.String r11 = "infinite"
            r18 = r12
            r12 = 0
            I.O r11 = I.V.c(r11, r15, r12)
            float r13 = -r10
            I.w r12 = new I.w
            r19 = r10
            r10 = 1061997773(0x3f4ccccd, float:0.8)
            r28 = r11
            r11 = 1060320051(0x3f333333, float:0.7)
            r29 = r13
            r13 = 1045220557(0x3e4ccccd, float:0.2)
            r12.<init>(r11, r13, r13, r10)
            r10 = 4600(0x11f8, float:6.446E-42)
            r11 = 0
            r13 = 2
            I.R0 r10 = I.C1251m.f(r10, r11, r12, r13)
            I.h0 r11 = I.EnumC1242h0.Restart
            r12 = 4
            I.M r10 = I.C1251m.a(r10, r11, r12)
            r14 = r19
            r19 = 0
            java.lang.String r16 = "startY"
            r12 = r18
            r18 = 28680(0x7008, float:4.0189E-41)
            r11 = r12
            r17 = r15
            r12 = r28
            r13 = r29
            r15 = r10
            r10 = 0
            I.O$a r12 = I.V.a(r12, r13, r14, r15, r16, r17, r18, r19)
            r15 = r17
            Qj.x0 r13 = r5.getNumOfItemsInSession()
            z0.t0 r13 = C4.f.c(r13, r15)
            Qj.x0 r10 = r5.getAnthemUpdate()
            z0.t0 r10 = C4.f.c(r10, r15)
            r16 = r10
            z0.O0<androidx.lifecycle.C> r10 = p333q3.c.f69365a
            java.lang.Object r10 = r15.y(r10)
            androidx.lifecycle.C r10 = (androidx.lifecycle.C) r10
            r18 = r12
            z0.E1 r12 = Rb.n.f17009d
            java.lang.Object r12 = r15.y(r12)
            bc.a r12 = (p036bc.a) r12
            r19 = r13
            long r12 = r12.f35658p
            java.lang.String r12 = com.apple.android.music.utils.ExtensionsKt.A(r12)
            java.lang.Object r13 = r19.getValue()
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r28 = r16.getValue()
            r29 = r14
            r14 = r28
            java.lang.String r14 = (java.lang.String) r14
            r28 = r3
            r3 = -823964222(0xffffffffcee34dc2, float:-1.906762E9)
            r15.P(r3)
            boolean r3 = r15.C(r5)
            boolean r30 = r15.O(r12)
            r3 = r3 | r30
            boolean r30 = r15.C(r10)
            r3 = r3 | r30
            r30 = r3
            java.lang.Object r3 = r15.A()
            if (r30 != 0) goto L1ee
            if (r3 != r2) goto L1f6
        L1ee:
            w7.r r3 = new w7.r
            r3.<init>(r5, r12, r10)
            r15.t(r3)
        L1f6:
            oi.l r3 = (p308oi.l) r3
            r12 = 0
            r15.Y(r12)
            p506z0.V.b(r13, r14, r10, r3, r15)
            java.lang.Object r3 = r19.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r10 = r16.getValue()
            java.lang.String r10 = (java.lang.String) r10
            r12 = -823932401(0xffffffffcee3ca0f, float:-1.9108351E9)
            r15.P(r12)
            boolean r3 = r15.e(r3)
            boolean r10 = r15.O(r10)
            r3 = r3 | r10
            java.lang.Object r10 = r15.A()
            if (r3 != 0) goto L226
            if (r10 != r2) goto L24b
        L226:
            J9.a r3 = r5.getPlaylistSession()
            if (r3 == 0) goto L231
            int r3 = r3.numOfItems()
            goto L232
        L231:
            r3 = 0
        L232:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>(r3)
            r12 = 0
        L238:
            if (r12 >= r3) goto L244
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            r10.add(r13)
            int r12 = r12 + 1
            goto L238
        L244:
            z0.C0 r10 = C4.f.h(r10)
            r15.t(r10)
        L24b:
            z0.t0 r10 = (p506z0.InterfaceC7000t0) r10
            r12 = 0
            r15.Y(r12)
            z0.E1 r3 = p312p1.C5675o0.l
            java.lang.Object r3 = r15.y(r3)
            d1.a r3 = (p069d1.a) r3
            r13 = 3
            U.L r13 = U.O.a(r12, r15, r13)
            r12 = -823919527(0xffffffffcee3fc59, float:-1.912483E9)
            r15.P(r12)
            boolean r12 = r15.O(r10)
            boolean r14 = r15.C(r3)
            r12 = r12 | r14
            java.lang.Object r14 = r15.A()
            if (r12 != 0) goto L275
            if (r14 != r2) goto L27e
        L275:
            w7.B r14 = new w7.B
            r12 = 0
            r14.<init>(r0, r3, r10, r12)
            r15.t(r14)
        L27e:
            oi.r r14 = (p308oi.r) r14
            r12 = 0
            r15.Y(r12)
            java.lang.String r12 = "lazyListState"
            kotlin.jvm.internal.l.g(r13, r12)
            java.lang.String r12 = "onMove"
            kotlin.jvm.internal.l.g(r14, r12)
            r12 = -645045624(0xffffffffd98d6288, float:-4.9745385E15)
            r15.P(r12)
            r12 = 0
            float r0 = (float) r12
            S.T0 r12 = new S.T0
            r12.<init>(r0, r0, r0, r0)
            r19 = r3
            float r3 = Ck.C1035u.f2411a
            r8 = 1347434050(0x50503642, float:1.3972867E10)
            r15.P(r8)
            boolean r8 = r15.O(r13)
            r16 = r8
            java.lang.Object r8 = r15.A()
            if (r16 != 0) goto L2b6
            if (r8 != r2) goto L2b4
            goto L2b6
        L2b4:
            r6 = 0
            goto L2bf
        L2b6:
            Ck.d0 r8 = new Ck.d0
            r6 = 0
            r8.<init>(r13, r6)
            r15.t(r8)
        L2bf:
            oi.a r8 = (p308oi.a) r8
            r15.Y(r6)
            Ck.u0 r6 = com.apple.android.music.library3.W.d(r13, r8, r15)
            z0.E1 r8 = p312p1.C5675o0.f67966h
            java.lang.Object r8 = r15.y(r8)
            O1.c r8 = (O1.c) r8
            float r34 = r8.A1(r3)
            r41 = r5
            java.lang.Object r5 = r15.A()
            if (r5 != r2) goto L2e4
            ei.e r5 = r15.p()
            z0.e1 r5 = I.B0.f(r5, r15)
        L2e4:
            Nj.G r5 = (Nj.G) r5
            z0.t0 r33 = C4.f.j(r14, r15)
            z0.E1 r14 = p312p1.C5675o0.f67971n
            java.lang.Object r14 = r15.y(r14)
            O1.n r14 = (O1.n) r14
            r42 = r10
            float r10 = S.O0.d(r12, r14)
            float r10 = r8.A1(r10)
            r43 = r9
            float r9 = S.O0.c(r12, r14)
            float r9 = r8.A1(r9)
            r44 = r4
            float r4 = r8.A1(r0)
            float r0 = r8.A1(r0)
            Ck.a r8 = new Ck.a
            r8.<init>(r10, r9, r4, r0)
            r0 = 1347465600(0x5050b180, float:1.4005174E10)
            r15.P(r0)
            boolean r0 = r15.O(r13)
            java.lang.Object r4 = r15.A()
            if (r0 != 0) goto L32a
            if (r4 != r2) goto L328
            goto L32a
        L328:
            r9 = 0
            goto L333
        L32a:
            Ck.e0 r4 = new Ck.e0
            r9 = 0
            r4.<init>(r13, r9)
            r15.t(r4)
        L333:
            oi.a r4 = (p308oi.a) r4
            r15.Y(r9)
            z0.M r0 = C4.f.f(r4)
            java.lang.Object r4 = r0.getValue()
            O.D0 r4 = (O.D0) r4
            r9 = 1347468268(0x5050bbec, float:1.4007906E10)
            r15.P(r9)
            boolean r9 = r15.O(r5)
            boolean r10 = r15.O(r13)
            r9 = r9 | r10
            boolean r3 = r15.d(r3)
            r3 = r3 | r9
            boolean r9 = r15.O(r12)
            r3 = r3 | r9
            boolean r9 = r15.O(r6)
            r3 = r3 | r9
            boolean r4 = r15.O(r4)
            r3 = r3 | r4
            java.lang.Object r4 = r15.A()
            if (r3 != 0) goto L371
            if (r4 != r2) goto L36e
            goto L371
        L36e:
            r3 = r24
            goto L3c8
        L371:
            Ck.r0 r30 = new Ck.r0
            java.lang.Object r0 = r0.getValue()
            O.D0 r0 = (O.D0) r0
            int[] r3 = Ck.n0.a.f2384a
            int r0 = r0.ordinal()
            r0 = r3[r0]
            r3 = r24
            if (r0 == r3) goto L397
            r4 = 2
            if (r0 != r4) goto L391
            Ck.g0 r0 = new Ck.g0
            r12 = 0
            r0.<init>(r12)
        L38e:
            r39 = r0
            goto L39e
        L391:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L397:
            r12 = 0
            Ck.f0 r0 = new Ck.f0
            r0.<init>(r12)
            goto L38e
        L39e:
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "scroller"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "layoutDirection"
            kotlin.jvm.internal.l.g(r14, r0)
            Ck.q0 r0 = new Ck.q0
            r0.<init>(r13)
            r40 = 320(0x140, float:4.48E-43)
            r37 = 0
            r31 = r0
            r32 = r5
            r36 = r6
            r35 = r8
            r38 = r14
            r30.<init>(r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            r4 = r30
            r15.t(r4)
        L3c8:
            r9 = r4
            Ck.r0 r9 = (Ck.r0) r9
            r12 = 0
            r15.Y(r12)
            r15.Y(r12)
            z0.T r0 = Ua.X.f22387a
            java.lang.Object r0 = r15.y(r0)
            Ua.c r0 = (Ua.C2452c) r0
            Ta.s r4 = Ta.C2393s.f21386a
            r4.getClass()
            Qj.l0 r4 = Ta.C2393s.f21389d
            z0.t0 r4 = C4.f.c(r4, r15)
            Qj.x0 r5 = r41.getEditState()
            z0.t0 r5 = C4.f.c(r5, r15)
            r6 = -823901359(0xffffffffcee44351, float:-1.9148084E9)
            r15.P(r6)
            boolean r6 = r15.O(r5)
            java.lang.Object r8 = r15.A()
            if (r6 != 0) goto L3ff
            if (r8 != r2) goto L40b
        L3ff:
            w7.s r6 = new w7.s
            r6.<init>(r5, r0, r4)
            z0.M r8 = C4.f.f(r6)
            r15.t(r8)
        L40b:
            z0.D1 r8 = (p506z0.D1) r8
            r12 = 0
            r15.Y(r12)
            java.lang.Object r0 = r8.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L420
            r12 = 1065353216(0x3f800000, float:1.0)
            goto L421
        L420:
            r12 = 0
        L421:
            java.lang.Object r0 = r5.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r4 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED
            if (r0 != r4) goto L436
            float r0 = Ta.C2389n.f21350g
            I.C r0 = I.D.f6597d
            r4 = 5000(0x1388, float:7.006E-42)
            r6 = 0
            r8 = 2
            I.R0 r0 = I.C1251m.f(r4, r6, r0, r8)
            goto L440
        L436:
            r6 = 0
            r8 = 2
            I.C r0 = I.D.f6597d
            r4 = 250(0xfa, float:3.5E-43)
            I.R0 r0 = I.C1251m.f(r4, r6, r0, r8)
        L440:
            r17 = 20
            java.lang.String r14 = "tracksAlpha"
            r16 = 3072(0xc00, float:4.305E-42)
            r4 = r18
            r18 = r13
            r13 = r0
            r0 = r29
            z0.D1 r8 = I.C1239g.b(r12, r13, r14, r15, r16, r17)
            r10 = r15
            O0.e r12 = O0.c.a.f14339a
            m1.a0 r12 = S.C2076l.d(r12, r6)
            long r13 = r10.f86140T
            int r6 = java.lang.Long.hashCode(r13)
            z0.J0 r13 = r10.T()
            O0.i r14 = O0.h.c(r1, r10)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r3 = r10.f86139S
            if (r3 == 0) goto L478
            r10.H(r15)
            goto L47b
        L478:
            r10.r()
        L47b:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r12, r3, r10)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r3, r10)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r3, r6)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r3, r10)
            O0.i$a r3 = O0.i.a.f14365a
            r6 = 1229591780(0x494a14e4, float:827726.25)
            r10.P(r6)
            java.lang.Object r6 = r10.A()
            if (r6 != r2) goto L4b0
            D0.b r6 = new D0.b
            r12 = 9
            r6.<init>(r7, r12)
            r10.t(r6)
        L4b0:
            oi.l r6 = (p308oi.l) r6
            r12 = 0
            r10.Y(r12)
            O0.i r3 = p252m1.C5460n0.a(r3, r6)
            r6 = 1229596296(0x494a2688, float:828008.5)
            r10.P(r6)
            boolean r6 = r10.O(r8)
            java.lang.Object r12 = r10.A()
            if (r6 != 0) goto L4cc
            if (r12 != r2) goto L4d6
        L4cc:
            K.b0 r12 = new K.b0
            r6 = 12
            r12.<init>(r8, r6)
            r10.t(r12)
        L4d6:
            oi.l r12 = (p308oi.l) r12
            r6 = 0
            r10.Y(r6)
            O0.i r3 = V0.L.a(r3, r12)
            r6 = 1229602884(0x494a4044, float:828420.25)
            r10.P(r6)
            java.lang.Object r6 = r10.A()
            if (r6 != r2) goto L4f8
            com.apple.mediaservices.amsuikit.pageview.d r6 = new com.apple.mediaservices.amsuikit.pageview.d
            r8 = r44
            r13 = 2
            r6.<init>(r8, r13, r11)
            r10.t(r6)
            goto L4fa
        L4f8:
            r8 = r44
        L4fa:
            oi.l r6 = (p308oi.l) r6
            r12 = 0
            r10.Y(r12)
            O0.i r3 = p252m1.C5467r0.a(r3, r6)
            r6 = 1229609447(0x494a59e7, float:828830.44)
            r10.P(r6)
            boolean r6 = r10.O(r5)
            r12 = r43
            boolean r13 = r10.d(r12)
            r6 = r6 | r13
            boolean r13 = r10.O(r4)
            r6 = r6 | r13
            boolean r13 = r10.d(r0)
            r6 = r6 | r13
            java.lang.Object r13 = r10.A()
            if (r6 != 0) goto L527
            if (r13 != r2) goto L52f
        L527:
            w7.t r13 = new w7.t
            r13.<init>(r5, r12, r0, r4)
            r10.t(r13)
        L52f:
            oi.l r13 = (p308oi.l) r13
            r12 = 0
            r10.Y(r12)
            O0.i r0 = S0.l.c(r3, r13)
            r3 = 8
            float r4 = (float) r3
            S.e$j r17 = S.C2057e.g(r4)
            r4 = 1229651000(0x494afc38, float:831427.5)
            r10.P(r4)
            r4 = r42
            boolean r6 = r10.O(r4)
            r13 = r41
            boolean r14 = r10.C(r13)
            r6 = r6 | r14
            r14 = r49
            boolean r15 = r10.C(r14)
            r6 = r6 | r15
            boolean r15 = r10.O(r5)
            r6 = r6 | r15
            r15 = r50
            boolean r16 = r10.C(r15)
            r6 = r6 | r16
            boolean r16 = r10.O(r9)
            r6 = r6 | r16
            r16 = 3670016(0x380000, float:5.142788E-39)
            r3 = r27 & r16
            r12 = 1048576(0x100000, float:1.469368E-39)
            if (r3 != r12) goto L577
            r3 = 1
            goto L578
        L577:
            r3 = 0
        L578:
            r3 = r3 | r6
            r6 = 29360128(0x1c00000, float:7.052966E-38)
            r6 = r27 & r6
            r12 = 8388608(0x800000, float:1.1754944E-38)
            if (r6 != r12) goto L583
            r6 = 1
            goto L584
        L583:
            r6 = 0
        L584:
            r3 = r3 | r6
            r12 = r19
            boolean r6 = r10.C(r12)
            r3 = r3 | r6
            r6 = r28
            boolean r16 = r10.O(r6)
            r3 = r3 | r16
            r16 = 1879048192(0x70000000, float:1.5845633E29)
            r58 = r0
            r0 = r27 & r16
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            if (r0 != r1) goto L5a0
            r0 = 1
            goto L5a1
        L5a0:
            r0 = 0
        L5a1:
            r0 = r0 | r3
            java.lang.Object r1 = r10.A()
            if (r0 != 0) goto L5aa
            if (r1 != r2) goto L5ac
        L5aa:
            r0 = r2
            goto L5b8
        L5ac:
            r23 = r2
            r47 = r7
            r45 = r8
            r0 = r10
            r46 = r11
            r2 = r1
            r1 = 0
            goto L5db
        L5b8:
            w7.u r2 = new w7.u
            r3 = r51
            r16 = r52
            r23 = r0
            r47 = r7
            r45 = r8
            r0 = r10
            r46 = r11
            r8 = r15
            r15 = r26
            r1 = 0
            r10 = r54
            r11 = r55
            r7 = r5
            r5 = r13
            r13 = r6
            r6 = r14
            r14 = r57
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0.t(r2)
        L5db:
            r19 = r2
            oi.l r19 = (p308oi.l) r19
            r0.Y(r1)
            r14 = r17
            r17 = 0
            r12 = r18
            r18 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r21 = 24576(0x6000, float:3.4438E-41)
            r22 = 492(0x1ec, float:6.9E-43)
            r11 = r58
            r20 = r0
            U.C2403c.a(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r15 = r20
            r0 = 1229711202(0x494be762, float:835190.1)
            r15.P(r0)
            java.lang.Object r0 = r25.getValue()
            Ta.n0 r0 = (Ta.n0) r0
            Ta.n0$b r2 = Ta.n0.b.f21362a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L67a
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L67a
            r0 = 1229716552(0x494bfc48, float:835524.5)
            r15.P(r0)
            java.lang.Object r0 = r15.A()
            r2 = r23
            if (r0 != r2) goto L62f
            Ua.C r0 = new Ua.C
            r11 = r46
            r3 = 1
            r0.<init>(r11, r3)
            r15.t(r0)
            goto L630
        L62f:
            r3 = 1
        L630:
            r11 = r0
            oi.a r11 = (p308oi.a) r11
            r0 = 1229718473(0x494c03c9, float:835644.56)
            java.lang.Object r0 = J3.C.d(r0, r15, r1)
            if (r0 != r2) goto L648
            N5.B r0 = new N5.B
            r8 = r45
            r4 = 16
            r0.<init>(r8, r4)
            r15.t(r0)
        L648:
            r12 = r0
            oi.a r12 = (p308oi.a) r12
            r15.Y(r1)
            java.lang.Object r0 = r53.getSecond()
            O1.f r0 = (O1.f) r0
            float r13 = r0.f14397a
            r0 = 1229721904(0x494c1130, float:835859.0)
            r15.P(r0)
            java.lang.Object r0 = r15.A()
            if (r0 != r2) goto L66e
            Sa.s r0 = new Sa.s
            r7 = r47
            r2 = 8
            r0.<init>(r7, r2)
            r15.t(r0)
        L66e:
            r14 = r0
            oi.a r14 = (p308oi.a) r14
            r15.Y(r1)
            r16 = 3126(0xc36, float:4.38E-42)
            Va.B.a(r11, r12, r13, r14, r15, r16)
            goto L67b
        L67a:
            r3 = 1
        L67b:
            r15.Y(r1)
            r15.Y(r3)
        L681:
            z0.S0 r12 = r15.a0()
            if (r12 == 0) goto L6a4
            w7.p r0 = new w7.p
            r1 = r48
            r2 = r49
            r3 = r50
            r4 = r51
            r5 = r52
            r6 = r53
            r7 = r54
            r8 = r55
            r9 = r56
            r10 = r57
            r11 = r59
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L6a4:
            return
        L6a5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }

    public static final void b(p308oi.a<kotlin.Unit> r15, boolean r16, boolean r17, int r18, p506z0.InterfaceC6988n r19, int r20) {
            r2 = r16
            r3 = r17
            r4 = r18
            java.lang.String r0 = "onClickAddSong"
            kotlin.jvm.internal.l.g(r15, r0)
            r0 = -435636072(0xffffffffe608b898, float:-1.6141175E23)
            r1 = r19
            z0.q r11 = r1.i(r0)
            boolean r0 = r11.C(r15)
            r1 = 2
            if (r0 == 0) goto L1d
            r0 = 4
            goto L1e
        L1d:
            r0 = r1
        L1e:
            r0 = r20 | r0
            boolean r5 = r11.c(r2)
            r14 = 32
            if (r5 == 0) goto L2a
            r5 = r14
            goto L2c
        L2a:
            r5 = 16
        L2c:
            r0 = r0 | r5
            boolean r5 = r11.c(r3)
            if (r5 == 0) goto L36
            r5 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r5 = 128(0x80, float:1.8E-43)
        L38:
            r0 = r0 | r5
            boolean r5 = r11.e(r4)
            if (r5 == 0) goto L42
            r5 = 2048(0x800, float:2.87E-42)
            goto L44
        L42:
            r5 = 1024(0x400, float:1.435E-42)
        L44:
            r0 = r0 | r5
            r5 = r0 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r5 != r6) goto L57
            boolean r5 = r11.j()
            if (r5 != 0) goto L52
            goto L57
        L52:
            r11.I()
            goto Ld8
        L57:
            r5 = 635524403(0x25e15533, float:3.9089011E-16)
            r11.P(r5)
            if (r2 != 0) goto L64
            r0 = r0 & 14
            p453w7.C6570g.a(r15, r11, r0)
        L64:
            r0 = 0
            r11.Y(r0)
            java.util.WeakHashMap<android.view.View, S.w1> r5 = S.w1.f18866x
            S.w1 r5 = S.w1.a.c(r11)
            S.b r5 = r5.f18869c
            z0.C0 r5 = r5.f18724d
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r6 = 1
            if (r5 != 0) goto L83
            if (r4 != 0) goto L83
            r5 = r6
            goto L84
        L83:
            r5 = r0
        L84:
            I.C r7 = I.D.f6597d
            r8 = 100
            I.R0 r9 = I.C1251m.f(r8, r0, r7, r1)
            H.N0 r9 = H.C1182p0.e(r9, r1)
            I.R0 r7 = I.C1251m.f(r8, r0, r7, r1)
            H.P0 r8 = H.C1182p0.f(r7, r1)
            w7.C$a r1 = new w7.C$a
            r1.<init>(r3)
            r7 = -925676352(0xffffffffc8d34cc0, float:-432742.0)
            H0.h r10 = H0.i.c(r7, r6, r1, r11)
            r6 = 0
            r7 = r9
            r9 = 0
            r12 = 196608(0x30000, float:2.75506E-40)
            r13 = 18
            H.S.d(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r3 == 0) goto Ld8
            O0.i$a r1 = O0.i.a.f14365a
            S.w1 r5 = S.w1.a.c(r11)
            S.z0 r6 = new S.z0
            S.b r5 = r5.f18873g
            r6.<init>(r5, r14)
            O0.i r1 = S.y1.c(r1, r6)
            z0.E1 r5 = Rb.n.f17008c
            java.lang.Object r5 = r11.y(r5)
            bc.l r5 = (p036bc.l) r5
            boolean r5 = r5.f35837x
            if (r5 == 0) goto Lcf
            float r0 = (float) r0
            goto Ld1
        Lcf:
            float r0 = com.apple.android.music.ui.modal.C4117p0.f50994b
        Ld1:
            O0.i r0 = S.C2062f1.f(r1, r0)
            E1.M.c(r0, r11)
        Ld8:
            z0.S0 r6 = r11.a0()
            if (r6 == 0) goto Le8
            w7.l r0 = new w7.l
            r1 = r15
            r5 = r20
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        Le8:
            return
    }

    public static final void c(H0.h r29, int r30, p308oi.l r31, H0.h r32, p308oi.l r33, boolean r34, p506z0.InterfaceC6988n r35, int r36) {
            r2 = r30
            r3 = r31
            r6 = r34
            r7 = r36
            r1 = 0
            java.lang.String r4 = "onPlaylistTitleUpdate"
            kotlin.jvm.internal.l.g(r3, r4)
            r4 = -2011992979(0xffffffff88136c6d, float:-4.4363657E-34)
            r5 = r35
            z0.q r4 = r5.i(r4)
            boolean r5 = r4.e(r2)
            if (r5 == 0) goto L20
            r5 = 32
            goto L22
        L20:
            r5 = 16
        L22:
            r5 = r5 | r7
            r8 = r7 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L33
            boolean r8 = r4.C(r3)
            if (r8 == 0) goto L30
            r8 = 256(0x100, float:3.59E-43)
            goto L32
        L30:
            r8 = 128(0x80, float:1.8E-43)
        L32:
            r5 = r5 | r8
        L33:
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            boolean r8 = r4.c(r6)
            if (r8 == 0) goto L3e
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L40
        L3e:
            r8 = 65536(0x10000, float:9.1835E-41)
        L40:
            r5 = r5 | r8
            r8 = 74899(0x12493, float:1.04956E-40)
            r8 = r8 & r5
            r10 = 74898(0x12492, float:1.04954E-40)
            if (r8 != r10) goto L59
            boolean r8 = r4.j()
            if (r8 != 0) goto L51
            goto L59
        L51:
            r4.I()
            r5 = r33
            r8 = r4
            goto L3f6
        L59:
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            r10 = 1338580781(0x4fc91f2d, float:6.748527E9)
            r4.P(r10)
            java.lang.Object r10 = r4.A()
            if (r10 != r8) goto L71
            Bc.b r10 = new Bc.b
            r11 = 11
            r10.<init>(r11)
            r4.t(r10)
        L71:
            oi.l r10 = (p308oi.l) r10
            r4.Y(r1)
            z0.E1 r11 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r11 = r4.y(r11)
            r27 = r11
            android.content.Context r27 = (android.content.Context) r27
            g8.a r11 = new g8.a
            r12 = 38
            long r12 = O1.q.k(r12)
            r14 = 41
            long r16 = O1.q.k(r14)
            r15 = 20
            r14 = 2131296321(0x7f090041, float:1.8210555E38)
            r11.<init>(r12, r14, r15, r16)
            r12 = 6
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            r14 = r29
            r14.invoke(r4, r13)
            androidx.lifecycle.g0 r13 = p393t3.a.a(r4)
            if (r13 == 0) goto L40c
            boolean r15 = r13 instanceof androidx.lifecycle.InterfaceC2919q
            if (r15 == 0) goto Lb4
            r15 = r13
            androidx.lifecycle.q r15 = (androidx.lifecycle.InterfaceC2919q) r15
            s3.a r15 = r15.getDefaultViewModelCreationExtras()
        Lb1:
            r33 = r12
            goto Lb7
        Lb4:
            s3.a$a r15 = p374s3.a.C0822a.f75177b
            goto Lb1
        Lb7:
            kotlin.jvm.internal.H r12 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r0 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r0 = r12.b(r0)
            androidx.lifecycle.b0 r0 = p393t3.b.a(r0, r13, r15, r4)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r0
            Qj.x0 r12 = r0.getEditState()
            z0.t0 r12 = C4.f.c(r12, r4)
            Qj.x0 r13 = r0.getTitleToShow()
            z0.t0 r13 = C4.f.c(r13, r4)
            r15 = 1338594636(0x4fc9554c, float:6.755621E9)
            r4.P(r15)
            java.lang.Object r15 = r4.A()
            if (r15 != r8) goto Lea
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            z0.C0 r15 = C4.f.h(r15)
            r4.t(r15)
        Lea:
            z0.t0 r15 = (p506z0.InterfaceC7000t0) r15
            r9 = 1338596660(0x4fc95d34, float:6.756657E9)
            java.lang.Object r9 = J3.C.d(r9, r4, r1)
            if (r9 != r8) goto L101
            w7.n r9 = new w7.n
            r9.<init>(r12, r1)
            z0.M r9 = C4.f.f(r9)
            r4.t(r9)
        L101:
            z0.D1 r9 = (p506z0.D1) r9
            r4.Y(r1)
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            O0.i$a r12 = O0.i.a.f14365a
            if (r9 == 0) goto L3e0
            r9 = -1452153808(0xffffffffa971e430, float:-5.371067E-14)
            r4.P(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r33)
            r1 = r32
            r1.invoke(r4, r9)
            r9 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.e(r12, r9)
            if (r6 == 0) goto L132
            float r17 = com.apple.android.music.ui.modal.L.f50719h
        L12d:
            r9 = r17
            r17 = r12
            goto L135
        L132:
            float r17 = com.apple.android.music.ui.modal.L.f50716e
            goto L12d
        L135:
            float r12 = com.apple.android.music.ui.modal.L.f50721j
            O0.i r1 = S.O0.i(r1, r12, r9, r12, r12)
            r9 = 1338642990(0x4fca122e, float:6.780378E9)
            r4.P(r9)
            boolean r9 = r4.C(r0)
            boolean r18 = r4.O(r13)
            r9 = r9 | r18
            r5 = r5 & 896(0x380, float:1.256E-42)
            r6 = 256(0x100, float:3.59E-43)
            if (r5 != r6) goto L153
            r6 = 1
            goto L154
        L153:
            r6 = 0
        L154:
            r6 = r6 | r9
            java.lang.Object r9 = r4.A()
            if (r6 != 0) goto L15d
            if (r9 != r8) goto L165
        L15d:
            w7.o r9 = new w7.o
            r9.<init>(r0, r3, r15, r13)
            r4.t(r9)
        L165:
            oi.l r9 = (p308oi.l) r9
            r6 = 0
            r4.Y(r6)
            O0.i r1 = T0.C2337e.a(r1, r9)
            r6 = 3
            r9 = 0
            O0.i r1 = K.C1539i0.b(r1, r9, r6)
            O0.e$b r6 = O0.c.a.f14349k
            r9 = 2
            O0.i r1 = S.C2062f1.v(r1, r6, r9)
            r6 = 1338667022(0x4fca700e, float:6.7926825E9)
            r4.P(r6)
            java.lang.Object r6 = r4.A()
            if (r6 != r8) goto L192
            W.n r6 = new W.n
            r9 = 14
            r6.<init>(r10, r9)
            r4.t(r6)
        L192:
            oi.l r6 = (p308oi.l) r6
            r9 = 0
            r4.Y(r9)
            O0.i r1 = p252m1.C5467r0.a(r1, r6)
            r6 = 1338672198(0x4fca8446, float:6.7953326E9)
            r4.P(r6)
            java.lang.Object r6 = r4.A()
            if (r6 != r8) goto L1b1
            Sa.y r6 = new Sa.y
            r9 = 4
            r6.<init>(r9)
            r4.t(r6)
        L1b1:
            oi.l r6 = (p308oi.l) r6
            r9 = 0
            r4.Y(r9)
            O0.i r1 = V0.L.a(r1, r6)
            r6 = 1338676197(0x4fca93e5, float:6.79738E9)
            r4.P(r6)
            java.lang.Object r6 = r4.A()
            if (r6 != r8) goto L1d1
            Pb.c r6 = new Pb.c
            r9 = 8
            r6.<init>(r9)
            r4.t(r6)
        L1d1:
            oi.l r6 = (p308oi.l) r6
            r9 = 0
            r4.Y(r9)
            O0.i r1 = S0.l.b(r1, r6)
            java.lang.Object r6 = r13.getValue()
            r9 = r6
            java.lang.String r9 = (java.lang.String) r9
            boolean r6 = r0.isPlaylistCollaborator()
            if (r6 != 0) goto L1f9
            Qj.x0 r6 = r0.getEditState()
            java.lang.Object r6 = r6.getValue()
            r19 = r1
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING
            if (r6 == r1) goto L1fb
            r1 = 1
        L1f7:
            r6 = 0
            goto L1fd
        L1f9:
            r19 = r1
        L1fb:
            r1 = 0
            goto L1f7
        L1fd:
            boolean r20 = r0.isEmptyState(r4, r6)
            if (r20 == 0) goto L21d
            r6 = -1450077893(0xffffffffa991913b, float:-6.464487E-14)
            r4.P(r6)
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r6 = r4.y(r6)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.f35699b
            z1.X r6 = r6.d(r4)
            r11 = 0
            r4.Y(r11)
        L21b:
            r11 = r6
            goto L22c
        L21d:
            r6 = -1449981700(0xffffffffa99308fc, float:-6.52967E-14)
            r4.P(r6)
            z1.X r6 = r11.d(r4)
            r11 = 0
            r4.Y(r11)
            goto L21b
        L22c:
            w0.u5 r6 = Xb.m.b(r4)
            r20 = r1
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r4.y(r1)
            bc.a r1 = (p036bc.a) r1
            r22 = r9
            r21 = r10
            long r9 = r1.l
            r1 = 1065353216(0x3f800000, float:1.0)
            long r9 = V0.C2558y.b(r9, r1)
            r1 = -2
            r7 = 0
            w0.u5 r1 = p446w0.C6510u5.b(r6, r9, r7, r1)
            r6 = 1338683338(0x4fcaafca, float:6.8010363E9)
            r4.P(r6)
            boolean r6 = r4.O(r13)
            r9 = 256(0x100, float:3.59E-43)
            if (r5 != r9) goto L25c
            r5 = 1
            goto L25d
        L25c:
            r5 = 0
        L25d:
            r5 = r5 | r6
            java.lang.Object r6 = r4.A()
            if (r5 != 0) goto L266
            if (r6 != r8) goto L26f
        L266:
            com.apple.mediaservices.amskit.purchase.google.a r6 = new com.apple.mediaservices.amskit.purchase.google.a
            r5 = 1
            r6.<init>(r3, r13, r15, r5)
            r4.t(r6)
        L26f:
            r10 = r6
            oi.l r10 = (p308oi.l) r10
            r9 = 0
            r4.Y(r9)
            H0.h r14 = p453w7.C6564a.f80443a
            r5 = r21
            r21 = 0
            r24 = 1572864(0x180000, float:2.204052E-39)
            r18 = r12
            r12 = 0
            r13 = 0
            r16 = 0
            r6 = r17
            r17 = 0
            r9 = r18
            r18 = 0
            r15 = r8
            r8 = r19
            r19 = 0
            r23 = r15
            r15 = r20
            r20 = 0
            r25 = 0
            r26 = 16176(0x3f30, float:2.2667E-41)
            r28 = r22
            r22 = r1
            r1 = r23
            r23 = r4
            r4 = r9
            r9 = r28
            Xb.m.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r8 = r23
            r9 = 1338709390(0x4fcb158e, float:6.814375E9)
            r8.P(r9)
            java.lang.Object r9 = r8.A()
            r10 = 0
            if (r9 != r1) goto L2c1
            z0.B0 r9 = new z0.B0
            r9.<init>(r10)
            r8.t(r9)
        L2c1:
            z0.s0 r9 = (p506z0.InterfaceC6998s0) r9
            r12 = 0
            r8.Y(r12)
            J9.a r12 = r0.getPlaylistSession()
            if (r12 == 0) goto L2d2
            int r12 = r12.numOfItems()
            goto L2d3
        L2d2:
            r12 = 0
        L2d3:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r13 = 1338713001(0x4fcb23a9, float:6.8162237E9)
            r8.P(r13)
            boolean r13 = r8.C(r0)
            java.lang.Object r14 = r8.A()
            if (r13 != 0) goto L2e9
            if (r14 != r1) goto L2f1
        L2e9:
            w7.D r14 = new w7.D
            r14.<init>(r0, r9, r7)
            r8.t(r14)
        L2f1:
            oi.p r14 = (p308oi.p) r14
            r0 = 0
            r8.Y(r0)
            p506z0.V.g(r12, r14, r8)
            if (r2 <= 0) goto L3db
            O0.i r17 = com.apple.android.music.utils.ExtensionsKt.u(r6)
            float r21 = com.apple.android.music.ui.modal.L.f50718g
            r22 = 2
            r19 = 0
            r20 = r4
            r18 = r4
            O0.i r0 = S.O0.j(r17, r18, r19, r20, r21, r22)
            long r6 = r9.m()
            int r1 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            r4 = 2131886128(0x7f120030, float:1.9406826E38)
            if (r1 != 0) goto L332
            r1 = -1448956964(0xffffffffa9a2abdc, float:-7.224058E-14)
            r8.P(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r1 = O1.q.q(r4, r2, r1, r8)
            r9 = 0
            r8.Y(r9)
            r9 = 0
            goto L3d7
        L332:
            r1 = -1448726851(0xffffffffa9a62ebd, float:-7.379989E-14)
            r8.P(r1)
            android.content.res.Resources r1 = r27.getResources()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r1 = r1.getQuantityString(r4, r2, r6)
            com.apple.android.music.utils.i r4 = com.apple.android.music.utils.C4153i.f51285a
            long r6 = r9.m()
            r4.getClass()
            int r4 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            r9 = 2132017998(0x7f14034e, float:1.967429E38)
            if (r4 > 0) goto L35b
            java.lang.String r4 = ""
            goto L3cb
        L35b:
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r4 = r4.getResources()
            java.util.concurrent.TimeUnit r12 = java.util.concurrent.TimeUnit.SECONDS
            long r13 = r12.toHours(r6)
            long r6 = r12.toMinutes(r6)
            java.util.concurrent.TimeUnit r12 = java.util.concurrent.TimeUnit.HOURS
            long r15 = r12.toMinutes(r13)
            long r6 = r6 - r15
            int r12 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            r15 = 2131886099(0x7f120013, float:1.9406767E38)
            if (r12 <= 0) goto L3bb
            int r10 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            r11 = 2131886098(0x7f120012, float:1.9406765E38)
            if (r10 <= 0) goto L3aa
            int r10 = (int) r13
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.String r10 = r4.getQuantityString(r11, r10, r12)
            int r6 = (int) r6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r6 = r4.getQuantityString(r15, r6, r7)
            java.lang.Object[] r6 = new java.lang.Object[]{r10, r6}
            java.lang.String r4 = r4.getString(r9, r6)
            kotlin.jvm.internal.l.d(r4)
            goto L3cb
        L3aa:
            int r6 = (int) r13
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r4 = r4.getQuantityString(r11, r6, r7)
            kotlin.jvm.internal.l.d(r4)
            goto L3cb
        L3bb:
            int r6 = (int) r6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r4 = r4.getQuantityString(r15, r6, r7)
            kotlin.jvm.internal.l.d(r4)
        L3cb:
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r4}
            java.lang.String r1 = O1.q.r(r9, r1, r8)
            r9 = 0
            r8.Y(r9)
        L3d7:
            D1.v.b(r1, r0, r8, r9)
            goto L3dc
        L3db:
            r9 = 0
        L3dc:
            r8.Y(r9)
            goto L3f6
        L3e0:
            r9 = r1
            r8 = r4
            r5 = r10
            r6 = r12
            r0 = -1448255868(0xffffffffa9ad5e84, float:-7.699139E-14)
            r8.P(r0)
            r0 = 1
            float r0 = (float) r0
            O0.i r0 = S.C2062f1.n(r6, r0)
            E1.M.c(r0, r8)
            r8.Y(r9)
        L3f6:
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L40b
            w7.q r0 = new w7.q
            r1 = r29
            r4 = r32
            r6 = r34
            r7 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L40b:
            return
        L40c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }

    public static final void d(p506z0.InterfaceC6988n r27, int r28) {
            r0 = r28
            r1 = -1464589581(0xffffffffa8b422f3, float:-1.9999171E-14)
            r2 = r27
            z0.q r1 = r2.i(r1)
            if (r0 != 0) goto L1a
            boolean r2 = r1.j()
            if (r2 != 0) goto L14
            goto L1a
        L14:
            r1.I()
            r23 = r1
            goto L62
        L1a:
            r2 = 2132019186(0x7f1407f2, float:1.96767E38)
            java.lang.String r2 = O1.q.s(r1, r2)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r1.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.l
            r5 = 1058642330(0x3f19999a, float:0.6)
            long r4 = V0.C2558y.b(r3, r5)
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r1.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35699b
            z1.X r22 = r3.d(r1)
            r21 = 0
            r24 = 0
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r25 = 0
            r26 = 131066(0x1fffa, float:1.83663E-40)
            r23 = r1
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L62:
            z0.S0 r1 = r23.a0()
            if (r1 == 0) goto L6f
            X2.x r2 = new X2.x
            r2.<init>(r0)
            r1.f85921d = r2
        L6f:
            return
    }
}
