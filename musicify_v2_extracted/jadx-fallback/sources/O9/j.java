package O9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f14853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14855d;

    public /* synthetic */ j(p308oi.p r2, com.apple.android.music.mediaapi.models.MediaEntity r3, boolean r4) {
            r1 = this;
            r0 = 0
            r1.f14852a = r0
            r1.<init>()
            r1.f14854c = r2
            r1.f14855d = r3
            r1.f14853b = r4
            return
    }

    public /* synthetic */ j(boolean r2, Q9.b r3, p506z0.InterfaceC7000t0 r4) {
            r1 = this;
            r0 = 1
            r1.f14852a = r0
            r1.<init>()
            r1.f14853b = r2
            r1.f14854c = r3
            r1.f14855d = r4
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r12 = this;
            int r0 = r12.f14852a
            switch(r0) {
                case 0: goto L2b;
                default: goto L5;
            }
        L5:
            boolean r0 = r12.f14853b
            if (r0 != 0) goto L1f
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r9 = 0
            r10 = 0
            java.lang.Object r0 = r12.f14854c
            r1 = r0
            Q9.b r1 = (Q9.b) r1
            java.lang.String r4 = "GetGDPRDetailsLink"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r11 = 1008(0x3f0, float:1.413E-42)
            com.apple.android.music.metrics.c.h(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L1f:
            java.lang.Object r12 = r12.f14855d
            z0.t0 r12 = (p506z0.InterfaceC7000t0) r12
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r12.setValue(r0)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L2b:
            boolean r0 = r12.f14853b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object r1 = r12.f14854c
            oi.p r1 = (p308oi.p) r1
            java.lang.Object r12 = r12.f14855d
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            r1.invoke(r12, r0)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
