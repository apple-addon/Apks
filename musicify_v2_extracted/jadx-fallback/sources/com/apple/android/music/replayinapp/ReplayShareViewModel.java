package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J[\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/apple/android/music/replayinapp/ReplayShareViewModel;", "Landroidx/lifecycle/b0;", "Lwa/A0;", "dataSource", "<init>", "(Lwa/A0;)V", "", "id", "Lcom/apple/android/music/replayinapp/a;", "assetKind", "", "year", "Lwa/b;", "colorTheme", "value", "Lkotlin/Function0;", "", "onError", "Lkotlin/Function1;", "Ljava/io/File;", "onFinished", "downloadShareAsset", "(Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Loi/a;Loi/l;)V", "assetFile", "sharePlatformId", "Landroid/app/Activity;", "activity", "shareAssetToPlatform", "(Ljava/io/File;Ljava/lang/String;Landroid/app/Activity;)V", "cancelDownloading", "()V", "Lwa/A0;", "LNj/r0;", "downloadAssetJob", "LNj/r0;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayShareViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    public static final com.apple.android.music.replayinapp.ReplayShareViewModel.a Companion = null;
    public static final java.lang.String FILE_NAME = "replay_share_asset.png";
    public static final int SHARE_ASSET_HEIGHT = 1920;
    public static final int SHARE_ASSET_WIDTH = 1080;
    private static final java.lang.String TAG = "ReplayShareViewModel";
    private final p456wa.A0 dataSource;
    private Nj.InterfaceC1721r0 downloadAssetJob;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayShareViewModel$downloadShareAsset$1", f = "ReplayShareViewModel.kt", l = {64, 72}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.a f48491c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f48492d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p456wa.EnumC6668b f48493e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48494f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayShareViewModel f48495g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f48496h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.io.File, kotlin.Unit> f48497j;

        public b(java.lang.String r1, com.apple.android.music.replayinapp.a r2, int r3, p456wa.EnumC6668b r4, java.lang.String r5, com.apple.android.music.replayinapp.ReplayShareViewModel r6, p308oi.a<kotlin.Unit> r7, p308oi.l<? super java.io.File, kotlin.Unit> r8, kotlin.coroutines.Continuation<? super com.apple.android.music.replayinapp.ReplayShareViewModel.b> r9) {
                r0 = this;
                r0.f48490b = r1
                r0.f48491c = r2
                r0.f48492d = r3
                r0.f48493e = r4
                r0.f48494f = r5
                r0.f48495g = r6
                r0.f48496h = r7
                r0.f48497j = r8
                r1 = 2
                r0.<init>(r1, r9)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r11, kotlin.coroutines.Continuation<?> r12) {
                r10 = this;
                com.apple.android.music.replayinapp.ReplayShareViewModel$b r0 = new com.apple.android.music.replayinapp.ReplayShareViewModel$b
                oi.a<kotlin.Unit> r7 = r10.f48496h
                oi.l<java.io.File, kotlin.Unit> r8 = r10.f48497j
                java.lang.String r1 = r10.f48490b
                com.apple.android.music.replayinapp.a r2 = r10.f48491c
                int r3 = r10.f48492d
                wa.b r4 = r10.f48493e
                java.lang.String r5 = r10.f48494f
                com.apple.android.music.replayinapp.ReplayShareViewModel r6 = r10.f48495g
                r9 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replayinapp.ReplayShareViewModel$b r0 = (com.apple.android.music.replayinapp.ReplayShareViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
                r20 = this;
                r7 = r20
                r0 = 2015(0x7df, float:2.824E-42)
                r1 = 1
                fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r7.f48489a
                oi.a<kotlin.Unit> r9 = r7.f48496h
                r3 = 2
                r4 = 0
                if (r2 == 0) goto L29
                if (r2 == r1) goto L22
                if (r2 != r3) goto L1a
                p020ai.r.b(r21)
                r0 = r21
                goto Lf7
            L1a:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L22:
                p020ai.r.b(r21)
                r0 = r21
                goto Lb9
            L29:
                p020ai.r.b(r21)
                java.lang.String r2 = com.apple.android.music.replayinapp.ReplayShareViewModel.access$getTAG$cp()
                wa.b r5 = r7.f48493e
                java.lang.String r6 = r5.a()
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                java.lang.String r11 = "share asset downloading: id "
                r10.<init>(r11)
                java.lang.String r13 = r7.f48490b
                r10.append(r13)
                java.lang.String r11 = ", assetKind "
                r10.append(r11)
                com.apple.android.music.replayinapp.a r11 = r7.f48491c
                r10.append(r11)
                java.lang.String r12 = ", year "
                r10.append(r12)
                int r12 = r7.f48492d
                r10.append(r12)
                java.lang.String r14 = ", colorTheme "
                r10.append(r14)
                r10.append(r6)
                java.lang.String r6 = " value "
                r10.append(r6)
                java.lang.String r6 = r7.f48494f
                r10.append(r6)
                java.lang.String r6 = r10.toString()
                com.google.android.exoplayer2.util.Log.d(r2, r6)
                r2 = -1
                if (r12 != r2) goto L74
                r6 = r2
                goto L78
            L74:
                int r6 = r12 + (-2015)
                int r6 = r6 % 10
            L78:
                java.lang.String r15 = java.lang.String.valueOf(r6)
                if (r12 < r0) goto L8e
                int r0 = r12 + (-1)
                if (r0 != r2) goto L83
                goto L87
            L83:
                int r12 = r12 + (-2016)
                int r2 = r12 % 10
            L87:
                java.lang.String r0 = java.lang.String.valueOf(r2)
                r18 = r0
                goto L90
            L8e:
                r18 = r4
            L90:
                com.apple.android.music.replayinapp.ReplayShareViewModel r0 = r7.f48495g
                wa.A0 r0 = com.apple.android.music.replayinapp.ReplayShareViewModel.access$getDataSource$p(r0)
                java.lang.String r14 = r11.a()
                java.lang.String r16 = r5.a()
                r7.f48489a = r1
                r0.getClass()
                Xj.c r0 = Nj.Y.f13596a
                Xj.b r0 = Xj.b.f26480b
                wa.z0 r12 = new wa.z0
                java.lang.String r1 = r7.f48494f
                r19 = 0
                r17 = r1
                r12.<init>(r13, r14, r15, r16, r17, r18, r19)
                java.lang.Object r0 = Nj.C1699g.f(r0, r12, r7)
                if (r0 != r8) goto Lb9
                goto Lf6
            Lb9:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
                if (r0 == 0) goto Lcf
                com.apple.android.music.mediaapi.models.internals.ShareAssetResults r1 = r0.getResults()
                if (r1 == 0) goto Lcf
                com.apple.android.music.mediaapi.models.internals.ShareAsset r1 = r1.getShareAsset()
                if (r1 == 0) goto Lcf
                java.lang.String r1 = r1.getUrl()
                r2 = r1
                goto Ld0
            Lcf:
                r2 = r4
            Ld0:
                if (r0 == 0) goto L109
                com.apple.android.music.mediaapi.models.Error[] r1 = r0.getErrors()
                if (r1 == 0) goto Ldb
                int r1 = r1.length
                if (r1 != 0) goto L109
            Ldb:
                if (r2 != 0) goto Lde
                goto L109
            Lde:
                com.apple.android.music.common.coil.b r0 = com.apple.android.music.common.coil.b.f41364a
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
                r7.f48489a = r3
                com.apple.android.music.common.coil.a r5 = com.apple.android.music.common.coil.a.PNG
                r4 = 1920(0x780, float:2.69E-42)
                java.lang.String r6 = "replay_share_asset.png"
                r3 = 1080(0x438, float:1.513E-42)
                java.lang.Object r0 = r0.a(r1, r2, r3, r4, r5, r6, r7)
                if (r0 != r8) goto Lf7
            Lf6:
                return r8
            Lf7:
                java.io.File r0 = (java.io.File) r0
                if (r0 != 0) goto L101
                r9.invoke()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L101:
                oi.l<java.io.File, kotlin.Unit> r1 = r7.f48497j
                r1.invoke(r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L109:
                java.lang.String r1 = com.apple.android.music.replayinapp.ReplayShareViewModel.access$getTAG$cp()
                if (r0 == 0) goto L122
                com.apple.android.music.mediaapi.models.Error[] r2 = r0.getErrors()
                if (r2 == 0) goto L122
                java.lang.Object r2 = p042bi.n.S(r2)
                com.apple.android.music.mediaapi.models.Error r2 = (com.apple.android.music.mediaapi.models.Error) r2
                if (r2 == 0) goto L122
                java.lang.String r2 = r2.getTitle()
                goto L123
            L122:
                r2 = r4
            L123:
                if (r0 == 0) goto L137
                com.apple.android.music.mediaapi.models.Error[] r0 = r0.getErrors()
                if (r0 == 0) goto L137
                java.lang.Object r0 = p042bi.n.S(r0)
                com.apple.android.music.mediaapi.models.Error r0 = (com.apple.android.music.mediaapi.models.Error) r0
                if (r0 == 0) goto L137
                java.lang.Integer r4 = r0.getStatus()
            L137:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r3 = "Error on getting asset url: "
                r0.<init>(r3)
                r0.append(r2)
                java.lang.String r2 = ", "
                r0.append(r2)
                r0.append(r4)
                java.lang.String r0 = r0.toString()
                com.google.android.exoplayer2.util.Log.e(r1, r0)
                r9.invoke()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            com.apple.android.music.replayinapp.ReplayShareViewModel$a r0 = new com.apple.android.music.replayinapp.ReplayShareViewModel$a
            r0.<init>()
            com.apple.android.music.replayinapp.ReplayShareViewModel.Companion = r0
            return
    }

    public ReplayShareViewModel() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public ReplayShareViewModel(p456wa.A0 r2) {
            r1 = this;
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.dataSource = r2
            return
    }

    public ReplayShareViewModel(p456wa.A0 r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L9
            wa.A0 r1 = new wa.A0
            r1.<init>()
        L9:
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ p456wa.A0 access$getDataSource$p(com.apple.android.music.replayinapp.ReplayShareViewModel r0) {
            wa.A0 r0 = r0.dataSource
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.replayinapp.ReplayShareViewModel.TAG
            return r0
    }

    public static /* synthetic */ void downloadShareAsset$default(com.apple.android.music.replayinapp.ReplayShareViewModel r8, java.lang.String r9, com.apple.android.music.replayinapp.a r10, int r11, p456wa.EnumC6668b r12, java.lang.String r13, p308oi.a r14, p308oi.l r15, int r16, java.lang.Object r17) {
            r0 = r16 & 16
            if (r0 == 0) goto L5
            r13 = 0
        L5:
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.downloadShareAsset(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public final void cancelDownloading() {
            r1 = this;
            Nj.r0 r0 = r1.downloadAssetJob
            if (r0 == 0) goto L12
            boolean r0 = r0.e0()
            if (r0 != 0) goto L12
            Nj.r0 r1 = r1.downloadAssetJob
            if (r1 == 0) goto L12
            r0 = 0
            r1.a(r0)
        L12:
            return
    }

    public final void downloadShareAsset(java.lang.String r12, com.apple.android.music.replayinapp.a r13, int r14, p456wa.EnumC6668b r15, java.lang.String r16, p308oi.a<kotlin.Unit> r17, p308oi.l<? super java.io.File, kotlin.Unit> r18) {
            r11 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "assetKind"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "colorTheme"
            kotlin.jvm.internal.l.g(r15, r0)
            java.lang.String r0 = "onError"
            r8 = r17
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "onFinished"
            r9 = r18
            kotlin.jvm.internal.l.g(r9, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r11)
            com.apple.android.music.replayinapp.ReplayShareViewModel$b r1 = new com.apple.android.music.replayinapp.ReplayShareViewModel$b
            r10 = 0
            r7 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r12 = 3
            r13 = 0
            Nj.J0 r12 = Nj.C1699g.c(r0, r13, r13, r1, r12)
            r11.downloadAssetJob = r12
            return
    }

    public final void shareAssetToPlatform(java.io.File r1, java.lang.String r2, android.app.Activity r3) {
            r0 = this;
            java.lang.String r0 = "assetFile"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "sharePlatformId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.common.E0 r0 = com.apple.android.music.common.E0.f40437a     // Catch: android.content.ActivityNotFoundException -> L28
            android.content.Intent r0 = com.apple.android.music.common.E0.a(r0, r2, r3, r1)     // Catch: android.content.ActivityNotFoundException -> L28
            if (r0 == 0) goto L20
            android.content.pm.PackageManager r1 = r3.getPackageManager()     // Catch: android.content.ActivityNotFoundException -> L28
            android.content.ComponentName r1 = r0.resolveActivity(r1)     // Catch: android.content.ActivityNotFoundException -> L28
            goto L21
        L20:
            r1 = 0
        L21:
            if (r1 == 0) goto L30
            r1 = 0
            r3.startActivityForResult(r0, r1)     // Catch: android.content.ActivityNotFoundException -> L28
            return
        L28:
            r0 = move-exception
            java.lang.String r1 = com.apple.android.music.replayinapp.ReplayShareViewModel.TAG
            java.lang.String r2 = "shareAssetToPlatform fails: "
            com.google.android.exoplayer2.util.Log.e(r1, r2, r0)
        L30:
            return
    }
}
