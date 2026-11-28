package Sa;

import com.apple.android.music.profiles.GenericProfileViewModel;
import kotlin.Unit;
import p331q0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class K implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19215a;

    public /* synthetic */ K(int i10) {
        this.f19215a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19215a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return GenericProfileViewModel.pushNotificationEnablerError_delegate$lambda$3();
            case 2:
                return "createProfile failed";
            default:
                return new C0(0);
        }
    }
}
