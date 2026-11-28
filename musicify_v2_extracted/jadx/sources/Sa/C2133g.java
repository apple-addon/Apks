package Sa;

import com.apple.android.music.mediaapi.models.Editorial;
import com.apple.android.music.radio2.RadioViewModel;
import kotlin.Unit;

/* JADX INFO: renamed from: Sa.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2133g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19290a;

    public /* synthetic */ C2133g(int i10) {
        this.f19290a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19290a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return new Ah.a();
            case 2:
                return Editorial._init_$_anonymous_();
            case 3:
                return RadioViewModel.mCipEligibleLiveData_delegate$lambda$2();
            default:
                return Float.valueOf(0.6f);
        }
    }
}
