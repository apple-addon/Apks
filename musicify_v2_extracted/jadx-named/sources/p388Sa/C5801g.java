package p388Sa;

import com.apple.android.music.mediaapi.models.Editorial;
import com.apple.android.music.radio2.RadioViewModel;
import kotlin.Unit;
import p017Ah.C0135a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sa.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5801g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19537a;

    public /* synthetic */ C5801g(int i10) {
        this.f19537a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19537a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return new C0135a();
            case 2:
                return Editorial._init_$_anonymous_();
            case 3:
                return RadioViewModel.mCipEligibleLiveData_delegate$lambda$2();
            default:
                return Float.valueOf(0.6f);
        }
    }
}
