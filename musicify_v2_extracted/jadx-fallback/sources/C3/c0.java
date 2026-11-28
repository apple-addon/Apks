package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c0 implements Dh.e, com.google.android.exoplayer2.BasePlayer.ListenerInvocation, Dh.g {
    public static java.lang.String a(int r0, java.lang.String r1, java.lang.StringBuilder r2) {
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.BasePlayer.ListenerInvocation
    public void invokeListener(com.google.android.exoplayer2.Player.EventListener r1) {
            r0 = this;
            r1.onSeekProcessed()
            return
    }
}
