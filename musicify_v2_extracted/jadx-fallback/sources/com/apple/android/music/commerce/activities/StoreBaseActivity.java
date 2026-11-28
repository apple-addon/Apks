package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StoreBaseActivity extends com.apple.android.music.commerce.activities.p implements com.apple.android.music.commerce.fragments.InterfaceC3369c {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f39972n0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public com.apple.android.music.utils.J0 f39973j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public java.lang.String f39974k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final androidx.lifecycle.K<G7.a> f39975l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final com.apple.android.music.commerce.activities.StoreBaseActivity.a f39976m0;


    /* JADX INFO: compiled from: MusicApp */
    public class a extends p089e.t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.activities.StoreBaseActivity f39977d;

        public a(com.apple.android.music.commerce.activities.StoreBaseActivity r1) {
                r0 = this;
                r0.f39977d = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p089e.t
        public final void b() {
                r2 = this;
                com.apple.android.music.commerce.activities.StoreBaseActivity r0 = r2.f39977d
                androidx.fragment.app.H r1 = r0.M()
                boolean r1 = r1.Q()
                if (r1 == 0) goto Lf
                int r2 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
                return
            Lf:
                boolean r1 = r0.e0()
                r2.f(r1)
                int r2 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
                if (r1 != 0) goto L23
                boolean r2 = r0.isFinishing()
                if (r2 != 0) goto L23
                r0.onBackPressed()
            L23:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f39978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.activities.StoreBaseActivity f39979b;

        public b(com.apple.android.music.commerce.activities.StoreBaseActivity r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f39979b = r1
                r0.f39978a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                com.apple.android.music.commerce.activities.StoreBaseActivity r0 = r1.f39979b
                com.apple.android.music.common.views.Loader r0 = r0.c0()
                if (r0 == 0) goto L14
                boolean r1 = r1.f39978a
                if (r1 == 0) goto L11
                r1 = 1
                r0.e(r1)
                return
            L11:
                r0.b()
            L14:
                return
        }
    }

    public StoreBaseActivity() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.commerce.activities.StoreBaseActivity$1 r0 = new com.apple.android.music.commerce.activities.StoreBaseActivity$1
            r0.<init>(r1)
            r1.f39975l0 = r0
            com.apple.android.music.commerce.activities.StoreBaseActivity$a r0 = new com.apple.android.music.commerce.activities.StoreBaseActivity$a
            r0.<init>(r1)
            r1.f39976m0 = r0
            return
    }

    public final void Z() {
            r2 = this;
            androidx.fragment.app.H r0 = r2.M()
            java.lang.String r1 = "StorePageFragment"
            androidx.fragment.app.o r0 = r0.E(r1)
            androidx.fragment.app.DialogFragment r0 = (androidx.fragment.app.DialogFragment) r0
            if (r0 == 0) goto L11
            com.apple.android.music.utils.ExtensionsKt.w(r0)
        L11:
            androidx.fragment.app.H r0 = r2.M()
            r1 = 2131362558(0x7f0a02fe, float:1.83449E38)
            androidx.fragment.app.o r0 = r0.D(r1)
            if (r0 == 0) goto L43
            boolean r1 = r0 instanceof com.apple.android.music.commerce.fragments.AbstractC3382p
            if (r1 == 0) goto L43
            androidx.fragment.app.H r1 = r2.M()
            boolean r1 = r1.Q()
            if (r1 == 0) goto L2d
            goto L43
        L2d:
            r0.toString()
            androidx.fragment.app.H r2 = r2.M()
            r2.getClass()
            androidx.fragment.app.a r1 = new androidx.fragment.app.a
            r1.<init>(r2)
            r1.m(r0)
            r2 = 0
            r1.h(r2)
        L43:
            return
    }

    public final void a0(com.apple.android.music.commerce.activities.StoreBaseActivity r4, p308oi.l r5) {
            r3 = this;
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 != 0) goto L27
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            androidx.lifecycle.x r1 = E.a.g(r3)
            com.apple.android.music.commerce.activities.f r2 = new com.apple.android.music.commerce.activities.f
            r2.<init>(r3, r4, r5)
            com.apple.android.music.commerce.activities.g r4 = new com.apple.android.music.commerce.activities.g
            r4.<init>(r3, r5)
            r0.awaitBagConfigWithTimeout(r1, r2, r4)
            return
        L27:
            A3.a r4 = new A3.a
            r0 = 3
            r4.<init>(r5, r0)
            r3.runOnUiThread(r4)
            return
    }

    public int[] b0() {
            r0 = this;
            r0 = 0
            int[] r0 = new int[]{r0, r0, r0, r0}
            return r0
    }

    public com.apple.android.music.common.views.Loader c0() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean d0() {
            r2 = this;
            androidx.fragment.app.H r0 = r2.M()
            java.lang.String r1 = "StorePageFragment"
            androidx.fragment.app.o r0 = r0.E(r1)
            if (r0 == 0) goto L1a
            androidx.fragment.app.H r0 = r2.M()
            androidx.fragment.app.o r0 = r0.E(r1)
            boolean r0 = r0.isVisible()
            if (r0 != 0) goto L34
        L1a:
            androidx.fragment.app.H r0 = r2.M()
            java.lang.String r1 = "AccountCreationFragment"
            androidx.fragment.app.o r0 = r0.E(r1)
            if (r0 == 0) goto L36
            androidx.fragment.app.H r2 = r2.M()
            androidx.fragment.app.o r2 = r2.E(r1)
            boolean r2 = r2.isVisible()
            if (r2 == 0) goto L36
        L34:
            r2 = 1
            return r2
        L36:
            r2 = 0
            return r2
    }

    public boolean e0() {
            r0 = this;
            r0.toString()
            r0 = 0
            return r0
    }

    public void f0() {
            r0 = this;
            return
    }

    @Override // android.app.Activity
    public final void finish() {
            r1 = this;
            r0 = 0
            r1.j0(r0)
            super.finish()
            return
    }

    @java.lang.Deprecated
    public void g0(com.apple.android.music.storeapi.model.Error r9) {
            r8 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r9 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            s9.c r9 = r9.getMediaApiSharedPreferences$SV_MediaApi_release()
            java.lang.String r0 = "mediaApiSharedPreferences"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "MediaApiTokenProviderImpl"
            Gj.r.h(r0)
            java.lang.String r0 = "musicAndroid"
            java.lang.String r1 = ""
            r9.b(r0, r1)
            boolean r9 = r8.isFinishing()
            if (r9 != 0) goto L93
            Qb.a r9 = Qb.a.f15781a
            r9.getClass()
            Qb.a.k()
            r8.d0()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Show Login Dialog: Is Account Unlinked? "
            r9.<init>(r0)
            boolean r0 = Qb.a.k()
            r9.append(r0)
            java.lang.String r0 = " / "
            r9.append(r0)
            boolean r0 = r8.d0()
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            java.lang.String r0 = "StoreBaseActivity"
            r1 = 0
            R6.b.f(r0, r9, r1)
            boolean r9 = r8.d0()
            if (r9 != 0) goto L78
            boolean r9 = Qb.a.k()
            if (r9 == 0) goto L78
            com.apple.android.music.utils.J0 r9 = r8.f39973j0
            r9.getClass()
            r6 = 0
            r7 = 0
            java.lang.String r3 = "carrierAccountLinking"
            java.lang.String r4 = "upsell"
            r5 = 0
            r2 = r8
            android.content.Intent r8 = com.apple.android.music.utils.J0.e(r2, r3, r4, r5, r6, r7)
            android.content.Intent[] r8 = new android.content.Intent[]{r8}
            com.apple.android.music.commerce.activities.e r9 = new com.apple.android.music.commerce.activities.e
            r0 = 1001(0x3e9, float:1.403E-42)
            r9.<init>(r2, r8, r0, r1)
            r2.a0(r2, r9)
            return
        L78:
            r2 = r8
            boolean r8 = r2.d0()
            if (r8 != 0) goto L93
            O4.x r8 = new O4.x
            r9 = 5
            r8.<init>(r9)
            androidx.lifecycle.x r9 = E.a.g(r2)
            com.apple.android.music.commerce.activities.n r0 = new com.apple.android.music.commerce.activities.n
            r1 = 0
            r0.<init>(r8, r1)
            r8 = 3
            Nj.C1699g.c(r9, r1, r1, r0, r8)
        L93:
            return
    }

    public void h0(I7.b r1) {
            r0 = this;
            return
    }

    public final void i0(G7.a r7) {
            r6 = this;
            r7.toString()
            java.lang.String r0 = r7.f5069c
            boolean r1 = r7.f5068b
            if (r1 == 0) goto L24
            android.content.Intent r7 = new android.content.Intent
            java.lang.Class<com.apple.android.music.commerce.activities.ChromeTabsActivity> r1 = com.apple.android.music.commerce.activities.ChromeTabsActivity.class
            r7.<init>(r6, r1)
            java.lang.String r1 = "original_url"
            r7.putExtra(r1, r0)
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r7.setFlags(r0)
            r0 = 1006(0x3ee, float:1.41E-42)
            r6.startActivityForResult(r7, r0)
            r7 = 0
            r6.o0(r7)
            return
        L24:
            if (r0 == 0) goto L2f
            java.lang.String r1 = "manageSubscriptions"
            boolean r1 = r0.contains(r1)
            if (r1 == 0) goto L2f
            return
        L2f:
            r1 = 1
            r6.o0(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r2 = "SOAPAction"
            java.lang.String r3 = "ValidateMobile"
            r1.put(r2, r3)
            java.lang.String r2 = "Content-Type"
            java.lang.String r3 = "text/xml; charset=utf-8"
            r1.put(r2, r3)
            java.lang.String r2 = "url"
            kotlin.jvm.internal.l.g(r0, r2)
            androidx.car.app.m r2 = new androidx.car.app.m
            r2.<init>(r0, r1)
            Mh.a r1 = new Mh.a
            r1.<init>(r2)
            zh.l r2 = p502yh.a.a()
            Mh.m r1 = r1.i(r2)
            com.apple.android.music.commerce.activities.i r2 = new com.apple.android.music.commerce.activities.i
            r2.<init>(r6, r0)
            com.apple.android.music.common.D0 r3 = new com.apple.android.music.common.D0
            r3.<init>()
            Od.k r4 = new Od.k
            r5 = 2
            r4.<init>(r6, r7, r0, r5)
            r3.f40435a = r4
            com.apple.android.music.common.D0$a r6 = r3.a()
            r1.j(r2, r6)
            return
    }

    public final void j0(android.content.Intent r4) {
            r3 = this;
            if (r4 != 0) goto L6
            android.content.Intent r4 = r3.getIntent()
        L6:
            java.lang.String r0 = "finishEnterTransition"
            boolean r1 = r4.hasExtra(r0)
            if (r1 == 0) goto L20
            java.lang.String r1 = "finishExitTransition"
            boolean r2 = r4.hasExtra(r1)
            if (r2 == 0) goto L20
            r2 = 0
            int r0 = r4.getIntExtra(r0, r2)
            int r4 = r4.getIntExtra(r1, r2)
            goto L2e
        L20:
            int[] r4 = r3.b0()
            r0 = 2
            r0 = r4[r0]
            int[] r4 = r3.b0()
            r1 = 3
            r4 = r4[r1]
        L2e:
            if (r0 < 0) goto L35
            if (r4 < 0) goto L35
            r3.overridePendingTransition(r0, r4)
        L35:
            return
    }

    public final void k0(android.content.Intent r5) {
            r4 = this;
            java.lang.String r0 = "startEnterTransition"
            boolean r1 = r5.hasExtra(r0)
            r2 = 0
            if (r1 == 0) goto L1a
            java.lang.String r1 = "startExitTransition"
            boolean r3 = r5.hasExtra(r1)
            if (r3 == 0) goto L1a
            int r0 = r5.getIntExtra(r0, r2)
            int r5 = r5.getIntExtra(r1, r2)
            goto L30
        L1a:
            java.lang.String r5 = r5.getAction()
            if (r5 == 0) goto L23
            r0 = -1
            r5 = r0
            goto L30
        L23:
            int[] r5 = r4.b0()
            r0 = r5[r2]
            int[] r5 = r4.b0()
            r1 = 1
            r5 = r5[r1]
        L30:
            if (r0 < 0) goto L37
            if (r5 < 0) goto L37
            r4.overridePendingTransition(r0, r5)
        L37:
            return
    }

    public void l0(com.apple.android.music.commerce.fragments.C3368b.c r2) {
            r1 = this;
            boolean r0 = r1.isFinishing()
            if (r0 != 0) goto L13
            com.apple.android.music.commerce.fragments.b r2 = r2.a()
            androidx.fragment.app.H r1 = r1.M()
            java.lang.String r0 = "b"
            r2.show(r1, r0)
        L13:
            return
    }

    public final void n0(java.lang.String r2, java.util.ArrayList r3, java.lang.String r4) {
            r1 = this;
            com.apple.android.music.commerce.fragments.b$c r0 = new com.apple.android.music.commerce.fragments.b$c
            r0.<init>()
            r0.f40223a = r2
            r0.f40224b = r4
            r0.f40225c = r3
            r2 = 1
            r0.f40226d = r2
            r1.l0(r0)
            return
    }

    public final void o0(boolean r2) {
            r1 = this;
            com.apple.android.music.commerce.activities.StoreBaseActivity$b r0 = new com.apple.android.music.commerce.activities.StoreBaseActivity$b
            r0.<init>(r1, r2)
            r1.runOnUiThread(r0)
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public void onActivityResult(int r5, int r6, android.content.Intent r7) {
            r4 = this;
            if (r7 == 0) goto L13
            java.lang.String r0 = "key_terms_result"
            boolean r0 = r7.hasExtra(r0)
            if (r0 == 0) goto L13
            java.lang.String r0 = "key_terms_result_details"
            r7.getStringExtra(r0)
            super.onActivityResult(r5, r6, r7)
            goto L47
        L13:
            r0 = 1003(0x3eb, float:1.406E-42)
            r1 = 0
            if (r5 != r0) goto L1f
            r0 = -1
            if (r6 != r0) goto L1f
            r4.o0(r1)
            goto L47
        L1f:
            if (r7 == 0) goto L47
            java.lang.String r0 = "navigate_to_home"
            boolean r0 = r7.getBooleanExtra(r0, r1)
            if (r0 == 0) goto L47
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r4.getBaseContext()
            java.lang.Class<com.apple.android.music.common.MainActivity> r2 = com.apple.android.music.common.MainActivity.class
            r0.<init>(r1, r2)
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "intent_destination_id"
            r3 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r1.putInt(r2, r3)
            r0.putExtras(r1)
            r4.startActivity(r0)
        L47:
            super.onActivityResult(r5, r6, r7)
            return
    }

    @Override // com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            com.apple.android.music.utils.J0 r2 = new com.apple.android.music.utils.J0
            r2.<init>()
            r1.f39973j0 = r2
            e.y r2 = r1.m0()
            com.apple.android.music.commerce.activities.StoreBaseActivity$a r0 = r1.f39976m0
            r2.a(r1, r0)
            return
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStart() {
            r3 = this;
            super.onStart()
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r0 = com.apple.android.music.utils.StoreListener.f51171a
            androidx.lifecycle.K<G7.a> r1 = r3.f39975l0
            r0.observe(r3, r1)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.storeapi.model.Error> r0 = com.apple.android.music.utils.StoreListener.f51173c
            com.apple.android.music.commerce.activities.j r1 = new com.apple.android.music.commerce.activities.j
            r2 = 0
            r1.<init>(r3, r2)
            r0.observe(r3, r1)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener$c> r0 = com.apple.android.music.utils.StoreListener.f51177g
            com.apple.android.music.commerce.activities.k r1 = new com.apple.android.music.commerce.activities.k
            r1.<init>(r3)
            r0.observe(r3, r1)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener$b> r0 = com.apple.android.music.utils.StoreListener.f51172b
            com.apple.android.music.commerce.activities.l r1 = new com.apple.android.music.commerce.activities.l
            r2 = 0
            r1.<init>(r3, r2)
            r0.observe(r3, r1)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<I7.b> r0 = com.apple.android.music.utils.StoreListener.f51178h
            com.apple.android.music.collection.mediaapi.viewmodel.u r1 = new com.apple.android.music.collection.mediaapi.viewmodel.u
            r2 = 1
            r1.<init>(r3, r2)
            r0.observe(r3, r1)
            return
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStop() {
            r3 = this;
            androidx.fragment.app.H r0 = r3.M()
            if (r0 == 0) goto L45
            androidx.fragment.app.H r0 = r3.M()
            int r0 = r0.H()
            if (r0 <= 0) goto L45
            androidx.fragment.app.H r0 = r3.M()
            androidx.fragment.app.H r1 = r3.M()
            int r1 = r1.H()
            int r1 = r1 + (-1)
            java.util.ArrayList<androidx.fragment.app.a> r0 = r0.f30884d
            java.lang.Object r0 = r0.get(r1)
            androidx.fragment.app.G$k r0 = (androidx.fragment.app.G.k) r0
            if (r0 == 0) goto L45
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r0.getName()
            r1.append(r2)
            java.lang.String r2 = ", "
            r1.append(r2)
            int r0 = r0.getId()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto L46
        L45:
            r0 = 0
        L46:
            super.onStop()     // Catch: java.lang.IllegalStateException -> L4a
            goto L64
        L4a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = ": "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            r1 = 0
            java.lang.String r2 = "IllegalStateEx_OnStop"
            p080dc.c.d(r2, r0, r1)
        L64:
            com.apple.android.music.utils.StoreListener.a(r3)
            return
    }

    public final void p0(android.os.Bundle r4) {
            r3 = this;
            boolean r0 = r3.isFinishing()
            if (r0 != 0) goto L2e
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            Qb.a.k()
            g7.b$a r0 = g7.b.a.ORGANIC
            boolean r1 = Qb.a.k()
            if (r1 == 0) goto L18
            g7.b$a r0 = g7.b.a.CARRIER
        L18:
            java.lang.String r1 = "dialogContext"
            kotlin.jvm.internal.l.g(r0, r1)
            r3.toString()
            androidx.lifecycle.x r3 = E.a.g(r3)
            com.apple.android.music.commerce.activities.o r1 = new com.apple.android.music.commerce.activities.o
            r2 = 0
            r1.<init>(r0, r4, r2)
            r4 = 3
            Nj.C1699g.c(r3, r2, r2, r1, r4)
        L2e:
            return
    }

    public void q0(com.apple.android.music.utils.K0 r1) {
            r0 = this;
            return
    }

    public final void r0(java.lang.String r3, boolean r4, java.util.HashMap<java.lang.String, java.lang.String> r5) {
            r2 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a$b> r0 = com.apple.android.music.utils.StoreListener.f51174d
            r0.hasActiveObservers()
            boolean r1 = r0.hasActiveObservers()
            if (r1 == 0) goto L1b
            G7.a$b r2 = new G7.a$b
            r2.<init>()
            r2.f5073a = r3
            r2.f5074b = r5
            r0.hasActiveObservers()
            r0.postEvent(r2)
            return
        L1b:
            r5 = 0
            r2.o0(r5)
            androidx.fragment.app.H r0 = r2.M()
            boolean r0 = r0.Q()
            if (r0 != 0) goto L5b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "startActivityForHtmlContent: storepage with url "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StoreBaseActivity"
            R6.b.f(r1, r0, r5)
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r0 = "url"
            r5.putString(r0, r3)
            if (r4 == 0) goto L4e
            java.lang.String r3 = "head_error"
            r4 = 1
            r5.putBoolean(r3, r4)
        L4e:
            java.lang.String r3 = "fragment_requestcode"
            r4 = 1003(0x3eb, float:1.406E-42)
            r5.putInt(r3, r4)
            r3 = 2131364443(0x7f0a0a5b, float:1.8348723E38)
            M9.p.b(r2, r3, r5)
        L5b:
            return
    }

    public final void s0(android.content.Intent r3, int r4) {
            r2 = this;
            android.content.Intent[] r3 = new android.content.Intent[]{r3}
            com.apple.android.music.commerce.activities.e r0 = new com.apple.android.music.commerce.activities.e
            r1 = 1
            r0.<init>(r2, r3, r4, r1)
            r2.a0(r2, r0)
            return
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(android.content.Intent r1) {
            r0 = this;
            super.startActivity(r1)
            r0.k0(r1)
            return
    }

    @Override // p089e.i, android.app.Activity
    public void startActivityForResult(android.content.Intent r1, int r2) {
            r0 = this;
            super.startActivityForResult(r1, r2)
            r0.k0(r1)
            return
    }
}
