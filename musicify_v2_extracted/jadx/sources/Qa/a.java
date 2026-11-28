package Qa;

import Qj.u0;
import Rb.n;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel;
import com.apple.android.music.settings.viewmodel.AccountSettingsViewModel;
import com.apple.android.music.utils.i1;
import com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt;
import java.util.NavigableMap;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p202ja.L0;
import p446w0.C6511v;
import p446w0.C6513v1;
import p506z0.T;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15779a;

    public /* synthetic */ a(int i10) {
        this.f15779a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f15779a) {
            case 0:
                return AccountSettingsViewModel.mediaApi_delegate$lambda$0();
            case 1:
                n.a("LocalAppleShapes");
                throw null;
            case 2:
                return Unit.f62964a;
            case 3:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                int[] intArray = AppleMusicApplication.a.a().getResources().getIntArray(R.array.sf_font_tracking_text_size);
                l.f(intArray, "getIntArray(...)");
                int[] intArray2 = AppleMusicApplication.a.a().getResources().getIntArray(R.array.sf_font_tracking_font_units);
                l.f(intArray2, "getIntArray(...)");
                return (NavigableMap) i1.f51304e.invoke(intArray, intArray2);
            case 4:
                return AppleDialogKt.AppleDialogPreviewTextFields$lambda$20$lambda$19();
            case 5:
                L0 l10 = L0.f60507a;
                return Q0.E(L0.a().c(L0.f60511e, "-1"), L0.f60508b, u0.a.f16218a, "-1");
            case 6:
                T t9 = C6511v.f79860a;
                return C6513v1.f79865a;
            default:
                return PaginatedPathRoomViewModel.mStatusResult_delegate$lambda$1();
        }
    }
}
