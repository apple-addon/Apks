package p234L0;

import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.profiles2.GenericProfileViewModel;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import kotlin.Unit;
import mc.C20618O;
import mh.C20681W;
import p660gk.C18826u;
import p730k7.C19687e;
import p757m1.C20535o;
import p803oi.InterfaceC21222a;
import p920w0.C24019W1;

/* JADX INFO: renamed from: L0.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3420m implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11469a;

    public /* synthetic */ C3420m(int i10) {
        this.f11469a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f11469a) {
            case 0:
                return new C3419l(0);
            case 1:
                return Unit.f64582a;
            case 2:
                return AMSUIKitThemeKt.LocalAMSUIKitTypograpy$lambda$3();
            case 3:
                return C18826u.f60499b;
            case 4:
                int i10 = ArtistFragment.f49161f;
                return new C19687e();
            case 5:
                return GenericProfileViewModel.pushNotificationEnablerError_delegate$lambda$3();
            case 6:
                return new C20681W(10);
            case 7:
                C20618O.f66915a.getClass();
                C20618O.m27181j();
                return Unit.f64582a;
            default:
                C20535o c20535o = C24019W1.f80494a;
                return Boolean.TRUE;
        }
    }
}
