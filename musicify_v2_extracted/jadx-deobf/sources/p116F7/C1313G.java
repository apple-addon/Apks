package p116F7;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import la.C20227d;
import p803oi.InterfaceC21222a;
import p881t8.InterfaceC23302c;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: F7.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1313G implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3987a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3988b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f3989c;

    public /* synthetic */ C1313G(Object obj, int i10, Object obj2) {
        this.f3987a = i10;
        this.f3988b = obj;
        this.f3989c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f3987a) {
            case 0:
                ConcurrentHashMap.KeySetView<InterfaceC23302c, Boolean> keySetView = ((C1341x) this.f3988b).f4049k;
                C1314H.a aVar = (C1314H.a) this.f3989c;
                keySetView.remove(aVar);
                C12357a.m16325u(aVar);
                break;
            case 1:
                ((InterfaceC25623t0) this.f3989c).setValue(Boolean.FALSE);
                ((PlaylistEditFragment) this.f3988b).onBackPressed();
                break;
            default:
                ((C20227d) this.f3988b).f65531f.invoke((MediaEntity) this.f3989c);
                break;
        }
        return Unit.f64582a;
    }
}
