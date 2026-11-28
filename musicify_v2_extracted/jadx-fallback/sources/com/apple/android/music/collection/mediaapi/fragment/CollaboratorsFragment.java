package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollaboratorsFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f38698c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView f38699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38700b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p338q8.N4 f38701a;

        public a(p338q8.N4 r1) {
                r0 = this;
                r0.<init>()
                r0.f38701a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L2d
            L18:
                com.apple.android.music.collection.mediaapi.fragment.y r4 = new com.apple.android.music.collection.mediaapi.fragment.y
                q8.N4 r2 = r2.f38701a
                r4.<init>(r2)
                r2 = 1454422770(0x56b0baf2, float:9.7158485E13)
                r0 = 1
                H0.h r2 = H0.i.c(r2, r0, r4, r3)
                r4 = 48
                r1 = 0
                p036bc.e.b(r1, r2, r3, r4, r0)
            L2d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment f38702a;

        public b(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment r1) {
                r0 = this;
                r0.f38702a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment r0 = r0.f38702a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment.b f38703a;

        public c(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment.b r1) {
                r0 = this;
                r0.f38703a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$b r0 = r0.f38703a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38704a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f38704a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f38704a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38705a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f38705a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f38705a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment f38706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38707b;

        public f(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f38706a = r1
                r0.f38707b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f38707b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment r2 = r2.f38706a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public CollaboratorsFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$b r0 = new com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$b
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$c r2 = new com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$c
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel> r2 = com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$d r2 = new com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$d
            r2.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$e r3 = new com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$e
            r3.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$f r4 = new com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$f
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f38700b = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r5, r0)
            super.onCreateView(r5, r6, r7)
            q8.W2 r7 = androidx.databinding.g.f30585b
            r0 = 2131558985(0x7f0d0249, float:1.8743301E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r5, r0, r6, r1, r7)
            r6 = r5
            q8.N4 r6 = (p338q8.N4) r6
            androidx.compose.ui.platform.ComposeView r7 = r6.f70626a0
            p1.i1$c r0 = p1.i1.c.f67935a
            r7.setViewCompositionStrategy(r0)
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$a r0 = new com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$a
            r0.<init>(r6)
            H0.h r6 = new H0.h
            r2 = 1411074756(0x541b4ac4, float:2.6678972E12)
            r3 = 1
            r6.<init>(r2, r0, r3)
            r7.setContent(r6)
            java.lang.String r6 = "apply(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            q8.N4 r5 = (p338q8.N4) r5
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r6 = r4.r1()
            android.os.Bundle r7 = r4.getArguments()
            r6.parseArguments(r7)
            android.view.View r6 = r5.f30564d
            boolean r7 = r6 instanceof android.view.ViewGroup
            if (r7 == 0) goto L48
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            goto L49
        L48:
            r6 = 0
        L49:
            r4.rootView = r6
            android.widget.ImageView r6 = r5.f70624Y
            r7 = 8
            r6.setVisibility(r7)
            com.apple.android.music.common.views.AutosizeTextView r6 = r5.f70628c0
            r6.setVisibility(r7)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r5 = r5.f70630e0
            r4.f38699a = r5
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r6 = new com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController
            android.content.Context r7 = r4.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r4.r1()
            r6.<init>(r7, r0)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r7 = r4.f38699a
            if (r7 == 0) goto L74
            r7.setController(r6)
        L74:
            java.lang.String r7 = "recyclerView"
            kotlin.jvm.internal.l.f(r5, r7)
            androidx.lifecycle.C r7 = r4.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r4.getFloatingElementsViewModel()
            androidx.lifecycle.H r0 = r0.getContainerBottomGradientOverlayColor()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r4.r1()
            com.apple.android.music.model.Playlist r2 = r2.getPlaylistCollectionItemView()
            java.lang.String r2 = r2.getTitle()
            if (r2 == 0) goto La5
            boolean r2 = Gj.A.Q(r2)
            if (r2 == 0) goto L9f
            goto La5
        L9f:
            boolean r2 = r4.isTablet()
            if (r2 == 0) goto La6
        La5:
            r1 = r3
        La6:
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(r5, r7, r0, r1)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r5 = r4.r1()
            r5.getCollaboratorsListReadOnly()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r5 = r4.r1()
            androidx.lifecycle.H r5 = r5.getCollaboratorsListLiveData()
            androidx.lifecycle.C r7 = r4.getViewLifecycleOwner()
            Aa.i r0 = new Aa.i
            r1 = 3
            r0.<init>(r6, r1, r4)
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$sam$androidx_lifecycle_Observer$0 r6 = new com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$sam$androidx_lifecycle_Observer$0
            r6.<init>(r0)
            r5.observe(r7, r6)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r5 = r4.r1()
            androidx.lifecycle.H r5 = r5.getCollabActionsLiveData()
            androidx.lifecycle.C r6 = r4.getViewLifecycleOwner()
            L0.g r7 = new L0.g
            r0 = 3
            r7.<init>(r4, r0)
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$sam$androidx_lifecycle_Observer$0
            r0.<init>(r7)
            r5.observe(r6, r0)
            android.view.ViewGroup r4 = r4.rootView
            return r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r3 = this;
            super.onDestroy()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r3.r1()
            android.os.Bundle r0 = r0.getResultBundle()
            java.util.Objects.toString(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r3.r1()
            android.os.Bundle r0 = r0.getResultBundle()
            java.lang.String r1 = "refreshcollabkey"
            if (r0 == 0) goto L2c
            androidx.fragment.app.G r0 = r3.getParentFragmentManager()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r3.r1()
            android.os.Bundle r2 = r2.getResultBundle()
            kotlin.jvm.internal.l.d(r2)
            r0.g0(r1, r2)
        L2c:
            androidx.fragment.app.G r3 = r3.getParentFragmentManager()
            java.util.Map<java.lang.String, androidx.fragment.app.G$o> r3 = r3.l
            java.lang.Object r3 = r3.remove(r1)
            androidx.fragment.app.G$o r3 = (androidx.fragment.app.G.o) r3
            if (r3 == 0) goto L41
            androidx.lifecycle.u r0 = r3.f30919a
            androidx.fragment.app.G$g r3 = r3.f30921c
            r0.d(r3)
        L41:
            r3 = 2
            androidx.fragment.app.G.M(r3)
            return
    }

    public final com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f38700b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel) r0
            return r0
    }
}
