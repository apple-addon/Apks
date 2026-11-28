package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.OffersBaseFragment$listenToAppEvents$1", f = "OffersBaseFragment.kt", l = {127}, m = "invokeSuspend")
public final class C3380n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.AbstractC3382p f40257b;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.AbstractC3382p f40258a;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0486a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f40259a = null;

            static {
                    com.apple.android.music.viewmodel.e[] r0 = com.apple.android.music.viewmodel.e.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.commerce.fragments.C3380n.a.C0486a.f40259a = r0
                    return
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.n$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.commerce.fragments.OffersBaseFragment$listenToAppEvents$1$2", f = "OffersBaseFragment.kt", l = {134}, m = "emit")
        public static final class b extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public com.apple.android.music.commerce.fragments.C3380n.a f40260a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f40261b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.commerce.fragments.C3380n.a<T> f40262c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f40263d;

            public b(com.apple.android.music.commerce.fragments.C3380n.a<? super T> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.C3380n.a.b> r2) {
                    r0 = this;
                    r0.f40262c = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f40261b = r2
                    int r2 = r1.f40263d
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f40263d = r2
                    com.apple.android.music.commerce.fragments.n$a<T> r2 = r1.f40262c
                    r0 = 0
                    java.lang.Object r1 = r2.c(r0, r1)
                    return r1
            }
        }

        public a(com.apple.android.music.commerce.fragments.AbstractC3382p r1) {
                r0 = this;
                r0.<init>()
                r0.f40258a = r1
                return
        }

        public final java.lang.Object c(P9.a r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                r6 = this;
                boolean r0 = r8 instanceof com.apple.android.music.commerce.fragments.C3380n.a.b
                if (r0 == 0) goto L13
                r0 = r8
                com.apple.android.music.commerce.fragments.n$a$b r0 = (com.apple.android.music.commerce.fragments.C3380n.a.b) r0
                int r1 = r0.f40263d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f40263d = r1
                goto L18
            L13:
                com.apple.android.music.commerce.fragments.n$a$b r0 = new com.apple.android.music.commerce.fragments.n$a$b
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.f40261b
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f40263d
                r3 = 1
                if (r2 == 0) goto L32
                if (r2 != r3) goto L2a
                com.apple.android.music.commerce.fragments.n$a r6 = r0.f40260a
                p020ai.r.b(r8)
                goto La4
            L2a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L32:
                p020ai.r.b(r8)
                com.apple.android.music.viewmodel.e r8 = r7.f15327a
                int[] r2 = com.apple.android.music.commerce.fragments.C3380n.a.C0486a.f40259a
                int r8 = r8.ordinal()
                r8 = r2[r8]
                com.apple.android.music.commerce.fragments.p r2 = r6.f40258a
                r4 = 2
                java.lang.String r5 = r2.f40268a
                if (r8 == r3) goto L8e
                if (r8 == r4) goto L60
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r8 = "listenToAppEvents: unhandled event "
                r6.<init>(r8)
                com.apple.android.music.viewmodel.e r7 = r7.f15327a
                r6.append(r7)
                java.lang.String r6 = r6.toString()
                int r6 = android.util.Log.w(r5, r6)
                Nj.K.c(r6)
                goto Lb3
            L60:
                java.lang.Object r6 = r7.f15328b
                java.lang.String r7 = "null cannot be cast to non-null type com.apple.android.music.notifications.SubscriptionStatusData"
                kotlin.jvm.internal.l.e(r6, r7)
                P9.i r6 = (P9.i) r6
                boolean r7 = r2.h1(r6)
                if (r7 != 0) goto L8a
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r6 = r6.f15358c
                com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r6 = r6.getMusic()
                if (r6 == 0) goto L7c
                com.apple.android.music.model.subscription.MusicStatus r6 = com.apple.android.music.model.subscription.MusicEnumsKt.toMusicStatus(r6)
                goto L7d
            L7c:
                r6 = 0
            L7d:
                com.apple.android.music.model.subscription.MusicStatus r7 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
                if (r6 != r7) goto L86
                r6 = 3
                com.apple.android.music.commerce.fragments.AbstractC3382p.d1(r2, r6)
                goto Lb3
            L86:
                r2.k1()
                goto Lb3
            L8a:
                r2.k1()
                goto Lb3
            L8e:
                boolean r7 = A.b.g()
                if (r7 == 0) goto Laa
                Qb.a r7 = Qb.a.f15781a
                r0.f40260a = r6
                r0.f40263d = r3
                r7.getClass()
                java.lang.Object r7 = Qb.a.d(r7, r3, r0, r4)
                if (r7 != r1) goto La4
                return r1
            La4:
                com.apple.android.music.commerce.fragments.p r6 = r6.f40258a
                r6.onSignInSuccessful()
                goto Lb3
            Laa:
                java.lang.String r6 = " listenToAppEvents: not logged in"
                int r6 = android.util.Log.d(r5, r6)
                Nj.K.c(r6)
            Lb3:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }

        @Override // Qj.InterfaceC1833h
        public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                P9.a r1 = (P9.a) r1
                java.lang.Object r0 = r0.c(r1, r2)
                return r0
        }
    }

    public C3380n(com.apple.android.music.commerce.fragments.AbstractC3382p r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.C3380n> r2) {
            r0 = this;
            r0.f40257b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.commerce.fragments.n r1 = new com.apple.android.music.commerce.fragments.n
            com.apple.android.music.commerce.fragments.p r0 = r0.f40257b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.fragments.n r0 = (com.apple.android.music.commerce.fragments.C3380n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f40256a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L3b
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            P9.f r5 = P9.f.f15333a
            r5.getClass()
            Qj.k0 r5 = P9.f.f15342j
            com.apple.android.music.commerce.fragments.n$a r1 = new com.apple.android.music.commerce.fragments.n$a
            com.apple.android.music.commerce.fragments.p r3 = r4.f40257b
            r1.<init>(r3)
            r4.f40256a = r2
            com.apple.android.music.commerce.fragments.o r2 = new com.apple.android.music.commerce.fragments.o
            r2.<init>(r1)
            Qj.i0 r5 = r5.f16132a
            java.lang.Object r4 = r5.collect(r2, r4)
            if (r4 != r0) goto L36
            goto L38
        L36:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L38:
            if (r4 != r0) goto L3b
            return r0
        L3b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
