package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$switchToCastController$disposable$1$1", f = "MediaSessionManager.kt", l = {573}, m = "invokeSuspend")
public final class C3965s0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController f47067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.B f47068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3946m0 f47070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ org.json.JSONObject f47071e;

    /* JADX INFO: renamed from: com.apple.android.music.player.s0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$switchToCastController$disposable$1$1$1", f = "MediaSessionManager.kt", l = {575}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.C3946m0 f47073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController f47074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.B f47075d;

        public a(com.apple.android.music.player.C3946m0 r1, com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r2, kotlin.jvm.internal.B r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f47073b = r1
                r0.f47074c = r2
                r0.f47075d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.player.s0$a r3 = new com.apple.android.music.player.s0$a
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0 = r2.f47074c
                kotlin.jvm.internal.B r1 = r2.f47075d
                com.apple.android.music.player.m0 r2 = r2.f47073b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.s0$a r0 = (com.apple.android.music.player.C3965s0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f47072a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r4 = r3.f47074c
                r3.f47072a = r2
                com.apple.android.music.player.m0 r1 = r3.f47073b
                java.lang.Object r4 = r1.h(r4, r2, r3)
                if (r4 != r0) goto L25
                return r0
            L25:
                kotlin.jvm.internal.B r3 = r3.f47075d
                r3.f62965a = r2
                java.lang.String r3 = "m0"
                java.lang.String r4 = "switchToCastController() switch complete"
                int r3 = android.util.Log.d(r3, r4)
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r3)
                return r4
        }
    }

    public C3965s0(com.apple.android.music.player.C3946m0 r1, org.json.JSONObject r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3965s0> r3) {
            r0 = this;
            r0.f47070d = r1
            r0.f47071e = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player.s0 r2 = new com.apple.android.music.player.s0
            com.apple.android.music.player.m0 r0 = r1.f47070d
            org.json.JSONObject r1 = r1.f47071e
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.s0 r0 = (com.apple.android.music.player.C3965s0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f47069c
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            kotlin.jvm.internal.B r0 = r7.f47068b
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r7 = r7.f47067a
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L11
            goto L45
        L11:
            r8 = move-exception
            goto L57
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            p020ai.r.b(r8)
            com.apple.android.music.player.m0 r8 = r7.f47070d
            android.os.Handler r1 = r8.f46985a
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r3 = new com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            org.json.JSONObject r4 = r7.f47071e
            r3.<init>(r1, r4)
            kotlin.jvm.internal.B r1 = new kotlin.jvm.internal.B
            r1.<init>()
            Oj.d r4 = r8.f47007y     // Catch: java.lang.Throwable -> L54
            com.apple.android.music.player.s0$a r5 = new com.apple.android.music.player.s0$a     // Catch: java.lang.Throwable -> L54
            r6 = 0
            r5.<init>(r8, r3, r1, r6)     // Catch: java.lang.Throwable -> L54
            r7.f47067a = r3     // Catch: java.lang.Throwable -> L54
            r7.f47068b = r1     // Catch: java.lang.Throwable -> L54
            r7.f47069c = r2     // Catch: java.lang.Throwable -> L54
            java.lang.Object r8 = Nj.C1699g.f(r4, r5, r7)     // Catch: java.lang.Throwable -> L54
            if (r8 != r0) goto L43
            return r0
        L43:
            r0 = r1
            r7 = r3
        L45:
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: java.lang.Throwable -> L11
            r8.intValue()     // Catch: java.lang.Throwable -> L11
            boolean r8 = r0.f62965a
            if (r8 != 0) goto L51
            r7.release()
        L51:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L54:
            r8 = move-exception
            r0 = r1
            r7 = r3
        L57:
            boolean r0 = r0.f62965a
            if (r0 != 0) goto L5e
            r7.release()
        L5e:
            throw r8
    }
}
