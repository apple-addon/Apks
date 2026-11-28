package p388Sa;

import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p438V0.InterfaceC6967M;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sa.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5820y implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19569a;

    public /* synthetic */ C5820y(int i10) {
        this.f19569a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19569a) {
            case 0:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$1(((Boolean) obj).booleanValue());
            case 1:
                InterfaceC6952x item = (InterfaceC6952x) obj;
                C19981l.m26525g(item, "$this$item");
                return new C6929c(C1710a.m2888b(12));
            case 2:
                return AMSKit._get_nativeMetricsProvider_$lambda$11((Session) obj);
            case 3:
                ((Long) obj).longValue();
                return Unit.f64582a;
            case 4:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9346P(1);
                return Unit.f64582a;
            default:
                return Unit.f64582a;
        }
    }
}
