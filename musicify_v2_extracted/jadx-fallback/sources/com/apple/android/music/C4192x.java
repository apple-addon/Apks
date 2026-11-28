package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication$observeStoreConfigChanges$1", f = "AppleMusicApplication.kt", l = {809, 809}, m = "invokeSuspend")
public final class C4192x extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.AppleMusicApplication f51674b;

    /* JADX INFO: renamed from: com.apple.android.music.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.AppleMusicApplication f51675a;

        /* JADX INFO: renamed from: com.apple.android.music.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.AppleMusicApplication$observeStoreConfigChanges$1$1", f = "AppleMusicApplication.kt", l = {823}, m = "emit")
        public static final class C0623a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public com.apple.android.music.C4192x.a f51676a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public com.apple.android.music.storeapi.model.BagConfig f51677b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f51678c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.C4192x.a<T> f51679d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f51680e;

            public C0623a(com.apple.android.music.C4192x.a<? super T> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.C4192x.a.C0623a> r2) {
                    r0 = this;
                    r0.f51679d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f51678c = r2
                    int r2 = r1.f51680e
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f51680e = r2
                    com.apple.android.music.x$a<T> r2 = r1.f51679d
                    r0 = 0
                    java.lang.Object r1 = r2.c(r0, r1)
                    return r1
            }
        }

        public a(com.apple.android.music.AppleMusicApplication r1) {
                r0 = this;
                r0.<init>()
                r0.f51675a = r1
                return
        }

        public final java.lang.Object c(com.apple.android.music.storeapi.model.BagConfig r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                r5 = this;
                boolean r0 = r7 instanceof com.apple.android.music.C4192x.a.C0623a
                if (r0 == 0) goto L13
                r0 = r7
                com.apple.android.music.x$a$a r0 = (com.apple.android.music.C4192x.a.C0623a) r0
                int r1 = r0.f51680e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f51680e = r1
                goto L18
            L13:
                com.apple.android.music.x$a$a r0 = new com.apple.android.music.x$a$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f51678c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f51680e
                r3 = 1
                if (r2 == 0) goto L33
                if (r2 != r3) goto L2b
                com.apple.android.music.storeapi.model.BagConfig r6 = r0.f51677b
                com.apple.android.music.x$a r5 = r0.f51676a
                p020ai.r.b(r7)
                goto L77
            L2b:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L33:
                p020ai.r.b(r7)
                com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.f37873Q
                java.util.Objects.toString(r6)
                java.lang.String r7 = r6.getExplicitBadgeTreatment()
                com.apple.android.music.AppleMusicApplication r2 = r5.f51675a
                java.lang.String r4 = r2.f37881c
                boolean r7 = kotlin.jvm.internal.l.c(r7, r4)
                if (r7 != 0) goto L55
                java.lang.String r7 = r6.getExplicitBadgeTreatment()
                r2.f37881c = r7
                com.apple.android.music.AppleMusicApplication.a.a()
                com.apple.android.music.utils.C4153i.q()
            L55:
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences r7 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
                boolean r2 = r6.isEnhancedAudioEnabled()
                r7.setEnhancedAudioEnabled(r2)
                ja.i0 r7 = p202ja.C5120i0.f60834a
                r0.f51676a = r5
                r0.f51677b = r6
                r0.f51680e = r3
                ja.E0 r7 = p202ja.C5120i0.h()
                java.lang.Boolean r2 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r3 = p202ja.C5120i0.f60840g
                java.lang.Object r7 = r7.e(r3, r2, r0)
                if (r7 != r1) goto L77
                return r1
            L77:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 != 0) goto Lba
                com.apple.android.music.AppleMusicApplication r5 = r5.f51675a
                com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
                if (r6 != 0) goto L86
                goto Lba
            L86:
                boolean r5 = r6.getLyricsTranslationsEnabledByDefault()
                p202ja.C5120i0.n(r5)
                boolean r5 = r6.getLyricsTransliterationsEnabledByDefault()
                p202ja.C5120i0.m(r5)
                java.lang.String r5 = r6.getLyricsLargerTextDefaultSetting()     // Catch: java.lang.IllegalArgumentException -> Lb3
                if (r5 != 0) goto L9c
                java.lang.String r5 = ""
            L9c:
                java.util.Locale r6 = java.util.Locale.getDefault()     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.String r7 = "getDefault(...)"
                kotlin.jvm.internal.l.f(r6, r7)     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.String r5 = r5.toUpperCase(r6)     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.String r6 = "toUpperCase(...)"
                kotlin.jvm.internal.l.f(r5, r6)     // Catch: java.lang.IllegalArgumentException -> Lb3
                com.apple.android.music.player.O r5 = com.apple.android.music.player.O.valueOf(r5)     // Catch: java.lang.IllegalArgumentException -> Lb3
                goto Lb5
            Lb3:
                com.apple.android.music.player.O r5 = com.apple.android.music.player.O.LYRICS
            Lb5:
                if (r5 == 0) goto Lba
                p202ja.C5120i0.k(r5)
            Lba:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }

        @Override // Qj.InterfaceC1833h
        public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                com.apple.android.music.storeapi.model.BagConfig r1 = (com.apple.android.music.storeapi.model.BagConfig) r1
                java.lang.Object r0 = r0.c(r1, r2)
                return r0
        }
    }

    public C4192x(com.apple.android.music.AppleMusicApplication r1, kotlin.coroutines.Continuation<? super com.apple.android.music.C4192x> r2) {
            r0 = this;
            r0.f51674b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.x r1 = new com.apple.android.music.x
            com.apple.android.music.AppleMusicApplication r0 = r0.f51674b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.x r0 = (com.apple.android.music.C4192x) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f51673a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r6)
            goto L44
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L18:
            p020ai.r.b(r6)
            goto L32
        L1c:
            p020ai.r.b(r6)
            lb.b r6 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r6 = r6.d()
            r5.f51673a = r3
            r1 = 0
            r4 = 0
            java.lang.Object r6 = com.apple.android.music.storeapi.stores.ConfigurationStore.bagConfigFlow$default(r6, r1, r5, r3, r4)
            if (r6 != r0) goto L32
            goto L43
        L32:
            Qj.g r6 = (Qj.InterfaceC1832g) r6
            com.apple.android.music.x$a r1 = new com.apple.android.music.x$a
            com.apple.android.music.AppleMusicApplication r3 = r5.f51674b
            r1.<init>(r3)
            r5.f51673a = r2
            java.lang.Object r5 = r6.collect(r1, r5)
            if (r5 != r0) goto L44
        L43:
            return r0
        L44:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
