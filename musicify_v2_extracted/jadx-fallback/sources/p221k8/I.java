package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class I implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f61984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f61985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f61986d;

    public /* synthetic */ I(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f61983a = r4
            r0.f61984b = r1
            r0.f61985c = r2
            r0.f61986d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            java.lang.Object r0 = r13.f61986d
            java.lang.Object r1 = r13.f61985c
            java.lang.Object r2 = r13.f61984b
            int r13 = r13.f61983a
            switch(r13) {
                case 0: goto L36;
                default: goto Lb;
            }
        Lb:
            mh.o r14 = (p268mh.InterfaceC5518o) r14
            java.lang.String r13 = "$this$hazeEffect"
            kotlin.jvm.internal.l.g(r14, r13)
            java.util.List<kotlin.Pair<java.lang.Float, V0.y>> r13 = p242la.C5322b.f63858a
            r14.G1()
            r14.J0()
            mh.p r2 = (p268mh.InterfaceC5519p) r2
            r14.j1(r2)
            java.util.List r1 = (java.util.List) r1
            r14.y(r1)
            V0.d0 r0 = (V0.d0) r0
            java.lang.String r13 = "brush"
            kotlin.jvm.internal.l.g(r0, r13)
            mh.q$a r13 = new mh.q$a
            r13.<init>(r0)
            r14.l0(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L36:
            com.apple.android.music.mediaapi.models.Ticket r14 = (com.apple.android.music.mediaapi.models.Ticket) r14
            java.lang.String r13 = "ticket"
            kotlin.jvm.internal.l.g(r14, r13)
            java.lang.String r13 = r14.getUrl()
            if (r13 == 0) goto L68
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r13)
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r13)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r5 = r14.getVendor()
            java.lang.String r6 = r14.getVendor()
            r2 = r0
            N8.q r2 = (N8.q) r2
            r10 = 0
            r11 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r12 = 992(0x3e0, float:1.39E-42)
            com.apple.android.music.metrics.c.h(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L68:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
