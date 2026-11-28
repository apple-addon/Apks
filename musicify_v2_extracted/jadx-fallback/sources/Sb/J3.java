package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J3 implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f19587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> f19589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> f19590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f19591e;

    public J3(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1, java.lang.String r2, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r3, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f19587a = r1
            r0.f19588b = r2
            r0.f19589c = r3
            r0.f19590d = r4
            r0.f19591e = r5
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r15, java.lang.Integer r16, p506z0.InterfaceC6988n r17, java.lang.Integer r18) {
            r14 = this;
            r0 = r15
            U.d r0 = (U.InterfaceC2404d) r0
            r1 = r16
            java.lang.Number r1 = (java.lang.Number) r1
            int r4 = r1.intValue()
            r12 = r17
            z0.n r12 = (p506z0.InterfaceC6988n) r12
            r1 = r18
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.String r2 = "$this$items"
            kotlin.jvm.internal.l.g(r0, r2)
            r0 = r1 & 48
            if (r0 != 0) goto L2c
            boolean r0 = r12.e(r4)
            if (r0 == 0) goto L29
            r0 = 32
            goto L2b
        L29:
            r0 = 16
        L2b:
            r1 = r1 | r0
        L2c:
            r0 = r1 & 145(0x91, float:2.03E-43)
            r2 = 144(0x90, float:2.02E-43)
            if (r0 != r2) goto L3d
            boolean r0 = r12.j()
            if (r0 != 0) goto L39
            goto L3d
        L39:
            r12.I()
            goto L62
        L3d:
            z0.E1 r0 = Rb.n.f17013h
            java.lang.Object r0 = r12.y(r0)
            r2 = r0
            Zb.g r2 = (Zb.g) r2
            O0.i$a r3 = O0.i.a.f14365a
            W8.d r6 = W8.d.Stacked
            if (r4 <= 0) goto L4f
            r0 = 1
        L4d:
            r7 = r0
            goto L51
        L4f:
            r0 = 0
            goto L4d
        L51:
            r0 = r1 & 112(0x70, float:1.57E-43)
            r13 = r0 | 3078(0xc06, float:4.313E-42)
            java.lang.String r8 = r14.f19588b
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r9 = r14.f19589c
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r5 = r14.f19587a
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r10 = r14.f19590d
            boolean r11 = r14.f19591e
            r2.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L62:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
