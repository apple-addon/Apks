package p009a7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f28832b;

    public /* synthetic */ f(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f28831a = r2
            r0.f28832b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r8) {
            r7 = this;
            androidx.fragment.app.o r8 = r7.f28832b
            int r7 = r7.f28831a
            switch(r7) {
                case 0: goto L3c;
                case 1: goto L28;
                default: goto L7;
            }
        L7:
            com.apple.android.music.search.d r7 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r8 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r8
            androidx.lifecycle.d0 r7 = r8.f48839b
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.search.SearchViewModel r7 = (com.apple.android.music.search.SearchViewModel) r7
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r7.setShowSearchKeyboardAutomatically(r0)
            O4.w r1 = E1.M.g(r8)
            r3 = 0
            r6 = 14
            r2 = 2131364144(0x7f0a0930, float:1.8348117E38)
            r4 = 0
            r5 = 0
            M9.p.p(r1, r2, r3, r4, r5, r6)
            return
        L28:
            com.apple.android.music.commerce.activities.SonosAppleFragment r8 = (com.apple.android.music.commerce.activities.SonosAppleFragment) r8
            r8.getClass()
            androidx.lifecycle.x r7 = E.a.g(r8)
            com.apple.android.music.commerce.activities.c r0 = new com.apple.android.music.commerce.activities.c
            r1 = 0
            r0.<init>(r8, r1)
            r8 = 3
            Nj.C1699g.c(r7, r1, r1, r0, r8)
            return
        L3c:
            int r7 = com.apple.android.music.amplify.AmplifyRedeemCodeFragment.f38311k
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment r8 = (com.apple.android.music.amplify.AmplifyRedeemCodeFragment) r8
            r8.finish()
            return
    }
}
