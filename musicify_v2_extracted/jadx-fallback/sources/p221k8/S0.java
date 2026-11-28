package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S0 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p200j8.C, kotlin.Unit> f62169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p200j8.C f62170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c f62171c;

    public S0(com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c r1, p200j8.C r2, p308oi.l r3) {
            r0 = this;
            r0.<init>()
            r0.f62169a = r3
            r0.f62170b = r2
            r0.f62171c = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r1 = this;
            U.d r2 = (U.InterfaceC2404d) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = r4 & 17
            r4 = 16
            if (r2 != r4) goto L20
            boolean r2 = r3.j()
            if (r2 != 0) goto L1c
            goto L20
        L1c:
            r3.I()
            goto L2a
        L20:
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r2 = r1.f62171c
            r4 = 0
            oi.l<j8.C, kotlin.Unit> r0 = r1.f62169a
            j8.C r1 = r1.f62170b
            p221k8.C5196i1.c(r0, r1, r2, r3, r4)
        L2a:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
