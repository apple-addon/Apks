package p388Sa;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment;
import com.apple.android.music.storeapi.stores.EncryptedKeyStore;
import com.apple.android.music.utils.C15566i1;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstantsKt;
import java.util.NavigableMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sa.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5765B implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19452a;

    public /* synthetic */ C5765B(int i10) {
        this.f19452a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19452a) {
            case 0:
                return Unit.f64582a;
            case 1:
                int i10 = ChildAccountCreationAskToBuyFragment.f44531f;
                return C0558f.m1093h(Boolean.TRUE);
            case 2:
                return NewPlaylistFragment.mTitleScrollListenerContainerList_delegate$lambda$0();
            case 3:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                int[] intArray = AppleMusicApplication.C10541a.m15193a().getResources().getIntArray(R.array.tight_sf_rounded_font_tracking_text_size);
                C19981l.m26524f(intArray, "getIntArray(...)");
                int[] intArray2 = AppleMusicApplication.C10541a.m15193a().getResources().getIntArray(R.array.tight_sf_rounded_font_tracking_font_units);
                C19981l.m26524f(intArray2, "getIntArray(...)");
                return (NavigableMap) C15566i1.f52685e.invoke(intArray, intArray2);
            case 4:
                return new EncryptedKeyStore();
            default:
                return OnBoardingKitConstantsKt.LocalOnBoardingKitConstants$lambda$0();
        }
    }
}
