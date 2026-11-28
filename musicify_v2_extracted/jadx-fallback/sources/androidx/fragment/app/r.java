package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p448w2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f31141b;

    public /* synthetic */ r(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f31140a = r2
            r0.f31141b = r1
            r0.<init>()
            return
    }

    @Override // p448w2.a
    public final void accept(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f31140a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f31141b
            java.util.concurrent.atomic.AtomicBoolean r1 = (java.util.concurrent.atomic.AtomicBoolean) r1
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r2
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager.b(r1, r2)
            return
        Lf:
            android.content.Intent r2 = (android.content.Intent) r2
            java.lang.Object r1 = r1.f31141b
            androidx.fragment.app.t r1 = (androidx.fragment.app.ActivityC2871t) r1
            androidx.fragment.app.w r1 = r1.f31144W
            r1.a()
            return
    }
}
