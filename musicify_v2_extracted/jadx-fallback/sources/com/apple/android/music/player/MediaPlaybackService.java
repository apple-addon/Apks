package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/player/MediaPlaybackService;", "LJ4/A1;", "Landroid/os/Handler$Callback;", "<init>", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaPlaybackService extends J4.A1 implements android.os.Handler.Callback {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ int f46069U = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f46070H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.apple.android.music.player.C3891e0 f46071L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.player.Q f46072M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public com.apple.android.music.player.C3946m0 f46073Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final Uj.C2505d f46074T;
    public final android.os.HandlerThread l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.os.Handler f46075x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile J4.A1.b f46076y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.MediaPlaybackService f46077a;

        public a(com.apple.android.music.player.MediaPlaybackService r1) {
                r0 = this;
                r0.<init>()
                r0.f46077a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                int r0 = com.apple.android.music.player.MediaPlaybackService.f46069U
                return
        }
    }

    public MediaPlaybackService() {
            r4 = this;
            r4.<init>()
            android.os.HandlerThread r0 = new android.os.HandlerThread
            java.lang.String r1 = "MediaPlaybackService:Handler"
            r2 = 10
            r0.<init>(r1, r2)
            r4.l = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r4.f46070H = r0
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            r1.getClass()
            Xj.j r1 = Xj.j.f26494b
            java.lang.String r2 = "MediaPlaybackService"
            r3 = 1
            Nj.C r1 = r1.v0(r3, r2)
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.player.MediaPlaybackService$b r2 = new com.apple.android.music.player.MediaPlaybackService$b
            r2.<init>(r1)
            ei.e r0 = r0.plus(r2)
            Uj.d r0 = Nj.H.a(r0)
            r4.f46074T = r0
            return
    }

    @Override // J4.A1, J4.AbstractServiceC1423k3
    public final J4.A1.b f(J4.C1452q2.e r1) {
            r0 = this;
            J4.A1$b r0 = r0.f46076y
            return r0
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            java.lang.String r2 = "msg"
            kotlin.jvm.internal.l.g(r1, r2)
            int r2 = r1.what
            r3 = 1
            if (r2 == r3) goto L20
            r0 = 4
            r4 = 0
            if (r2 == r0) goto L13
            return r4
        L13:
            java.lang.Object r0 = r1.obj
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.playback.controller.MediaPlayerController"
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.android.music.playback.controller.MediaPlayerController r0 = (com.apple.android.music.playback.controller.MediaPlayerController) r0
            r0.restoreState(r4, r3)
            return r3
        L20:
            java.lang.Object r1 = r1.obj
            boolean r2 = r1 instanceof android.content.Intent
            r4 = 0
            if (r2 == 0) goto L2a
            android.content.Intent r1 = (android.content.Intent) r1
            goto L2b
        L2a:
            r1 = r4
        L2b:
            if (r1 == 0) goto L30
            r1.getAction()
        L30:
            if (r1 != 0) goto L34
            goto L1b4
        L34:
            java.lang.String r2 = r1.getAction()
            if (r2 == 0) goto L1b4
            int r5 = r2.hashCode()
            r6 = 3
            r7 = 30000(0x7530, float:4.2039E-41)
            java.lang.String r8 = "mediaSessionManager"
            switch(r5) {
                case -2021946032: goto L15b;
                case -1090538518: goto Leb;
                case -724451086: goto Lce;
                case -244405541: goto La8;
                case 422690120: goto L90;
                case 1181998324: goto L72;
                case 1845489332: goto L48;
                default: goto L46;
            }
        L46:
            goto L1b4
        L48:
            java.lang.String r1 = "KILL_SERVICE"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L52
            goto L1b4
        L52:
            J4.A1$b r1 = r0.f46076y
            if (r1 == 0) goto L5f
            z3.F r1 = r1.c()
            if (r1 == 0) goto L5f
            r1.stop()
        L5f:
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r2)
            J4.k1 r2 = new J4.k1
            r4 = 1
            r2.<init>(r0, r4)
            r1.post(r2)
            return r3
        L72:
            java.lang.String r1 = "com.apple.android.music.playback.service.ACTION_FAST_FORWARD_30"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L7c
            goto L1b4
        L7c:
            J4.A1$b r0 = r0.f46076y
            if (r0 == 0) goto L1b4
            z3.F r0 = r0.c()
            if (r0 == 0) goto L1b4
            long r1 = r0.getCurrentPosition()
            long r4 = (long) r7
            long r1 = r1 + r4
            r0.seekTo(r1)
            return r3
        L90:
            java.lang.String r1 = "com.apple.android.music.playback.service.ACTION_STOP"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L9a
            goto L1b4
        L9a:
            J4.A1$b r0 = r0.f46076y
            if (r0 == 0) goto L1b4
            z3.F r0 = r0.c()
            if (r0 == 0) goto L1b4
            r0.stop()
            return r3
        La8:
            java.lang.String r1 = "com.apple.android.music.playback.service.ACTION_REWIND_30"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto Lb2
            goto L1b4
        Lb2:
            J4.A1$b r0 = r0.f46076y
            if (r0 == 0) goto L1b4
            z3.F r0 = r0.c()
            if (r0 == 0) goto L1b4
            long r1 = r0.getCurrentPosition()
            long r4 = (long) r7
            long r1 = r1 - r4
            r4 = 0
            int r6 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r6 >= 0) goto Lc9
            goto Lca
        Lc9:
            r1 = r4
        Lca:
            r0.seekTo(r1)
            return r3
        Lce:
            java.lang.String r1 = "com.apple.android.music.playback.service.ACTION_RESET_CONTROLLER"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto Ld8
            goto L1b4
        Ld8:
            com.apple.android.music.player.m0 r1 = r0.f46073Q
            if (r1 == 0) goto Le7
            Uj.d r1 = r1.f47008z
            com.apple.android.music.player.V r2 = new com.apple.android.music.player.V
            r2.<init>(r0, r4)
            Nj.C1699g.c(r1, r4, r4, r2, r6)
            return r3
        Le7:
            kotlin.jvm.internal.l.m(r8)
            throw r4
        Leb:
            java.lang.String r5 = "com.apple.android.music.playback.service.ACTION_CONNECT_TO_MEDIA_REMOTE"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto Lf5
            goto L1b4
        Lf5:
            java.lang.String r2 = "com.apple.android.music.playback.service.ACTION_CONNECT_TO_MEDIA_REMOTE_EXTRA_INFO_BUNDLE"
            android.os.Bundle r1 = r1.getBundleExtra(r2)
            if (r1 != 0) goto Lff
            android.os.Bundle r1 = android.os.Bundle.EMPTY
        Lff:
            java.lang.String r2 = "PUBLIC_KEY_DATA"
            java.lang.String r11 = r1.getString(r2)
            java.lang.String r2 = "HANDLE"
            java.lang.String r10 = r1.getString(r2)
            if (r10 == 0) goto L1b4
            if (r11 == 0) goto L1b4
            java.lang.String r2 = "SOCIAL_PROFILE_ID"
            java.lang.String r12 = r1.getString(r2)
            java.lang.String r2 = "SOCIAL_PROFILE_NAME"
            java.lang.String r13 = r1.getString(r2)
            java.lang.String r2 = "ROUTE_TYPE"
            java.lang.String r14 = r1.getString(r2)
            java.lang.String r2 = "ENTRY_URL"
            java.lang.String r16 = r1.getString(r2)
            java.lang.String r2 = "HOST_DISPLAY_NAME"
            r1.getString(r2)
            com.apple.android.music.player.m0 r1 = r0.f46073Q
            if (r1 == 0) goto L157
            Y9.f r1 = r1.f46993i
            if (r1 == 0) goto L142
            com.apple.android.music.player.Q r2 = r0.f46072M
            if (r2 == 0) goto L13c
            r1.removeListener(r2)
            goto L142
        L13c:
            java.lang.String r0 = "mediaPlaybackManager"
            kotlin.jvm.internal.l.m(r0)
            throw r4
        L142:
            com.apple.android.music.player.m0 r15 = r0.f46073Q
            if (r15 == 0) goto L153
            Uj.d r0 = r15.f47008z
            com.apple.android.music.player.o0 r9 = new com.apple.android.music.player.o0
            r17 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            Nj.C1699g.c(r0, r4, r4, r9, r6)
            return r3
        L153:
            kotlin.jvm.internal.l.m(r8)
            throw r4
        L157:
            kotlin.jvm.internal.l.m(r8)
            throw r4
        L15b:
            java.lang.String r1 = "com.apple.android.music.playback.service.ACTION_LOGOUT"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L164
            goto L1b4
        L164:
            J4.A1$b r1 = r0.f46076y
            if (r1 == 0) goto L171
            z3.F r1 = r1.c()
            if (r1 == 0) goto L171
            r1.stop()
        L171:
            J4.A1$b r1 = r0.f46076y
            if (r1 == 0) goto L17e
            z3.F r1 = r1.c()
            if (r1 == 0) goto L17e
            r1.l()
        L17e:
            com.apple.android.music.playback.player.MediaPlayerContext r1 = com.apple.android.music.playback.player.MediaPlayerContextFactory.createPlayerContext()
            r1.clearData()
            android.os.Handler r1 = r0.f46075x
            if (r1 == 0) goto L1ae
            com.apple.android.music.playback.controller.MediaPlayerController r1 = com.apple.android.music.playback.controller.MediaPlayerControllerFactory.createLocalController(r1)
            java.lang.String r2 = "createLocalController(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            J4.A1$b r2 = r0.f46076y
            if (r2 == 0) goto L19b
            android.os.Bundle r5 = android.os.Bundle.EMPTY
            r2.e(r5)
        L19b:
            com.apple.android.music.player.m0 r2 = r0.f46073Q
            if (r2 == 0) goto L1aa
            Uj.d r2 = r2.f47008z
            com.apple.android.music.player.W r5 = new com.apple.android.music.player.W
            r5.<init>(r0, r1, r4)
            Nj.C1699g.c(r2, r4, r4, r5, r6)
            return r3
        L1aa:
            kotlin.jvm.internal.l.m(r8)
            throw r4
        L1ae:
            java.lang.String r0 = "serviceHandler"
            kotlin.jvm.internal.l.m(r0)
            throw r4
        L1b4:
            return r3
    }

    @Override // J4.A1
    public final J4.A1.b j(J4.C1452q2.e r1) {
            r0 = this;
            J4.A1$b r0 = r0.f46076y
            return r0
    }

    @Override // J4.AbstractServiceC1423k3, androidx.lifecycle.F, android.app.Service
    public final void onCreate() {
            r19 = this;
            r0 = r19
            super.onCreate()
            android.os.HandlerThread r1 = r0.l
            r1.start()
            android.os.Handler r1 = new android.os.Handler
            android.os.HandlerThread r2 = r0.l
            android.os.Looper r2 = r2.getLooper()
            r1.<init>(r2, r0)
            r0.f46075x = r1
            com.apple.android.music.player.m0 r1 = new com.apple.android.music.player.m0
            android.os.Handler r2 = r0.f46075x
            r3 = 0
            if (r2 == 0) goto L172
            r1.<init>(r0, r2)
            r0.f46073Q = r1
            com.apple.android.music.player.e0 r1 = new com.apple.android.music.player.e0
            com.apple.android.music.player.m0 r2 = r0.f46073Q
            if (r2 == 0) goto L16c
            r1.<init>(r2)
            r0.f46071L = r1
            com.apple.android.music.player.Q r1 = new com.apple.android.music.player.Q
            com.apple.android.music.player.m0 r2 = r0.f46073Q
            if (r2 == 0) goto L166
            android.os.Handler r4 = r0.f46075x
            if (r4 == 0) goto L160
            r1.<init>(r2, r4)
            r0.f46072M = r1
            J4.A1$b$a r1 = new J4.A1$b$a
            com.apple.android.music.player.Q r2 = r0.f46072M
            if (r2 == 0) goto L15a
            com.apple.android.music.player.e0 r4 = r0.f46071L
            if (r4 == 0) goto L154
            r1.<init>(r0, r2, r4)
            java.lang.String r2 = "com.apple.android.music"
            r1.f8940c = r2
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<com.apple.android.music.common.MainActivity> r4 = com.apple.android.music.common.MainActivity.class
            r2.<init>(r0, r4)
            java.lang.String r4 = "com.apple.android.music.intent.showfullplayer"
            r5 = 1
            r2.putExtra(r4, r5)
            r4 = 0
            r6 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r2 = android.app.PendingIntent.getActivity(r0, r4, r2, r6)
            java.lang.String r4 = "getActivity(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            int r4 = android.os.Build.VERSION.SDK_INT
            r6 = 31
            if (r4 < r6) goto L74
            boolean r4 = J4.C1447p2.d(r2)
            F3.m.n(r4)
        L74:
            r1.f8942e = r2
            boolean r2 = r1.f7989n
            r2 = r2 ^ r5
            F3.m.y(r2)
            r1.f7989n = r5
            java.lang.Object r2 = J4.C1452q2.f8935b
            Tf.r<java.lang.Integer> r2 = J4.G2.f8072F
            java.lang.Object r2 = r2.get()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            C3.g r4 = r1.f8945h
            if (r4 != 0) goto La3
            F3.j$a r4 = new F3.j$a
            android.content.Context r6 = r1.f8938a
            r4.<init>(r6)
            r4.f3749b = r2
            r4.f3750c = r5
            F3.j r2 = new F3.j
            r2.<init>(r4)
            r1.f8945h = r2
            goto Laa
        La3:
            J4.z4 r5 = new J4.z4
            r5.<init>(r4, r2)
            r1.f8945h = r5
        Laa:
            J4.e r2 = new J4.e
            C3.g r4 = r1.f8945h
            r2.<init>(r4)
            r1.f8945h = r2
            J4.A1$b r5 = new J4.A1$b
            java.lang.String r7 = r1.f8940c
            android.app.PendingIntent r9 = r1.f8942e
            Uf.l0 r10 = r1.f8947j
            Uf.l0 r11 = r1.f8948k
            Uf.l0 r12 = r1.l
            C3.g r2 = r1.f8945h
            android.content.Context r6 = r1.f8938a
            z3.F r8 = r1.f8939b
            CallbackT extends J4.q2$b r13 = r1.f8941d
            android.os.Bundle r14 = r1.f8943f
            android.os.Bundle r15 = r1.f8944g
            boolean r4 = r1.f8946i
            boolean r1 = r1.f8949m
            r18 = r1
            r16 = r2
            r17 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            java.lang.String r1 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r1, r2)
            java.lang.String r1 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r1, r2)
            kotlin.Pair[] r1 = new kotlin.Pair[]{r4, r6}
            android.os.Bundle r1 = p352r2.c.a(r1)
            r5.e(r1)
            r0.f46076y = r5
            com.apple.android.music.player.MediaPlaybackService$a r1 = new com.apple.android.music.player.MediaPlaybackService$a
            r1.<init>(r0)
            java.lang.Object r2 = r0.f8674b
            monitor-enter(r2)
            r0.f8680h = r1     // Catch: java.lang.Throwable -> L151
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L151
            com.apple.android.music.player.m0 r1 = r0.f46073Q
            if (r1 == 0) goto L14b
            J4.A1$b r2 = r0.f46076y
            r1.f46986b = r2
            com.apple.android.music.player.Q r1 = r0.f46072M
            if (r1 == 0) goto L145
            com.apple.android.music.player.m0 r2 = r1.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r4 = r2.f46992h
            r4.addListener(r1)
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.player.m0$c> r2 = r2.f46996m
            r2.add(r1)
            android.os.Handler r1 = r0.f46075x
            if (r1 == 0) goto L13f
            com.apple.android.music.player.m0 r0 = r0.f46073Q
            if (r0 == 0) goto L139
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r2 = 4
            android.os.Message r0 = r1.obtainMessage(r2, r0)
            r0.sendToTarget()
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L138
            U9.d.b()
        L138:
            return
        L139:
            java.lang.String r0 = "mediaSessionManager"
            kotlin.jvm.internal.l.m(r0)
            throw r3
        L13f:
            java.lang.String r0 = "serviceHandler"
            kotlin.jvm.internal.l.m(r0)
            throw r3
        L145:
            java.lang.String r0 = "mediaPlaybackManager"
            kotlin.jvm.internal.l.m(r0)
            throw r3
        L14b:
            java.lang.String r0 = "mediaSessionManager"
            kotlin.jvm.internal.l.m(r0)
            throw r3
        L151:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L151
            throw r0
        L154:
            java.lang.String r0 = "mediaSessionCallbacks"
            kotlin.jvm.internal.l.m(r0)
            throw r3
        L15a:
            java.lang.String r0 = "mediaPlaybackManager"
            kotlin.jvm.internal.l.m(r0)
            throw r3
        L160:
            java.lang.String r0 = "serviceHandler"
            kotlin.jvm.internal.l.m(r0)
            throw r3
        L166:
            java.lang.String r0 = "mediaSessionManager"
            kotlin.jvm.internal.l.m(r0)
            throw r3
        L16c:
            java.lang.String r0 = "mediaSessionManager"
            kotlin.jvm.internal.l.m(r0)
            throw r3
        L172:
            java.lang.String r0 = "serviceHandler"
            kotlin.jvm.internal.l.m(r0)
            throw r3
    }

    @Override // J4.AbstractServiceC1423k3, androidx.lifecycle.F, android.app.Service
    public final void onDestroy() {
            r5 = this;
            super.onDestroy()
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f46070H
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 != 0) goto Lf
            goto Lbb
        Lf:
            Uj.d r0 = r5.f46074T
            r1 = 0
            Nj.H.d(r0, r1)
            J4.A1$b r0 = r5.f46076y
            if (r0 == 0) goto L2f
            java.lang.Object r2 = J4.C1452q2.f8935b     // Catch: java.lang.Exception -> L2f
            monitor-enter(r2)     // Catch: java.lang.Exception -> L2f
            java.util.HashMap<java.lang.String, J4.q2> r3 = J4.C1452q2.f8936c     // Catch: java.lang.Throwable -> L2c
            J4.G2 r4 = r0.f8937a     // Catch: java.lang.Throwable -> L2c
            java.lang.String r4 = r4.f8085i     // Catch: java.lang.Throwable -> L2c
            r3.remove(r4)     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2c
            J4.G2 r0 = r0.f8937a     // Catch: java.lang.Exception -> L2f
            r0.y()     // Catch: java.lang.Exception -> L2f
            goto L2f
        L2c:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2c
            throw r0     // Catch: java.lang.Exception -> L2f
        L2f:
            r5.f46076y = r1
            com.apple.android.music.player.m0 r0 = r5.f46073Q
            if (r0 == 0) goto L8e
            com.apple.android.music.player.X r2 = com.apple.android.music.player.X.a()
            r2.c(r1)
            Mf.f r2 = r0.f46994j
            java.lang.Object r2 = r2.f12490b
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
        L46:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L56
            java.lang.Object r3 = r2.next()
            com.apple.android.music.player.F0 r3 = (com.apple.android.music.player.F0) r3
            r3.getClass()
            goto L46
        L56:
            ce.b r2 = r0.f46989e
            if (r2 == 0) goto L6e
            com.apple.android.music.player.m0$b r3 = r0.f46990f
            if (r3 == 0) goto L61
            r2.f(r3)
        L61:
            com.apple.android.music.player.m0$a r3 = r0.f46991g
            if (r3 == 0) goto L6e
            ce.j r2 = r2.c()
            java.lang.Class<ce.e> r4 = p060ce.C3205e.class
            r2.e(r3, r4)
        L6e:
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r0.f46992h
            com.apple.android.music.playback.RecentlyPlayedMediaProvider r3 = r0.f46995k
            r2.removeListener(r3)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r0.f46992h
            r2.stop()
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r0.f46992h
            r2.release()
            Ah.a r2 = r0.f46997n
            r2.d()
            Uj.d r2 = r0.f47006x
            Nj.H.d(r2, r1)
            Uj.d r0 = r0.f47008z
            Nj.H.d(r0, r1)
        L8e:
            com.apple.android.music.player.Q r0 = r5.f46072M
            if (r0 == 0) goto Lad
            Uj.d r2 = r0.f46112i
            Nj.H.d(r2, r1)
            Uj.d r2 = r0.f46111h
            Nj.H.d(r2, r1)
            com.apple.android.music.player.m0 r2 = r0.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r3 = r2.f46992h
            r3.setTimedTextOutputHandler(r1, r1)
            com.apple.android.music.playback.controller.MediaPlayerController r3 = r2.f46992h
            r3.removeListener(r0)
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.player.m0$c> r2 = r2.f46996m
            r2.remove(r0)
        Lad:
            com.apple.android.music.player.e0 r0 = r5.f46071L
            if (r0 == 0) goto Lb6
            Uj.d r0 = r0.f46376c
            Nj.H.d(r0, r1)
        Lb6:
            android.os.HandlerThread r5 = r5.l
            r5.quitSafely()
        Lbb:
            return
    }

    @Override // J4.AbstractServiceC1423k3, android.app.Service
    public final int onStartCommand(android.content.Intent r1, int r2, int r3) {
            r0 = this;
            super.onStartCommand(r1, r2, r3)
            java.util.Objects.toString(r1)
            android.os.Handler r0 = r0.f46075x
            if (r0 == 0) goto L13
            r2 = 1
            android.os.Message r0 = r0.obtainMessage(r2, r1)
            r0.sendToTarget()
            return r2
        L13:
            java.lang.String r0 = "serviceHandler"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // J4.AbstractServiceC1423k3, android.app.Service
    public final void onTaskRemoved(android.content.Intent r3) {
            r2 = this;
            java.util.Objects.toString(r3)
            com.apple.android.music.player.m0 r3 = r2.f46073Q
            r0 = 0
            if (r3 == 0) goto L23
            com.apple.android.music.playback.controller.MediaPlayerController r3 = r3.f46992h
            boolean r3 = r3 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            if (r3 != 0) goto L22
            android.os.Handler r3 = r2.f46075x
            if (r3 == 0) goto L1c
            K3.L r0 = new K3.L
            r1 = 2
            r0.<init>(r2, r1)
            r3.post(r0)
            return
        L1c:
            java.lang.String r2 = "serviceHandler"
            kotlin.jvm.internal.l.m(r2)
            throw r0
        L22:
            return
        L23:
            java.lang.String r2 = "mediaSessionManager"
            kotlin.jvm.internal.l.m(r2)
            throw r0
    }
}
