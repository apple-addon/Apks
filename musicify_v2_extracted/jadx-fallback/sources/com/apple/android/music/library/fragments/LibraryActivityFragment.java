package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class LibraryActivityFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f43778j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f43779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f43780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.databinding.ViewDataBinding f43782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f43783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.library.model.LibraryViewModel f43784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.library.fragments.C3621d f43785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Hh.i f43786h;





    public LibraryActivityFragment() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f43781c = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void autoPlayContent() {
            r3 = this;
            boolean r0 = F9.o.t()
            if (r0 == 0) goto L21
            F9.a$b r0 = new F9.a$b
            r0.<init>()
            r1 = 1
            r0.f4114e = r1
            r0.f4111b = r1
            r1 = 0
            r0.f4113d = r1
            F9.a r1 = new F9.a
            r1.<init>(r0)
            android.content.Context r3 = r3.getContext()
            r0 = 0
            com.apple.android.music.player.L0.L(r1, r3, r0)
        L21:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$PageContext r0 = com.apple.android.music.figarometrics.events.Event.PageContext.Library
            java.lang.String r0 = r0.name()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r2 = this;
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.j()
            if (r2 == 0) goto Ld
            r2 = 0
            return r2
        Ld:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            com.apple.android.music.figarometrics.events.Event$PageDetails r0 = com.apple.android.music.figarometrics.events.Event.PageDetails.upsell
            java.lang.String r0 = r0.name()
            java.lang.String r1 = "name"
            r2.put(r1, r0)
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$PageContext r0 = com.apple.android.music.figarometrics.events.Event.PageContext.LibraryMenuSelection
            java.lang.String r0 = r0.name()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$PageType r0 = com.apple.android.music.figarometrics.events.Event.PageType.Library
            java.lang.String r0 = r0.name()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L2e
            boolean r0 = r1.f43780b
            if (r0 != 0) goto Lf
            goto L2e
        Lf:
            android.content.Context r0 = r1.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L2c
            boolean r1 = r1.f43780b
            if (r1 == 0) goto L2c
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 == 0) goto L2c
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r1 = r1.e0()
            if (r1 == 0) goto L2c
            goto L2e
        L2c:
            r1 = 0
            return r1
        L2e:
            r1 = 2131689483(0x7f0f000b, float:1.9007983E38)
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
            r3 = this;
            super.observeChangesForNavigationFragment()
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            com.apple.android.music.library.fragments.LibraryActivityFragment$4 r1 = new com.apple.android.music.library.fragments.LibraryActivityFragment$4
            androidx.lifecycle.C r2 = r3.getViewLifecycleOwner()
            r1.<init>(r3, r2)
            r2 = 53
            r0.observeEvent(r2, r1)
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            com.apple.android.music.library.fragments.LibraryActivityFragment$5 r1 = new com.apple.android.music.library.fragments.LibraryActivityFragment$5
            androidx.lifecycle.C r2 = r3.getViewLifecycleOwner()
            r1.<init>(r3, r2)
            r2 = 54
            r0.observeEvent(r2, r1)
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            com.apple.android.music.library.fragments.LibraryActivityFragment$6 r1 = new com.apple.android.music.library.fragments.LibraryActivityFragment$6
            androidx.lifecycle.C r2 = r3.getViewLifecycleOwner()
            r1.<init>(r3, r2)
            r3 = 55
            r0.observeEvent(r3, r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityResult(int r3, int r4, android.content.Intent r5) {
            r2 = this;
            r0 = 4914(0x1332, float:6.886E-42)
            if (r3 != r0) goto L13
            r0 = -1
            if (r4 != r0) goto L13
            androidx.fragment.app.G r0 = r2.getChildFragmentManager()
            java.lang.String r1 = "LibraryFragment"
            androidx.fragment.app.o r0 = r0.E(r1)
            com.apple.android.music.library.fragments.LibraryFragment r0 = (com.apple.android.music.library.fragments.LibraryFragment) r0
        L13:
            super.onActivityResult(r3, r4, r5)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onAttach(android.content.Context r4) {
            r3 = this;
            super.onAttach(r4)
            Xh.c r4 = com.apple.android.medialibrary.library.a.f37767F
            com.apple.android.music.library.fragments.c r0 = new com.apple.android.music.library.fragments.c
            r0.<init>(r3)
            r4.getClass()
            Kh.o r1 = new Kh.o
            r1.<init>(r4, r0)
            G4.A r4 = new G4.A
            r0 = 7
            r4.<init>(r0)
            J3.E r0 = new J3.E
            r2 = 3
            r0.<init>(r2)
            Hh.i r4 = r1.j(r4, r0)
            r3.f43786h = r4
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
            r4 = this;
            com.apple.android.music.library.model.LibraryState r0 = r4.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            r2 = 1
            if (r0 != r1) goto L39
            android.content.Context r0 = r4.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            r1 = 0
            if (r0 == 0) goto L35
            androidx.fragment.app.G r0 = r4.getChildFragmentManager()
            java.lang.String r3 = "G"
            androidx.fragment.app.o r0 = r0.E(r3)
            com.apple.android.music.library.fragments.G r0 = (com.apple.android.music.library.fragments.G) r0
            r0.g1()
            androidx.fragment.app.G r0 = r4.getChildFragmentManager()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L2e
            return r1
        L2e:
            androidx.fragment.app.G r0 = r4.getChildFragmentManager()
            r0.U()
        L35:
            r4.setIsShowLibrarySectionEditMode(r1)
            return r2
        L39:
            androidx.fragment.app.G r0 = r4.getChildFragmentManager()
            java.lang.String r1 = "LibraryFragment"
            androidx.fragment.app.o r0 = r0.E(r1)
            com.apple.android.music.library.fragments.LibraryFragment r0 = (com.apple.android.music.library.fragments.LibraryFragment) r0
            if (r0 == 0) goto L64
            J9.a r0 = r4.getPlaylistSession()
            if (r0 == 0) goto L5f
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L5e
            J9.a r0 = r4.getPlaylistSession()
            if (r0 == 0) goto L5e
            r0 = 62
            r4.notifyActivityOfEvent(r0)
        L5e:
            return r2
        L5f:
            boolean r4 = super.onBackPressed()
            return r4
        L64:
            boolean r4 = super.onBackPressed()
            return r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r5) {
            r4 = this;
            super.onCreate(r5)
            java.lang.String r0 = "intent_key_playlist_track_count"
            java.lang.String r1 = "intent_key_library_edit_sections"
            r2 = 0
            if (r5 == 0) goto L11
            boolean r5 = r5.getBoolean(r1, r2)
            r4.f43783e = r5
            goto L25
        L11:
            android.os.Bundle r5 = r4.getArguments()
            boolean r5 = r5.getBoolean(r1, r2)
            r4.f43783e = r5
            android.os.Bundle r5 = r4.getArguments()
            int r5 = r5.getInt(r0, r2)
            r4.f43781c = r5
        L25:
            r4.getArguments()
            android.os.Bundle r5 = r4.getArguments()
            int r5 = r5.getInt(r0, r2)
            r4.f43781c = r5
            boolean r5 = r4.isDownloadedMusicMode()
            r0 = 1
            if (r5 != 0) goto L4a
            gc.d r5 = p144gc.d.d()
            android.content.Context r1 = r4.getContext()
            r5.getClass()
            boolean r5 = p144gc.d.f(r1)
            if (r5 != 0) goto L4b
        L4a:
            r2 = r0
        L4b:
            r4.f43779a = r2
            Qb.a r5 = Qb.a.f15781a
            r5.getClass()
            boolean r5 = Qb.a.h()
            r4.f43780b = r5
            androidx.fragment.app.t r5 = r4.getActivity()
            java.lang.String r1 = "owner"
            kotlin.jvm.internal.l.g(r5, r1)
            androidx.lifecycle.f0 r1 = r5.getViewModelStore()
            androidx.lifecycle.e0$c r2 = r5.getDefaultViewModelProviderFactory()
            s3.a r5 = r5.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "factory"
            u3.d r5 = C3.C0993k.c(r2, r3, r1, r2, r5)
            java.lang.Class<com.apple.android.music.library.model.LibraryViewModel> r1 = com.apple.android.music.library.model.LibraryViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            if (r2 == 0) goto L9a
            java.lang.String r3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r3.concat(r2)
            androidx.lifecycle.b0 r5 = r5.a(r2, r1)
            com.apple.android.music.library.model.LibraryViewModel r5 = (com.apple.android.music.library.model.LibraryViewModel) r5
            r4.f43784f = r5
            androidx.fragment.app.G r4 = r4.getChildFragmentManager()
            jc.a r5 = new jc.a
            r5.<init>()
            r4.Y(r5, r0)
            return
        L9a:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Local and anonymous classes can not be ViewModels"
            r4.<init>(r5)
            throw r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            super.onCreateView(r5, r6, r7)
            boolean r7 = r4.f43779a
            if (r7 == 0) goto Ld
            java.lang.String r7 = "downloaded_music"
            r4.pushPlayActivityFeatureName(r7)
            goto L12
        Ld:
            java.lang.String r7 = "library"
            r4.setPlayActivityFeatureName(r7)
        L12:
            androidx.databinding.ViewDataBinding r7 = r4.f43782d
            r0 = 0
            if (r7 != 0) goto L28
            q8.W2 r7 = androidx.databinding.g.f30585b
            r1 = 2131558462(0x7f0d003e, float:1.874224E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r5, r1, r6, r0, r7)
            r4.f43782d = r5
            android.view.View r5 = r5.f30564d
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r4.rootView = r5
        L28:
            androidx.fragment.app.G r5 = r4.getChildFragmentManager()
            java.lang.String r6 = "LibraryFragment"
            androidx.fragment.app.o r7 = r5.E(r6)
            com.apple.android.music.library.fragments.LibraryFragment r7 = (com.apple.android.music.library.fragments.LibraryFragment) r7
            if (r7 != 0) goto L3b
            com.apple.android.music.library.fragments.LibraryFragment r7 = new com.apple.android.music.library.fragments.LibraryFragment
            r7.<init>()
        L3b:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "intent_key_library_downloaded_music"
            boolean r3 = r4.isDownloadedMusicMode()
            r1.putBoolean(r2, r3)
            boolean r2 = r4.isAddMusicToPlaylistMode()
            if (r2 == 0) goto L5f
            java.lang.String r2 = "intent_key_library_add_music"
            boolean r3 = r4.isAddMusicToPlaylistMode()
            r1.putBoolean(r2, r3)
            java.lang.String r2 = "intent_key_playlist_track_count"
            int r3 = r4.f43781c
            r1.putInt(r2, r3)
        L5f:
            android.os.Bundle r2 = r4.getArguments()
            java.lang.String r3 = "intent_key_show_offline_banner"
            boolean r2 = r2.getBoolean(r3, r0)
            r1.putBoolean(r3, r2)
            android.os.Bundle r2 = r4.getArguments()
            if (r2 == 0) goto L7d
            java.lang.String r3 = "playActivityFeatureName"
            java.lang.String r2 = r2.getString(r3)
            if (r2 == 0) goto L7d
            r1.putString(r3, r2)
        L7d:
            r7.setArguments(r1)
            r7.isAdded()
            boolean r1 = r7.isAdded()
            r2 = 1
            if (r1 != 0) goto L9e
            boolean r1 = r5.Q()
            if (r1 != 0) goto L9e
            androidx.fragment.app.a r1 = new androidx.fragment.app.a
            r1.<init>(r5)
            r5 = 2131363538(0x7f0a06d2, float:1.8346888E38)
            r1.d(r5, r7, r6, r2)
            r1.h(r0)
        L9e:
            boolean r5 = r4.isAutoPlay()
            if (r5 == 0) goto La7
            r4.autoPlayContent()
        La7:
            boolean r5 = A.b.g()
            if (r5 == 0) goto Lba
            boolean r5 = r4.f43780b
            if (r5 == 0) goto Lba
            boolean r5 = p202ja.Y.g()
            if (r5 == 0) goto Lba
            r4.s1()
        Lba:
            boolean r5 = r4.f43783e
            if (r5 == 0) goto Lcd
            com.apple.android.music.library.model.LibraryState r5 = r4.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r5 == r6) goto Lcd
            boolean r5 = r4.f43780b
            if (r5 == 0) goto Lcd
            r4.setIsShowLibrarySectionEditMode(r2)
        Lcd:
            com.apple.android.music.library.model.LibraryViewModel r5 = r4.f43784f
            androidx.lifecycle.MutableLiveData r5 = r5.getLibraryStateLiveData()
            androidx.lifecycle.C r6 = r4.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryActivityFragment$1 r7 = new com.apple.android.music.library.fragments.LibraryActivityFragment$1
            r7.<init>(r4)
            r5.observe(r6, r7)
            java.lang.String r5 = "Library"
            r4.onPageContentReady(r5)
            androidx.databinding.ViewDataBinding r4 = r4.f43782d
            android.view.View r4 = r4.f30564d
            return r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            r0 = 0
            r1.f43784f = r0
            super.onDestroy()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r1 = this;
            r0 = 0
            r1.rootView = r0
            r1.f43782d = r0
            super.onDestroyView()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDetach() {
            r1 = this;
            super.onDetach()
            com.apple.android.music.library.fragments.d r0 = r1.f43785g
            if (r0 == 0) goto La
            r0.dispose()
        La:
            Hh.i r1 = r1.f43786h
            if (r1 == 0) goto L11
            Eh.b.a(r1)
        L11:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean r4) {
            r3 = this;
            super.onFragmentChange(r4)
            android.content.Context r0 = r3.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 != 0) goto L39
            androidx.fragment.app.G r0 = r3.getChildFragmentManager()
            androidx.fragment.app.Q r0 = r0.f30883c
            java.util.List r0 = r0.f()
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L39
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.o r1 = (androidx.fragment.app.ComponentCallbacksC2867o) r1
            boolean r2 = r1 instanceof com.apple.android.music.library.fragments.LibraryFragment
            if (r2 == 0) goto L1b
            com.apple.android.music.library.fragments.LibraryFragment r1 = (com.apple.android.music.library.fragments.LibraryFragment) r1
            r1.J1()
            com.apple.android.music.common.BaseActivityFragmentViewModel r0 = r1.f45375d
            com.apple.android.music.common.I0$b r1 = r1.getCallback()
            super.onFragmentChange(r0, r1, r4)
        L39:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r5) {
            r4 = this;
            android.content.Context r0 = r4.getContext()
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.BaseActivity
            r1 = 0
            if (r0 == 0) goto L14
            android.content.Context r0 = r4.getContext()
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            boolean r0 = r0.d0()
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == 0) goto L1c
            boolean r4 = super.onOptionsItemSelected(r5)
            return r4
        L1c:
            int r0 = r5.getItemId()
            r2 = 16908332(0x102002c, float:2.3877352E-38)
            r3 = 1
            if (r0 == r2) goto L42
            r1 = 2131363698(0x7f0a0772, float:1.8347212E38)
            if (r0 == r1) goto L30
            boolean r4 = super.onOptionsItemSelected(r5)
            return r4
        L30:
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
            if (r5 == 0) goto L5c
            J9.a r5 = r4.getPlaylistSession()
            if (r5 == 0) goto L5c
            r5 = 61
            r4.notifyActivityOfEvent(r5)
            return r3
        L42:
            J9.a r0 = r4.getPlaylistSession()
            if (r0 == 0) goto L5a
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L59
            J9.a r0 = r4.getPlaylistSession()
            if (r0 == 0) goto L59
            r0 = 62
            r4.notifyActivityOfEvent(r0)
        L59:
            r1 = r3
        L5a:
            if (r1 == 0) goto L5d
        L5c:
            return r3
        L5d:
            boolean r4 = super.onOptionsItemSelected(r5)
            return r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r0 = this;
            super.onResume()
            r0.s1()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            super.onSaveInstanceState(r3)
            java.lang.String r0 = "intent_key_library_downloaded_music"
            boolean r1 = r2.isDownloadedMusicMode()
            r3.putBoolean(r0, r1)
            com.apple.android.music.library.model.LibraryState r2 = r2.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r2 != r0) goto L16
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            java.lang.String r0 = "intent_key_library_edit_sections"
            r3.putBoolean(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r2 = this;
            super.onStart()
            boolean r0 = r2.f43780b
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.h()
            if (r0 == r1) goto L19
            boolean r0 = Qb.a.h()
            r2.f43780b = r0
            r2.invalidateOptionsMenu()
        L19:
            boolean r0 = r2.isDownloadedMusicMode()
            if (r0 != 0) goto L33
            gc.d r0 = p144gc.d.d()
            android.content.Context r1 = r2.getContext()
            r0.getClass()
            boolean r0 = p144gc.d.f(r1)
            if (r0 != 0) goto L31
            goto L33
        L31:
            r0 = 0
            goto L34
        L33:
            r0 = 1
        L34:
            r2.f43779a = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b r2) {
            r1 = this;
            super.onSubscriptionStatusUpdateEvent(r2)
            boolean r2 = r1.f43780b
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r2 == r0) goto L19
            boolean r2 = Qb.a.h()
            r1.f43780b = r2
            r1.s1()
        L19:
            r1.invalidateOptionsMenu()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewStateRestored(android.os.Bundle r7) {
            r6 = this;
            super.onViewStateRestored(r7)
            android.view.ViewGroup r7 = r6.rootView
            r0 = 2131363538(0x7f0a06d2, float:1.8346888E38)
            android.view.View r7 = r7.findViewById(r0)
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            int r0 = r7.getChildCount()
            r1 = 1
            if (r0 <= r1) goto L6a
            int r0 = r7.getChildCount()
            int r0 = r0 - r1
        L1a:
            if (r0 < 0) goto L6a
            android.view.View r1 = r7.getChildAt(r0)
            int r2 = r0 + (-1)
        L22:
            if (r2 < 0) goto L67
            android.view.View r3 = r7.getChildAt(r2)
            int r4 = r3.getId()
            int r5 = r1.getId()
            if (r4 != r5) goto L64
            android.content.res.Resources r4 = r6.getResources()
            int r5 = r3.getId()
            r4.getResourceName(r5)
            r4 = 2131363539(0x7f0a06d3, float:1.834689E38)
            android.view.View r4 = r3.findViewById(r4)
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            r5 = 2131363546(0x7f0a06da, float:1.8346904E38)
            android.view.View r3 = r3.findViewById(r5)
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r3 = (androidx.swiperefreshlayout.widget.SwipeRefreshLayout) r3
            if (r3 == 0) goto L59
            boolean r5 = r3.f33862c
            if (r5 == 0) goto L59
            r5 = 0
            r3.setRefreshing(r5)
        L59:
            if (r4 == 0) goto L5f
            r3 = 0
            r4.setAdapter(r3)
        L5f:
            r7.removeViewAt(r2)
            int r0 = r0 + (-1)
        L64:
            int r2 = r2 + (-1)
            goto L22
        L67:
            int r0 = r0 + (-1)
            goto L1a
        L6a:
            return
    }

    public final p225kc.a r1() {
            r5 = this;
            kc.a r0 = new kc.a
            r0.<init>()
            boolean r1 = r5.isAddMusicToPlaylistMode()
            r2 = 2132019502(0x7f14092e, float:1.967734E38)
            if (r1 == 0) goto L16
            r1 = 2132019188(0x7f1407f4, float:1.9676704E38)
            java.lang.String r1 = r5.getString(r1)
            goto L2f
        L16:
            boolean r1 = r5.isDownloadedMusicMode()
            if (r1 == 0) goto L24
            r1 = 2132018311(0x7f140487, float:1.9674925E38)
            java.lang.String r1 = r5.getString(r1)
            goto L2f
        L24:
            boolean r1 = r5.f43780b
            if (r1 == 0) goto L2d
            java.lang.String r1 = r5.getString(r2)
            goto L2f
        L2d:
            java.lang.String r1 = ""
        L2f:
            r0.f62810a = r1
            r1 = 1
            r0.f62814e = r1
            boolean r3 = r5.isDownloadedMusicMode()
            r0.f62815f = r3
            boolean r3 = r5.f43780b
            if (r3 == 0) goto L4f
            java.lang.String r2 = r5.getString(r2)
            r0.f62810a = r2
            r2 = 2132019108(0x7f1407a4, float:1.9676542E38)
            java.lang.String r2 = r5.getString(r2)
            r0.f62811b = r2
            r0.f62812c = r1
        L4f:
            boolean r2 = r5.f43780b
            r3 = 0
            if (r2 == 0) goto Laa
            boolean r2 = F9.o.t()
            if (r2 != 0) goto L5b
            goto Laa
        L5b:
            com.apple.android.music.library.model.LibraryState r2 = r5.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r2 != r4) goto L88
            android.content.Context r2 = r5.getContext()
            int r2 = com.apple.android.music.utils.f1.d(r2)
            r0.f62816g = r2
            r2 = 2132018648(0x7f1405d8, float:1.9675609E38)
            java.lang.String r2 = r5.getString(r2)
            r0.f62811b = r2
            r0.f62812c = r1
            r0.f62814e = r3
            android.content.res.Resources r1 = r5.getResources()
            r2 = 2131099777(0x7f060081, float:1.7811917E38)
            int r1 = r1.getColor(r2)
            r0.f62813d = r1
            goto Lae
        L88:
            android.content.Context r2 = r5.getContext()
            int r2 = com.apple.android.music.utils.f1.d(r2)
            r0.f62816g = r2
            r0.f62812c = r1
            r0.f62814e = r1
            android.content.res.Resources r1 = r5.getResources()
            r2 = 2131100716(0x7f06042c, float:1.7813821E38)
            int r1 = r1.getColor(r2)
            r0.f62813d = r1
            boolean r1 = p202ja.Y.f()
            r0.f62815f = r1
            goto Lae
        Laa:
            r0.f62812c = r3
            r0.f62814e = r3
        Lae:
            r5.isAddMusicToPlaylistMode()
            return r0
    }

    public final void s1() {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L15
            r0 = 1
            r1.setToolbarCollapseViewVisible(r0)
            kc.a r0 = r1.r1()
            r1.initializeToolbarCollapseViewVisible(r0)
        L15:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
            r1 = this;
            boolean r0 = r1.isDownloadedMusicMode()
            if (r0 == 0) goto L10
            android.content.Context r0 = r1.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L27
        L10:
            boolean r0 = r1.isAddMusicToPlaylistMode()
            if (r0 != 0) goto L27
            androidx.fragment.app.G r1 = r1.getChildFragmentManager()
            java.lang.String r0 = "LibraryFragment"
            androidx.fragment.app.o r1 = r1.E(r0)
            com.apple.android.music.library.fragments.LibraryFragment r1 = (com.apple.android.music.library.fragments.LibraryFragment) r1
            if (r1 == 0) goto L27
            r1.scrollToTop()
        L27:
            return
    }
}
