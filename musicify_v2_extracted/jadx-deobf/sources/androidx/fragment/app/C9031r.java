package androidx.fragment.app;

import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import java.util.concurrent.atomic.AtomicBoolean;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: androidx.fragment.app.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9031r implements InterfaceC24286a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31603a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f31604b;

    public /* synthetic */ C9031r(Object obj, int i10) {
        this.f31603a = i10;
        this.f31604b = obj;
    }

    @Override // p922w2.InterfaceC24286a
    public final void accept(Object obj) {
        switch (this.f31603a) {
            case 0:
                ((ActivityC9033t) this.f31604b).f31607W.m12354a();
                break;
            default:
                LocalPlaybackQueueManager.lambda$canSetContinuousPlaybackMode$4((AtomicBoolean) this.f31604b, (PlaybackQueueItemProvider) obj);
                break;
        }
    }
}
