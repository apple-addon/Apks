package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class U implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f22379b;

    public /* synthetic */ U(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f22378a = r2
            r0.f22379b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f22378a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            z0.t0 r1 = r1.f22379b
            kotlin.Unit r1 = com.apple.applemediaservices.onboardingkit.PrivacyLinkWithModalKt.b(r1)
            return r1
        Lc:
            z0.t0 r1 = r1.f22379b
            java.lang.Object r1 = r1.getValue()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            return r1
    }
}
