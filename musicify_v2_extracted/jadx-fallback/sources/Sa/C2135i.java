package Sa;

/* JADX INFO: renamed from: Sa.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2135i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19295a;

    public /* synthetic */ C2135i(int r1) {
            r0 = this;
            r0.f19295a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f19295a
            switch(r1) {
                case 0: goto L31;
                case 1: goto L2e;
                case 2: goto L22;
                case 3: goto L1d;
                case 4: goto L18;
                case 5: goto Ld;
                default: goto L5;
            }
        L5:
            r1 = 2131232833(0x7f080841, float:1.8081786E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        Ld:
            mc.O r1 = p263mc.O.f65263a
            r1.getClass()
            p263mc.O.j()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L18:
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.b()
            return r1
        L1d:
            bk.c r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.a()
            return r1
        L22:
            com.apple.android.music.browse.m r1 = com.apple.android.music.browse.m.f38382a
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.C0 r0 = com.apple.android.music.browse.m.f38383b
            r0.setValue(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L2e:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L31:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.AccountSettingsViewModel.a()
            return r1
    }
}
