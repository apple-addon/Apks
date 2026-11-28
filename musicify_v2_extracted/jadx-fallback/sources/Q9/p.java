package Q9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15776b;

    public /* synthetic */ p(Q9.n r1, int r2) {
            r0 = this;
            r2 = 0
            r0.f15775a = r2
            r0.<init>()
            r0.f15776b = r1
            return
    }

    public /* synthetic */ p(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f15775a = r2
            r0.f15776b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            r0 = 1
            java.lang.Object r1 = r2.f15776b
            int r2 = r2.f15775a
            switch(r2) {
                case 0: goto L5c;
                case 1: goto L34;
                default: goto L8;
            }
        L8:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            Nj.G r4 = (Nj.G) r4
            com.apple.android.music.search.d r2 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            java.lang.String r2 = "cause"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "lifecycleScope"
            kotlin.jvm.internal.l.g(r4, r2)
            boolean r2 = Nj.H.g(r4)
            if (r2 == 0) goto L31
            r2 = 0
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r1 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r1
            r1.showLoader(r2)
            boolean r2 = r1.canLoadContent()
            if (r2 == 0) goto L2e
            r1.showResponseErrorPage(r0)
            goto L31
        L2e:
            r1.showNetworkErrorPage()
        L31:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L34:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            if (r2 < 0) goto L59
            M0.q r1 = (M0.q) r1
            int r4 = r1.size()
            if (r2 >= r4) goto L59
            if (r3 < 0) goto L59
            int r4 = r1.size()
            if (r3 >= r4) goto L59
            java.lang.Object r2 = r1.remove(r2)
            r1.add(r3, r2)
        L59:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L5c:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            int r2 = com.apple.android.music.library3.librarypin.o.m(r0)
            Q9.n r1 = (Q9.n) r1
            Q9.q.a(r1, r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
