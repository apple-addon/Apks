package Rb;

import android.os.PowerManager;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse;
import p506z0.E1;

/* JADX INFO: renamed from: Rb.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1879h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17000a;

    public /* synthetic */ C1879h(int i10) {
        this.f17000a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f17000a) {
            case 0:
                E1 e10 = n.f17006a;
                return Boolean.TRUE;
            case 1:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return new PlaylistDialogJNIConnectorKotlin();
            case 2:
                com.apple.android.music.search.d dVar = SearchLandingFragment.l;
                return p042bi.o.v(new p160h8.a(R.id.header_page_c_listen_now_container, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
            case 3:
                return C4.f.h("");
            case 4:
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                return AppleMusicApplication.a.c().e();
            case 5:
                AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f37873Q;
                Object systemService = AppleMusicApplication.a.a().getSystemService("power");
                if (systemService instanceof PowerManager) {
                    return (PowerManager) systemService;
                }
                return null;
            case 6:
                return DeviceOffersResponse._childSerializers$_anonymous_$0();
            default:
                return L0.a.k("com.apple.android.music.mediaapi.others.SearchSectionType", p515z9.f.values());
        }
    }
}
