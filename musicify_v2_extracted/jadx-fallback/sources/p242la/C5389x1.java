package p242la;

/* JADX INFO: renamed from: la.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5389x1 implements p154h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f64228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f64229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.G f64230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U.L f64231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f64232e;

    /* JADX INFO: renamed from: la.x1$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1", f = "ArtistScrollEffects.kt", l = {327}, m = "onPostFling-RZ2iAVY")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f64233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p242la.C5389x1 f64234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f64235c;

        public a(p242la.C5389x1 r1, p150gi.c r2) {
                r0 = this;
                r0.f64234b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                r6.f64233a = r7
                int r7 = r6.f64235c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r7 = r7 | r0
                r6.f64235c = r7
                r1 = 0
                r3 = 0
                la.x1 r0 = r6.f64234b
                r5 = r6
                java.lang.Object r6 = r0.z(r1, r3, r5)
                return r6
        }
    }

    /* JADX INFO: renamed from: la.x1$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1$onPostScroll$1", f = "ArtistScrollEffects.kt", l = {300}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f64237b;

        public b(I.C1231c<java.lang.Float, I.C1255o> r1, kotlin.coroutines.Continuation<? super p242la.C5389x1.b> r2) {
                r0 = this;
                r0.f64237b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                la.x1$b r1 = new la.x1$b
                I.c<java.lang.Float, I.o> r0 = r0.f64237b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                la.x1$b r0 = (p242la.C5389x1.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f64236a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L36
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                r8 = r2
                java.lang.Float r2 = new java.lang.Float
                r1 = 0
                r2.<init>(r1)
                r3 = 5
                r4 = 0
                r5 = 1153138688(0x44bb8000, float:1500.0)
                I.l0 r3 = I.C1251m.e(r1, r5, r4, r3)
                r7.f64236a = r8
                r6 = 12
                I.c<java.lang.Float, I.o> r1 = r7.f64237b
                r5 = r7
                java.lang.Object r7 = I.C1231c.c(r1, r2, r3, r4, r5, r6)
                if (r7 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: la.x1$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1$onPostScroll$2", f = "ArtistScrollEffects.kt", l = {310}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f64239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f64240c;

        public c(I.C1231c<java.lang.Float, I.C1255o> r1, float r2, kotlin.coroutines.Continuation<? super p242la.C5389x1.c> r3) {
                r0 = this;
                r0.f64239b = r1
                r0.f64240c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                la.x1$c r2 = new la.x1$c
                I.c<java.lang.Float, I.o> r0 = r1.f64239b
                float r1 = r1.f64240c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                la.x1$c r0 = (p242la.C5389x1.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f64238a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2a
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Float r4 = new java.lang.Float
                float r1 = r3.f64240c
                r4.<init>(r1)
                r3.f64238a = r2
                I.c<java.lang.Float, I.o> r1 = r3.f64239b
                java.lang.Object r3 = r1.e(r4, r3)
                if (r3 != r0) goto L2a
                return r0
            L2a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: la.x1$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1", f = "ArtistScrollEffects.kt", l = {319}, m = "onPreFling-QWom1Mo")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f64241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p242la.C5389x1 f64242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f64243c;

        public d(p242la.C5389x1 r1, p150gi.c r2) {
                r0 = this;
                r0.f64242b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f64241a = r3
                int r3 = r2.f64243c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f64243c = r3
                la.x1 r3 = r2.f64242b
                r0 = 0
                java.lang.Object r2 = r3.F1(r0, r2)
                return r2
        }
    }

    /* JADX INFO: renamed from: la.x1$e */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1$onPreScroll$1", f = "ArtistScrollEffects.kt", l = {287}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f64245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f64246c;

        public e(I.C1231c<java.lang.Float, I.C1255o> r1, float r2, kotlin.coroutines.Continuation<? super p242la.C5389x1.e> r3) {
                r0 = this;
                r0.f64245b = r1
                r0.f64246c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                la.x1$e r2 = new la.x1$e
                I.c<java.lang.Float, I.o> r0 = r1.f64245b
                float r1 = r1.f64246c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                la.x1$e r0 = (p242la.C5389x1.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f64244a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2a
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Float r4 = new java.lang.Float
                float r1 = r3.f64246c
                r4.<init>(r1)
                r3.f64244a = r2
                I.c<java.lang.Float, I.o> r1 = r3.f64245b
                java.lang.Object r3 = r1.e(r4, r3)
                if (r3 != r0) goto L2a
                return r0
            L2a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public C5389x1(I.C1231c<java.lang.Float, I.C1255o> r1, Nj.G r2, U.L r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f64229b = r1
            r0.f64230c = r2
            r0.f64231d = r3
            r0.f64232e = r4
            java.lang.Object r1 = r1.d()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r0.f64228a = r1
            return
    }

    @Override // p154h1.a
    public final java.lang.Object F1(long r7, kotlin.coroutines.Continuation<? super O1.s> r9) {
            r6 = this;
            boolean r7 = r9 instanceof p242la.C5389x1.d
            if (r7 == 0) goto L14
            r7 = r9
            la.x1$d r7 = (p242la.C5389x1.d) r7
            int r8 = r7.f64243c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r8 & r0
            if (r1 == 0) goto L14
            int r8 = r8 - r0
            r7.f64243c = r8
        L12:
            r4 = r7
            goto L1c
        L14:
            la.x1$d r7 = new la.x1$d
            gi.c r9 = (p150gi.c) r9
            r7.<init>(r6, r9)
            goto L12
        L1c:
            java.lang.Object r7 = r4.f64241a
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r9 = r4.f64243c
            r0 = 1
            if (r9 == 0) goto L33
            if (r9 != r0) goto L2b
            p020ai.r.b(r7)
            goto L5b
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p020ai.r.b(r7)
            float r7 = r6.f64228a
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto L5b
            r6.f64228a = r9
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r9)
            r7 = 5
            r2 = 0
            r3 = 1153138688(0x44bb8000, float:1500.0)
            I.l0 r2 = I.C1251m.e(r9, r3, r2, r7)
            r4.f64243c = r0
            r3 = 0
            r5 = 12
            I.c<java.lang.Float, I.o> r0 = r6.f64229b
            java.lang.Object r6 = I.C1231c.c(r0, r1, r2, r3, r4, r5)
            if (r6 != r8) goto L5b
            return r8
        L5b:
            O1.s r6 = new O1.s
            r7 = 0
            r6.<init>(r7)
            return r6
    }

    @Override // p154h1.a
    public final long V(int r6, long r7) {
            r5 = this;
            float r6 = r5.f64228a
            r0 = 0
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 <= 0) goto L49
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r7 & r1
            int r6 = (int) r6
            float r7 = java.lang.Float.intBitsToFloat(r6)
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L49
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r7 = r5.f64228a
            float r8 = -r7
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 >= 0) goto L23
            r6 = r8
        L23:
            float r7 = r7 + r6
            int r8 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r8 >= 0) goto L29
            r7 = r0
        L29:
            r5.f64228a = r7
            la.x1$e r8 = new la.x1$e
            I.c<java.lang.Float, I.o> r3 = r5.f64229b
            r4 = 0
            r8.<init>(r3, r7, r4)
            r7 = 3
            Nj.G r5 = r5.f64230c
            Nj.C1699g.c(r5, r4, r4, r8, r7)
            int r5 = java.lang.Float.floatToRawIntBits(r0)
            long r7 = (long) r5
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            r0 = 32
            long r7 = r7 << r0
            long r5 = r5 & r1
            long r5 = r5 | r7
            return r5
        L49:
            r5 = 0
            return r5
    }

    @Override // p154h1.a
    public final long w0(int r8, long r9, long r11) {
            r7 = this;
            r9 = 2
            Nj.G r10 = r7.f64230c
            r0 = 3
            r1 = 0
            r2 = 0
            I.c<java.lang.Float, I.o> r4 = r7.f64229b
            r5 = 0
            if (r8 != r9) goto L1d
            float r8 = r7.f64228a
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 <= 0) goto L1d
            r7.f64228a = r5
            la.x1$b r7 = new la.x1$b
            r7.<init>(r4, r1)
            Nj.C1699g.c(r10, r1, r1, r7, r0)
            return r2
        L1d:
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r8
            int r11 = (int) r11
            float r12 = java.lang.Float.intBitsToFloat(r11)
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 <= 0) goto L6a
            U.L r12 = r7.f64231d
            int r6 = r12.h()
            if (r6 != 0) goto L6a
            int r12 = r12.i()
            if (r12 != 0) goto L6a
            float r12 = r7.f64228a
            float r2 = java.lang.Float.intBitsToFloat(r11)
            r3 = 1053609165(0x3ecccccd, float:0.4)
            float r2 = r2 * r3
            float r2 = r2 + r12
            float r12 = r7.f64232e
            float r12 = p425ui.j.g(r2, r5, r12)
            r7.f64228a = r12
            la.x1$c r7 = new la.x1$c
            r7.<init>(r4, r12, r1)
            Nj.C1699g.c(r10, r1, r1, r7, r0)
            float r7 = java.lang.Float.intBitsToFloat(r11)
            int r10 = java.lang.Float.floatToRawIntBits(r5)
            long r10 = (long) r10
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r0 = (long) r7
            r7 = 32
            long r10 = r10 << r7
            long r7 = r0 & r8
            long r7 = r7 | r10
            return r7
        L6a:
            return r2
    }

    @Override // p154h1.a
    public final java.lang.Object z(long r7, long r9, kotlin.coroutines.Continuation<? super O1.s> r11) {
            r6 = this;
            boolean r7 = r11 instanceof p242la.C5389x1.a
            if (r7 == 0) goto L14
            r7 = r11
            la.x1$a r7 = (p242la.C5389x1.a) r7
            int r8 = r7.f64235c
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            r10 = r8 & r9
            if (r10 == 0) goto L14
            int r8 = r8 - r9
            r7.f64235c = r8
        L12:
            r4 = r7
            goto L1c
        L14:
            la.x1$a r7 = new la.x1$a
            gi.c r11 = (p150gi.c) r11
            r7.<init>(r6, r11)
            goto L12
        L1c:
            java.lang.Object r7 = r4.f64233a
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r9 = r4.f64235c
            r10 = 1
            if (r9 == 0) goto L33
            if (r9 != r10) goto L2b
            p020ai.r.b(r7)
            goto L5b
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p020ai.r.b(r7)
            float r7 = r6.f64228a
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto L5b
            r6.f64228a = r9
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r9)
            r7 = 5
            r11 = 0
            r0 = 1153138688(0x44bb8000, float:1500.0)
            I.l0 r2 = I.C1251m.e(r9, r0, r11, r7)
            r4.f64235c = r10
            r3 = 0
            r5 = 12
            I.c<java.lang.Float, I.o> r0 = r6.f64229b
            java.lang.Object r6 = I.C1231c.c(r0, r1, r2, r3, r4, r5)
            if (r6 != r8) goto L5b
            return r8
        L5b:
            O1.s r6 = new O1.s
            r7 = 0
            r6.<init>(r7)
            return r6
    }
}
