package F7;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection2.viewmodel.AlbumViewModel;
import com.apple.android.music.listennow.ListenNowRoomViewModel;
import com.apple.android.music.utils.i1;
import java.util.NavigableMap;
import kotlin.Unit;
import p331q0.C5754d0;
import p506z0.E1;

/* JADX INFO: renamed from: F7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1122a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3989a;

    public /* synthetic */ C1122a(int i10) {
        this.f3989a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f3989a) {
            case 0:
                return AlbumViewModel._showCompleteAlbumRowVisible_delegate$lambda$0();
            case 1:
                return Unit.f62964a;
            case 2:
                return ListenNowRoomViewModel.mSeeAllRecommendationResult_delegate$lambda$0();
            case 3:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                int[] intArray = AppleMusicApplication.a.a().getResources().getIntArray(R.array.heavy_sf_rounded_font_tracking_text_size);
                kotlin.jvm.internal.l.f(intArray, "getIntArray(...)");
                int[] intArray2 = AppleMusicApplication.a.a().getResources().getIntArray(R.array.heavy_sf_rounded_font_tracking_font_units);
                kotlin.jvm.internal.l.f(intArray2, "getIntArray(...)");
                return (NavigableMap) i1.f51304e.invoke(intArray, intArray2);
            case 4:
                return new p203jb.s();
            default:
                E1 e10 = C5754d0.f69125a;
                return Boolean.TRUE;
        }
    }
}
