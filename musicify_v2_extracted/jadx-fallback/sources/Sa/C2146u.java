package Sa;

/* JADX INFO: renamed from: Sa.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2146u implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19316c;

    public /* synthetic */ C2146u(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19314a = r2
            r0.f19315b = r1
            r0.f19316c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f19314a
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f19315b
            com.apple.android.music.replayinapp.ReplayRoomFragment r0 = (com.apple.android.music.replayinapp.ReplayRoomFragment) r0
            java.lang.Object r2 = r2.f19316c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r1 = 0
            com.apple.android.music.replayinapp.ReplayRoomFragment.access$playTracks(r0, r2, r1)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L14:
            java.lang.Object r0 = r2.f19315b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r2 = r2.f19316c
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$b r2 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.b) r2
            kotlin.Unit r2 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.d(r0, r2)
            return r2
    }
}
