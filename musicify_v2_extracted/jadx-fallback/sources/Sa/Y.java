package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f19246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19247c;

    public /* synthetic */ Y(p020ai.InterfaceC2826f r1, java.lang.Object r2, int r3) {
            r0 = this;
            r0.f19245a = r3
            r0.f19246b = r1
            r0.f19247c = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f19245a
            switch(r0) {
                case 0: goto L13;
                default: goto L5;
            }
        L5:
            ai.f r0 = r1.f19246b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r1 = r1.f19247c
            ab.a$a r1 = (p013ab.a.C0333a) r1
            r0.invoke(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L13:
            java.lang.Object r0 = r1.f19247c
            com.apple.android.music.settings2.model.SettingsViewModel r0 = (com.apple.android.music.settings2.model.SettingsViewModel) r0
            ai.f r1 = r1.f19246b
            oi.q r1 = (p308oi.q) r1
            kotlin.Unit r1 = com.apple.android.music.settings2.model.SettingsViewModel.y(r1, r0)
            return r1
    }
}
