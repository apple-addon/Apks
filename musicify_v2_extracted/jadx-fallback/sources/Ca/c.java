package Ca;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2108b;

    public /* synthetic */ c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2107a = r2
            r0.f2108b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f2107a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            kotlin.Unit r3 = (kotlin.Unit) r3
            java.lang.Object r1 = r1.f2108b
            o1.g$a$a r1 = (p291o1.InterfaceC5563g.a.C0784a) r1
            r1.invoke(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L11:
            java.lang.String r2 = (java.lang.String) r2
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "result"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.Object r1 = r1.f2108b
            com.apple.android.music.sdk.SDKLandingFragment r1 = (com.apple.android.music.sdk.SDKLandingFragment) r1
            androidx.lifecycle.d0 r1 = r1.f48746a
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.sdk.SdkLandingViewModel r1 = (com.apple.android.music.sdk.SdkLandingViewModel) r1
            java.lang.String r2 = "consent_granted"
            boolean r2 = r3.getBoolean(r2)
            r1.onConsentResult(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
