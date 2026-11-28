package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f37021b;

    public /* synthetic */ i1(int r1, p308oi.a r2) {
            r0 = this;
            r0.f37020a = r1
            r0.f37021b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f37020a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            oi.a r1 = r1.f37021b
            kotlin.Unit r1 = com.apple.applemediaservices.onboardingkit.PrivacyLinkKt.a(r1)
            return r1
        Lc:
            oi.a r1 = r1.f37021b
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
