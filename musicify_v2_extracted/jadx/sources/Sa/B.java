package Sa;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment;
import com.apple.android.music.storeapi.stores.EncryptedKeyStore;
import com.apple.android.music.utils.i1;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstantsKt;
import java.util.NavigableMap;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class B implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19205a;

    public /* synthetic */ B(int i10) {
        this.f19205a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19205a) {
            case 0:
                return Unit.f62964a;
            case 1:
                int i10 = ChildAccountCreationAskToBuyFragment.f43313f;
                return C4.f.h(Boolean.TRUE);
            case 2:
                return NewPlaylistFragment.mTitleScrollListenerContainerList_delegate$lambda$0();
            case 3:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                int[] intArray = AppleMusicApplication.a.a().getResources().getIntArray(R.array.tight_sf_rounded_font_tracking_text_size);
                kotlin.jvm.internal.l.f(intArray, "getIntArray(...)");
                int[] intArray2 = AppleMusicApplication.a.a().getResources().getIntArray(R.array.tight_sf_rounded_font_tracking_font_units);
                kotlin.jvm.internal.l.f(intArray2, "getIntArray(...)");
                return (NavigableMap) i1.f51304e.invoke(intArray, intArray2);
            case 4:
                return new EncryptedKeyStore();
            default:
                return OnBoardingKitConstantsKt.LocalOnBoardingKitConstants$lambda$0();
        }
    }
}
