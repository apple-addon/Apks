package p221k8;

/* JADX INFO: renamed from: k8.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5213o0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62469e;

    public /* synthetic */ C5213o0(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, int r5) {
            r0 = this;
            r0.f62465a = r5
            r0.f62466b = r1
            r0.f62467c = r2
            r0.f62468d = r3
            r0.f62469e = r4
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r15 = this;
            int r0 = r15.f62465a
            switch(r0) {
                case 0: goto L34;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r15.f62467c
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            int r4 = r0.getContentType()
            java.lang.String r5 = r0.getKind()
            java.lang.String r6 = r0.getTitle()
            java.lang.Object r0 = r15.f62466b
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            r12 = 0
            r13 = 0
            r2 = 0
            java.lang.String r3 = "EditorialHero"
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.Object r0 = r15.f62468d
            r10 = r0
            java.util.Map r10 = (java.util.Map) r10
            java.lang.Object r15 = r15.f62469e
            r11 = r15
            N8.d r11 = (N8.d) r11
            r14 = 6592(0x19c0, float:9.237E-42)
            Rb.I.c(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        L34:
            java.lang.Object r0 = r15.f62467c
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Object r1 = r15.f62466b
            oi.l r1 = (p308oi.l) r1
            r1.invoke(r0)
            java.lang.Object r0 = r15.f62468d
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SUBMIT
            r9 = 0
            r10 = 0
            java.lang.Object r15 = r15.f62469e
            r1 = r15
            N8.q r1 = (N8.q) r1
            java.lang.String r4 = "ShowConcerts"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r11 = 992(0x3e0, float:1.39E-42)
            com.apple.android.music.metrics.c.h(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
    }
}
