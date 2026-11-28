package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18565c;

    public /* synthetic */ E0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f18563a = r2
            r0.f18564b = r1
            r0.f18565c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f18563a
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f18565c
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r0
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            java.lang.Object r3 = r3.f18564b
            androidx.lifecycle.MediatorLiveData r3 = (androidx.lifecycle.MediatorLiveData) r3
            kotlin.Unit r3 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.c(r3, r0, r4)
            return r3
        L14:
            m1.y0$a r4 = (m1.y0.a) r4
            java.lang.Object r0 = r3.f18564b
            S.F0 r0 = (S.F0) r0
            boolean r1 = r0.f18573Q
            java.lang.Object r3 = r3.f18565c
            m1.y0 r3 = (p252m1.y0) r3
            if (r1 == 0) goto L32
            float r1 = r0.f18571L
            int r1 = r4.x0(r1)
            float r0 = r0.f18572M
            int r0 = r4.x0(r0)
            m1.y0.a.k(r4, r3, r1, r0)
            goto L42
        L32:
            float r1 = r0.f18571L
            int r1 = r4.x0(r1)
            float r0 = r0.f18572M
            int r0 = r4.x0(r0)
            r2 = 0
            r4.h(r3, r1, r0, r2)
        L42:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
