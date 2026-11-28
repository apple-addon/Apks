package p192J0;

import androidx.lifecycle.C9152W;
import com.apple.android.music.library3.C12947Q0;
import com.apple.applemediaservices.onboardingkit.PrivacyLinkWithModalKt;
import com.apple.mediaservices.amsuikit.p588ui.components.LargeButtonKt;
import na.C20773c;
import na.C20774d;
import na.C20775e;
import p803oi.InterfaceC21222a;
import p920w0.C24173q0;
import p984z0.C25519E1;

/* JADX INFO: renamed from: J0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2434b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7925a;

    public /* synthetic */ C2434b(int i10) {
        this.f7925a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f7925a) {
            case 0:
                C25519E1 c25519e1 = C2435c.f7926a;
                return C2433a.f7924a;
            case 1:
                return new C9152W();
            case 2:
                return PrivacyLinkWithModalKt.PrivacyLinkWithDialog$lambda$2$lambda$1();
            case 3:
                return LargeButtonKt.LargeButtonLoadingPreview$lambda$8$lambda$7();
            case 4:
                C12947Q0 c12947q0 = new C12947Q0();
                new C20773c();
                new C20774d();
                new C20775e();
                return c12947q0;
            default:
                C25519E1 c25519e2 = C24173q0.f81449a;
                return Boolean.TRUE;
        }
    }
}
