package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4497b;

    public /* synthetic */ m(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4496a = r2
            r0.f4497b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r10 = this;
            r1 = 0
            java.lang.Object r2 = r10.f4497b
            int r10 = r10.f4496a
            switch(r10) {
                case 0: goto L13e;
                case 1: goto L132;
                case 2: goto L12a;
                case 3: goto L11b;
                case 4: goto L113;
                case 5: goto L110;
                case 6: goto L109;
                case 7: goto L102;
                case 8: goto Leb;
                case 9: goto Lb8;
                case 10: goto Lb0;
                case 11: goto La4;
                case 12: goto L78;
                case 13: goto L70;
                case 14: goto L21;
                case 15: goto L17;
                case 16: goto Lf;
                default: goto L8;
            }
        L8:
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r2 = (com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel) r2
            androidx.paging.T$d r10 = com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel.b(r2)
            return r10
        Lf:
            z0.U0 r2 = (p506z0.U0) r2
            r2.H()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L17:
            int r10 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            com.apple.android.music.replayinapp.ReplayInAppFragment r2 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r2
            r2.dismissAlertDialog()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L21:
            q5.e r2 = (p335q5.e) r2
            java.lang.String r10 = r2.f69377b
            if (r10 == 0) goto L57
            boolean r10 = r2.f69379d
            if (r10 == 0) goto L57
            java.io.File r10 = new java.io.File
            android.content.Context r0 = r2.f69376a
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r0, r1)
            java.io.File r0 = r0.getNoBackupFilesDir()
            java.lang.String r1 = "getNoBackupFilesDir(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r1 = r2.f69377b
            r10.<init>(r0, r1)
            q5.e$b r3 = new q5.e$b
            java.lang.String r5 = r10.getAbsolutePath()
            q5.e$a r6 = new q5.e$a
            r6.<init>()
            p5.c$a r7 = r2.f69378c
            boolean r8 = r2.f69380e
            android.content.Context r4 = r2.f69376a
            r3.<init>(r4, r5, r6, r7, r8)
            goto L6a
        L57:
            q5.e$b r4 = new q5.e$b
            q5.e$a r7 = new q5.e$a
            r7.<init>()
            java.lang.String r6 = r2.f69377b
            boolean r9 = r2.f69380e
            android.content.Context r5 = r2.f69376a
            p5.c$a r8 = r2.f69378c
            r4.<init>(r5, r6, r7, r8, r9)
            r3 = r4
        L6a:
            boolean r10 = r2.f69382g
            r3.setWriteAheadLoggingEnabled(r10)
            return r3
        L70:
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L78:
            int r10 = com.apple.android.music.songcredits2.SongCreditsFragment.f50525d
            com.apple.android.music.songcredits2.SongCreditsFragment r2 = (com.apple.android.music.songcredits2.SongCreditsFragment) r2
            com.apple.android.music.viewmodel.FloatingElementsViewModel r10 = r2.getFloatingElementsViewModel()
            int r0 = p258m7.f.f65148k
            android.content.Context r0 = r2.requireContext()
            r2 = 2131099796(0x7f060094, float:1.7811955E38)
            int r5 = r0.getColor(r2)
            m7.c$a r0 = p258m7.c.f65114g
            r0.getClass()
            boolean r4 = m7.c.a.b(r5, r1)
            m7.f r3 = new m7.f
            r8 = 0
            r6 = r5
            r7 = r5
            r3.<init>(r4, r5, r6, r7, r8)
            r10.propagate(r3)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        La4:
            com.apple.android.music.ui.modal.Z r2 = (com.apple.android.music.ui.modal.Z) r2
            oi.a<kotlin.Unit> r10 = r2.f50834d
            if (r10 == 0) goto Lad
            r10.invoke()
        Lad:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lb0:
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r2 = (com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment) r2
            r2.dismiss()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lb8:
            int r10 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            lb.b r10 = D1.v.e()     // Catch: java.lang.Throwable -> Lcb
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r10 = r10.e()     // Catch: java.lang.Throwable -> Lcb
            java.lang.String r0 = "itfe"
            r3 = -1
            java.lang.String r10 = r10.getCookieForUser(r0, r3)     // Catch: java.lang.Throwable -> Lcb
            goto Ld1
        Lcb:
            r0 = move-exception
            r10 = r0
            ai.q$a r10 = p020ai.r.a(r10)
        Ld1:
            boolean r0 = r10 instanceof ai.q.a
            if (r0 == 0) goto Ld6
            goto Ld7
        Ld6:
            r1 = r10
        Ld7:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto Ldd
            java.lang.String r1 = ""
        Ldd:
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r2 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r2
            com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r10 = r2.v1()
            Sa.H r0 = Sa.H.INTERNAL_FEATURES
            r10.showTextInputDialog(r0, r1)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Leb:
            int r10 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r2 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r2
            O4.w r3 = E1.M.g(r2)
            O4.L r6 = r2.f49257b
            r7 = 0
            r4 = 2131364290(0x7f0a09c2, float:1.8348413E38)
            r5 = 0
            r8 = 10
            M9.p.p(r3, r4, r5, r6, r7, r8)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L102:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = (com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel) r2
            androidx.lifecycle.H r10 = com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.c(r2)
            return r10
        L109:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r10 = r2.iterator()
            return r10
        L110:
            z1.c r2 = (p507z1.C7015c) r2
            return r2
        L113:
            Yb.f r2 = (Yb.f) r2
            r2.dismissAlertDialog()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L11b:
            U.L r2 = (U.L) r2
            U.w r10 = r2.j()
            int r10 = r10.k()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            return r10
        L12a:
            U5.u r10 = new U5.u
            androidx.work.impl.WorkDatabase_Impl r2 = (androidx.work.impl.WorkDatabase_Impl) r2
            r10.<init>(r2)
            return r10
        L132:
            K.Z r2 = (K.Z) r2
            oi.a<kotlin.Unit> r10 = r2.f9566o0
            if (r10 == 0) goto L13b
            r10.invoke()
        L13b:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        L13e:
            return r2
    }
}
