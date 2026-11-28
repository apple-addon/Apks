package D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2470b;

    public /* synthetic */ g(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2469a = r2
            r0.f2470b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r15) {
            r14 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r14.f2470b
            int r14 = r14.f2469a
            switch(r14) {
                case 0: goto L137;
                case 1: goto L107;
                case 2: goto Lf8;
                case 3: goto Lec;
                case 4: goto L77;
                case 5: goto L60;
                case 6: goto L56;
                case 7: goto L41;
                case 8: goto L2d;
                case 9: goto L14;
                default: goto La;
            }
        La:
            m1.y0$a r15 = (m1.y0.a) r15
            m1.y0 r3 = (p252m1.y0) r3
            m1.y0.a.i(r15, r3, r2, r2)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L14:
            m1.y0$a r15 = (m1.y0.a) r15
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r14 = r3.size()
            r0 = r2
        L1d:
            if (r0 >= r14) goto L2a
            java.lang.Object r4 = r3.get(r0)
            m1.y0 r4 = (p252m1.y0) r4
            m1.y0.a.i(r15, r4, r2, r2)
            int r0 = r0 + r1
            goto L1d
        L2a:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L2d:
            z0.S r15 = (p506z0.S) r15
            java.lang.String r14 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r15, r14)
            la.d r3 = (p242la.C5328d) r3
            I.Q r14 = r3.f63893b
            r14.invoke()
            la.F r14 = new la.F
            r14.<init>()
            return r14
        L41:
            java.util.List r15 = (java.util.List) r15
            l0.b1 r3 = (p233l0.b1) r3
            l0.l1 r14 = r3.f63154T
            z1.Q r14 = r14.c()
            if (r14 == 0) goto L51
            boolean r2 = r15.add(r14)
        L51:
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r2)
            return r14
        L56:
            java.lang.Throwable r15 = (java.lang.Throwable) r15
            Nj.r0 r3 = (Nj.InterfaceC1721r0) r3
            r3.a(r0)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L60:
            com.apple.android.music.mediaapi.models.MediaEntity r15 = (com.apple.android.music.mediaapi.models.MediaEntity) r15
            int r14 = com.apple.android.music.search2.RecentlySearchedFragment.f49053m0
            if (r15 == 0) goto L69
            r15.getPersistentId()
        L69:
            if (r15 == 0) goto L74
            com.apple.android.music.search2.RecentlySearchedFragment r3 = (com.apple.android.music.search2.RecentlySearchedFragment) r3
            com.apple.android.music.search2.RecentlySearchedEpoxyController r14 = r3.f49055g0
            if (r14 == 0) goto L74
            r14.onPersistentIdUpdated(r15)
        L74:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L77:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r15 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r15
            com.apple.android.medialibrary.library.MediaLibrary r12 = com.apple.android.medialibrary.library.a.d0()
            if (r12 != 0) goto L84
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
        L82:
            r1 = r2
            goto Le7
        L84:
            if (r15 == 0) goto L82
            r14 = r12
            com.apple.android.medialibrary.library.a r14 = (com.apple.android.medialibrary.library.a) r14
            boolean r14 = r14.isReady()
            if (r14 == 0) goto L82
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r3
            r3.setPageResponse(r15)
            I9.d r4 = new I9.d
            J9.a$b r5 = J9.a.b.EXISTING
            Nj.L0 r14 = Gj.p.c()
            Xj.c r15 = Nj.Y.f13596a
            Oj.e r15 = Uj.q.f22955a
            Oj.e r15 = r15.z0()
            ei.e r14 = ei.e.a.C0675a.c(r14, r15)
            Uj.d r6 = Nj.H.a(r14)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = r3.getPageResponse()
            long r8 = r3.getPid()
            r10 = 0
            r11 = 0
            r13 = 48
            r4.<init>(r5, r6, r7, r8, r10, r11, r12, r13)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setPlaylistEditSession$p(r3, r4)
            androidx.lifecycle.MutableLiveData r14 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_startEditSessionLiveData$p(r3)
            J9.a r15 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r3)
            r14.setValue(r15)
            Qj.j0 r14 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_numOfItemsInSession$p(r3)
            J9.a r15 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r3)
            if (r15 == 0) goto Ld8
            int r15 = r15.numOfItems()
            goto Ld9
        Ld8:
            r15 = r2
        Ld9:
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r14.setValue(r15)
            r14 = 3
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.updateEditStateOnQueryProcessingEvent$default(r3, r2, r2, r14, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.populateCoversData$default(r3, r2, r1, r0)
        Le7:
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r1)
            return r14
        Lec:
            java.lang.Long r15 = (java.lang.Long) r15
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r14 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r3
            r3.L1()
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        Lf8:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            r15.booleanValue()
            int r14 = com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment.f43313f
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            r3.setValue(r15)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L107:
            java.lang.String r3 = (java.lang.String) r3
            o5.a r15 = (p295o5.a) r15
            java.lang.String r14 = "_connection"
            kotlin.jvm.internal.l.g(r15, r14)
            java.lang.String r14 = "SELECT name FROM workname WHERE work_spec_id=?"
            o5.c r14 = r15.J0(r14)
            r14.J(r1, r3)     // Catch: java.lang.Throwable -> L12c
            java.util.ArrayList r15 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L12c
            r15.<init>()     // Catch: java.lang.Throwable -> L12c
        L11e:
            boolean r0 = r14.H0()     // Catch: java.lang.Throwable -> L12c
            if (r0 == 0) goto L12f
            java.lang.String r0 = r14.y0(r2)     // Catch: java.lang.Throwable -> L12c
            r15.add(r0)     // Catch: java.lang.Throwable -> L12c
            goto L11e
        L12c:
            r0 = move-exception
            r15 = r0
            goto L133
        L12f:
            r14.close()
            return r15
        L133:
            r14.close()
            throw r15
        L137:
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r14 = r3.contains(r15)
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            return r14
    }
}
