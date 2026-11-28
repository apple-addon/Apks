package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements D3.j.b, C3.C1004w.a, com.apple.android.music.player.PlayerTransitionImageView.b, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4713b;

    public /* synthetic */ M(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4712a = r2
            r0.f4713b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f4713b
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0 = (com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider) r0
            v6.c r1 = (p434v6.c) r1
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.d(r0, r1)
            return
    }

    @Override // D3.j.b
    public void b(long r1, C3.K r3) {
            r0 = this;
            java.lang.Object r0 = r0.f4713b
            G4.N r0 = (G4.N) r0
            Z3.M[] r0 = r0.f4715b
            Z3.C2798f.b(r1, r3, r0)
            return
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.b
    public void f(android.graphics.Bitmap r3) {
            r2 = this;
            java.lang.String r0 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
            if (r3 == 0) goto L31
            boolean r0 = r3.isRecycled()
            if (r0 != 0) goto L31
            com.google.android.renderscript.Toolkit r0 = com.google.android.renderscript.Toolkit.f55374a
            int r0 = r3.getWidth()
            int r0 = r0 / 2
            int r1 = r3.getHeight()
            int r1 = r1 / 2
            android.graphics.Bitmap r3 = com.google.android.renderscript.Toolkit.b(r3, r0, r1)
            java.lang.Object r2 = r2.f4713b
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r2 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment) r2
            q8.w5 r2 = r2.f40978M
            if (r2 == 0) goto L2a
            com.apple.android.music.player.LyricsBackgroundLayerView r2 = r2.f73745a0
            r2.setArtwork(r3)
            return
        L2a:
            java.lang.String r2 = "mBinding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
        L31:
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f4712a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 1: goto Lf;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f4713b
            z3.D r1 = (p509z3.D) r1
            r2.onPlayerError(r1)
            return
        Lf:
            java.lang.Object r1 = r1.f4713b
            B3.c r1 = (B3.c) r1
            r2.onCues(r1)
            return
    }
}
