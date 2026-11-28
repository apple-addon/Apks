package p212K;

import com.apple.android.music.collection.mediaapi.fragment.C11040y1;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.PlayerQueueItem;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p438V0.AbstractC6974U;
import p438V0.C6997i0;
import p457W.C7318c;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p507Y9.C7955f;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p942x1.C24856f;

/* JADX INFO: renamed from: K.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2957I implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9568a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9569b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9570c;

    public /* synthetic */ C2957I(Object obj, int i10, Object obj2) {
        this.f9568a = i10;
        this.f9569b = obj;
        this.f9570c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f9570c;
        Object obj3 = this.f9569b;
        switch (this.f9568a) {
            case 0:
                InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj;
                interfaceC7566c.mo10035Z1();
                InterfaceC7568e.m10036A(interfaceC7566c, ((AbstractC6974U.a) obj3).f23505a, (C6997i0) obj2, 0.0f, null, null, 0, 60);
                return Unit.f64582a;
            case 1:
                C7318c.a aVar = (C7318c.a) obj3;
                C24856f.a aVar2 = aVar.f24797L;
                if (aVar2 != null) {
                    aVar2.m30912b();
                }
                aVar.f24797L = null;
                C7318c c7318c = (C7318c) obj2;
                C4125s c4125s = c7318c.f24796b;
                if (c4125s != null) {
                    c4125s.m6292m0(Unit.f64582a);
                }
                c7318c.f24796b = null;
                return Unit.f64582a;
            case 2:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(listener, "listener");
                listener.onCurrentItemChanged((C7955f) obj3, null, (PlayerQueueItem) obj2);
                return Unit.f64582a;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                C4101g.m6221c((InterfaceC4052G) obj3, null, null, new C11040y1((PlaylistEditFragment) obj2, iIntValue, null), 3);
                return Unit.f64582a;
            case 4:
                return VocalAttenuationControl.m16178d((VocalAttenuationControl) obj3, (Float) obj2, (Throwable) obj);
            default:
                ((InterfaceC21237p) obj3).invoke((Long) obj2, (Long) obj);
                return Unit.f64582a;
        }
    }
}
