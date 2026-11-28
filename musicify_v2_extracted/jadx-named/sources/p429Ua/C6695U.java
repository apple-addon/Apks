package p429Ua;

import android.graphics.Bitmap;
import com.apple.applemediaservices.onboardingkit.PrivacyLinkWithModalKt;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ua.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6695U implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22666a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f22667b;

    public /* synthetic */ C6695U(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f22666a = i10;
        this.f22667b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f22666a) {
            case 0:
                return (Bitmap) this.f22667b.getValue();
            default:
                return PrivacyLinkWithModalKt.PrivacyLinkWithDialog$lambda$4$lambda$3(this.f22667b);
        }
    }
}
