package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2869q implements p448w2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f31139b;

    public /* synthetic */ C2869q(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f31138a = r2
            r0.f31139b = r1
            r0.<init>()
            return
    }

    @Override // p448w2.a
    public final void accept(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f31138a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f31139b
            java.util.concurrent.atomic.AtomicInteger r1 = (java.util.concurrent.atomic.AtomicInteger) r1
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r2
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager.f(r1, r2)
            return
        Lf:
            android.content.res.Configuration r2 = (android.content.res.Configuration) r2
            java.lang.Object r1 = r1.f31139b
            androidx.fragment.app.t r1 = (androidx.fragment.app.ActivityC2871t) r1
            androidx.fragment.app.w r1 = r1.f31144W
            r1.a()
            return
    }
}
