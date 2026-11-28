package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class P implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1043b;

    public /* synthetic */ P(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1042a = r2
            r0.f1043b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            java.lang.Object r0 = r7.f1043b
            int r7 = r7.f1042a
            switch(r7) {
                case 0: goto L80;
                case 1: goto L5b;
                case 2: goto L53;
                case 3: goto L49;
                case 4: goto L39;
                case 5: goto L32;
                case 6: goto L26;
                case 7: goto Lf;
                default: goto L7;
            }
        L7:
            e7.a r0 = (p097e7.a) r0
            r0.getClass()
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r7 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.Production
            return r7
        Lf:
            int r7 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            com.apple.android.music.settings2.fragment.SettingsFragment r0 = (com.apple.android.music.settings2.fragment.SettingsFragment) r0
            O4.w r1 = E1.M.g(r0)
            O4.L r4 = r0.f49502d
            r5 = 0
            r2 = 2131364281(0x7f0a09b9, float:1.8348395E38)
            r3 = 0
            r6 = 10
            M9.p.p(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L26:
            int r7 = com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment.f49321f
            com.apple.android.music.settings2.model.a r7 = com.apple.android.music.settings2.model.a.DOWNLOAD
            com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment r0 = (com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment) r0
            r0.s1(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L32:
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = (com.apple.android.music.profiles.BaseProfileEpoxyController) r0
            com.apple.android.music.common.t0 r7 = com.apple.android.music.profiles.BaseProfileEpoxyController.t(r0)
            return r7
        L39:
            com.apple.android.music.common.views.b0 r7 = new com.apple.android.music.common.views.b0
            r1 = 2131363899(0x7f0a083b, float:1.834762E38)
            r7.<init>(r1)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r0
            r0.onOptionsItemSelected(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L49:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L53:
            r7 = 0
            m0.q r0 = (p251m0.q) r0
            m0.e r7 = r0.j(r7)
            return r7
        L5b:
            Y9.f r0 = (Y9.f) r0
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r7 = r0.f26824e
            r7.restoreState()
            java.util.AbstractSet r7 = r0.f26822c
            r7.size()
            java.util.AbstractSet r7 = r0.f26822c
            java.util.Iterator r7 = r7.iterator()
        L6d:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L7d
            java.lang.Object r1 = r7.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            r1.onPlayerStateRestored(r0)
            goto L6d
        L7d:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L80:
            r7 = 2131361903(0x7f0a006f, float:1.8343571E38)
            r1 = 0
            android.content.Context r0 = (android.content.Context) r0
            r2 = 6
            M9.p.d(r0, r7, r1, r2)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
