package Rb;

import com.apple.android.music.R;
import com.apple.android.music.groupings.EditorialGroupingPageViewModel;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse;
import java.util.ArrayList;
import kotlin.Unit;
import p331q0.Q;
import p506z0.E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17002a;

    public /* synthetic */ j(int i10) {
        this.f17002a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f17002a) {
            case 0:
                n.a("LocalScrollToTopSignalFlow");
                throw null;
            case 1:
                return Unit.f62964a;
            case 2:
                return Unit.f62964a;
            case 3:
                return EditorialGroupingPageViewModel.internalExtrasLiveResult_delegate$lambda$4();
            case 4:
                return C4.f.h(Boolean.FALSE);
            case 5:
                return Unit.f62964a;
            case 6:
                int i10 = LibraryComposeContentFragment.f44381U;
                return new ArrayList();
            case 7:
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                return p042bi.o.v(new p160h8.a(R.id.header_page_c_listen_now_container, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
            case 8:
                return UpdateTokenResponse._childSerializers$_anonymous_$0();
            default:
                E1 e10 = Q.f68998a;
                return p331q0.B.f68929a;
        }
    }
}
