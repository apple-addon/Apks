package K;

import Nj.C1699g;
import Nj.C1722s;
import W.C2633c;
import com.apple.android.music.collection.mediaapi.fragment.C3337y1;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.PlayerQueueItem;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9458c;

    public /* synthetic */ I(Object obj, int i10, Object obj2) {
        this.f9456a = i10;
        this.f9457b = obj;
        this.f9458c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f9458c;
        Object obj3 = this.f9457b;
        switch (this.f9456a) {
            case 0:
                X0.c cVar = (X0.c) obj;
                cVar.Z1();
                X0.e.A(cVar, ((V0.U.a) obj3).f23205a, (V0.i0) obj2, 0.0f, null, null, 0, 60);
                return Unit.f62964a;
            case 1:
                C2633c.a aVar = (C2633c.a) obj3;
                x1.f.a aVar2 = aVar.f24477L;
                if (aVar2 != null) {
                    aVar2.b();
                }
                aVar.f24477L = null;
                C2633c c2633c = (C2633c) obj2;
                C1722s c1722s = c2633c.f24476b;
                if (c1722s != null) {
                    c1722s.m0(Unit.f62964a);
                }
                c2633c.f24476b = null;
                return Unit.f62964a;
            case 2:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(listener, "listener");
                listener.onCurrentItemChanged((Y9.f) obj3, null, (PlayerQueueItem) obj2);
                return Unit.f62964a;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                C1699g.c((Nj.G) obj3, null, null, new C3337y1((PlaylistEditFragment) obj2, iIntValue, null), 3);
                return Unit.f62964a;
            case 4:
                return VocalAttenuationControl.d((VocalAttenuationControl) obj3, (Float) obj2, (Throwable) obj);
            default:
                ((p308oi.p) obj3).invoke((Long) obj2, (Long) obj);
                return Unit.f62964a;
        }
    }
}
