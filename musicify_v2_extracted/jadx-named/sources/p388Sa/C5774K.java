package p388Sa;

import com.apple.android.music.profiles.GenericProfileViewModel;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p822q0.C21734C0;

/* JADX INFO: renamed from: Sa.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5774K implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19462a;

    public /* synthetic */ C5774K(int i10) {
        this.f19462a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19462a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return GenericProfileViewModel.pushNotificationEnablerError_delegate$lambda$3();
            case 2:
                return "createProfile failed";
            default:
                return new C21734C0(0);
        }
    }
}
