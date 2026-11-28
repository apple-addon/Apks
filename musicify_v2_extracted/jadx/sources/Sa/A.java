package Sa;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.i1;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorSchemeKt;
import java.util.NavigableMap;
import kotlin.Unit;
import p311p0.C5617a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19204a;

    public /* synthetic */ A(int i10) {
        this.f19204a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19204a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return C4.f.h(p042bi.x.f36258a);
            case 2:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                int[] intArray = AppleMusicApplication.a.a().getResources().getIntArray(R.array.sf_rounded_font_tracking_text_size);
                kotlin.jvm.internal.l.f(intArray, "getIntArray(...)");
                int[] intArray2 = AppleMusicApplication.a.a().getResources().getIntArray(R.array.sf_rounded_font_tracking_font_units);
                kotlin.jvm.internal.l.f(intArray2, "getIntArray(...)");
                return (NavigableMap) i1.f51304e.invoke(intArray, intArray2);
            case 3:
                return new ConfigurationStore();
            case 4:
                p506z0.T t9 = C5617a0.f67574a;
                return null;
            case 5:
                p263mc.O.f65263a.getClass();
                p263mc.O.j();
                return Unit.f62964a;
            default:
                return OnBoardingKitColorSchemeKt.LocalOnBoardingKitColorScheme$lambda$0();
        }
    }
}
