package W;

/* JADX INFO: renamed from: W.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2644h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Nj.J0 f24509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I.C1253n<java.lang.Float, I.C1255o> f24510b;

    /* JADX INFO: renamed from: W.h0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutScrollDeltaBetweenPasses$updateScrollDeltaForApproach$2$1", f = "LazyLayoutScrollDeltaBetweenPasses.kt", l = {79}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ W.C2644h0 f24512b;

        public a(W.C2644h0 r1, kotlin.coroutines.Continuation<? super W.C2644h0.a> r2) {
                r0 = this;
                r0.f24512b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                W.h0$a r1 = new W.h0$a
                W.h0 r0 = r0.f24512b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                W.h0$a r0 = (W.C2644h0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f24511a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r11)
                goto L3d
            Ld:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L15:
                p020ai.r.b(r11)
                W.h0 r11 = r10.f24512b
                I.n<java.lang.Float, I.o> r3 = r11.f24510b
                java.lang.Float r4 = new java.lang.Float
                r11 = 0
                r4.<init>(r11)
                java.lang.Float r1 = new java.lang.Float
                r5 = 1056964608(0x3f000000, float:0.5)
                r1.<init>(r5)
                r5 = 1137180672(0x43c80000, float:400.0)
                I.l0 r5 = I.C1251m.e(r11, r5, r1, r2)
                r10.f24511a = r2
                r7 = 0
                r9 = 8
                r6 = 1
                r8 = r10
                java.lang.Object r10 = I.C1269v0.f(r3, r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L3d
                return r0
            L3d:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    public C2644h0() {
            r9 = this;
            r9.<init>()
            I.T0 r1 = I.i1.f6768a
            r0 = 0
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
            I.n r0 = new I.n
            oi.l<T, V extends I.s> r3 = r1.f6679a
            java.lang.Object r3 = r3.invoke(r2)
            I.s r3 = (I.AbstractC1262s) r3
            r6 = -9223372036854775808
            r8 = 0
            r4 = -9223372036854775808
            r0.<init>(r1, r2, r3, r4, r6, r8)
            r9.f24510b = r0
            return
    }

    public final void a(float r7, O1.c r8, Nj.G r9) {
            r6 = this;
            float r0 = W.C2646i0.f24516a
            float r8 = r8.A1(r0)
            int r8 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r8 > 0) goto Lb
            return
        Lb:
            M0.g r8 = M0.g.a.a()
            r0 = 0
            if (r8 == 0) goto L17
            oi.l r1 = r8.e()
            goto L18
        L17:
            r1 = r0
        L18:
            M0.g r2 = M0.g.a.b(r8)
            I.n<java.lang.Float, I.o> r3 = r6.f24510b     // Catch: java.lang.Throwable -> L42
            z0.C0 r3 = r3.f6803b     // Catch: java.lang.Throwable -> L42
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L42
            java.lang.Number r3 = (java.lang.Number) r3     // Catch: java.lang.Throwable -> L42
            float r3 = r3.floatValue()     // Catch: java.lang.Throwable -> L42
            Nj.J0 r4 = r6.f24509a     // Catch: java.lang.Throwable -> L42
            if (r4 == 0) goto L31
            r4.a(r0)     // Catch: java.lang.Throwable -> L42
        L31:
            I.n<java.lang.Float, I.o> r4 = r6.f24510b     // Catch: java.lang.Throwable -> L42
            boolean r5 = r4.f6807f     // Catch: java.lang.Throwable -> L42
            if (r5 == 0) goto L44
            float r3 = r3 - r7
            r7 = 30
            r5 = 0
            I.n r7 = Gj.p.e(r4, r3, r5, r7)     // Catch: java.lang.Throwable -> L42
            r6.f24510b = r7     // Catch: java.lang.Throwable -> L42
            goto L54
        L42:
            r6 = move-exception
            goto L66
        L44:
            I.n r3 = new I.n     // Catch: java.lang.Throwable -> L42
            I.T0 r4 = I.i1.f6768a     // Catch: java.lang.Throwable -> L42
            float r7 = -r7
            java.lang.Float r7 = java.lang.Float.valueOf(r7)     // Catch: java.lang.Throwable -> L42
            r5 = 60
            r3.<init>(r4, r7, r0, r5)     // Catch: java.lang.Throwable -> L42
            r6.f24510b = r3     // Catch: java.lang.Throwable -> L42
        L54:
            W.h0$a r7 = new W.h0$a     // Catch: java.lang.Throwable -> L42
            r7.<init>(r6, r0)     // Catch: java.lang.Throwable -> L42
            r3 = 3
            Nj.J0 r7 = Nj.C1699g.c(r9, r0, r0, r7, r3)     // Catch: java.lang.Throwable -> L42
            r6.f24509a = r7     // Catch: java.lang.Throwable -> L42
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L42
            M0.g.a.d(r8, r2, r1)
            return
        L66:
            M0.g.a.d(r8, r2, r1)
            throw r6
    }
}
