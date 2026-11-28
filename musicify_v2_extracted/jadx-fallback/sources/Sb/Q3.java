package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Q3 implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Rb.A f19721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f19722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f19723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f19725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> f19727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> f19728h;

    public Q3(Rb.A r1, O0.i r2, float r3, int r4, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5, java.lang.String r6, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r7, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r8) {
            r0 = this;
            r0.<init>()
            r0.f19721a = r1
            r0.f19722b = r2
            r0.f19723c = r3
            r0.f19724d = r4
            r0.f19725e = r5
            r0.f19726f = r6
            r0.f19727g = r7
            r0.f19728h = r8
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r10, java.lang.Integer r11, p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
            r9 = this;
            U.d r10 = (U.InterfaceC2404d) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r2 = r11.intValue()
            z0.n r12 = (p506z0.InterfaceC6988n) r12
            java.lang.Number r13 = (java.lang.Number) r13
            int r11 = r13.intValue()
            java.lang.String r13 = "$this$items"
            kotlin.jvm.internal.l.g(r10, r13)
            r10 = r11 & 48
            if (r10 != 0) goto L25
            boolean r10 = r12.e(r2)
            if (r10 == 0) goto L22
            r10 = 32
            goto L24
        L22:
            r10 = 16
        L24:
            r11 = r11 | r10
        L25:
            r10 = r11 & 145(0x91, float:2.03E-43)
            r11 = 144(0x90, float:2.02E-43)
            if (r10 != r11) goto L36
            boolean r10 = r12.j()
            if (r10 != 0) goto L32
            goto L36
        L32:
            r12.I()
            goto L5e
        L36:
            z0.E1 r10 = Rb.n.f17019o
            Rb.A r11 = r9.f19721a
            z0.P0 r10 = r10.b(r11)
            Sb.P3 r0 = new Sb.P3
            O0.i r1 = r9.f19722b
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r7 = r9.f19727g
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r8 = r9.f19728h
            float r3 = r9.f19723c
            int r4 = r9.f19724d
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r5 = r9.f19725e
            java.lang.String r6 = r9.f19726f
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9 = -1449038314(0xffffffffa9a16e16, float:-7.168933E-14)
            r11 = 1
            H0.h r9 = H0.i.c(r9, r11, r0, r12)
            r11 = 56
            p506z0.F.a(r10, r9, r12, r11)
        L5e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
