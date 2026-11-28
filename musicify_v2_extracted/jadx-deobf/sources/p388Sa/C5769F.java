package p388Sa;

import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.data.storeplatform.ProfileKind;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import kotlin.Unit;
import p048C4.C0558f;
import p803oi.InterfaceC21222a;
import p822q0.C21840z0;
import p984z0.C25519E1;

/* JADX INFO: renamed from: Sa.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5769F implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19456a;

    public /* synthetic */ C5769F(int i10) {
        this.f19456a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19456a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return SelectPlaylistViewModel.suggestedPlaylistResultLiveData_delegate$lambda$0();
            case 2:
                return ListenNowEpoxyController.mCompDisposable_delegate$lambda$8();
            case 3:
                return C0558f.m1093h(Boolean.FALSE);
            case 4:
                return "classical bubble tip";
            case 5:
                return ProfileKind._init_$_anonymous_();
            default:
                C25519E1 c25519e1 = C21840z0.f71053a;
                return null;
        }
    }
}
