package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N3 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f19646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f19648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> f19650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> f19651f;

    public N3(O0.i r1, int r2, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r3, java.lang.String r4, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r5, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.f19646a = r1
            r0.f19647b = r2
            r0.f19648c = r3
            r0.f19649d = r4
            r0.f19650e = r5
            r0.f19651f = r6
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            r10 = r13
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            r13 = r13 & 3
            r14 = 2
            if (r13 != r14) goto L19
            boolean r13 = r10.j()
            if (r13 != 0) goto L15
            goto L19
        L15:
            r10.I()
            goto L3e
        L19:
            z0.E1 r13 = Rb.n.f17013h
            java.lang.Object r13 = r10.y(r13)
            r0 = r13
            Zb.g r0 = (Zb.g) r0
            W8.d r4 = W8.d.Stacked
            int r2 = r12.f19647b
            if (r2 <= 0) goto L2b
            r13 = 1
        L29:
            r5 = r13
            goto L2d
        L2b:
            r13 = 0
            goto L29
        L2d:
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r7 = r12.f19650e
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r8 = r12.f19651f
            O0.i r1 = r12.f19646a
            r9 = 0
            r11 = 100666368(0x6000c00, float:2.408294E-35)
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r12.f19648c
            java.lang.String r6 = r12.f19649d
            r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L3e:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
