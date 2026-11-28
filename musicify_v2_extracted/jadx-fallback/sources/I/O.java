package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.c<I.O.a<?, ?>> f6638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f6639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f6641d;

    /* JADX INFO: compiled from: MusicApp */
    public final class a<T, V extends I.AbstractC1262s> implements p506z0.D1<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Number f6642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Number f6643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final I.T0 f6644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p506z0.C0 f6645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public I.InterfaceC1249l<T> f6646e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public I.C1271w0<T, V> f6647f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f6648g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f6649h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f6650j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ I.O f6651k;

        public a(I.O r7, java.lang.Number r8, java.lang.Number r9, I.T0 r10, I.M r11) {
                r6 = this;
                r6.<init>()
                r6.f6651k = r7
                r6.f6642a = r8
                r6.f6643b = r9
                r6.f6644c = r10
                z0.C0 r7 = C4.f.h(r8)
                r6.f6645d = r7
                r6.f6646e = r11
                I.w0 r0 = new I.w0
                java.lang.Number r3 = r6.f6642a
                java.lang.Number r4 = r6.f6643b
                r5 = 0
                r2 = r10
                r1 = r11
                r0.<init>(r1, r2, r3, r4, r5)
                r6.f6647f = r0
                return
        }

        @Override // p506z0.D1
        public final T getValue() {
                r0 = this;
                z0.C0 r0 = r0.f6645d
                java.lang.Object r0 = r0.getValue()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1", f = "InfiniteTransition.kt", l = {172, 193}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.C f6652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f6654c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<p506z0.D1<java.lang.Long>> f6655d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ I.O f6656e;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1$3", f = "InfiniteTransition.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.i implements p308oi.p<java.lang.Float, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ float f6657a;

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    I.O$b$a r1 = new I.O$b$a
                    r0 = 2
                    r1.<init>(r0, r3)
                    java.lang.Number r2 = (java.lang.Number) r2
                    float r2 = r2.floatValue()
                    r1.f6657a = r2
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(java.lang.Float r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                    r0 = this;
                    java.lang.Number r1 = (java.lang.Number) r1
                    float r1 = r1.floatValue()
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Float r1 = java.lang.Float.valueOf(r1)
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    I.O$b$a r0 = (I.O.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    float r1 = r1.f6657a
                    r2 = 0
                    int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                    if (r1 <= 0) goto Le
                    r1 = 1
                    goto Lf
                Le:
                    r1 = 0
                Lf:
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    return r1
            }
        }

        public b(p506z0.InterfaceC7000t0<p506z0.D1<java.lang.Long>> r1, I.O r2, kotlin.coroutines.Continuation<? super I.O.b> r3) {
                r0 = this;
                r0.f6655d = r1
                r0.f6656e = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                I.O$b r0 = new I.O$b
                z0.t0<z0.D1<java.lang.Long>> r1 = r2.f6655d
                I.O r2 = r2.f6656e
                r0.<init>(r1, r2, r4)
                r0.f6654c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                I.O$b r0 = (I.O.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f6653b
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L2a
                if (r1 == r2) goto L1f
                if (r1 != r3) goto L17
                kotlin.jvm.internal.C r1 = r7.f6652a
                java.lang.Object r4 = r7.f6654c
                Nj.G r4 = (Nj.G) r4
                p020ai.r.b(r8)
                r8 = r4
                goto L3a
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1f:
                kotlin.jvm.internal.C r1 = r7.f6652a
                java.lang.Object r4 = r7.f6654c
                Nj.G r4 = (Nj.G) r4
                p020ai.r.b(r8)
                r8 = r4
                goto L50
            L2a:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.f6654c
                Nj.G r8 = (Nj.G) r8
                kotlin.jvm.internal.C r1 = new kotlin.jvm.internal.C
                r1.<init>()
                r4 = 1065353216(0x3f800000, float:1.0)
                r1.f62966a = r4
            L3a:
                I.P r4 = new I.P
                z0.t0<z0.D1<java.lang.Long>> r5 = r7.f6655d
                I.O r6 = r7.f6656e
                r4.<init>(r5, r6, r1, r8)
                r7.f6654c = r8
                r7.f6652a = r1
                r7.f6653b = r2
                java.lang.Object r4 = I.L.a(r4, r7)
                if (r4 != r0) goto L50
                goto L73
            L50:
                float r4 = r1.f62966a
                r5 = 0
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 != 0) goto L3a
                I.Q r4 = new I.Q
                r5 = 0
                r4.<init>(r8, r5)
                Qj.m0 r4 = C4.f.l(r4)
                I.O$b$a r5 = new I.O$b$a
                r6 = 0
                r5.<init>(r3, r6)
                r7.f6654c = r8
                r7.f6652a = r1
                r7.f6653b = r3
                java.lang.Object r4 = com.apple.android.music.library3.Q0.w(r4, r5, r7)
                if (r4 != r0) goto L3a
            L73:
                return r0
        }
    }

    public O() {
            r3 = this;
            r3.<init>()
            B0.c r0 = new B0.c
            r1 = 16
            I.O$a[] r1 = new I.O.a[r1]
            r2 = 0
            r0.<init>(r2, r1)
            r3.f6638a = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r3.f6639b = r0
            r0 = -9223372036854775808
            r3.f6640c = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.C0 r0 = C4.f.h(r0)
            r3.f6641d = r0
            return
    }

    public final void a(p506z0.InterfaceC6988n r7, int r8) {
            r6 = this;
            r0 = -318043801(0xffffffffed0b0967, float:-2.6893614E27)
            z0.q r7 = r7.i(r0)
            boolean r0 = r7.C(r6)
            r1 = 2
            if (r0 == 0) goto L10
            r0 = 4
            goto L11
        L10:
            r0 = r1
        L11:
            r0 = r0 | r8
            r2 = r0 & 3
            r3 = 1
            r4 = 0
            if (r2 == r1) goto L1a
            r1 = r3
            goto L1b
        L1a:
            r1 = r4
        L1b:
            r0 = r0 & r3
            boolean r0 = r7.s(r0, r1)
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r7.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            r2 = 0
            if (r0 != r1) goto L32
            z0.C0 r0 = C4.f.h(r2)
            r7.t(r0)
        L32:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            z0.C0 r3 = r6.f6641d
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L5b
            z0.C0 r3 = r6.f6639b
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L51
            goto L5b
        L51:
            r0 = -151918981(0xfffffffff6f1e67b, float:-2.4531606E33)
            r7.P(r0)
        L57:
            r7.Y(r4)
            goto L7e
        L5b:
            r3 = -144841960(0xfffffffff75de318, float:-4.5004047E33)
            r7.P(r3)
            boolean r3 = r7.C(r6)
            java.lang.Object r5 = r7.A()
            if (r3 != 0) goto L6d
            if (r5 != r1) goto L75
        L6d:
            I.O$b r5 = new I.O$b
            r5.<init>(r0, r6, r2)
            r7.t(r5)
        L75:
            oi.p r5 = (p308oi.p) r5
            p506z0.V.g(r6, r5, r7)
            goto L57
        L7b:
            r7.I()
        L7e:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L8c
            I.N r0 = new I.N
            r1 = 0
            r0.<init>(r8, r1, r6)
            r7.f85921d = r0
        L8c:
            return
    }
}
