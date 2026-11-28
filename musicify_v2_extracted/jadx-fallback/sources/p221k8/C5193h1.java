package p221k8;

/* JADX INFO: renamed from: k8.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5193h1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p200j8.C f62368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p200j8.C, kotlin.Unit> f62369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c f62370c;

    public C5193h1(com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c r1, p200j8.C r2, p308oi.l r3) {
            r0 = this;
            r0.<init>()
            r0.f62368a = r2
            r0.f62369b = r3
            r0.f62370c = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r2 = this;
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r4 = r4 & 3
            r0 = 2
            if (r4 != r0) goto L18
            boolean r4 = r3.j()
            if (r4 != 0) goto L14
            goto L18
        L14:
            r3.I()
            goto L3a
        L18:
            r4 = 0
            j8.C r0 = r2.f62368a
            if (r0 == 0) goto L2c
            r1 = -1134425254(0xffffffffbc620b5a, float:-0.013796652)
            r3.P(r1)
            oi.l<j8.C, kotlin.Unit> r2 = r2.f62369b
            p221k8.C5196i1.b(r0, r2, r3, r4)
            r3.J()
            goto L3a
        L2c:
            r0 = -1134317684(0xffffffffbc63af8c, float:-0.013896834)
            r3.P(r0)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r2 = r2.f62370c
            p221k8.C5196i1.a(r2, r3, r4)
            r3.J()
        L3a:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
