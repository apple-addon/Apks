package Sa;

import Gj.C1149a;
import V.C2512c;
import V.InterfaceC2532x;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import kotlin.Unit;

/* JADX INFO: renamed from: Sa.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2150y implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19322a;

    public /* synthetic */ C2150y(int i10) {
        this.f19322a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f19322a) {
            case 0:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$1(((Boolean) obj).booleanValue());
            case 1:
                InterfaceC2532x item = (InterfaceC2532x) obj;
                kotlin.jvm.internal.l.g(item, "$this$item");
                return new C2512c(C1149a.b(12));
            case 2:
                return AMSKit._get_nativeMetricsProvider_$lambda$11((Session) obj);
            case 3:
                ((Long) obj).longValue();
                return Unit.f62964a;
            case 4:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.P(1);
                return Unit.f62964a;
            default:
                return Unit.f62964a;
        }
    }
}
