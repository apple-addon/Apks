package com.apple.android.music.library2;

/* JADX INFO: renamed from: com.apple.android.music.library2.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3659q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44291b;

    public /* synthetic */ C3659q(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f44290a = r2
            r0.f44291b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            java.lang.Object r0 = r3.f44291b
            int r3 = r3.f44290a
            switch(r3) {
                case 0: goto L52;
                case 1: goto L48;
                case 2: goto L37;
                case 3: goto L2f;
                case 4: goto L1c;
                case 5: goto L11;
                default: goto L7;
            }
        L7:
            int r3 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            com.apple.android.music.replayinapp.ReplayInAppFragment r0 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r0
            r0.dismissAlertDialog()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L11:
            lb.b r0 = (p243lb.b) r0
            ai.t r3 = r0.f64302i
            java.lang.Object r3 = r3.getValue()
            jb.s r3 = (p203jb.s) r3
            return r3
        L1c:
            l0.b1 r0 = (p233l0.b1) r0
            Nj.G r3 = r0.f2()
            l0.b1$a r1 = new l0.b1$a
            r2 = 0
            r1.<init>(r0, r2)
            r0 = 3
            Nj.C1699g.c(r3, r2, r2, r1, r0)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
        L2f:
            e0.g r0 = (p090e0.g) r0
            r0.close()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L37:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "Error declining follow request "
            r3.<init>(r1)
            java.lang.String r0 = (java.lang.String) r0
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            return r3
        L48:
            com.apple.android.music.settings2.fragment.ListPreferenceFragment r0 = (com.apple.android.music.settings2.fragment.ListPreferenceFragment) r0
            int r3 = r0.f49437c
            z0.A0 r0 = new z0.A0
            r0.<init>(r3)
            return r0
        L52:
            com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r0
            boolean r3 = com.apple.android.music.library2.LibraryRecyclerContentFragment.w1(r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
    }
}
