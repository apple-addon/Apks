package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26882c;

    public /* synthetic */ g(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f26880a = r2
            r0.f26881b = r1
            r0.f26882c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            r0 = 0
            r1 = 0
            java.lang.Object r2 = r5.f26882c
            java.lang.Object r3 = r5.f26881b
            int r5 = r5.f26880a
            switch(r5) {
                case 0: goto L13a;
                case 1: goto L114;
                case 2: goto Le6;
                case 3: goto L9f;
                case 4: goto L56;
                case 5: goto L3b;
                default: goto Lb;
            }
        Lb:
            U.E r6 = (U.E) r6
            java.lang.String r5 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r6, r5)
            k8.Z r5 = new k8.Z
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            w0.p1 r2 = (p446w0.C6472p1) r2
            r5.<init>(r3, r2)
            H0.h r0 = new H0.h
            r3 = 1492743233(0x58f97441, float:2.1942216E15)
            r4 = 1
            r0.<init>(r3, r5, r4)
            r5 = 3
            U.E.f(r6, r1, r0, r5)
            k8.a0 r0 = new k8.a0
            r0.<init>(r2)
            H0.h r2 = new H0.h
            r3 = 1029943544(0x3d63b0f8, float:0.055588692)
            r2.<init>(r3, r0, r4)
            U.E.f(r6, r1, r2, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L3b:
            db.c r6 = (p079db.c) r6
            java.lang.String r5 = "request"
            kotlin.jvm.internal.l.g(r6, r5)
            com.apple.android.music.social.fragments.SocialEditProfileFragment r3 = (com.apple.android.music.social.fragments.SocialEditProfileFragment) r3
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r5 = r3.g1()
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r0 = r2.getValue()
            android.net.Uri r0 = (android.net.Uri) r0
            r5.saveEditProfile(r6, r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L56:
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r5 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            java.lang.String r5 = "MORE_EMOJIS_ICON"
            boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
            com.apple.android.music.player.fragment.PlayerSongViewFragment r3 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r3
            com.apple.android.music.player.viewmodel.EmojiBar r2 = (com.apple.android.music.player.viewmodel.EmojiBar) r2
            if (r5 == 0) goto L99
            com.apple.android.music.common.views.EmojiKeyboard r5 = r3.f46706r0
            if (r5 == 0) goto L6c
            r5.f42289c = r1
        L6c:
            com.apple.android.music.common.actionsheet.ReactionsViewModel r5 = r3.R1()
            androidx.fragment.app.G r6 = r3.getChildFragmentManager()
            java.lang.String r0 = "getChildFragmentManager(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            com.apple.android.music.common.views.EmojiKeyboard r5 = r5.showEmojiKeyboard(r6)
            com.apple.android.music.player.fragment.A0 r6 = new com.apple.android.music.player.fragment.A0
            r6.<init>(r3)
            r5.f42289c = r6
            r3.f46706r0 = r5
            androidx.fragment.app.G r5 = r3.getChildFragmentManager()
            androidx.lifecycle.C r6 = r3.getViewLifecycleOwner()
            com.apple.android.music.library2.j r0 = new com.apple.android.music.library2.j
            r0.<init>(r3, r2)
            java.lang.String r1 = "result_emojikeyboard"
            r5.h0(r1, r6, r0)
            goto L9c
        L99:
            r3.W1(r2, r6)
        L9c:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L9f:
            java.lang.Integer r6 = (java.lang.Integer) r6
            androidx.lifecycle.d0 r2 = (androidx.lifecycle.d0) r2
            java.lang.Object r5 = r2.getValue()
            com.apple.android.music.common.MainActivityViewModel r5 = (com.apple.android.music.common.MainActivityViewModel) r5
            androidx.lifecycle.MutableLiveData r5 = r5.getLiveNavBarHeight()
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto Lba
            int r5 = r5.intValue()
            goto Lbb
        Lba:
            r5 = r0
        Lbb:
            kotlin.jvm.internal.l.d(r6)
            int r6 = r6.intValue()
            int r6 = r6 + r5
            java.lang.Object r5 = r2.getValue()
            com.apple.android.music.common.MainActivityViewModel r5 = (com.apple.android.music.common.MainActivityViewModel) r5
            androidx.lifecycle.MutableLiveData r5 = r5.getLiveMiniPlayerHeight()
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto Ld9
            int r0 = r5.intValue()
        Ld9:
            int r6 = r6 + r0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            androidx.lifecycle.MediatorLiveData r3 = (androidx.lifecycle.MediatorLiveData) r3
            com.apple.android.music.utils.ExtensionsKt.x(r3, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Le6:
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 != 0) goto Leb
            goto L111
        Leb:
            int r5 = r6.intValue()
            r6 = 8
            if (r5 != r6) goto L111
            com.apple.android.music.common.I r3 = (com.apple.android.music.common.I) r3
            android.os.Bundle r5 = r3.getArguments()
            if (r5 == 0) goto L105
            java.lang.String r6 = "position"
            int r5 = r5.getInt(r6)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
        L105:
            kotlin.jvm.internal.l.d(r1)
            int r5 = r1.intValue()
            com.apple.android.music.common.actionsheet.CollabReactionsEpoxyController r2 = (com.apple.android.music.common.actionsheet.CollabReactionsEpoxyController) r2
            r3.e1(r5, r2)
        L111:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L114:
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r5 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            if (r6 == 0) goto L137
            int r5 = r6.length()
            if (r5 != 0) goto L121
            goto L137
        L121:
            java.lang.String r5 = "\""
            boolean r5 = Gj.A.F(r6, r5, r0)
            if (r5 == 0) goto L137
            q8.q4 r3 = (p338q8.AbstractC6074q4) r3
            J4.u1 r5 = new J4.u1
            com.apple.android.music.collection.fragment.DialogHostFragment r2 = (com.apple.android.music.collection.fragment.DialogHostFragment) r2
            r5.<init>(r2, r3, r6)
            com.apple.android.music.common.views.CustomTextView r6 = r3.f73251e0
            r6.post(r5)
        L137:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L13a:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r6 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r6
            java.lang.String r5 = "listener"
            kotlin.jvm.internal.l.g(r6, r5)
            Y9.f r3 = (Y9.f) r3
            com.apple.android.music.playback.queue.PlaybackModeContainer r2 = (com.apple.android.music.playback.queue.PlaybackModeContainer) r2
            r6.onPlaybackModeChanged(r3, r2)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
