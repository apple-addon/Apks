package Ck;

/* JADX INFO: renamed from: Ck.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1031p implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2388a;

    public /* synthetic */ C1031p(int r1) {
            r0 = this;
            r0.f2388a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r4 = r4.f2388a
            switch(r4) {
                case 0: goto L51;
                case 1: goto L4c;
                case 2: goto L47;
                case 3: goto L33;
                case 4: goto Lf;
                case 5: goto La;
                default: goto L5;
            }
        L5:
            java.util.List r4 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.s()
            return r4
        La:
            w9.a r4 = com.apple.android.music.radio2.RadioViewModel.g()
            return r4
        Lf:
            int r4 = com.apple.android.music.library2.C3644b.f44237f0
            h8.a r4 = new h8.a
            r0 = 2131363578(0x7f0a06fa, float:1.8346969E38)
            r1 = 2131363507(0x7f0a06b3, float:1.8346825E38)
            r2 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r4.<init>(r0, r1, r2)
            h8.a r0 = new h8.a
            r1 = 2131363409(0x7f0a0651, float:1.8346626E38)
            r3 = 2131363413(0x7f0a0655, float:1.8346634E38)
            r0.<init>(r1, r3, r2)
            h8.a[] r4 = new p160h8.a[]{r4, r0}
            java.util.ArrayList r4 = p042bi.o.v(r4)
            return r4
        L33:
            Ta.s r4 = Ta.C2393s.f21386a
            r4.getClass()
            Qj.l0 r4 = Ta.C2393s.f21389d
            Qj.j0 r4 = r4.f16135a
            java.lang.Object r4 = r4.getValue()
            Ta.a r4 = (Ta.C2376a) r4
            java.lang.Enum r4 = r4.f21256a
            Ta.g r4 = (Ta.EnumC2382g) r4
            return r4
        L47:
            kotlin.Unit r4 = com.apple.android.music.settings2.model.RestrictionsSettingsViewModel.d()
            return r4
        L4c:
            kotlin.Unit r4 = com.apple.android.music.settings2.model.AccountSettingsViewModel.n()
            return r4
        L51:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
