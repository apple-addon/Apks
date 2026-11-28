package p567b9;

import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypographyKt;
import p048C4.C0558f;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: b9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9886g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36071a;

    public /* synthetic */ C9886g(int i10) {
        this.f36071a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f36071a) {
            case 0:
                int i10 = ChildAccountCreationBirthdayFragment.f44536e;
                return C0558f.m1093h(null);
            case 1:
                return PlaylistViewModel.generalDisposableDelegate$lambda$2();
            default:
                return OnBoardingKitTypographyKt.LocalOnBoardingKitTypography$lambda$0();
        }
    }
}
