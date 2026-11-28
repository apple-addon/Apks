package I;

import com.apple.android.music.R;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.storeapi.stores.proxy.AccountStoreProxy;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6613a;

    public /* synthetic */ I0(int i10) {
        this.f6613a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f6613a) {
            case 0:
                M0.t tVar = new M0.t(new J0(0));
                tVar.d();
                return tVar;
            case 1:
                return Unit.f62964a;
            case 2:
                return ListenNowEpoxyController.mRemovedRecommendedFriendIds_delegate$lambda$11();
            case 3:
                int i10 = GenericProfileFragment.f47608y;
                return p042bi.o.v(new p160h8.a(R.id.header_image_and_title, R.id.header_page_b_top_main_title, R.id.app_bar_layout), new p160h8.a(R.id.header_image_and_title, R.id.header_page_b_top_imageview, 0));
            default:
                return AccountStoreProxy.INSTANCE.create();
        }
    }
}
