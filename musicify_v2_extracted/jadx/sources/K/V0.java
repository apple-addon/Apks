package K;

import com.apple.android.music.R;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import kotlin.Unit;
import p446w0.n6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9554a;

    public /* synthetic */ V0(int i10) {
        this.f9554a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f9554a) {
            case 0:
                return new U0();
            case 1:
                return Unit.f62964a;
            case 2:
                return ListenNowViewModel.mUpsellBannerResult_delegate$lambda$5();
            case 3:
                return "AppleCuratorViewModel: Failed to get curator or grouping data";
            case 4:
                BannerTargetLocation bannerTargetLocation = com.apple.android.music.radio2.w.f48228U;
                return p042bi.o.v(new p160h8.a(R.id.header_page_c_title_relative_layout, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
            case 5:
                return AMSStableIdentifier.KNOWN_APPLE_APPS_delegate$lambda$0();
            case 6:
                return "Error loading more social room items";
            case 7:
                return Integer.valueOf(R.drawable.placeholder_video);
            case 8:
                return Float.valueOf(1.0f);
            default:
                p507z1.X x10 = p486y0.W.f84509d;
                p507z1.X x11 = p486y0.W.f84510e;
                p507z1.X x12 = p486y0.W.f84511f;
                p507z1.X x13 = p486y0.W.f84512g;
                p507z1.X x14 = p486y0.W.f84513h;
                p507z1.X x15 = p486y0.W.f84514i;
                p507z1.X x16 = p486y0.W.f84517m;
                p507z1.X x17 = p486y0.W.f84518n;
                p507z1.X x18 = p486y0.W.f84519o;
                p507z1.X x19 = p486y0.W.f84506a;
                p507z1.X x20 = p486y0.W.f84507b;
                p507z1.X x21 = p486y0.W.f84508c;
                p507z1.X x22 = p486y0.W.f84515j;
                p507z1.X x23 = p486y0.W.f84516k;
                p507z1.X x24 = p486y0.W.l;
                return new n6(x10, x11, x12, x13, x14, x15, x16, x17, x18, x19, x20, x21, x22, x23, x24, x10, x11, x12, x13, x14, x15, x16, x17, x18, x19, x20, x21, x22, x23, x24);
        }
    }
}
