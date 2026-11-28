package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements java.util.concurrent.ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r2) {
            r1 = this;
            java.lang.Thread r1 = new java.lang.Thread
            java.lang.String r0 = "ExoPlayer:AudioTrackReleaseThread"
            r1.<init>(r2, r0)
            return r1
    }
}
