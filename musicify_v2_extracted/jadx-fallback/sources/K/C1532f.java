package K;

/* JADX INFO: renamed from: K.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", f = "Clickable.kt", l = {1750, 1752, 1759, 1760, 1770}, m = "invokeSuspend", v = 1)
public final class C1532f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f9660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O.E0 f9661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f9662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q.k f9663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ K.AbstractC1526c f9664g;

    /* JADX INFO: renamed from: K.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1", f = "Clickable.kt", l = {1744, 1747}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Q.m.b f9665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ K.AbstractC1526c f9667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f9668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Q.k f9669e;

        public a(K.AbstractC1526c r1, long r2, Q.k r4, kotlin.coroutines.Continuation<? super K.C1532f.a> r5) {
                r0 = this;
                r0.f9667c = r1
                r0.f9668d = r2
                r0.f9669e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                K.f$a r0 = new K.f$a
                long r2 = r6.f9668d
                Q.k r4 = r6.f9669e
                K.c r1 = r6.f9667c
                r5 = r8
                r0.<init>(r1, r2, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                K.f$a r0 = (K.C1532f.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f9666b
                K.c r2 = r7.f9667c
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                Q.m$b r7 = r7.f9665a
                p020ai.r.b(r8)
                goto L49
            L14:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1c:
                p020ai.r.b(r8)
                goto L34
            L20:
                p020ai.r.b(r8)
                boolean r8 = r2.w2()
                if (r8 == 0) goto L34
                long r5 = K.W.f9555a
                r7.f9666b = r4
                java.lang.Object r8 = Nj.S.b(r5, r7)
                if (r8 != r0) goto L34
                goto L47
            L34:
                Q.m$b r8 = new Q.m$b
                long r4 = r7.f9668d
                r8.<init>(r4)
                r7.f9665a = r8
                r7.f9666b = r3
                Q.k r1 = r7.f9669e
                java.lang.Object r7 = r1.b(r8, r7)
                if (r7 != r0) goto L48
            L47:
                return r0
            L48:
                r7 = r8
            L49:
                r2.f9594d0 = r7
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public C1532f(O.E0 r1, long r2, Q.k r4, K.AbstractC1526c r5, kotlin.coroutines.Continuation<? super K.C1532f> r6) {
            r0 = this;
            r0.f9661d = r1
            r0.f9662e = r2
            r0.f9663f = r4
            r0.f9664g = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            K.f r0 = new K.f
            Q.k r4 = r7.f9663f
            K.c r5 = r7.f9664g
            O.E0 r1 = r7.f9661d
            long r2 = r7.f9662e
            r6 = r9
            r0.<init>(r1, r2, r4, r5, r6)
            r0.f9660c = r8
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K.f r0 = (K.C1532f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9659b
            r3 = 3
            r4 = 0
            K.c r5 = r0.f9664g
            r6 = 5
            r7 = 4
            r8 = 2
            r9 = 1
            Q.k r10 = r0.f9663f
            if (r2 == 0) goto L43
            if (r2 == r9) goto L39
            if (r2 == r8) goto L33
            if (r2 == r3) goto L2a
            if (r2 == r7) goto L25
            if (r2 != r6) goto L1d
            goto L25
        L1d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L25:
            p020ai.r.b(r18)
            goto Lc3
        L2a:
            java.lang.Object r2 = r0.f9660c
            Q.m$c r2 = (Q.m.c) r2
            p020ai.r.b(r18)
            goto L9c
        L33:
            boolean r2 = r0.f9658a
            p020ai.r.b(r18)
            goto L82
        L39:
            java.lang.Object r2 = r0.f9660c
            Nj.r0 r2 = (Nj.InterfaceC1721r0) r2
            p020ai.r.b(r18)
            r9 = r18
            goto L68
        L43:
            p020ai.r.b(r18)
            java.lang.Object r2 = r0.f9660c
            Nj.G r2 = (Nj.G) r2
            K.f$a r11 = new K.f$a
            K.c r12 = r0.f9664g
            long r13 = r0.f9662e
            Q.k r15 = r0.f9663f
            r16 = 0
            r11.<init>(r12, r13, r15, r16)
            Nj.J0 r2 = Nj.C1699g.c(r2, r4, r4, r11, r3)
            r0.f9660c = r2
            r0.f9659b = r9
            O.E0 r9 = r0.f9661d
            java.lang.Object r9 = r9.m0(r0)
            if (r9 != r1) goto L68
            goto Lc2
        L68:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            boolean r11 = r2.isActive()
            if (r11 == 0) goto La7
            r0.f9660c = r4
            r0.f9658a = r9
            r0.f9659b = r8
            java.lang.Object r2 = Nj.C1727u0.g(r2, r0)
            if (r2 != r1) goto L81
            goto Lc2
        L81:
            r2 = r9
        L82:
            if (r2 == 0) goto Lc3
            Q.m$b r2 = new Q.m$b
            long r8 = r0.f9662e
            r2.<init>(r8)
            Q.m$c r6 = new Q.m$c
            r6.<init>(r2)
            r0.f9660c = r6
            r0.f9659b = r3
            java.lang.Object r2 = r10.b(r2, r0)
            if (r2 != r1) goto L9b
            goto Lc2
        L9b:
            r2 = r6
        L9c:
            r0.f9660c = r4
            r0.f9659b = r7
            java.lang.Object r0 = r10.b(r2, r0)
            if (r0 != r1) goto Lc3
            goto Lc2
        La7:
            Q.m$b r2 = r5.f9594d0
            if (r2 == 0) goto Lc3
            if (r9 == 0) goto Lb3
            Q.m$c r3 = new Q.m$c
            r3.<init>(r2)
            goto Lb8
        Lb3:
            Q.m$a r3 = new Q.m$a
            r3.<init>(r2)
        Lb8:
            r0.f9660c = r4
            r0.f9659b = r6
            java.lang.Object r0 = r10.b(r3, r0)
            if (r0 != r1) goto Lc3
        Lc2:
            return r1
        Lc3:
            r5.f9594d0 = r4
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
