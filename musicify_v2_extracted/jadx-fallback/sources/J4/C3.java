package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3 implements C3.InterfaceC0997o, com.google.android.exoplayer2.util.Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f8024a;

    public /* synthetic */ C3(boolean r1) {
            r0 = this;
            r0.f8024a = r1
            r0.<init>()
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            J4.n4 r1 = (J4.n4) r1
            boolean r0 = r0.f8024a
            r1.D(r0)
            return
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r0.f8024a
            com.google.android.exoplayer2.Format r1 = (com.google.android.exoplayer2.Format) r1
            boolean r0 = com.apple.android.music.playback.player.PlayerTrackSelector.j(r0, r1)
            return r0
    }
}
