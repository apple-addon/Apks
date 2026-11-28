package p212K;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.radio2.C14262w;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import kotlin.Unit;
import p669h8.C18884a;
import p803oi.InterfaceC21222a;
import p920w0.C24156n6;
import p963y0.C25243W;
import p985z1.C25665X;

/* JADX INFO: renamed from: K.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2983V0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9666a;

    public /* synthetic */ C2983V0(int i10) {
        this.f9666a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f9666a) {
            case 0:
                return new C2981U0();
            case 1:
                return Unit.f64582a;
            case 2:
                return ListenNowViewModel.mUpsellBannerResult_delegate$lambda$5();
            case 3:
                return "AppleCuratorViewModel: Failed to get curator or grouping data";
            case 4:
                BannerTargetLocation bannerTargetLocation = C14262w.f49528U;
                return C10076o.m14392v(new C18884a(R.id.header_page_c_title_relative_layout, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
            case 5:
                return AMSStableIdentifier.KNOWN_APPLE_APPS_delegate$lambda$0();
            case 6:
                return "Error loading more social room items";
            case 7:
                return Integer.valueOf(R.drawable.placeholder_video);
            case 8:
                return Float.valueOf(1.0f);
            default:
                C25665X c25665x = C25243W.f86381d;
                C25665X c25665x2 = C25243W.f86382e;
                C25665X c25665x3 = C25243W.f86383f;
                C25665X c25665x4 = C25243W.f86384g;
                C25665X c25665x5 = C25243W.f86385h;
                C25665X c25665x6 = C25243W.f86386i;
                C25665X c25665x7 = C25243W.f86390m;
                C25665X c25665x8 = C25243W.f86391n;
                C25665X c25665x9 = C25243W.f86392o;
                C25665X c25665x10 = C25243W.f86378a;
                C25665X c25665x11 = C25243W.f86379b;
                C25665X c25665x12 = C25243W.f86380c;
                C25665X c25665x13 = C25243W.f86387j;
                C25665X c25665x14 = C25243W.f86388k;
                C25665X c25665x15 = C25243W.f86389l;
                return new C24156n6(c25665x, c25665x2, c25665x3, c25665x4, c25665x5, c25665x6, c25665x7, c25665x8, c25665x9, c25665x10, c25665x11, c25665x12, c25665x13, c25665x14, c25665x15, c25665x, c25665x2, c25665x3, c25665x4, c25665x5, c25665x6, c25665x7, c25665x8, c25665x9, c25665x10, c25665x11, c25665x12, c25665x13, c25665x14, c25665x15);
        }
    }
}
