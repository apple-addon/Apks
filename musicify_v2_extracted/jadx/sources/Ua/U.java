package Ua;

import android.graphics.Bitmap;
import com.apple.applemediaservices.onboardingkit.PrivacyLinkWithModalKt;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class U implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f22379b;

    public /* synthetic */ U(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f22378a = i10;
        this.f22379b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f22378a) {
            case 0:
                return (Bitmap) this.f22379b.getValue();
            default:
                return PrivacyLinkWithModalKt.PrivacyLinkWithDialog$lambda$4$lambda$3(this.f22379b);
        }
    }
}
