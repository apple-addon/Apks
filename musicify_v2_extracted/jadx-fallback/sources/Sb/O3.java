package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class O3 implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Rb.A f19669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f19670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f19671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> f19673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> f19674f;

    public O3(Rb.A r1, O0.i r2, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r3, java.lang.String r4, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r5, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.f19669a = r1
            r0.f19670b = r2
            r0.f19671c = r3
            r0.f19672d = r4
            r0.f19673e = r5
            r0.f19674f = r6
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r8, java.lang.Integer r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r7 = this;
            U.d r8 = (U.InterfaceC2404d) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r2 = r9.intValue()
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r9 = r11.intValue()
            java.lang.String r11 = "$this$items"
            kotlin.jvm.internal.l.g(r8, r11)
            r8 = r9 & 48
            if (r8 != 0) goto L25
            boolean r8 = r10.e(r2)
            if (r8 == 0) goto L22
            r8 = 32
            goto L24
        L22:
            r8 = 16
        L24:
            r9 = r9 | r8
        L25:
            r8 = r9 & 145(0x91, float:2.03E-43)
            r9 = 144(0x90, float:2.02E-43)
            if (r8 != r9) goto L36
            boolean r8 = r10.j()
            if (r8 != 0) goto L32
            goto L36
        L32:
            r10.I()
            goto L5a
        L36:
            z0.E1 r8 = Rb.n.f17019o
            Rb.A r9 = r7.f19669a
            z0.P0 r8 = r8.b(r9)
            Sb.N3 r0 = new Sb.N3
            O0.i r1 = r7.f19670b
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r5 = r7.f19673e
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r6 = r7.f19674f
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r7.f19671c
            java.lang.String r4 = r7.f19672d
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7 = 475217357(0x1c533dcd, float:6.989392E-22)
            r9 = 1
            H0.h r7 = H0.i.c(r7, r9, r0, r10)
            r9 = 56
            p506z0.F.a(r8, r7, r10, r9)
        L5a:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
