package G5;

import V0.C2558y;
import androidx.window.extensions.layout.WindowLayoutComponent;
import com.apple.android.music.icloud2.fragment.FamilyInfoFragment;
import com.apple.android.music.profiles2.GenericProfileViewModel;
import com.apple.android.music.radio2.RadioViewModel;
import com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel;
import com.apple.android.music.songcredits.SongCreditsViewModel;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import kotlin.Unit;
import p331q0.C5775o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5038a;

    public /* synthetic */ h(int i10) {
        this.f5038a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        WindowLayoutComponent windowLayoutComponentA;
        Object cVar;
        switch (this.f5038a) {
            case 0:
                try {
                    ClassLoader classLoader = i.class.getClassLoader();
                    g gVar = classLoader != null ? new g(classLoader, new F5.d(classLoader)) : null;
                    if (gVar == null || (windowLayoutComponentA = gVar.a()) == null) {
                        return null;
                    }
                    F5.d dVar = new F5.d(classLoader);
                    F5.f.f3888a.getClass();
                    int iA = F5.f.a();
                    if (iA >= 9) {
                        cVar = new I5.f(windowLayoutComponentA, dVar);
                    } else if (iA >= 6) {
                        cVar = new I5.e(windowLayoutComponentA, dVar);
                    } else if (iA >= 2) {
                        cVar = new I5.d(windowLayoutComponentA, dVar);
                    } else {
                        cVar = iA == 1 ? new I5.c(windowLayoutComponentA, dVar) : new I5.a();
                    }
                    return cVar;
                } catch (Throwable unused) {
                    return null;
                }
            case 1:
                return Unit.f62964a;
            case 2:
                return SDKLinkedAppsSettingsViewModel.gson_delegate$lambda$1();
            case 3:
                int i10 = FamilyInfoFragment.f43360e;
                return Unit.f62964a;
            case 4:
                return RadioViewModel.mInternalBannerResult_delegate$lambda$9();
            case 5:
                return AMSUIKitThemeKt.LocalAMSUIKitModalBottomSheetTheme$lambda$0();
            case 6:
                return SongCreditsViewModel.mediaApi_delegate$lambda$1();
            case 7:
                return GenericProfileViewModel.mGenericProfileResult_delegate$lambda$0();
            default:
                long jE = F3.m.e(4284612846L);
                long jE2 = F3.m.e(4281794739L);
                long jE3 = F3.m.e(4278442694L);
                long jE4 = F3.m.e(4278290310L);
                long j10 = C2558y.f23307e;
                long jE5 = F3.m.e(4289724448L);
                long j11 = C2558y.f23304b;
                return new C5775o(jE, jE2, jE3, jE4, j10, j10, jE5, j10, j11, j11, j11, j10);
        }
    }
}
