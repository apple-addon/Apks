package androidx.fragment.app;

import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p448w2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31141b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f31140a = i10;
        this.f31141b = obj;
    }

    @Override // p448w2.a
    public final void accept(Object obj) {
        switch (this.f31140a) {
            case 0:
                ((ActivityC2871t) this.f31141b).f31144W.a();
                break;
            default:
                LocalPlaybackQueueManager.lambda$canSetContinuousPlaybackMode$4((AtomicBoolean) this.f31141b, (PlaybackQueueItemProvider) obj);
                break;
        }
    }
}
