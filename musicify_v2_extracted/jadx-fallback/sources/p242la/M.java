package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N8.d f63634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f63635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.Boolean> f63636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f63637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f63641h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p242la.C5328d f63642j;

    public M(N8.d r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.util.Map<java.lang.String, java.lang.Boolean> r3, com.apple.android.music.profiles2.ArtistViewModel r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, p308oi.a<kotlin.Unit> r8, p242la.C5328d r9) {
            r0 = this;
            r0.<init>()
            r0.f63634a = r1
            r0.f63635b = r2
            r0.f63636c = r3
            r0.f63637d = r4
            r0.f63638e = r5
            r0.f63639f = r6
            r0.f63640g = r7
            r0.f63641h = r8
            r0.f63642j = r9
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r10, p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r9 = this;
            U.d r10 = (U.InterfaceC2404d) r10
            r7 = r11
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            java.lang.String r12 = "$this$item"
            kotlin.jvm.internal.l.g(r10, r12)
            r10 = r11 & 17
            r11 = 16
            if (r10 != r11) goto L21
            boolean r10 = r7.j()
            if (r10 != 0) goto L1d
            goto L21
        L1d:
            r7.I()
            goto L3d
        L21:
            java.util.Map<java.lang.String, java.lang.Boolean> r10 = r9.f63636c
            r11 = 0
            N8.d r12 = r9.f63634a
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r9.f63635b
            p242la.I.d(r12, r0, r10, r7, r11)
            la.d r6 = r9.f63642j
            r8 = 0
            com.apple.android.music.profiles2.ArtistViewModel r0 = r9.f63637d
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r9.f63635b
            java.lang.String r2 = r9.f63638e
            java.lang.String r3 = r9.f63639f
            java.lang.String r4 = r9.f63640g
            oi.a<kotlin.Unit> r5 = r9.f63641h
            p242la.I.h(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L3d:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
