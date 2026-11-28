package com.apple.android.music.download.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadingFragment extends com.apple.android.music.common.BaseActivityFragment {
    private Z6.d adapter;
    private androidx.databinding.ViewDataBinding binding;
    private com.apple.android.music.collection.DialogFlowViewModel dialogFlowViewModel;
    private com.apple.android.music.download.DownloadingViewModel downloadingViewModel;
    private android.os.Handler handler;
    private androidx.recyclerview.widget.LinearLayoutManager layoutManager;
    private com.apple.android.music.common.views.Loader loader;
    private androidx.recyclerview.widget.RecyclerView recyclerView;
    private p119f8.a structureController;




    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.recyclerview.widget.p.d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.graphics.drawable.ColorDrawable f43050d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ android.graphics.drawable.Drawable f43051e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f43052f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.download.fragment.DownloadingFragment f43053g;

        public a(com.apple.android.music.download.fragment.DownloadingFragment r1, android.graphics.drawable.ColorDrawable r2, android.graphics.drawable.Drawable r3, int r4) {
                r0 = this;
                r0.f43053g = r1
                r0.f43050d = r2
                r0.f43051e = r3
                r0.f43052f = r4
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.p.d
        public final int g(androidx.recyclerview.widget.RecyclerView r1, androidx.recyclerview.widget.RecyclerView.D r2) {
                r0 = this;
                int r0 = r2.c()
                if (r0 == 0) goto L9
                r0 = 3072(0xc00, float:4.305E-42)
                return r0
            L9:
                r0 = 0
                return r0
        }

        @Override // androidx.recyclerview.widget.p.d
        public final void o(android.graphics.Canvas r11, androidx.recyclerview.widget.RecyclerView r12, androidx.recyclerview.widget.RecyclerView.D r13, float r14, float r15, int r16, boolean r17) {
                r10 = this;
                android.view.View r0 = r13.f33215a
                r1 = 1
                r2 = r16
                if (r2 != r1) goto L9b
                int r1 = r0.getBottom()
                int r3 = r0.getTop()
                int r1 = r1 - r3
                android.graphics.drawable.ColorDrawable r3 = r10.f43050d
                r4 = 0
                r5 = 0
                if (r17 == 0) goto L58
                android.content.Context r6 = r12.getContext()
                android.content.res.Resources r6 = r6.getResources()
                r7 = 2131099777(0x7f060081, float:1.7811917E38)
                int r6 = r6.getColor(r7)
                r3.setColor(r6)
                int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
                if (r6 >= 0) goto L42
                int r6 = r0.getRight()
                int r7 = (int) r14
                int r6 = r6 + r7
                int r7 = r0.getTop()
                int r8 = r0.getRight()
                int r9 = r0.getBottom()
                r3.setBounds(r6, r7, r8, r9)
                goto L5b
            L42:
                int r6 = r0.getLeft()
                int r7 = r0.getTop()
                int r8 = r0.getLeft()
                int r9 = (int) r14
                int r8 = r8 + r9
                int r9 = r0.getBottom()
                r3.setBounds(r6, r7, r8, r9)
                goto L5b
            L58:
                r3.setBounds(r5, r5, r5, r5)
            L5b:
                r3.draw(r11)
                android.graphics.drawable.Drawable r3 = r10.f43051e
                if (r17 == 0) goto L95
                int r5 = r3.getIntrinsicWidth()
                int r6 = r3.getIntrinsicWidth()
                int r7 = r0.getTop()
                r8 = 2
                int r1 = G3.f.a(r1, r6, r8, r7)
                int r6 = r6 + r1
                int r4 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
                int r7 = r10.f43052f
                if (r4 >= 0) goto L86
                int r4 = r0.getRight()
                int r4 = r4 - r7
                int r4 = r4 - r5
                int r0 = r0.getRight()
                int r0 = r0 - r7
                goto L91
            L86:
                int r4 = r0.getLeft()
                int r4 = r4 + r7
                int r0 = r0.getLeft()
                int r0 = r0 + r7
                int r0 = r0 + r5
            L91:
                r3.setBounds(r4, r1, r0, r6)
                goto L98
            L95:
                r3.setBounds(r5, r5, r5, r5)
            L98:
                r3.draw(r11)
            L9b:
                super.o(r11, r12, r13, r14, r15, r16, r17)
                return
        }

        @Override // androidx.recyclerview.widget.p.d
        public final boolean q(androidx.recyclerview.widget.RecyclerView r1, androidx.recyclerview.widget.RecyclerView.D r2, androidx.recyclerview.widget.RecyclerView.D r3) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // androidx.recyclerview.widget.p.d
        public final void t(androidx.recyclerview.widget.RecyclerView.D r3, int r4) {
                r2 = this;
                int r4 = r3.c()
                if (r4 <= 0) goto L11
                com.apple.android.music.download.fragment.DownloadingFragment r2 = r2.f43053g
                com.apple.android.music.download.DownloadingViewModel r2 = com.apple.android.music.download.fragment.DownloadingFragment.s1(r2)
                long r0 = r3.f33219e
                r2.onSwiped(r4, r0)
            L11:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends Z6.d {
        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final long e(int r1) {
                r0 = this;
                Z6.f r0 = r0.f28203d
                if (r0 == 0) goto Lf
                com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r1)
                if (r0 == 0) goto Lf
                long r0 = r0.getPersistentId()
                return r0
            Lf:
                r0 = -1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends p338q8.W2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.download.fragment.DownloadingFragment.d f43054b;

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final com.apple.android.music.common.R0 f(android.content.Context r1, Z6.f r2) {
                r0 = this;
                com.apple.android.music.download.fragment.DownloadingFragment$d r0 = r0.f43054b
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends com.apple.android.music.common.r {

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final com.apple.android.music.common.w0 f43055T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.download.fragment.DownloadingFragment f43056U;

        public d(com.apple.android.music.download.fragment.DownloadingFragment r2, com.apple.android.music.common.w0 r3) {
                r1 = this;
                r1.f43056U = r2
                android.content.Context r2 = r2.getContext()
                r0 = 0
                r1.<init>(r2, r0)
                r1.f43055T = r3
                return
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final boolean s(int r1, android.view.View r2, com.apple.android.music.model.CollectionItemView r3) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void z(int r1, android.view.View r2, com.apple.android.music.model.CollectionItemView r3) {
                r0 = this;
                com.apple.android.music.common.w0 r2 = r0.f43055T
                int r1 = r2.f(r1)
                r2 = 2
                if (r1 == r2) goto La
                goto L32
            La:
                boolean r1 = com.apple.android.music.download.controller.a.m()
                if (r1 != 0) goto L1b
                boolean r1 = com.apple.android.music.download.controller.a.l()
                if (r1 != 0) goto L17
                goto L1b
            L17:
                com.apple.android.music.download.controller.a.p()
                goto L1e
            L1b:
                com.apple.android.music.download.controller.a.r()
            L1e:
                com.apple.android.music.download.fragment.DownloadingFragment r0 = r0.f43056U
                Z6.d r1 = com.apple.android.music.download.fragment.DownloadingFragment.r1(r0)
                int r1 = r1.d()
                if (r1 <= 0) goto L32
                Z6.d r0 = com.apple.android.music.download.fragment.DownloadingFragment.r1(r0)
                r1 = 0
                r0.h(r1)
            L32:
                return
        }
    }

    public DownloadingFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    private void backToApp() {
            r3 = this;
            android.os.Handler r0 = r3.handler
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            t8.d r0 = com.apple.android.music.download.controller.a.f()
            if (r0 == 0) goto L28
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DF:Finish:"
            r0.<init>(r1)
            t8.d r1 = com.apple.android.music.download.controller.a.f()
            java.lang.String r1 = r1.name()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            java.lang.String r2 = "DF"
            p080dc.c.d(r2, r0, r1)
        L28:
            r3.finish()
            return
    }

    private void loadDownloadingData() {
            r5 = this;
            com.apple.android.music.download.f r0 = new com.apple.android.music.download.f
            r0.<init>()
            r1 = 0
            r0.f43049c = r1
            com.apple.android.music.download.fragment.DownloadingFragment$b r2 = new com.apple.android.music.download.fragment.DownloadingFragment$b
            android.content.Context r3 = r5.getContext()
            r2.<init>(r3, r1, r0, r1)
            r5.adapter = r2
            r3 = 1
            r2.u(r3)
            androidx.recyclerview.widget.RecyclerView r2 = r5.recyclerView
            Z6.d r3 = r5.adapter
            r2.setAdapter(r3)
            f8.a r2 = new f8.a
            Z6.d r3 = r5.adapter
            androidx.recyclerview.widget.RecyclerView r4 = r5.recyclerView
            androidx.recyclerview.widget.RecyclerView$n r4 = r4.getLayoutManager()
            r2.<init>(r3, r4, r1)
            r5.structureController = r2
            com.apple.android.music.download.DownloadingViewModel r1 = r5.downloadingViewModel
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.showLoader
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()
            com.apple.android.music.download.fragment.DownloadingFragment$3 r3 = new com.apple.android.music.download.fragment.DownloadingFragment$3
            r3.<init>(r5)
            r1.observe(r2, r3)
            com.apple.android.music.download.DownloadingViewModel r1 = r5.downloadingViewModel
            com.apple.android.music.viewmodel.DisposableEventObservable<java.lang.Boolean> r1 = r1.goBack
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()
            com.apple.android.music.download.fragment.DownloadingFragment$4 r3 = new com.apple.android.music.download.fragment.DownloadingFragment$4
            r3.<init>(r5)
            r1.observe(r2, r3)
            com.apple.android.music.download.DownloadingViewModel r1 = r5.downloadingViewModel
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.w0> r1 = r1.dataSourceMutableLiveData
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()
            com.apple.android.music.download.fragment.DownloadingFragment$5 r3 = new com.apple.android.music.download.fragment.DownloadingFragment$5
            r3.<init>(r5, r0)
            r1.observe(r2, r3)
            com.apple.android.music.download.DownloadingViewModel r5 = r5.downloadingViewModel
            r5.loadDownloadingData()
            return
    }

    public static /* bridge */ /* synthetic */ Z6.d r1(com.apple.android.music.download.fragment.DownloadingFragment r0) {
            Z6.d r0 = r0.adapter
            return r0
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.download.DownloadingViewModel s1(com.apple.android.music.download.fragment.DownloadingFragment r0) {
            com.apple.android.music.download.DownloadingViewModel r0 = r0.downloadingViewModel
            return r0
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.common.views.Loader t1(com.apple.android.music.download.fragment.DownloadingFragment r0) {
            com.apple.android.music.common.views.Loader r0 = r0.loader
            return r0
    }

    public static /* bridge */ /* synthetic */ p119f8.a u1(com.apple.android.music.download.fragment.DownloadingFragment r0) {
            f8.a r0 = r0.structureController
            return r0
    }

    public static /* bridge */ /* synthetic */ void v1(com.apple.android.music.download.fragment.DownloadingFragment r0) {
            r0.backToApp()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public int getOptionsMenuLayout() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public boolean onBackPressed() {
            r2 = this;
            android.os.Handler r0 = r2.handler
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            boolean r2 = super.onBackPressed()
            return r2
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
            r0 = this;
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration r3) {
            r2 = this;
            super.onConfigurationChanged(r3)
            androidx.databinding.ViewDataBinding r3 = r2.binding
            if (r3 == 0) goto L24
            r3.x()
            androidx.recyclerview.widget.RecyclerView r3 = r2.recyclerView
            androidx.recyclerview.widget.RecyclerView$n r3 = r3.getLayoutManager()
            androidx.recyclerview.widget.RecyclerView r0 = r2.recyclerView
            r1 = 0
            r0.setLayoutManager(r1)
            androidx.recyclerview.widget.RecyclerView r0 = r2.recyclerView
            androidx.recyclerview.widget.RecyclerView$t r0 = r0.getRecycledViewPool()
            r0.a()
            androidx.recyclerview.widget.RecyclerView r2 = r2.recyclerView
            r2.setLayoutManager(r3)
        L24:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            android.os.Handler r6 = new android.os.Handler
            r6.<init>()
            r5.handler = r6
            androidx.lifecycle.f0 r6 = r5.getViewModelStore()
            androidx.lifecycle.e0$c r0 = r5.getDefaultViewModelProviderFactory()
            s3.a r1 = r5.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r6, r2)
            java.lang.String r2 = "factory"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r3 = "defaultCreationExtras"
            u3.d r6 = B3.b.b(r1, r3, r6, r0, r1)
            java.lang.Class<com.apple.android.music.download.DownloadingViewModel> r0 = com.apple.android.music.download.DownloadingViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            java.lang.String r3 = "Local and anonymous classes can not be ViewModels"
            if (r1 == 0) goto L7a
            java.lang.String r4 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r4.concat(r1)
            androidx.lifecycle.b0 r6 = r6.a(r1, r0)
            com.apple.android.music.download.DownloadingViewModel r6 = (com.apple.android.music.download.DownloadingViewModel) r6
            r5.downloadingViewModel = r6
            androidx.fragment.app.t r6 = r5.requireActivity()
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r6, r0)
            androidx.lifecycle.f0 r0 = r6.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r6.getDefaultViewModelProviderFactory()
            s3.a r6 = r6.getDefaultViewModelCreationExtras()
            u3.d r6 = C3.C0993k.c(r1, r2, r0, r1, r6)
            java.lang.Class<com.apple.android.music.collection.DialogFlowViewModel> r0 = com.apple.android.music.collection.DialogFlowViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L74
            java.lang.String r1 = r4.concat(r1)
            androidx.lifecycle.b0 r6 = r6.a(r1, r0)
            com.apple.android.music.collection.DialogFlowViewModel r6 = (com.apple.android.music.collection.DialogFlowViewModel) r6
            r5.dialogFlowViewModel = r6
            return
        L74:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r3)
            throw r5
        L7a:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r3)
            throw r5
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
            r3 = this;
            super.onCreateView(r4, r5, r6)
            q8.W2 r6 = androidx.databinding.g.f30585b
            r0 = 2131558973(0x7f0d023d, float:1.8743277E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r4, r0, r5, r1, r6)
            r3.binding = r4
            android.view.View r4 = r4.f30564d
            r5 = 2131362586(0x7f0a031a, float:1.8344957E38)
            android.view.View r5 = r4.findViewById(r5)
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            r3.recyclerView = r5
            androidx.recyclerview.widget.LinearLayoutManager r5 = new androidx.recyclerview.widget.LinearLayoutManager
            r3.getContext()
            r6 = 1
            r5.<init>(r6)
            r3.layoutManager = r5
            androidx.recyclerview.widget.RecyclerView r6 = r3.recyclerView
            r6.setLayoutManager(r5)
            android.graphics.drawable.ColorDrawable r5 = new android.graphics.drawable.ColorDrawable
            r5.<init>()
            android.content.Context r6 = r3.requireContext()
            r0 = 2131231515(0x7f08031b, float:1.8079113E38)
            android.graphics.drawable.Drawable r6 = r6.getDrawable(r0)
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r0 = r0.getDimension(r1)
            int r0 = (int) r0
            androidx.recyclerview.widget.p r1 = new androidx.recyclerview.widget.p
            com.apple.android.music.download.fragment.DownloadingFragment$a r2 = new com.apple.android.music.download.fragment.DownloadingFragment$a
            r2.<init>(r3, r5, r6, r0)
            r1.<init>(r2)
            androidx.recyclerview.widget.RecyclerView r5 = r3.recyclerView
            r1.i(r5)
            r5 = 2131362827(0x7f0a040b, float:1.8345446E38)
            android.view.View r5 = r4.findViewById(r5)
            com.apple.android.music.common.views.Loader r5 = (com.apple.android.music.common.views.Loader) r5
            r3.loader = r5
            r3.loadDownloadingData()
            return r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            android.os.Handler r0 = r2.handler
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L1a
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            if (r0 == 0) goto L1a
            com.apple.android.music.collection.DialogFlowViewModel r2 = r2.dialogFlowViewModel
            r2.notifyPromptMessage(r1)
        L1a:
            return
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onDownloadEventData(p398t8.b r1, java.lang.Object r2) {
            r0 = this;
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public boolean onOptionsItemSelected(android.view.MenuItem r6) {
            r5 = this;
            int r6 = r6.getItemId()
            r0 = 2131363698(0x7f0a0772, float:1.8347212E38)
            r1 = 1
            if (r6 != r0) goto L5c
            androidx.fragment.app.t r5 = r5.getActivity()
            com.apple.android.music.download.controller.a r6 = com.apple.android.music.download.controller.a.f43025a
            if (r5 != 0) goto L13
            goto L5c
        L13:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            android.content.res.Resources r0 = r5.getResources()
            if (r0 == 0) goto L5c
            com.apple.android.music.commerce.fragments.b$d r2 = new com.apple.android.music.commerce.fragments.b$d
            r3 = 2132017814(0x7f140296, float:1.9673917E38)
            java.lang.String r3 = r0.getString(r3)
            com.apple.android.music.commerce.fragments.X r4 = new com.apple.android.music.commerce.fragments.X
            r4.<init>(r1)
            r2.<init>(r3, r4)
            r6.add(r2)
            com.apple.android.music.commerce.fragments.b$d r2 = new com.apple.android.music.commerce.fragments.b$d
            r3 = 2132017816(0x7f140298, float:1.9673921E38)
            java.lang.String r3 = r0.getString(r3)
            r4 = 0
            r2.<init>(r3, r4)
            r6.add(r2)
            boolean r2 = r5 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r2 == 0) goto L49
            r4 = r5
            com.apple.android.music.common.activity.BaseActivity r4 = (com.apple.android.music.common.activity.BaseActivity) r4
        L49:
            if (r4 == 0) goto L5c
            r5 = 2132018287(0x7f14046f, float:1.9674876E38)
            java.lang.String r5 = r0.getString(r5)
            r2 = 2132018286(0x7f14046e, float:1.9674874E38)
            java.lang.String r0 = r0.getString(r2)
            r4.n0(r5, r6, r0)
        L5c:
            return r1
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStart() {
            r0 = this;
            super.onStart()
            com.apple.android.music.download.DownloadingViewModel r0 = r0.downloadingViewModel
            r0.tryRegisterDownloadListener()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            super.onViewCreated(r3, r4)
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L49
            boolean r3 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r3)
            if (r3 == 0) goto L49
            com.apple.android.music.collection.DialogFlowViewModel r3 = r2.dialogFlowViewModel
            r4 = 2132018313(0x7f140489, float:1.967493E38)
            java.lang.String r4 = r2.getString(r4)
            r3.notifyPromptMessage(r4)
            androidx.fragment.app.o r3 = r2.getParentFragment()
            boolean r4 = r3 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            if (r4 == 0) goto L49
            com.apple.android.music.collection.fragment.DialogHostFragment r3 = (com.apple.android.music.collection.fragment.DialogHostFragment) r3
            com.apple.android.music.collection.DialogHostViewModel r4 = r3.d1()
            android.content.Context r0 = r2.requireContext()
            r1 = 2131231963(0x7f0804db, float:1.8080022E38)
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            r4.notifyNegativeOptionDrawable(r0)
            com.apple.android.music.collection.DialogHostViewModel r3 = r3.d1()
            android.content.Context r2 = r2.requireContext()
            r4 = 2131231991(0x7f0804f7, float:1.8080079E38)
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r4)
            r3.notifyPositiveOptionDrawable(r2)
        L49:
            return
    }
}
