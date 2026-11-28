package p346Qa;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel;
import com.apple.android.music.settings.viewmodel.AccountSettingsViewModel;
import com.apple.android.music.utils.C15566i1;
import com.apple.mediaservices.amsuikit.p588ui.components.AppleDialogKt;
import java.util.NavigableMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p355Qj.InterfaceC4893u0;
import p368Rb.C5068n;
import p712ja.C19388L0;
import p803oi.InterfaceC21222a;
import p920w0.C24207v;
import p920w0.C24209v1;
import p984z0.C25551T;

/* JADX INFO: renamed from: Qa.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4775a implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15975a;

    public /* synthetic */ C4775a(int i10) {
        this.f15975a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f15975a) {
            case 0:
                return AccountSettingsViewModel.mediaApi_delegate$lambda$0();
            case 1:
                C5068n.m7361a("LocalAppleShapes");
                throw null;
            case 2:
                return Unit.f64582a;
            case 3:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                int[] intArray = AppleMusicApplication.C10541a.m15193a().getResources().getIntArray(R.array.sf_font_tracking_text_size);
                C19981l.m26524f(intArray, "getIntArray(...)");
                int[] intArray2 = AppleMusicApplication.C10541a.m15193a().getResources().getIntArray(R.array.sf_font_tracking_font_units);
                C19981l.m26524f(intArray2, "getIntArray(...)");
                return (NavigableMap) C15566i1.f52685e.invoke(intArray, intArray2);
            case 4:
                return AppleDialogKt.AppleDialogPreviewTextFields$lambda$20$lambda$19();
            case 5:
                C19388L0 c19388l0 = C19388L0.f62081a;
                return C12947Q0.m16667E(C19388L0.m25696a().m25678c(C19388L0.f62085e, "-1"), C19388L0.f62082b, InterfaceC4893u0.a.f16418a, "-1");
            case 6:
                C25551T c25551t = C24207v.f81678a;
                return C24209v1.f81683a;
            default:
                return PaginatedPathRoomViewModel.mStatusResult_delegate$lambda$1();
        }
    }
}
