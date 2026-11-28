package p507Y9;

import com.apple.android.music.common.fragment.TopNavigationEpoxyFragment;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.storeapi.model.BagConfig;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p438V0.AbstractC6983b0;
import p438V0.InterfaceC6967M;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Y9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7951b implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27175a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27176b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f27177c;

    public /* synthetic */ C7951b(Object obj, int i10, Object obj2) {
        this.f27175a = i10;
        this.f27176b = obj;
        this.f27177c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f27177c;
        Object obj3 = this.f27176b;
        switch (this.f27175a) {
            case 0:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(listener, "listener");
                listener.onPlaybackError((C7955f) obj3, new MediaPlayerException(12, (C7955f.c) obj2));
                break;
            case 1:
                BagConfig availableBag = (BagConfig) obj;
                int i10 = TopNavigationEpoxyFragment.f42705e;
                C19981l.m26525g(availableBag, "availableBag");
                ((TopNavigationEpoxyFragment) obj3).m16042s1(availableBag, (InterfaceC21222a) obj2);
                break;
            default:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9342L((AbstractC6983b0) ((InterfaceC25623t0) obj3).getValue());
                graphicsLayer.mo9340F(Math.max(((InterfaceC25614q0) obj2).mo31756a(), 0.0f));
                break;
        }
        return Unit.f64582a;
    }
}
