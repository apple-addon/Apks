package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f41546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41547c;

    public /* synthetic */ e(p020ai.InterfaceC2826f r1, java.lang.Object r2, int r3) {
            r0 = this;
            r0.f41545a = r3
            r0.f41546b = r1
            r0.f41547c = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r13 = this;
            ai.f r0 = r13.f41546b
            java.lang.Object r1 = r13.f41547c
            int r13 = r13.f41545a
            switch(r13) {
                case 0: goto L36;
                case 1: goto L1a;
                default: goto L9;
            }
        L9:
            y7.H$b r13 = new y7.H$b
            D7.p$a r1 = (D7.p.a) r1
            java.util.List<D7.s> r1 = r1.f2732b
            r13.<init>(r1)
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L1a:
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r10 = 0
            r11 = 0
            r2 = r1
            N8.q r2 = (N8.q) r2
            java.lang.String r5 = "ChooseLocation"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r12 = 1008(0x3f0, float:1.413E-42)
            com.apple.android.music.metrics.c.h(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L36:
            oi.l r0 = (p308oi.l) r0
            com.apple.android.music.common.y r1 = (com.apple.android.music.common.C3569y) r1
            r0.invoke(r1)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
