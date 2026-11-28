package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Z implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f19249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19250c;

    public /* synthetic */ Z(p020ai.InterfaceC2826f r1, java.lang.Object r2, int r3) {
            r0 = this;
            r0.f19248a = r3
            r0.f19249b = r1
            r0.f19250c = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f19248a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f19250c
            C7.a r0 = (C7.a) r0
            ai.f r1 = r1.f19249b
            Ba.f0 r1 = (Ba.f0) r1
            java.lang.String r0 = r0.f1915a
            r1.invoke(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L15:
            java.lang.Object r0 = r1.f19250c
            com.apple.android.music.settings2.model.SettingsViewModel r0 = (com.apple.android.music.settings2.model.SettingsViewModel) r0
            ai.f r1 = r1.f19249b
            oi.q r1 = (p308oi.q) r1
            kotlin.Unit r1 = com.apple.android.music.settings2.model.SettingsViewModel.p(r1, r0)
            return r1
    }
}
