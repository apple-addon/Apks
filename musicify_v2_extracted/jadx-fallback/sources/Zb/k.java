package Zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28296d;

    public /* synthetic */ k(int r2, Nj.G r3, X.C2677d r4) {
            r1 = this;
            r0 = 1
            r1.f28293a = r0
            r1.<init>()
            r1.f28295c = r3
            r1.f28296d = r4
            r1.f28294b = r2
            return
    }

    public /* synthetic */ k(int r2, java.util.List r3, p308oi.p r4) {
            r1 = this;
            r0 = 0
            r1.f28293a = r0
            r1.<init>()
            r1.f28295c = r4
            r1.f28294b = r2
            r1.f28296d = r3
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            java.lang.Object r0 = r4.f28295c
            int r1 = r4.f28294b
            java.lang.Object r2 = r4.f28296d
            int r4 = r4.f28293a
            switch(r4) {
                case 0: goto L1e;
                default: goto Lb;
            }
        Lb:
            java.util.HashMap<java.lang.String, java.lang.String> r4 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            com.apple.android.music.collection.mediaapi.fragment.y0 r4 = new com.apple.android.music.collection.mediaapi.fragment.y0
            X.d r2 = (X.C2677d) r2
            r3 = 0
            r4.<init>(r2, r1, r3)
            r1 = 3
            Nj.G r0 = (Nj.G) r0
            Nj.C1699g.c(r0, r3, r3, r4, r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L1e:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            oi.p r0 = (p308oi.p) r0
            java.util.List r2 = (java.util.List) r2
            r0.invoke(r4, r2)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
