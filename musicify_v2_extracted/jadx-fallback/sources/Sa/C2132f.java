package Sa;

/* JADX INFO: renamed from: Sa.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2132f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19286a;

    public /* synthetic */ C2132f(int r1) {
            r0 = this;
            r0.f19286a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f19286a
            switch(r0) {
                case 0: goto L2c;
                case 1: goto L18;
                case 2: goto L12;
                case 3: goto Ld;
                default: goto L5;
            }
        L5:
            r0 = 2131232647(0x7f080787, float:1.808141E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        Ld:
            com.apple.android.music.common.Q0 r0 = com.apple.android.music.radio2.RadioViewModel.h()
            return r0
        L12:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            return r0
        L18:
            Ta.s r0 = Ta.C2393s.f21386a
            r0.getClass()
            Qj.l0 r0 = Ta.C2393s.f21389d
            Qj.j0 r0 = r0.f16135a
            java.lang.Object r0 = r0.getValue()
            Ta.a r0 = (Ta.C2376a) r0
            java.lang.Enum r0 = r0.f21256a
            Ta.g r0 = (Ta.EnumC2382g) r0
            return r0
        L2c:
            kotlin.Unit r0 = com.apple.android.music.settings2.model.AccountSettingsViewModel.c()
            return r0
    }
}
