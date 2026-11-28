package androidx.fragment.app;

import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: androidx.fragment.app.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2869q implements p448w2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31139b;

    public /* synthetic */ C2869q(Object obj, int i10) {
        this.f31138a = i10;
        this.f31139b = obj;
    }

    @Override // p448w2.a
    public final void accept(Object obj) {
        switch (this.f31138a) {
            case 0:
                ((ActivityC2871t) this.f31139b).f31144W.a();
                break;
            default:
                LocalPlaybackQueueManager.lambda$getQueueHasMultipleContainers$1((AtomicInteger) this.f31139b, (PlaybackQueueItemProvider) obj);
                break;
        }
    }
}
