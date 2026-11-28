package p170I;

import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.bindings.accounts.CookieProvider;
import com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.InterfaceC1825q;
import p253M0.C3587t;
import p487Xa.C7754c;
import p763m7.C20585d;
import p803oi.InterfaceC21233l;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: I.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2056H0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6675a;

    public /* synthetic */ C2056H0(int i10) {
        this.f6675a = i10;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f6675a) {
            case 0:
                C2117i0 c2117i0 = (C2117i0) obj;
                c2117i0.getClass();
                ((C3587t) C2072P0.f6729b.getValue()).m5563c(c2117i0, C2072P0.f6728a, null);
                return Unit.f64582a;
            case 1:
                return Unit.f64582a;
            case 2:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$11(((Boolean) obj).booleanValue());
            case 3:
                return Unit.f64582a;
            case 4:
                ActivityC9033t activity = (ActivityC9033t) obj;
                C19981l.m26525g(activity, "activity");
                return Boolean.valueOf(C7754c.m10237e());
            case 5:
                return CookieProvider.getCookies$lambda$2((HTTPCookieVector) obj);
            case 6:
                return UIKitNavigationBarKt.NavButton$lambda$13$lambda$12((InterfaceC1825q) obj);
            case 7:
                C20585d it = (C20585d) obj;
                C19981l.m26525g(it, "it");
                return Integer.valueOf(it.f66782g);
            default:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                int i10 = MilestoneFullScreenFragment.f49743c;
                C19981l.m26525g(semantics, "$this$semantics");
                return Unit.f64582a;
        }
    }
}
