package p388Sa;

import bi.C10085x;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.C15566i1;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorSchemeKt;
import java.util.NavigableMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p048C4.C0558f;
import p803oi.InterfaceC21222a;
import p807p0.C21323a0;
import p984z0.C25551T;

/* JADX INFO: renamed from: Sa.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5764A implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19451a;

    public /* synthetic */ C5764A(int i10) {
        this.f19451a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19451a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return C0558f.m1093h(C10085x.f36819a);
            case 2:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                int[] intArray = AppleMusicApplication.C10541a.m15193a().getResources().getIntArray(R.array.sf_rounded_font_tracking_text_size);
                C19981l.m26524f(intArray, "getIntArray(...)");
                int[] intArray2 = AppleMusicApplication.C10541a.m15193a().getResources().getIntArray(R.array.sf_rounded_font_tracking_font_units);
                C19981l.m26524f(intArray2, "getIntArray(...)");
                return (NavigableMap) C15566i1.f52685e.invoke(intArray, intArray2);
            case 3:
                return new ConfigurationStore();
            case 4:
                C25551T c25551t = C21323a0.f69254a;
                return null;
            case 5:
                C20618O.f66915a.getClass();
                C20618O.m27181j();
                return Unit.f64582a;
            default:
                return OnBoardingKitColorSchemeKt.LocalOnBoardingKitColorScheme$lambda$0();
        }
    }
}
