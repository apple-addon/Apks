package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e2 implements p308oi.r<X.K, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship f63928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Rb.A f63929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p242la.k2 f63930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f63931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f63932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f63933f;

    public e2(com.apple.android.music.mediaapi.models.internals.Relationship r1, Rb.A r2, p242la.k2 r3, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r4, int r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.f63928a = r1
            r0.f63929b = r2
            r0.f63930c = r3
            r0.f63931d = r4
            r0.f63932e = r5
            r0.f63933f = r6
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(X.K r9, java.lang.Integer r10, p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r8 = this;
            X.K r9 = (X.K) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r6 = r11
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r12 = (java.lang.Number) r12
            r12.intValue()
            java.lang.String r11 = "$this$HorizontalPager"
            kotlin.jvm.internal.l.g(r9, r11)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = r8.f63928a
            la.k2 r11 = r8.f63930c
            if (r9 == 0) goto L37
            if (r10 != 0) goto L37
            r9 = -479343840(0xffffffffe36dcb20, float:-4.386515E21)
            r6.P(r9)
            a9.q r2 = r11.f64040c
            cb.b1 r3 = r11.f64041d
            U5.G r4 = r11.f64042e
            F7.m r5 = r11.f64043f
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = r8.f63928a
            Rb.A r1 = r8.f63929b
            r7 = 0
            p242la.f2.d(r0, r1, r2, r3, r4, r5, r6, r7)
            r6.J()
            goto L53
        L37:
            r9 = -478835812(0xffffffffe3758b9c, float:-4.5295122E21)
            r6.P(r9)
            int r9 = r8.f63932e
            int r10 = r10 - r9
            int r2 = r8.f63933f
            int r1 = r10 * r2
            java.lang.String r3 = r11.f64047j
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r8.f63931d
            Z2.c r4 = r11.f64044g
            la.K r5 = r11.f64045h
            r7 = 0
            p242la.f2.f(r0, r1, r2, r3, r4, r5, r6, r7)
            r6.J()
        L53:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
