package Rb;

/* JADX INFO: renamed from: Rb.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1877f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16998a;

    public /* synthetic */ C1877f(int r1) {
            r0 = this;
            r0.f16998a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f16998a
            switch(r1) {
                case 0: goto L21;
                case 1: goto L1c;
                case 2: goto L14;
                case 3: goto Lf;
                case 4: goto La;
                default: goto L5;
            }
        L5:
            bk.c r1 = com.apple.android.music.mediaapi.models.anthem.StationType.a()
            return r1
        La:
            bk.c r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.a()
            return r1
        Lf:
            w9.a r1 = com.apple.android.music.mli.MLIViewModel.k()
            return r1
        L14:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "No default glance id"
            r1.<init>(r0)
            throw r1
        L1c:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.n()
            return r1
        L21:
            java.lang.String r1 = "LocalPageBaseMetricProvider"
            Rb.n.a(r1)
            r1 = 0
            throw r1
    }
}
