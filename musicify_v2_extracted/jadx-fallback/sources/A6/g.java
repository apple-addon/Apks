package A6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Dh.g, C3.C1004w.a, Tf.e, com.google.android.material.tabs.c.b, com.google.android.exoplayer2.drm.DefaultDrmSession.ReleaseCallback, com.airbnb.epoxy.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f335b;

    public /* synthetic */ g(J3.InterfaceC1328b.a r1, java.lang.Object r2, long r3) {
            r0 = this;
            r1 = 2
            r0.f334a = r1
            r0.<init>()
            r0.f335b = r2
            return
    }

    public /* synthetic */ g(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f334a = r2
            r0.f335b = r1
            r0.<init>()
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r10) {
            r9 = this;
            int r0 = r9.f334a
            switch(r0) {
                case 0: goto L32;
                case 4: goto L10;
                default: goto L5;
            }
        L5:
            java.lang.Object r9 = r9.f335b
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r9 = (com.apple.android.music.library.LibraryRecentlyAddedViewModel) r9
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            zh.j r9 = com.apple.android.music.library.LibraryRecentlyAddedViewModel.a(r9, r10)
            return r9
        L10:
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            java.lang.String r0 = "Failed fetching recent media item at boot time."
            C3.C1005x.e(r0, r10)
            J4.u r1 = new J4.u
            long r3 = android.os.SystemClock.elapsedRealtime()
            J4.t4 r6 = new J4.t4
            java.lang.String r10 = "no error message provided"
            android.os.Bundle r0 = android.os.Bundle.EMPTY
            r2 = -1
            r6.<init>(r10, r2, r0)
            r7 = 0
            r8 = 4
            java.lang.Object r9 = r9.f335b
            r5 = r9
            J4.A1$a r5 = (J4.A1.a) r5
            r1.<init>(r2, r3, r5, r6, r7, r8)
            return r1
        L32:
            com.apple.android.medialibrary.results.SVMediaError r10 = (com.apple.android.medialibrary.results.SVMediaError) r10
            java.lang.Object r9 = r9.f335b
            com.apple.android.medialibrary.library.a r9 = (com.apple.android.medialibrary.library.a) r9
            r9.getClass()
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r10.code()
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r0 != r1) goto L55
            zh.m r0 = r9.k0()
            Mh.k r10 = p522zh.m.g(r10)
            A6.c r1 = new A6.c
            r1.<init>(r9)
            zh.m r9 = p522zh.m.m(r0, r10, r1)
            goto L59
        L55:
            Mh.k r9 = p522zh.m.g(r10)
        L59:
            return r9
    }

    @Override // com.google.android.material.tabs.c.b
    public void b(com.google.android.material.tabs.TabLayout.g r3, int r4) {
            r2 = this;
            java.lang.Object r2 = r2.f335b
            com.apple.android.music.common.views.EmojiKeyboard r2 = (com.apple.android.music.common.views.EmojiKeyboard) r2
            if (r4 != 0) goto L18
            android.content.Context r2 = r2.getContext()
            kotlin.jvm.internal.l.d(r2)
            r4 = 2131232008(0x7f080508, float:1.8080113E38)
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r4)
            r3.a(r2)
            return
        L18:
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = r2.d1()
            java.util.List r0 = r0.getEmojiGroups()
            r1 = 0
            if (r0 == 0) goto L2c
            int r4 = r4 + (-1)
            java.lang.Object r4 = r0.get(r4)
            com.apple.android.music.data.emoji.db.entities.EmojiGroup r4 = (com.apple.android.music.data.emoji.db.entities.EmojiGroup) r4
            goto L2d
        L2c:
            r4 = r1
        L2d:
            android.content.Context r2 = r2.getContext()
            kotlin.jvm.internal.l.d(r2)
            if (r4 == 0) goto L3e
            int r4 = r4.getIconDrawableID()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
        L3e:
            kotlin.jvm.internal.l.d(r1)
            int r4 = r1.intValue()
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r4)
            r3.a(r2)
            return
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, android.view.View r3, int r4) {
            r0 = this;
            com.apple.android.music.D0 r1 = (com.apple.android.music.D0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f335b
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.S(r0, r1, r2, r3, r4)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f334a
            switch(r0) {
                case 1: goto L19;
                case 2: goto L13;
                default: goto L5;
            }
        L5:
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r1 = r1.f335b
            J4.o1$c r1 = (J4.C1441o1.c) r1
            J4.m4 r1 = r1.f8863a
            int r1 = r1.f8811p
            r2.onAudioSessionIdChanged(r1)
            return
        L13:
            J3.b r2 = (J3.InterfaceC1328b) r2
            r2.getClass()
            return
        L19:
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r1 = r1.f335b
            I3.s0 r1 = (I3.s0) r1
            int r1 = r1.f7152n
            r2.onPlaybackSuppressionReasonChanged(r1)
            return
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ReleaseCallback
    public void onSessionReleased(com.google.android.exoplayer2.drm.DefaultDrmSession r1) {
            r0 = this;
            java.lang.Object r0 = r0.f335b
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager r0 = (com.google.android.exoplayer2.drm.DefaultDrmSessionManager) r0
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager.a(r0, r1)
            return
    }
}
