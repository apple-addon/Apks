package Sa;

/* JADX INFO: renamed from: Sa.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2134h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19294a;

    public /* synthetic */ C2134h(int r1) {
            r0 = this;
            r0.f19294a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r8 = this;
            int r8 = r8.f19294a
            switch(r8) {
                case 0: goto L5d;
                case 1: goto L52;
                case 2: goto L4d;
                case 3: goto L14;
                case 4: goto Lf;
                case 5: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r8 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.a()
            return r8
        La:
            z0.t0 r8 = com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt.c()
            return r8
        Lf:
            android.os.Bundle r8 = com.apple.android.music.radio2.RadioViewModel.j()
            return r8
        L14:
            z3.w$c$a r8 = new z3.w$c$a
            r8.<init>()
            Uf.m0 r0 = Uf.m0.f22823g
            Uf.E$b r0 = Uf.E.f22670b
            Uf.l0 r0 = Uf.l0.f22820e
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            z3.w$f$a r0 = new z3.w$f$a
            r0.<init>()
            z3.w$h r7 = p509z3.C7059w.h.f87090d
            z3.y$a r1 = new z3.y$a
            r1.<init>()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.f87220s = r2
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.f87219r = r2
            z3.y r6 = new z3.y
            r6.<init>(r1)
            z3.w r1 = new z3.w
            z3.w$d r3 = new z3.w$d
            r3.<init>(r8)
            z3.w$f r5 = new z3.w$f
            r5.<init>(r0)
            java.lang.String r2 = "ROOT_MEDIA_ITEM"
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L4d:
            bk.c r8 = com.apple.android.music.mediaapi.models.MediaEntity.a()
            return r8
        L52:
            com.apple.android.music.library.fragments.h r8 = com.apple.android.music.library.fragments.C3625h.f44011a
            z0.C0 r8 = com.apple.android.music.library.fragments.C3625h.f44012b
            r0 = 0
            r8.setValue(r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L5d:
            kotlin.Unit r8 = com.apple.android.music.settings2.model.AccountSettingsViewModel.h()
            return r8
    }
}
