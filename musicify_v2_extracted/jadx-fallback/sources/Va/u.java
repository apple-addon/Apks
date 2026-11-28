package Va;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$MetalShaderInputBubble$1$1", f = "MetalShaderInputBubble.kt", l = {145, 148}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f23668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f23670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f23671d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Ta.r f23672e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ M0.q<Va.C2560a> f23673f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f23674g;

        /* JADX INFO: renamed from: Va.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$MetalShaderInputBubble$1$1$1", f = "MetalShaderInputBubble.kt", l = {142}, m = "invokeSuspend")
        public static final class C0249a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f23675a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Va.C2560a f23676b;

            public C0249a(Va.C2560a r1, kotlin.coroutines.Continuation<? super Va.u.a.C0249a> r2) {
                    r0 = this;
                    r0.f23676b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Va.u$a$a r1 = new Va.u$a$a
                    Va.a r0 = r0.f23676b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Va.u$a$a r0 = (Va.u.a.C0249a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r5.f23675a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r6)
                    goto L5f
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L15:
                    p020ai.r.b(r6)
                    r5.f23675a = r2
                    Va.a r6 = r5.f23676b
                    java.util.List<Ta.f> r1 = r6.f23551c
                    java.lang.Iterable r1 = (java.lang.Iterable) r1
                    r2 = 10
                    int r2 = p042bi.p.A(r1, r2)
                    int r2 = p042bi.G.n(r2)
                    r3 = 16
                    if (r2 >= r3) goto L2f
                    r2 = r3
                L2f:
                    java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
                    r3.<init>(r2)
                    java.util.Iterator r1 = r1.iterator()
                L38:
                    boolean r2 = r1.hasNext()
                    if (r2 == 0) goto L4b
                    java.lang.Object r2 = r1.next()
                    r4 = r2
                    Ta.f r4 = (Ta.C2381f) r4
                    java.lang.String r4 = r4.f21288a
                    r3.put(r4, r2)
                    goto L38
                L4b:
                    Va.v r1 = new Va.v
                    r2 = 0
                    r1.<init>(r3, r6, r2)
                    java.lang.Object r5 = Nj.H.e(r1, r5)
                    fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                    if (r5 != r6) goto L5a
                    goto L5c
                L5a:
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                L5c:
                    if (r5 != r0) goto L5f
                    return r0
                L5f:
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
            }
        }

        public a(boolean r1, Ta.r r2, M0.q r3, p506z0.InterfaceC7000t0 r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f23671d = r1
                r0.f23672e = r2
                r0.f23673f = r3
                r0.f23674g = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                Va.u$a r0 = new Va.u$a
                boolean r1 = r6.f23671d
                Ta.r r2 = r6.f23672e
                M0.q<Va.a> r3 = r6.f23673f
                z0.t0 r4 = r6.f23674g
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f23670c = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Va.u$a r0 = (Va.u.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r50) {
                r49 = this;
                r0 = r49
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f23669b
                r3 = 2
                r4 = 1
                M0.q<Va.a> r5 = r0.f23673f
                r6 = 0
                if (r2 == 0) goto L39
                if (r2 == r4) goto L29
                if (r2 != r3) goto L21
                java.lang.Object r2 = r0.f23670c
                Nj.G r2 = (Nj.G) r2
                p020ai.r.b(r50)
                r6 = r1
                r1 = r0
                r0 = r5
                r5 = r6
                r6 = r3
                r14 = r4
                goto L83b
            L21:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L29:
                long r8 = r0.f23668a
                java.lang.Object r2 = r0.f23670c
                Nj.G r2 = (Nj.G) r2
                p020ai.r.b(r50)
                r14 = r1
                r1 = r0
                r0 = r5
                r5 = r14
                r14 = r4
                goto L81c
            L39:
                p020ai.r.b(r50)
                java.lang.Object r2 = r0.f23670c
                Nj.G r2 = (Nj.G) r2
                boolean r8 = r0.f23671d
                if (r8 == 0) goto L847
                r8 = r6
            L45:
                z0.t0 r10 = r0.f23674g
                java.lang.Object r11 = r10.getValue()
                java.lang.Number r11 = (java.lang.Number) r11
                int r11 = r11.intValue()
                if (r11 <= 0) goto L826
                long r14 = java.lang.System.currentTimeMillis()
                long r16 = r14 - r8
                int r11 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                r6 = 3050(0xbea, float:4.274E-42)
                if (r11 != 0) goto L62
                r12 = 0
                goto L6f
            L62:
                java.lang.Object r7 = r10.getValue()
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                int r7 = r6 / r7
                long r12 = (long) r7
            L6f:
                int r7 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
                if (r7 < 0) goto L804
                java.lang.Object r7 = r10.getValue()
                java.lang.Number r7 = (java.lang.Number) r7
                r7.intValue()
                Ta.r r7 = r0.f23672e
                float r8 = r7.f21381e
                r9 = 0
                I.c r10 = I.C1235e.a(r9)
                java.lang.Float r11 = java.lang.Float.valueOf(r9)
                r12 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r13 = java.lang.Float.valueOf(r12)
                r50 = r9
                I.Z r9 = new I.Z
                I.Z$a r3 = new I.Z$a
                r3.<init>()
                r3.f6689a = r6
                r6 = 0
                r3.a(r6, r11)
                r11 = 2950(0xb86, float:4.134E-42)
                r3.a(r11, r13)
                int r6 = r3.f6689a
                r3.a(r6, r13)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                r9.<init>(r3)
                java.lang.Float r3 = java.lang.Float.valueOf(r12)
                r6 = 1073741824(0x40000000, float:2.0)
                java.lang.Float r6 = java.lang.Float.valueOf(r6)
                r13 = 1076887552(0x40300000, float:2.75)
                java.lang.Float r13 = java.lang.Float.valueOf(r13)
                java.lang.Float[] r3 = new java.lang.Float[]{r3, r6, r13}
                java.util.List r3 = p042bi.o.t(r3)
                kotlin.Pair r6 = new kotlin.Pair
                java.lang.String r13 = "scale"
                r6.<init>(r13, r3)
                java.lang.Float r3 = java.lang.Float.valueOf(r50)
                r18 = 1069966950(0x3fc66666, float:1.55)
                float r18 = r8 / r18
                java.lang.Float r11 = java.lang.Float.valueOf(r18)
                r26 = r12
                r12 = 1067450368(0x3fa00000, float:1.25)
                float r18 = r8 / r12
                java.lang.Float r12 = java.lang.Float.valueOf(r18)
                java.lang.Float r8 = java.lang.Float.valueOf(r8)
                java.lang.Float[] r3 = new java.lang.Float[]{r3, r11, r12, r8}
                java.util.List r3 = p042bi.o.t(r3)
                kotlin.Pair r8 = new kotlin.Pair
                java.lang.String r11 = "translationY"
                r8.<init>(r11, r3)
                float r3 = r7.f21382f
                float r3 = r3 * r26
                java.lang.Float r12 = java.lang.Float.valueOf(r3)
                java.lang.Float r3 = java.lang.Float.valueOf(r3)
                java.lang.Float r4 = java.lang.Float.valueOf(r50)
                r24 = r9
                java.lang.Float r9 = java.lang.Float.valueOf(r50)
                java.lang.Float[] r3 = new java.lang.Float[]{r12, r3, r4, r9}
                java.util.List r3 = p042bi.o.t(r3)
                kotlin.Pair r4 = new kotlin.Pair
                java.lang.String r9 = "opacity"
                r4.<init>(r9, r3)
                kotlin.Pair[] r3 = new kotlin.Pair[]{r6, r8, r4}
                java.util.Map r3 = p042bi.H.s(r3)
                Ta.f r28 = new Ta.f
                java.lang.Object r4 = p042bi.H.q(r13, r3)
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r4 = p042bi.v.b0(r4)
                java.lang.Number r4 = (java.lang.Number) r4
                float r4 = r4.floatValue()
                I.c r4 = I.C1235e.a(r4)
                java.lang.Object r6 = p042bi.H.q(r13, r3)
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r6 = p042bi.v.l0(r6)
                java.lang.Number r6 = (java.lang.Number) r6
                float r6 = r6.floatValue()
                java.lang.Object r8 = p042bi.H.q(r13, r3)
                java.util.List r8 = (java.util.List) r8
                java.lang.Object r33 = p042bi.v.b0(r8)
                java.lang.Object r8 = p042bi.H.q(r13, r3)
                java.util.List r8 = (java.util.List) r8
                r12 = 1
                java.lang.Object r34 = r8.get(r12)
                java.lang.Object r8 = p042bi.H.q(r13, r3)
                java.util.List r8 = (java.util.List) r8
                java.lang.Object r35 = p042bi.v.l0(r8)
                java.lang.Object r8 = p042bi.H.q(r13, r3)
                java.util.List r8 = (java.util.List) r8
                java.lang.Object r36 = p042bi.v.l0(r8)
                r31 = 2300(0x8fc, float:3.223E-42)
                r32 = 3050(0xbea, float:4.274E-42)
                r29 = 0
                r30 = 550(0x226, float:7.71E-43)
                I.Z r8 = Ta.G.a(r29, r30, r31, r32, r33, r34, r35, r36)
                Ta.b$d r12 = new Ta.b$d
                r36 = r14
                r14 = r26
                r12.<init>(r14, r4, r6, r8)
                java.lang.Object r4 = p042bi.H.q(r11, r3)
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r4 = p042bi.v.b0(r4)
                java.lang.Number r4 = (java.lang.Number) r4
                float r4 = r4.floatValue()
                I.c r4 = I.C1235e.a(r4)
                java.lang.Object r6 = p042bi.H.q(r11, r3)
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r6 = p042bi.v.l0(r6)
                java.lang.Number r6 = (java.lang.Number) r6
                float r6 = r6.floatValue()
                java.lang.Object r8 = p042bi.H.q(r11, r3)
                java.util.List r8 = (java.util.List) r8
                java.lang.Object r8 = p042bi.v.b0(r8)
                java.lang.Object r14 = p042bi.H.q(r11, r3)
                java.util.List r14 = (java.util.List) r14
                java.lang.Object r14 = p042bi.v.l0(r14)
                I.Z r15 = new I.Z
                r18 = r6
                I.Z$a r6 = new I.Z$a
                r6.<init>()
                r30 = r12
                r12 = 3050(0xbea, float:4.274E-42)
                r6.f6689a = r12
                r12 = 550(0x226, float:7.71E-43)
                Aj.C r8 = r6.a(r12, r8)
                I.w r12 = new I.w
                r38 = r1
                r1 = 1039516303(0x3df5c28f, float:0.12)
                r0 = 1041194025(0x3e0f5c29, float:0.14)
                r39 = r2
                r2 = 1049247089(0x3e8a3d71, float:0.27)
                r40 = r5
                r5 = 1067450368(0x3fa00000, float:1.25)
                r12.<init>(r1, r5, r0, r2)
                r8.f500b = r12
                r5 = 2300(0x8fc, float:3.223E-42)
                r6.a(r5, r14)
                int r5 = r6.f6689a
                r6.a(r5, r14)
                r15.<init>(r6)
                Ta.b$c r5 = new Ta.b$c
                java.lang.Float r6 = java.lang.Float.valueOf(r18)
                r8 = 42
                r5.<init>(r4, r6, r15, r8)
                java.lang.Object r4 = p042bi.H.q(r9, r3)
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r4 = p042bi.v.b0(r4)
                java.lang.Number r4 = (java.lang.Number) r4
                float r4 = r4.floatValue()
                I.c r4 = I.C1235e.a(r4)
                java.lang.Object r6 = p042bi.H.q(r9, r3)
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r6 = p042bi.v.l0(r6)
                java.lang.Number r6 = (java.lang.Number) r6
                float r6 = r6.floatValue()
                java.lang.Object r12 = p042bi.H.q(r9, r3)
                java.util.List r12 = (java.util.List) r12
                java.lang.Object r45 = p042bi.v.b0(r12)
                java.lang.Object r12 = p042bi.H.q(r9, r3)
                java.util.List r12 = (java.util.List) r12
                r14 = 1
                java.lang.Object r46 = r12.get(r14)
                java.lang.Object r12 = p042bi.H.q(r9, r3)
                java.util.List r12 = (java.util.List) r12
                r14 = 2
                java.lang.Object r47 = r12.get(r14)
                java.lang.Object r3 = p042bi.H.q(r9, r3)
                java.util.List r3 = (java.util.List) r3
                java.lang.Object r48 = p042bi.v.l0(r3)
                r43 = 2300(0x8fc, float:3.223E-42)
                r44 = 3050(0xbea, float:4.274E-42)
                r41 = 1800(0x708, float:2.522E-42)
                r42 = 550(0x226, float:7.71E-43)
                I.Z r3 = Ta.G.a(r41, r42, r43, r44, r45, r46, r47, r48)
                Ta.b$d r12 = new Ta.b$d
                r14 = r50
                r12.<init>(r14, r4, r6, r3)
                java.lang.String r29 = "main"
                r35 = 48
                r33 = 0
                r34 = 0
                r31 = r5
                r32 = r12
                r28.<init>(r29, r30, r31, r32, r33, r34, r35)
                r3 = r28
                r26 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r4 = java.lang.Float.valueOf(r26)
                r5 = 1077097267(0x40333333, float:2.8)
                java.lang.Float r5 = java.lang.Float.valueOf(r5)
                java.lang.Float[] r4 = new java.lang.Float[]{r4, r5}
                java.util.List r4 = p042bi.o.t(r4)
                kotlin.Pair r5 = new kotlin.Pair
                r5.<init>(r13, r4)
                r14 = 0
                java.lang.Float r4 = java.lang.Float.valueOf(r14)
                r6 = 1045220557(0x3e4ccccd, float:0.2)
                java.lang.Float r6 = java.lang.Float.valueOf(r6)
                r12 = 1056964608(0x3f000000, float:0.5)
                java.lang.Float r14 = java.lang.Float.valueOf(r12)
                java.lang.Float[] r4 = new java.lang.Float[]{r4, r6, r14}
                java.util.List r4 = p042bi.o.t(r4)
                kotlin.Pair r6 = new kotlin.Pair
                r6.<init>(r11, r4)
                kotlin.Pair[] r4 = new kotlin.Pair[]{r5, r6}
                java.util.Map r4 = p042bi.H.s(r4)
                Ta.f r28 = new Ta.f
                Ta.b$a r5 = new Ta.b$a
                java.lang.Object r6 = p042bi.H.q(r13, r4)
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r14 = p042bi.H.q(r13, r4)
                java.util.List r14 = (java.util.List) r14
                r15 = 1065353216(0x3f800000, float:1.0)
                r5.<init>(r15, r10, r6, r14)
                java.lang.Object r6 = p042bi.H.q(r11, r4)
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r6 = p042bi.v.b0(r6)
                java.lang.Number r6 = (java.lang.Number) r6
                float r6 = r6.floatValue()
                I.c r6 = I.C1235e.a(r6)
                java.lang.Object r14 = p042bi.H.q(r11, r4)
                java.util.List r14 = (java.util.List) r14
                java.lang.Object r14 = p042bi.v.l0(r14)
                java.lang.Number r14 = (java.lang.Number) r14
                float r14 = r14.floatValue()
                java.lang.Object r15 = p042bi.H.q(r11, r4)
                java.util.List r15 = (java.util.List) r15
                java.lang.Object r15 = p042bi.v.b0(r15)
                java.lang.Object r18 = p042bi.H.q(r11, r4)
                r41 = r12
                r12 = r18
                java.util.List r12 = (java.util.List) r12
                r0 = 1
                java.lang.Object r12 = r12.get(r0)
                java.lang.Object r0 = p042bi.H.q(r11, r4)
                java.util.List r0 = (java.util.List) r0
                java.lang.Object r0 = p042bi.v.l0(r0)
                I.Z r4 = new I.Z
                I.Z$a r1 = new I.Z$a
                r1.<init>()
                r2 = 3050(0xbea, float:4.274E-42)
                r1.f6689a = r2
                r2 = 1300(0x514, float:1.822E-42)
                Aj.C r15 = r1.a(r2, r15)
                I.C r2 = I.D.f6597d
                r15.f500b = r2
                r15 = 1800(0x708, float:2.522E-42)
                Aj.C r12 = r1.a(r15, r12)
                r12.f500b = r2
                r12 = 2950(0xb86, float:4.134E-42)
                Aj.C r15 = r1.a(r12, r0)
                I.w r12 = I.D.f6594a
                r15.f500b = r12
                int r15 = r1.f6689a
                r1.a(r15, r0)
                r4.<init>(r1)
                Ta.b$c r0 = new Ta.b$c
                java.lang.Float r1 = java.lang.Float.valueOf(r14)
                r0.<init>(r6, r1, r4, r8)
                r32 = 0
                r35 = 56
                java.lang.String r29 = "red"
                r33 = 0
                r34 = 0
                r31 = r0
                r30 = r5
                r28.<init>(r29, r30, r31, r32, r33, r34, r35)
                r0 = r28
                r26 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r1 = java.lang.Float.valueOf(r26)
                r4 = 1088421888(0x40e00000, float:7.0)
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                java.lang.Float[] r1 = new java.lang.Float[]{r1, r4}
                java.util.List r1 = p042bi.o.t(r1)
                kotlin.Pair r4 = new kotlin.Pair
                java.lang.String r5 = "scaleX"
                r4.<init>(r5, r1)
                java.lang.Float r1 = java.lang.Float.valueOf(r26)
                r6 = 1075838976(0x40200000, float:2.5)
                java.lang.Float r14 = java.lang.Float.valueOf(r6)
                java.lang.Float[] r1 = new java.lang.Float[]{r1, r14}
                java.util.List r1 = p042bi.o.t(r1)
                kotlin.Pair r14 = new kotlin.Pair
                java.lang.String r15 = "scaleY"
                r14.<init>(r15, r1)
                r50 = 0
                java.lang.Float r1 = java.lang.Float.valueOf(r50)
                r28 = r6
                r27 = 1067450368(0x3fa00000, float:1.25)
                java.lang.Float r6 = java.lang.Float.valueOf(r27)
                java.lang.Float[] r1 = new java.lang.Float[]{r1, r6}
                java.util.List r1 = p042bi.o.t(r1)
                kotlin.Pair r6 = new kotlin.Pair
                r6.<init>(r11, r1)
                kotlin.Pair[] r1 = new kotlin.Pair[]{r4, r14, r6}
                java.util.Map r1 = p042bi.H.s(r1)
                Ta.f r18 = new Ta.f
                java.lang.Object r4 = p042bi.H.q(r5, r1)
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r5 = p042bi.H.q(r15, r1)
                java.util.List r5 = (java.util.List) r5
                Ta.b$a r6 = new Ta.b$a
                r14 = 1065353216(0x3f800000, float:1.0)
                r6.<init>(r14, r10, r4, r5)
                java.lang.Object r1 = p042bi.H.q(r11, r1)
                java.util.List r1 = (java.util.List) r1
                Ta.b$a r4 = new Ta.b$a
                r5 = 4
                r4.<init>(r10, r1, r5)
                r22 = 0
                r25 = 8
                java.lang.String r19 = "blue"
                r21 = r4
                r20 = r6
                r23 = r10
                r18.<init>(r19, r20, r21, r22, r23, r24, r25)
                r4 = r18
                r1 = r23
                java.lang.Float r6 = java.lang.Float.valueOf(r14)
                java.lang.Float r10 = java.lang.Float.valueOf(r28)
                java.lang.Float[] r6 = new java.lang.Float[]{r6, r10}
                java.util.List r6 = p042bi.o.t(r6)
                kotlin.Pair r10 = new kotlin.Pair
                r10.<init>(r13, r6)
                r14 = 0
                java.lang.Float r6 = java.lang.Float.valueOf(r14)
                r14 = 1057803469(0x3f0ccccd, float:0.55)
                java.lang.Float r15 = java.lang.Float.valueOf(r14)
                java.lang.Float[] r6 = new java.lang.Float[]{r6, r15}
                java.util.List r6 = p042bi.o.t(r6)
                kotlin.Pair r15 = new kotlin.Pair
                r15.<init>(r11, r6)
                r25 = 1048576000(0x3e800000, float:0.25)
                java.lang.Float r6 = java.lang.Float.valueOf(r25)
                java.lang.Float r14 = java.lang.Float.valueOf(r14)
                java.lang.Float[] r6 = new java.lang.Float[]{r6, r14}
                java.util.List r6 = p042bi.o.t(r6)
                kotlin.Pair r14 = new kotlin.Pair
                r14.<init>(r9, r6)
                kotlin.Pair[] r6 = new kotlin.Pair[]{r10, r15, r14}
                java.util.Map r6 = p042bi.H.s(r6)
                Ta.f r18 = new Ta.f
                java.lang.Object r10 = p042bi.H.q(r13, r6)
                java.util.List r10 = (java.util.List) r10
                java.lang.Object r10 = p042bi.v.b0(r10)
                java.lang.Number r10 = (java.lang.Number) r10
                float r10 = r10.floatValue()
                I.c r10 = I.C1235e.a(r10)
                java.lang.Object r14 = p042bi.H.q(r13, r6)
                java.util.List r14 = (java.util.List) r14
                java.lang.Object r14 = p042bi.v.l0(r14)
                java.lang.Number r14 = (java.lang.Number) r14
                float r14 = r14.floatValue()
                java.lang.Object r15 = p042bi.H.q(r13, r6)
                java.util.List r15 = (java.util.List) r15
                java.lang.Object r15 = p042bi.v.b0(r15)
                java.lang.Object r13 = p042bi.H.q(r13, r6)
                java.util.List r13 = (java.util.List) r13
                java.lang.Object r13 = p042bi.v.l0(r13)
                I.Z r8 = new I.Z
                I.Z$a r5 = new I.Z$a
                r5.<init>()
                r30 = r7
                r7 = 3050(0xbea, float:4.274E-42)
                r5.f6689a = r7
                r7 = 0
                Aj.C r15 = r5.a(r7, r15)
                I.w r7 = new I.w
                r31 = r0
                r27 = r3
                r32 = r4
                r33 = r12
                r0 = 1067450368(0x3fa00000, float:1.25)
                r3 = 1039516303(0x3df5c28f, float:0.12)
                r4 = 1041194025(0x3e0f5c29, float:0.14)
                r12 = 1049247089(0x3e8a3d71, float:0.27)
                r7.<init>(r3, r0, r4, r12)
                r15.f500b = r7
                r12 = 2950(0xb86, float:4.134E-42)
                r5.a(r12, r13)
                int r0 = r5.f6689a
                r5.a(r0, r13)
                r8.<init>(r5)
                Ta.b$d r0 = new Ta.b$d
                r15 = 1065353216(0x3f800000, float:1.0)
                r0.<init>(r15, r10, r14, r8)
                java.lang.Object r3 = p042bi.H.q(r11, r6)
                java.util.List r3 = (java.util.List) r3
                Ta.b$a r4 = new Ta.b$a
                r5 = 4
                r4.<init>(r1, r3, r5)
                java.lang.Object r3 = p042bi.H.q(r9, r6)
                java.util.List r3 = (java.util.List) r3
                java.lang.Object r3 = p042bi.v.b0(r3)
                java.lang.Number r3 = (java.lang.Number) r3
                float r3 = r3.floatValue()
                I.c r3 = I.C1235e.a(r3)
                java.lang.Object r5 = p042bi.H.q(r9, r6)
                java.util.List r5 = (java.util.List) r5
                java.lang.Object r5 = p042bi.v.l0(r5)
                java.lang.Number r5 = (java.lang.Number) r5
                float r5 = r5.floatValue()
                java.lang.Object r7 = p042bi.H.q(r9, r6)
                java.util.List r7 = (java.util.List) r7
                java.lang.Object r7 = p042bi.v.b0(r7)
                java.lang.Object r6 = p042bi.H.q(r9, r6)
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r6 = p042bi.v.l0(r6)
                I.Z r8 = new I.Z
                I.Z$a r10 = new I.Z$a
                r10.<init>()
                r12 = 3050(0xbea, float:4.274E-42)
                r10.f6689a = r12
                r12 = 0
                r10.a(r12, r7)
                r7 = 1800(0x708, float:2.522E-42)
                r10.a(r7, r6)
                int r7 = r10.f6689a
                r10.a(r7, r6)
                r8.<init>(r10)
                Ta.b$d r6 = new Ta.b$d
                r14 = 0
                r6.<init>(r14, r3, r5, r8)
                java.lang.String r19 = "white"
                r20 = r0
                r23 = r1
                r21 = r4
                r22 = r6
                r18.<init>(r19, r20, r21, r22, r23, r24)
                r0 = r18
                java.lang.Float r1 = java.lang.Float.valueOf(r25)
                r26 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r3 = java.lang.Float.valueOf(r26)
                java.lang.Float[] r1 = new java.lang.Float[]{r1, r3}
                java.util.List r1 = p042bi.o.t(r1)
                kotlin.Pair r3 = new kotlin.Pair
                r3.<init>(r9, r1)
                java.lang.Float r1 = java.lang.Float.valueOf(r14)
                java.lang.Float r4 = java.lang.Float.valueOf(r41)
                java.lang.Float r5 = java.lang.Float.valueOf(r41)
                java.lang.Float[] r1 = new java.lang.Float[]{r1, r4, r5}
                java.util.List r1 = p042bi.o.t(r1)
                kotlin.Pair r4 = new kotlin.Pair
                r4.<init>(r11, r1)
                kotlin.Pair[] r1 = new kotlin.Pair[]{r3, r4}
                java.util.Map r1 = p042bi.H.s(r1)
                java.lang.Object r3 = p042bi.H.q(r9, r1)
                java.util.List r3 = (java.util.List) r3
                java.lang.Object r3 = p042bi.v.b0(r3)
                java.lang.Number r3 = (java.lang.Number) r3
                float r3 = r3.floatValue()
                I.c r3 = I.C1235e.a(r3)
                java.lang.Object r4 = p042bi.H.q(r9, r1)
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r4 = p042bi.v.l0(r4)
                java.lang.Number r4 = (java.lang.Number) r4
                float r4 = r4.floatValue()
                java.lang.Object r5 = p042bi.H.q(r9, r1)
                java.util.List r5 = (java.util.List) r5
                java.lang.Object r5 = p042bi.v.b0(r5)
                java.lang.Object r6 = p042bi.H.q(r9, r1)
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r6 = p042bi.v.l0(r6)
                I.Z r7 = new I.Z
                I.Z$a r8 = new I.Z$a
                r8.<init>()
                r12 = 3050(0xbea, float:4.274E-42)
                r8.f6689a = r12
                r10 = 800(0x320, float:1.121E-42)
                r8.a(r10, r5)
                r5 = 1800(0x708, float:2.522E-42)
                r8.a(r5, r6)
                int r5 = r8.f6689a
                r8.a(r5, r6)
                r7.<init>(r8)
                Ta.b$d r5 = new Ta.b$d
                r14 = 0
                r5.<init>(r14, r3, r4, r7)
                java.lang.Object r3 = p042bi.H.q(r11, r1)
                java.util.List r3 = (java.util.List) r3
                java.lang.Object r3 = p042bi.v.b0(r3)
                java.lang.Number r3 = (java.lang.Number) r3
                float r3 = r3.floatValue()
                I.c r3 = I.C1235e.a(r3)
                java.lang.Object r4 = p042bi.H.q(r11, r1)
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r4 = p042bi.v.l0(r4)
                java.lang.Number r4 = (java.lang.Number) r4
                float r4 = r4.floatValue()
                java.lang.Object r6 = p042bi.H.q(r11, r1)
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r6 = p042bi.v.b0(r6)
                java.lang.Object r7 = p042bi.H.q(r11, r1)
                java.util.List r7 = (java.util.List) r7
                r14 = 1
                java.lang.Object r7 = r7.get(r14)
                java.lang.Object r1 = p042bi.H.q(r11, r1)
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r1 = p042bi.v.l0(r1)
                I.Z r8 = new I.Z
                I.Z$a r10 = new I.Z$a
                r10.<init>()
                r12 = 3050(0xbea, float:4.274E-42)
                r10.f6689a = r12
                r11 = 1300(0x514, float:1.822E-42)
                Aj.C r6 = r10.a(r11, r6)
                r6.f500b = r2
                r6 = 1800(0x708, float:2.522E-42)
                Aj.C r6 = r10.a(r6, r7)
                r6.f500b = r2
                r12 = 2950(0xb86, float:4.134E-42)
                Aj.C r2 = r10.a(r12, r1)
                r6 = r33
                r2.f500b = r6
                int r2 = r10.f6689a
                r10.a(r2, r1)
                r8.<init>(r10)
                Ta.b$c r1 = new Ta.b$c
                java.lang.Float r2 = java.lang.Float.valueOf(r4)
                r4 = 42
                r1.<init>(r3, r2, r8, r4)
                Ta.f r18 = new Ta.f
                r20 = 0
                r25 = 50
                java.lang.String r19 = "orange"
                r23 = 0
                r24 = 0
                r21 = r1
                r22 = r5
                r18.<init>(r19, r20, r21, r22, r23, r24, r25)
                r2 = r18
                r3 = r27
                r1 = r31
                r4 = r32
                Ta.f[] r0 = new Ta.C2381f[]{r3, r1, r4, r0, r2}
                java.util.List r0 = p042bi.o.t(r0)
                r14 = 0
                java.lang.Float r1 = java.lang.Float.valueOf(r14)
                r2 = r30
                float r2 = r2.f21383g
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
                java.lang.Float[] r1 = new java.lang.Float[]{r1, r2, r1}
                java.util.List r1 = p042bi.o.t(r1)
                kotlin.Pair r2 = new kotlin.Pair
                r2.<init>(r9, r1)
                r1 = 1028443341(0x3d4ccccd, float:0.05)
                java.lang.Float r1 = java.lang.Float.valueOf(r1)
                r3 = 1041865114(0x3e19999a, float:0.15)
                java.lang.Float r3 = java.lang.Float.valueOf(r3)
                r4 = 1051931443(0x3eb33333, float:0.35)
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                java.lang.Float r5 = java.lang.Float.valueOf(r41)
                java.lang.Float[] r1 = new java.lang.Float[]{r1, r3, r4, r5}
                java.util.List r1 = p042bi.o.t(r1)
                kotlin.Pair r3 = new kotlin.Pair
                java.lang.String r4 = "widthCounter"
                r3.<init>(r4, r1)
                kotlin.Pair[] r1 = new kotlin.Pair[]{r2, r3}
                java.util.Map r1 = p042bi.H.s(r1)
                Ta.o r2 = new Ta.o
                java.lang.Object r3 = p042bi.H.q(r9, r1)
                java.util.List r3 = (java.util.List) r3
                java.lang.Object r3 = p042bi.v.b0(r3)
                java.lang.Number r3 = (java.lang.Number) r3
                float r3 = r3.floatValue()
                I.c r3 = I.C1235e.a(r3)
                java.lang.Object r5 = p042bi.H.q(r9, r1)
                java.util.List r5 = (java.util.List) r5
                java.lang.Object r5 = p042bi.v.l0(r5)
                java.lang.Number r5 = (java.lang.Number) r5
                float r5 = r5.floatValue()
                java.lang.Object r6 = p042bi.H.q(r9, r1)
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r19 = p042bi.v.b0(r6)
                java.lang.Object r6 = p042bi.H.q(r9, r1)
                java.util.List r6 = (java.util.List) r6
                r14 = 1
                java.lang.Object r20 = r6.get(r14)
                java.lang.Object r6 = p042bi.H.q(r9, r1)
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r23 = p042bi.v.l0(r6)
                Ta.E r18 = new Ta.E
                r21 = 1800(0x708, float:2.522E-42)
                r22 = 2300(0x8fc, float:3.223E-42)
                r24 = 2950(0xb86, float:4.134E-42)
                r18.<init>(r19, r20, r21, r22, r23, r24)
                I.Z r6 = I.C1251m.c(r18)
                Ta.b$d r7 = new Ta.b$d
                r14 = 0
                r7.<init>(r14, r3, r5, r6)
                java.lang.Object r3 = p042bi.H.q(r4, r1)
                java.util.List r3 = (java.util.List) r3
                java.lang.Object r3 = p042bi.v.b0(r3)
                java.lang.Number r3 = (java.lang.Number) r3
                float r3 = r3.floatValue()
                I.c r3 = I.C1235e.a(r3)
                java.lang.Object r5 = p042bi.H.q(r4, r1)
                java.util.List r5 = (java.util.List) r5
                java.lang.Object r5 = p042bi.v.l0(r5)
                java.lang.Number r5 = (java.lang.Number) r5
                float r5 = r5.floatValue()
                java.lang.Object r6 = p042bi.H.q(r4, r1)
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r22 = p042bi.v.b0(r6)
                java.lang.Object r6 = p042bi.H.q(r4, r1)
                java.util.List r6 = (java.util.List) r6
                r14 = 1
                java.lang.Object r23 = r6.get(r14)
                java.lang.Object r6 = p042bi.H.q(r4, r1)
                java.util.List r6 = (java.util.List) r6
                r14 = 2
                java.lang.Object r24 = r6.get(r14)
                java.lang.Object r1 = p042bi.H.q(r4, r1)
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r25 = p042bi.v.l0(r1)
                r20 = 2800(0xaf0, float:3.924E-42)
                r21 = 3050(0xbea, float:4.274E-42)
                r18 = 1050(0x41a, float:1.471E-42)
                r19 = 1800(0x708, float:2.522E-42)
                I.Z r1 = Ta.G.a(r18, r19, r20, r21, r22, r23, r24, r25)
                Ta.b$d r4 = new Ta.b$d
                r14 = 0
                r4.<init>(r14, r3, r5, r1)
                r2.<init>(r7, r4)
                java.lang.Float r1 = java.lang.Float.valueOf(r14)
                r26 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r3 = java.lang.Float.valueOf(r26)
                java.lang.Float[] r1 = new java.lang.Float[]{r1, r3, r1}
                java.util.List r1 = p042bi.o.t(r1)
                kotlin.Pair r3 = new kotlin.Pair
                r3.<init>(r9, r1)
                java.util.Map r1 = p042bi.G.o(r3)
                Ta.k0 r3 = new Ta.k0
                java.lang.Object r4 = p042bi.H.q(r9, r1)
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r4 = p042bi.v.b0(r4)
                java.lang.Number r4 = (java.lang.Number) r4
                float r4 = r4.floatValue()
                I.c r4 = I.C1235e.a(r4)
                java.lang.Object r5 = p042bi.H.q(r9, r1)
                java.util.List r5 = (java.util.List) r5
                java.lang.Object r5 = p042bi.v.l0(r5)
                java.lang.Number r5 = (java.lang.Number) r5
                float r5 = r5.floatValue()
                java.lang.Object r6 = p042bi.H.q(r9, r1)
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r19 = p042bi.v.b0(r6)
                java.lang.Object r6 = p042bi.H.q(r9, r1)
                java.util.List r6 = (java.util.List) r6
                r14 = 1
                java.lang.Object r20 = r6.get(r14)
                java.lang.Object r1 = p042bi.H.q(r9, r1)
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r23 = p042bi.v.l0(r1)
                Ta.E r18 = new Ta.E
                r21 = 1525(0x5f5, float:2.137E-42)
                r22 = 3050(0xbea, float:4.274E-42)
                r24 = 3050(0xbea, float:4.274E-42)
                r18.<init>(r19, r20, r21, r22, r23, r24)
                I.Z r1 = I.C1251m.c(r18)
                Ta.b$d r6 = new Ta.b$d
                r14 = 0
                r6.<init>(r14, r4, r5, r1)
                r3.<init>(r6)
                Va.a r1 = new Va.a
                r1.<init>(r2, r3, r0)
                r0 = r40
                r0.add(r1)
                int r2 = r0.size()
                r5 = 4
                if (r2 <= r5) goto L7ea
                r7 = 0
                r0.remove(r7)
            L7ea:
                Va.u$a$a r2 = new Va.u$a$a
                r3 = 0
                r2.<init>(r1, r3)
                r1 = 3
                r4 = r39
                Nj.C1699g.c(r4, r3, r3, r2, r1)
                r5 = r0
                r2 = r4
                r8 = r36
                r1 = r38
                r3 = 2
                r4 = 1
                r6 = 0
                r0 = r49
                goto L45
            L804:
                r38 = r1
                r4 = r2
                r1 = r0
                r0 = r5
                r1.f23670c = r4
                r1.f23668a = r8
                r14 = 1
                r1.f23669b = r14
                r2 = 100
                java.lang.Object r2 = Nj.S.b(r2, r1)
                r5 = r38
                if (r2 != r5) goto L81b
                goto L839
            L81b:
                r2 = r4
            L81c:
                r3 = r5
                r5 = r0
                r0 = r1
                r1 = r3
                r4 = r14
                r3 = 2
                r6 = 0
                goto L45
            L826:
                r3 = r1
                r1 = r0
                r0 = r5
                r5 = r3
                r14 = r4
                r4 = r2
                r2 = 100
                r1.f23670c = r4
                r6 = 2
                r1.f23669b = r6
                java.lang.Object r2 = Nj.S.b(r2, r1)
                if (r2 != r5) goto L83a
            L839:
                return r5
            L83a:
                r2 = r4
            L83b:
                r3 = r5
                r5 = r0
                r0 = r1
                r1 = r3
                r3 = r6
                r4 = r14
                r6 = 0
                r8 = 0
                goto L45
            L847:
                r0 = r5
                r0.clear()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(kotlin.Pair r22, java.util.LinkedHashMap r23, Ta.C2390o r24, Ta.k0 r25, kotlin.Pair r26, float r27, V0.C2548n r28, V0.C2548n r29, p506z0.InterfaceC6988n r30, int r31) {
            r2 = r23
            r4 = r25
            r7 = r28
            r9 = r31
            r0 = 7280320(0x6f16c0, float:1.0201901E-38)
            r1 = r30
            z0.q r15 = r1.i(r0)
            r0 = r9 & 6
            r10 = r22
            if (r0 != 0) goto L22
            boolean r0 = r15.O(r10)
            if (r0 == 0) goto L1f
            r0 = 4
            goto L20
        L1f:
            r0 = 2
        L20:
            r0 = r0 | r9
            goto L23
        L22:
            r0 = r9
        L23:
            r1 = r9 & 48
            if (r1 != 0) goto L33
            boolean r1 = r15.C(r2)
            if (r1 == 0) goto L30
            r1 = 32
            goto L32
        L30:
            r1 = 16
        L32:
            r0 = r0 | r1
        L33:
            r1 = r9 & 384(0x180, float:5.38E-43)
            r14 = r24
            if (r1 != 0) goto L45
            boolean r1 = r15.C(r14)
            if (r1 == 0) goto L42
            r1 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r1 = 128(0x80, float:1.8E-43)
        L44:
            r0 = r0 | r1
        L45:
            r1 = r9 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L55
            boolean r1 = r15.C(r4)
            if (r1 == 0) goto L52
            r1 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r1 = 1024(0x400, float:1.435E-42)
        L54:
            r0 = r0 | r1
        L55:
            r1 = r9 & 24576(0x6000, float:3.4438E-41)
            r11 = r26
            if (r1 != 0) goto L67
            boolean r1 = r15.O(r11)
            if (r1 == 0) goto L64
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L66
        L64:
            r1 = 8192(0x2000, float:1.148E-41)
        L66:
            r0 = r0 | r1
        L67:
            r1 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 & r9
            r6 = r27
            if (r1 != 0) goto L7a
            boolean r1 = r15.d(r6)
            if (r1 == 0) goto L77
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L79
        L77:
            r1 = 65536(0x10000, float:9.1835E-41)
        L79:
            r0 = r0 | r1
        L7a:
            r1 = 1572864(0x180000, float:2.204052E-39)
            r1 = r1 & r9
            r3 = 1048576(0x100000, float:1.469368E-39)
            if (r1 != 0) goto L8c
            boolean r1 = r15.O(r7)
            if (r1 == 0) goto L89
            r1 = r3
            goto L8b
        L89:
            r1 = 524288(0x80000, float:7.34684E-40)
        L8b:
            r0 = r0 | r1
        L8c:
            r1 = 12582912(0xc00000, float:1.7632415E-38)
            r1 = r1 & r9
            r8 = r29
            if (r1 != 0) goto L9f
            boolean r1 = r15.O(r8)
            if (r1 == 0) goto L9c
            r1 = 8388608(0x800000, float:1.1754944E-38)
            goto L9e
        L9c:
            r1 = 4194304(0x400000, float:5.877472E-39)
        L9e:
            r0 = r0 | r1
        L9f:
            r1 = 4793491(0x492493, float:6.717112E-39)
            r1 = r1 & r0
            r5 = 4793490(0x492492, float:6.71711E-39)
            if (r1 != r5) goto Lb4
            boolean r1 = r15.j()
            if (r1 != 0) goto Laf
            goto Lb4
        Laf:
            r15.I()
            goto L1ab
        Lb4:
            O0.i$a r1 = O0.i.a.f14365a
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r1, r5)
            r5 = 1763861467(0x692263db, float:1.2269846E25)
            r15.P(r5)
            r5 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r0
            r12 = 0
            if (r5 != r3) goto Lca
            r3 = 1
            goto Lcb
        Lca:
            r3 = r12
        Lcb:
            boolean r5 = r15.C(r4)
            r3 = r3 | r5
            java.lang.Object r5 = r15.A()
            if (r3 != 0) goto Lda
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r3) goto Le3
        Lda:
            Aa.m r5 = new Aa.m
            r3 = 2
            r5.<init>(r7, r3, r4)
            r15.t(r5)
        Le3:
            oi.l r5 = (p308oi.l) r5
            r15.Y(r12)
            O0.i r1 = V0.L.a(r1, r5)
            O0.e r3 = O0.c.a.f14343e
            m1.a0 r3 = S.C2076l.d(r3, r12)
            long r13 = r15.f86140T
            int r5 = java.lang.Long.hashCode(r13)
            z0.J0 r12 = r15.T()
            O0.i r1 = O0.h.c(r1, r15)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            boolean r14 = r15.f86139S
            if (r14 == 0) goto L112
            r15.H(r13)
            goto L115
        L112:
            r15.r()
        L115:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r13, r15)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r3, r15)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r15, r3, r5)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r15, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r3, r15)
            java.lang.String r1 = "main"
            java.lang.Object r3 = p042bi.H.q(r1, r2)
            r12 = r3
            Ta.f r12 = (Ta.C2381f) r12
            r3 = r0 & 14
            int r5 = r0 >> 9
            r5 = r5 & 112(0x70, float:1.57E-43)
            r3 = r3 | r5
            int r5 = r0 >> 6
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            r5 = r5 | r3
            int r13 = r0 << 6
            r17 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r17
            r16 = r5 | r13
            r14 = r24
            r13 = r6
            r5 = 1
            c(r10, r11, r12, r13, r14, r15, r16)
            java.lang.Object r1 = p042bi.H.q(r1, r2)
            r13 = r1
            Ta.f r13 = (Ta.C2381f) r13
            java.lang.String r1 = "red"
            java.lang.Object r1 = p042bi.H.q(r1, r2)
            r16 = r1
            Ta.f r16 = (Ta.C2381f) r16
            java.lang.String r1 = "orange"
            java.lang.Object r1 = p042bi.H.q(r1, r2)
            Ta.f r1 = (Ta.C2381f) r1
            java.lang.String r6 = "white"
            java.lang.Object r6 = p042bi.H.q(r6, r2)
            r18 = r6
            Ta.f r18 = (Ta.C2381f) r18
            java.lang.String r6 = "blue"
            java.lang.Object r6 = p042bi.H.q(r6, r2)
            r19 = r6
            Ta.f r19 = (Ta.C2381f) r19
            z0.E1 r6 = Ta.T.f21236a
            java.lang.Object r6 = r15.y(r6)
            Ta.m0 r6 = (Ta.m0) r6
            int r10 = r0 >> 15
            r10 = r10 & 896(0x380, float:1.256E-42)
            r3 = r3 | r10
            int r0 = r0 >> 3
            r0 = r0 & r17
            r21 = r3 | r0
            r10 = r22
            r11 = r26
            r14 = r27
            r17 = r1
            r12 = r8
            r20 = r15
            r15 = r6
            b(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r15 = r20
            r15.Y(r5)
        L1ab:
            z0.S0 r10 = r15.a0()
            if (r10 == 0) goto L1c2
            Va.m r0 = new Va.m
            r1 = r22
            r3 = r24
            r5 = r26
            r6 = r27
            r8 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L1c2:
            return
    }

    public static final void b(kotlin.Pair r25, kotlin.Pair r26, V0.C2548n r27, Ta.C2381f r28, float r29, Ta.m0 r30, Ta.C2381f r31, Ta.C2381f r32, Ta.C2381f r33, Ta.C2381f r34, p506z0.InterfaceC6988n r35, int r36) {
            r4 = r28
            r8 = r30
            r11 = r31
            r9 = r32
            r10 = r33
            r12 = r34
            r13 = r36
            r0 = -1373604150(0xffffffffae2076ca, float:-3.6485294E-11)
            r1 = r35
            z0.q r14 = r1.i(r0)
            r0 = r13 & 6
            r15 = r25
            if (r0 != 0) goto L28
            boolean r0 = r14.O(r15)
            if (r0 == 0) goto L25
            r0 = 4
            goto L26
        L25:
            r0 = 2
        L26:
            r0 = r0 | r13
            goto L29
        L28:
            r0 = r13
        L29:
            r2 = r13 & 48
            if (r2 != 0) goto L3c
            r2 = r26
            boolean r5 = r14.O(r2)
            if (r5 == 0) goto L38
            r5 = 32
            goto L3a
        L38:
            r5 = 16
        L3a:
            r0 = r0 | r5
            goto L3e
        L3c:
            r2 = r26
        L3e:
            r5 = r13 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L51
            r5 = r27
            boolean r7 = r14.O(r5)
            if (r7 == 0) goto L4d
            r7 = 256(0x100, float:3.59E-43)
            goto L4f
        L4d:
            r7 = 128(0x80, float:1.8E-43)
        L4f:
            r0 = r0 | r7
            goto L53
        L51:
            r5 = r27
        L53:
            r7 = r13 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L63
            boolean r7 = r14.C(r4)
            if (r7 == 0) goto L60
            r7 = 2048(0x800, float:2.87E-42)
            goto L62
        L60:
            r7 = 1024(0x400, float:1.435E-42)
        L62:
            r0 = r0 | r7
        L63:
            r7 = r13 & 24576(0x6000, float:3.4438E-41)
            r35 = 32
            if (r7 != 0) goto L79
            r7 = r29
            boolean r16 = r14.d(r7)
            if (r16 == 0) goto L74
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L76
        L74:
            r16 = 8192(0x2000, float:1.148E-41)
        L76:
            r0 = r0 | r16
            goto L7b
        L79:
            r7 = r29
        L7b:
            r16 = 196608(0x30000, float:2.75506E-40)
            r16 = r13 & r16
            if (r16 != 0) goto L8e
            boolean r16 = r14.O(r8)
            if (r16 == 0) goto L8a
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L8c
        L8a:
            r16 = 65536(0x10000, float:9.1835E-41)
        L8c:
            r0 = r0 | r16
        L8e:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r13 & r16
            if (r16 != 0) goto La1
            boolean r16 = r14.C(r11)
            if (r16 == 0) goto L9d
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto L9f
        L9d:
            r16 = 524288(0x80000, float:7.34684E-40)
        L9f:
            r0 = r0 | r16
        La1:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r13 & r16
            if (r16 != 0) goto Lb4
            boolean r16 = r14.C(r9)
            if (r16 == 0) goto Lb0
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb2
        Lb0:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lb2:
            r0 = r0 | r16
        Lb4:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r16 = r13 & r16
            if (r16 != 0) goto Lc7
            boolean r16 = r14.C(r10)
            if (r16 == 0) goto Lc3
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc5
        Lc3:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lc5:
            r0 = r0 | r16
        Lc7:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r13 & r16
            if (r16 != 0) goto Lda
            boolean r16 = r14.C(r12)
            if (r16 == 0) goto Ld6
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld8
        Ld6:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        Ld8:
            r0 = r0 | r16
        Lda:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r0 & r16
            r6 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r6) goto Lf0
            boolean r3 = r14.j()
            if (r3 != 0) goto Leb
            goto Lf0
        Leb:
            r14.I()
            goto L281
        Lf0:
            java.lang.Object r3 = r2.getFirst()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            java.lang.Object r6 = r2.getSecond()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r1 = (long) r3
            int r3 = java.lang.Float.floatToRawIntBits(r6)
            r18 = r1
            long r1 = (long) r3
            long r18 = r18 << r35
            r20 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r20
            long r1 = r18 | r1
            java.lang.Object r3 = r26.getFirst()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r6 = 2
            float r6 = (float) r6
            float r3 = r3 / r6
            java.lang.Object r17 = r26.getSecond()
            java.lang.Number r17 = (java.lang.Number) r17
            float r17 = r17.floatValue()
            float r6 = r17 / r6
            r5 = -457894100(0xffffffffe4b5172c, float:-2.6724243E22)
            r14.P(r5)
            java.lang.Object r5 = r14.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r13) goto L17e
            r5 = 1062836634(0x3f59999a, float:0.85)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            long r9 = r8.f21339d
            r7 = 1060320051(0x3f333333, float:0.7)
            long r9 = V0.C2558y.b(r9, r7)
            V0.y r7 = new V0.y
            r7.<init>(r9)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r5, r7)
            r5 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            long r7 = V0.C2558y.f23307e
            V0.y r10 = new V0.y
            r10.<init>(r7)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r5, r10)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r9, r7}
            r7 = 0
            r9 = 0
            r10 = 14
            V0.Z r5 = V0.AbstractC2555v.a.f(r5, r7, r9, r10)
            r14.t(r5)
        L17e:
            r8 = r5
            V0.v r8 = (V0.AbstractC2555v) r8
            r9 = 0
            r14.Y(r9)
            O0.i$a r5 = O0.i.a.f14365a
            r7 = 0
            r10 = 1
            O0.i r5 = S.C2062f1.w(r5, r7, r10)
            java.lang.Object r7 = r15.getFirst()
            O1.f r7 = (O1.f) r7
            float r7 = r7.f14397a
            java.lang.Object r17 = r15.getSecond()
            r10 = r17
            O1.f r10 = (O1.f) r10
            float r10 = r10.f14397a
            O0.i r10 = S.C2062f1.p(r5, r7, r10)
            r5 = -457884068(0xffffffffe4b53e5c, float:-2.6746833E22)
            r14.P(r5)
            boolean r5 = r14.d(r3)
            boolean r7 = r14.d(r6)
            r5 = r5 | r7
            boolean r7 = r14.f(r1)
            r5 = r5 | r7
            r7 = r0 & 896(0x380, float:1.256E-42)
            r9 = 256(0x100, float:3.59E-43)
            if (r7 != r9) goto L1bf
            r7 = 1
            goto L1c0
        L1bf:
            r7 = 0
        L1c0:
            r5 = r5 | r7
            boolean r7 = r14.C(r4)
            r5 = r5 | r7
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r0
            r9 = 16384(0x4000, float:2.2959E-41)
            if (r7 != r9) goto L1d0
            r7 = 1
            goto L1d1
        L1d0:
            r7 = 0
        L1d1:
            r5 = r5 | r7
            java.lang.Object r7 = r14.A()
            if (r5 != 0) goto L1da
            if (r7 != r13) goto L1dc
        L1da:
            r5 = r0
            goto L1e5
        L1dc:
            r9 = r35
            r16 = r0
            r5 = r6
            r0 = r7
            r6 = r1
            r1 = r3
            goto L1fb
        L1e5:
            Va.n r0 = new Va.n
            r9 = r35
            r16 = r5
            r5 = r6
            r6 = r1
            r2 = r4
            r1 = r27
            r4 = r3
            r3 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = r4
            r4 = r2
            r14.t(r0)
        L1fb:
            oi.l r0 = (p308oi.l) r0
            r2 = 0
            r14.Y(r2)
            O0.i r0 = V0.L.a(r10, r0)
            r3 = -457853754(0xffffffffe4b5b4c6, float:-2.6815094E22)
            r14.P(r3)
            boolean r3 = r14.d(r1)
            boolean r10 = r14.d(r5)
            r3 = r3 | r10
            boolean r10 = r14.f(r6)
            r3 = r3 | r10
            boolean r10 = r14.C(r4)
            r3 = r3 | r10
            r10 = r16 & 112(0x70, float:1.57E-43)
            if (r10 != r9) goto L224
            r9 = 1
            goto L225
        L224:
            r9 = r2
        L225:
            r3 = r3 | r9
            boolean r9 = r14.C(r11)
            r3 = r3 | r9
            r9 = 458752(0x70000, float:6.42848E-40)
            r9 = r16 & r9
            r10 = 131072(0x20000, float:1.83671E-40)
            if (r9 != r10) goto L235
            r10 = 1
            goto L236
        L235:
            r10 = r2
        L236:
            r3 = r3 | r10
            r9 = r32
            boolean r10 = r14.C(r9)
            r3 = r3 | r10
            r10 = r33
            boolean r16 = r14.C(r10)
            r3 = r3 | r16
            boolean r16 = r14.C(r12)
            r3 = r3 | r16
            java.lang.Object r2 = r14.A()
            if (r3 != 0) goto L254
            if (r2 != r13) goto L256
        L254:
            r2 = r0
            goto L25a
        L256:
            r22 = r0
            r13 = 0
            goto L273
        L25a:
            Va.o r0 = new Va.o
            r22 = r2
            r2 = r5
            r3 = r8
            r8 = r9
            r9 = r10
            r13 = 0
            r10 = r26
            r23 = r6
            r7 = r30
            r6 = r4
            r4 = r23
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10, r11, r12)
            r14.t(r0)
            r2 = r0
        L273:
            oi.l r2 = (p308oi.l) r2
            r14.Y(r13)
            r0 = r22
            O0.i r0 = S0.l.c(r0, r2)
            S.C2076l.a(r0, r14, r13)
        L281:
            z0.S0 r12 = r14.a0()
            if (r12 == 0) goto L2a3
            Va.p r0 = new Va.p
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r29
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r36
            r1 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L2a3:
            return
    }

    public static final void c(kotlin.Pair<O1.f, O1.f> r26, kotlin.Pair<java.lang.Float, java.lang.Float> r27, Ta.C2381f r28, float r29, Ta.C2390o r30, p506z0.InterfaceC6988n r31, int r32) {
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r32
            r0 = -1919426321(0xffffffff8d97e0ef, float:-9.360244E-31)
            r1 = r31
            z0.q r0 = r1.i(r0)
            r1 = r6 & 6
            r2 = 2
            if (r1 != 0) goto L23
            r1 = r26
            boolean r7 = r0.O(r1)
            if (r7 == 0) goto L20
            r7 = 4
            goto L21
        L20:
            r7 = r2
        L21:
            r7 = r7 | r6
            goto L26
        L23:
            r1 = r26
            r7 = r6
        L26:
            r8 = r6 & 48
            r12 = r27
            if (r8 != 0) goto L38
            boolean r8 = r0.O(r12)
            if (r8 == 0) goto L35
            r8 = 32
            goto L37
        L35:
            r8 = 16
        L37:
            r7 = r7 | r8
        L38:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L48
            boolean r8 = r0.C(r3)
            if (r8 == 0) goto L45
            r8 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r8 = 128(0x80, float:1.8E-43)
        L47:
            r7 = r7 | r8
        L48:
            r8 = r6 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L58
            boolean r8 = r0.d(r4)
            if (r8 == 0) goto L55
            r8 = 2048(0x800, float:2.87E-42)
            goto L57
        L55:
            r8 = 1024(0x400, float:1.435E-42)
        L57:
            r7 = r7 | r8
        L58:
            r8 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L68
            boolean r8 = r0.C(r5)
            if (r8 == 0) goto L65
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L67
        L65:
            r8 = 8192(0x2000, float:1.148E-41)
        L67:
            r7 = r7 | r8
        L68:
            r8 = r7 & 9363(0x2493, float:1.312E-41)
            r11 = 9362(0x2492, float:1.3119E-41)
            if (r8 != r11) goto L7a
            boolean r8 = r0.j()
            if (r8 != 0) goto L75
            goto L7a
        L75:
            r0.I()
            goto L318
        L7a:
            z0.E1 r8 = Ta.T.f21236a
            java.lang.Object r8 = r0.y(r8)
            Ta.m0 r8 = (Ta.m0) r8
            Ta.b$d r11 = r5.f21365b
            Ta.b$d r13 = r5.f21364a
            java.lang.Object r14 = r1.getFirst()
            O1.f r14 = (O1.f) r14
            float r14 = r14.f14397a
            float r14 = com.apple.android.music.utils.ExtensionsKt.B(r14, r0)
            java.lang.Object r15 = r1.getSecond()
            O1.f r15 = (O1.f) r15
            float r15 = r15.f14397a
            float r15 = com.apple.android.music.utils.ExtensionsKt.B(r15, r0)
            java.lang.Object r16 = r12.getFirst()
            java.lang.Number r16 = (java.lang.Number) r16
            float r16 = r16.floatValue()
            float r2 = (float) r2
            float r21 = r16 / r2
            java.lang.Object r16 = r12.getSecond()
            java.lang.Number r16 = (java.lang.Number) r16
            float r16 = r16.floatValue()
            float r22 = r16 / r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r19 = r14 / r2
            float r20 = r15 / r2
            r2 = -789302784(0xffffffffd0f43200, float:-3.277534E10)
            r0.P(r2)
            java.lang.Object r2 = r0.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            r15 = 1056964608(0x3f000000, float:0.5)
            r16 = 1063675494(0x3f666666, float:0.9)
            r23 = 1060320051(0x3f333333, float:0.7)
            if (r2 != r14) goto L112
            java.lang.Float r2 = java.lang.Float.valueOf(r15)
            long r9 = V0.C2558y.f23310h
            r24 = r15
            V0.y r15 = new V0.y
            r15.<init>(r9)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r2, r15)
            java.lang.Float r2 = java.lang.Float.valueOf(r23)
            long r5 = r8.f21338c
            V0.y r15 = new V0.y
            r15.<init>(r5)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r2, r15)
            java.lang.Float r2 = java.lang.Float.valueOf(r16)
            V0.y r6 = new V0.y
            r6.<init>(r9)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r2, r6)
            kotlin.Pair[] r18 = new kotlin.Pair[]{r1, r5, r9}
            Ta.Z r17 = new Ta.Z
            r17.<init>(r18, r19, r20, r21, r22)
            r2 = r17
            r0.t(r2)
            goto L114
        L112:
            r24 = r15
        L114:
            r15 = r2
            V0.v r15 = (V0.AbstractC2555v) r15
            r1 = 0
            r2 = -789289088(0xffffffffd0f46780, float:-3.280339E10)
            java.lang.Object r2 = J3.C.d(r2, r0, r1)
            if (r2 != r14) goto L161
            java.lang.Float r2 = java.lang.Float.valueOf(r24)
            long r5 = V0.C2558y.f23310h
            V0.y r9 = new V0.y
            r9.<init>(r5)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r2, r9)
            java.lang.Float r2 = java.lang.Float.valueOf(r23)
            r17 = r2
            long r1 = r8.f21338c
            V0.y r9 = new V0.y
            r9.<init>(r1)
            kotlin.Pair r1 = new kotlin.Pair
            r2 = r17
            r1.<init>(r2, r9)
            java.lang.Float r2 = java.lang.Float.valueOf(r16)
            V0.y r9 = new V0.y
            r9.<init>(r5)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r2, r9)
            kotlin.Pair[] r18 = new kotlin.Pair[]{r10, r1, r5}
            Ta.Z r17 = new Ta.Z
            r17.<init>(r18, r19, r20, r21, r22)
            r2 = r17
            r0.t(r2)
        L161:
            r16 = r2
            V0.v r16 = (V0.AbstractC2555v) r16
            r9 = 0
            r0.Y(r9)
            I.c<java.lang.Float, I.o> r1 = r11.f21269c
            java.lang.Object r2 = r1.d()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r5 = -789275443(0xffffffffd0f49ccd, float:-3.2831334E10)
            r0.P(r5)
            boolean r2 = r0.d(r2)
            java.lang.Object r5 = r0.A()
            r6 = 1053609165(0x3ecccccd, float:0.4)
            if (r2 != 0) goto L18f
            if (r5 != r14) goto L18b
            goto L18f
        L18b:
            r25 = r6
            goto L20e
        L18f:
            java.lang.Object r2 = r1.d()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r2 = r6 - r2
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            long r10 = V0.C2558y.f23310h
            V0.y r5 = new V0.y
            r5.<init>(r10)
            r25 = r6
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r2, r5)
            java.lang.Float r2 = java.lang.Float.valueOf(r23)
            r17 = r10
            long r9 = r8.f21348n
            V0.y r11 = new V0.y
            r11.<init>(r9)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r2, r11)
            java.lang.Object r2 = r1.d()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r10 = 3
            float r10 = (float) r10
            float r2 = r2 / r10
            float r2 = r2 + r23
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            long r10 = r8.f21348n
            r5 = r24
            long r10 = V0.C2558y.b(r10, r5)
            V0.y r5 = new V0.y
            r5.<init>(r10)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r2, r5)
            java.lang.Object r2 = r1.d()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r2 = r2 + r23
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            V0.y r5 = new V0.y
            r11 = r17
            r5.<init>(r11)
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r2, r5)
            kotlin.Pair[] r18 = new kotlin.Pair[]{r6, r9, r10, r11}
            Ta.Z r17 = new Ta.Z
            r17.<init>(r18, r19, r20, r21, r22)
            r5 = r17
            r0.t(r5)
        L20e:
            V0.v r5 = (V0.AbstractC2555v) r5
            r9 = 0
            r0.Y(r9)
            java.lang.Object r2 = r1.d()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r6 = -789256528(0xffffffffd0f4e6b0, float:-3.2870072E10)
            r0.P(r6)
            boolean r2 = r0.d(r2)
            java.lang.Object r6 = r0.A()
            if (r2 != 0) goto L230
            if (r6 != r14) goto L27d
        L230:
            java.lang.Float r2 = java.lang.Float.valueOf(r25)
            long r10 = V0.C2558y.f23310h
            V0.y r6 = new V0.y
            r6.<init>(r10)
            kotlin.Pair r12 = new kotlin.Pair
            r12.<init>(r2, r6)
            r2 = 1061997773(0x3f4ccccd, float:0.8)
            java.lang.Float r6 = java.lang.Float.valueOf(r2)
            r17 = r2
            long r2 = r8.f21338c
            V0.y r8 = new V0.y
            r8.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r6, r8)
            java.lang.Object r1 = r1.d()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r1 = r1 + r17
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            V0.y r3 = new V0.y
            r3.<init>(r10)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r1, r3)
            kotlin.Pair[] r18 = new kotlin.Pair[]{r12, r2, r6}
            Ta.Z r17 = new Ta.Z
            r17.<init>(r18, r19, r20, r21, r22)
            r6 = r17
            r0.t(r6)
        L27d:
            V0.v r6 = (V0.AbstractC2555v) r6
            r9 = 0
            r0.Y(r9)
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 0
            r3 = 1
            O0.i r1 = S.C2062f1.w(r1, r2, r3)
            java.lang.Object r2 = r26.getFirst()
            O1.f r2 = (O1.f) r2
            float r2 = r2.f14397a
            java.lang.Object r8 = r26.getSecond()
            O1.f r8 = (O1.f) r8
            float r8 = r8.f14397a
            O0.i r1 = S.C2062f1.p(r1, r2, r8)
            r2 = -789236306(0xffffffffd0f535ae, float:-3.2911487E10)
            r0.P(r2)
            r2 = r7 & 7168(0x1c00, float:1.0045E-41)
            r8 = 2048(0x800, float:2.87E-42)
            if (r2 != r8) goto L2b0
            r2 = r3
            r8 = r2
        L2ad:
            r3 = r28
            goto L2b3
        L2b0:
            r8 = r3
            r2 = 0
            goto L2ad
        L2b3:
            boolean r10 = r0.C(r3)
            r2 = r2 | r10
            I.c<java.lang.Float, I.o> r10 = r13.f21269c
            boolean r11 = r0.C(r10)
            r2 = r2 | r11
            java.lang.Object r11 = r0.A()
            if (r2 != 0) goto L2c7
            if (r11 != r14) goto L2cf
        L2c7:
            Va.q r11 = new Va.q
            r11.<init>(r4, r3, r10)
            r0.t(r11)
        L2cf:
            oi.l r11 = (p308oi.l) r11
            r9 = 0
            r0.Y(r9)
            O0.i r1 = V0.L.a(r1, r11)
            r2 = -789220302(0xffffffffd0f57432, float:-3.2944263E10)
            r0.P(r2)
            r2 = r7 & 112(0x70, float:1.57E-43)
            r7 = 32
            if (r2 != r7) goto L2e8
            r25 = r8
            goto L2ea
        L2e8:
            r25 = 0
        L2ea:
            boolean r2 = r0.O(r6)
            r2 = r25 | r2
            boolean r7 = r0.O(r5)
            r2 = r2 | r7
            java.lang.Object r7 = r0.A()
            if (r2 != 0) goto L2fd
            if (r7 != r14) goto L30b
        L2fd:
            Va.r r10 = new Va.r
            r11 = 0
            r12 = r27
            r14 = r5
            r13 = r6
            r10.<init>(r11, r12, r13, r14, r15, r16)
            r0.t(r10)
            r7 = r10
        L30b:
            oi.l r7 = (p308oi.l) r7
            r9 = 0
            r0.Y(r9)
            O0.i r1 = S0.l.c(r1, r7)
            S.C2076l.a(r1, r0, r9)
        L318:
            z0.S0 r7 = r0.a0()
            if (r7 == 0) goto L32d
            Va.s r0 = new Va.s
            r1 = r26
            r2 = r27
            r5 = r30
            r6 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L32d:
            return
    }

    public static final void d(kotlin.Pair<O1.f, O1.f> r17, Ta.r r18, p506z0.InterfaceC6988n r19, int r20) {
            r0 = r17
            r3 = r18
            r10 = r20
            java.lang.String r1 = "inputParams"
            kotlin.jvm.internal.l.g(r3, r1)
            r1 = -740919957(0xffffffffd3d6756b, float:-1.8421859E12)
            r2 = r19
            z0.q r8 = r2.i(r1)
            r1 = r10 & 6
            if (r1 != 0) goto L23
            boolean r1 = r8.O(r0)
            if (r1 == 0) goto L20
            r1 = 4
            goto L21
        L20:
            r1 = 2
        L21:
            r1 = r1 | r10
            goto L24
        L23:
            r1 = r10
        L24:
            r2 = r10 & 48
            r11 = 16
            r4 = 32
            if (r2 != 0) goto L36
            boolean r2 = r8.O(r3)
            if (r2 == 0) goto L34
            r2 = r4
            goto L35
        L34:
            r2 = r11
        L35:
            r1 = r1 | r2
        L36:
            r12 = r1
            r1 = r12 & 19
            r2 = 18
            if (r1 != r2) goto L4a
            boolean r1 = r8.j()
            if (r1 != 0) goto L44
            goto L4a
        L44:
            r8.I()
            r15 = r3
            goto L1ae
        L4a:
            androidx.lifecycle.g0 r1 = p393t3.a.a(r8)
            if (r1 == 0) goto L1bd
            boolean r2 = r1 instanceof androidx.lifecycle.InterfaceC2919q
            if (r2 == 0) goto L5c
            r2 = r1
            androidx.lifecycle.q r2 = (androidx.lifecycle.InterfaceC2919q) r2
            s3.a r2 = r2.getDefaultViewModelCreationExtras()
            goto L5e
        L5c:
            s3.a$a r2 = p374s3.a.C0822a.f75177b
        L5e:
            kotlin.jvm.internal.H r5 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r6 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r5 = r5.b(r6)
            androidx.lifecycle.b0 r1 = p393t3.b.a(r5, r1, r2, r8)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r1
            Qj.x0 r1 = r1.getTypingSpeed()
            z0.t0 r5 = C4.f.c(r1, r8)
            Ta.s r1 = Ta.C2393s.f21386a
            r1.getClass()
            Qj.l0 r1 = Ta.C2393s.f21389d
            z0.t0 r1 = C4.f.c(r1, r8)
            Ta.g r2 = Ta.EnumC2382g.PRE_INPUT
            Ta.g r6 = Ta.EnumC2382g.INPUT
            Ta.g[] r2 = new Ta.EnumC2382g[]{r2, r6}
            java.util.Set r2 = p042bi.n.q0(r2)
            java.lang.Object r6 = r1.getValue()
            Ta.a r6 = (Ta.C2376a) r6
            java.lang.Enum r6 = r6.f21256a
            boolean r2 = r2.contains(r6)
            r13 = 1
            r14 = 0
            if (r2 == 0) goto La9
            java.lang.Object r1 = r1.getValue()
            Ta.a r1 = (Ta.C2376a) r1
            Ta.c r1 = r1.f21257b
            Ta.c r2 = Ta.EnumC2378c.RUNNING
            if (r1 != r2) goto La9
            r2 = r13
            goto Laa
        La9:
            r2 = r14
        Laa:
            r1 = 1980373235(0x760a18f3, float:7.002373E32)
            r8.P(r1)
            java.lang.Object r1 = r8.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r6) goto Lc0
            M0.q r1 = new M0.q
            r1.<init>()
            r8.t(r1)
        Lc0:
            M0.q r1 = (M0.q) r1
            r8.Y(r14)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
            r9 = 1980379247(0x760a306f, float:7.0070246E32)
            r8.P(r9)
            boolean r9 = r8.c(r2)
            boolean r15 = r8.O(r5)
            r9 = r9 | r15
            r15 = r12 & 112(0x70, float:1.57E-43)
            if (r15 != r4) goto Lde
            r4 = r13
            goto Ldf
        Lde:
            r4 = r14
        Ldf:
            r4 = r4 | r9
            java.lang.Object r9 = r8.A()
            if (r4 != 0) goto Le8
            if (r9 != r6) goto Lea
        Le8:
            r4 = r1
            goto Led
        Lea:
            r4 = r1
            r15 = r3
            goto Lf8
        Led:
            Va.u$a r1 = new Va.u$a
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            r15 = r3
            r8.t(r1)
            r9 = r1
        Lf8:
            oi.p r9 = (p308oi.p) r9
            r8.Y(r14)
            p506z0.V.g(r7, r9, r8)
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r1, r2)
            O0.e r2 = O0.c.a.f14343e
            m1.a0 r2 = S.C2076l.d(r2, r14)
            long r5 = r8.f86140T
            int r3 = java.lang.Long.hashCode(r5)
            z0.J0 r5 = r8.T()
            O0.i r1 = O0.h.c(r1, r8)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r7 = r8.f86139S
            if (r7 == 0) goto L12e
            r8.H(r6)
            goto L131
        L12e:
            r8.r()
        L131:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r6, r8)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r2, r8)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r8)
            r1 = 1311688569(0x4e2ec779, float:7.3307706E8)
            r8.P(r1)
            java.util.ListIterator r16 = r4.listIterator()
        L158:
            r1 = r16
            M0.u r1 = (M0.u) r1
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1a8
            java.lang.Object r1 = r1.next()
            Va.a r1 = (Va.C2560a) r1
            java.util.List<Ta.f> r2 = r1.f23551c
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r3 = 10
            int r3 = p042bi.p.A(r2, r3)
            int r3 = p042bi.G.n(r3)
            if (r3 >= r11) goto L179
            r3 = r11
        L179:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>(r3)
            java.util.Iterator r2 = r2.iterator()
        L182:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L195
            java.lang.Object r3 = r2.next()
            r5 = r3
            Ta.f r5 = (Ta.C2381f) r5
            java.lang.String r5 = r5.f21288a
            r4.put(r5, r3)
            goto L182
        L195:
            r9 = r12 & 14
            Ta.o r2 = r1.f23549a
            Ta.k0 r3 = r1.f23550b
            r1 = r4
            kotlin.Pair<java.lang.Float, java.lang.Float> r4 = r15.f21379c
            V0.n r6 = r15.f21384h
            V0.n r7 = r15.f21385i
            float r5 = r15.f21380d
            a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L158
        L1a8:
            r8.Y(r14)
            r8.Y(r13)
        L1ae:
            z0.S0 r1 = r8.a0()
            if (r1 == 0) goto L1bc
            Ta.V r2 = new Ta.V
            r3 = 1
            r2.<init>(r0, r15, r10, r3)
            r1.f85921d = r2
        L1bc:
            return
        L1bd:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }
}
