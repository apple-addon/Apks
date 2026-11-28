package p135G5;

import androidx.window.extensions.layout.WindowLayoutComponent;
import com.apple.android.music.icloud2.fragment.FamilyInfoFragment;
import com.apple.android.music.profiles2.GenericProfileViewModel;
import com.apple.android.music.radio2.RadioViewModel;
import com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel;
import com.apple.android.music.songcredits.SongCreditsViewModel;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import kotlin.Unit;
import p112F3.C1255m;
import p114F5.C1282d;
import p114F5.C1284f;
import p176I5.C2259a;
import p176I5.C2261c;
import p176I5.C2262d;
import p176I5.C2263e;
import p176I5.C2264f;
import p438V0.C7017y;
import p803oi.InterfaceC21222a;
import p822q0.C21817o;

/* JADX INFO: renamed from: G5.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1552h implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5076a;

    public /* synthetic */ C1552h(int i10) {
        this.f5076a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        WindowLayoutComponent windowLayoutComponentM2660a;
        Object c2261c;
        switch (this.f5076a) {
            case 0:
                try {
                    ClassLoader classLoader = InterfaceC1553i.class.getClassLoader();
                    C1551g c1551g = classLoader != null ? new C1551g(classLoader, new C1282d(classLoader)) : null;
                    if (c1551g == null || (windowLayoutComponentM2660a = c1551g.m2660a()) == null) {
                        return null;
                    }
                    C1282d c1282d = new C1282d(classLoader);
                    C1284f.f3901a.getClass();
                    int iM2243a = C1284f.m2243a();
                    if (iM2243a >= 9) {
                        c2261c = new C2264f(windowLayoutComponentM2660a, c1282d);
                    } else if (iM2243a >= 6) {
                        c2261c = new C2263e(windowLayoutComponentM2660a, c1282d);
                    } else if (iM2243a >= 2) {
                        c2261c = new C2262d(windowLayoutComponentM2660a, c1282d);
                    } else {
                        c2261c = iM2243a == 1 ? new C2261c(windowLayoutComponentM2660a, c1282d) : new C2259a();
                    }
                    return c2261c;
                } catch (Throwable unused) {
                    return null;
                }
            case 1:
                return Unit.f64582a;
            case 2:
                return SDKLinkedAppsSettingsViewModel.gson_delegate$lambda$1();
            case 3:
                int i10 = FamilyInfoFragment.f44578e;
                return Unit.f64582a;
            case 4:
                return RadioViewModel.mInternalBannerResult_delegate$lambda$9();
            case 5:
                return AMSUIKitThemeKt.LocalAMSUIKitModalBottomSheetTheme$lambda$0();
            case 6:
                return SongCreditsViewModel.mediaApi_delegate$lambda$1();
            case 7:
                return GenericProfileViewModel.mGenericProfileResult_delegate$lambda$0();
            default:
                long jM2191e = C1255m.m2191e(4284612846L);
                long jM2191e2 = C1255m.m2191e(4281794739L);
                long jM2191e3 = C1255m.m2191e(4278442694L);
                long jM2191e4 = C1255m.m2191e(4278290310L);
                long j10 = C7017y.f23608e;
                long jM2191e5 = C1255m.m2191e(4289724448L);
                long j11 = C7017y.f23605b;
                return new C21817o(jM2191e, jM2191e2, jM2191e3, jM2191e4, j10, j10, jM2191e5, j10, j11, j11, j11, j10);
        }
    }
}
