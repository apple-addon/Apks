package p368Rb;

import android.os.PowerManager;
import bi.C10076o;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse;
import p048C4.C0558f;
import p234L0.C3408a;
import p669h8.C18884a;
import p803oi.InterfaceC21222a;
import p984z0.C25519E1;
import p993z9.EnumC25768f;

/* JADX INFO: renamed from: Rb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5062h implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17216a;

    public /* synthetic */ C5062h(int i10) {
        this.f17216a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f17216a) {
            case 0:
                C25519E1 c25519e1 = C5068n.f17222a;
                return Boolean.TRUE;
            case 1:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return new PlaylistDialogJNIConnectorKotlin();
            case 2:
                C14660d c14660d = SearchLandingFragment.f50202l;
                return C10076o.m14392v(new C18884a(R.id.header_page_c_listen_now_container, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
            case 3:
                return C0558f.m1093h("");
            case 4:
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                return AppleMusicApplication.C10541a.m15195c().m15187e();
            case 5:
                AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f38470Q;
                Object systemService = AppleMusicApplication.C10541a.m15193a().getSystemService("power");
                if (systemService instanceof PowerManager) {
                    return (PowerManager) systemService;
                }
                return null;
            case 6:
                return DeviceOffersResponse._childSerializers$_anonymous_$0();
            default:
                return C3408a.m5306k("com.apple.android.music.mediaapi.others.SearchSectionType", EnumC25768f.values());
        }
    }
}
