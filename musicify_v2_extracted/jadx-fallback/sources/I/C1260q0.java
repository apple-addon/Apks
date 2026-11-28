package I;

/* JADX INFO: renamed from: I.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1260q0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6834b;

    public /* synthetic */ C1260q0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6833a = r2
            r0.f6834b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r10 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            int r3 = r10.f6833a
            switch(r3) {
                case 0: goto L214;
                case 1: goto L20a;
                case 2: goto L201;
                case 3: goto L1e8;
                case 4: goto L1ce;
                case 5: goto L1bd;
                case 6: goto L1af;
                case 7: goto L1a1;
                case 8: goto L184;
                case 9: goto L175;
                case 10: goto L166;
                case 11: goto L135;
                case 12: goto L4b;
                case 13: goto L3a;
                case 14: goto L22;
                case 15: goto L12;
                default: goto L8;
            }
        L8:
            java.lang.Object r10 = r10.f6834b
            z0.U0 r10 = (p506z0.U0) r10
            r10.H()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L12:
            java.lang.Object r10 = r10.f6834b
            D7.r r10 = (D7.r) r10
            z0.t0 r10 = r10.f2740a
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            r10.getClass()
            return r10
        L22:
            int r0 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            java.lang.Object r10 = r10.f6834b
            com.apple.android.music.replayinapp.ReplayInAppFragment r10 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r10
            android.os.Bundle r10 = r10.getArguments()
            if (r10 == 0) goto L34
            java.lang.String r0 = "item_id"
            java.lang.String r2 = r10.getString(r0)
        L34:
            com.apple.android.music.replayinapp.ReplayInAppViewModel$a r10 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$a
            r10.<init>(r2)
            return r10
        L3a:
            java.lang.Object r10 = r10.f6834b
            mc.H r10 = (p263mc.H) r10
            java.lang.String r0 = r10.f65232b
            mc.O r0 = p263mc.O.f65263a
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r10.f65234d
            r2 = 6
            p263mc.O.k(r0, r10, r1, r1, r2)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L4b:
            java.lang.Object r10 = r10.f6834b
            lb.a r10 = (p243lb.a) r10
            java.lang.String r3 = "Content: "
            java.lang.String r4 = ".json"
            lb.a r5 = Oc.c.h()
            java.io.File r5 = r5.i()
            java.io.File r6 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r7 = com.apple.android.music.storeapi.model.BagConfig.class
            kotlin.jvm.internal.H r8 = kotlin.jvm.internal.G.f62970a
            vi.d r7 = r8.b(r7)
            java.lang.String r7 = r7.i()
            if (r7 != 0) goto L6d
            java.lang.String r7 = "unknown"
        L6d:
            java.lang.String r9 = ".json"
            java.lang.String r7 = r7.concat(r9)
            r6.<init>(r5, r7)
            jb.n r5 = p203jb.n.f61073a
            r5.getClass()
            r6.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r5 = com.apple.android.music.storeapi.model.BagConfig.class
            monitor-enter(r5)
            boolean r6 = r6.exists()     // Catch: java.lang.Throwable -> L132
            monitor-exit(r5)
            if (r6 == 0) goto L12d
            lb.a r5 = Oc.c.h()     // Catch: java.lang.Exception -> L12c
            java.io.File r5 = r5.i()     // Catch: java.lang.Exception -> L12c
            java.io.File r6 = new java.io.File     // Catch: java.lang.Exception -> L12c
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r7 = com.apple.android.music.storeapi.model.BagConfig.class
            vi.d r7 = r8.b(r7)     // Catch: java.lang.Exception -> L12c
            java.lang.String r7 = r7.i()     // Catch: java.lang.Exception -> L12c
            if (r7 != 0) goto La0
            java.lang.String r7 = "unknown"
        La0:
            java.lang.String r4 = r7.concat(r4)     // Catch: java.lang.Exception -> L12c
            r6.<init>(r5, r4)     // Catch: java.lang.Exception -> L12c
            r6.getAbsolutePath()     // Catch: java.lang.Exception -> L12c
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r4 = com.apple.android.music.storeapi.model.BagConfig.class
            monitor-enter(r4)     // Catch: java.lang.Exception -> L12c
            boolean r5 = r6.exists()     // Catch: java.lang.Throwable -> Lb8
            if (r5 != 0) goto Lbb
            r6.getAbsolutePath()     // Catch: java.lang.Throwable -> Lb8
            monitor-exit(r4)     // Catch: java.lang.Exception -> L12c
            goto Le0
        Lb8:
            r10 = move-exception
            goto L12a
        Lbb:
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> Lb8 java.lang.Exception -> L11c
            java.lang.String r7 = "UTF_8"
            kotlin.jvm.internal.l.f(r5, r7)     // Catch: java.lang.Throwable -> Lb8 java.lang.Exception -> L11c
            java.lang.String r5 = li.d.j(r6, r5)     // Catch: java.lang.Throwable -> Lb8 java.lang.Exception -> L11c
            int r7 = r5.length()     // Catch: java.lang.Throwable -> Lb8
            if (r7 != 0) goto Ld1
            r6.getAbsolutePath()     // Catch: java.lang.Throwable -> Lb8
            monitor-exit(r4)     // Catch: java.lang.Exception -> L12c
            goto Le0
        Ld1:
            com.google.gson.Gson r7 = p203jb.n.c()     // Catch: java.lang.Throwable -> Lb8 java.lang.Exception -> Lf6
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r8 = com.apple.android.music.storeapi.model.BagConfig.class
            java.lang.Object r3 = r7.fromJson(r5, r8)     // Catch: java.lang.Throwable -> Lb8 java.lang.Exception -> Lf6
            if (r3 != 0) goto Lde
            goto Ldf
        Lde:
            r2 = r3
        Ldf:
            monitor-exit(r4)     // Catch: java.lang.Exception -> L12c
        Le0:
            com.apple.android.music.storeapi.model.BagConfig r2 = (com.apple.android.music.storeapi.model.BagConfig) r2     // Catch: java.lang.Exception -> L12c
            if (r2 == 0) goto Lf4
            java.lang.String r2 = r2.getStoreVersionCode()     // Catch: java.lang.Exception -> L12c
            r10.k()     // Catch: java.lang.Exception -> L12c
            java.lang.String r10 = "1626"
            boolean r10 = kotlin.jvm.internal.l.c(r2, r10)     // Catch: java.lang.Exception -> L12c
            if (r10 != 0) goto Lf4
            goto L12c
        Lf4:
            r0 = r1
            goto L12c
        Lf6:
            r10 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r2 = "Failed to parse JSON"
            r1.getClass()     // Catch: java.lang.Throwable -> Lb8
            p203jb.n.d(r2, r10, r6, r0, r5)     // Catch: java.lang.Throwable -> Lb8
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r2 = r3.concat(r5)     // Catch: java.lang.Throwable -> Lb8
            r1.<init>(r2, r10)     // Catch: java.lang.Throwable -> Lb8
            com.google.firebase.crashlytics.FirebaseCrashlytics r2 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> Lb8
            r2.recordException(r1)     // Catch: java.lang.Throwable -> Lb8
            com.google.firebase.crashlytics.FirebaseCrashlytics r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> Lb8
            r1.sendUnsentReports()     // Catch: java.lang.Throwable -> Lb8
            E.a.e(r6)     // Catch: java.lang.Throwable -> Lb8
            throw r10     // Catch: java.lang.Throwable -> Lb8
        L11c:
            r10 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r2 = "Failed to read preferences file"
            r3 = 24
            p203jb.n.e(r1, r2, r10, r6, r3)     // Catch: java.lang.Throwable -> Lb8
            E.a.e(r6)     // Catch: java.lang.Throwable -> Lb8
            throw r10     // Catch: java.lang.Throwable -> Lb8
        L12a:
            monitor-exit(r4)     // Catch: java.lang.Exception -> L12c
            throw r10     // Catch: java.lang.Exception -> L12c
        L12c:
            r1 = r0
        L12d:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r1)
            return r10
        L132:
            r10 = move-exception
            monitor-exit(r5)
            throw r10
        L135:
            int r1 = com.apple.android.music.songcredits2.SongCreditsFragment.f50525d
            java.lang.Object r10 = r10.f6834b
            com.apple.android.music.songcredits2.SongCreditsFragment r10 = (com.apple.android.music.songcredits2.SongCreditsFragment) r10
            android.os.Bundle r1 = r10.getArguments()
            if (r1 == 0) goto L154
            java.lang.String r3 = "item_id"
            boolean r1 = r1.containsKey(r3)
            if (r1 != r0) goto L154
            android.os.Bundle r10 = r10.getArguments()
            if (r10 == 0) goto L160
            java.lang.String r2 = r10.getString(r3)
            goto L160
        L154:
            android.os.Bundle r10 = r10.getArguments()
            if (r10 == 0) goto L160
            java.lang.String r0 = "adamId"
            java.lang.String r2 = r10.getString(r0)
        L160:
            com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$b r10 = new com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$b
            r10.<init>(r2)
            return r10
        L166:
            java.lang.Object r10 = r10.f6834b
            dk.f r10 = (p088dk.f) r10
            dk.e[] r0 = r10.f56971k
            int r10 = O2.j.h(r10, r0)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            return r10
        L175:
            java.lang.Object r10 = r10.f6834b
            java.lang.IllegalStateException r10 = (java.lang.IllegalStateException) r10
            java.lang.String r10 = r10.getMessage()
            java.lang.String r0 = "loadUserProfileWithHandleSuggestion() failed: "
            java.lang.String r10 = A.b.e(r0, r10)
            return r10
        L184:
            java.lang.Object r10 = r10.f6834b
            com.apple.android.music.utils.s r10 = (com.apple.android.music.utils.C4172s) r10
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            java.util.List<com.apple.android.music.model.BasePlaybackItem> r0 = com.apple.android.music.utils.C4172s.f51408f
            r0.clear()
            r10.getClass()
            androidx.lifecycle.N r0 = androidx.lifecycle.N.f31455h
            androidx.lifecycle.D r0 = r0.f31461f
            r0.d(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L1a1:
            java.lang.Object r10 = r10.f6834b
            com.apple.android.music.ui.modal.Z r10 = (com.apple.android.music.ui.modal.Z) r10
            oi.a<kotlin.Unit> r10 = r10.f50834d
            if (r10 == 0) goto L1ac
            r10.invoke()
        L1ac:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L1af:
            java.lang.Object r10 = r10.f6834b
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment r10 = (com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment) r10
            O4.w r10 = E1.M.g(r10)
            r10.f()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L1bd:
            int r0 = com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment.f50059b
            ic.b r0 = new ic.b
            com.apple.android.music.figarometrics.events.PageRenderEvent r1 = new com.apple.android.music.figarometrics.events.PageRenderEvent
            java.lang.Object r10 = r10.f6834b
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r10 = (com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment) r10
            r1.<init>(r10)
            r0.<init>(r1)
            return r0
        L1ce:
            java.lang.String r0 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
            ea.b r0 = new ea.b
            M0.k r1 = new M0.k
            java.lang.Object r10 = r10.f6834b
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r10 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r10
            android.content.Context r10 = r10.requireContext()
            java.lang.String r2 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r10, r2)
            r1.<init>(r10)
            r0.<init>(r1)
            return r0
        L1e8:
            int r0 = com.apple.android.music.library2.LibraryRecyclerContentFragment.f44101d0
            boolean r0 = F9.o.t()
            java.lang.Object r10 = r10.f6834b
            com.apple.android.music.library2.LibraryRecyclerContentFragment r10 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r10
            if (r0 == 0) goto L1f8
            r10.F()
            goto L1fb
        L1f8:
            r10.Z0()
        L1fb:
            r10.u()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L201:
            java.lang.Object r10 = r10.f6834b
            Yb.i r10 = (Yb.i) r10
            com.apple.android.music.common.t0 r10 = Yb.i.s1(r10)
            return r10
        L20a:
            U5.y r0 = new U5.y
            java.lang.Object r10 = r10.f6834b
            androidx.work.impl.WorkDatabase_Impl r10 = (androidx.work.impl.WorkDatabase_Impl) r10
            r0.<init>(r10)
            return r0
        L214:
            java.lang.Object r10 = r10.f6834b
            I.n r10 = (I.C1253n) r10
            r10.f6807f = r1
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
