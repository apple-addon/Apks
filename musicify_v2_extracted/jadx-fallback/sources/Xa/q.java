package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Xa.q f26161a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Qj.y0 f26162b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile com.apple.android.music.mediaapi.models.PersonalSocialProfile f26163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Qj.l0 f26164d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Qj.l0 f26165e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Zj.c f26166f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f26167g;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$1", f = "SocialProfileCache.kt", l = {115}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26168a;

        /* JADX INFO: renamed from: Xa.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0274a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final Xa.q.a.C0274a<T> f26169a = null;

            static {
                    Xa.q$a$a r0 = new Xa.q$a$a
                    r0.<init>()
                    Xa.q.a.C0274a.f26169a = r0
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    P9.a r2 = (P9.a) r2
                    Xa.q r1 = Xa.q.f26161a
                    r1.getClass()
                    lb.b r2 = D1.v.e()
                    com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
                    boolean r2 = r2.isLoggedIn()
                    r0 = 1
                    if (r2 != 0) goto L23
                    r1 = 0
                    Xa.q.f26163c = r1
                    Qj.y0 r2 = Xa.q.f26162b
                    r2.setValue(r1)
                    Xa.q.f26167g = r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    goto L30
                L23:
                    Xa.q.f26167g = r0
                    java.io.Serializable r1 = r1.b(r0, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L2e
                    goto L30
                L2e:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                L30:
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L35
                    return r1
                L35:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Xa.q$a r0 = new Xa.q$a
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Xa.q$a r0 = (Xa.q.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f26168a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L36
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                P9.f r4 = P9.f.f15333a
                r4.getClass()
                Qj.k0 r4 = P9.f.f15342j
                Xa.q$a$a<T> r1 = Xa.q.a.C0274a.f26169a
                r3.f26168a = r2
                Xa.r r2 = new Xa.r
                r2.<init>(r1)
                Qj.i0 r4 = r4.f16132a
                java.lang.Object r3 = r4.collect(r2, r3)
                if (r3 != r0) goto L31
                goto L33
            L31:
                kotlin.Unit r3 = kotlin.Unit.f62964a
            L33:
                if (r3 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Qj.InterfaceC1832g<com.apple.android.music.mediaapi.models.PersonalSocialProfile> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.y0 f26170a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f26171a;

            /* JADX INFO: renamed from: Xa.q$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$special$$inlined$map$1$2", f = "SocialProfileCache.kt", l = {50}, m = "emit")
            public static final class C0275a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f26172a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f26173b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Xa.q.b.a f26174c;

                public C0275a(Xa.q.b.a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f26174c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f26172a = r2
                        int r2 = r1.f26173b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f26173b = r2
                        Xa.q$b$a r2 = r1.f26174c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Qj.InterfaceC1833h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f26171a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof Xa.q.b.a.C0275a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Xa.q$b$a$a r0 = (Xa.q.b.a.C0275a) r0
                    int r1 = r0.f26173b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f26173b = r1
                    goto L18
                L13:
                    Xa.q$b$a$a r0 = new Xa.q$b$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f26172a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f26173b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L4a
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    com.apple.android.music.mediaapi.models.PersonalSocialProfile r5 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r5
                    r6 = 0
                    if (r5 == 0) goto L3e
                    boolean r2 = r5.isOnboarded()
                    if (r2 == 0) goto L3e
                    goto L3f
                L3e:
                    r5 = r6
                L3f:
                    r0.f26173b = r3
                    Qj.h r4 = r4.f26171a
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4a
                    return r1
                L4a:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public b(Qj.y0 r1) {
                r0 = this;
                r0.<init>()
                r0.f26170a = r1
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.models.PersonalSocialProfile> r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                Xa.q$b$a r0 = new Xa.q$b$a
                r0.<init>(r2)
                Qj.y0 r1 = r1.f26170a
                java.lang.Object r1 = r1.collect(r0, r3)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r1 != r2) goto L10
                return r1
            L10:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    static {
            Xa.q r0 = new Xa.q
            r0.<init>()
            Xa.q.f26161a = r0
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Nj.L0 r1 = Gj.p.c()
            ei.e r0 = r0.plus(r1)
            Uj.d r0 = Nj.H.a(r0)
            r1 = 0
            Qj.y0 r2 = Qj.z0.a(r1)
            Xa.q.f26162b = r2
            Qj.l0 r3 = com.apple.android.music.library3.Q0.f(r2)
            Xa.q.f26164d = r3
            Xa.q$b r3 = new Xa.q$b
            r3.<init>(r2)
            E5.c r2 = Qj.u0.a.f16218a
            Qj.l0 r2 = com.apple.android.music.library3.Q0.E(r3, r0, r2, r1)
            Xa.q.f26165e = r2
            Zj.c r2 = Zj.d.a()
            Xa.q.f26166f = r2
            r2 = 1
            Xa.q.f26167g = r2
            Xa.q$a r2 = new Xa.q$a
            r3 = 2
            r2.<init>(r3, r1)
            r3 = 3
            Nj.C1699g.c(r0, r1, r1, r2, r3)
            return
    }

    public static final void a(com.apple.android.music.storeapi.model.UserProfile r5) {
            r0 = 0
            r1 = 1
            if (r5 == 0) goto Lc
            boolean r2 = r5.isOnBoarded()
            if (r2 != r1) goto Lc
            r2 = r1
            goto Ld
        Lc:
            r2 = r0
        Ld:
            Xa.q r3 = Xa.q.f26161a
            r3.getClass()
            boolean r3 = p202ja.T0.i()
            if (r2 == r3) goto L1a
            r3 = r1
            goto L1b
        L1a:
            r3 = r0
        L1b:
            p202ja.T0.m(r2)
            if (r3 == 0) goto L2b
            P9.a r2 = new P9.a
            com.apple.android.music.viewmodel.e r3 = com.apple.android.music.viewmodel.e.SOCIAL_ONBOARDED_CHANGED
            r4 = 0
            r2.<init>(r3, r4)
            P9.f.a(r2)
        L2b:
            if (r5 == 0) goto L3b
            java.lang.String r2 = r5.getSocialProfileId()
            if (r2 == 0) goto L3b
            int r2 = r2.length()
            if (r2 <= 0) goto L3b
            r2 = r1
            goto L3c
        L3b:
            r2 = r0
        L3c:
            p202ja.T0.l(r2)
            if (r5 == 0) goto L48
            boolean r2 = r5.isOnboardingBlocked()
            if (r2 != r1) goto L48
            r0 = r1
        L48:
            p202ja.T0.k(r0)
            Xa.q.f26167g = r1
            if (r5 == 0) goto L5a
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r0 = r0.i()
            r0.addProfile(r5)
        L5a:
            return
    }

    public static java.lang.Object d(java.util.Map r3, p150gi.i r4) {
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Xa.w r1 = new Xa.w
            r2 = 0
            r1.<init>(r3, r2)
            java.lang.Object r3 = Nj.C1699g.f(r0, r1, r4)
            return r3
    }

    public final java.io.Serializable b(boolean r7, kotlin.coroutines.Continuation r8) {
            r6 = this;
            boolean r0 = r8 instanceof Xa.s
            if (r0 == 0) goto L13
            r0 = r8
            Xa.s r0 = (Xa.s) r0
            int r1 = r0.f26183e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26183e = r1
            goto L18
        L13:
            Xa.s r0 = new Xa.s
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.f26181c
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f26183e
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L40
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            Zj.a r7 = r0.f26180b
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L2d
            goto L69
        L2d:
            r6 = move-exception
            goto L73
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            boolean r7 = r0.f26179a
            Zj.a r1 = r0.f26180b
            p020ai.r.b(r6)
            r6 = r1
            goto L52
        L40:
            p020ai.r.b(r6)
            Zj.c r6 = Xa.q.f26166f
            r0.f26180b = r6
            r0.f26179a = r7
            r0.f26183e = r3
            java.lang.Object r1 = r6.a(r0)
            if (r1 != r8) goto L52
            goto L65
        L52:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L6f
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L6f
            Xa.u r3 = new Xa.u     // Catch: java.lang.Throwable -> L6f
            r3.<init>(r7, r4)     // Catch: java.lang.Throwable -> L6f
            r0.f26180b = r6     // Catch: java.lang.Throwable -> L6f
            r0.f26183e = r2     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r7 = Nj.C1699g.f(r1, r3, r0)     // Catch: java.lang.Throwable -> L6f
            if (r7 != r8) goto L66
        L65:
            return r8
        L66:
            r5 = r7
            r7 = r6
            r6 = r5
        L69:
            com.apple.android.music.mediaapi.models.PersonalSocialProfile r6 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r6     // Catch: java.lang.Throwable -> L2d
            r7.b(r4)
            return r6
        L6f:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L73:
            r7.b(r4)
            throw r6
    }

    public final java.lang.Object c(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof Xa.v
            if (r0 == 0) goto L13
            r0 = r5
            Xa.v r0 = (Xa.v) r0
            int r1 = r0.f26191d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26191d = r1
            goto L18
        L13:
            Xa.v r0 = new Xa.v
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f26189b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f26191d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            Xa.q r4 = r0.f26188a
            p020ai.r.b(r5)     // Catch: java.util.concurrent.CancellationException -> L3f java.lang.Exception -> L41
            goto L4a
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r5)
            r0.f26188a = r4     // Catch: java.util.concurrent.CancellationException -> L3f java.lang.Exception -> L41
            r0.f26191d = r3     // Catch: java.util.concurrent.CancellationException -> L3f java.lang.Exception -> L41
            java.io.Serializable r4 = r4.b(r3, r0)     // Catch: java.util.concurrent.CancellationException -> L3f java.lang.Exception -> L41
            if (r4 != r1) goto L4a
            return r1
        L3f:
            r4 = move-exception
            goto L4d
        L41:
            V.b0 r5 = new V.b0
            r0 = 1
            r5.<init>(r0)
            C3.C0984b.i(r4, r5)
        L4a:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L4d:
            throw r4
    }
}
