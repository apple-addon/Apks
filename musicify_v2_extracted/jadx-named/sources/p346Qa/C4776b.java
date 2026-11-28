package p346Qa;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider;
import com.apple.android.music.room.viewmodel.PathRoomViewModel;
import com.apple.android.music.settings.viewmodel.AccountSettingsViewModel;
import com.apple.android.music.utils.C15566i1;
import com.apple.mediaservices.amsuikit.p588ui.components.AppleDialogKt;
import java.util.NavigableMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p349Qd.C4787b;
import p355Qj.InterfaceC4893u0;
import p712ja.C19388L0;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Qa.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4776b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15976a;

    public /* synthetic */ C4776b(int i10) {
        this.f15976a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f15976a) {
            case 0:
                return AccountSettingsViewModel.socialProfileApi_delegate$lambda$1();
            case 1:
                return new C4787b();
            case 2:
                return Unit.f64582a;
            case 3:
                return FPDIDrmSessionManagerProvider.provisioningDelegate_delegate$lambda$0();
            case 4:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                int[] intArray = AppleMusicApplication.C10541a.m15193a().getResources().getIntArray(R.array.tight_sf_font_tracking_text_size);
                C19981l.m26524f(intArray, "getIntArray(...)");
                int[] intArray2 = AppleMusicApplication.C10541a.m15193a().getResources().getIntArray(R.array.tight_sf_font_tracking_font_units);
                C19981l.m26524f(intArray2, "getIntArray(...)");
                return (NavigableMap) C15566i1.f52685e.invoke(intArray, intArray2);
            case 5:
                return AppleDialogKt.AppleDialogPreviewTextFields$lambda$22$lambda$21();
            case 6:
                return Long.valueOf(System.nanoTime());
            case 7:
                C19388L0 c19388l0 = C19388L0.f62081a;
                return C12947Q0.m16667E(C19388L0.m25696a().m25678c(C19388L0.f62088h, ""), C19388L0.f62082b, InterfaceC4893u0.a.f16418a, "");
            case 8:
                C20618O.f66915a.getClass();
                C20618O.m27181j();
                return Unit.f64582a;
            default:
                return PathRoomViewModel.mSeeAllResult_delegate$lambda$0();
        }
    }
}
