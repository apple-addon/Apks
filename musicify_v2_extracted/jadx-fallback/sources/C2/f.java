package C2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Ve.InterfaceC2603f, Dh.e, J4.C1391e1.c, com.airbnb.epoxy.b0, Dh.h, com.google.android.material.tabs.c.b, Z3.AbstractC2797e.d, com.airbnb.epoxy.g0, p508z2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1601a;

    public /* synthetic */ f(java.lang.Object r1) {
            r0 = this;
            r0.f1601a = r1
            r0.<init>()
            return
    }

    @Override // p508z2.c
    public boolean a(p508z2.d r5, int r6, android.os.Bundle r7) {
            r4 = this;
            r0 = 1
            r6 = r6 & r0
            if (r6 == 0) goto L22
            z2.d$a r6 = r5.f86432a     // Catch: java.lang.Exception -> L6d
            android.view.inputmethod.InputContentInfo r6 = r6.f86433a     // Catch: java.lang.Exception -> L6d
            r6.requestPermission()     // Catch: java.lang.Exception -> L6d
            z2.d$a r6 = r5.f86432a
            android.view.inputmethod.InputContentInfo r6 = r6.f86433a
            if (r7 != 0) goto L17
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            goto L1d
        L17:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>(r7)
            r7 = r1
        L1d:
            java.lang.String r1 = "androidx.core.view.extra.INPUT_CONTENT_INFO"
            r7.putParcelable(r1, r6)
        L22:
            android.content.ClipData r6 = new android.content.ClipData
            z2.d$a r1 = r5.f86432a
            android.view.inputmethod.InputContentInfo r1 = r1.f86433a
            android.content.ClipDescription r1 = r1.getDescription()
            android.content.ClipData$Item r2 = new android.content.ClipData$Item
            z2.d$a r5 = r5.f86432a
            android.view.inputmethod.InputContentInfo r3 = r5.f86433a
            android.net.Uri r3 = r3.getContentUri()
            r2.<init>(r3)
            r6.<init>(r1, r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            r3 = 2
            if (r1 < r2) goto L49
            x2.c$a r1 = new x2.c$a
            r1.<init>(r6, r3)
            goto L52
        L49:
            x2.c$c r1 = new x2.c$c
            r1.<init>()
            r1.f82844a = r6
            r1.f82845b = r3
        L52:
            android.view.inputmethod.InputContentInfo r5 = r5.f86433a
            android.net.Uri r5 = r5.getLinkUri()
            r1.b(r5)
            r1.a(r7)
            x2.c r5 = r1.build()
            java.lang.Object r4 = r4.f1601a
            q.k r4 = (p330q.C5732k) r4
            x2.c r4 = p468x2.E.h(r4, r5)
            if (r4 != 0) goto L6d
            return r0
        L6d:
            r4 = 0
            return r4
    }

    @Override // Dh.e
    public void accept(java.lang.Object r8) {
            r7 = this;
            java.lang.Long r8 = (java.lang.Long) r8
            java.lang.Object r7 = r7.f1601a
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction r7 = (com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction) r7
            r7.getClass()
            long r0 = r8.longValue()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L26
            long r2 = r8.longValue()
            android.content.Context r1 = r7.f2806b
            D9.n r6 = new D9.n
            r6.<init>(r7)
            java.lang.String r5 = r7.l
            int r4 = r7.f45409j
            p379s8.j.b(r1, r2, r4, r5, r6)
            return
        L26:
            r7.a()
            return
    }

    @Override // com.google.android.material.tabs.c.b
    public void b(com.google.android.material.tabs.TabLayout.g r7, int r8) {
            r6 = this;
            int r0 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.f48920u0
            java.lang.Object r6 = r6.f1601a
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r6 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r6
            java.util.HashMap<java.lang.Integer, z9.f> r0 = r6.f48928m0
            java.util.Objects.toString(r0)
            java.util.HashMap<java.lang.Integer, java.lang.String> r0 = r6.f48929n0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            r2 = 0
            if (r1 == 0) goto L2d
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r4 = "getDefault(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.String r1 = r1.toUpperCase(r3)
            java.lang.String r3 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            goto L2e
        L2d:
            r1 = r2
        L2e:
            r7.b(r1)
            androidx.viewpager2.widget.ViewPager2 r7 = r6.f48922g0
            if (r7 == 0) goto L3a
            androidx.recyclerview.widget.RecyclerView$f r7 = r7.getAdapter()
            goto L3b
        L3a:
            r7 = r2
        L3b:
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.ScreenSlidePagerAdapter"
            kotlin.jvm.internal.l.e(r7, r1)
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$a r7 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.a) r7
            java.util.HashMap<java.lang.Integer, z9.f> r7 = r7.f48937n
            if (r7 == 0) goto L51
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            java.lang.Object r7 = r7.get(r1)
            z9.f r7 = (p515z9.f) r7
            goto L52
        L51:
            r7 = r2
        L52:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 1
            r3.<init>(r4)
            if (r7 == 0) goto L64
            java.lang.String r7 = r7.e()
            goto L65
        L64:
            r7 = r2
        L65:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r8)
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            N8.c r4 = new N8.c
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4.f13212a = r7
            r7 = 0
            r4.f13213b = r7
            java.lang.String r5 = "filter"
            r4.f13214c = r5
            r4.f13215d = r2
            r4.f13216e = r8
            r4.f13217f = r1
            r4.f13218g = r2
            r4.f13220i = r2
            r4.f13221j = r2
            r4.f13224n = r0
            r4.f13225o = r2
            r4.f13222k = r3
            r4.f13226p = r2
            r4.f13227q = r2
            r4.f13228r = r7
            r4.f13229s = r7
            r4.l = r2
            r4.f13223m = r2
            r4.f13219h = r2
            r4.f13230t = r2
            N8.d r6 = r6.f2846e0
            if (r6 == 0) goto Lad
            java.lang.String r7 = "filters"
            r6.h(r4, r7)
        Lad:
            return
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.K r1 = (com.apple.android.music.K) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f1601a
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r0
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.f(r0, r1, r2)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f1601a
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.t1(r0, r2)
            return
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r5) {
            r4 = this;
            int r0 = androidx.credentials.playservices.HiddenActivity.f30545c
            boolean r0 = r5 instanceof p227ke.b
            if (r0 == 0) goto L1c
            java.util.Set<java.lang.Integer> r0 = D2.a.f2539a
            r1 = r5
            ke.b r1 = (p227ke.b) r1
            com.google.android.gms.common.api.Status r1 = r1.f62858a
            int r1 = r1.f52827a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L1c
            java.lang.String r0 = "GET_INTERRUPTED"
            goto L1e
        L1c:
            java.lang.String r0 = "GET_NO_CREDENTIALS"
        L1e:
            java.lang.Object r4 = r4.f1601a
            androidx.credentials.playservices.HiddenActivity r4 = (androidx.credentials.playservices.HiddenActivity) r4
            android.os.ResultReceiver r1 = r4.f30546a
            kotlin.jvm.internal.l.d(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "During get sign-in intent, failure response from one tap: "
            r2.<init>(r3)
            java.lang.String r5 = r5.getMessage()
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            r4.a(r1, r0, r5)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.k0 r1 = (com.apple.android.music.C3613k0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f1601a
            com.apple.android.music.library2.LibraryEditEpoxyController r0 = (com.apple.android.music.library2.LibraryEditEpoxyController) r0
            com.apple.android.music.library2.LibraryEditEpoxyController.a(r0, r1, r2, r3)
            return
    }

    @Override // Dh.h
    public boolean test(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f1601a
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r0 = (com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider) r0
            v6.c r1 = (p434v6.c) r1
            boolean r0 = com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.i(r0, r1)
            return r0
    }

    @Override // Z3.AbstractC2797e.d
    public long timeUsToTargetTime(long r9) {
            r8 = this;
            java.lang.Object r8 = r8.f1601a
            Z3.v r8 = (Z3.v) r8
            int r0 = r8.f28128e
            long r0 = (long) r0
            long r9 = r9 * r0
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r9 / r0
            long r8 = r8.f28133j
            r0 = 1
            long r6 = r8 - r0
            r4 = 0
            long r8 = C3.d0.k(r2, r4, r6)
            return r8
    }
}
