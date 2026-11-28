package I;

import H.InterfaceC1183q;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.bindings.accounts.CookieProvider;
import com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6610a;

    public /* synthetic */ H0(int i10) {
        this.f6610a = i10;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ai.k, java.lang.Object] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6610a) {
            case 0:
                C1244i0 c1244i0 = (C1244i0) obj;
                c1244i0.getClass();
                ((M0.t) P0.f6664b.getValue()).c(c1244i0, P0.f6663a, null);
                return Unit.f62964a;
            case 1:
                return Unit.f62964a;
            case 2:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$11(((Boolean) obj).booleanValue());
            case 3:
                return Unit.f62964a;
            case 4:
                ActivityC2871t activity = (ActivityC2871t) obj;
                kotlin.jvm.internal.l.g(activity, "activity");
                return Boolean.valueOf(Xa.c.e());
            case 5:
                return CookieProvider.getCookies$lambda$2((HTTPCookieVector) obj);
            case 6:
                return UIKitNavigationBarKt.NavButton$lambda$13$lambda$12((InterfaceC1183q) obj);
            case 7:
                p258m7.d it = (p258m7.d) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Integer.valueOf(it.f65130g);
            default:
                p447w1.L semantics = (p447w1.L) obj;
                int i10 = MilestoneFullScreenFragment.f48385c;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                return Unit.f62964a;
        }
    }
}
