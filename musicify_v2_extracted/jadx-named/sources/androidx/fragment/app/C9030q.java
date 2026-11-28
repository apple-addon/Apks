package androidx.fragment.app;

import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import java.util.concurrent.atomic.AtomicInteger;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: androidx.fragment.app.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9030q implements InterfaceC24286a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31601a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f31602b;

    public /* synthetic */ C9030q(Object obj, int i10) {
        this.f31601a = i10;
        this.f31602b = obj;
    }

    @Override // p922w2.InterfaceC24286a
    public final void accept(Object obj) {
        switch (this.f31601a) {
            case 0:
                ((ActivityC9033t) this.f31602b).f31607W.m12354a();
                break;
            default:
                LocalPlaybackQueueManager.lambda$getQueueHasMultipleContainers$1((AtomicInteger) this.f31602b, (PlaybackQueueItemProvider) obj);
                break;
        }
    }
}
