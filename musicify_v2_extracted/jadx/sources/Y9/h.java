package Y9;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Semaphore;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import p453w7.q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26885c;

    public /* synthetic */ h(Object obj, int i10, Object obj2) {
        this.f26883a = i10;
        this.f26884b = obj;
        this.f26885c = obj2;
    }

    /* JADX WARN: Type inference failed for: r5v10, types: [T, byte[]] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f26885c;
        Object obj3 = this.f26884b;
        switch (this.f26883a) {
            case 0:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(listener, "listener");
                listener.onPlaybackQueueChanged((f) obj3, (List) obj2);
                return Unit.f62964a;
            case 1:
                String[] strArr = (String[]) obj;
                CollectionItemView collectionItemView = (CollectionItemView) obj3;
                q0 q0Var = new q0(collectionItemView.getId(), strArr != null ? (String) p042bi.n.W(0, strArr) : null, collectionItemView.getArtworkBGColor());
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                ((PlaylistEditCoverFragment) obj2).x1().onFirstTrackInfoChanged(q0Var);
                return Unit.f62964a;
            case 2:
                return ((RadioPlaybackQueueItemProvider) obj3).lambda$fetchStoreMetadata$3((RadioMediaItem) obj2, (RadioFetchMetadataResponse) obj);
            default:
                ((F) obj3).f62969a = (byte[]) obj;
                ((Semaphore) obj2).release();
                return Unit.f62964a;
        }
    }
}
