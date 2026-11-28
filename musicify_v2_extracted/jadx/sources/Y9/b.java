package Y9;

import V0.M;
import V0.b0;
import com.apple.android.music.common.fragment.TopNavigationEpoxyFragment;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.storeapi.model.BagConfig;
import kotlin.Unit;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26812c;

    public /* synthetic */ b(Object obj, int i10, Object obj2) {
        this.f26810a = i10;
        this.f26811b = obj;
        this.f26812c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f26812c;
        Object obj3 = this.f26811b;
        switch (this.f26810a) {
            case 0:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(listener, "listener");
                listener.onPlaybackError((f) obj3, new MediaPlayerException(12, (f.c) obj2));
                break;
            case 1:
                BagConfig availableBag = (BagConfig) obj;
                int i10 = TopNavigationEpoxyFragment.f41512e;
                kotlin.jvm.internal.l.g(availableBag, "availableBag");
                ((TopNavigationEpoxyFragment) obj3).s1(availableBag, (p308oi.a) obj2);
                break;
            default:
                M graphicsLayer = (M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.L((b0) ((InterfaceC7000t0) obj3).getValue());
                graphicsLayer.F(Math.max(((InterfaceC6995q0) obj2).a(), 0.0f));
                break;
        }
        return Unit.f62964a;
    }
}
