package p116F7;

import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.listennow.ListenNowUnsubscribedViewModel;
import com.apple.android.music.storeapi.stores.proxy.UserProfileStoreProxy;
import java.util.ArrayList;
import p803oi.InterfaceC21222a;
import p864s2.C23013a;

/* JADX INFO: renamed from: F7.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1326i implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4014a;

    public /* synthetic */ C1326i(int i10) {
        this.f4014a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f4014a) {
            case 0:
                return BaseCollectionViewModel._isAddMusicMode_delegate$lambda$1();
            case 1:
                return new C23013a();
            case 2:
                return SelectPlaylistViewModel.m15591xc234346b();
            case 3:
                return ListenNowEpoxyController.mSocialHelper_delegate$lambda$10();
            case 4:
                return ListenNowUnsubscribedViewModel.mEpoxyBundle_delegate$lambda$1();
            case 5:
                return "Error loading more follow requests";
            case 6:
                return UserProfileStoreProxy.INSTANCE.create();
            default:
                return new ArrayList();
        }
    }
}
