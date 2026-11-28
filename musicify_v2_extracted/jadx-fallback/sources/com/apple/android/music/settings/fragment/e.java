package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@java.lang.Deprecated
public class e extends com.apple.android.music.common.BaseActivityFragment implements o.b.a {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f49175Q = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.apple.android.music.common.activity.ManageDownloadedContentViewModel f49176H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.apple.android.music.settings.viewmodel.ManageDownloadedContentSessionViewModel f49177L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Hh.f f49178M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f49180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f49181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.library.model.LibraryQueryHelper f49182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f49183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ja.a f49184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ka.c f49185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f49186h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p289o.b f49187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f49188k;
    public android.os.HandlerThread l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.os.Handler f49189x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.util.ArrayList<java.lang.Integer> f49190y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.fragment.e f49191a;

        public a(com.apple.android.music.settings.fragment.e r1) {
                r0 = this;
                r0.<init>()
                r0.f49191a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                com.apple.android.music.settings.fragment.e r0 = r0.f49191a
                r0.r1()
                androidx.fragment.app.t r1 = r0.getActivity()
                r1.invalidateOptionsMenu()
                Ja.a r1 = r0.f49184f
                com.apple.android.music.common.activity.ManageDownloadedContentViewModel r0 = r0.f49176H
                boolean r0 = r0.isEditMode()
                r1.B(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.fragment.e f49192a;

        public b(com.apple.android.music.settings.fragment.e r1) {
                r0 = this;
                r0.<init>()
                r0.f49192a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                com.apple.android.music.settings.fragment.e r0 = r0.f49192a
                Ja.a r0 = r0.f49184f
                r0.g()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends com.apple.android.music.common.r {

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.fragment.e f49193T;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f49194a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings.fragment.e.c f49195b;

            public a(com.apple.android.music.settings.fragment.e.c r1, int r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f49195b = r1
                    r0.f49194a = r2
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r1 = this;
                    com.apple.android.music.settings.fragment.e$c r0 = r1.f49195b
                    com.apple.android.music.settings.fragment.e r0 = r0.f49193T
                    Ja.a r0 = r0.f49184f
                    int r1 = r1.f49194a
                    r0.h(r1)
                    return
            }
        }

        public c(com.apple.android.music.settings.fragment.e r1, android.content.Context r2) {
                r0 = this;
                r0.f49193T = r1
                r1 = 0
                r0.<init>(r2, r1)
                return
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void e(android.widget.CompoundButton r3, boolean r4, com.apple.android.music.model.CollectionItemView r5, int r6) {
                r2 = this;
                com.apple.android.music.settings.fragment.e r2 = r2.f49193T
                com.apple.android.music.common.activity.ManageDownloadedContentViewModel r3 = r2.f49176H
                boolean r3 = r3.isEditMode()
                if (r3 == 0) goto L104
                int r3 = r2.f49179a
                r0 = 1
                r1 = 0
                if (r3 != 0) goto L8c
                int r3 = r5.getContentType()
                if (r3 != 0) goto L8c
                if (r6 != r0) goto L8c
                if (r4 == 0) goto L6e
                com.apple.android.music.common.activity.ManageDownloadedContentViewModel r3 = r2.f49176H
                boolean r3 = r3.isSelectAll()
                if (r3 != 0) goto L6e
            L22:
                Ka.c r3 = r2.f49185g
                int r3 = r3.getItemCount()
                if (r1 >= r3) goto L38
                Ja.a r3 = r2.f49184f
                java.util.HashSet<java.lang.Integer> r3 = r3.f9296s
                java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
                r3.add(r4)
                int r1 = r1 + 1
                goto L22
            L38:
                com.apple.android.music.common.activity.ManageDownloadedContentViewModel r3 = r2.f49176H
                r3.setSelectAll(r0)
                com.apple.android.music.common.activity.ManageDownloadedContentViewModel r3 = r2.f49176H
                int r4 = r2.t1()
                r3.setSelectedItemCount(r4)
                o.b r3 = r2.f49187j
                if (r3 != 0) goto L5a
                androidx.fragment.app.t r3 = r2.getActivity()
                com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
                k.f r3 = r3.O()
                o.b r3 = r3.s(r2)
                r2.f49187j = r3
            L5a:
                com.apple.android.music.common.activity.ManageDownloadedContentViewModel r3 = r2.f49176H
                int r3 = r3.getSelectedItemCount()
                r2.w1(r3)
                androidx.recyclerview.widget.RecyclerView r3 = r2.f49183e
                Re.r4 r4 = new Re.r4
                r4.<init>(r2)
                r3.post(r4)
                return
            L6e:
                if (r4 != 0) goto L104
                com.apple.android.music.common.activity.ManageDownloadedContentViewModel r3 = r2.f49176H
                boolean r3 = r3.isSelectAll()
                if (r3 == 0) goto L104
                com.apple.android.music.common.activity.ManageDownloadedContentViewModel r3 = r2.f49176H
                r3.setSelectAll(r1)
                o.b r3 = r2.f49187j
                if (r3 == 0) goto L84
                r3.c()
            L84:
                Ja.a r2 = r2.f49184f
                java.util.HashSet<java.lang.Integer> r2 = r2.f9296s
                r2.clear()
                return
            L8c:
                if (r4 == 0) goto Lb6
                Ja.a r3 = r2.f49184f
                java.util.HashSet<java.lang.Integer> r3 = r3.f9296s
                java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
                boolean r3 = r3.contains(r4)
                if (r3 != 0) goto L104
                Ja.a r3 = r2.f49184f
                java.util.HashSet<java.lang.Integer> r3 = r3.f9296s
                java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
                r3.add(r4)
                com.apple.android.music.common.activity.ManageDownloadedContentViewModel r3 = r2.f49176H
                int r3 = r3.getSelectedItemCount()
                int r4 = r2.s1(r6)
                int r4 = r4 + r3
                r2.w1(r4)
                return
            Lb6:
                Ja.a r3 = r2.f49184f
                java.util.HashSet<java.lang.Integer> r3 = r3.f9296s
                java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
                boolean r3 = r3.contains(r4)
                if (r3 == 0) goto L104
                Ja.a r3 = r2.f49184f
                java.util.HashSet<java.lang.Integer> r3 = r3.f9296s
                java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
                r3.remove(r4)
                com.apple.android.music.common.activity.ManageDownloadedContentViewModel r3 = r2.f49176H
                int r3 = r3.getSelectedItemCount()
                int r4 = r2.s1(r6)
                int r3 = r3 - r4
                r2.w1(r3)
                com.apple.android.music.common.activity.ManageDownloadedContentViewModel r3 = r2.f49176H
                r3.setSelectAll(r1)
                int r3 = r2.f49179a
                if (r3 != 0) goto L104
                Ja.a r3 = r2.f49184f
                java.util.HashSet<java.lang.Integer> r3 = r3.f9296s
                java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                boolean r3 = r3.contains(r4)
                if (r3 == 0) goto L104
                Ja.a r3 = r2.f49184f
                java.util.HashSet<java.lang.Integer> r3 = r3.f9296s
                java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                r3.remove(r4)
                Ja.a r2 = r2.f49184f
                r2.h(r0)
            L104:
                return
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void z(int r5, android.view.View r6, com.apple.android.music.model.CollectionItemView r7) {
                r4 = this;
                int r6 = r7.getContentType()
                r0 = 17
                if (r6 != r0) goto La
                goto L8d
            La:
                com.apple.android.music.settings.fragment.e r6 = r4.f49193T
                com.apple.android.music.common.activity.ManageDownloadedContentViewModel r0 = r6.f49176H
                boolean r0 = r0.isEditMode()
                r1 = 1
                if (r0 != 0) goto L8e
                int r5 = r7.getContentType()
                if (r5 == r1) goto L8d
                int r5 = r7.getContentType()
                r0 = 27
                if (r5 == r0) goto L8d
                int r5 = r7.getContentType()
                r0 = 30
                if (r5 == r0) goto L8d
                int r5 = r7.getContentType()
                r0 = 2
                if (r5 == r0) goto L8d
                int r5 = r7.getContentType()
                r0 = 31
                if (r5 == r0) goto L8d
                int r5 = r7.getContentType()
                if (r5 == 0) goto L8d
                android.content.Intent r5 = new android.content.Intent
                com.apple.android.music.common.activity.BaseActivity r4 = r4.K()
                java.lang.Class<com.apple.android.music.settings.activity.ManageDownloadedContentActivity> r0 = com.apple.android.music.settings.activity.ManageDownloadedContentActivity.class
                r5.<init>(r4, r0)
                long r2 = r6.f49180b
                java.lang.String r4 = "parent_pid"
                r5.putExtra(r4, r2)
                java.lang.String r4 = "intent_key_content_type"
                int r0 = r7.getContentType()
                r5.putExtra(r4, r0)
                java.lang.String r4 = "medialibrary_pid"
                long r2 = r7.getPersistentId()
                r5.putExtra(r4, r2)
                java.lang.String r4 = "titleOfPage"
                java.lang.String r7 = r7.getTitle()
                r5.putExtra(r4, r7)
                java.lang.String r4 = "startEnterTransition"
                r7 = 2130771980(0x7f01000c, float:1.7147065E38)
                r5.putExtra(r4, r7)
                java.lang.String r4 = "startExitTransition"
                r7 = 2130771982(0x7f01000e, float:1.714707E38)
                r5.putExtra(r4, r7)
                java.lang.String r4 = "finishEnterTransition"
                r5.putExtra(r4, r7)
                java.lang.String r4 = "finishExitTransition"
                r7 = 2130771981(0x7f01000d, float:1.7147068E38)
                r5.putExtra(r4, r7)
                r6.startActivityForResult(r5, r1)
            L8d:
                return
            L8e:
                Ja.a r0 = r6.f49184f
                java.util.HashSet<java.lang.Integer> r0 = r0.f9296s
                java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
                boolean r0 = r0.contains(r2)
                r0 = r0 ^ r1
                r1 = 0
                r4.e(r1, r0, r7, r5)
                androidx.recyclerview.widget.RecyclerView r6 = r6.f49183e
                com.apple.android.music.settings.fragment.e$c$a r7 = new com.apple.android.music.settings.fragment.e$c$a
                r7.<init>(r4, r5)
                r6.post(r7)
                return
        }
    }

    public e() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f49179a = r0
            r0 = 0
            r2.f49180b = r0
            r0 = 0
            r2.f49178M = r0
            return
    }

    @Override // o.b.a
    public final boolean G(p289o.b r1, androidx.appcompat.view.menu.f r2) {
            r0 = this;
            android.view.MenuInflater r0 = r1.f()
            r1 = 2131689480(0x7f0f0008, float:1.9007977E38)
            r0.inflate(r1, r2)
            r0 = 1
            return r0
    }

    @Override // o.b.a
    public final void M(p289o.b r2) {
            r1 = this;
            r2 = 0
            r1.f49187j = r2
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r2 = r1.f49176H
            r0 = 0
            r2.setSelectedItemCount(r0)
            Ja.a r2 = r1.f49184f
            java.util.HashSet<java.lang.Integer> r2 = r2.f9296s
            r2.clear()
            androidx.recyclerview.widget.RecyclerView r2 = r1.f49183e
            com.apple.android.music.settings.fragment.e$b r0 = new com.apple.android.music.settings.fragment.e$b
            r0.<init>(r1)
            r2.post(r0)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final com.apple.android.music.common.views.Loader getLoader() {
            r0 = this;
            com.apple.android.music.common.views.Loader r0 = r0.f49186h
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r0 = r0.f49176H
            boolean r0 = r0.isEditMode()
            if (r0 == 0) goto Lc
            r0 = 2131689495(0x7f0f0017, float:1.9008007E38)
            return r0
        Lc:
            r0 = 2131689487(0x7f0f000f, float:1.900799E38)
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityResult(int r4, int r5, android.content.Intent r6) {
            r3 = this;
            r0 = 1
            if (r4 != r0) goto L26
            r0 = -1
            if (r5 != r0) goto L26
            java.lang.String r0 = "result"
            r1 = 0
            boolean r0 = r6.getBooleanExtra(r0, r1)
            r3.f49188k = r0
            if (r0 == 0) goto L26
            Ka.c r0 = r3.f49185g
            r0.release()
            Ka.c r0 = new Ka.c
            android.content.Context r1 = r3.getContext()
            int r2 = r3.f49179a
            r0.<init>(r1, r2)
            r3.f49185g = r0
            r3.v1()
        L26:
            super.onActivityResult(r4, r5, r6)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
            r5 = this;
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r0 = r5.f49176H
            boolean r0 = r0.isEditMode()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L27
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r0 = r5.f49176H
            r0.setEditMode(r2)
            Ja.a r0 = r5.f49184f
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r2 = r5.f49176H
            boolean r2 = r2.isEditMode()
            r0.B(r2)
            Ja.a r0 = r5.f49184f
            r0.g()
            androidx.fragment.app.t r5 = r5.getActivity()
            r5.invalidateOptionsMenu()
            return r1
        L27:
            com.apple.android.music.common.views.Loader r0 = r5.f49186h
            boolean r0 = r0.isShown()
            if (r0 == 0) goto L30
            return r1
        L30:
            int r0 = r5.f49179a
            if (r0 == 0) goto L41
            boolean r0 = r5.f49188k
            if (r0 == 0) goto L41
            com.apple.android.music.settings.viewmodel.ManageDownloadedContentSessionViewModel r0 = r5.f49177L
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r5 = r5.f49176H
            long r3 = r5.parentContentId
            r0.addItemNeedRequery(r3)
        L41:
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            r6 = 1
            r5.setHasOptionsMenu(r6)
            androidx.lifecycle.f0 r6 = r5.getViewModelStore()
            androidx.lifecycle.e0$c r0 = r5.getDefaultViewModelProviderFactory()
            s3.a r1 = r5.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r6, r2)
            java.lang.String r2 = "factory"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r3 = "defaultCreationExtras"
            u3.d r6 = B3.b.b(r1, r3, r6, r0, r1)
            java.lang.Class<com.apple.android.music.common.activity.ManageDownloadedContentViewModel> r0 = com.apple.android.music.common.activity.ManageDownloadedContentViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            java.lang.String r3 = "Local and anonymous classes can not be ViewModels"
            if (r1 == 0) goto L7c
            java.lang.String r4 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r4.concat(r1)
            androidx.lifecycle.b0 r6 = r6.a(r1, r0)
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r6 = (com.apple.android.music.common.activity.ManageDownloadedContentViewModel) r6
            r5.f49176H = r6
            androidx.fragment.app.t r6 = r5.getActivity()
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r6, r0)
            androidx.lifecycle.f0 r0 = r6.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r6.getDefaultViewModelProviderFactory()
            s3.a r6 = r6.getDefaultViewModelCreationExtras()
            u3.d r6 = C3.C0993k.c(r1, r2, r0, r1, r6)
            java.lang.Class<com.apple.android.music.settings.viewmodel.ManageDownloadedContentSessionViewModel> r0 = com.apple.android.music.settings.viewmodel.ManageDownloadedContentSessionViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L76
            java.lang.String r1 = r4.concat(r1)
            androidx.lifecycle.b0 r6 = r6.a(r1, r0)
            com.apple.android.music.settings.viewmodel.ManageDownloadedContentSessionViewModel r6 = (com.apple.android.music.settings.viewmodel.ManageDownloadedContentSessionViewModel) r6
            r5.f49177L = r6
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r5 = r5.f49176H
            r6.tryStartSession(r5)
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

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreateOptionsMenu(android.view.Menu r2, android.view.MenuInflater r3) {
            r1 = this;
            androidx.fragment.app.t r0 = r1.getActivity()
            boolean r0 = r0 instanceof com.apple.android.music.settings.activity.ManageDownloadedContentActivity
            if (r0 == 0) goto Lb
            super.onCreateOptionsMenu(r2, r3)
        Lb:
            r3 = 2131363694(0x7f0a076e, float:1.8347204E38)
            android.view.MenuItem r2 = r2.findItem(r3)
            if (r2 == 0) goto L26
            android.view.View r3 = r2.getActionView()
            if (r3 == 0) goto L26
            android.view.View r2 = r2.getActionView()
            com.apple.android.music.settings.fragment.e$a r3 = new com.apple.android.music.settings.fragment.e$a
            r3.<init>(r1)
            r2.setOnClickListener(r3)
        L26:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r11, android.view.ViewGroup r12, android.os.Bundle r13) {
            r10 = this;
            super.onCreateView(r11, r12, r13)
            r0 = 2131558986(0x7f0d024a, float:1.8743303E38)
            r1 = 0
            android.view.View r11 = r11.inflate(r0, r12, r1)
            r12 = 2131362482(0x7f0a02b2, float:1.8344746E38)
            android.view.View r12 = r11.findViewById(r12)
            androidx.recyclerview.widget.RecyclerView r12 = (androidx.recyclerview.widget.RecyclerView) r12
            r10.f49183e = r12
            androidx.recyclerview.widget.LinearLayoutManager r12 = new androidx.recyclerview.widget.LinearLayoutManager
            r10.getContext()
            r0 = 1
            r12.<init>(r0)
            r12.v1(r0)
            androidx.recyclerview.widget.RecyclerView r2 = r10.f49183e
            r2.setLayoutManager(r12)
            java.lang.String r12 = "titleOfPage"
            java.lang.String r2 = "intent_key_content_type"
            r3 = 0
            java.lang.String r5 = "medialibrary_pid"
            java.lang.String r6 = "parent_pid"
            if (r13 != 0) goto L54
            android.os.Bundle r13 = r10.getArguments()
            if (r13 == 0) goto L76
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r7 = r10.f49176H
            long r8 = r13.getLong(r6)
            r7.parentContentId = r8
            long r3 = r13.getLong(r5, r3)
            r10.f49180b = r3
            int r2 = r13.getInt(r2, r1)
            r10.f49179a = r2
            java.lang.String r12 = r13.getString(r12)
            r10.f49181c = r12
            goto L76
        L54:
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r7 = r10.f49176H
            long r8 = r13.getLong(r6)
            r7.parentContentId = r8
            long r3 = r13.getLong(r5, r3)
            r10.f49180b = r3
            int r2 = r13.getInt(r2, r1)
            r10.f49179a = r2
            java.lang.String r12 = r13.getString(r12)
            r10.f49181c = r12
            java.lang.String r12 = "CHECKED_POSITIONS"
            java.util.ArrayList r12 = r13.getIntegerArrayList(r12)
            r10.f49190y = r12
        L76:
            boolean r12 = F9.o.t()
            if (r12 != 0) goto L80
            r10.finish()
            return r11
        L80:
            r12 = 2131362827(0x7f0a040b, float:1.8345446E38)
            android.view.View r12 = r11.findViewById(r12)
            com.apple.android.music.common.views.Loader r12 = (com.apple.android.music.common.views.Loader) r12
            r10.f49186h = r12
            r12.setBackgroundColor(r1)
            com.apple.android.music.library.model.LibraryQueryHelper r12 = new com.apple.android.music.library.model.LibraryQueryHelper
            r12.<init>(r0, r1)
            r10.f49182d = r12
            Ka.c r12 = new Ka.c
            android.content.Context r13 = r10.getContext()
            int r0 = r10.f49179a
            r12.<init>(r13, r0)
            r10.f49185g = r12
            android.os.HandlerThread r12 = new android.os.HandlerThread
            java.lang.String r13 = "deleteLocalFiles"
            r12.<init>(r13)
            r10.l = r12
            r12.start()
            android.os.Handler r12 = new android.os.Handler
            android.os.HandlerThread r13 = r10.l
            android.os.Looper r13 = r13.getLooper()
            r12.<init>(r13)
            r10.f49189x = r12
            r10.v1()
            return r11
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            super.onDestroy()
            Hh.f r0 = r1.f49178M
            if (r0 == 0) goto L15
            boolean r0 = r0.e()
            if (r0 != 0) goto L15
            Hh.f r0 = r1.f49178M
            r0.getClass()
            Eh.b.a(r0)
        L15:
            Ka.c r0 = r1.f49185g
            if (r0 == 0) goto L1c
            r0.release()
        L1c:
            android.os.HandlerThread r0 = r1.l
            if (r0 == 0) goto L23
            r0.quit()
        L23:
            com.apple.android.music.settings.viewmodel.ManageDownloadedContentSessionViewModel r0 = r1.f49177L
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r1 = r1.f49176H
            r0.tryEndSession(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean r3) {
            r2 = this;
            super.onHiddenChanged(r3)
            if (r3 != 0) goto L2d
            com.apple.android.music.settings.viewmodel.ManageDownloadedContentSessionViewModel r3 = r2.f49177L
            long r0 = r2.f49180b
            boolean r3 = r3.itemNeedRequery(r0)
            r2.f49188k = r3
            if (r3 == 0) goto L2d
            com.apple.android.music.settings.viewmodel.ManageDownloadedContentSessionViewModel r3 = r2.f49177L
            long r0 = r2.f49180b
            r3.removeItemNeedRequery(r0)
            Ka.c r3 = r2.f49185g
            r3.release()
            Ka.c r3 = new Ka.c
            android.content.Context r0 = r2.getContext()
            int r1 = r2.f49179a
            r3.<init>(r0, r1)
            r2.f49185g = r3
            r2.v1()
        L2d:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r5) {
            r4 = this;
            int r0 = r5.getItemId()
            r1 = 2131363694(0x7f0a076e, float:1.8347204E38)
            if (r0 != r1) goto Ld
            r4.r1()
            goto L4d
        Ld:
            int r0 = r5.getItemId()
            r1 = 2131363700(0x7f0a0774, float:1.8347216E38)
            if (r0 != r1) goto L4d
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r0 = r4.f49176H
            r1 = 0
            r0.setEditMode(r1)
            androidx.fragment.app.t r0 = r4.getActivity()
            boolean r0 = r0 instanceof com.apple.android.music.settings.activity.ManageDownloadedContentActivity
            if (r0 == 0) goto L3c
            androidx.fragment.app.t r0 = r4.getActivity()
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            k.a r0 = r0.P()
            android.content.res.Resources r2 = r4.getResources()
            r3 = 2132019064(0x7f140778, float:1.9676452E38)
            java.lang.String r2 = r2.getString(r3)
            r0.r(r2)
        L3c:
            o.b r0 = r4.f49187j
            if (r0 == 0) goto L4d
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r0 = r4.f49176H
            r0.setSelectAll(r1)
            o.b r0 = r4.f49187j
            r0.c()
            r0 = 0
            r4.f49187j = r0
        L4d:
            androidx.fragment.app.t r0 = r4.getActivity()
            r0.invalidateOptionsMenu()
            Ja.a r0 = r4.f49184f
            if (r0 == 0) goto L61
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r1 = r4.f49176H
            boolean r1 = r1.isEditMode()
            r0.B(r1)
        L61:
            boolean r4 = super.onOptionsItemSelected(r5)
            return r4
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(android.view.Menu r1) {
            r0 = this;
            super.onPrepareOptionsMenu(r1)
            r0 = 2131363694(0x7f0a076e, float:1.8347204E38)
            android.view.MenuItem r0 = r1.findItem(r0)
            if (r0 == 0) goto L1f
            android.view.View r1 = r0.getActionView()
            if (r1 == 0) goto L1f
            android.view.View r1 = r0.getActionView()
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            java.lang.CharSequence r0 = r0.getTitle()
            r1.setText(r0)
        L1f:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r4) {
            r3 = this;
            super.onSaveInstanceState(r4)
            java.lang.String r0 = "medialibrary_pid"
            long r1 = r3.f49180b
            r4.putLong(r0, r1)
            java.lang.String r0 = "intent_key_content_type"
            int r1 = r3.f49179a
            r4.putInt(r0, r1)
            java.lang.String r0 = "titleOfPage"
            java.lang.String r1 = r3.f49181c
            r4.putString(r0, r1)
            Ja.a r0 = r3.f49184f
            if (r0 == 0) goto L2e
            java.util.HashSet<java.lang.Integer> r0 = r0.f9296s
            if (r0 == 0) goto L2e
            java.util.ArrayList r0 = new java.util.ArrayList
            Ja.a r1 = r3.f49184f
            java.util.HashSet<java.lang.Integer> r1 = r1.f9296s
            r0.<init>(r1)
            java.lang.String r1 = "CHECKED_POSITIONS"
            r4.putIntegerArrayList(r1, r0)
        L2e:
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r3 = r3.f49176H
            long r0 = r3.parentContentId
            java.lang.String r3 = "parent_pid"
            r4.putLong(r3, r0)
            return
    }

    public final void r1() {
            r2 = this;
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r0 = r2.f49176H
            r1 = 1
            r0.setEditMode(r1)
            androidx.fragment.app.t r0 = r2.getActivity()
            boolean r0 = r0 instanceof com.apple.android.music.settings.activity.ManageDownloadedContentActivity
            if (r0 == 0) goto L26
            androidx.fragment.app.t r0 = r2.getActivity()
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            k.a r0 = r0.P()
            android.content.res.Resources r2 = r2.getResources()
            r1 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r2 = r2.getString(r1)
            r0.r(r2)
        L26:
            return
    }

    public final int s1(int r3) {
            r2 = this;
            Ka.c r2 = r2.f49185g
            com.apple.android.music.model.CollectionItemView r2 = r2.getItemAtIndex(r3)
            int r3 = r2.getContentType()
            if (r3 == 0) goto L49
            int r3 = r2.getContentType()
            r0 = 17
            if (r3 == r0) goto L49
            int r3 = r2.getContentType()
            r0 = 1
            if (r3 == r0) goto L48
            int r3 = r2.getContentType()
            r1 = 2
            if (r3 == r1) goto L48
            int r3 = r2.getContentType()
            r1 = 30
            if (r3 == r1) goto L48
            int r3 = r2.getContentType()
            r1 = 27
            if (r3 != r1) goto L33
            goto L48
        L33:
            int r3 = r2.getContentType()
            r0 = 6
            if (r3 != r0) goto L41
            com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
            int r2 = r2.getItemCount()
            return r2
        L41:
            com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
            int r2 = r2.getDownloadedItemCount()
            return r2
        L48:
            return r0
        L49:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean shouldNotify() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final int t1() {
            r4 = this;
            r0 = 0
            r1 = r0
        L2:
            Ka.c r2 = r4.f49185g
            int r2 = r2.getItemCount()
            if (r0 >= r2) goto L21
            Ja.a r2 = r4.f49184f
            java.util.HashSet<java.lang.Integer> r2 = r2.f9296s
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L1e
            int r2 = r4.s1(r0)
            int r2 = r2 + r1
            r1 = r2
        L1e:
            int r0 = r0 + 1
            goto L2
        L21:
            return r1
    }

    public final void u1() {
            r10 = this;
            Ka.c r0 = r10.f49185g
            F.a<java.lang.Integer, com.apple.android.music.common.w0> r1 = r0.f10748f
            int r2 = r0.f10747e
            r3 = 2
            r4 = 4
            r5 = 6
            r6 = 5
            r7 = 3
            r8 = 1
            if (r2 == r7) goto L34
            if (r2 == r6) goto L34
            if (r2 == r5) goto L23
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L1b8
            int r1 = r1.f3590c
            if (r1 != r4) goto L1b8
            boolean r0 = r0.r()
            if (r0 == 0) goto L1b8
            goto L44
        L23:
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L1b8
            int r1 = r1.f3590c
            if (r1 != r3) goto L1b8
            boolean r0 = r0.r()
            if (r0 == 0) goto L1b8
            goto L44
        L34:
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L1b8
            int r1 = r1.f3590c
            if (r1 != r8) goto L1b8
            boolean r0 = r0.r()
            if (r0 == 0) goto L1b8
        L44:
            r0 = 0
            r10.showLoader(r0)
            Ka.c r1 = r10.f49185g
            r1.getClass()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r4)
            F.a<java.lang.Integer, com.apple.android.music.common.w0> r4 = r1.f10748f
            int r9 = r1.f10747e
            if (r9 == 0) goto L88
            if (r9 == r7) goto L7a
            if (r9 == r6) goto L7a
            if (r9 == r5) goto L5f
            goto Lc0
        L5f:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            java.lang.Object r5 = r4.get(r5)
            com.apple.android.music.common.w0 r5 = (com.apple.android.music.common.w0) r5
            r2.add(r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r4.get(r3)
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            r2.add(r3)
            goto Lc0
        L7a:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            java.lang.Object r3 = r4.get(r3)
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            r2.add(r3)
            goto Lc0
        L88:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.Object r3 = r4.get(r3)
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            r2.add(r3)
            r3 = 27
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r4.get(r3)
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            r2.add(r3)
            r3 = 30
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r4.get(r3)
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            r2.add(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            java.lang.Object r3 = r4.get(r3)
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            r2.add(r3)
        Lc0:
            r1.f41620c = r2
            Ka.c r1 = r10.f49185g
            int r1 = r1.getItemCount()
            if (r1 != 0) goto L143
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r1 = r10.f49176H
            r1.setEditMode(r0)
            long r1 = r10.f49180b
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L10d
            int r1 = r10.f49179a
            if (r1 == 0) goto Ldc
            goto L10d
        Ldc:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r8)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r2 = r10.getString(r2)
            com.apple.android.music.settings.fragment.j r3 = new com.apple.android.music.settings.fragment.j
            r3.<init>(r10)
            r1.<init>(r2, r3)
            r0.add(r1)
            androidx.fragment.app.t r1 = r10.getActivity()
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            r2 = 2132018326(0x7f140496, float:1.9674955E38)
            java.lang.String r2 = r10.getString(r2)
            r3 = 2132018325(0x7f140495, float:1.9674953E38)
            java.lang.String r3 = r10.getString(r3)
            r1.n0(r2, r0, r3)
            goto L143
        L10d:
            androidx.fragment.app.t r1 = r10.getActivity()
            if (r1 != 0) goto L115
            goto L1b8
        L115:
            androidx.fragment.app.H r2 = r1.M()
            boolean r2 = r2.Q()
            if (r2 == 0) goto L121
            goto L1b8
        L121:
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            int r3 = r10.f49179a
            if (r3 == 0) goto L138
            boolean r3 = r10.f49188k
            if (r3 == 0) goto L138
            java.lang.String r0 = "result"
            r2.putExtra(r0, r8)
            r0 = -1
            r1.setResult(r0, r2)
            goto L13b
        L138:
            r1.setResult(r0, r2)
        L13b:
            androidx.fragment.app.t r10 = r10.getActivity()
            r10.onBackPressed()
            return
        L143:
            Ja.a r0 = r10.f49184f
            if (r0 != 0) goto L1a3
            Ra.a r0 = new Ra.a
            r0.<init>()
            Ja.a r1 = new Ja.a
            android.content.Context r2 = r10.getContext()
            Ka.c r3 = r10.f49185g
            r4 = 0
            r1.<init>(r2, r3, r0, r4)
            java.util.HashSet r0 = new java.util.HashSet
            r2 = 10
            r0.<init>(r2)
            r1.f9296s = r0
            q8.W2 r0 = new q8.W2
            r0.<init>()
            r1.f9297t = r0
            r10.f49184f = r1
            com.apple.android.music.settings.fragment.e$c r0 = new com.apple.android.music.settings.fragment.e$c
            android.content.Context r1 = r10.getContext()
            r0.<init>(r10, r1)
            Ja.a r1 = r10.f49184f
            r1.z(r0)
            androidx.recyclerview.widget.RecyclerView r0 = r10.f49183e
            Ja.a r1 = r10.f49184f
            r0.setAdapter(r1)
            Ja.a r0 = r10.f49184f
            Ka.c r1 = r10.f49185g
            r0.A(r1)
            java.util.ArrayList<java.lang.Integer> r0 = r10.f49190y
            if (r0 == 0) goto L1ad
            Ja.a r1 = r10.f49184f
            java.util.HashSet<java.lang.Integer> r1 = r1.f9296s
            r1.addAll(r0)
            java.util.ArrayList<java.lang.Integer> r0 = r10.f49190y
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1a0
            int r0 = r10.t1()
            r10.w1(r0)
        L1a0:
            r10.f49190y = r4
            goto L1ad
        L1a3:
            Ka.c r1 = r10.f49185g
            r0.A(r1)
            Ja.a r0 = r10.f49184f
            r0.g()
        L1ad:
            Ja.a r0 = r10.f49184f
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r10 = r10.f49176H
            boolean r10 = r10.isEditMode()
            r0.B(r10)
        L1b8:
            return
    }

    public final void v1() {
            r4 = this;
            long r0 = r4.f49180b
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L7d
            int r2 = r4.f49179a
            if (r2 != 0) goto Ld
            goto L7d
        Ld:
            r3 = 6
            if (r2 != r3) goto L54
            com.apple.android.music.library.model.LibraryQueryHelper r2 = r4.f49182d
            zh.m r0 = r2.getArtistAlbums(r0)
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            J4.o3 r1 = new J4.o3
            r2 = 4
            r1.<init>(r4, r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            r0.j(r1, r2)
            long r0 = r4.f49180b
            com.apple.android.music.library.model.LibraryQueryHelper r2 = r4.f49182d
            r3 = 0
            zh.m r0 = r2.getMusicVideosForArtist(r0, r3)
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            D9.o r1 = new D9.o
            r2 = 5
            r1.<init>(r4, r2)
            com.apple.android.music.common.D0 r4 = new com.apple.android.music.common.D0
            r4.<init>()
            com.apple.android.music.common.D0$a r4 = r4.a()
            r0.j(r1, r4)
            return
        L54:
            r3 = 3
            if (r2 == r3) goto L5c
            r3 = 5
            if (r2 != r3) goto L5b
            goto L5c
        L5b:
            return
        L5c:
            com.apple.android.music.library.model.LibraryQueryHelper r2 = r4.f49182d
            zh.m r0 = r2.getDownloadedSongsForAlbum(r0)
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            J4.G0 r1 = new J4.G0
            r2 = 5
            r1.<init>(r4, r2)
            com.apple.android.music.common.D0 r4 = new com.apple.android.music.common.D0
            r4.<init>()
            com.apple.android.music.common.D0$a r4 = r4.a()
            r0.j(r1, r4)
            return
        L7d:
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r4.f49182d
            zh.m r0 = r0.getAllDownloadedEpisodes()
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            I3.W r1 = new I3.W
            r2 = 5
            r1.<init>(r4, r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            r0.j(r1, r2)
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r4.f49182d
            zh.m r0 = r0.getAllDownloadedMovies()
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            Fd.b r1 = new Fd.b
            r2 = 7
            r1.<init>(r4, r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            r0.j(r1, r2)
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r4.f49182d
            zh.m r0 = r0.getAllDownloadedSongsFileSize()
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            J4.F0 r1 = new J4.F0
            r1.<init>(r4)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.f r0 = r0.j(r1, r2)
            r4.f49178M = r0
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r4.f49182d
            zh.m r0 = r0.getAllDownloadedArtists()
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            J4.H0 r1 = new J4.H0
            r1.<init>(r4)
            com.apple.android.music.common.D0 r4 = new com.apple.android.music.common.D0
            r4.<init>()
            com.apple.android.music.common.D0$a r4 = r4.a()
            r0.j(r1, r4)
            return
    }

    public final void w1(int r4) {
            r3 = this;
            o.b r0 = r3.f49187j
            if (r0 != 0) goto L14
            androidx.fragment.app.t r0 = r3.getActivity()
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            k.f r0 = r0.O()
            o.b r0 = r0.s(r3)
            r3.f49187j = r0
        L14:
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r0 = r3.f49176H
            r0.setSelectedItemCount(r4)
            if (r4 != 0) goto L27
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r4 = r3.f49176H
            r0 = 0
            r4.setSelectAll(r0)
            o.b r3 = r3.f49187j
            r3.c()
            return
        L27:
            r0 = 1
            if (r4 != r0) goto L36
            android.content.res.Resources r4 = r3.getResources()
            r0 = 2132019201(0x7f140801, float:1.967673E38)
            java.lang.String r4 = r4.getString(r0)
            goto L58
        L36:
            r0 = 2
            if (r4 != r0) goto L45
            android.content.res.Resources r4 = r3.getResources()
            r0 = 2132019202(0x7f140802, float:1.9676732E38)
            java.lang.String r4 = r4.getString(r0)
            goto L58
        L45:
            android.content.res.Resources r0 = r3.getResources()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2131886115(0x7f120023, float:1.94068E38)
            java.lang.String r4 = r0.getQuantityString(r2, r4, r1)
        L58:
            o.b r3 = r3.f49187j
            r3.o(r4)
            return
    }

    @Override // o.b.a
    public final boolean x(p289o.b r1, androidx.appcompat.view.menu.f r2) {
            r0 = this;
            r0 = 2131363696(0x7f0a0770, float:1.8347208E38)
            android.view.MenuItem r0 = r2.findItem(r0)
            r1 = 1
            r0.setEnabled(r1)
            return r1
    }

    @Override // o.b.a
    public final boolean z0(p289o.b r7, android.view.MenuItem r8) {
            r6 = this;
            int r8 = r8.getItemId()
            r0 = 2131363696(0x7f0a0770, float:1.8347208E38)
            r1 = 0
            if (r8 != r0) goto Le9
            r8 = 1
            r6.f49188k = r8
            Ja.a r0 = r6.f49184f
            java.util.HashSet<java.lang.Integer> r0 = r0.f9296s
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r2 = r6.f49176H
            boolean r2 = r2.isSelectAll()
            r6.showLoader(r8)
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 != 0) goto L25
            r6.showLoader(r1)
            goto Le5
        L25:
            if (r2 == 0) goto L44
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            zh.m r0 = r3.W()
            com.apple.android.music.settings.fragment.g r1 = new com.apple.android.music.settings.fragment.g
            r1.<init>(r6)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            r6.bindToUIAndSubscribeSingle(r0, r1, r2)
            Re.p4 r0 = new Re.p4
            r0.<init>(r6)
            goto L96
        L44:
            java.lang.Object[] r1 = r0.toArray()
            java.util.ArrayList r2 = new java.util.ArrayList
            int r1 = r1.length
            r2.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L52:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L7a
            Ka.c r1 = r6.f49185g
            java.lang.Object r4 = r0.next()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            com.apple.android.music.model.CollectionItemView r1 = r1.getItemAtIndex(r4)
            int r4 = r1.getContentType()
            if (r4 == 0) goto L52
            int r4 = r1.getContentType()
            r5 = 17
            if (r4 == r5) goto L52
            r2.add(r1)
            goto L52
        L7a:
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            zh.m r0 = r3.X(r2)
            com.apple.android.music.settings.fragment.h r1 = new com.apple.android.music.settings.fragment.h
            r1.<init>(r6)
            com.apple.android.music.common.D0 r3 = new com.apple.android.music.common.D0
            r3.<init>()
            com.apple.android.music.common.D0$a r3 = r3.a()
            r6.bindToUIAndSubscribeSingle(r0, r1, r3)
            com.apple.android.music.settings.fragment.i r0 = new com.apple.android.music.settings.fragment.i
            r0.<init>(r6, r2)
        L96:
            android.os.Handler r1 = r6.f49189x
            r1.post(r0)
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r0 = r6.f49176H
            int r0 = r0.getSelectedItemCount()
            if (r0 != r8) goto Lab
            r0 = 2132019795(0x7f140a53, float:1.9677935E38)
            java.lang.String r6 = r6.getString(r0)
            goto Ld9
        Lab:
            r1 = 2
            if (r0 != r1) goto Lb6
            r0 = 2132019800(0x7f140a58, float:1.9677945E38)
            java.lang.String r6 = r6.getString(r0)
            goto Ld9
        Lb6:
            android.content.Context r0 = r6.getContext()
            android.content.res.Resources r0 = r0.getResources()
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r1 = r6.f49176H
            int r1 = r1.getSelectedItemCount()
            com.apple.android.music.common.activity.ManageDownloadedContentViewModel r6 = r6.f49176H
            int r6 = r6.getSelectedItemCount()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r2 = 2131886127(0x7f12002f, float:1.9406824E38)
            java.lang.String r6 = r0.getQuantityString(r2, r1, r6)
        Ld9:
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r1 = new com.apple.android.music.events.SnackBarEvent
            r1.<init>(r6)
            r0.f(r1)
        Le5:
            r7.c()
            return r8
        Le9:
            return r1
    }
}
