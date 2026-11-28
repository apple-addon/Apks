package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication$onStoreApiInitialization$4", f = "AppleMusicApplication.kt", l = {582}, m = "invokeSuspend")
public final class A extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.AppleMusicApplication f37837b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.AppleMusicApplication f37838a;

        /* JADX INFO: renamed from: com.apple.android.music.A$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0460a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f37839a = null;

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
                    com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.AGE_VERIFICATION_EXPIRATION_DATE     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.STORE_FRONT_UPDATE     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.android.music.A.a.C0460a.f37839a = r0
                    return
            }
        }

        public a(com.apple.android.music.AppleMusicApplication r1) {
                r0 = this;
                r0.<init>()
                r0.f37838a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r4, kotlin.coroutines.Continuation r5) {
                r3 = this;
                P9.a r4 = (P9.a) r4
                com.apple.android.music.viewmodel.e r0 = r4.f15327a
                int[] r1 = com.apple.android.music.A.a.C0460a.f37839a
                int r0 = r0.ordinal()
                r0 = r1[r0]
                com.apple.android.music.AppleMusicApplication r3 = r3.f37838a
                r1 = 0
                r2 = 1
                if (r0 == r2) goto L8e
                r2 = 2
                if (r0 == r2) goto L82
                r3 = 3
                if (r0 == r3) goto L4f
                r3 = 4
                if (r0 == r3) goto L37
                com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r5 = "Unhandled filtered appEvent: "
                r3.<init>(r5)
                com.apple.android.music.viewmodel.e r4 = r4.f15327a
                r3.append(r4)
                java.lang.String r3 = r3.toString()
                java.lang.String r4 = "AppleMusicApplication"
                int r3 = android.util.Log.w(r4, r3)
                Nj.K.c(r3)
                goto L7f
            L37:
                com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
                boolean r3 = p202ja.U.c()
                android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
                boolean r4 = p202ja.U.b(r4)
                if (r3 == r4) goto L7f
                android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
                com.apple.android.music.utils.C4153i.A(r3, r4)
                goto L7f
            L4f:
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences r3 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
                java.lang.Object r4 = r4.f15328b
                boolean r5 = r4 instanceof java.lang.Long
                if (r5 == 0) goto L5c
                r1 = r4
                java.lang.Long r1 = (java.lang.Long) r1
            L5c:
                if (r1 == 0) goto L63
                long r4 = r1.longValue()
                goto L65
            L63:
                r4 = 0
            L65:
                r3.setAgeVerificationExpirationDate(r4)
                com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
                boolean r3 = p202ja.U.c()
                android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
                boolean r4 = p202ja.U.b(r4)
                if (r3 == r4) goto L7f
                android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
                com.apple.android.music.utils.C4153i.A(r3, r4)
            L7f:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L82:
                java.lang.Object r3 = com.apple.android.music.AppleMusicApplication.b(r3, r4, r5)
                fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
                if (r3 != r4) goto L8b
                return r3
            L8b:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L8e:
                boolean r4 = A.b.g()
                if (r4 == 0) goto Lea
                com.apple.android.music.AMApplicationObserver r4 = r3.f37887j
                kotlin.jvm.internal.l.d(r4)
                r4.c()
                com.apple.android.music.pushnotifications.PushNotificationsHandler.enqueueRestoreInappNotificationsJob()
                U9.d.b()
                U9.d.b()
                com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
                com.apple.android.music.pushnotifications.PushNotificationsHandler.sendRegistrationToServer(r4)
                java.lang.String r4 = "cip_code_engagementCheckInProgress"
                p202ja.a1.l(r4)
                lb.b r4 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r4 = r4.a()
                com.apple.android.music.storeapi.model.Account r4 = r4.activeAccount()
                if (r4 == 0) goto Lc6
                java.lang.String r4 = r4.getStoreFront()
                goto Lc7
            Lc6:
                r4 = r1
            Lc7:
                java.lang.String r3 = r3.f37883e
                boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
                if (r3 != 0) goto Le7
                P9.a r3 = new P9.a
                com.apple.android.music.viewmodel.e r5 = com.apple.android.music.viewmodel.e.STORE_FRONT_UPDATE
                r3.<init>(r5, r1)
                P9.f.a(r3)
                ja.c r3 = p202ja.C5107c.f60731a
                r3.getClass()
                ja.E0 r3 = p202ja.C5107c.f()
                O2.e$a<java.lang.String> r5 = p202ja.C5107c.f60755r
                r3.h(r5, r4)
            Le7:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                goto Lf7
            Lea:
                com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
                java.lang.Object r3 = r3.j(r5)
                fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
                if (r3 != r4) goto Lf5
                goto Lf7
            Lf5:
                kotlin.Unit r3 = kotlin.Unit.f62964a
            Lf7:
                fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
                if (r3 != r4) goto Lfc
                return r3
            Lfc:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public A(com.apple.android.music.AppleMusicApplication r1, kotlin.coroutines.Continuation<? super com.apple.android.music.A> r2) {
            r0 = this;
            r0.f37837b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.A r1 = new com.apple.android.music.A
            com.apple.android.music.AppleMusicApplication r0 = r0.f37837b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.A r0 = (com.apple.android.music.A) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f37836a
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
            com.apple.android.music.A$a r1 = new com.apple.android.music.A$a
            com.apple.android.music.AppleMusicApplication r3 = r4.f37837b
            r1.<init>(r3)
            r4.f37836a = r2
            com.apple.android.music.B r2 = new com.apple.android.music.B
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
