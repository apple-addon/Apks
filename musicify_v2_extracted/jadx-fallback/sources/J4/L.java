package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements C3.C1004w.a, Pd.b.a, Dh.f, p152h.b, com.apple.android.music.player.PlayerTransitionImageView.b, Dh.e, com.google.android.exoplayer2.scheduler.RequirementsWatcher.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8168a;

    public /* synthetic */ L(java.lang.Object r1) {
            r0 = this;
            r0.f8168a = r1
            r0.<init>()
            return
    }

    @Override // Dh.f
    public java.lang.Object a(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            v6.a r1 = (p434v6.a) r1
            v6.a r2 = (p434v6.a) r2
            v6.a r3 = (p434v6.a) r3
            v6.a r4 = (p434v6.a) r4
            java.lang.Object r0 = r0.f8168a
            O7.g r0 = (O7.g) r0
            r0.getClass()
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r0 = r1.f77394a
            java.util.Set r0 = r0.keySet()
            r0.size()
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r0 = r1.f77394a
            r0.size()
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r0 = r2.f77394a
            java.util.Set r0 = r0.keySet()
            r0.size()
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r0 = r2.f77394a
            r0.size()
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r0 = r3.f77394a
            java.util.Set r0 = r0.keySet()
            r0.size()
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r0 = r3.f77394a
            r0.size()
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r0 = r4.f77394a
            java.util.Set r0 = r0.keySet()
            r0.size()
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r0 = r4.f77394a
            r0.size()
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            java.util.LinkedList r1 = O7.g.a(r1)
            r0.addAll(r1)
            java.util.LinkedList r1 = O7.g.a(r2)
            r0.addAll(r1)
            java.util.LinkedList r1 = O7.g.a(r3)
            r0.addAll(r1)
            java.util.LinkedList r1 = O7.g.a(r4)
            r0.addAll(r1)
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            if (r3 == 0) goto L7
            r3.getMessage()
        L7:
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r2.f8168a
            com.apple.android.music.settings.fragment.NotificationsSettingsFragment r2 = (com.apple.android.music.settings.fragment.NotificationsSettingsFragment) r2
            r2.f1(r0, r1, r1, r1)
            r2.onResponseError(r3)
            return
    }

    @Override // p152h.b
    public void c(java.lang.Object r3) {
            r2 = this;
            h.a r3 = (p152h.a) r3
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.f58945a
            if (r0 != 0) goto Lc
            goto L26
        Lc:
            r1 = -1
            if (r0 != r1) goto L26
            android.content.Intent r3 = r3.f58946b
            if (r3 == 0) goto L1a
            java.lang.String r0 = "auth_params"
            java.lang.String r3 = r3.getStringExtra(r0)
            goto L1b
        L1a:
            r3 = 0
        L1b:
            java.lang.Object r2 = r2.f8168a
            com.apple.android.music.mli.MLIFragment r2 = (com.apple.android.music.mli.MLIFragment) r2
            com.apple.android.music.mli.MLIViewModel r2 = r2.d1()
            r2.setServiceAuthParams(r3)
        L26:
            return
    }

    @Override // Pd.b.a
    public java.lang.Object d() {
            r4 = this;
            java.lang.Object r4 = r4.f8168a
            Nd.o r4 = (Nd.o) r4
            Od.d r0 = r4.f13426b
            java.lang.Iterable r0 = r0.I()
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r0.next()
            Hd.u r1 = (Hd.u) r1
            Nd.q r2 = r4.f13427c
            r3 = 1
            r2.b(r1, r3)
            goto Le
        L21:
            r4 = 0
            return r4
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.b
    public void f(android.graphics.Bitmap r3) {
            r2 = this;
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            if (r3 == 0) goto L3b
            boolean r0 = r3.isRecycled()
            if (r0 != 0) goto L3b
            java.lang.Object r2 = r2.f8168a
            com.apple.android.music.player.fragment.PlayerSongViewFragment r2 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r2
            com.apple.android.music.model.BaseContentItem r0 = r2.f46818c
            if (r0 == 0) goto L38
            java.lang.String r0 = r0.getArtworkBGColor()
            int r0 = com.apple.android.music.utils.F.o(r0)
            r1 = -1
            if (r0 != r1) goto L38
            r0 = 0
            int r3 = r3.getPixel(r0, r0)
            q8.la r0 = r2.f46690b0
            if (r0 == 0) goto L31
            com.apple.android.music.player.fragment.u0 r1 = new com.apple.android.music.player.fragment.u0
            r1.<init>(r2, r3)
            com.google.android.material.card.MaterialCardView r3 = r0.f72886g0
            r3.post(r1)
            goto L38
        L31:
            java.lang.String r2 = "songViewBinding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
        L38:
            r2.g1()
        L3b:
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f8168a
            J4.e1 r0 = (J4.C1391e1) r0
            z3.F$a r0 = r0.f8520z
            r1.onAvailableCommandsChanged(r0)
            return
    }

    @Override // com.google.android.exoplayer2.scheduler.RequirementsWatcher.Listener
    public void onRequirementsStateChanged(com.google.android.exoplayer2.scheduler.RequirementsWatcher r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f8168a
            com.google.android.exoplayer2.offline.DownloadManager r0 = (com.google.android.exoplayer2.offline.DownloadManager) r0
            com.google.android.exoplayer2.offline.DownloadManager.b(r0, r1, r2)
            return
    }
}
