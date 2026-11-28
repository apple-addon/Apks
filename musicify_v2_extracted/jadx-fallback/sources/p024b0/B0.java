package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p311p0.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f34157a;

        public a(long r1) {
                r0 = this;
                r0.<init>()
                r0.f34157a = r1
                return
        }

        @Override // p311p0.r
        public final long a() {
                r2 = this;
                long r0 = r2.f34157a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p024b0.InterfaceC3024m1 f34158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p311p0.p0 f34159b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1", f = "CoreTextField.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f34160a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p173i1.E f34161b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p024b0.InterfaceC3024m1 f34162c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ p311p0.p0 f34163d;

            /* JADX INFO: renamed from: b0.B0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1", f = "CoreTextField.kt", l = {1114}, m = "invokeSuspend", v = 1)
            public static final class C0412a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f34164a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p173i1.E f34165b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p024b0.InterfaceC3024m1 f34166c;

                public C0412a(p173i1.E r1, p024b0.InterfaceC3024m1 r2, kotlin.coroutines.Continuation<? super b0.B0.b.a.C0412a> r3) {
                        r0 = this;
                        r0.f34165b = r1
                        r0.f34166c = r2
                        r1 = 2
                        r0.<init>(r1, r3)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        b0.B0$b$a$a r2 = new b0.B0$b$a$a
                        i1.E r0 = r1.f34165b
                        b0.m1 r1 = r1.f34166c
                        r2.<init>(r0, r1, r3)
                        return r2
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        r0 = this;
                        Nj.G r1 = (Nj.G) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        b0.B0$b$a$a r0 = (b0.B0.b.a.C0412a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                        r4 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r4.f34164a
                        r2 = 1
                        if (r1 == 0) goto L15
                        if (r1 != r2) goto Ld
                        p020ai.r.b(r5)
                        goto L30
                    Ld:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L15:
                        p020ai.r.b(r5)
                        r4.f34164a = r2
                        b0.Z0 r5 = new b0.Z0
                        r1 = 0
                        i1.E r2 = r4.f34165b
                        b0.m1 r3 = r4.f34166c
                        r5.<init>(r2, r3, r1)
                        java.lang.Object r4 = Nj.H.e(r5, r4)
                        if (r4 != r0) goto L2b
                        goto L2d
                    L2b:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                    L2d:
                        if (r4 != r0) goto L30
                        return r0
                    L30:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                        return r4
                }
            }

            /* JADX INFO: renamed from: b0.B0$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2", f = "CoreTextField.kt", l = {1117}, m = "invokeSuspend", v = 1)
            public static final class C0413b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f34167a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p173i1.E f34168b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p311p0.p0 f34169c;

                public C0413b(p173i1.E r1, p311p0.p0 r2, kotlin.coroutines.Continuation<? super b0.B0.b.a.C0413b> r3) {
                        r0 = this;
                        r0.f34168b = r1
                        r0.f34169c = r2
                        r1 = 2
                        r0.<init>(r1, r3)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        b0.B0$b$a$b r2 = new b0.B0$b$a$b
                        i1.E r0 = r1.f34168b
                        p0.p0 r1 = r1.f34169c
                        r2.<init>(r0, r1, r3)
                        return r2
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        r0 = this;
                        Nj.G r1 = (Nj.G) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        b0.B0$b$a$b r0 = (b0.B0.b.a.C0413b) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                        r7 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r7.f34167a
                        r2 = 1
                        if (r1 == 0) goto L15
                        if (r1 != r2) goto Ld
                        p020ai.r.b(r8)
                        goto L2f
                    Ld:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L15:
                        p020ai.r.b(r8)
                        Ck.v r4 = new Ck.v
                        p0.p0 r8 = r7.f34169c
                        r1 = 1
                        r4.<init>(r8, r1)
                        r7.f34167a = r2
                        r3 = 0
                        r6 = 7
                        i1.E r1 = r7.f34168b
                        r2 = 0
                        r5 = r7
                        java.lang.Object r7 = O.n1.e(r1, r2, r3, r4, r5, r6)
                        if (r7 != r0) goto L2f
                        return r0
                    L2f:
                        kotlin.Unit r7 = kotlin.Unit.f62964a
                        return r7
                }
            }

            public a(p173i1.E r1, p024b0.InterfaceC3024m1 r2, p311p0.p0 r3, kotlin.coroutines.Continuation<? super b0.B0.b.a> r4) {
                    r0 = this;
                    r0.f34161b = r1
                    r0.f34162c = r2
                    r0.f34163d = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                    r3 = this;
                    b0.B0$b$a r0 = new b0.B0$b$a
                    b0.m1 r1 = r3.f34162c
                    p0.p0 r2 = r3.f34163d
                    i1.E r3 = r3.f34161b
                    r0.<init>(r3, r1, r2, r5)
                    r0.f34160a = r4
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    b0.B0$b$a r0 = (b0.B0.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r6)
                    java.lang.Object r6 = r5.f34160a
                    Nj.G r6 = (Nj.G) r6
                    Nj.I r0 = Nj.I.UNDISPATCHED
                    b0.B0$b$a$a r1 = new b0.B0$b$a$a
                    i1.E r2 = r5.f34161b
                    b0.m1 r3 = r5.f34162c
                    r4 = 0
                    r1.<init>(r2, r3, r4)
                    r3 = 1
                    Nj.C1699g.c(r6, r4, r0, r1, r3)
                    b0.B0$b$a$b r1 = new b0.B0$b$a$b
                    p0.p0 r5 = r5.f34163d
                    r1.<init>(r2, r5, r4)
                    Nj.C1699g.c(r6, r4, r0, r1, r3)
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
            }
        }

        public b(p024b0.InterfaceC3024m1 r1, p311p0.p0 r2) {
                r0 = this;
                r0.<init>()
                r0.f34158a = r1
                r0.f34159b = r2
                return
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final java.lang.Object invoke(p173i1.E r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r3 = this;
                b0.B0$b$a r0 = new b0.B0$b$a
                p0.p0 r1 = r3.f34159b
                r2 = 0
                b0.m1 r3 = r3.f34158a
                r0.<init>(r4, r3, r1, r2)
                java.lang.Object r3 = Nj.H.e(r0, r5)
                fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
                if (r3 != r4) goto L13
                return r3
            L13:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public static final void a(E1.L r65, p308oi.l r66, O0.i r67, p507z1.X r68, E1.Z r69, p308oi.l r70, Q.k r71, V0.i0 r72, boolean r73, int r74, int r75, E1.C1058q r76, p024b0.S0 r77, boolean r78, H0.h r79, p506z0.InterfaceC6988n r80, int r81, int r82) {
            r1 = r65
            r10 = r66
            r11 = r67
            r4 = r68
            r12 = r69
            r13 = r71
            r14 = r72
            r5 = r73
            r15 = r74
            r0 = r76
            r9 = r77
            r2 = r78
            r3 = r81
            r6 = r82
            r17 = 1
            r7 = 31062401(0x1d9f981, float:8.007123E-38)
            r8 = r80
            z0.q r7 = r8.i(r7)
            r8 = 6
            r19 = r3 & 6
            r80 = r8
            if (r19 != 0) goto L3c
            boolean r19 = r7.O(r1)
            if (r19 == 0) goto L37
            r19 = 4
            goto L39
        L37:
            r19 = 2
        L39:
            r19 = r3 | r19
            goto L3e
        L3c:
            r19 = r3
        L3e:
            r21 = r3 & 48
            r23 = 16
            if (r21 != 0) goto L51
            boolean r21 = r7.C(r10)
            if (r21 == 0) goto L4d
            r21 = 32
            goto L4f
        L4d:
            r21 = r23
        L4f:
            r19 = r19 | r21
        L51:
            r8 = 384(0x180, float:5.38E-43)
            r21 = 32
            r10 = r3 & 384(0x180, float:5.38E-43)
            r24 = 256(0x100, float:3.59E-43)
            if (r10 != 0) goto L68
            boolean r10 = r7.O(r11)
            if (r10 == 0) goto L64
            r10 = r24
            goto L66
        L64:
            r10 = 128(0x80, float:1.8E-43)
        L66:
            r19 = r19 | r10
        L68:
            r10 = r3 & 3072(0xc00, float:4.305E-42)
            r25 = 1024(0x400, float:1.435E-42)
            if (r10 != 0) goto L7b
            boolean r10 = r7.O(r4)
            if (r10 == 0) goto L77
            r10 = 2048(0x800, float:2.87E-42)
            goto L79
        L77:
            r10 = r25
        L79:
            r19 = r19 | r10
        L7b:
            r10 = r3 & 24576(0x6000, float:3.4438E-41)
            r27 = 8192(0x2000, float:1.148E-41)
            if (r10 != 0) goto L8e
            boolean r10 = r7.O(r12)
            if (r10 == 0) goto L8a
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L8c
        L8a:
            r10 = r27
        L8c:
            r19 = r19 | r10
        L8e:
            r10 = 196608(0x30000, float:2.75506E-40)
            r28 = r3 & r10
            r29 = 131072(0x20000, float:1.83671E-40)
            r30 = 65536(0x10000, float:9.1835E-41)
            if (r28 != 0) goto Laa
            r28 = r10
            r10 = r70
            boolean r31 = r7.C(r10)
            if (r31 == 0) goto La5
            r31 = r29
            goto La7
        La5:
            r31 = r30
        La7:
            r19 = r19 | r31
            goto Lae
        Laa:
            r28 = r10
            r10 = r70
        Lae:
            r31 = 1572864(0x180000, float:2.204052E-39)
            r32 = r3 & r31
            if (r32 != 0) goto Lc1
            boolean r32 = r7.O(r13)
            if (r32 == 0) goto Lbd
            r32 = 1048576(0x100000, float:1.469368E-39)
            goto Lbf
        Lbd:
            r32 = 524288(0x80000, float:7.34684E-40)
        Lbf:
            r19 = r19 | r32
        Lc1:
            r32 = 12582912(0xc00000, float:1.7632415E-38)
            r32 = r3 & r32
            if (r32 != 0) goto Ld4
            boolean r32 = r7.O(r14)
            if (r32 == 0) goto Ld0
            r32 = 8388608(0x800000, float:1.1754944E-38)
            goto Ld2
        Ld0:
            r32 = 4194304(0x400000, float:5.877472E-39)
        Ld2:
            r19 = r19 | r32
        Ld4:
            r32 = 100663296(0x6000000, float:2.4074124E-35)
            r32 = r3 & r32
            if (r32 != 0) goto Le7
            boolean r32 = r7.c(r5)
            if (r32 == 0) goto Le3
            r32 = 67108864(0x4000000, float:1.5046328E-36)
            goto Le5
        Le3:
            r32 = 33554432(0x2000000, float:9.403955E-38)
        Le5:
            r19 = r19 | r32
        Le7:
            r32 = 805306368(0x30000000, float:4.656613E-10)
            r32 = r3 & r32
            if (r32 != 0) goto Lfa
            boolean r32 = r7.e(r15)
            if (r32 == 0) goto Lf6
            r32 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lf8
        Lf6:
            r32 = 268435456(0x10000000, float:2.524355E-29)
        Lf8:
            r19 = r19 | r32
        Lfa:
            r32 = r6 & 6
            r8 = r75
            if (r32 != 0) goto L10e
            boolean r33 = r7.e(r8)
            if (r33 == 0) goto L109
            r33 = 4
            goto L10b
        L109:
            r33 = 2
        L10b:
            r33 = r6 | r33
            goto L110
        L10e:
            r33 = r6
        L110:
            r34 = r6 & 48
            if (r34 != 0) goto L11e
            boolean r34 = r7.O(r0)
            if (r34 == 0) goto L11c
            r23 = r21
        L11c:
            r33 = r33 | r23
        L11e:
            r3 = 384(0x180, float:5.38E-43)
            r4 = r6 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L12f
            boolean r4 = r7.O(r9)
            if (r4 == 0) goto L12b
            goto L12d
        L12b:
            r24 = 128(0x80, float:1.8E-43)
        L12d:
            r33 = r33 | r24
        L12f:
            r4 = r6 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L13d
            boolean r4 = r7.c(r2)
            if (r4 == 0) goto L13b
            r25 = 2048(0x800, float:2.87E-42)
        L13b:
            r33 = r33 | r25
        L13d:
            r4 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L14c
            r4 = 0
            boolean r18 = r7.c(r4)
            if (r18 == 0) goto L14a
            r27 = 16384(0x4000, float:2.2959E-41)
        L14a:
            r33 = r33 | r27
        L14c:
            r4 = r6 & r28
            if (r4 != 0) goto L15e
            r4 = r79
            boolean r18 = r7.C(r4)
            if (r18 == 0) goto L159
            goto L15b
        L159:
            r29 = r30
        L15b:
            r33 = r33 | r29
            goto L160
        L15e:
            r4 = r79
        L160:
            r8 = r33 | r31
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r19 & r18
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r2) goto L178
            r2 = 599187(0x92493, float:8.3964E-40)
            r2 = r2 & r8
            r3 = 599186(0x92492, float:8.39638E-40)
            if (r2 == r3) goto L176
            goto L178
        L176:
            r2 = 0
            goto L17a
        L178:
            r2 = r17
        L17a:
            r3 = r19 & 1
            boolean r2 = r7.s(r3, r2)
            if (r2 == 0) goto L9c4
            r7.z0()
            r2 = r81 & 1
            if (r2 == 0) goto L193
            boolean r2 = r7.g0()
            if (r2 == 0) goto L190
            goto L193
        L190:
            r7.I()
        L193:
            r7.Z()
            java.lang.Object r2 = r7.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L1a6
            T0.A r2 = new T0.A
            r2.<init>()
            r7.t(r2)
        L1a6:
            T0.A r2 = (T0.A) r2
            r18 = r2
            java.lang.Object r2 = r7.A()
            if (r2 != r3) goto L1ba
            l0.B0$a r2 = p233l0.B0.f63004a
            l0.c r2 = new l0.c
            r2.<init>()
            r7.t(r2)
        L1ba:
            l0.A0 r2 = (p233l0.A0) r2
            java.lang.Object r4 = r7.A()
            if (r4 != r3) goto L1ca
            E1.N r4 = new E1.N
            r4.<init>(r2)
            r7.t(r4)
        L1ca:
            E1.N r4 = (E1.N) r4
            r24 = r2
            z0.E1 r2 = p312p1.C5675o0.f67966h
            java.lang.Object r2 = r7.y(r2)
            O1.c r2 = (O1.c) r2
            r25 = r2
            z0.E1 r2 = p312p1.C5675o0.f67969k
            java.lang.Object r2 = r7.y(r2)
            D1.f$a r2 = (D1.f.a) r2
            r26 = r2
            z0.T r2 = p311p0.B0.f67495a
            java.lang.Object r2 = r7.y(r2)
            p0.A0 r2 = (p311p0.A0) r2
            r27 = r8
            long r8 = r2.f67490b
            z0.E1 r2 = p312p1.C5675o0.f67967i
            java.lang.Object r2 = r7.y(r2)
            T0.o r2 = (T0.InterfaceC2347o) r2
            r28 = r2
            z0.E1 r2 = p312p1.C5675o0.f67977t
            java.lang.Object r2 = r7.y(r2)
            p1.r1 r2 = (p312p1.r1) r2
            r29 = r2
            z0.E1 r2 = p312p1.C5675o0.f67973p
            java.lang.Object r2 = r7.y(r2)
            p1.a1 r2 = (p312p1.InterfaceC5645a1) r2
            r30 = r4
            r4 = r17
            if (r15 != r4) goto L219
            if (r5 != 0) goto L219
            boolean r4 = r0.f3148a
            if (r4 == 0) goto L219
            O.D0 r4 = O.D0.Horizontal
            goto L21b
        L219:
            O.D0 r4 = O.D0.Vertical
        L21b:
            r5 = -213744626(0xfffffffff342840e, float:-1.5411132E31)
            r7.P(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r4}
            L0.u r6 = p024b0.J1.f34271g
            r33 = r8
            int r8 = r4.ordinal()
            boolean r8 = r7.e(r8)
            java.lang.Object r9 = r7.A()
            if (r8 != 0) goto L23c
            if (r9 != r3) goto L23a
            goto L23c
        L23a:
            r8 = 1
            goto L245
        L23c:
            K.l1 r9 = new K.l1
            r8 = 1
            r9.<init>(r4, r8)
            r7.t(r9)
        L245:
            oi.a r9 = (p308oi.a) r9
            r8 = 0
            java.lang.Object r5 = L0.d.b(r5, r6, r9, r7, r8)
            r9 = r5
            b0.J1 r9 = (p024b0.J1) r9
            r7.Y(r8)
            z0.C0 r5 = r9.f34277f
            java.lang.Object r5 = r5.getValue()
            O.D0 r5 = (O.D0) r5
            if (r5 == r4) goto L271
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            O.D0 r1 = O.D0.Vertical
            if (r4 != r1) goto L265
            java.lang.String r1 = "only single-line, non-wrap text fields can scroll horizontally"
            goto L267
        L265:
            java.lang.String r1 = "single-line, non-wrap text fields can only scroll horizontally"
        L267:
            java.lang.String r2 = "Mismatching scroller orientation; "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L271:
            r4 = r19 & 14
            r5 = 4
            if (r4 != r5) goto L278
            r6 = 1
            goto L279
        L278:
            r6 = r8
        L279:
            r16 = 57344(0xe000, float:8.0356E-41)
            r5 = r19 & r16
            r8 = 16384(0x4000, float:2.2959E-41)
            if (r5 != r8) goto L284
            r5 = 1
            goto L285
        L284:
            r5 = 0
        L285:
            r5 = r5 | r6
            java.lang.Object r6 = r7.A()
            if (r5 != 0) goto L292
            if (r6 != r3) goto L28f
            goto L292
        L28f:
            r31 = r9
            goto L301
        L292:
            z1.c r5 = r1.f3071a
            E1.Y r5 = p024b0.b2.a(r12, r5)
            z1.W r6 = r1.f3073c
            if (r6 == 0) goto L2fb
            int r31 = p507z1.W.f86328c
            r31 = r9
            long r8 = r6.f86329a
            r35 = r8
            long r8 = r35 >> r21
            int r6 = (int) r8
            E1.B r8 = r5.f3105b
            int r6 = r8.b(r6)
            r37 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r35 & r37
            int r9 = (int) r9
            int r9 = r8.b(r9)
            int r10 = java.lang.Math.min(r6, r9)
            int r6 = java.lang.Math.max(r6, r9)
            z1.c$b r9 = new z1.c$b
            z1.c r5 = r5.f3104a
            r9.<init>(r5)
            z1.L r35 = new z1.L
            K1.i r52 = K1.i.f9876c
            r49 = 0
            r54 = 61439(0xefff, float:8.6094E-41)
            r36 = 0
            r38 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r47 = 0
            r48 = 0
            r50 = 0
            r53 = 0
            r35.<init>(r36, r38, r40, r41, r42, r43, r44, r45, r47, r48, r49, r50, r52, r53, r54)
            r5 = r35
            r9.a(r5, r10, r6)
            z1.c r5 = r9.i()
            E1.Y r6 = new E1.Y
            r6.<init>(r5, r8)
            goto L2fe
        L2fb:
            r31 = r9
            r6 = r5
        L2fe:
            r7.t(r6)
        L301:
            r10 = r6
            E1.Y r10 = (E1.Y) r10
            z1.c r5 = r10.f3104a
            z0.S0 r9 = r7.w()
            if (r9 == 0) goto L9bc
            r7.o(r9)
            boolean r6 = r7.O(r2)
            java.lang.Object r8 = r7.A()
            if (r6 != 0) goto L336
            if (r8 != r3) goto L31c
            goto L336
        L31c:
            r17 = r3
            r57 = r4
            r3 = r5
            r11 = r7
            r80 = r10
            r55 = r24
            r6 = r25
            r7 = r26
            r0 = r28
            r56 = r29
            r12 = r33
            r14 = 1
            r4 = r68
            r5 = r73
            goto L364
        L336:
            b0.U0 r8 = new b0.U0
            r6 = r2
            b0.k1 r2 = new b0.k1
            r35 = r8
            r8 = 0
            r17 = r3
            r57 = r4
            r3 = r5
            r15 = r6
            r11 = r7
            r80 = r10
            r55 = r24
            r6 = r25
            r7 = r26
            r0 = r28
            r56 = r29
            r12 = r33
            r10 = r35
            r14 = 1
            r4 = r68
            r5 = r73
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r10.<init>(r2, r9, r15)
            r11.t(r10)
            r8 = r10
        L364:
            r9 = r8
            b0.U0 r9 = (p024b0.U0) r9
            z1.c r2 = r1.f3071a
            r10 = r66
            r9.f34409u = r10
            r9.f34413z = r12
            b0.Q0 r8 = r9.f34406r
            r13 = r77
            r8.f34347b = r13
            r8.f34348c = r0
            r9.f34399j = r2
            b0.k1 r2 = r9.f34390a
            bi.x r8 = p042bi.x.f36258a
            z1.c r12 = r2.f34566a
            boolean r12 = kotlin.jvm.internal.l.c(r12, r3)
            if (r12 == 0) goto L3b9
            z1.X r12 = r2.f34567b
            boolean r12 = kotlin.jvm.internal.l.c(r12, r4)
            if (r12 == 0) goto L3b9
            boolean r12 = r2.f34570e
            if (r12 != r5) goto L3b9
            int r12 = r2.f34571f
            if (r12 != r14) goto L3b9
            int r12 = r2.f34568c
            r15 = 2147483647(0x7fffffff, float:NaN)
            if (r12 != r15) goto L3b9
            int r12 = r2.f34569d
            if (r12 != r14) goto L3b9
            O1.c r12 = r2.f34572g
            boolean r12 = kotlin.jvm.internal.l.c(r12, r6)
            if (r12 == 0) goto L3b9
            java.util.List<z1.c$d<z1.A>> r12 = r2.f34574i
            boolean r8 = kotlin.jvm.internal.l.c(r12, r8)
            if (r8 == 0) goto L3b9
            D1.f$a r8 = r2.f34573h
            if (r8 == r7) goto L3b5
            goto L3b9
        L3b5:
            r12 = r4
            r25 = r6
            goto L3c0
        L3b9:
            b0.k1 r2 = new b0.k1
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            goto L3b5
        L3c0:
            b0.k1 r3 = r9.f34390a
            if (r3 == r2) goto L3c6
            r9.f34404p = r14
        L3c6:
            r9.f34390a = r2
            E1.X r2 = r9.f34394e
            E1.l r3 = r9.f34393d
            r3.getClass()
            E1.m r4 = r3.f3136b
            z1.W r4 = r4.c()
            z1.W r5 = r1.f3073c
            boolean r4 = kotlin.jvm.internal.l.c(r5, r4)
            E1.L r6 = r3.f3135a
            z1.c r6 = r6.f3071a
            java.lang.String r6 = r6.f86347b
            z1.c r7 = r1.f3071a
            java.lang.String r8 = r7.f86347b
            boolean r6 = kotlin.jvm.internal.l.c(r6, r8)
            long r14 = r1.f3072b
            if (r6 != 0) goto L3f7
            E1.m r6 = new E1.m
            r6.<init>(r7, r14)
            r3.f3136b = r6
            r6 = 0
            r7 = 1
            goto L413
        L3f7:
            E1.L r6 = r3.f3135a
            long r6 = r6.f3072b
            boolean r6 = p507z1.W.c(r6, r14)
            if (r6 != 0) goto L411
            E1.m r6 = r3.f3136b
            int r7 = p507z1.W.g(r14)
            int r8 = p507z1.W.f(r14)
            r6.h(r7, r8)
            r6 = 1
        L40f:
            r7 = 0
            goto L413
        L411:
            r6 = 0
            goto L40f
        L413:
            r8 = -1
            if (r5 != 0) goto L421
            E1.m r5 = r3.f3136b
            r5.f3140d = r8
            r5.f3141e = r8
            r28 = r0
            r23 = r9
            goto L43d
        L421:
            r23 = r9
            long r8 = r5.f86329a
            boolean r5 = p507z1.W.d(r8)
            if (r5 != 0) goto L43b
            E1.m r5 = r3.f3136b
            r28 = r0
            int r0 = p507z1.W.g(r8)
            int r8 = p507z1.W.f(r8)
            r5.g(r0, r8)
            goto L43d
        L43b:
            r28 = r0
        L43d:
            r8 = 0
            if (r7 != 0) goto L448
            if (r6 != 0) goto L446
            if (r4 != 0) goto L446
            goto L448
        L446:
            r0 = r1
            goto L455
        L448:
            E1.m r0 = r3.f3136b
            r4 = -1
            r0.f3140d = r4
            r0.f3141e = r4
            r0 = 0
            r4 = 3
            E1.L r0 = E1.L.a(r1, r0, r8, r4)
        L455:
            E1.L r4 = r3.f3135a
            r3.f3135a = r0
            if (r2 == 0) goto L45e
            r2.a(r4, r0)
        L45e:
            java.lang.Object r0 = r11.A()
            r2 = r17
            if (r0 != r2) goto L46f
            b0.Z1 r0 = new b0.Z1
            r4 = 0
            r0.<init>(r4)
            r11.t(r0)
        L46f:
            b0.Z1 r0 = (p024b0.Z1) r0
            long r3 = java.lang.System.currentTimeMillis()
            boolean r5 = r0.f34456f
            if (r5 != 0) goto L489
            java.lang.Long r5 = r0.f34455e
            if (r5 == 0) goto L481
            long r8 = r5.longValue()
        L481:
            r5 = 5000(0x1388, float:7.006E-42)
            long r5 = (long) r5
            long r8 = r8 + r5
            int r5 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r5 <= 0) goto L492
        L489:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r0.f34455e = r3
            r0.a(r1)
        L492:
            java.lang.Object r3 = r11.A()
            if (r3 != r2) goto L4a2
            z0.S r3 = p506z0.V.f85954a
            ei.e r3 = r11.p()
            z0.e1 r3 = I.B0.f(r3, r11)
        L4a2:
            r8 = r3
            Nj.G r8 = (Nj.G) r8
            java.lang.Object r3 = r11.A()
            if (r3 != r2) goto L4b3
            Y.d r3 = new Y.d
            r3.<init>()
            r11.t(r3)
        L4b3:
            r9 = r3
            Y.a r9 = (Y.a) r9
            java.lang.Object r3 = r11.A()
            if (r3 != r2) goto L4c4
            p0.p0 r3 = new p0.p0
            r3.<init>(r0)
            r11.t(r3)
        L4c4:
            r4 = r3
            p0.p0 r4 = (p311p0.p0) r4
            r3 = r80
            E1.B r6 = r3.f3105b
            r4.f67659b = r6
            r5 = r69
            r4.f67663f = r5
            r80 = r0
            r7 = r23
            U5.V r0 = r7.f34410v
            r4.f67660c = r0
            r4.f67661d = r7
            z0.C0 r0 = r4.f67662e
            r0.setValue(r1)
            z1.W r0 = new z1.W
            r0.<init>(r14)
            r4.f67679x = r0
            z0.E1 r0 = p312p1.C5675o0.f67964f
            java.lang.Object r0 = r11.y(r0)
            p1.l0 r0 = (p312p1.InterfaceC5669l0) r0
            r4.f67665h = r0
            r4.f67666i = r8
            z0.E1 r0 = p312p1.C5675o0.f67974q
            java.lang.Object r0 = r11.y(r0)
            p1.e1 r0 = (p312p1.e1) r0
            r4.f67668k = r0
            z0.E1 r0 = p312p1.C5675o0.l
            java.lang.Object r0 = r11.y(r0)
            d1.a r0 = (p069d1.a) r0
            r4.l = r0
            r14 = r18
            r4.f67669m = r14
            r15 = 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r15)
            z0.C0 r15 = r4.f67670n
            r15.setValue(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r78)
            z0.C0 r15 = r4.f67671o
            r15.setValue(r0)
            r0 = 1966756105(0x753a5109, float:2.3618428E32)
            r11.P(r0)
            p0.C r0 = p311p0.C.EditableText
            z1.L r15 = r12.f86331a
            G1.c r15 = r15.f86291k
            p0.s r0 = p311p0.C5642z.b(r0, r15, r11)
            r4.f67667j = r0
            r0 = 0
            r11.Y(r0)
            r7.b()
            O0.i$a r15 = O0.i.a.f14365a
            boolean r0 = r11.C(r7)
            r10 = r27
            r12 = r10 & 7168(0x1c00, float:1.0045E-41)
            r18 = r0
            r0 = 2048(0x800, float:2.87E-42)
            if (r12 != r0) goto L549
            r0 = 1
            goto L54a
        L549:
            r0 = 0
        L54a:
            r0 = r18 | r0
            r27 = r10
            r10 = r27 & r16
            r13 = 16384(0x4000, float:2.2959E-41)
            if (r10 != r13) goto L557
            r16 = 1
            goto L559
        L557:
            r16 = 0
        L559:
            r0 = r0 | r16
            r13 = r30
            boolean r16 = r11.C(r13)
            r0 = r0 | r16
            r16 = r0
            r13 = r57
            r0 = 4
            if (r13 != r0) goto L56c
            r0 = 1
            goto L56d
        L56c:
            r0 = 0
        L56d:
            r0 = r16 | r0
            r16 = r27 & 112(0x70, float:1.57E-43)
            r57 = r13
            r13 = r16 ^ 48
            r16 = r12
            r12 = 32
            if (r13 <= r12) goto L589
            r12 = r76
            boolean r18 = r11.O(r12)
            if (r18 != 0) goto L586
        L583:
            r18 = r0
            goto L58c
        L586:
            r18 = r0
            goto L592
        L589:
            r12 = r76
            goto L583
        L58c:
            r0 = r27 & 48
            r1 = 32
            if (r0 != r1) goto L594
        L592:
            r0 = 1
            goto L595
        L594:
            r0 = 0
        L595:
            r0 = r18 | r0
            boolean r1 = r11.C(r6)
            r0 = r0 | r1
            boolean r1 = r11.C(r8)
            r0 = r0 | r1
            boolean r1 = r11.C(r9)
            r0 = r0 | r1
            boolean r1 = r11.C(r4)
            r0 = r0 | r1
            java.lang.Object r1 = r11.A()
            if (r0 != 0) goto L5ca
            if (r1 != r2) goto L5b4
            goto L5ca
        L5b4:
            r23 = r80
            r0 = r1
            r18 = r3
            r1 = r7
            r24 = r9
            r5 = r12
            r58 = r28
            r3 = r30
            r59 = r31
            r7 = r65
            r12 = r2
            r9 = r8
            r8 = r78
            goto L5ed
        L5ca:
            b0.t0 r0 = new b0.t0
            r23 = r80
            r18 = r3
            r1 = r7
            r5 = r12
            r58 = r28
            r3 = r30
            r59 = r31
            r12 = r2
            r7 = r4
            r4 = r65
            r2 = r78
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r24 = r7
            r7 = r4
            r4 = r24
            r24 = r9
            r9 = r8
            r8 = r2
            r11.t(r0)
        L5ed:
            oi.l r0 = (p308oi.l) r0
            O0.i r2 = T0.D.a(r15, r14)
            O0.i r0 = T0.C2337e.a(r2, r0)
            r2 = r71
            O0.i r0 = K.C1539i0.a(r0, r8, r2)
            r80 = r0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
            z0.t0 r0 = C4.f.j(r0, r11)
            r26 = r6
            kotlin.Unit r6 = kotlin.Unit.f62964a
            boolean r28 = r11.O(r0)
            boolean r29 = r11.C(r1)
            r28 = r28 | r29
            boolean r29 = r11.C(r3)
            r28 = r28 | r29
            boolean r29 = r11.C(r4)
            r28 = r28 | r29
            r29 = r0
            r0 = 32
            if (r13 <= r0) goto L62d
            boolean r30 = r11.O(r5)
            if (r30 != 0) goto L630
        L62d:
            r30 = r1
            goto L633
        L630:
            r30 = r1
            goto L637
        L633:
            r1 = r27 & 48
            if (r1 != r0) goto L639
        L637:
            r0 = 1
            goto L63a
        L639:
            r0 = 0
        L63a:
            r0 = r28 | r0
            java.lang.Object r1 = r11.A()
            if (r0 != 0) goto L655
            if (r1 != r12) goto L645
            goto L655
        L645:
            r60 = r80
            r0 = r1
            r80 = r9
            r28 = r14
            r8 = r26
            r1 = r30
            r14 = r2
            r30 = r3
            r9 = r6
            goto L66f
        L655:
            b0.v0 r0 = new b0.v0
            r1 = r6
            r6 = 0
            r60 = r80
            r80 = r9
            r28 = r14
            r8 = r26
            r9 = r1
            r14 = r2
            r2 = r29
            r1 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r30 = r3
            r11.t(r0)
        L66f:
            oi.p r0 = (p308oi.p) r0
            p506z0.V.g(r9, r0, r11)
            boolean r0 = r11.C(r1)
            java.lang.Object r2 = r11.A()
            if (r0 != 0) goto L680
            if (r2 != r12) goto L689
        L680:
            Sb.j0 r2 = new Sb.j0
            r0 = 2
            r2.<init>(r1, r0)
            r11.t(r2)
        L689:
            oi.l r2 = (p308oi.l) r2
            r0 = 8675309(0x845fed, float:1.2156697E-38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            p0.O r3 = new p0.O
            r3.<init>(r2)
            O0.i r6 = p173i1.M.b(r15, r0, r3)
            boolean r0 = r11.C(r1)
            r2 = 16384(0x4000, float:2.2959E-41)
            if (r10 != r2) goto L6a5
            r2 = 1
            goto L6a6
        L6a5:
            r2 = 0
        L6a6:
            r0 = r0 | r2
            r9 = r16
            r2 = 2048(0x800, float:2.87E-42)
            if (r9 != r2) goto L6af
            r2 = 1
            goto L6b0
        L6af:
            r2 = 0
        L6b0:
            r0 = r0 | r2
            boolean r2 = r11.C(r8)
            r0 = r0 | r2
            boolean r2 = r11.C(r4)
            r0 = r0 | r2
            java.lang.Object r2 = r11.A()
            if (r0 != 0) goto L6c6
            if (r2 != r12) goto L6c4
            goto L6c6
        L6c4:
            r5 = r8
            goto L6d4
        L6c6:
            b0.g0 r0 = new b0.g0
            r3 = r78
            r5 = r8
            r2 = r28
            r0.<init>(r1, r2, r3, r4, r5)
            r11.t(r0)
            r2 = r0
        L6d4:
            oi.l r2 = (p308oi.l) r2
            if (r78 == 0) goto L6e3
            b0.B1 r0 = new b0.B1
            r0.<init>(r2, r14)
            p1.G0$a r2 = p312p1.G0.f67799a
            O0.i r6 = O0.h.a(r6, r2, r0)
        L6e3:
            boolean r0 = r11.C(r4)
            java.lang.Object r2 = r11.A()
            if (r0 != 0) goto L6ef
            if (r2 != r12) goto L6f7
        L6ef:
            b0.A0 r2 = new b0.A0
            r2.<init>(r4)
            r11.t(r2)
        L6f7:
            r35 = r2
            androidx.compose.ui.input.pointer.PointerInputEventHandler r35 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r35
            i1.L r31 = new i1.L
            r36 = 4
            r34 = 0
            p0.p0$a r0 = r4.f67656B
            p0.p0$b r2 = r4.f67655A
            r32 = r0
            r33 = r2
            r31.<init>(r32, r33, r34, r35, r36)
            r0 = r31
            O0.i r0 = r6.d1(r0)
            i1.t$a r2 = p173i1.InterfaceC5062t.f59526a
            r2.getClass()
            i1.b r2 = p173i1.v.f59529b
            O0.i r10 = Qd.b.h(r0, r2)
            boolean r0 = r11.C(r1)
            r8 = r57
            r2 = 4
            if (r8 != r2) goto L728
            r2 = 1
            goto L729
        L728:
            r2 = 0
        L729:
            r0 = r0 | r2
            boolean r2 = r11.C(r5)
            r0 = r0 | r2
            java.lang.Object r2 = r11.A()
            if (r0 != 0) goto L73a
            if (r2 != r12) goto L738
            goto L73a
        L738:
            r0 = 0
            goto L743
        L73a:
            b0.h0 r2 = new b0.h0
            r0 = 0
            r2.<init>(r1, r7, r5, r0)
            r11.t(r2)
        L743:
            oi.l r2 = (p308oi.l) r2
            O0.i r16 = S0.l.a(r15, r2)
            boolean r2 = r11.C(r1)
            r3 = 2048(0x800, float:2.87E-42)
            if (r9 != r3) goto L753
            r3 = 1
            goto L754
        L753:
            r3 = r0
        L754:
            r2 = r2 | r3
            r3 = r56
            boolean r6 = r11.O(r3)
            r2 = r2 | r6
            boolean r6 = r11.C(r4)
            r2 = r2 | r6
            r6 = 4
            if (r8 != r6) goto L766
            r6 = 1
            goto L767
        L766:
            r6 = r0
        L767:
            r2 = r2 | r6
            boolean r6 = r11.C(r5)
            r2 = r2 | r6
            java.lang.Object r6 = r11.A()
            if (r2 != 0) goto L775
            if (r6 != r12) goto L778
        L775:
            r19 = r0
            goto L77f
        L778:
            r19 = r0
            r56 = r3
            r0 = r6
            r6 = r5
            goto L78d
        L77f:
            b0.i0 r0 = new b0.i0
            r2 = r78
            r6 = r5
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r56 = r3
            r11.t(r0)
        L78d:
            oi.l r0 = (p308oi.l) r0
            O0.i r20 = p252m1.C5460n0.a(r15, r0)
            r0 = r69
            boolean r5 = r0 instanceof E1.D
            l0.r r0 = new l0.r
            r2 = r65
            r61 = r80
            r3 = r1
            r7 = r4
            r14 = r8
            r80 = r10
            r1 = r18
            r9 = r28
            r10 = r30
            r8 = r76
            r4 = r78
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r1 = r2
            r2 = r3
            r4 = r7
            r3 = r0
            r0 = r8
            if (r78 == 0) goto L7df
            boolean r5 = r56.b()
            if (r5 == 0) goto L7df
            z0.C0 r5 = r2.f34388A
            java.lang.Object r5 = r5.getValue()
            z1.W r5 = (p507z1.W) r5
            long r7 = r5.f86329a
            boolean r5 = p507z1.W.d(r7)
            if (r5 == 0) goto L7df
            z0.C0 r5 = r2.f34389B
            java.lang.Object r5 = r5.getValue()
            z1.W r5 = (p507z1.W) r5
            long r7 = r5.f86329a
            boolean r5 = p507z1.W.d(r7)
            if (r5 != 0) goto L7dd
            goto L7df
        L7dd:
            r7 = 1
            goto L7e1
        L7df:
            r7 = r19
        L7e1:
            if (r7 == 0) goto L7f3
            b0.n1 r5 = new b0.n1
            r7 = r72
            r5.<init>(r7, r2, r1, r6)
            p1.G0$a r8 = p312p1.G0.f67799a
            O0.i r5 = O0.h.a(r15, r8, r5)
            r18 = r5
            goto L7f7
        L7f3:
            r7 = r72
            r18 = r15
        L7f7:
            boolean r5 = r11.C(r4)
            java.lang.Object r8 = r11.A()
            if (r5 != 0) goto L803
            if (r8 != r12) goto L80c
        L803:
            C9.k r8 = new C9.k
            r5 = 5
            r8.<init>(r4, r5)
            r11.t(r8)
        L80c:
            oi.l r8 = (p308oi.l) r8
            p506z0.V.c(r4, r8, r11)
            boolean r5 = r11.C(r2)
            boolean r8 = r11.C(r10)
            r5 = r5 | r8
            r8 = 4
            if (r14 != r8) goto L81f
            r8 = 1
            goto L821
        L81f:
            r8 = r19
        L821:
            r5 = r5 | r8
            r8 = 32
            if (r13 <= r8) goto L82c
            boolean r9 = r11.O(r0)
            if (r9 != 0) goto L830
        L82c:
            r9 = r27 & 48
            if (r9 != r8) goto L832
        L830:
            r8 = 1
            goto L834
        L832:
            r8 = r19
        L834:
            r5 = r5 | r8
            java.lang.Object r8 = r11.A()
            if (r5 != 0) goto L83d
            if (r8 != r12) goto L845
        L83d:
            b0.p0 r8 = new b0.p0
            r8.<init>(r2, r10, r1, r0)
            r11.t(r8)
        L845:
            oi.l r8 = (p308oi.l) r8
            p506z0.V.c(r0, r8, r11)
            r10 = r74
            r14 = 1
            if (r10 != r14) goto L851
            r5 = 1
            goto L853
        L851:
            r5 = r19
        L853:
            b0.z1 r8 = new b0.z1
            r9 = r8
            U5.V r8 = r2.f34410v
            r13 = r9
            int r9 = r0.f3152e
            r7 = r13
            r13 = r0
            r0 = r7
            r14 = r78
            r10 = r3
            r7 = r23
            r3 = r1
            r1 = r2
            r2 = r4
            r4 = 1
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r4 = r2
            p1.G0$a r2 = p312p1.G0.f67799a
            O0.i r0 = O0.h.a(r15, r2, r0)
            int r3 = r13.f3151d
            r5 = 7
            if (r3 != r5) goto L877
            goto L87b
        L877:
            r5 = 8
            if (r3 != r5) goto L87e
        L87b:
            r7 = r19
            goto L87f
        L87e:
            r7 = 1
        L87f:
            java.lang.Object r3 = r29.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            boolean r5 = r11.c(r7)
            r8 = r55
            boolean r9 = r11.C(r8)
            r5 = r5 | r9
            java.lang.Object r9 = r11.A()
            if (r5 != 0) goto L89c
            if (r9 != r12) goto L8a4
        L89c:
            b0.q0 r9 = new b0.q0
            r9.<init>(r7, r8)
            r11.t(r9)
        L8a4:
            oi.a r9 = (p308oi.a) r9
            O0.i r3 = p192j0.b.a(r15, r3, r7, r9)
            z0.T r5 = p024b0.C3010i.f34527a
            java.lang.Object r5 = r11.y(r5)
            V0.v r5 = (V0.AbstractC2555v) r5
            z0.T r7 = p024b0.C3010i.f34528b
            java.lang.Object r7 = r11.y(r7)
            V0.y r7 = (V0.C2558y) r7
            r9 = r5
            r26 = r6
            long r5 = r7.f23313a
            r7 = 1308617531(0x4dffeb3b, float:5.3670077E8)
            r22 = r9
            r17 = r10
            long r9 = F3.m.c(r7)
            boolean r7 = V0.C2558y.c(r5, r9)
            if (r7 != 0) goto L8d7
            V0.i0 r7 = new V0.i0
            r7.<init>(r5)
            r5 = r7
            goto L8d9
        L8d7:
            r5 = r22
        L8d9:
            boolean r6 = r11.C(r1)
            boolean r7 = r11.O(r5)
            r6 = r6 | r7
            java.lang.Object r7 = r11.A()
            if (r6 != 0) goto L8ea
            if (r7 != r12) goto L8f3
        L8ea:
            S.H0 r7 = new S.H0
            r6 = 1
            r7.<init>(r1, r6, r5)
            r11.t(r7)
        L8f3:
            oi.l r7 = (p308oi.l) r7
            O0.i r5 = S0.l.c(r15, r7)
            r6 = r67
            O0.i r5 = r6.d1(r5)
            O0.i r5 = p233l0.C5314x0.a(r5, r8, r1, r4)
            O0.i r3 = r5.d1(r3)
            r5 = r60
            O0.i r3 = r3.d1(r5)
            b0.v1 r5 = new b0.v1
            r7 = r58
            r5.<init>(r7, r1)
            O0.i r3 = p133g1.e.b(r3, r5)
            b0.C0 r5 = new b0.C0
            r5.<init>(r1, r4)
            O0.i r3 = p133g1.e.b(r3, r5)
            O0.i r0 = r3.d1(r0)
            b0.G1 r3 = new b0.G1
            r7 = r71
            r5 = r59
            r3.<init>(r5, r14, r7)
            O0.i r0 = O0.h.a(r0, r2, r3)
            r3 = r80
            O0.i r0 = r0.d1(r3)
            r3 = r17
            O0.i r0 = r0.d1(r3)
            Aa.a r3 = new Aa.a
            r8 = 6
            r3.<init>(r1, r8)
            O0.i r0 = p252m1.C5460n0.a(r0, r3)
            g0.n r3 = new g0.n
            r8 = r61
            r9 = 1
            r3.<init>(r4, r9, r8)
            O0.i r0 = p153h0.k.a(r0, r3)
            if (r14 == 0) goto L972
            boolean r3 = r1.b()
            if (r3 == 0) goto L972
            z0.C0 r3 = r1.f34405q
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L972
            boolean r3 = r56.b()
            if (r3 == 0) goto L972
            r19 = r9
        L972:
            if (r19 == 0) goto L97f
            w1.K<oi.a<U0.c>> r3 = K.N0.f9509a
            p0.t0 r3 = new p0.t0
            r3.<init>(r4)
            O0.i r15 = O0.h.a(r15, r2, r3)
        L97f:
            r2 = r0
            r12 = r15
            b0.r0 r0 = new b0.r0
            r7 = r65
            r3 = r68
            r8 = r69
            r63 = r2
            r14 = r4
            r6 = r5
            r62 = r11
            r10 = r16
            r9 = r18
            r15 = r19
            r11 = r20
            r13 = r24
            r18 = r25
            r17 = r26
            r16 = r70
            r5 = r74
            r4 = r75
            r2 = r1
            r1 = r79
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r4 = r14
            r1 = -814563849(0xffffffffcf72bdf7, float:-4.0725358E9)
            r11 = r62
            r14 = 1
            H0.h r0 = H0.i.c(r1, r14, r0, r11)
            r2 = r63
            r3 = 384(0x180, float:5.38E-43)
            b(r2, r4, r0, r11, r3)
            goto L9c8
        L9bc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "no recompose scope found"
            r0.<init>(r1)
            throw r0
        L9c4:
            r11 = r7
            r11.I()
        L9c8:
            z0.S0 r0 = r11.a0()
            if (r0 == 0) goto L9fc
            r1 = r0
            b0.s0 r0 = new b0.s0
            r2 = r66
            r3 = r67
            r4 = r68
            r5 = r69
            r6 = r70
            r7 = r71
            r8 = r72
            r9 = r73
            r10 = r74
            r11 = r75
            r12 = r76
            r13 = r77
            r14 = r78
            r15 = r79
            r16 = r81
            r17 = r82
            r64 = r1
            r1 = r65
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r1 = r64
            r1.f85921d = r0
        L9fc:
            return
    }

    public static final void b(O0.i r8, p311p0.p0 r9, H0.h r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = 2036174316(0x795d8dec, float:7.189851E34)
            z0.q r11 = r11.i(r0)
            boolean r0 = r11.O(r8)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r12
            boolean r1 = r11.C(r9)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            r3 = 1
            if (r1 == r2) goto L26
            r1 = r3
            goto L27
        L26:
            r1 = 0
        L27:
            r2 = r0 & 1
            boolean r1 = r11.s(r2, r1)
            if (r1 == 0) goto L80
            O0.e r1 = O0.c.a.f14339a
            m1.a0 r1 = S.C2076l.d(r1, r3)
            long r4 = r11.f86140T
            int r2 = java.lang.Long.hashCode(r4)
            z0.J0 r4 = r11.T()
            O0.i r5 = O0.h.c(r8, r11)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r7 = r11.f86139S
            if (r7 == 0) goto L55
            r11.H(r6)
            goto L58
        L55:
            r11.r()
        L58:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r6, r11)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r1, r11)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r1, r11)
            int r0 = r0 >> 3
            r0 = r0 & 126(0x7e, float:1.77E-43)
            Bh.b.c(r9, r10, r11, r0)
            r11.Y(r3)
            goto L83
        L80:
            r11.I()
        L83:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto L90
            b0.j0 r0 = new b0.j0
            r0.<init>(r8, r9, r10, r12)
            r11.f85921d = r0
        L90:
            return
    }

    public static final void c(p311p0.p0 r11, boolean r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = 1
            r1 = 626339208(0x25552d88, float:1.8490232E-16)
            z0.q r13 = r13.i(r1)
            boolean r1 = r13.C(r11)
            if (r1 == 0) goto L10
            r1 = 4
            goto L11
        L10:
            r1 = 2
        L11:
            r1 = r1 | r14
            boolean r2 = r13.c(r12)
            r3 = 32
            if (r2 == 0) goto L1c
            r2 = r3
            goto L1e
        L1c:
            r2 = 16
        L1e:
            r1 = r1 | r2
            r2 = r1 & 19
            r4 = 18
            r5 = 0
            if (r2 == r4) goto L28
            r2 = r0
            goto L29
        L28:
            r2 = r5
        L29:
            r4 = r1 & 1
            boolean r2 = r13.s(r4, r2)
            if (r2 == 0) goto L14b
            if (r12 == 0) goto L13e
            r2 = 1530097388(0x5b336eec, float:5.050598E16)
            r13.P(r2)
            b0.U0 r4 = r11.f67661d
            r6 = 0
            if (r4 == 0) goto L51
            b0.O1 r4 = r4.d()
            if (r4 == 0) goto L51
            z1.Q r4 = r4.f34333a
            b0.U0 r7 = r11.f67661d
            if (r7 == 0) goto L4d
            boolean r7 = r7.f34404p
            goto L4e
        L4d:
            r7 = r0
        L4e:
            if (r7 != 0) goto L51
            r6 = r4
        L51:
            if (r6 != 0) goto L5e
            r0 = 1530097387(0x5b336eeb, float:5.0505976E16)
            r13.P(r0)
        L59:
            r13.Y(r5)
            goto L13a
        L5e:
            r13.P(r2)
            E1.L r2 = r11.n()
            long r7 = r2.f3072b
            boolean r2 = p507z1.W.d(r7)
            r4 = 2062097806(0x7ae91d8e, float:6.052023E35)
            if (r2 != 0) goto Lfa
            r2 = 2109807302(0x7dc11ac6, float:3.2085002E37)
            r13.P(r2)
            E1.B r2 = r11.f67659b
            E1.L r7 = r11.n()
            long r7 = r7.f3072b
            long r7 = r7 >> r3
            int r3 = (int) r7
            int r2 = r2.b(r3)
            E1.B r3 = r11.f67659b
            E1.L r7 = r11.n()
            long r7 = r7.f3072b
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r9
            int r7 = (int) r7
            int r3 = r3.b(r7)
            K1.g r2 = r6.a(r2)
            int r3 = r3 - r0
            int r3 = java.lang.Math.max(r3, r5)
            K1.g r3 = r6.a(r3)
            b0.U0 r6 = r11.f67661d
            if (r6 == 0) goto Lc9
            z0.C0 r6 = r6.f34401m
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != r0) goto Lc9
            r6 = 2110225306(0x7dc77b9a, float:3.3144768E37)
            r13.P(r6)
            int r6 = r1 << 6
            r6 = r6 & 896(0x380, float:1.256E-42)
            r6 = r6 | 6
            p311p0.s0.a(r0, r2, r11, r13, r6)
        Lc5:
            r13.Y(r5)
            goto Lcd
        Lc9:
            r13.P(r4)
            goto Lc5
        Lcd:
            b0.U0 r2 = r11.f67661d
            if (r2 == 0) goto Lf2
            z0.C0 r2 = r2.f34402n
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != r0) goto Lf2
            r0 = 2110574459(0x7dcccf7b, float:3.4029976E37)
            r13.P(r0)
            int r0 = r1 << 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | 6
            p311p0.s0.a(r5, r3, r11, r13, r0)
        Lee:
            r13.Y(r5)
            goto Lf6
        Lf2:
            r13.P(r4)
            goto Lee
        Lf6:
            r13.Y(r5)
            goto Lfe
        Lfa:
            r13.P(r4)
            goto Lf6
        Lfe:
            b0.U0 r0 = r11.f67661d
            if (r0 == 0) goto L59
            E1.L r1 = r11.f67678v
            z1.c r1 = r1.f3071a
            java.lang.String r1 = r1.f86347b
            E1.L r2 = r11.n()
            z1.c r2 = r2.f3071a
            java.lang.String r2 = r2.f86347b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            z0.C0 r2 = r0.l
            if (r1 != 0) goto L11d
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r2.setValue(r1)
        L11d:
            boolean r0 = r0.b()
            if (r0 == 0) goto L136
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L133
            r11.r()
            goto L136
        L133:
            r11.o()
        L136:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L59
        L13a:
            r13.Y(r5)
            goto L14e
        L13e:
            r0 = 1989076778(0x768ee72a, float:1.4492084E33)
            r13.P(r0)
            r13.Y(r5)
            r11.o()
            goto L14e
        L14b:
            r13.I()
        L14e:
            z0.S0 r13 = r13.a0()
            if (r13 == 0) goto L15b
            b0.o0 r0 = new b0.o0
            r0.<init>(r11, r12, r14)
            r13.f85921d = r0
        L15b:
            return
    }

    public static final void d(p311p0.p0 r11, p506z0.InterfaceC6988n r12, int r13) {
            r0 = 0
            r1 = -1436003720(0xffffffffaa685278, float:-2.0634351E-13)
            z0.q r6 = r12.i(r1)
            boolean r12 = r6.C(r11)
            r1 = 2
            if (r12 == 0) goto L11
            r12 = 4
            goto L12
        L11:
            r12 = r1
        L12:
            r12 = r12 | r13
            r2 = r12 & 3
            r3 = 1
            if (r2 == r1) goto L1a
            r2 = r3
            goto L1b
        L1a:
            r2 = r0
        L1b:
            r12 = r12 & r3
            boolean r12 = r6.s(r12, r2)
            if (r12 == 0) goto L11f
            b0.U0 r12 = r11.f67661d
            if (r12 == 0) goto L118
            z0.C0 r12 = r12.f34403o
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != r3) goto L118
            z1.c r12 = r11.m()
            if (r12 == 0) goto L118
            java.lang.String r12 = r12.f86347b
            int r12 = r12.length()
            if (r12 <= 0) goto L118
            r12 = -2112351432(0xffffffff82181338, float:-1.1172712E-37)
            r6.P(r12)
            boolean r12 = r6.O(r11)
            java.lang.Object r2 = r6.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != 0) goto L56
            if (r2 != r3) goto L5e
        L56:
            p0.l0 r2 = new p0.l0
            r2.<init>(r11)
            r6.t(r2)
        L5e:
            b0.m1 r2 = (p024b0.InterfaceC3024m1) r2
            z0.E1 r12 = p312p1.C5675o0.f67966h
            java.lang.Object r12 = r6.y(r12)
            O1.c r12 = (O1.c) r12
            E1.B r4 = r11.f67659b
            E1.L r5 = r11.n()
            long r7 = r5.f3072b
            int r5 = p507z1.W.f86328c
            r5 = 32
            long r7 = r7 >> r5
            int r7 = (int) r7
            int r4 = r4.b(r7)
            b0.U0 r7 = r11.f67661d
            if (r7 == 0) goto L83
            b0.O1 r7 = r7.d()
            goto L84
        L83:
            r7 = 0
        L84:
            kotlin.jvm.internal.l.d(r7)
            z1.Q r7 = r7.f34333a
            z1.P r8 = r7.f86313a
            z1.c r8 = r8.f86303a
            java.lang.String r8 = r8.f86347b
            int r8 = r8.length()
            int r4 = p425ui.j.h(r4, r0, r8)
            U0.d r4 = r7.c(r4)
            float r7 = p024b0.C3036q1.f34639a
            float r12 = r12.A1(r7)
            float r1 = (float) r1
            float r12 = r12 / r1
            float r1 = r4.f21745a
            float r12 = r12 + r1
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r7 = (long) r12
            float r12 = r4.f21748d
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r9 = (long) r12
            long r4 = r7 << r5
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r9
            long r4 = r4 | r7
            boolean r12 = r6.f(r4)
            java.lang.Object r1 = r6.A()
            if (r12 != 0) goto Lc7
            if (r1 != r3) goto Lcf
        Lc7:
            b0.B0$a r1 = new b0.B0$a
            r1.<init>(r4)
            r6.t(r1)
        Lcf:
            p0.r r1 = (p311p0.r) r1
            O0.i$a r12 = O0.i.a.f14365a
            boolean r7 = r6.C(r2)
            boolean r8 = r6.C(r11)
            r7 = r7 | r8
            java.lang.Object r8 = r6.A()
            if (r7 != 0) goto Le4
            if (r8 != r3) goto Lec
        Le4:
            b0.B0$b r8 = new b0.B0$b
            r8.<init>(r2, r11)
            r6.t(r8)
        Lec:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r8 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r8
            O0.i r12 = p173i1.M.b(r12, r2, r8)
            boolean r2 = r6.f(r4)
            java.lang.Object r7 = r6.A()
            if (r2 != 0) goto Lfe
            if (r7 != r3) goto L106
        Lfe:
            b0.m0 r7 = new b0.m0
            r7.<init>(r4)
            r6.t(r7)
        L106:
            oi.l r7 = (p308oi.l) r7
            O0.i r3 = p447w1.v.b(r12, r0, r7)
            r8 = 4
            r4 = 0
            r7 = 0
            r2 = r1
            p024b0.C3004g.a(r2, r3, r4, r6, r7, r8)
        L114:
            r6.Y(r0)
            goto L122
        L118:
            r12 = 2132946858(0x7f222faa, float:2.1558242E38)
            r6.P(r12)
            goto L114
        L11f:
            r6.I()
        L122:
            z0.S0 r12 = r6.a0()
            if (r12 == 0) goto L12f
            b0.n0 r1 = new b0.n0
            r1.<init>(r13, r0, r11)
            r12.f85921d = r1
        L12f:
            return
    }

    public static final void e(p024b0.U0 r6) {
            E1.X r0 = r6.f34394e
            r1 = 0
            if (r0 == 0) goto L2b
            E1.l r2 = r6.f34393d
            E1.L r2 = r2.f3135a
            r3 = 0
            r5 = 3
            E1.L r2 = E1.L.a(r2, r1, r3, r5)
            U5.V r3 = r6.f34410v
            r3.invoke(r2)
            E1.N r2 = r0.f3102a
            java.util.concurrent.atomic.AtomicReference<E1.X> r3 = r2.f3076b
        L19:
            boolean r4 = r3.compareAndSet(r0, r1)
            if (r4 == 0) goto L25
            E1.E r0 = r2.f3075a
            r0.c()
            goto L2b
        L25:
            java.lang.Object r4 = r3.get()
            if (r4 == r0) goto L19
        L2b:
            r6.f34394e = r1
            return
    }

    public static final void f(p024b0.U0 r11, E1.L r12, E1.B r13) {
            M0.g r1 = M0.g.a.a()
            if (r1 == 0) goto Lc
            oi.l r0 = r1.e()
        La:
            r2 = r0
            goto Le
        Lc:
            r0 = 0
            goto La
        Le:
            M0.g r3 = M0.g.a.b(r1)
            b0.O1 r0 = r11.d()     // Catch: java.lang.Throwable -> L41
            if (r0 != 0) goto L1c
            M0.g.a.d(r1, r3, r2)
            return
        L1c:
            E1.X r8 = r11.f34394e     // Catch: java.lang.Throwable -> L41
            if (r8 != 0) goto L24
            M0.g.a.d(r1, r3, r2)
            return
        L24:
            m1.A r7 = r11.c()     // Catch: java.lang.Throwable -> L41
            if (r7 != 0) goto L2e
            M0.g.a.d(r1, r3, r2)
            return
        L2e:
            b0.k1 r5 = r11.f34390a     // Catch: java.lang.Throwable -> L41
            z1.Q r6 = r0.f34333a     // Catch: java.lang.Throwable -> L41
            boolean r9 = r11.b()     // Catch: java.lang.Throwable -> L41
            r4 = r12
            r10 = r13
            p024b0.C3044t1.a(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L41
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L41
            M0.g.a.d(r1, r3, r2)
            return
        L41:
            r0 = move-exception
            r11 = r0
            M0.g.a.d(r1, r3, r2)
            throw r11
    }

    public static final void g(E1.N r4, p024b0.U0 r5, E1.L r6, E1.C1058q r7, E1.B r8) {
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            b0.r1 r1 = new b0.r1
            E1.l r2 = r5.f34393d
            U5.V r3 = r5.f34410v
            r1.<init>(r2, r3, r0)
            E1.E r2 = r4.f3075a
            Ba.a0 r3 = r5.w
            r2.g(r6, r7, r1, r3)
            E1.X r7 = new E1.X
            r7.<init>(r4, r2)
            java.util.concurrent.atomic.AtomicReference<E1.X> r4 = r4.f3076b
            r4.set(r7)
            r0.f62969a = r7
            r5.f34394e = r7
            f(r5, r6, r8)
            return
    }
}
