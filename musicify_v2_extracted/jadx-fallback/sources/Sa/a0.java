package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19257c;

    public /* synthetic */ a0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19255a = r2
            r0.f19256b = r1
            r0.f19257c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r13 = this;
            int r0 = r13.f19255a
            switch(r0) {
                case 0: goto L34;
                case 1: goto L27;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r1 = r13.f19256b
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r10 = 0
            r11 = 0
            java.lang.Object r13 = r13.f19257c
            r2 = r13
            N8.q r2 = (N8.q) r2
            java.lang.String r5 = "DatesFilter"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r12 = 1008(0x3f0, float:1.413E-42)
            com.apple.android.music.metrics.c.h(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L27:
            java.lang.Object r0 = r13.f19256b
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r13 = r13.f19257c
            com.apple.android.music.mli.MLIViewModel r13 = (com.apple.android.music.mli.MLIViewModel) r13
            kotlin.Unit r13 = com.apple.android.music.mli.MLIViewModel.c(r0, r13)
            return r13
        L34:
            java.lang.Object r0 = r13.f19257c
            com.apple.android.music.settings2.model.SettingsViewModel r0 = (com.apple.android.music.settings2.model.SettingsViewModel) r0
            java.lang.Object r13 = r13.f19256b
            oi.q r13 = (p308oi.q) r13
            kotlin.Unit r13 = com.apple.android.music.settings2.model.SettingsViewModel.h(r13, r0)
            return r13
    }
}
