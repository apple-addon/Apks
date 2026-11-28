package p507Y9;

import bi.C10075n;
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
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p927w7.C24379q0;

/* JADX INFO: renamed from: Y9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7957h implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27249a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27250b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f27251c;

    public /* synthetic */ C7957h(Object obj, int i10, Object obj2) {
        this.f27249a = i10;
        this.f27250b = obj;
        this.f27251c = obj2;
    }

    /* JADX WARN: Type inference failed for: r5v10, types: [T, byte[]] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f27251c;
        Object obj3 = this.f27250b;
        switch (this.f27249a) {
            case 0:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(listener, "listener");
                listener.onPlaybackQueueChanged((C7955f) obj3, (List) obj2);
                return Unit.f64582a;
            case 1:
                String[] strArr = (String[]) obj;
                CollectionItemView collectionItemView = (CollectionItemView) obj3;
                C24379q0 c24379q0 = new C24379q0(collectionItemView.getId(), strArr != null ? (String) C10075n.m14363W(0, strArr) : null, collectionItemView.getArtworkBGColor());
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                ((PlaylistEditCoverFragment) obj2).m15511x1().onFirstTrackInfoChanged(c24379q0);
                return Unit.f64582a;
            case 2:
                return ((RadioPlaybackQueueItemProvider) obj3).lambda$fetchStoreMetadata$3((RadioMediaItem) obj2, (RadioFetchMetadataResponse) obj);
            default:
                ((C19964F) obj3).f64587a = (byte[]) obj;
                ((Semaphore) obj2).release();
                return Unit.f64582a;
        }
    }
}
