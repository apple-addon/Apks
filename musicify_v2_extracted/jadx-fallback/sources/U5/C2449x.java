package U5;

/* JADX INFO: renamed from: U5.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2449x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22165c;

    public /* synthetic */ C2449x(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f22163a = r2
            r0.f22164b = r1
            r0.f22165c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            java.lang.Object r0 = r13.f22165c
            java.lang.Object r1 = r13.f22164b
            int r13 = r13.f22163a
            switch(r13) {
                case 0: goto L38;
                default: goto L9;
            }
        L9:
            r10 = r14
            java.lang.String r10 = (java.lang.String) r10
            int r13 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.banner
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r2 = r1
            com.apple.android.music.library3.LibraryComposeContentFragment r2 = (com.apple.android.music.library3.LibraryComposeContentFragment) r2
            r2.getClass()
            r9 = 0
            r11 = 0
            java.lang.String r5 = "Close"
            r6 = 0
            r7 = 0
            r8 = 0
            r12 = 512(0x200, float:7.17E-43)
            com.apple.android.music.metrics.c.h(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r13 = r0.getValue()
            Q7.e r13 = (Q7.e) r13
            if (r13 == 0) goto L35
            oi.a<kotlin.Unit> r13 = r13.f15705h
            if (r13 == 0) goto L35
            r13.invoke()
        L35:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L38:
            o5.a r14 = (p295o5.a) r14
            java.lang.String r13 = "_connection"
            kotlin.jvm.internal.l.g(r14, r13)
            U5.y r1 = (U5.y) r1
            U5.y$a r13 = r1.f22167b
            U5.v r0 = (U5.C2447v) r0
            r13.insert(r14, r0)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
