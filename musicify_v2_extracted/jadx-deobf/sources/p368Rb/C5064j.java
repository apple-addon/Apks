package p368Rb;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.groupings.EditorialGroupingPageViewModel;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse;
import java.util.ArrayList;
import kotlin.Unit;
import p048C4.C0558f;
import p669h8.C18884a;
import p803oi.InterfaceC21222a;
import p822q0.C21731B;
import p822q0.C21761Q;
import p984z0.C25519E1;

/* JADX INFO: renamed from: Rb.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5064j implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17218a;

    public /* synthetic */ C5064j(int i10) {
        this.f17218a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f17218a) {
            case 0:
                C5068n.m7361a("LocalScrollToTopSignalFlow");
                throw null;
            case 1:
                return Unit.f64582a;
            case 2:
                return Unit.f64582a;
            case 3:
                return EditorialGroupingPageViewModel.internalExtrasLiveResult_delegate$lambda$4();
            case 4:
                return C0558f.m1093h(Boolean.FALSE);
            case 5:
                return Unit.f64582a;
            case 6:
                int i10 = LibraryComposeContentFragment.f45610U;
                return new ArrayList();
            case 7:
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                return C10076o.m14392v(new C18884a(R.id.header_page_c_listen_now_container, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
            case 8:
                return UpdateTokenResponse._childSerializers$_anonymous_$0();
            default:
                C25519E1 c25519e1 = C21761Q.f70695a;
                return C21731B.f70626a;
        }
    }
}
