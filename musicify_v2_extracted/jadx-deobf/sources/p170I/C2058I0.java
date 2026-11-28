package p170I;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.storeapi.stores.proxy.AccountStoreProxy;
import kotlin.Unit;
import p253M0.C3587t;
import p669h8.C18884a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: I.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2058I0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6678a;

    public /* synthetic */ C2058I0(int i10) {
        this.f6678a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f6678a) {
            case 0:
                C3587t c3587t = new C3587t(new C2060J0(0));
                c3587t.m5564d();
                return c3587t;
            case 1:
                return Unit.f64582a;
            case 2:
                return ListenNowEpoxyController.mRemovedRecommendedFriendIds_delegate$lambda$11();
            case 3:
                int i10 = GenericProfileFragment.f48895y;
                return C10076o.m14392v(new C18884a(R.id.header_image_and_title, R.id.header_page_b_top_main_title, R.id.app_bar_layout), new C18884a(R.id.header_image_and_title, R.id.header_page_b_top_imageview, 0));
            default:
                return AccountStoreProxy.INSTANCE.create();
        }
    }
}
