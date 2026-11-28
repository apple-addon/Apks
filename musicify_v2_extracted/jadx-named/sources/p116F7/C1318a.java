package p116F7;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection2.viewmodel.AlbumViewModel;
import com.apple.android.music.listennow.ListenNowRoomViewModel;
import com.apple.android.music.utils.C15566i1;
import java.util.NavigableMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p713jb.C19494s;
import p803oi.InterfaceC21222a;
import p822q0.C21790d0;
import p984z0.C25519E1;

/* JADX INFO: renamed from: F7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1318a implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4002a;

    public /* synthetic */ C1318a(int i10) {
        this.f4002a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f4002a) {
            case 0:
                return AlbumViewModel._showCompleteAlbumRowVisible_delegate$lambda$0();
            case 1:
                return Unit.f64582a;
            case 2:
                return ListenNowRoomViewModel.mSeeAllRecommendationResult_delegate$lambda$0();
            case 3:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                int[] intArray = AppleMusicApplication.C10541a.m15193a().getResources().getIntArray(R.array.heavy_sf_rounded_font_tracking_text_size);
                C19981l.m26524f(intArray, "getIntArray(...)");
                int[] intArray2 = AppleMusicApplication.C10541a.m15193a().getResources().getIntArray(R.array.heavy_sf_rounded_font_tracking_font_units);
                C19981l.m26524f(intArray2, "getIntArray(...)");
                return (NavigableMap) C15566i1.f52685e.invoke(intArray, intArray2);
            case 4:
                return new C19494s();
            default:
                C25519E1 c25519e1 = C21790d0.f70823a;
                return Boolean.TRUE;
        }
    }
}
