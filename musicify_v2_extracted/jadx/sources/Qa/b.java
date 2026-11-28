package Qa;

import Qj.u0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider;
import com.apple.android.music.room.viewmodel.PathRoomViewModel;
import com.apple.android.music.settings.viewmodel.AccountSettingsViewModel;
import com.apple.android.music.utils.i1;
import com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt;
import java.util.NavigableMap;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p202ja.L0;
import p263mc.O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15780a;

    public /* synthetic */ b(int i10) {
        this.f15780a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f15780a) {
            case 0:
                return AccountSettingsViewModel.socialProfileApi_delegate$lambda$1();
            case 1:
                return new Qd.b();
            case 2:
                return Unit.f62964a;
            case 3:
                return FPDIDrmSessionManagerProvider.provisioningDelegate_delegate$lambda$0();
            case 4:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                int[] intArray = AppleMusicApplication.a.a().getResources().getIntArray(R.array.tight_sf_font_tracking_text_size);
                l.f(intArray, "getIntArray(...)");
                int[] intArray2 = AppleMusicApplication.a.a().getResources().getIntArray(R.array.tight_sf_font_tracking_font_units);
                l.f(intArray2, "getIntArray(...)");
                return (NavigableMap) i1.f51304e.invoke(intArray, intArray2);
            case 5:
                return AppleDialogKt.AppleDialogPreviewTextFields$lambda$22$lambda$21();
            case 6:
                return Long.valueOf(System.nanoTime());
            case 7:
                L0 l10 = L0.f60507a;
                return Q0.E(L0.a().c(L0.f60514h, ""), L0.f60508b, u0.a.f16218a, "");
            case 8:
                O.f65263a.getClass();
                O.j();
                return Unit.f62964a;
            default:
                return PathRoomViewModel.mSeeAllResult_delegate$lambda$0();
        }
    }
}
