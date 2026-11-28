package F7;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.storeapi.stores.proxy.DeviceStoreProxy;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: F7.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1132k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4004a;

    public /* synthetic */ C1132k(int i10) {
        this.f4004a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f4004a) {
            case 0:
                return BaseCollectionViewModel._footerData_delegate$lambda$6();
            case 1:
                return Unit.f62964a;
            case 2:
                int i10 = ChildAccountCreationNameFragment.f43335e;
                return C4.f.h("");
            case 3:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                return new ArrayList();
            case 4:
                return ListenNowViewModel.mRecommendationsResult_delegate$lambda$1();
            case 5:
                return C4.f.h(Boolean.FALSE);
            default:
                return DeviceStoreProxy.INSTANCE.create();
        }
    }
}
