package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2800b;

    public /* synthetic */ b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2799a = r2
            r0.f2800b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r9) {
            r8 = this;
            java.lang.Object r0 = r8.f2800b
            int r8 = r8.f2799a
            switch(r8) {
                case 0: goto L7e;
                case 1: goto L78;
                case 2: goto L72;
                case 3: goto L5a;
                case 4: goto L54;
                case 5: goto L26;
                default: goto L7;
            }
        L7:
            int r8 = com.google.android.material.search.SearchView.f54946i0
            com.google.android.material.search.SearchView r0 = (com.google.android.material.search.SearchView) r0
            com.google.android.material.search.SearchView$c r8 = r0.f54968g0
            com.google.android.material.search.SearchView$c r9 = com.google.android.material.search.SearchView.c.HIDDEN
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L25
            com.google.android.material.search.SearchView$c r8 = r0.f54968g0
            com.google.android.material.search.SearchView$c r9 = com.google.android.material.search.SearchView.c.HIDING
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L20
            goto L25
        L20:
            com.google.android.material.search.e r8 = r0.f54948L
            r8.j()
        L25:
            return
        L26:
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r0 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r0
            com.apple.android.music.common.views.CustomSearchView r8 = r0.f48923h0
            if (r8 == 0) goto L2f
            r8.clearFocus()
        L2f:
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r8 = r0.f2844c0
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r8.setShowSearchKeyboardAutomatically(r9)
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r8 = r0.J1()
            if (r8 == 0) goto L4c
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CANCEL
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            android.content.Context r1 = r8.requireContext()
            java.lang.String r4 = "cancel"
            r5 = 0
            r6 = 0
            r7 = 0
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
        L4c:
            O4.w r8 = E1.M.g(r0)
            r8.f()
            return
        L54:
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = (com.apple.android.music.profiles.BaseProfileEpoxyController) r0
            com.apple.android.music.profiles.BaseProfileEpoxyController.j(r0, r9)
            return
        L5a:
            com.apple.android.music.listennow.ListenNowEpoxyController r0 = (com.apple.android.music.listennow.ListenNowEpoxyController) r0
            oi.a r8 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getOnShowLocationPicker$p(r0)
            r8.invoke()
            android.content.Context r8 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMCtx$p(r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r1 = "ChooseLocation"
            r2 = 0
            com.apple.android.music.metrics.b.v(r8, r9, r0, r1, r2)
            return
        L72:
            com.apple.android.music.common.views.EmojiSearchFragment r0 = (com.apple.android.music.common.views.EmojiSearchFragment) r0
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            return
        L78:
            com.apple.android.music.common.fragment.MusicContentFragment r0 = (com.apple.android.music.common.fragment.MusicContentFragment) r0
            r0.p1()
            return
        L7e:
            r8 = 1
            D9.c r0 = (D9.c) r0
            r0.f2832d = r8
            com.apple.android.music.model.BaseContentItem r8 = r0.f45402h
            r8.getTitle()
            r8.getId()
            java.lang.ref.WeakReference<android.content.Context> r9 = r0.f2802j
            java.lang.Object r9 = r9.get()
            android.content.Context r9 = (android.content.Context) r9
            F9.o.a(r8, r9)
            return
    }
}
