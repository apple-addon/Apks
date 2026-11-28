package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2536c;

    public /* synthetic */ y(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f2534a = r2
            r0.f2535b = r1
            r0.f2536c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f2534a
            switch(r0) {
                case 0: goto L73;
                case 1: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f2536c
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r0
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult) r4
            java.lang.Object r3 = r3.f2535b
            oi.l r3 = (p308oi.l) r3
            kotlin.Unit r3 = com.apple.mediaservices.amsuikit.pageview.PageViewState.b(r3, r0, r4)
            return r3
        L14:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            java.lang.Object r4 = r3.f2535b
            com.apple.android.music.collection.mediaapi.fragment.ApproveCollabUpsellFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.ApproveCollabUpsellFragment) r4
            q8.d5 r0 = r4.e1()
            com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel r1 = r4.f38658h
            r2 = 0
            if (r1 == 0) goto L28
            java.lang.String r1 = r1.getUpsellTitle(r2)
            goto L29
        L28:
            r1 = r2
        L29:
            r0.r0(r1)
            java.lang.Object r3 = r3.f2536c
            kotlin.jvm.internal.F r3 = (kotlin.jvm.internal.F) r3
            T r0 = r3.f62969a
            q8.I1 r0 = (p338q8.I1) r0
            if (r0 == 0) goto L49
            com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel r1 = r4.f38658h
            if (r1 == 0) goto L45
            com.apple.android.music.mediaapi.models.SocialProfile r1 = r1.getSocialProfile()
            if (r1 == 0) goto L45
            java.lang.String r1 = r1.getTitle()
            goto L46
        L45:
            r1 = r2
        L46:
            r0.setTitle(r1)
        L49:
            T r0 = r3.f62969a
            q8.I1 r0 = (p338q8.I1) r0
            if (r0 == 0) goto L60
            com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel r1 = r4.f38658h
            if (r1 == 0) goto L5d
            com.apple.android.music.mediaapi.models.SocialProfile r1 = r1.getSocialProfile()
            if (r1 == 0) goto L5d
            java.lang.String r2 = r1.getImageUrl()
        L5d:
            r0.setImageUrl(r2)
        L60:
            T r3 = r3.f62969a
            q8.I1 r3 = (p338q8.I1) r3
            if (r3 == 0) goto L69
            r3.n()
        L69:
            q8.d5 r3 = r4.e1()
            r3.n()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L73:
            java.lang.Object r0 = r3.f2535b
            D1.z r0 = (D1.z) r0
            java.lang.Object r3 = r3.f2536c
            D1.x r3 = (D1.x) r3
            D1.A r4 = (D1.A) r4
            H1.n r1 = r0.f2537a
            monitor-enter(r1)
            boolean r2 = r4.c()     // Catch: java.lang.Throwable -> L8f
            if (r2 == 0) goto L91
            F.w<D1.x, D1.A> r0 = r0.f2538b     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r3 = r0.d(r3, r4)     // Catch: java.lang.Throwable -> L8f
            D1.A r3 = (D1.A) r3     // Catch: java.lang.Throwable -> L8f
            goto L99
        L8f:
            r3 = move-exception
            goto L9d
        L91:
            F.w<D1.x, D1.A> r4 = r0.f2538b     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r3 = r4.e(r3)     // Catch: java.lang.Throwable -> L8f
            D1.A r3 = (D1.A) r3     // Catch: java.lang.Throwable -> L8f
        L99:
            monitor-exit(r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L9d:
            monitor-exit(r1)
            throw r3
    }
}
