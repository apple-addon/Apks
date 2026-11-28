package F7;

import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.listennow.ListenNowUnsubscribedViewModel;
import com.apple.android.music.storeapi.stores.proxy.UserProfileStoreProxy;
import java.util.ArrayList;

/* JADX INFO: renamed from: F7.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1130i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4001a;

    public /* synthetic */ C1130i(int i10) {
        this.f4001a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f4001a) {
            case 0:
                return BaseCollectionViewModel._isAddMusicMode_delegate$lambda$1();
            case 1:
                return new p373s2.a();
            case 2:
                return SelectPlaylistViewModel.libraryUserPlaylistWithAddToPlaylistItemResultLiveData_delegate$lambda$2();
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
