package K;

/* JADX INFO: renamed from: K.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1541j0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9706c;

    public /* synthetic */ C1541j0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f9704a = r2
            r0.f9705b = r1
            r0.f9706c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            java.lang.Object r1 = r7.f9706c
            java.lang.Object r2 = r7.f9705b
            int r7 = r7.f9704a
            switch(r7) {
                case 0: goto L7c;
                case 1: goto L38;
                default: goto La;
            }
        La:
            java.lang.String r8 = (java.lang.String) r8
            int r7 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            java.lang.String r7 = "platformId"
            kotlin.jvm.internal.l.g(r8, r7)
            com.apple.android.music.replayinapp.ReplayInAppFragment r2 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r2
            boolean r7 = r2.isAdded()
            if (r7 == 0) goto L35
            r7 = 0
            Yb.f.dismissModalBottomSheet$default(r2, r7, r0, r7)
            androidx.lifecycle.d0 r7 = r2.f48406b
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.replayinapp.ReplayShareViewModel r7 = (com.apple.android.music.replayinapp.ReplayShareViewModel) r7
            androidx.fragment.app.t r0 = r2.requireActivity()
            java.lang.String r2 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            java.io.File r1 = (java.io.File) r1
            r7.shareAssetToPlatform(r1, r8, r0)
        L35:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L38:
            U.E r8 = (U.E) r8
            int r7 = com.apple.android.music.connect.fragments.ReportConcernFragment.f42932c
            java.lang.String r7 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r8, r7)
            java.util.List r2 = (java.util.List) r2
            int r7 = r2.size()
            S.Q r3 = new S.Q
            r4 = 2
            r3.<init>(r2, r4)
            O.p0 r4 = new O.p0
            r5 = 3
            r4.<init>(r5)
            com.apple.android.music.connect.fragments.ReportConcernFragment$a r5 = new com.apple.android.music.connect.fragments.ReportConcernFragment$a
            com.apple.android.music.connect.fragments.ReportConcernFragment r1 = (com.apple.android.music.connect.fragments.ReportConcernFragment) r1
            r5.<init>(r2, r1)
            H0.h r2 = new H0.h
            r6 = 952802837(0x38ca9e15, float:9.661556E-5)
            r2.<init>(r6, r5, r0)
            r8.b(r7, r3, r4, r2)
            com.apple.android.music.connect.fragments.ReportConcernFragment$b r7 = new com.apple.android.music.connect.fragments.ReportConcernFragment$b
            r7.<init>(r1)
            H0.h r1 = new H0.h
            r2 = -123426164(0xfffffffff8a4aa8c, float:-2.6718618E34)
            r1.<init>(r2, r7, r0)
            java.lang.String r7 = "COMMENTS_ID"
            java.lang.String r0 = "COMMENTS"
            r8.g(r7, r0, r1)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L7c:
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            Q.j r1 = (Q.j) r1
            Q.k r2 = (Q.k) r2
            r2.a(r1)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
