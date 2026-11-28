package p212K;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.bindings.GenerateTasksKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0810p;
import p214K1.C3074f;
import p660gk.C18831z;
import p763m7.C20585d;
import p803oi.InterfaceC21233l;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.InterfaceC24253L;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: K.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3065y0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9958a;

    public /* synthetic */ C3065y0(int i10) {
        this.f9958a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f9958a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$7(((Boolean) obj).booleanValue());
            case 2:
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                C24252K<Unit> c24252k = C24245D.f81893e;
                Unit unit = Unit.f64582a;
                ((InterfaceC24253L) obj).mo11527d(c24252k, unit);
                return unit;
            case 3:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30474n(semantics, 8);
                return Unit.f64582a;
            case 4:
                return Unit.f64582a;
            case 5:
                return GenerateTasksKt.fixSubsequentIndent$lambda$1(((Integer) obj).intValue());
            case 6:
                return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$7$lambda$6$lambda$5((C18831z) obj);
            case 7:
                C20585d it = (C20585d) obj;
                C19981l.m26525g(it, "it");
                return Integer.valueOf(it.f66777b);
            case 8:
                InterfaceC0810p it2 = (InterfaceC0810p) obj;
                C19981l.m26525g(it2, "it");
                return it2.getContentType();
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C3074f.b(((Integer) obj).intValue());
        }
    }
}
