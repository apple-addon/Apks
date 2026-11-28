package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements Dh.e, C3.C1004w.a, W0.i, androidx.fragment.app.M, Dh.g, com.google.android.exoplayer2.util.Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5106a;

    public /* synthetic */ k(java.lang.Object r1) {
            r0 = this;
            r0.f5106a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "addDownloadableAlbum query operation resulted in ERROR "
            java.lang.Object r1 = r1.f5106a
            G8.x r1 = (G8.x) r1
            r1.k(r2)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f5106a
            com.apple.android.music.common.N r0 = (com.apple.android.music.common.N) r0
            com.apple.android.music.common.O r1 = (com.apple.android.music.common.O) r1
            Ih.q r0 = com.apple.android.music.common.N.o(r0, r1)
            return r0
    }

    @Override // androidx.fragment.app.M
    public void b(java.lang.String r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "reqKey"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "leaveCollab"
            r4.getBoolean(r3)
            boolean r0 = r4.containsKey(r3)
            if (r0 == 0) goto L2d
            boolean r4 = r4.getBoolean(r3)
            if (r4 == 0) goto L2d
            java.lang.Object r2 = r2.f5106a
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r4 = r2.d1()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1 = 1
            r0.putBoolean(r3, r1)
            r4.setResultBundle(r0)
            com.apple.android.music.utils.ExtensionsKt.w(r2)
        L2d:
            return
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f5106a
            com.apple.android.music.playback.player.PlayerTrackSelector r0 = (com.apple.android.music.playback.player.PlayerTrackSelector) r0
            com.google.android.exoplayer2.Format r1 = (com.google.android.exoplayer2.Format) r1
            boolean r0 = com.apple.android.music.playback.player.PlayerTrackSelector.e(r0, r1)
            return r0
    }

    @Override // W0.i
    public double h(double r2) {
            r1 = this;
            float[] r0 = W0.e.f24662a
            java.lang.Object r1 = r1.f5106a
            W0.p r1 = (W0.p) r1
            double r1 = W0.e.b(r1, r2)
            return r1
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r3) {
            r2 = this;
            z3.F$c r3 = (z3.F.c) r3
            java.lang.Object r2 = r2.f5106a
            J4.m4 r2 = (J4.m4) r2
            long r0 = r2.f8793D
            r3.onSeekForwardIncrementChanged(r0)
            return
    }
}
