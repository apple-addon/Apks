package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BaseActivity extends com.apple.android.music.commerce.activities.StoreBaseActivity implements p398t8.c, N8.q, com.apple.android.music.common.R0.a, p060ce.InterfaceC3211k<p060ce.AbstractC3209i>, com.apple.android.music.common.P0, com.apple.android.music.player.mediarouter.cast.CastSender {

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public static final /* synthetic */ int f41145R0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public p338q8.Ef f41146A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public android.view.MenuItem f41147B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public M9.t f41148C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public android.view.MenuItem f41149D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public android.view.Menu f41150E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public android.content.Intent f41151F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final Ah.a f41152G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public int f41153H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public com.apple.android.music.common.ActivityViewModel f41154I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public com.apple.android.music.common.ActivityViewModel f41155J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final java.util.HashSet<java.lang.ref.WeakReference<com.apple.android.music.viewmodel.c>> f41156K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public La.a f41157L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public p144gc.f f41158M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public boolean f41159N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public androidx.lifecycle.K<com.apple.android.medialibrary.playlist.events.f> f41160O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public Nj.J0 f41161P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public Nj.J0 f41162Q0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public com.apple.android.music.library2.LibraryViewModel f41163o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public com.google.android.material.bottomnavigation.BottomNavigationView f41164p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public p398t8.e f41165q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public androidx.appcompat.widget.Toolbar f41166r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public android.view.View f41167s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public android.view.View f41168t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public android.view.ViewGroup f41169u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public android.os.Handler f41170v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f41171w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f41172x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public N8.d f41173y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public N8.d f41174z0;




















    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.lifecycle.B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f41175a;

        public a(com.apple.android.music.common.activity.BaseActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f41175a = r1
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_CREATE)
        public void backupInitializeViews() {
                r1 = this;
                com.apple.android.music.common.activity.BaseActivity r1 = r1.f41175a
                boolean r0 = r1.f41159N0
                if (r0 != 0) goto L9
                r1.onContentChanged()
            L9:
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_DESTROY)
        public void removeSelf() {
                r1 = this;
                int r0 = com.apple.android.music.common.activity.BaseActivity.f41145R0
                com.apple.android.music.common.activity.BaseActivity r0 = r1.f41175a
                androidx.lifecycle.D r0 = r0.f61764a
                r0.d(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f41176a;

        public b(com.apple.android.music.common.activity.BaseActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f41176a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                com.apple.android.music.common.activity.BaseActivity r0 = r0.f41176a
                r0.I0()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f41177a;

        public c(com.apple.android.music.common.activity.BaseActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f41177a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r3) {
                r2 = this;
                android.content.Intent r3 = new android.content.Intent
                java.lang.Class<com.apple.android.music.common.activity.StaticHtmlActivity> r0 = com.apple.android.music.common.activity.StaticHtmlActivity.class
                com.apple.android.music.common.activity.BaseActivity r2 = r2.f41177a
                r3.<init>(r2, r0)
                r0 = 2132017154(0x7f140002, float:1.9672578E38)
                java.lang.String r0 = r2.getString(r0)
                java.lang.String r1 = "cancel_sub_info"
                r3.putExtra(r0, r1)
                r2.startActivity(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Of.f f41178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Of.b f41179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f41180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f41181d;

        public d(com.apple.android.music.common.activity.BaseActivity r1, Of.f r2, Of.b r3, long r4) {
                r0 = this;
                r0.<init>()
                r0.f41181d = r1
                r0.f41178a = r2
                r0.f41179b = r3
                r0.f41180c = r4
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r5 = this;
                Of.f r0 = r5.f41178a
                Of.b r1 = r5.f41179b
                boolean r2 = r1.b()
                if (r2 == 0) goto L10
                r0 = 0
                Ve.F r0 = Ve.n.e(r0)
                goto L49
            L10:
                android.content.Intent r2 = new android.content.Intent
                com.apple.android.music.common.activity.BaseActivity r3 = r5.f41181d
                java.lang.Class<com.google.android.play.core.common.PlayCoreDialogWrapperActivity> r4 = com.google.android.play.core.common.PlayCoreDialogWrapperActivity.class
                r2.<init>(r3, r4)
                java.lang.String r4 = "confirmation_intent"
                android.app.PendingIntent r1 = r1.a()
                r2.putExtra(r4, r1)
                android.view.Window r1 = r3.getWindow()
                android.view.View r1 = r1.getDecorView()
                int r1 = r1.getWindowSystemUiVisibility()
                java.lang.String r4 = "window_flags"
                r2.putExtra(r4, r1)
                Ve.l r1 = new Ve.l
                r1.<init>()
                Of.e r4 = new Of.e
                android.os.Handler r0 = r0.f15056b
                r4.<init>(r0, r1)
                java.lang.String r0 = "result_receiver"
                r2.putExtra(r0, r4)
                r3.startActivity(r2)
                Ve.F r0 = r1.f24187a
            L49:
                com.apple.android.music.common.activity.u r1 = new com.apple.android.music.common.activity.u
                long r2 = r5.f41180c
                r1.<init>(r2)
                r0.b(r1)
                return
        }
    }

    public BaseActivity() {
            r1 = this;
            r1.<init>()
            Ah.a r0 = new Ah.a
            r0.<init>()
            r1.f41152G0 = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f41156K0 = r0
            r0 = 0
            r1.f41159N0 = r0
            return
    }

    public static Dh.e t0(com.apple.android.music.common.activity.BaseActivity r3) {
            androidx.lifecycle.f0 r0 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r3.getDefaultViewModelProviderFactory()
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "factory"
            u3.d r3 = C3.C0993k.c(r1, r2, r0, r1, r3)
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r0 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L2f
            java.lang.String r2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r2.concat(r1)
            androidx.lifecycle.b0 r3 = r3.a(r1, r0)
            com.apple.android.music.common.ActivityViewModel r3 = (com.apple.android.music.common.ActivityViewModel) r3
            Dh.e r3 = r3.getEditSessionItemsProcessedConsumer()
            return r3
        L2f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r0)
            throw r3
    }

    public static void u0(com.apple.android.music.common.activity.BaseActivity r2, boolean r3) {
            com.apple.android.music.library2.LibraryViewModel r0 = r2.f41163o0
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r0 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r0)
            boolean r1 = r0.isDownloadMode()
            boolean r0 = r0.isLibrarySectionEditMode()
            r2.X0(r1, r3, r0)
            return
    }

    public final void A0(int r2) {
            r1 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.HashSet<java.lang.ref.WeakReference<com.apple.android.music.viewmodel.c>> r1 = r1.f41156K0
            r0.<init>(r1)
            java.util.Iterator r1 = r0.iterator()
        Lb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L23
            java.lang.Object r0 = r1.next()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            com.apple.android.music.viewmodel.c r0 = (com.apple.android.music.viewmodel.c) r0
            if (r0 == 0) goto Lb
            r0.notifyEvent(r2)
            goto Lb
        L23:
            return
    }

    public final void B0(int r2, java.lang.Object r3) {
            r1 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.HashSet<java.lang.ref.WeakReference<com.apple.android.music.viewmodel.c>> r1 = r1.f41156K0
            r0.<init>(r1)
            java.util.Iterator r1 = r0.iterator()
        Lb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L23
            java.lang.Object r0 = r1.next()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            com.apple.android.music.viewmodel.c r0 = (com.apple.android.music.viewmodel.c) r0
            if (r0 == 0) goto Lb
            r0.notifyEvent(r2, r3)
            goto Lb
        L23:
            return
    }

    public void C0() {
            r3 = this;
            androidx.lifecycle.f0 r0 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r3.getDefaultViewModelProviderFactory()
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "factory"
            u3.d r3 = C3.C0993k.c(r1, r2, r0, r1, r3)
            java.lang.Class<com.apple.android.music.library.model.LibraryViewModel> r0 = com.apple.android.music.library.model.LibraryViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L2f
            java.lang.String r2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r2.concat(r1)
            androidx.lifecycle.b0 r3 = r3.a(r1, r0)
            com.apple.android.music.library.model.LibraryViewModel r3 = (com.apple.android.music.library.model.LibraryViewModel) r3
            r0 = 0
            r3.setPlaylistSessionEvent(r0)
            return
        L2f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r0)
            throw r3
    }

    public void D0(com.apple.android.medialibrary.playlist.events.f r1) {
            r0 = this;
            return
    }

    public void E0() {
            r0 = this;
            return
    }

    public final void G0(boolean r7) {
            r6 = this;
            androidx.lifecycle.f0 r0 = r6.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r6.getDefaultViewModelProviderFactory()
            s3.a r2 = r6.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "factory"
            u3.d r0 = C3.C0993k.c(r1, r3, r0, r1, r2)
            java.lang.Class<com.apple.android.music.common.AppSettingsViewModel> r1 = com.apple.android.music.common.AppSettingsViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            if (r2 == 0) goto L6d
            java.lang.String r5 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r5.concat(r2)
            androidx.lifecycle.b0 r0 = r0.a(r2, r1)
            com.apple.android.music.common.AppSettingsViewModel r0 = (com.apple.android.music.common.AppSettingsViewModel) r0
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.updateInvoiceSettings(r7, r1)
            androidx.lifecycle.f0 r7 = r6.getViewModelStore()
            androidx.lifecycle.e0$c r0 = r6.getDefaultViewModelProviderFactory()
            s3.a r1 = r6.getDefaultViewModelCreationExtras()
            u3.d r7 = C3.C0993k.c(r0, r3, r7, r0, r1)
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r0 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L67
            java.lang.String r1 = r5.concat(r1)
            androidx.lifecycle.b0 r7 = r7.a(r1, r0)
            com.apple.android.music.common.ActivityViewModel r7 = (com.apple.android.music.common.ActivityViewModel) r7
            java.lang.String r0 = r7.popPostInvoiceAction()
            r6.z0(r0)
            r6 = 0
            r7.pushPostInvoiceAction(r6)
            return
        L67:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r4)
            throw r6
        L6d:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r4)
            throw r6
    }

    @Override // p215k2.f
    public final void H(android.content.Intent r3) {
            r2 = this;
            java.lang.String r0 = "upNavigation"
            r1 = 1
            r3.putExtra(r0, r1)
            r2.navigateUpTo(r3)
            return
    }

    public final void H0(Dh.e<java.lang.Boolean> r9) {
            r8 = this;
            r0 = 2132017912(0x7f1402f8, float:1.9674116E38)
            java.lang.String r0 = r8.getString(r0)
            r1 = 2132017911(0x7f1402f7, float:1.9674114E38)
            java.lang.String r1 = r8.getString(r1)
            r2 = 2132017914(0x7f1402fa, float:1.967412E38)
            java.lang.String r2 = r8.getString(r2)
            r3 = 2132017913(0x7f1402f9, float:1.9674118E38)
            java.lang.String r3 = r8.getString(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 2
            r4.<init>(r5)
            com.apple.android.music.commerce.fragments.b$d r5 = new com.apple.android.music.commerce.fragments.b$d
            com.apple.android.music.commerce.fragments.s r6 = new com.apple.android.music.commerce.fragments.s
            r7 = 1
            r6.<init>(r9, r7, r4)
            r5.<init>(r2, r6)
            r4.add(r5)
            com.apple.android.music.commerce.fragments.b$d r2 = new com.apple.android.music.commerce.fragments.b$d
            com.apple.android.music.common.activity.e r5 = new com.apple.android.music.common.activity.e
            r6 = 0
            r5.<init>(r9, r6, r4)
            r2.<init>(r3, r5)
            com.apple.android.music.commerce.fragments.b$c r2 = I6.P.d(r4, r2)
            r2.f40223a = r0
            r2.f40224b = r1
            r2.f40225c = r4
            com.apple.android.music.common.activity.f r0 = new com.apple.android.music.common.activity.f
            r0.<init>(r9, r4)
            r2.f40227e = r0
            r8.l0(r2)
            return
    }

    public void I0() {
            r0 = this;
            return
    }

    public final void J0() {
            r2 = this;
            android.view.ViewGroup r0 = r2.f41169u0
            if (r0 == 0) goto L17
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L17
            android.view.ViewGroup r0 = r2.f41169u0
            android.view.ViewParent r0 = r0.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.ViewGroup r1 = r2.f41169u0
            r0.removeView(r1)
        L17:
            r0 = 0
            r2.f41169u0 = r0
            return
    }

    public final void K0(int r2, java.lang.Object r3) {
            r1 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.HashSet<java.lang.ref.WeakReference<com.apple.android.music.viewmodel.c>> r1 = r1.f41156K0
            r0.<init>(r1)
            java.util.Iterator r1 = r0.iterator()
        Lb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L23
            java.lang.Object r0 = r1.next()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            com.apple.android.music.viewmodel.c r0 = (com.apple.android.music.viewmodel.c) r0
            if (r0 == 0) goto Lb
            r0.setAndNotifyAttributeChange(r2, r3)
            goto Lb
        L23:
            return
    }

    public void L0() {
            r4 = this;
            androidx.lifecycle.f0 r0 = r4.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r4.getDefaultViewModelProviderFactory()
            s3.a r2 = r4.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "factory"
            u3.d r0 = C3.C0993k.c(r1, r3, r0, r1, r2)
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            if (r2 == 0) goto L111
            java.lang.String r3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r3.concat(r2)
            androidx.lifecycle.b0 r0 = r0.a(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            r4.f41154I0 = r0
            r4.f41155J0 = r0
            com.apple.android.music.common.activity.BaseActivity$5 r1 = new com.apple.android.music.common.activity.BaseActivity$5
            r1.<init>(r4, r4)
            r2 = 28
            r0.observeAttribute(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$6 r1 = new com.apple.android.music.common.activity.BaseActivity$6
            r1.<init>(r4, r4)
            r2 = 6
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$7 r1 = new com.apple.android.music.common.activity.BaseActivity$7
            r1.<init>(r4, r4)
            r2 = 12
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$8 r1 = new com.apple.android.music.common.activity.BaseActivity$8
            r1.<init>(r4, r4)
            r2 = 17
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$9 r1 = new com.apple.android.music.common.activity.BaseActivity$9
            r1.<init>(r4, r4)
            r2 = 22
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$10 r1 = new com.apple.android.music.common.activity.BaseActivity$10
            r1.<init>(r4, r4)
            r2 = 47
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$11 r1 = new com.apple.android.music.common.activity.BaseActivity$11
            r1.<init>(r4, r4)
            r2 = 52
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$12 r1 = new com.apple.android.music.common.activity.BaseActivity$12
            r1.<init>(r4, r4)
            r2 = 69
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$13 r1 = new com.apple.android.music.common.activity.BaseActivity$13
            r1.<init>(r4, r4)
            r2 = 70
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$14 r1 = new com.apple.android.music.common.activity.BaseActivity$14
            r1.<init>(r4, r4)
            r2 = 71
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$15 r1 = new com.apple.android.music.common.activity.BaseActivity$15
            r1.<init>(r4, r4)
            r2 = 56
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$16 r1 = new com.apple.android.music.common.activity.BaseActivity$16
            r1.<init>(r4, r4)
            r2 = 57
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$17 r1 = new com.apple.android.music.common.activity.BaseActivity$17
            r1.<init>(r4, r4)
            r2 = 61
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$18 r1 = new com.apple.android.music.common.activity.BaseActivity$18
            r1.<init>(r4, r4)
            r2 = 62
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$19 r1 = new com.apple.android.music.common.activity.BaseActivity$19
            r1.<init>(r4, r4)
            r2 = 58
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$20 r1 = new com.apple.android.music.common.activity.BaseActivity$20
            r1.<init>(r4, r4)
            r2 = 72
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r4.f41154I0
            com.apple.android.music.common.activity.BaseActivity$21 r1 = new com.apple.android.music.common.activity.BaseActivity$21
            r1.<init>(r4, r4)
            r2 = 15
            r0.observeEvent(r2, r1)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r0 = com.apple.android.music.utils.StoreListener.f51180j
            com.apple.android.music.collection.mediaapi.fragment.b2 r1 = new com.apple.android.music.collection.mediaapi.fragment.b2
            r2 = 2
            r1.<init>(r4, r2)
            r0.observe(r4, r1)
            com.apple.android.music.playback.SleepTimer$Companion r0 = com.apple.android.music.playback.SleepTimer.Companion
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getOnSleepTimerEndedLiveData()
            com.apple.android.music.common.activity.BaseActivity$22 r1 = new com.apple.android.music.common.activity.BaseActivity$22
            r1.<init>(r4)
            r0.observe(r4, r1)
            return
        L111:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r4.<init>(r0)
            throw r4
    }

    public final void M0(p308oi.a r3, boolean r4) {
            r2 = this;
            androidx.fragment.app.H r0 = r2.M()
            java.util.Objects.toString(r0)
            androidx.fragment.app.H r0 = r2.M()
            java.lang.Class<com.apple.android.music.social.lightidentity.a> r1 = com.apple.android.music.social.lightidentity.a.class
            java.lang.String r1 = r1.getSimpleName()
            androidx.fragment.app.o r0 = r0.E(r1)
            com.apple.android.music.social.lightidentity.a r0 = (com.apple.android.music.social.lightidentity.a) r0
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L49
            r1 = 0
            r0.showLoader(r1)
            if (r4 == 0) goto L46
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            android.content.Intent r4 = r2.getIntent()
            if (r4 == 0) goto L42
            android.content.Intent r4 = r2.getIntent()
            android.os.Bundle r4 = r4.getExtras()
            if (r4 == 0) goto L42
            android.content.Intent r2 = r2.getIntent()
            android.os.Bundle r2 = r2.getExtras()
            java.lang.String r4 = "intent_key_open_share_play_dialog_path"
            r2.remove(r4)
        L42:
            r3.invoke()
            return
        L46:
            r0.h1()
        L49:
            return
    }

    public final void N0() {
            r8 = this;
            com.apple.android.music.commerce.fragments.b$e r0 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
            r1 = 2132018563(0x7f140583, float:1.9675436E38)
            java.lang.String r1 = r8.getString(r1)
            r2 = 2132018562(0x7f140582, float:1.9675434E38)
            java.lang.String r2 = r8.getString(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 1
            r3.<init>(r4)
            com.apple.android.music.commerce.fragments.b$d r5 = new com.apple.android.music.commerce.fragments.b$d
            r6 = 2132017390(0x7f1400ee, float:1.9673057E38)
            java.lang.String r6 = r8.getString(r6)
            com.apple.android.music.common.activity.w r7 = new com.apple.android.music.common.activity.w
            r7.<init>()
            r5.<init>(r6, r7)
            com.apple.android.music.commerce.fragments.b$c r5 = I6.P.d(r3, r5)
            r5.f40223a = r1
            r5.f40224b = r2
            r5.f40225c = r3
            r5.f40226d = r4
            if (r0 == 0) goto L37
            r5.f40228f = r0
        L37:
            r8.l0(r5)
            return
    }

    public final void O0() {
            r12 = this;
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 != 0) goto Lc
            goto L39
        Lc:
            long r0 = java.lang.System.currentTimeMillis()
            ja.c r2 = p202ja.C5107c.f60731a
            r2.getClass()
            ja.E0 r2 = p202ja.C5107c.f()
            r3 = 0
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
            O2.e$a<java.lang.Long> r6 = p202ja.C5107c.f60720P
            java.lang.Object r2 = r2.d(r6, r5)
            java.lang.Number r2 = (java.lang.Number) r2
            long r5 = r2.longValue()
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r5 = r0 - r5
            long r5 = r2.toDays(r5)
            r7 = 5
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 >= 0) goto L3a
        L39:
            return
        L3a:
            java.lang.Long r2 = p202ja.C5107c.f60736c0
            if (r2 == 0) goto L43
            long r2 = r2.longValue()
            goto L8e
        L43:
            java.lang.Object r2 = p202ja.C5107c.f60738d0
            monitor-enter(r2)
            java.lang.Long r5 = p202ja.C5107c.f60736c0     // Catch: java.lang.Throwable -> L51
            if (r5 == 0) goto L54
            long r3 = r5.longValue()     // Catch: java.lang.Throwable -> L51
            monitor-exit(r2)
        L4f:
            r2 = r3
            goto L8e
        L51:
            r12 = move-exception
            goto L17b
        L54:
            ja.E0 r5 = p202ja.C5107c.f()     // Catch: java.lang.Throwable -> L51
            O2.e$a<java.lang.Long> r6 = p202ja.C5107c.f60721Q     // Catch: java.lang.Throwable -> L51
            java.lang.Long r7 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L51
            java.lang.Object r5 = r5.d(r6, r7)     // Catch: java.lang.Throwable -> L51
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.Throwable -> L51
            long r7 = r5.longValue()     // Catch: java.lang.Throwable -> L51
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 != 0) goto L85
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L51
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.DAYS     // Catch: java.lang.Throwable -> L51
            r7 = 30
            long r7 = r5.toMillis(r7)     // Catch: java.lang.Throwable -> L51
            long r3 = r3 + r7
            ja.E0 r5 = p202ja.C5107c.f()     // Catch: java.lang.Throwable -> L51
            java.lang.Long r7 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L51
            r5.h(r6, r7)     // Catch: java.lang.Throwable -> L51
            goto L86
        L85:
            r3 = r7
        L86:
            java.lang.Long r5 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L51
            p202ja.C5107c.f60736c0 = r5     // Catch: java.lang.Throwable -> L51
            monitor-exit(r2)
            goto L4f
        L8e:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L96
            Bj.a.c(r2)
            return
        L96:
            android.content.Context r2 = r12.getApplicationContext()
            if (r2 == 0) goto L9d
            goto L9e
        L9d:
            r2 = r12
        L9e:
            Of.f r3 = new Of.f
            Of.i r4 = new Of.i
            r4.<init>(r2)
            r3.<init>(r4)
            Of.i r2 = r3.f15055a
            Pf.g r4 = Of.i.f15062c
            java.lang.String r5 = r2.f15064b
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "requestInAppReview (%s)"
            r4.a(r6, r5)
            Pf.p r5 = r2.f15063a
            r6 = 0
            if (r5 != 0) goto L116
            java.lang.Object[] r2 = new java.lang.Object[r6]
            r5 = 6
            java.lang.String r6 = "PlayCore"
            boolean r5 = android.util.Log.isLoggable(r6, r5)
            if (r5 == 0) goto Lce
            java.lang.String r4 = r4.f15435a
            java.lang.String r5 = "Play Store app is either not installed or not the official version"
            Pf.g.b(r4, r5, r2)
        Lce:
            Of.a r2 = new Of.a
            com.google.android.gms.common.api.Status r4 = new com.google.android.gms.common.api.Status
            java.util.Locale r5 = java.util.Locale.getDefault()
            r6 = -1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.util.HashMap r8 = Qf.a.f15823a
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            boolean r10 = r8.containsKey(r9)
            if (r10 != 0) goto Lea
            java.lang.String r8 = ""
            goto L100
        Lea:
            java.lang.Object r8 = r8.get(r9)
            java.lang.String r8 = (java.lang.String) r8
            java.util.HashMap r10 = Qf.a.f15824b
            java.lang.Object r9 = r10.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r10 = " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#"
            java.lang.String r11 = ")"
            java.lang.String r8 = I3.C1283d.d(r8, r10, r9, r11)
        L100:
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8}
            java.lang.String r8 = "Review Error(%d): %s"
            java.lang.String r5 = java.lang.String.format(r5, r8, r7)
            r7 = 0
            r4.<init>(r6, r5, r7, r7)
            r2.<init>(r4)
            Ve.F r2 = Ve.n.d(r2)
            goto L16d
        L116:
            Ve.l r4 = new Ve.l
            r4.<init>()
            Pf.p r5 = r2.f15063a
            Of.g r7 = new Of.g
            r7.<init>(r2, r4, r4)
            java.lang.Object r8 = r5.f15451f
            monitor-enter(r8)
            java.util.HashSet r2 = r5.f15450e     // Catch: java.lang.Throwable -> L178
            r2.add(r4)     // Catch: java.lang.Throwable -> L178
            Ve.F r2 = r4.f24187a     // Catch: java.lang.Throwable -> L178
            O.A0 r9 = new O.A0     // Catch: java.lang.Throwable -> L178
            r9.<init>()     // Catch: java.lang.Throwable -> L178
            r9.f13692a = r5     // Catch: java.lang.Throwable -> L178
            r9.f13693b = r4     // Catch: java.lang.Throwable -> L178
            r2.b(r9)     // Catch: java.lang.Throwable -> L178
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L178
            java.lang.Object r2 = r5.f15451f
            monitor-enter(r2)
            java.util.concurrent.atomic.AtomicInteger r8 = r5.f15456k     // Catch: java.lang.Throwable -> L15c
            int r8 = r8.getAndIncrement()     // Catch: java.lang.Throwable -> L15c
            if (r8 <= 0) goto L15e
            Pf.g r8 = r5.f15447b     // Catch: java.lang.Throwable -> L15c
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L15c
            r8.getClass()     // Catch: java.lang.Throwable -> L15c
            java.lang.String r9 = "PlayCore"
            r10 = 3
            boolean r9 = android.util.Log.isLoggable(r9, r10)     // Catch: java.lang.Throwable -> L15c
            if (r9 == 0) goto L15e
            java.lang.String r8 = r8.f15435a     // Catch: java.lang.Throwable -> L15c
            java.lang.String r9 = "Already connected to the service."
            Pf.g.b(r8, r9, r6)     // Catch: java.lang.Throwable -> L15c
            goto L15e
        L15c:
            r12 = move-exception
            goto L176
        L15e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15c
            Pf.j r2 = new Pf.j
            r2.<init>(r5, r4, r7)
            android.os.Handler r5 = r5.a()
            r5.post(r2)
            Ve.F r2 = r4.f24187a
        L16d:
            com.apple.android.music.common.activity.g r4 = new com.apple.android.music.common.activity.g
            r4.<init>(r12, r3, r0)
            r2.b(r4)
            return
        L176:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15c
            throw r12
        L178:
            r12 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L178
            throw r12
        L17b:
            monitor-exit(r2)
            throw r12
    }

    public final void P0() {
            r5 = this;
            boolean r0 = p338q8.G0.i()
            if (r0 == 0) goto L87
            I7.a r0 = I7.a.f7374c
            if (r0 != 0) goto L11
            I7.a r0 = new I7.a
            r0.<init>()
            I7.a.f7374c = r0
        L11:
            I7.a r0 = I7.a.f7374c
            boolean r1 = r0.f7375a
            boolean r0 = r0.f7376b
            if (r1 == 0) goto L87
            if (r0 != 0) goto L87
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 2
            r0.<init>(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132018619(0x7f1405bb, float:1.967555E38)
            java.lang.String r2 = r5.getString(r2)
            com.apple.android.music.collection.mediaapi.fragment.Q r3 = new com.apple.android.music.collection.mediaapi.fragment.Q
            r4 = 2
            r3.<init>(r5, r4)
            r1.<init>(r2, r3)
            r0.add(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132018618(0x7f1405ba, float:1.9675548E38)
            java.lang.String r2 = r5.getString(r2)
            com.apple.android.music.common.activity.k r3 = new com.apple.android.music.common.activity.k
            r4 = 0
            r3.<init>(r5, r4)
            r1.<init>(r2, r3)
            com.apple.android.music.commerce.fragments.b$c r1 = I6.P.d(r0, r1)
            r2 = 2132018621(0x7f1405bd, float:1.9675554E38)
            java.lang.String r2 = r5.getString(r2)
            r1.f40223a = r2
            r2 = 2132018620(0x7f1405bc, float:1.9675552E38)
            java.lang.String r2 = r5.getString(r2)
            r1.f40224b = r2
            r1.f40225c = r0
            com.apple.android.music.common.activity.l r0 = new com.apple.android.music.common.activity.l
            r0.<init>(r5)
            r1.f40227e = r0
            r0 = 0
            r1.f40226d = r0
            com.apple.android.music.commerce.fragments.b r0 = com.apple.android.music.commerce.fragments.C3368b.e1(r1)
            androidx.fragment.app.H r5 = r5.M()
            java.lang.String r1 = "InvoiceDialog"
            r0.show(r5, r1)
            I7.a r5 = I7.a.f7374c
            if (r5 != 0) goto L82
            I7.a r5 = new I7.a
            r5.<init>()
            I7.a.f7374c = r5
        L82:
            I7.a r5 = I7.a.f7374c
            r0 = 1
            r5.f7376b = r0
        L87:
            return
    }

    public final void Q0() {
            r5 = this;
            android.view.View r0 = r5.y0()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 == 0) goto L4d
            r5.J0()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r1 = r1.getUseCellularData(r5)
            r2 = 0
            java.lang.String r3 = "NETWORK_ERROR_TAG"
            r4 = 0
            if (r1 != 0) goto L2f
            gc.d r1 = p144gc.d.d()
            r1.getClass()
            boolean r1 = p144gc.d.e(r5)
            if (r1 == 0) goto L2f
            W7.b$c r1 = W7.b.f24794c
            android.view.ViewGroup r1 = W7.b.a(r5, r1, r4, r3, r2)
            r5.f41169u0 = r1
            goto L37
        L2f:
            W7.b$a r1 = W7.b.f24792a
            android.view.ViewGroup r1 = W7.b.a(r5, r1, r4, r3, r2)
            r5.f41169u0 = r1
        L37:
            boolean r1 = r5 instanceof com.apple.android.music.common.MainContentActivity
            if (r1 != 0) goto L4d
            android.view.ViewGroup r5 = r5.f41169u0
            r1 = -1
            r0.addView(r5, r1, r1)
            int r5 = r0.getVisibility()
            if (r5 == 0) goto L4a
            r0.setVisibility(r4)
        L4a:
            r0.requestLayout()
        L4d:
            return
    }

    @Override // p212k.d
    public boolean R() {
            r2 = this;
            androidx.fragment.app.H r0 = r2.M()
            androidx.fragment.app.o r1 = r0.f30903y
            if (r1 == 0) goto L13
            androidx.fragment.app.G r1 = r1.getChildFragmentManager()
            boolean r1 = r1.Q()
            if (r1 == 0) goto L13
            goto L19
        L13:
            boolean r0 = r0.Q()
            if (r0 == 0) goto L1b
        L19:
            r2 = 0
            return r2
        L1b:
            r2.onBackPressed()
            r2 = 1
            return r2
    }

    public final void R0(boolean r5) {
            r4 = this;
            android.view.View r0 = r4.y0()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 == 0) goto L21
            r4.J0()
            com.apple.android.music.common.activity.BaseActivity$b r1 = new com.apple.android.music.common.activity.BaseActivity$b
            r1.<init>(r4)
            W7.b$d r2 = W7.b.f24795d
            java.lang.String r3 = "RESPONSE_ERROR_TAG"
            android.view.ViewGroup r5 = W7.b.a(r4, r2, r5, r3, r1)
            r4.f41169u0 = r5
            r4 = -1
            r0.addView(r5, r4, r4)
            r0.requestLayout()
        L21:
            return
    }

    public final void S0() {
            r3 = this;
            Nj.J0 r0 = r3.f41161P0
            if (r0 == 0) goto L16
            boolean r0 = r0.isActive()
            if (r0 == 0) goto L16
            Nj.J0 r0 = r3.f41161P0
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r2 = "Stop listening ML app events."
            r1.<init>(r2)
            r0.Q(r1)
        L16:
            Nj.J0 r0 = r3.f41162Q0
            if (r0 == 0) goto L2c
            boolean r0 = r0.isActive()
            if (r0 == 0) goto L2c
            Nj.J0 r3 = r3.f41162Q0
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Stop listening to app events."
            r0.<init>(r1)
            r3.Q(r0)
        L2c:
            return
    }

    public final void T0(androidx.fragment.app.ComponentCallbacksC2867o r3) {
            r2 = this;
            androidx.lifecycle.e0 r0 = new androidx.lifecycle.e0
            r0.<init>(r3)
            java.lang.Class<com.apple.android.music.common.BaseActivityFragmentViewModel> r3 = com.apple.android.music.common.BaseActivityFragmentViewModel.class
            androidx.lifecycle.b0 r3 = r0.a(r3)
            com.apple.android.music.common.BaseActivityFragmentViewModel r3 = (com.apple.android.music.common.BaseActivityFragmentViewModel) r3
            java.util.HashSet<java.lang.ref.WeakReference<com.apple.android.music.viewmodel.c>> r2 = r2.f41156K0
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L1b
            goto L39
        L1b:
            java.util.Iterator r0 = r2.iterator()
        L1f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L39
            java.lang.Object r1 = r0.next()
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            java.lang.Object r1 = r1.get()
            com.apple.android.music.viewmodel.c r1 = (com.apple.android.music.viewmodel.c) r1
            if (r1 != r3) goto L35
            r1 = 1
            goto L36
        L35:
            r1 = 0
        L36:
            if (r1 == 0) goto L1f
            return
        L39:
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r3)
            r2.add(r0)
            return
    }

    public void U0(boolean r1) {
            r0 = this;
            return
    }

    public final void V0(androidx.fragment.app.ComponentCallbacksC2867o r2) {
            r1 = this;
            androidx.lifecycle.e0 r0 = new androidx.lifecycle.e0
            r0.<init>(r2)
            java.lang.Class<com.apple.android.music.common.BaseActivityFragmentViewModel> r2 = com.apple.android.music.common.BaseActivityFragmentViewModel.class
            androidx.lifecycle.b0 r2 = r0.a(r2)
            com.apple.android.music.common.BaseActivityFragmentViewModel r2 = (com.apple.android.music.common.BaseActivityFragmentViewModel) r2
            java.util.HashSet<java.lang.ref.WeakReference<com.apple.android.music.viewmodel.c>> r1 = r1.f41156K0
            java.util.Iterator r1 = r1.iterator()
        L13:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r0 = r1.next()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            com.apple.android.music.viewmodel.c r0 = (com.apple.android.music.viewmodel.c) r0
            if (r0 != 0) goto L2b
            r1.remove()
            goto L13
        L2b:
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L13
            r1.remove()
            goto L13
        L35:
            return
    }

    public boolean W0(boolean r5) {
            r4 = this;
            r0 = 0
            je.e r1 = p206je.C5158e.f61153d     // Catch: java.lang.Exception -> L1d
            int r2 = p206je.C5159f.f61154a     // Catch: java.lang.Exception -> L1d
            int r1 = r1.b(r4, r2)     // Catch: java.lang.Exception -> L1d
            r2 = 1
            if (r1 != 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = r0
        Lf:
            boolean r3 = r4.f41171w0     // Catch: java.lang.Exception -> L1d
            if (r1 == r3) goto L15
            r3 = r2
            goto L16
        L15:
            r3 = r0
        L16:
            r4.f41171w0 = r1     // Catch: java.lang.Exception -> L1d
            if (r3 == 0) goto L1d
            if (r5 != 0) goto L1d
            return r2
        L1d:
            return r0
    }

    public final void X0(boolean r3, boolean r4, boolean r5) {
            r2 = this;
            com.apple.android.music.library.model.LibraryStateInterpretor$State r0 = new com.apple.android.music.library.model.LibraryStateInterpretor$State
            r0.<init>()
            r0.setDownloadMode(r3)
            r0.setAddMusicMode(r4)
            r0.setLibrarySectionEditMode(r5)
            androidx.lifecycle.f0 r3 = r2.getViewModelStore()
            androidx.lifecycle.e0$c r4 = r2.getDefaultViewModelProviderFactory()
            s3.a r5 = r2.getDefaultViewModelCreationExtras()
            java.lang.String r1 = "factory"
            u3.d r3 = C3.C0993k.c(r4, r1, r3, r4, r5)
            java.lang.Class<com.apple.android.music.library.model.LibraryViewModel> r4 = com.apple.android.music.library.model.LibraryViewModel.class
            vi.d r4 = p287ni.a.k(r4)
            java.lang.String r5 = r4.h()
            if (r5 == 0) goto L45
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r5 = r1.concat(r5)
            androidx.lifecycle.b0 r3 = r3.a(r5, r4)
            com.apple.android.music.library.model.LibraryViewModel r3 = (com.apple.android.music.library.model.LibraryViewModel) r3
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryStateInterpretor.interpretState(r0)
            r3.setLibraryStateLiveData(r4)
            com.apple.android.music.library2.LibraryViewModel r2 = r2.f41163o0
            r2.notifyModeChanged(r0)
            return
        L45:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Local and anonymous classes can not be ViewModels"
            r2.<init>(r3)
            throw r2
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public final int[] b0() {
            r1 = this;
            r1 = 2130771980(0x7f01000c, float:1.7147065E38)
            r0 = 2130771981(0x7f01000d, float:1.7147068E38)
            int[] r1 = new int[]{r1, r0, r1, r0}
            return r1
    }

    @Override // com.apple.android.music.common.R0.a
    public final com.apple.android.music.player.fragment.PlayerMainFragment.l c() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public boolean e0() {
            r8 = this;
            r8.toString()
            java.lang.String r0 = r8.x0()
            if (r0 == 0) goto L13
            java.lang.String r1 = "search"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L13
            r1 = r8
            goto L26
        L13:
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.BACK
            java.util.HashMap r7 = r0.getActionDetail()
            r6 = 0
            r4 = 0
            r5 = 0
            r1 = r8
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
        L26:
            r8 = 0
            r1.j0(r8)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r8 = com.apple.android.music.utils.StoreListener.f51171a
            com.apple.android.music.utils.StoreListener$a r8 = com.apple.android.music.utils.StoreListener.a.DISMISS_DIALOGS
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r8, r0)
            r8.toString()
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener$a> r0 = com.apple.android.music.utils.StoreListener.f51176f
            if (r0 == 0) goto L3d
            r0.postEvent(r8)
        L3d:
            r8 = 0
            return r8
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public void g0(com.apple.android.music.storeapi.model.Error r1) {
            r0 = this;
            super.g0(r1)
            com.apple.android.music.pushnotifications.PushNotificationsHandler.sendRegistrationToServer(r0)
            return
    }

    @Override // p398t8.c
    public final java.lang.String getIdForDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final N8.d getMetricImpressionLogger() {
            r1 = this;
            boolean r0 = r1.isMetricEnabled()
            if (r0 == 0) goto Le
            N8.d r0 = r1.f41174z0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            N8.d r1 = r1.f41173y0
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // N8.q
    public final java.lang.String getMetricPage() {
            r2 = this;
            java.lang.String r0 = r2.getMetricPageType()
            if (r0 == 0) goto L29
            java.lang.String r0 = r2.getMetricPageId()
            if (r0 == 0) goto L29
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.getMetricPageType()
            r0.append(r1)
            java.lang.String r1 = "_"
            r0.append(r1)
            java.lang.String r2 = r2.getMetricPageId()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L29:
            r2 = 0
            return r2
    }

    @Override // N8.q
    public java.lang.String getMetricPageContext() {
            r0 = this;
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r0 = r0.n()
            return r0
    }

    @Override // N8.q
    public java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public java.lang.String getMetricPageId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageSearchTerm() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public java.lang.String getMetricPageType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageUrl() {
            r2 = this;
            com.apple.android.music.common.ActivityViewModel r2 = r2.f41155J0
            r0 = 6
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            java.lang.String r2 = (java.lang.String) r2
            return r2
    }

    @Override // N8.q
    public java.lang.String getRefApp() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getRefUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    @java.lang.Deprecated
    public void h0(I7.b r2) {
            r1 = this;
            r1.toString()
            r2.b()
            boolean r0 = r2.b()
            if (r0 == 0) goto L11
            r0 = 10
            r1.B0(r0, r2)
        L11:
            return
    }

    @Override // N8.q
    public boolean isMetricEnabled() {
            r0 = this;
            boolean r0 = r0 instanceof com.apple.android.music.common.MainContentActivity
            r0 = r0 ^ 1
            return r0
    }

    @Override // N8.q
    public boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public boolean isPageReadyForMetric() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.R0.a
    public final void k(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.common.R0.a
    public final void o(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            java.util.Objects.toString(r2)
            boolean r0 = r2 instanceof M9.t
            if (r0 == 0) goto L12
            M9.t r2 = (M9.t) r2
            com.apple.android.music.storeapi.model.UserProfile r0 = r2.f12369a
            com.apple.android.music.storeapi.model.UserProfileImage r0 = r0.getProfileImage()
            java.util.Objects.toString(r0)
        L12:
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public void onActivityResult(int r8, int r9, android.content.Intent r10) {
            r7 = this;
            r0 = 1001(0x3e9, float:1.403E-42)
            if (r8 == r0) goto Lc8
            r0 = 1007(0x3ef, float:1.411E-42)
            if (r8 != r0) goto La
            goto Lc8
        La:
            r0 = 4915(0x1333, float:6.887E-42)
            if (r8 != r0) goto L37
            java.lang.String r0 = "activity"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            r0.isBackgroundRestricted()
            boolean r0 = r0.isBackgroundRestricted()
            if (r0 != 0) goto L141
            long r0 = java.lang.System.currentTimeMillis()
            ja.c r2 = p202ja.C5107c.f60731a
            r2.getClass()
            ja.E0 r2 = p202ja.C5107c.f()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            O2.e$a<java.lang.Long> r1 = p202ja.C5107c.f60712H
            r2.h(r1, r0)
            goto L141
        L37:
            r0 = 33
            r1 = 0
            if (r8 != r0) goto L48
            R6.b.g()
            java.lang.String r0 = "BaseActivity"
            java.lang.String r2 = "Log file sucessfully sent"
            R6.b.f(r0, r2, r1)
            goto L141
        L48:
            r0 = 1003(0x3eb, float:1.406E-42)
            if (r8 != r0) goto L5f
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a$a> r0 = com.apple.android.music.utils.StoreListener.f51175e
            if (r0 == 0) goto L53
            r0.hasActiveObservers()
        L53:
            java.util.Objects.toString(r10)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<android.content.Intent> r0 = com.apple.android.music.utils.StoreListener.l
            if (r0 == 0) goto L141
            r0.postEvent(r10)
            goto L141
        L5f:
            r0 = 112(0x70, float:1.57E-43)
            if (r8 != r0) goto L141
            ua.c r0 = p419ua.c.f76507d     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            ua.a r2 = r0.a()     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            int r2 = r2.a()     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            android.media.audiofx.Equalizer r3 = new android.media.audiofx.Equalizer     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            r3.<init>(r1, r2)     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            android.media.audiofx.Equalizer$Settings r3 = r3.getProperties()     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            monitor-enter(r0)     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            r0.b()     // Catch: java.lang.Throwable -> Lb1
            java.util.ArrayList<ua.a> r4 = r0.f76509b     // Catch: java.lang.Throwable -> Lb1
            r4.size()     // Catch: java.lang.Throwable -> Lb1
            java.util.ArrayList<ua.a> r4 = r0.f76509b     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r0)     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            java.util.Iterator r0 = r4.iterator()     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
        L86:
            boolean r4 = r0.hasNext()     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            if (r4 == 0) goto L141
            java.lang.Object r4 = r0.next()     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            ua.a r4 = (p419ua.a) r4     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            int r5 = r4.a()     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            if (r5 != r2) goto L99
            goto L86
        L99:
            android.media.audiofx.Equalizer r5 = new android.media.audiofx.Equalizer     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            int r6 = r4.a()     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            r5.<init>(r1, r6)     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            r5.setProperties(r3)     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            r4.a()     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
            goto L86
        La9:
            r0 = move-exception
            goto Lb4
        Lab:
            r0 = move-exception
            goto Lb9
        Lad:
            r0 = move-exception
            goto Lbe
        Laf:
            r0 = move-exception
            goto Lc3
        Lb1:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb1
            throw r1     // Catch: java.lang.RuntimeException -> La9 java.lang.UnsupportedOperationException -> Lab java.lang.IllegalArgumentException -> Lad java.lang.IllegalStateException -> Laf
        Lb4:
            r0.getMessage()
            goto L141
        Lb9:
            r0.getMessage()
            goto L141
        Lbe:
            r0.getMessage()
            goto L141
        Lc3:
            r0.getMessage()
            goto L141
        Lc8:
            r0 = -1
            if (r9 != r0) goto L141
            if (r10 == 0) goto Ld8
            java.lang.String r0 = "key_needs_family_setup"
            boolean r1 = r10.hasExtra(r0)
            if (r1 == 0) goto Ld8
            r7.f41151F0 = r10
            goto Le6
        Ld8:
            if (r10 == 0) goto Le5
            java.lang.String r0 = "key_close_goto_url"
            boolean r1 = r10.hasExtra(r0)
            if (r1 == 0) goto Le5
            r7.f41151F0 = r10
            goto Le6
        Le5:
            r0 = 0
        Le6:
            if (r0 == 0) goto L141
            androidx.fragment.app.H r1 = r7.M()
            java.lang.String r2 = "InvoiceDialog"
            androidx.fragment.app.o r1 = r1.E(r2)
            java.util.Objects.toString(r1)
            androidx.fragment.app.H r1 = r7.M()
            androidx.fragment.app.o r1 = r1.E(r2)
            if (r1 == 0) goto L13e
            androidx.lifecycle.f0 r1 = r7.getViewModelStore()
            androidx.lifecycle.e0$c r2 = r7.getDefaultViewModelProviderFactory()
            s3.a r3 = r7.getDefaultViewModelCreationExtras()
            java.lang.String r4 = "factory"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r3, r4)
            u3.d r4 = new u3.d
            r4.<init>(r1, r2, r3)
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            if (r2 == 0) goto L136
            java.lang.String r3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r3.concat(r2)
            androidx.lifecycle.b0 r1 = r4.a(r2, r1)
            com.apple.android.music.common.ActivityViewModel r1 = (com.apple.android.music.common.ActivityViewModel) r1
            r1.pushPostInvoiceAction(r0)
            goto L141
        L136:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Local and anonymous classes can not be ViewModels"
            r7.<init>(r8)
            throw r7
        L13e:
            r7.z0(r0)
        L141:
            super.onActivityResult(r8, r9, r10)
            return
    }

    @Override // p212k.d, android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
            r1 = this;
            r0 = 2131362149(0x7f0a0165, float:1.834407E38)
            android.view.View r0 = r1.findViewById(r0)
            com.google.android.material.bottomnavigation.BottomNavigationView r0 = (com.google.android.material.bottomnavigation.BottomNavigationView) r0
            r1.f41164p0 = r0
            r1.v0()
            r0 = 1
            r1.f41159N0 = r0
            C3.C0993k.e()
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public void onCreate(android.os.Bundle r8) {
            r7 = this;
            r0 = 1
            super.onCreate(r8)
            androidx.lifecycle.f0 r8 = r7.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r7.getDefaultViewModelProviderFactory()
            s3.a r2 = r7.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "factory"
            u3.d r8 = C3.C0993k.c(r1, r3, r8, r1, r2)
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r1 = com.apple.android.music.library2.LibraryViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            if (r2 == 0) goto L183
            java.lang.String r3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r3.concat(r2)
            androidx.lifecycle.b0 r8 = r8.a(r2, r1)
            com.apple.android.music.library2.LibraryViewModel r8 = (com.apple.android.music.library2.LibraryViewModel) r8
            r7.f41163o0 = r8
            com.apple.android.music.common.activity.BaseActivity$a r8 = new com.apple.android.music.common.activity.BaseActivity$a
            r8.<init>(r7)
            androidx.lifecycle.D r1 = r7.f61764a
            r1.a(r8)
            com.apple.android.music.common.activity.BaseActivity$2 r8 = new com.apple.android.music.common.activity.BaseActivity$2
            r8.<init>(r7)
            r7.f41160O0 = r8
            r7.L0()
            gc.d r8 = p144gc.d.d()
            r8.getClass()
            gc.d r8 = p144gc.d.d()
            r8.getClass()
            mb.a r8 = p262mb.a.f()
            mb.b r8 = (p262mb.b) r8
            boolean r8 = r8.b(r7)
            r2 = 0
            if (r8 != 0) goto L61
            r8 = r2
            goto L74
        L61:
            La.a r8 = new La.a
            r8.<init>()
            android.content.Context r3 = r7.getApplicationContext()
            android.content.IntentFilter r4 = new android.content.IntentFilter
            java.lang.String r5 = "android.net.conn.RESTRICT_BACKGROUND_CHANGED"
            r4.<init>(r5)
            r3.registerReceiver(r8, r4)
        L74:
            r7.f41157L0 = r8
            p144gc.g.a()
            gc.f r8 = new gc.f
            r8.<init>()
            android.content.IntentFilter r3 = new android.content.IntentFilter
            r3.<init>()
            java.lang.String r4 = "android.intent.action.MEDIA_MOUNTED"
            r3.addAction(r4)
            java.lang.String r4 = "android.intent.action.MEDIA_UNMOUNTED"
            r3.addAction(r4)
            java.lang.String r4 = "android.intent.action.MEDIA_REMOVED"
            r3.addAction(r4)
            java.lang.String r4 = "android.intent.action.MEDIA_EJECT"
            r3.addAction(r4)
            java.lang.String r4 = "android.intent.action.MEDIA_BAD_REMOVAL"
            r3.addAction(r4)
            java.lang.String r4 = "android.intent.action.MEDIA_SHARED"
            r3.addAction(r4)
            java.lang.String r4 = "android.intent.action.MEDIA_NOFS"
            r3.addAction(r4)
            java.lang.String r4 = "file"
            r3.addDataScheme(r4)
            android.content.Context r4 = r7.getApplicationContext()
            r4.registerReceiver(r8, r3)
            r7.f41158M0 = r8
            N8.d r8 = new N8.d
            r8.<init>()
            r7.f41173y0 = r8
            android.os.Handler r8 = new android.os.Handler
            r8.<init>()
            r7.f41170v0 = r8
            t8.e r8 = p398t8.e.a()
            r7.f41165q0 = r8
            r8 = 3
            r7.setVolumeControlStream(r8)
            android.content.Intent r3 = r7.getIntent()
            java.lang.String r4 = "url"
            boolean r5 = r3.hasExtra(r4)
            if (r5 == 0) goto Le2
            com.apple.android.music.common.ActivityViewModel r5 = r7.f41155J0
            r6 = 6
            java.lang.String r4 = r3.getStringExtra(r4)
            r5.setAttributeValue(r6, r4)
        Le2:
            java.lang.String r4 = "content_uri"
            boolean r5 = r3.hasExtra(r4)
            if (r5 == 0) goto Lee
            r3.getStringExtra(r4)
            goto Lf9
        Lee:
            java.lang.String r4 = "original_url"
            boolean r5 = r3.hasExtra(r4)
            if (r5 == 0) goto Lf9
            r3.getStringExtra(r4)
        Lf9:
            lh.b r3 = p248lh.b.b()
            boolean r3 = r3.e(r7)
            r4 = 0
            if (r3 != 0) goto L10b
            lh.b r3 = p248lh.b.b()
            r3.j(r4, r7, r4)
        L10b:
            r7.W0(r0)
            boolean r3 = r7.f41171w0
            if (r3 == 0) goto L145
            ce.b r3 = p060ce.C3202b.e(r7)     // Catch: java.lang.Exception -> L141
            ce.j r3 = r3.c()     // Catch: java.lang.Exception -> L141
            r3.getClass()     // Catch: java.lang.Exception -> L141
            java.lang.String r5 = "Must be called from the main thread."
            p283ne.C5538m.d(r5)     // Catch: java.lang.Exception -> L141
            java.lang.Class<ce.i> r5 = p060ce.AbstractC3209i.class
            r3.a(r7, r5)     // Catch: java.lang.Exception -> L141
            ce.b r3 = p060ce.C3202b.e(r7)     // Catch: java.lang.Exception -> L141
            ce.j r3 = r3.c()     // Catch: java.lang.Exception -> L141
            ce.e r3 = r3.c()     // Catch: java.lang.Exception -> L141
            if (r3 == 0) goto L13d
            boolean r3 = r3.c()     // Catch: java.lang.Exception -> L141
            if (r3 == 0) goto L13d
            r3 = r0
            goto L13e
        L13d:
            r3 = r4
        L13e:
            r7.f41172x0 = r3     // Catch: java.lang.Exception -> L141
            goto L145
        L141:
            r7.f41172x0 = r4
            r7.f41171w0 = r4
        L145:
            com.apple.android.music.common.f r3 = new com.apple.android.music.common.f
            androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.CREATED
            Ah.a r5 = r7.f41152G0
            r3.<init>(r7, r4, r5)
            r1.a(r3)
            int r1 = p212k.f.f61552b
            r7.f41153H0 = r1
            r7.S0()
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            java.lang.String r3 = "dispatcher"
            kotlin.jvm.internal.l.g(r1, r3)
            Uj.d r1 = Nj.H.a(r1)
            com.apple.android.music.common.activity.x r3 = new com.apple.android.music.common.activity.x
            r3.<init>(r7)
            P9.f r4 = P9.f.f15333a
            P9.h r4 = new P9.h
            r4.<init>(r3, r2)
            Nj.J0 r8 = Nj.C1699g.c(r1, r2, r2, r4, r8)
            r7.f41161P0 = r8
            Fi.e r8 = new Fi.e
            r8.<init>(r7, r0)
            Nj.J0 r8 = P9.f.b(r1, r8)
            r7.f41162Q0 = r8
            return
        L183:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Local and anonymous classes can not be ViewModels"
            r7.<init>(r8)
            throw r7
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(android.view.Menu r3) {
            r2 = this;
            r2.f41150E0 = r3
            int r0 = r2.w0()
            if (r0 <= 0) goto L17
            android.view.MenuInflater r0 = r2.getMenuInflater()
            int r1 = r2.w0()
            r0.inflate(r1, r3)
            r2.f41150E0 = r3
            r2 = 1
            return r2
        L17:
            boolean r2 = super.onCreateOptionsMenu(r3)
            return r2
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onDestroy() {
            r2 = this;
            super.onDestroy()
            boolean r0 = r2.f41171w0
            if (r0 == 0) goto L1c
            ce.b r0 = p060ce.C3202b.e(r2)
            ce.j r0 = r0.c()
            r0.getClass()
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)
            java.lang.Class<ce.i> r1 = p060ce.AbstractC3209i.class
            r0.e(r2, r1)
        L1c:
            La.a r0 = r2.f41157L0
            if (r0 == 0) goto L32
            gc.d r0 = p144gc.d.d()
            La.a r1 = r2.f41157L0
            r0.getClass()
            if (r1 == 0) goto L32
            android.content.Context r0 = r2.getApplicationContext()
            r0.unregisterReceiver(r1)
        L32:
            gc.f r0 = r2.f41158M0
            if (r0 == 0) goto L44
            p144gc.g.a()
            gc.f r0 = r2.f41158M0
            if (r0 == 0) goto L44
            android.content.Context r1 = r2.getApplicationContext()
            r1.unregisterReceiver(r0)
        L44:
            java.util.HashSet<java.lang.ref.WeakReference<com.apple.android.music.viewmodel.c>> r0 = r2.f41156K0
            if (r0 == 0) goto L4b
            r0.clear()
        L4b:
            r2.S0()
            r0 = 0
            r2.f41154I0 = r0
            r2.f41155J0 = r0
            r2.f41174z0 = r0
            return
    }

    @Override // p398t8.c
    public final void onDownloadEventData(p398t8.b r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.DownloadCompleteEvent r0 = new com.apple.android.music.figarometrics.events.DownloadCompleteEvent
            r0.<init>(r2)
            com.apple.android.music.metrics.f r1 = com.apple.android.music.metrics.f.f()
            r1.d(r0)
            return
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float r1) {
            r0 = this;
            return
    }

    public void onDownloadStateChanged(p398t8.b r3, p398t8.d r4) {
            r2 = this;
            r4.name()
            android.view.MenuItem r0 = r2.f41149D0
            java.util.Objects.toString(r0)
            android.view.MenuItem r0 = r2.f41149D0
            if (r0 == 0) goto L54
            if (r3 != 0) goto L28
            r4.name()
            t8.d r0 = p398t8.d.SERVICE_DOWNLOAD_START
            if (r4 == r0) goto L21
            t8.d r0 = p398t8.d.SERVICE_COMPLETE_ALL_UI
            if (r4 == r0) goto L21
            t8.d r0 = p398t8.d.SERVICE_COMPLETE_ALL
            if (r4 == r0) goto L21
            t8.d r0 = p398t8.d.SERVICE_CANCEL_ALL
            if (r4 != r0) goto L28
        L21:
            android.view.Menu r0 = r2.f41150E0
            if (r0 == 0) goto L28
            r2.onPrepareOptionsMenu(r0)
        L28:
            t8.d r0 = p398t8.d.SERVER_ERROR_3770
            if (r4 != r0) goto L54
            if (r3 == 0) goto L3d
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "adamId"
            java.lang.String r3 = r3.getId()
            r0.put(r1, r3)
            goto L3e
        L3d:
            r0 = 0
        L3e:
            com.apple.android.music.utils.K0 r3 = new com.apple.android.music.utils.K0
            java.lang.String r1 = "korAgeVerificationUrl"
            r3.<init>(r1)
            java.lang.String r1 = r2.x0()
            r3.f51143c = r1
            java.lang.String r1 = ""
            r3.f51142b = r1
            r3.f51144d = r0
            r2.q0(r3)
        L54:
            t8.d r2 = p398t8.d.SERVICE_COMPLETE_ALL_UI
            if (r4 == r2) goto L62
            t8.d r2 = p398t8.d.SERVICE_COMPLETE_ALL
            if (r4 == r2) goto L62
            t8.d r2 = p398t8.d.SERVICE_CANCEL_ALL
            if (r4 != r2) goto L61
            goto L62
        L61:
            return
        L62:
            ja.J r2 = p202ja.J.f60481a
            r2.getClass()
            ja.E0 r2 = p202ja.J.g()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r4 = p202ja.J.f60490j
            r2.h(r4, r3)
            return
    }

    public void onEventMainThread(com.apple.android.music.commerce.events.OpenAppInternalUriEvent r2) {
            r1 = this;
            android.net.Uri r0 = r2.f40041a
            r0.toString()
            android.net.Uri r2 = r2.f40041a
            r0 = 1
            M9.s$a r2 = com.apple.android.music.utils.c1.a(r1, r2, r0)
            boolean r0 = M9.s.a(r1, r2)
            if (r0 != 0) goto L18
            android.content.Intent r2 = r2.f12368b
            r0 = 0
            r1.s0(r2, r0)
        L18:
            return
    }

    public void onEventMainThread(com.apple.android.music.commerce.events.ShowStorePageEvent r3) {
            r2 = this;
            java.lang.String r0 = r3.f40043b
            java.lang.String r1 = "banner"
            boolean r0 = r1.equals(r0)
            java.lang.String r1 = r3.f40042a
            if (r0 == 0) goto L2e
            java.lang.String r0 = "welcome-carrier"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2e
            D1.v.e()
            Pb.a r3 = p243lb.b.c()
            com.apple.android.music.common.activity.h r0 = new com.apple.android.music.common.activity.h
            r1 = 0
            r0.<init>(r2, r1)
            r3.f15360b = r0
            com.apple.android.music.common.activity.i r2 = new com.apple.android.music.common.activity.i
            r2.<init>()
            r3.f15361c = r2
            r3.b()
            return
        L2e:
            com.apple.android.music.utils.K0 r0 = new com.apple.android.music.utils.K0
            r0.<init>(r1)
            java.lang.String r1 = r3.f40043b
            r0.f51142b = r1
            java.util.HashMap<java.lang.String, java.lang.String> r3 = r3.f40044c
            r0.f51144d = r3
            java.lang.String r3 = r2.x0()
            r0.f51143c = r3
            r2.q0(r0)
            return
    }

    public void onEventMainThread(com.apple.android.music.common.event.ShowSongRevokedDialogEvent r2) {
            r1 = this;
            com.apple.android.music.commerce.fragments.b$c r2 = new com.apple.android.music.commerce.fragments.b$c
            r2.<init>()
            r0 = 0
            r2.f40223a = r0
            r0 = 2132019928(0x7f140ad8, float:1.9678205E38)
            java.lang.String r0 = r1.getString(r0)
            r2.f40224b = r0
            r1.l0(r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.download.data.DownloadConstraintError r3) {
            r2 = this;
            r3.getClass()
            r3 = 1
            r0 = 0
            r1 = 0
            M6.d r3 = F9.o.k(r1, r3, r0, r1)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L11
            return
        L11:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r3 = r0.C(r3, r1)
            zh.l r0 = p502yh.a.a()
            Mh.m r3 = r3.i(r0)
            J3.g r0 = new J3.g
            r1 = 5
            r0.<init>(r2, r1)
            com.apple.android.music.common.D0 r1 = new com.apple.android.music.common.D0
            r1.<init>()
            com.apple.android.music.common.D0$a r1 = r1.a()
            Hh.f r3 = r3.j(r0, r1)
            Ah.a r2 = r2.f41152G0
            r2.c(r3)
            return
    }

    public void onEventMainThread(com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent r2) {
            r1 = this;
            Dh.b r2 = r2.a()
            if (r2 == 0) goto L15
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L11
            r2.a(r0, r1)     // Catch: java.lang.Throwable -> L11
            t8.e r1 = r1.f41165q0     // Catch: java.lang.Throwable -> L11
            r2.a(r0, r1)     // Catch: java.lang.Throwable -> L11
            return
        L11:
            r1 = move-exception
            r1.getMessage()
        L15:
            return
    }

    public void onEventMainThread(com.apple.android.music.download.events.ExternalSDCardUnmountedEvent r3) {
            r2 = this;
            boolean r3 = r3.f43048a
            if (r3 == 0) goto L1e
            r3 = 2132018475(0x7f14052b, float:1.9675258E38)
            java.lang.String r3 = r2.getString(r3)
            com.apple.android.music.commerce.fragments.b$c r0 = new com.apple.android.music.commerce.fragments.b$c
            r0.<init>()
            r1 = 2132018476(0x7f14052c, float:1.967526E38)
            java.lang.String r1 = r2.getString(r1)
            r0.f40223a = r1
            r0.f40224b = r3
            r2.l0(r0)
        L1e:
            return
    }

    public void onEventMainThread(com.apple.android.music.download.events.OutOfStorageEvent r3) {
            r2 = this;
            java.lang.String r3 = p202ja.J.a()
            android.content.res.Resources r0 = r2.getResources()
            r1 = 2130903055(0x7f03000f, float:1.7412917E38)
            java.lang.String[] r0 = r0.getStringArray(r1)
            r1 = 1
            r0 = r0[r1]
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L20
            r3 = 2132018309(0x7f140485, float:1.967492E38)
            java.lang.String r3 = r2.getString(r3)
            goto L27
        L20:
            r3 = 2132018308(0x7f140484, float:1.9674919E38)
            java.lang.String r3 = r2.getString(r3)
        L27:
            com.apple.android.music.commerce.fragments.b$c r0 = new com.apple.android.music.commerce.fragments.b$c
            r0.<init>()
            r1 = 2132018310(0x7f140486, float:1.9674923E38)
            java.lang.String r1 = r2.getString(r1)
            r0.f40223a = r1
            r0.f40224b = r3
            r2.l0(r0)
            return
    }

    public void onEventMainThread(com.apple.android.music.download.events.ShowDownloadExplicitDialog r2) {
            r1 = this;
            com.apple.android.music.utils.i r2 = com.apple.android.music.utils.C4153i.f51285a
            com.apple.android.music.utils.i$b r0 = com.apple.android.music.utils.C4153i.b.DOWNLOAD
            r2.getClass()
            com.apple.android.music.utils.C4153i.D(r1, r0)
            return
    }

    public void onEventMainThread(com.apple.android.music.events.ConnectedToCellularEvent r2) {
            r1 = this;
            android.view.ViewGroup r2 = r1.f41169u0
            if (r2 == 0) goto L13
            java.lang.Object r2 = r2.getTag()
            java.lang.String r0 = "NETWORK_ERROR_TAG"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L13
            r1.I0()
        L13:
            return
    }

    public void onEventMainThread(com.apple.android.music.events.ConnectedToWifiEvent r2) {
            r1 = this;
            android.view.ViewGroup r2 = r1.f41169u0
            if (r2 == 0) goto L13
            java.lang.Object r2 = r2.getTag()
            java.lang.String r0 = "NETWORK_ERROR_TAG"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L13
            r1.I0()
        L13:
            return
    }

    public void onEventMainThread(com.apple.android.music.events.FuseCancelSubscriptionEvent r8) {
            r7 = this;
            com.apple.android.music.commerce.fragments.b$e r8 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
            r0 = 2132019960(0x7f140af8, float:1.967827E38)
            java.lang.String r0 = r7.getString(r0)
            r1 = 2132019959(0x7f140af7, float:1.9678268E38)
            java.lang.String r1 = r7.getString(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 1
            r2.<init>(r3)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132017390(0x7f1400ee, float:1.9673057E38)
            java.lang.String r5 = r7.getString(r5)
            r6 = 0
            r4.<init>(r5, r6)
            r2.add(r4)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132018637(0x7f1405cd, float:1.9675586E38)
            java.lang.String r5 = r7.getString(r5)
            com.apple.android.music.common.activity.BaseActivity$c r6 = new com.apple.android.music.common.activity.BaseActivity$c
            r6.<init>(r7)
            r4.<init>(r5, r6)
            com.apple.android.music.commerce.fragments.b$c r4 = I6.P.d(r2, r4)
            r4.f40223a = r0
            r4.f40224b = r1
            r4.f40225c = r2
            r4.f40226d = r3
            if (r8 == 0) goto L47
            r4.f40228f = r8
        L47:
            r7.l0(r4)
            return
    }

    public void onEventMainThread(com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent r10) {
            r9 = this;
            com.apple.android.music.model.notifications.Payload r10 = r10.f43081a
            if (r10 != 0) goto L8
            r9.N0()
            return
        L8:
            java.lang.String r0 = r10.getTitle()
            java.lang.String r1 = r10.getText()
            com.apple.android.music.commerce.fragments.b$e r2 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List r4 = r10.getButtons()
            if (r4 == 0) goto L47
            java.util.List r10 = r10.getButtons()
            java.util.Iterator r10 = r10.iterator()
        L25:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L47
            java.lang.Object r4 = r10.next()
            com.apple.android.music.model.notifications.Button r4 = (com.apple.android.music.model.notifications.Button) r4
            java.lang.String r5 = r4.getTitle()
            java.lang.String r6 = r4.getClientActionDeepLink()
            com.apple.android.music.commerce.fragments.b$d r7 = new com.apple.android.music.commerce.fragments.b$d
            com.apple.android.music.common.activity.v r8 = new com.apple.android.music.common.activity.v
            r8.<init>(r9, r4, r6)
            r7.<init>(r5, r8)
            r3.add(r7)
            goto L25
        L47:
            com.apple.android.music.commerce.fragments.b$c r10 = new com.apple.android.music.commerce.fragments.b$c
            r10.<init>()
            r10.f40223a = r0
            r10.f40224b = r1
            r10.f40225c = r3
            r0 = 1
            r10.f40226d = r0
            if (r2 == 0) goto L59
            r10.f40228f = r2
        L59:
            r9.l0(r10)
            return
    }

    public void onEventMainThread(com.apple.android.music.events.FuseEvictionAlertEvent r1) {
            r0 = this;
            r0.N0()
            return
    }

    public void onEventMainThread(com.apple.android.music.events.FusePUEvent r6) {
            r5 = this;
            java.util.Objects.toString(r6)
            com.apple.android.music.model.notifications.PUPayload r6 = r6.f43082a
            ja.a1 r0 = p202ja.a1.f60659a
            r0.getClass()
            ja.E0 r1 = p202ja.a1.j()
            O2.e$a<java.lang.String> r2 = p202ja.a1.f60670m
            java.lang.String r3 = ""
            java.lang.Object r1 = r1.d(r2, r3)
            java.lang.String r1 = (java.lang.String) r1
            r5.toString()
            java.util.Objects.toString(r6)
            if (r6 == 0) goto L95
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.h()
            if (r2 == 0) goto L95
            if (r1 == 0) goto L95
            java.util.Calendar r1 = java.util.Calendar.getInstance()
            r2 = 1
            int r1 = r1.get(r2)
            int r1 = r1 * 1000
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            r3 = 6
            int r2 = r2.get(r3)
            int r2 = r2 + r1
            r0.getClass()
            ja.E0 r0 = p202ja.a1.j()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r3 = p202ja.a1.l
            java.lang.Object r0 = r0.d(r3, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            ja.E0 r1 = p202ja.a1.j()
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            O2.e$a<java.lang.Integer> r4 = p202ja.a1.f60671n
            java.lang.Object r1 = r1.d(r4, r3)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r2 > r1) goto L70
            if (r0 == 0) goto L95
        L70:
            ja.E0 r0 = p202ja.a1.j()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r0.h(r4, r1)
            r5.toString()
            r6.getPriceChangeSkuId()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "sku_id"
            java.lang.String r6 = r6.getPriceChangeSkuId()
            r0.putString(r1, r6)
            r6 = 2131364077(0x7f0a08ed, float:1.834798E38)
            M9.p.b(r5, r6, r0)
        L95:
            return
    }

    public void onEventMainThread(com.apple.android.music.events.RecentlyPlayedUpdateEvent r1) {
            r0 = this;
            return
    }

    public void onEventMainThread(com.apple.android.music.events.SnackBarEvent r7) {
            r6 = this;
            java.lang.ref.WeakReference<android.view.View$OnClickListener> r0 = r7.f43091f
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.Object r0 = r0.get()
            android.view.View$OnClickListener r0 = (android.view.View.OnClickListener) r0
            goto Ld
        Lc:
            r0 = r1
        Ld:
            java.lang.String r2 = r7.f43087b
            int r3 = r7.f43086a
            W7.d$c r4 = r7.f43089d
            r5 = -1
            if (r0 != 0) goto L43
            if (r4 != 0) goto L43
            if (r3 == 0) goto L32
            android.view.View r6 = r6.y0()
            android.content.Context r7 = W7.d.f24797a
            if (r6 == 0) goto Lda
            android.content.res.Resources r7 = r6.getResources()
            java.lang.CharSequence r7 = r7.getText(r3)
            com.google.android.material.snackbar.Snackbar r6 = W7.d.c(r6, r7, r5)
            r6.l()
            return
        L32:
            android.view.View r6 = r6.y0()
            if (r6 == 0) goto L40
            com.google.android.material.snackbar.Snackbar r6 = W7.d.c(r6, r2, r5)
            r6.l()
            return
        L40:
            android.content.Context r6 = W7.d.f24797a
            return
        L43:
            if (r4 == 0) goto L86
            if (r2 == 0) goto L5a
            android.view.View r6 = r6.y0()
            java.lang.ref.WeakReference<com.google.android.material.snackbar.Snackbar$a> r7 = r7.f43092g
            if (r7 == 0) goto L56
            java.lang.Object r7 = r7.get()
            r1 = r7
            com.google.android.material.snackbar.Snackbar$a r1 = (com.google.android.material.snackbar.Snackbar.a) r1
        L56:
            W7.d.g(r6, r2, r4, r1, r5)
            return
        L5a:
            android.view.View r6 = r6.y0()
            java.lang.ref.WeakReference<com.google.android.material.snackbar.Snackbar$a> r0 = r7.f43092g
            if (r0 == 0) goto L69
            java.lang.Object r0 = r0.get()
            r1 = r0
            com.google.android.material.snackbar.Snackbar$a r1 = (com.google.android.material.snackbar.Snackbar.a) r1
        L69:
            int r7 = r7.f43090e
            int r7 = W7.d.b(r4, r7)
            android.content.Context r0 = W7.d.f24797a
            java.lang.String r0 = r0.getString(r7)
            W7.d.g(r6, r0, r4, r1, r5)
            com.apple.android.music.AppleMusicApplication r6 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r6 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r6 = r6.getResources()
            r6.getResourceEntryName(r7)
            return
        L86:
            android.view.View r6 = r6.y0()
            java.lang.ref.WeakReference<android.view.View$OnClickListener> r0 = r7.f43091f
            if (r0 == 0) goto L95
            java.lang.Object r0 = r0.get()
            android.view.View$OnClickListener r0 = (android.view.View.OnClickListener) r0
            goto L96
        L95:
            r0 = r1
        L96:
            java.lang.ref.WeakReference<com.google.android.material.snackbar.Snackbar$a> r2 = r7.f43092g
            if (r2 == 0) goto La0
            java.lang.Object r1 = r2.get()
            com.google.android.material.snackbar.Snackbar$a r1 = (com.google.android.material.snackbar.Snackbar.a) r1
        La0:
            android.content.Context r2 = W7.d.f24797a
            if (r6 == 0) goto Lda
            android.content.res.Resources r2 = r6.getResources()
            java.lang.CharSequence r2 = r2.getText(r3)
            r3 = 0
            com.google.android.material.snackbar.Snackbar r6 = W7.d.c(r6, r2, r3)
            if (r1 == 0) goto Lb6
            r6.a(r1)
        Lb6:
            int r7 = r7.f43088c
            r6.k(r7, r0)
            com.apple.android.music.utils.F r7 = com.apple.android.music.utils.F.f51085a
            android.content.Context r7 = com.apple.android.music.U.a()
            r0 = 2131099777(0x7f060081, float:1.7811917E38)
            int r7 = r7.getColor(r0)
            com.google.android.material.snackbar.BaseTransientBottomBar$g r0 = r6.f55039i
            android.view.View r0 = r0.getChildAt(r3)
            com.google.android.material.snackbar.SnackbarContentLayout r0 = (com.google.android.material.snackbar.SnackbarContentLayout) r0
            android.widget.Button r0 = r0.getActionView()
            r0.setTextColor(r7)
            r6.l()
        Lda:
            return
    }

    public void onEventMainThread(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1) {
            r0 = this;
            r1.getClass()
            m8.e r0 = p259m8.e.b()
            r0.getClass()
            return
    }

    public void onEventMainThread(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1) {
            r0 = this;
            t8.e r0 = r0.f41165q0
            java.lang.String r1 = r1.f3287a
            r0.d(r1)
            return
    }

    public void onEventMainThread(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r1) {
            r0 = this;
            t8.e r0 = r0.f41165q0
            java.lang.String r1 = r1.f3287a
            r0.d(r1)
            return
    }

    public void onEventMainThread(com.apple.android.music.player.bookkeeper.BookKeeperUpdateEvent r2) {
            r1 = this;
            r0 = 64
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.settings.events.MediaTransferStatusEvent r6) {
            r5 = this;
            boolean r0 = r6.f49123a
            com.apple.android.music.settings.events.MediaTransferStatusEvent$a r6 = r6.f49124b
            if (r0 == 0) goto L1b
            com.apple.android.music.settings.events.MediaTransferStatusEvent$a r5 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.SUCCESS
            if (r6 != r5) goto L1a
            lh.b r5 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r0 = new com.apple.android.music.events.SnackBarEvent
            int r6 = r6.a()
            r0.<init>(r6)
            r5.f(r0)
        L1a:
            return
        L1b:
            int r0 = r6.e()
            java.lang.String r0 = r5.getString(r0)
            int r6 = r6.a()
            java.lang.String r6 = r5.getString(r6)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 1
            r1.<init>(r2)
            com.apple.android.music.commerce.fragments.b$d r2 = new com.apple.android.music.commerce.fragments.b$d
            r3 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r3 = r5.getString(r3)
            r4 = 0
            r2.<init>(r3, r4)
            com.apple.android.music.commerce.fragments.b$c r2 = I6.P.d(r1, r2)
            r2.f40223a = r0
            r2.f40224b = r6
            r2.f40225c = r1
            r5.l0(r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.shows.ShowAgeGateRatingDialog r2) {
            r1 = this;
            ei.g r0 = r2.f50005a
            java.lang.String r2 = r2.f50006b
            com.apple.android.music.utils.C4153i.C(r1, r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.shows.ShowDownloadShowsMoviesRatingDialog r1) {
            r0 = this;
            com.apple.android.music.utils.i r1 = com.apple.android.music.utils.C4153i.f51285a
            com.apple.android.music.utils.i r1 = com.apple.android.music.utils.C4153i.f51285a
            r1.getClass()
            r1 = 1
            com.apple.android.music.utils.C4153i.E(r0, r1)
            return
    }

    @Override // p089e.i, android.app.Activity
    public void onNewIntent(android.content.Intent r3) {
            r2 = this;
            super.onNewIntent(r3)
            java.lang.String r0 = "upNavigation"
            r1 = 0
            boolean r0 = r3.getBooleanExtra(r0, r1)
            if (r0 == 0) goto L10
            r2.j0(r3)
            return
        L10:
            r2.k0(r3)
            return
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(android.view.MenuItem r3) {
            r2 = this;
            boolean r0 = r2.d0()
            if (r0 == 0) goto Lb
            boolean r2 = super.onOptionsItemSelected(r3)
            return r2
        Lb:
            int r0 = r3.getItemId()
            r1 = 2131364276(0x7f0a09b4, float:1.8348384E38)
            if (r0 != r1) goto L1b
            r0 = 2131361932(0x7f0a008c, float:1.834363E38)
            M9.p.a(r2, r0)
            goto L3a
        L1b:
            r1 = 2131362526(0x7f0a02de, float:1.8344835E38)
            if (r0 != r1) goto L27
            r0 = 2131361903(0x7f0a006f, float:1.8343571E38)
            M9.p.a(r2, r0)
            goto L3a
        L27:
            r1 = 2131361951(0x7f0a009f, float:1.8343669E38)
            if (r0 != r1) goto L3a
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r0)
            r1 = 2131362585(0x7f0a0319, float:1.8344955E38)
            M9.p.b(r2, r1, r0)
        L3a:
            boolean r2 = super.onOptionsItemSelected(r3)
            return r2
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onPause() {
            r2 = this;
            super.onPause()
            lh.b r0 = p248lh.b.b()
            boolean r0 = r0.e(r2)
            if (r0 == 0) goto L14
            lh.b r0 = p248lh.b.b()     // Catch: java.lang.Exception -> L14
            r0.l(r2)     // Catch: java.lang.Exception -> L14
        L14:
            gc.d r0 = p144gc.d.d()
            gc.e r0 = r0.f58710a
            if (r0 == 0) goto L2a
            boolean r1 = r0.f58719a     // Catch: java.lang.Exception -> L2a
            if (r1 == 0) goto L2a
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Exception -> L2a
            r2.unregisterReceiver(r0)     // Catch: java.lang.Exception -> L2a
            r2 = 0
            r0.f58719a = r2     // Catch: java.lang.Exception -> L2a
        L2a:
            return
    }

    @Override // android.app.Activity
    public final boolean onPrepareOptionsMenu(android.view.Menu r7) {
            r6 = this;
            boolean r0 = super.onPrepareOptionsMenu(r7)
            r1 = 2131362003(0x7f0a00d3, float:1.8343774E38)
            android.view.MenuItem r1 = r7.findItem(r1)
            r6.f41147B0 = r1
            r2 = 0
            if (r1 == 0) goto L9b
            boolean r1 = com.apple.android.music.utils.f1.j(r6)
            if (r1 == 0) goto L8e
            boolean r1 = p202ja.T0.d()
            if (r1 == 0) goto L8e
            q8.Ef r1 = r6.f41146A0
            r3 = 0
            if (r1 != 0) goto L3e
            android.view.LayoutInflater r1 = r6.getLayoutInflater()
            int r4 = p338q8.Ef.f69887b0
            q8.W2 r4 = androidx.databinding.g.f30585b
            r5 = 2131560337(0x7f0d0791, float:1.8746043E38)
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.ViewDataBinding.w(r1, r5, r3, r2, r4)
            q8.Ef r1 = (p338q8.Ef) r1
            r6.f41146A0 = r1
            com.apple.android.music.common.r r4 = new com.apple.android.music.common.r
            r4.<init>(r6, r3)
            r5 = 95
            r1.j0(r5, r4)
        L3e:
            android.view.MenuItem r1 = r6.f41147B0
            q8.Ef r4 = r6.f41146A0
            android.view.View r4 = r4.f30564d
            r1.setActionView(r4)
            com.apple.android.music.storeapi.model.UserProfile r1 = Xa.c.c()
            M9.t r4 = new M9.t
            r4.<init>()
            r6.f41148C0 = r4
            r4.f12369a = r1
            ja.T0 r1 = p202ja.T0.f60558a
            ja.E0 r1 = p202ja.T0.e()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            O2.e$a<java.lang.Integer> r5 = p202ja.T0.f60566i
            java.lang.Object r1 = r1.d(r5, r4)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            M9.t r4 = r6.f41148C0
            if (r1 == 0) goto L72
            java.lang.String r3 = java.lang.Integer.toString(r1)
        L72:
            r4.setCaption(r3)
            q8.Ef r1 = r6.f41146A0
            if (r1 == 0) goto L9b
            M9.t r1 = r6.f41148C0
            r1.getCaption()
            q8.Ef r1 = r6.f41146A0
            M9.t r3 = r6.f41148C0
            r1.o0(r3)
            q8.Ef r1 = r6.f41146A0
            r1.notifyChange()
            p202ja.T0.n(r2)
            goto L9b
        L8e:
            android.view.MenuItem r1 = r6.f41147B0
            boolean r1 = r1.isVisible()
            if (r1 == 0) goto L9b
            android.view.MenuItem r1 = r6.f41147B0
            r1.setVisible(r2)
        L9b:
            r1 = 2131361951(0x7f0a009f, float:1.8343669E38)
            android.view.MenuItem r7 = r7.findItem(r1)
            r6.f41149D0 = r7
            java.util.Objects.toString(r7)
            if (r7 == 0) goto Led
            r1 = 2131231960(0x7f0804d8, float:1.8080016E38)
            w5.d r1 = p451w5.d.a(r6, r1)
            r7.setIcon(r1)
            boolean r3 = com.apple.android.music.download.controller.a.l()
            boolean r4 = r7.isVisible()
            if (r4 == 0) goto Lcc
            if (r3 != 0) goto Lcc
            boolean r6 = r1.isRunning()
            if (r6 == 0) goto Lc8
            r1.stop()
        Lc8:
            r7.setVisible(r2)
            return r0
        Lcc:
            if (r3 == 0) goto Led
            boolean r2 = r7.isVisible()
            if (r2 != 0) goto Ld8
            r2 = 1
            r7.setVisible(r2)
        Ld8:
            r1.isRunning()
            boolean r7 = r1.isRunning()
            if (r7 != 0) goto Led
            android.os.Handler r7 = r6.f41170v0
            com.apple.android.music.common.activity.m r2 = new com.apple.android.music.common.activity.m
            r2.<init>(r6, r1)
            r3 = 500(0x1f4, double:2.47E-321)
            r7.postDelayed(r2, r3)
        Led:
            return r0
    }

    @Override // android.app.Activity
    public void onRestart() {
            r2 = this;
            super.onRestart()
            int r0 = p212k.f.f61552b
            int r1 = r2.f41153H0
            if (r0 == r1) goto Lc
            r2.recreate()
        Lc:
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onResume() {
            r5 = this;
            r0 = 0
            super.onResume()
            lh.b r1 = p248lh.b.b()
            boolean r1 = r1.e(r5)
            if (r1 != 0) goto L15
            lh.b r1 = p248lh.b.b()
            r1.j(r0, r5, r0)
        L15:
            com.apple.android.music.download.controller.a.q(r5)
            gc.d r1 = p144gc.d.d()
            gc.e r1 = r1.f58710a
            r2 = 1
            r1.f58719a = r2
            android.content.Context r2 = r5.getApplicationContext()
            android.content.IntentFilter r3 = new android.content.IntentFilter
            java.lang.String r4 = "android.net.conn.CONNECTIVITY_CHANGE"
            r3.<init>(r4)
            r2.registerReceiver(r1, r3)
            com.apple.android.music.common.activity.j r1 = new com.apple.android.music.common.activity.j
            r1.<init>(r5, r0)
            java.lang.String r5 = "BaseActivity"
            com.apple.android.music.utils.H.b(r5, r1)
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionEnded(p060ce.AbstractC3209i r1, int r2) {
            r0 = this;
            r1 = 0
            r0.f41172x0 = r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionEnding(p060ce.AbstractC3209i r1) {
            r0 = this;
            r1 = 0
            r0.f41172x0 = r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionResumeFailed(p060ce.AbstractC3209i r1, int r2) {
            r0 = this;
            r1 = 0
            r0.f41172x0 = r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionResumed(p060ce.AbstractC3209i r1, boolean r2) {
            r0 = this;
            r1 = 1
            r0.f41172x0 = r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionResuming(p060ce.AbstractC3209i r1, java.lang.String r2) {
            r0 = this;
            r1 = 1
            r0.f41172x0 = r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionStartFailed(p060ce.AbstractC3209i r1, int r2) {
            r0 = this;
            r1 = 0
            r0.f41172x0 = r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionStarted(p060ce.AbstractC3209i r1, java.lang.String r2) {
            r0 = this;
            r1 = 1
            r0.f41172x0 = r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionStarting(p060ce.AbstractC3209i r1) {
            r0 = this;
            r1 = 1
            r0.f41172x0 = r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionSuspended(p060ce.AbstractC3209i r1, int r2) {
            r0 = this;
            r1 = 0
            r0.f41172x0 = r1
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStart() {
            r2 = this;
            super.onStart()
            r2.invalidateOptionsMenu()
            android.view.ViewGroup r0 = r2.f41169u0
            if (r0 == 0) goto L19
            java.lang.Object r0 = r0.getTag()
            java.lang.String r1 = "NETWORK_ERROR_TAG"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L19
            r2.I0()
        L19:
            N8.d r0 = new N8.d
            r0.<init>()
            r2.f41173y0 = r0
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            r0.T(r2)
            boolean r0 = r2.f41171w0
            if (r0 == 0) goto L2d
            r0 = 0
            r2.W0(r0)
        L2d:
            r2.E0()
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStop() {
            r2 = this;
            super.onStop()
            com.apple.android.music.download.controller.a.u(r2)
            boolean r0 = r2.isMetricEnabled()
            if (r0 == 0) goto L11
            N8.d r0 = r2.f41173y0
            com.apple.android.music.metrics.b.B(r2, r0)
        L11:
            android.os.Handler r0 = r2.f41170v0
            if (r0 == 0) goto L19
            r1 = 0
            r0.removeCallbacks(r1)
        L19:
            android.view.Menu r0 = r2.f41150E0
            if (r0 == 0) goto L32
            android.view.MenuItem r0 = r2.f41149D0
            if (r0 == 0) goto L32
            boolean r0 = r0.isVisible()
            if (r0 == 0) goto L32
            android.view.MenuItem r2 = r2.f41149D0
            android.graphics.drawable.Drawable r2 = r2.getIcon()
            w5.d r2 = (p451w5.d) r2
            r2.stop()
        L32:
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public final void q0(com.apple.android.music.utils.K0 r5) {
            r4 = this;
            Ck.I r0 = new Ck.I
            r1 = 3
            r0.<init>(r4, r1, r5)
            lb.b r5 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r5 = r5.d()
            androidx.lifecycle.x r1 = E.a.g(r4)
            bb.a r2 = new bb.a
            r2.<init>(r0, r4)
            com.apple.android.music.commerce.activities.h r3 = new com.apple.android.music.commerce.activities.h
            r3.<init>(r0, r4)
            r5.awaitBagConfigWithTimeout(r1, r2, r3)
            return
    }

    @Override // com.apple.android.music.common.R0.a
    public final boolean r() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.P0
    public boolean useWidescreenLayout() {
            r0 = this;
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            return r0
    }

    @Override // com.apple.android.music.common.R0.a
    public final boolean v() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void v0() {
            r7 = this;
            boolean r0 = r7 instanceof com.apple.android.music.common.MainContentActivity
            r1 = 2131364595(0x7f0a0af3, float:1.8349032E38)
            android.view.View r1 = r7.findViewById(r1)
            androidx.appcompat.widget.Toolbar r1 = (androidx.appcompat.widget.Toolbar) r1
            r7.f41166r0 = r1
            if (r1 != 0) goto L1a
            r1 = 2131363658(0x7f0a074a, float:1.8347131E38)
            android.view.View r1 = r7.findViewById(r1)
            androidx.appcompat.widget.Toolbar r1 = (androidx.appcompat.widget.Toolbar) r1
            r7.f41166r0 = r1
        L1a:
            r1 = 2131364596(0x7f0a0af4, float:1.8349034E38)
            android.view.View r1 = r7.findViewById(r1)
            r7.f41167s0 = r1
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            android.view.View r1 = r7.findViewById(r1)
            r7.f41168t0 = r1
            androidx.appcompat.widget.Toolbar r1 = r7.f41166r0
            if (r1 != 0) goto L32
            goto La7
        L32:
            r2 = 2131363657(0x7f0a0749, float:1.834713E38)
            android.view.View r1 = r1.findViewById(r2)
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            androidx.appcompat.widget.Toolbar r1 = r7.f41166r0
            r2 = 2131362277(0x7f0a01e5, float:1.834433E38)
            android.view.View r1 = r1.findViewById(r2)
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            androidx.appcompat.widget.Toolbar r1 = r7.f41166r0
            k.f r2 = r7.O()
            k.h r2 = (p212k.h) r2
            java.lang.Object r3 = r2.f61600k
            boolean r4 = r3 instanceof android.app.Activity
            r5 = 1
            if (r4 != 0) goto L56
            goto L90
        L56:
            r2.G()
            k.a r4 = r2.f61580L
            boolean r6 = r4 instanceof p212k.y
            if (r6 != 0) goto La8
            r6 = 0
            r2.f61581M = r6
            if (r4 == 0) goto L67
            r4.h()
        L67:
            r2.f61580L = r6
            if (r1 == 0) goto L89
            k.v r4 = new k.v
            if (r3 == 0) goto L76
            android.app.Activity r3 = (android.app.Activity) r3
            java.lang.CharSequence r3 = r3.getTitle()
            goto L78
        L76:
            java.lang.CharSequence r3 = r2.f61582Q
        L78:
            k.h$h r6 = r2.f61616y
            r4.<init>(r1, r3, r6)
            r2.f61580L = r4
            k.h$h r3 = r2.f61616y
            k.v$e r4 = r4.f61675c
            r3.f61625b = r4
            r1.setBackInvokedCallbackEnabled(r5)
            goto L8d
        L89:
            k.h$h r1 = r2.f61616y
            r1.f61625b = r6
        L8d:
            r2.h()
        L90:
            k.a r1 = r7.P()
            if (r1 == 0) goto La7
            r0 = r0 ^ r5
            r1.t(r0)
            r1.m(r0)
            r1.n(r0)
            r0 = 0
            r1.o(r0)
            com.apple.android.music.utils.f1.d(r7)
        La7:
            return
        La8:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead."
            r7.<init>(r0)
            throw r7
    }

    public int w0() {
            r0 = this;
            r0 = 2131689482(0x7f0f000a, float:1.900798E38)
            return r0
    }

    public java.lang.String x0() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    public android.view.View y0() {
            r1 = this;
            r0 = 2131362493(0x7f0a02bd, float:1.8344768E38)
            android.view.View r1 = r1.findViewById(r0)
            return r1
    }

    public final void z0(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "key_close_goto_url"
            if (r5 != 0) goto L6
            goto L79
        L6:
            r1 = 0
            boolean r2 = r5.equals(r0)
            if (r2 != 0) goto L7a
            java.lang.String r0 = "key_needs_family_setup"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L16
            goto L79
        L16:
            ja.a1 r5 = p202ja.a1.f60659a
            r5.getClass()
            ja.E0 r5 = p202ja.a1.j()
            O2.e$a<java.lang.String> r0 = p202ja.a1.f60677t
            java.lang.String r2 = ""
            java.lang.Object r5 = r5.d(r0, r2)
            java.lang.String r5 = (java.lang.String) r5
            int r0 = r5.length()
            if (r0 != 0) goto L31
            r5 = r1
            goto L4b
        L31:
            com.google.gson.Gson r0 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L3f
            r0.<init>()     // Catch: java.lang.Throwable -> L3f
            java.lang.Class<com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily> r2 = com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily.class
            java.lang.Object r5 = r0.fromJson(r5, r2)     // Catch: java.lang.Throwable -> L3f
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r5 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily) r5     // Catch: java.lang.Throwable -> L3f
            goto L44
        L3f:
            r5 = move-exception
            ai.q$a r5 = p020ai.r.a(r5)
        L44:
            boolean r0 = r5 instanceof ai.q.a
            if (r0 == 0) goto L49
            r5 = r1
        L49:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r5 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily) r5
        L4b:
            if (r5 == 0) goto L79
            ja.a1 r0 = p202ja.a1.f60659a
            r0.getClass()
            ja.E0 r0 = p202ja.a1.j()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r3 = p202ja.a1.f60680x
            java.lang.Object r0 = r0.d(r3, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L79
            boolean r5 = r5.getHasFamily()
            if (r5 != 0) goto L73
            r5 = 2131362769(0x7f0a03d1, float:1.8345328E38)
            M9.p.b(r4, r5, r1)
            goto L79
        L73:
            r5 = 2131362764(0x7f0a03cc, float:1.8345318E38)
            M9.p.b(r4, r5, r1)
        L79:
            return
        L7a:
            android.content.Intent r5 = r4.f41151F0
            java.lang.String r5 = r5.getStringExtra(r0)
            android.net.Uri r5 = android.net.Uri.parse(r5)
            android.content.Intent r0 = r4.f41151F0
            java.lang.String r2 = "key_close_goto_url_internal"
            r3 = 1
            boolean r0 = r0.getBooleanExtra(r2, r3)
            if (r0 == 0) goto La0
            r0 = 0
            M9.s$a r5 = com.apple.android.music.utils.c1.a(r4, r5, r0)
            boolean r2 = M9.s.a(r4, r5)
            if (r2 != 0) goto Lb4
            android.content.Intent r5 = r5.f12368b
            r4.s0(r5, r0)
            goto Lb4
        La0:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r2 = "android.intent.action.VIEW"
            r0.<init>(r2, r5)
            android.content.pm.PackageManager r5 = r4.getPackageManager()
            android.content.ComponentName r5 = r0.resolveActivity(r5)
            if (r5 == 0) goto Lb4
            r4.startActivity(r0)
        Lb4:
            r4.f41151F0 = r1
            return
    }
}
