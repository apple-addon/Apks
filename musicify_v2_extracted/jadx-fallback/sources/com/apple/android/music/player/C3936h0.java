package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$removeCurrentItemFromLibrary$1", f = "MediaSessionCallbacks.kt", l = {796, 798}, m = "invokeSuspend")
public final class C3936h0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3891e0 f46943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.playback.model.PlayerMediaItem f46944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary f46945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M6.d f46946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ J4.C1452q2 f46947f;

    /* JADX INFO: renamed from: com.apple.android.music.player.h0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$removeCurrentItemFromLibrary$1$2", f = "MediaSessionCallbacks.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.C3891e0 f46948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ J4.C1452q2 f46949b;

        public a(com.apple.android.music.player.C3891e0 r1, J4.C1452q2 r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3936h0.a> r3) {
                r0 = this;
                r0.f46948a = r1
                r0.f46949b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.h0$a r2 = new com.apple.android.music.player.h0$a
                com.apple.android.music.player.e0 r0 = r1.f46948a
                J4.q2 r1 = r1.f46949b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.h0$a r0 = (com.apple.android.music.player.C3936h0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                I.d1 r2 = new I.d1
                r0 = 6
                r2.<init>(r0)
                com.apple.android.music.player.e0 r0 = r1.f46948a
                J4.q2 r1 = r1.f46949b
                r0.t(r1, r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C3936h0(J4.C1452q2 r1, M6.d r2, com.apple.android.medialibrary.library.MediaLibrary r3, com.apple.android.music.playback.model.PlayerMediaItem r4, com.apple.android.music.player.C3891e0 r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f46943b = r5
            r0.f46944c = r4
            r0.f46945d = r3
            r0.f46946e = r2
            r0.f46947f = r1
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.player.h0 r0 = new com.apple.android.music.player.h0
            M6.d r2 = r7.f46946e
            J4.q2 r1 = r7.f46947f
            com.apple.android.music.player.e0 r5 = r7.f46943b
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r7.f46944c
            com.apple.android.medialibrary.library.MediaLibrary r3 = r7.f46945d
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.h0 r0 = (com.apple.android.music.player.C3936h0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f46942a
            com.apple.android.music.player.e0 r2 = r6.f46943b
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L54
            goto L58
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L54
            goto L3a
        L1e:
            p020ai.r.b(r7)
            com.apple.android.music.player.m0 r7 = r2.f46374a     // Catch: java.lang.Exception -> L54
            java.lang.String r1 = "com.apple.android.music.playback.metadata.LIKE_STATE"
            r7.e(r1)     // Catch: java.lang.Exception -> L54
            com.apple.android.medialibrary.library.MediaLibrary r7 = r6.f46945d     // Catch: java.lang.Exception -> L54
            M6.d r1 = r6.f46946e     // Catch: java.lang.Exception -> L54
            r6.f46942a = r4     // Catch: java.lang.Exception -> L54
            r4 = 0
            zh.m r7 = r7.m(r1, r4)     // Catch: java.lang.Exception -> L54
            java.lang.Object r7 = com.apple.android.music.utils.P0.a(r7, r6)     // Catch: java.lang.Exception -> L54
            if (r7 != r0) goto L3a
            goto L53
        L3a:
            com.apple.android.music.playback.model.PlayerMediaItem r7 = r6.f46944c     // Catch: java.lang.Exception -> L54
            r7.getTitle()     // Catch: java.lang.Exception -> L54
            com.apple.android.music.player.m0 r7 = r2.f46374a     // Catch: java.lang.Exception -> L54
            Oj.d r7 = r7.f47007y     // Catch: java.lang.Exception -> L54
            com.apple.android.music.player.h0$a r1 = new com.apple.android.music.player.h0$a     // Catch: java.lang.Exception -> L54
            J4.q2 r4 = r6.f46947f     // Catch: java.lang.Exception -> L54
            r5 = 0
            r1.<init>(r2, r4, r5)     // Catch: java.lang.Exception -> L54
            r6.f46942a = r3     // Catch: java.lang.Exception -> L54
            java.lang.Object r6 = Nj.C1699g.f(r7, r1, r6)     // Catch: java.lang.Exception -> L54
            if (r6 != r0) goto L58
        L53:
            return r0
        L54:
            r6 = move-exception
            r6.getMessage()
        L58:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
