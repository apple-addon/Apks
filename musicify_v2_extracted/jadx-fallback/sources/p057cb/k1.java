package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37047c;

    public /* synthetic */ k1(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f37045a = r2
            r0.f37046b = r3
            r0.f37047c = r4
            r0.<init>()
            return
    }

    public /* synthetic */ k1(com.apple.mediaservices.amskit.AMSKit r2, Qj.j0 r3) {
            r1 = this;
            r0 = 1
            r1.f37045a = r0
            r1.<init>()
            r1.f37046b = r2
            r1.f37047c = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f37045a
            switch(r0) {
                case 0: goto L4b;
                case 1: goto L3a;
                case 2: goto L1f;
                default: goto L5;
            }
        L5:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r3 = 7
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f37046b
            com.apple.android.music.mediaapi.models.MusicSummaries r0 = (com.apple.android.music.mediaapi.models.MusicSummaries) r0
            java.lang.Object r1 = r1.f37047c
            oi.l r1 = (p308oi.l) r1
            p456wa.C6703v.f(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1f:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r3 = 49
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f37046b
            g0.B r0 = (p132g0.B) r0
            java.lang.Object r1 = r1.f37047c
            android.graphics.drawable.Icon r1 = (android.graphics.drawable.Icon) r1
            r0.b(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L3a:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r2
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r3 = (com.apple.mediaservices.amskit.webcontainers.WebClientContext) r3
            java.lang.Object r0 = r1.f37046b
            com.apple.mediaservices.amskit.AMSKit r0 = (com.apple.mediaservices.amskit.AMSKit) r0
            java.lang.Object r1 = r1.f37047c
            Qj.j0 r1 = (Qj.j0) r1
            com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.Companion.a(r0, r1, r2, r3)
            return r1
        L4b:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f37046b
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r1.f37047c
            java.lang.String r1 = (java.lang.String) r1
            p057cb.l1.c(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
