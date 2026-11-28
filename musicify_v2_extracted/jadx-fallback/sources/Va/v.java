package Va;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2", f = "MetalShaderInputBubble.kt", l = {}, m = "invokeSuspend")
public final class v extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f23677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.LinkedHashMap f23678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Va.C2560a f23679c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$1$1$1$1", f = "MetalShaderInputBubble.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f23680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f23681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ I.InterfaceC1249l<java.lang.Float> f23682c;

        public a(I.C1231c<java.lang.Float, I.C1255o> r1, I.InterfaceC1249l<java.lang.Float> r2, kotlin.coroutines.Continuation<? super Va.v.a> r3) {
                r0 = this;
                r0.f23681b = r1
                r0.f23682c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Va.v$a r0 = new Va.v$a
                I.c<java.lang.Float, I.o> r1 = r2.f23681b
                I.l<java.lang.Float> r2 = r2.f23682c
                r0.<init>(r1, r2, r4)
                r0.f23680a = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Va.v$a r0 = (Va.v.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                java.lang.Object r3 = r2.f23680a
                Nj.G r3 = (Nj.G) r3
                I.l<java.lang.Float> r0 = r2.f23682c
                I.c<java.lang.Float, I.o> r2 = r2.f23681b
                r1 = 1065353216(0x3f800000, float:1.0)
                L0.a.o(r2, r1, r0, r3)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$1$2$1", f = "MetalShaderInputBubble.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f23683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ta.AbstractC2377b.c f23684b;

        public b(Ta.AbstractC2377b.c r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f23684b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Va.v$b r0 = new Va.v$b
                Ta.b$c r1 = r1.f23684b
                r0.<init>(r1, r3)
                r0.f23683a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Va.v$b r0 = (Va.v.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f23683a
                r5 = r7
                Nj.G r5 = (Nj.G) r5
                Ta.b$c r0 = r6.f23684b
                r0.getClass()
                r0.getClass()
                java.lang.Float r2 = r0.f21266d
                I.l<java.lang.Float> r4 = r0.f21267e
                r1 = 0
                r3 = 0
                L0.a.h(r0, r1, r2, r3, r4, r5)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$1$2$2", f = "MetalShaderInputBubble.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f23685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ta.AbstractC2377b.d f23686b;

        public c(Ta.AbstractC2377b.d r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f23686b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Va.v$c r0 = new Va.v$c
                Ta.b$d r1 = r1.f23686b
                r0.<init>(r1, r3)
                r0.f23685a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Va.v$c r0 = (Va.v.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f23685a
                r5 = r7
                Nj.G r5 = (Nj.G) r5
                Ta.b$d r0 = r6.f23686b
                float r7 = r0.f21270d
                java.lang.Float r1 = new java.lang.Float
                r1.<init>(r7)
                Ta.b$d r6 = r6.f23686b
                I.A r3 = r6.f21271e
                r2 = r1
                r4 = r3
                L0.a.h(r0, r1, r2, r3, r4, r5)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$2$1", f = "MetalShaderInputBubble.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f23687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ta.AbstractC2377b.d f23688b;

        public d(Ta.AbstractC2377b.d r1, kotlin.coroutines.Continuation<? super Va.v.d> r2) {
                r0 = this;
                r0.f23688b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Va.v$d r0 = new Va.v$d
                Ta.b$d r1 = r1.f23688b
                r0.<init>(r1, r3)
                r0.f23687a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Va.v$d r0 = (Va.v.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f23687a
                r5 = r7
                Nj.G r5 = (Nj.G) r5
                Ta.b$d r0 = r6.f23688b
                kotlin.Pair r6 = r0.c()
                java.lang.Object r6 = r6.getFirst()
                r1 = r6
                java.lang.Float r1 = (java.lang.Float) r1
                kotlin.Pair r6 = r0.a()
                java.lang.Object r6 = r6.getFirst()
                r3 = r6
                I.l r3 = (I.InterfaceC1249l) r3
                r2 = r1
                r4 = r3
                L0.a.h(r0, r1, r2, r3, r4, r5)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$animateInputBubble$2$3$1", f = "MetalShaderInputBubble.kt", l = {}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f23689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ta.AbstractC2377b.d f23690b;

        public e(Ta.AbstractC2377b.d r1, kotlin.coroutines.Continuation<? super Va.v.e> r2) {
                r0 = this;
                r0.f23690b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Va.v$e r0 = new Va.v$e
                Ta.b$d r1 = r1.f23690b
                r0.<init>(r1, r3)
                r0.f23689a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Va.v$e r0 = (Va.v.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f23689a
                r5 = r7
                Nj.G r5 = (Nj.G) r5
                Ta.b$d r0 = r6.f23690b
                kotlin.Pair r6 = r0.c()
                java.lang.Object r6 = r6.getFirst()
                r1 = r6
                java.lang.Float r1 = (java.lang.Float) r1
                kotlin.Pair r6 = r0.a()
                java.lang.Object r6 = r6.getFirst()
                r3 = r6
                I.l r3 = (I.InterfaceC1249l) r3
                r2 = r1
                r4 = r3
                L0.a.h(r0, r1, r2, r3, r4, r5)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public v(java.util.LinkedHashMap r1, Va.C2560a r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f23678b = r1
            r0.f23679c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Va.v r0 = new Va.v
            java.util.LinkedHashMap r1 = r2.f23678b
            Va.a r2 = r2.f23679c
            r0.<init>(r1, r2, r4)
            r0.f23677a = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Va.v r0 = (Va.v) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f23677a
            Nj.G r8 = (Nj.G) r8
            java.util.LinkedHashMap r0 = r7.f23678b
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            r2 = 3
            r3 = 0
            if (r1 == 0) goto L83
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            Ta.f r1 = (Ta.C2381f) r1
            I.c<java.lang.Float, I.o> r4 = r1.f21292e
            if (r4 == 0) goto L37
            I.l<java.lang.Float> r5 = r1.f21293f
            if (r5 == 0) goto L37
            Va.v$a r6 = new Va.v$a
            r6.<init>(r4, r5, r3)
            Nj.C1699g.c(r8, r3, r3, r6, r2)
        L37:
            Ta.b r4 = r1.f21289b
            Ta.b r5 = r1.f21290c
            Ta.b r1 = r1.f21291d
            Ta.b[] r1 = new Ta.AbstractC2377b[]{r4, r5, r1}
            java.util.List r1 = p042bi.o.t(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L4b:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L13
            java.lang.Object r4 = r1.next()
            Ta.b r4 = (Ta.AbstractC2377b) r4
            boolean r5 = r4 instanceof Ta.AbstractC2377b.C0220b
            if (r5 != 0) goto L4b
            boolean r5 = r4 instanceof Ta.AbstractC2377b.a
            if (r5 != 0) goto L4b
            boolean r5 = r4 instanceof Ta.AbstractC2377b.c
            if (r5 == 0) goto L6e
            Va.v$b r5 = new Va.v$b
            Ta.b$c r4 = (Ta.AbstractC2377b.c) r4
            r5.<init>(r4, r3)
            Nj.C1699g.c(r8, r3, r3, r5, r2)
            goto L4b
        L6e:
            boolean r5 = r4 instanceof Ta.AbstractC2377b.d
            if (r5 == 0) goto L7d
            Va.v$c r5 = new Va.v$c
            Ta.b$d r4 = (Ta.AbstractC2377b.d) r4
            r5.<init>(r4, r3)
            Nj.C1699g.c(r8, r3, r3, r5, r2)
            goto L4b
        L7d:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        L83:
            Va.a r7 = r7.f23679c
            Ta.o r0 = r7.f23549a
            Ta.b$d r1 = r0.f21364a
            Ta.b$d r0 = r0.f21365b
            Ta.b$d[] r0 = new Ta.AbstractC2377b.d[]{r1, r0}
            java.util.List r0 = p042bi.o.t(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L99:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lae
            java.lang.Object r1 = r0.next()
            Ta.b$d r1 = (Ta.AbstractC2377b.d) r1
            Va.v$d r4 = new Va.v$d
            r4.<init>(r1, r3)
            Nj.C1699g.c(r8, r3, r3, r4, r2)
            goto L99
        Lae:
            Ta.k0 r7 = r7.f23550b
            Ta.b$d r7 = r7.f21327a
            java.util.List r7 = Bd.c.l(r7)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        Lbc:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Ld1
            java.lang.Object r0 = r7.next()
            Ta.b$d r0 = (Ta.AbstractC2377b.d) r0
            Va.v$e r1 = new Va.v$e
            r1.<init>(r0, r3)
            Nj.C1699g.c(r8, r3, r3, r1, r2)
            goto Lbc
        Ld1:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
