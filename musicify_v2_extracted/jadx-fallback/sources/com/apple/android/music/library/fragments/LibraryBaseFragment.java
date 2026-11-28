package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LibraryBaseFragment extends com.apple.android.music.medialibrary.BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f43787Q = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public android.widget.FrameLayout f43788H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.view.View f43789L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.library.LibraryBaseViewModel f43790M;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.databinding.ViewDataBinding f43791x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f43792y;












    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43793a = null;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState[] r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.library.fragments.LibraryBaseFragment.a.f43793a = r0
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.VALIDATING     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.library.fragments.LibraryBaseFragment.a.f43793a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.library.fragments.LibraryBaseFragment.a.f43793a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.library.fragments.LibraryBaseFragment.a.f43793a     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryBaseFragment f43794a;

        public b(com.apple.android.music.library.fragments.LibraryBaseFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f43794a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                boolean r1 = A.b.g()
                if (r1 == 0) goto L1a
                Qb.a r1 = Qb.a.f15781a
                r1.getClass()
                boolean r1 = Qb.a.j()
                if (r1 == 0) goto L1a
                int r1 = com.apple.android.music.library.fragments.LibraryBaseFragment.f43787Q
                com.apple.android.music.library.fragments.LibraryBaseFragment r0 = r0.f43794a
                com.apple.android.music.library.LibraryBaseViewModel r0 = r0.f43790M
                r0.recoverLibraryFromStateError()
            L1a:
                return
        }
    }

    public LibraryBaseFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    public void A1(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L4
            r2 = 0
            goto L6
        L4:
            r2 = 8
        L6:
            com.apple.android.music.common.views.Loader r1 = r1.f43792y
            if (r1 == 0) goto L13
            int r0 = r1.getVisibility()
            if (r0 == r2) goto L13
            r1.setVisibility(r2)
        L13:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            androidx.lifecycle.f0 r6 = r5.getViewModelStore()
            androidx.lifecycle.e0$c r0 = r5.getDefaultViewModelProviderFactory()
            s3.a r1 = r5.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r6, r2)
            java.lang.String r2 = "factory"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r3 = "defaultCreationExtras"
            u3.d r6 = B3.b.b(r1, r3, r6, r0, r1)
            java.lang.Class r0 = r5.w1()
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            java.lang.String r3 = "Local and anonymous classes can not be ViewModels"
            if (r1 == 0) goto L7c
            java.lang.String r4 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r4.concat(r1)
            androidx.lifecycle.b0 r6 = r6.a(r1, r0)
            com.apple.android.music.library.LibraryBaseViewModel r6 = (com.apple.android.music.library.LibraryBaseViewModel) r6
            r5.f43790M = r6
            androidx.fragment.app.t r6 = r5.getActivity()
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r6, r0)
            androidx.lifecycle.f0 r0 = r6.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r6.getDefaultViewModelProviderFactory()
            s3.a r6 = r6.getDefaultViewModelCreationExtras()
            u3.d r6 = C3.C0993k.c(r1, r2, r0, r1, r6)
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r0 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L76
            java.lang.String r1 = r4.concat(r1)
            androidx.lifecycle.b0 r6 = r6.a(r1, r0)
            com.apple.android.music.common.ActivityViewModel r6 = (com.apple.android.music.common.ActivityViewModel) r6
            com.apple.android.music.library.LibraryBaseViewModel r0 = r5.f43790M
            com.apple.android.music.common.ActivityViewModel r1 = r5.f45372a
            com.apple.android.music.common.BaseActivityFragmentViewModel r5 = r5.f45373b
            r0.init(r6, r1, r5)
            return
        L76:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r3)
            throw r5
        L7c:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r3)
            throw r5
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
            r3 = this;
            super.onCreateView(r4, r5, r6)
            int r6 = r3.x1()
            q8.W2 r0 = androidx.databinding.g.f30585b
            r1 = 0
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r4, r6, r5, r1, r0)
            r3.f43791x = r5
            android.view.View r5 = r5.f30564d
            r6 = 2131364099(0x7f0a0903, float:1.8348025E38)
            android.view.View r6 = r5.findViewById(r6)
            com.apple.android.music.common.views.Loader r6 = (com.apple.android.music.common.views.Loader) r6
            r3.f43792y = r6
            r6 = 2131362814(0x7f0a03fe, float:1.834542E38)
            android.view.View r6 = r5.findViewById(r6)
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r3.f43788H = r6
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r3.rootView = r5
            com.apple.android.music.common.views.Loader r5 = r3.f43792y
            java.text.DateFormat r6 = p338q8.G0.f69971a
            android.content.Context r6 = r5.getContext()
            boolean r6 = com.apple.android.music.utils.f1.j(r6)
            if (r6 == 0) goto L45
            android.util.DisplayMetrics r6 = com.apple.android.music.utils.f1.g()
            int r6 = r6.widthPixels
            int r6 = r6 / 2
            r5.setLoaderSize(r6)
        L45:
            r3.y1()
            r5 = 2131559416(0x7f0d03f8, float:1.8744175E38)
            r6 = 0
            android.view.View r4 = r4.inflate(r5, r6)
            r3.f43789L = r4
            android.widget.FrameLayout r4 = r3.f43788H
            r4.setVisibility(r1)
            android.widget.FrameLayout r4 = r3.f43788H
            r4.removeAllViews()
            android.widget.FrameLayout r4 = r3.f43788H
            android.view.View r5 = r3.f43789L
            r4.addView(r5)
            android.view.View r4 = r3.f43789L
            r5 = 1
            r4.setClickable(r5)
            android.view.View r4 = r3.f43789L
            r5 = 2131362675(0x7f0a0373, float:1.8345137E38)
            android.view.View r4 = r4.findViewById(r5)
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            android.view.View r5 = r3.f43789L
            r6 = 2131362673(0x7f0a0371, float:1.8345133E38)
            android.view.View r5 = r5.findViewById(r6)
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            android.view.View r6 = r3.f43789L
            r0 = 2131362672(0x7f0a0370, float:1.8345131E38)
            android.view.View r6 = r6.findViewById(r0)
            com.apple.android.music.common.views.CustomTextButton r6 = (com.apple.android.music.common.views.CustomTextButton) r6
            com.apple.android.music.library.LibraryBaseViewModel r0 = r3.f43790M
            androidx.lifecycle.MutableLiveData r0 = r0.getLibraryProgressLoaderVisibileLiveData()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryBaseFragment$1 r2 = new com.apple.android.music.library.fragments.LibraryBaseFragment$1
            r2.<init>(r3)
            r0.observe(r1, r2)
            com.apple.android.music.library.LibraryBaseViewModel r0 = r3.f43790M
            androidx.lifecycle.MutableLiveData r0 = r0.getLibraryProgressLoaderisIndeterminateLiveData()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryBaseFragment$2 r2 = new com.apple.android.music.library.fragments.LibraryBaseFragment$2
            r2.<init>(r3)
            r0.observe(r1, r2)
            com.apple.android.music.library.LibraryBaseViewModel r0 = r3.f43790M
            androidx.lifecycle.MutableLiveData r0 = r0.getLibraryProgressLiveData()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryBaseFragment$3 r2 = new com.apple.android.music.library.fragments.LibraryBaseFragment$3
            r2.<init>(r3)
            r0.observe(r1, r2)
            com.apple.android.music.library.LibraryBaseViewModel r0 = r3.f43790M
            androidx.lifecycle.MutableLiveData r0 = r0.getLibraryProgressTextLiveData()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryBaseFragment$4 r2 = new com.apple.android.music.library.fragments.LibraryBaseFragment$4
            r2.<init>(r3)
            r0.observe(r1, r2)
            com.apple.android.music.library.LibraryBaseViewModel r0 = r3.f43790M
            androidx.lifecycle.MutableLiveData r0 = r0.getShowErrorLiveData()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryBaseFragment$5 r2 = new com.apple.android.music.library.fragments.LibraryBaseFragment$5
            r2.<init>(r3)
            r0.observe(r1, r2)
            com.apple.android.music.library.LibraryBaseViewModel r0 = r3.f43790M
            androidx.lifecycle.MutableLiveData r0 = r0.getErrorTitleTextLiveData()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryBaseFragment$6 r2 = new com.apple.android.music.library.fragments.LibraryBaseFragment$6
            r2.<init>(r3, r4)
            r0.observe(r1, r2)
            com.apple.android.music.library.LibraryBaseViewModel r4 = r3.f43790M
            androidx.lifecycle.MutableLiveData r4 = r4.getErrorDescriptionTextLiveData()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryBaseFragment$7 r1 = new com.apple.android.music.library.fragments.LibraryBaseFragment$7
            r1.<init>(r3, r5)
            r4.observe(r0, r1)
            com.apple.android.music.library.LibraryBaseViewModel r4 = r3.f43790M
            androidx.lifecycle.MutableLiveData r4 = r4.getButtonVisibleLiveData()
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryBaseFragment$8 r0 = new com.apple.android.music.library.fragments.LibraryBaseFragment$8
            r0.<init>(r3, r6)
            r4.observe(r5, r0)
            com.apple.android.music.library.LibraryBaseViewModel r4 = r3.f43790M
            androidx.lifecycle.MutableLiveData r4 = r4.getButtonTextLiveData()
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryBaseFragment$9 r0 = new com.apple.android.music.library.fragments.LibraryBaseFragment$9
            r0.<init>(r3, r6)
            r4.observe(r5, r0)
            com.apple.android.music.library.LibraryBaseViewModel r4 = r3.f43790M
            androidx.lifecycle.MutableLiveData r4 = r4.getMediaLibraryInitializeTypeLiveData()
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryBaseFragment$10 r0 = new com.apple.android.music.library.fragments.LibraryBaseFragment$10
            r0.<init>(r3, r6)
            r4.observe(r5, r0)
            com.apple.android.music.library.LibraryBaseViewModel r4 = r3.f43790M
            com.apple.android.music.viewmodel.SingleLiveEventObservable r4 = r4.getUpdateToolBarView()
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryBaseFragment$11 r6 = new com.apple.android.music.library.fragments.LibraryBaseFragment$11
            r6.<init>(r3)
            r4.observe(r5, r6)
            android.view.ViewGroup r3 = r3.rootView
            return r3
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            r0 = 0
            r1.f43790M = r0
            super.onDestroy()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r2 = this;
            android.widget.FrameLayout r0 = r2.f43788H
            if (r0 == 0) goto L15
            android.view.View r0 = r2.f43789L
            if (r0 == 0) goto L15
            boolean r0 = r0.isAttachedToWindow()
            if (r0 == 0) goto L15
            android.widget.FrameLayout r0 = r2.f43788H
            android.view.View r1 = r2.f43789L
            r0.removeView(r1)
        L15:
            r0 = 0
            r2.f43788H = r0
            r2.f43792y = r0
            r2.f43789L = r0
            r2.rootView = r0
            r2.f43791x = r0
            super.onDestroyView()
            return
    }

    public void onEventMainThread(com.apple.android.music.events.ConnectedToNetworkEvent r1) {
            r0 = this;
            com.apple.android.music.library.LibraryBaseViewModel r0 = r0.f43790M
            r0.onEventMainThread(r1)
            return
    }

    public void onEventMainThread(com.apple.android.music.library.fragments.LibraryFragment.ReinitializeLibraryUpdateEvent r1) {
            r0 = this;
            com.apple.android.music.library.LibraryBaseViewModel r0 = r0.f43790M
            r0.recoverLibraryFromStateError()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStart() {
            r2 = this;
            super.onStart()
            lh.b r0 = p248lh.b.b()
            r1 = 0
            r0.j(r1, r2, r1)
            com.apple.android.music.library.LibraryBaseViewModel r2 = r2.f43790M
            r2.onStart()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
            r1 = this;
            super.onStop()
            lh.b r0 = p248lh.b.b()
            r0.l(r1)
            com.apple.android.music.library.LibraryBaseViewModel r1 = r1.f43790M
            r1.onStop()
            return
    }

    public java.lang.Class<? extends com.apple.android.music.library.LibraryBaseViewModel> w1() {
            r0 = this;
            java.lang.Class<com.apple.android.music.library.LibraryBaseViewModelIMPL> r0 = com.apple.android.music.library.LibraryBaseViewModelIMPL.class
            return r0
    }

    public int x1() {
            r0 = this;
            r0 = 2131559417(0x7f0d03f9, float:1.8744177E38)
            return r0
    }

    public void y1() {
            r0 = this;
            com.apple.android.music.library.LibraryBaseViewModel r0 = r0.f43790M
            if (r0 == 0) goto L7
            r0.hideProgressBars()
        L7:
            return
    }

    public final void z1() {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L44
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r0.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IDLE
            if (r1 != r2) goto Lf
            goto L44
        Lf:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r1 != r2) goto L3e
            boolean r1 = r0.E()
            if (r1 != 0) goto L3e
            com.apple.android.medialibrary.results.SVMediaError r0 = r0.f37782k
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r0.code()
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceSagaAddComputerError
            if (r1 != r2) goto L29
            com.apple.android.music.library.LibraryBaseViewModel r3 = r3.f43790M
            r3.showErrorView(r2)
            return
        L29:
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r0.code()
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.DeviceOutOfMemory
            if (r0 != r1) goto L37
            com.apple.android.music.library.LibraryBaseViewModel r3 = r3.f43790M
            r3.showErrorView(r1)
            return
        L37:
            r0 = 0
            com.apple.android.music.library.LibraryBaseViewModel r3 = r3.f43790M
            r3.showErrorView(r0)
            return
        L3e:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r0.f37779h
            java.util.Objects.toString(r3)
            return
        L44:
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceSessionNotInitialized
            com.apple.android.music.library.LibraryBaseViewModel r3 = r3.f43790M
            r3.showErrorView(r0)
            return
    }
}
