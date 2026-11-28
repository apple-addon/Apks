package p011a9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28868c;

    public /* synthetic */ c(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f28866a = r2
            r0.f28867b = r1
            r0.f28868c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            r0 = 0
            r1 = 1
            int r2 = r5.f28866a
            switch(r2) {
                case 0: goto L7d;
                case 1: goto L2c;
                default: goto L7;
            }
        L7:
            S0.f r6 = (S0.f) r6
            S0.b r0 = r6.f18920a
            long r0 = r0.c()
            S0.b r2 = r6.f18920a
            O1.n r2 = r2.getLayoutDirection()
            java.lang.Object r3 = r5.f28867b
            V0.f0 r3 = (V0.f0) r3
            V0.U r0 = r3.a(r0, r2, r6)
            I.F0 r1 = new I.F0
            java.lang.Object r5 = r5.f28868c
            w0.B5$a r5 = (w0.B5.a) r5
            r2 = 6
            r1.<init>(r0, r2, r5)
            lh.f r5 = r6.b(r1)
            return r5
        L2c:
            java.lang.Object r2 = r5.f28867b
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment r2 = (com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment) r2
            java.lang.Object r5 = r5.f28868c
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            com.apple.android.music.common.T0 r6 = (com.apple.android.music.common.T0) r6
            com.apple.android.music.common.U0 r3 = r6.f40702a
            if (r3 != 0) goto L3c
            r3 = -1
            goto L44
        L3c:
            int[] r4 = com.apple.android.music.social.fragments.onboarding.w.a.f50264a
            int r3 = r3.ordinal()
            r3 = r4[r3]
        L44:
            if (r3 == r1) goto L77
            r1 = 2
            r4 = 0
            if (r3 == r1) goto L51
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment.g1(r5, r4)
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment.h1(r2, r0)
            goto L7a
        L51:
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment.g1(r5, r4)
            ja.T0 r5 = p202ja.T0.f60558a
            monitor-enter(r5)
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L74
            monitor-exit(r5)
            ja.E0 r5 = p202ja.T0.e()
            O2.e$a<java.util.Set<java.lang.String>> r1 = p202ja.T0.f60568k
            r5.h(r1, r0)
            ja.E0 r5 = p202ja.T0.e()
            O2.e$a<java.util.Set<java.lang.String>> r1 = p202ja.T0.f60565h
            r5.h(r1, r0)
            T r5 = r6.f40704c
            java.lang.String r5 = (java.lang.String) r5
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment.h1(r2, r5)
            goto L7a
        L74:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        L77:
            com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment.g1(r5, r1)
        L7a:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L7d:
            U.E r6 = (U.E) r6
            java.lang.String r2 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r6, r2)
            a9.g r2 = new a9.g
            java.lang.Object r3 = r5.f28868c
            H0.h r3 = (H0.h) r3
            java.lang.Object r5 = r5.f28867b
            java.lang.String r5 = (java.lang.String) r5
            r2.<init>(r5, r3)
            H0.h r5 = new H0.h
            r3 = -1925626290(0xffffffff8d39464e, float:-5.7092153E-31)
            r5.<init>(r3, r2, r1)
            r1 = 3
            U.E.f(r6, r0, r5, r1)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
