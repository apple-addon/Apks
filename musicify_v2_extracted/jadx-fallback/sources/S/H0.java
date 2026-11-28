package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18585c;

    public /* synthetic */ H0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f18583a = r2
            r0.f18584b = r1
            r0.f18585c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            int r0 = r11.f18583a
            switch(r0) {
                case 0: goto L4f;
                case 1: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r11.f18585c
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r0
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            java.lang.Object r11 = r11.f18584b
            androidx.lifecycle.MediatorLiveData r11 = (androidx.lifecycle.MediatorLiveData) r11
            kotlin.Unit r11 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.b(r11, r0, r12)
            return r11
        L14:
            r0 = r12
            X0.c r0 = (X0.c) r0
            r0.Z1()
            java.lang.Object r12 = r11.f18584b
            b0.U0 r12 = (p024b0.U0) r12
            z0.C0 r1 = r12.f34407s
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L3a
            z0.C0 r12 = r12.f34408t
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L4c
        L3a:
            r8 = 0
            r9 = 0
            java.lang.Object r11 = r11.f18585c
            r1 = r11
            V0.v r1 = (V0.AbstractC2555v) r1
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r10 = 126(0x7e, float:1.77E-43)
            X0.e.J1(r0, r1, r2, r4, r6, r7, r8, r9, r10)
        L4c:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L4f:
            r0 = r12
            m1.y0$a r0 = (m1.y0.a) r0
            java.lang.Object r12 = r11.f18584b
            S.I0 r12 = (S.I0) r12
            oi.l<? super O1.c, O1.j> r1 = r12.f18593L
            java.lang.Object r1 = r1.invoke(r0)
            O1.j r1 = (O1.j) r1
            long r1 = r1.f14400a
            boolean r12 = r12.f18594M
            java.lang.Object r11 = r11.f18585c
            m1.y0 r11 = (p252m1.y0) r11
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r5 = 32
            if (r12 == 0) goto L78
            long r5 = r1 >> r5
            int r12 = (int) r5
            long r1 = r1 & r3
            int r1 = (int) r1
            m1.y0.a.l(r0, r11, r12, r1)
            goto L85
        L78:
            long r5 = r1 >> r5
            int r12 = (int) r5
            long r1 = r1 & r3
            int r3 = (int) r1
            r5 = 12
            r4 = 0
            r1 = r11
            r2 = r12
            m1.y0.a.p(r0, r1, r2, r3, r4, r5)
        L85:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
