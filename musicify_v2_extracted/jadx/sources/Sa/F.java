package Sa;

import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.data.storeplatform.ProfileKind;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import kotlin.Unit;
import p331q0.C5797z0;
import p506z0.E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19209a;

    public /* synthetic */ F(int i10) {
        this.f19209a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19209a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return SelectPlaylistViewModel.suggestedPlaylistResultLiveData_delegate$lambda$0();
            case 2:
                return ListenNowEpoxyController.mCompDisposable_delegate$lambda$8();
            case 3:
                return C4.f.h(Boolean.FALSE);
            case 4:
                return "classical bubble tip";
            case 5:
                return ProfileKind._init_$_anonymous_();
            default:
                E1 e10 = C5797z0.f69348a;
                return null;
        }
    }
}
