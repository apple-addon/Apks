package p116F7;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.storeapi.stores.proxy.DeviceStoreProxy;
import java.util.ArrayList;
import kotlin.Unit;
import p048C4.C0558f;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: F7.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1328k implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4017a;

    public /* synthetic */ C1328k(int i10) {
        this.f4017a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f4017a) {
            case 0:
                return BaseCollectionViewModel._footerData_delegate$lambda$6();
            case 1:
                return Unit.f64582a;
            case 2:
                int i10 = ChildAccountCreationNameFragment.f44553e;
                return C0558f.m1093h("");
            case 3:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                return new ArrayList();
            case 4:
                return ListenNowViewModel.mRecommendationsResult_delegate$lambda$1();
            case 5:
                return C0558f.m1093h(Boolean.FALSE);
            default:
                return DeviceStoreProxy.INSTANCE.create();
        }
    }
}
