package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F5 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19489b;

    public /* synthetic */ F5(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19488a = r2
            r0.f19489b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r13.f19489b
            int r13 = r13.f19488a
            switch(r13) {
                case 0: goto L186;
                case 1: goto L17e;
                case 2: goto L164;
                case 3: goto L11a;
                case 4: goto Lfd;
                case 5: goto Le9;
                case 6: goto Lcf;
                case 7: goto Lba;
                case 8: goto L3e;
                case 9: goto L2d;
                case 10: goto L20;
                case 11: goto L17;
                default: goto La;
            }
        La:
            z0.S r14 = (p506z0.S) r14
            w0.p2 r3 = (p446w0.DialogC6473p2) r3
            r3.show()
            W.d0 r13 = new W.d0
            r13.<init>(r3, r1)
            return r13
        L17:
            java.lang.String r3 = (java.lang.String) r3
            com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener r14 = (com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener) r14
            kotlin.Unit r13 = com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1.a(r3, r14)
            return r13
        L20:
            com.apple.android.music.storeapi.model.Cookie r3 = (com.apple.android.music.storeapi.model.Cookie) r3
            com.apple.android.music.storeapi.model.Cookie r14 = (com.apple.android.music.storeapi.model.Cookie) r14
            boolean r13 = com.apple.android.music.storeapi.stores.CookieStore.f(r3, r14)
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            return r13
        L2d:
            com.apple.android.music.player.a r14 = (com.apple.android.music.player.C3882a) r14
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r3 = (com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment) r3
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r13 = r3.f48889i0
            if (r13 == 0) goto L3b
            kotlin.jvm.internal.l.d(r14)
            r13.setPlaybackState(r14)
        L3b:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L3e:
            com.apple.android.music.mediaapi.models.MediaEntity r14 = (com.apple.android.music.mediaapi.models.MediaEntity) r14
            int r13 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r13 = "unpinItem"
            kotlin.jvm.internal.l.g(r14, r13)
            com.apple.android.music.library3.LibraryComposeContentFragment r3 = (com.apple.android.music.library3.LibraryComposeContentFragment) r3
            r3.getClass()
            com.apple.android.medialibrary.library.MediaLibrary r13 = com.apple.android.medialibrary.library.a.d0()
            if (r13 == 0) goto L76
            com.apple.android.medialibrary.library.a r13 = (com.apple.android.medialibrary.library.a) r13
            boolean r13 = r13.isReady()
            if (r13 != r1) goto L76
            com.apple.android.music.library2.LibraryViewModel r13 = r3.getLibraryViewModel()
            com.apple.android.music.library2.LibraryViewModel r0 = r3.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS
            if (r0 != r4) goto L6b
            goto L6c
        L6b:
            r1 = r2
        L6c:
            Sb.K r0 = new Sb.K
            r2 = 2
            r0.<init>(r3, r2, r14)
            r13.unpinItem(r14, r1, r0)
            goto L9b
        L76:
            boolean r13 = A.b.g()
            if (r13 == 0) goto L8f
            Qb.a r13 = Qb.a.f15781a
            r13.getClass()
            boolean r13 = Qb.a.j()
            if (r13 == 0) goto L8f
            androidx.fragment.app.t r13 = r3.requireActivity()
            com.apple.android.music.common.r.u0(r13)
            goto L9b
        L8f:
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r13 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            java.lang.String r1 = "subscribe"
            r13.<init>(r1, r0, r0)
            r0 = 15
            r3.notifyActivityOfEvent(r0, r13)
        L9b:
            android.content.Context r4 = r3.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.UNPIN
            java.lang.String r7 = r14.getId()
            int r13 = r14.getContentType()
            java.util.HashMap r10 = com.apple.android.music.common.actionsheet.C3413e.x0(r13)
            r8 = 0
            r9 = 0
            r11 = 0
            java.lang.String r12 = "contextualAction"
            com.apple.android.music.metrics.b.u(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lba:
            java.lang.String r14 = (java.lang.String) r14
            java.lang.String r13 = "updated"
            kotlin.jvm.internal.l.g(r14, r13)
            int r13 = com.apple.android.music.connect.fragments.ReportConcernFragment.f42932c
            com.apple.android.music.connect.fragments.ReportConcernFragment r3 = (com.apple.android.music.connect.fragments.ReportConcernFragment) r3
            com.apple.android.music.connect.activity.ReportConcernViewModel r13 = r3.t1()
            r13.setConcernComments(r14)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lcf:
            z0.S r14 = (p506z0.S) r14
            java.util.HashMap<java.lang.String, java.lang.String> r13 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            java.lang.String r13 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r14, r13)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r3
            com.apple.android.music.viewmodel.FloatingElementsViewModel r13 = r3.getFloatingElementsViewModel()
            com.apple.android.music.viewmodel.h r14 = com.apple.android.music.viewmodel.h.DARK
            r13.setSystemBarAppearance(r14)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$a r13 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$a
            r13.<init>()
            return r13
        Le9:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r13 = r14.booleanValue()
            java.util.HashMap<java.lang.String, java.lang.String> r14 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r3
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r14 = r3.x1()
            r14.playlistPublicStateUpdated(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lfd:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r3
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r13 = r3.f38635f
            if (r13 == 0) goto L114
            androidx.recyclerview.widget.RecyclerView$n r13 = r13.getLayoutManager()
            if (r13 == 0) goto L10f
            android.os.Parcelable r0 = r13.w0()
        L10f:
            r3.f38622Q = r0
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L114:
            java.lang.String r13 = "recyclerView"
            kotlin.jvm.internal.l.m(r13)
            throw r0
        L11a:
            dk.a r14 = (p088dk.a) r14
            java.lang.String r13 = "$this$buildSerialDescriptor"
            kotlin.jvm.internal.l.g(r14, r13)
            fk.g0 r13 = fk.o0.f58341b
            java.lang.String r0 = "type"
            r1 = 12
            p088dk.a.b(r14, r0, r13, r1)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "kotlinx.serialization.Sealed<"
            r13.<init>(r0)
            bk.g r3 = (p044bk.g) r3
            vi.d<T> r0 = r3.f36350a
            java.lang.String r0 = r0.i()
            r13.append(r0)
            r0 = 62
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            dk.i$a r0 = dk.i.a.f56974a
            dk.e[] r2 = new p088dk.e[r2]
            Z.k r4 = new Z.k
            r5 = 3
            r4.<init>(r3, r5)
            dk.f r13 = p088dk.h.c(r13, r0, r2, r4)
            java.lang.String r0 = "value"
            p088dk.a.b(r14, r0, r13, r1)
            java.util.List<? extends java.lang.annotation.Annotation> r13 = r3.f36351b
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r13, r0)
            r14.f56941b = r13
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L164:
            w1.L r14 = (p447w1.L) r14
            w1.K<p0.Q> r13 = p311p0.S.f67556c
            p0.Q r4 = new p0.Q
            b0.F0 r5 = p024b0.F0.Cursor
            p0.r r3 = (p311p0.r) r3
            long r6 = r3.a()
            p0.P r8 = p311p0.P.Middle
            r9 = 1
            r4.<init>(r5, r6, r8, r9)
            r14.d(r13, r4)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L17e:
            androidx.lifecycle.MediatorLiveData r3 = (androidx.lifecycle.MediatorLiveData) r3
            r3.setValue(r14)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L186:
            m1.y0$a r14 = (m1.y0.a) r14
            java.lang.String r13 = "$this$layout"
            kotlin.jvm.internal.l.g(r14, r13)
            m1.y0 r3 = (p252m1.y0) r3
            r13 = 0
            r14.h(r3, r2, r2, r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
