package I3;

/* JADX INFO: renamed from: I3.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1301w implements C3.C0988f.a, Dh.g, Dh.e, Ve.InterfaceC2603f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7175b;

    public /* synthetic */ C1301w(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f7174a = r2
            r0.f7175b = r1
            r0.<init>()
            return
    }

    @Override // C3.C0988f.a
    public void a(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            java.lang.Object r2 = r2.f7175b
            androidx.media3.exoplayer.c r2 = (androidx.media3.exoplayer.c) r2
            r2.M0()
            r0 = 1
            r1 = 10
            r2.E0(r0, r1, r4)
            r0 = 2
            r2.E0(r0, r1, r4)
            I3.E r4 = new I3.E
            r4.<init>(r3)
            C3.w<z3.F$c> r2 = r2.f31732m
            r3 = 21
            r2.f(r3, r4)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            java.lang.String r0 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
            java.lang.String r0 = "svQueryResults"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f7175b
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r1
            r0 = 1
            r1.f46495n0 = r0
            java.lang.Boolean r0 = r1.f46496o0
            if (r0 == 0) goto L1a
            boolean r0 = r1.f46494m0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.f46496o0 = r0
        L1a:
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            r1.d2(r2)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f7174a
            switch(r0) {
                case 1: goto L10;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f7175b
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = (com.apple.android.music.library.LibraryPrimaryViewModel) r1
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            zh.j r1 = com.apple.android.music.library.LibraryPrimaryViewModel.v(r1, r2)
            return r1
        L10:
            com.apple.android.music.common.N$b r2 = (com.apple.android.music.common.N.b) r2
            java.lang.Object r1 = r1.f7175b
            com.apple.android.music.common.N r1 = (com.apple.android.music.common.N) r1
            r1.getClass()
            com.apple.android.music.common.O r0 = r2.f40566a
            r1.v(r0, r2)
            return r2
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r1) {
            r0 = this;
            java.lang.Object r0 = r0.f7175b
            com.apple.android.music.utils.y r0 = (com.apple.android.music.utils.C4184y) r0
            com.apple.android.music.commerce.WebViewModel$b$b r0 = r0.f51465c
            if (r0 == 0) goto Lc
            r1 = 0
            r0.a(r1)
        Lc:
            return
    }
}
