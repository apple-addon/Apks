package M9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements com.google.android.material.bottomnavigation.BottomNavigationView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.H f12332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.MainContentActivity f12333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M9.h f12334c;

    public f(M9.h r1, androidx.fragment.app.H r2, com.apple.android.music.common.MainContentActivity r3) {
            r0 = this;
            r0.<init>()
            r0.f12334c = r1
            r0.f12332a = r2
            r0.f12333b = r3
            return
    }

    @Override // uf.j.b
    public final boolean a(android.view.MenuItem r11) {
            r10 = this;
            androidx.fragment.app.H r0 = r10.f12332a
            boolean r1 = r0.Q()
            if (r1 == 0) goto L9
            goto L37
        L9:
            int r1 = r11.getItemId()
            M9.h r2 = r10.f12334c
            java.util.HashMap<java.lang.Integer, java.lang.String> r3 = M9.h.f12338e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r1 = r3.get(r1)
            r6 = r1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r1 = r2.f12339a
            if (r1 == r6) goto L37
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.tab
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.common.MainContentActivity r3 = r10.f12333b
            r8 = 0
            r7 = 0
            r9 = 0
            com.apple.android.music.metrics.b.t(r3, r4, r5, r6, r7, r8, r9)
            int r10 = r11.getItemId()
            r2.b(r0, r10)
            r10 = 1
            return r10
        L37:
            r10 = 0
            return r10
    }
}
