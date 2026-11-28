package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/common/MainActivity;", "Lcom/apple/android/music/common/activity/TopNavigationActivity;", "Lcom/apple/android/music/mli/MLIViewModel$a;", "<init>", "()V", "Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;", "event", "", "onEventMainThread", "(Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainActivity extends com.apple.android.music.common.activity.TopNavigationActivity implements com.apple.android.music.mli.MLIViewModel.a {

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final /* synthetic */ int f40503n1 = 0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f40504b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public p338q8.S f40505c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public com.apple.android.music.common.T f40506d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40507e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40508f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40509g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40510h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40511i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public android.net.ConnectivityManager f40512j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public Nj.J0 f40513k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public Nj.J0 f40514l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public final p020ai.t f40515m1;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40516a = null;

        static {
                t8.d[] r0 = p398t8.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                t8.d r1 = p398t8.d.SERVICE_DOWNLOAD_START     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                t8.d r1 = p398t8.d.SERVICE_DOWNLOADING     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                t8.d r1 = p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                t8.d r1 = p398t8.d.SERVICE_COMPLETE_ALL     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                t8.d r1 = p398t8.d.SERVICE_CANCEL_ALL     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                t8.d r1 = p398t8.d.SERVICE_OUT_OF_STORAGE     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.music.common.MainActivity.a.f40516a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivity$onCreate$2", f = "MainActivity.kt", l = {193}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40518b;

        public b(com.apple.android.music.common.MainActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.MainActivity.b> r2) {
                r0 = this;
                r0.f40518b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.MainActivity$b r1 = new com.apple.android.music.common.MainActivity$b
                com.apple.android.music.common.MainActivity r0 = r0.f40518b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.MainActivity$b r0 = (com.apple.android.music.common.MainActivity.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f40517a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L23
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                r5.f40517a = r2
                r3 = 10000(0x2710, double:4.9407E-320)
                java.lang.Object r6 = Nj.S.b(r3, r5)
                if (r6 != r0) goto L23
                return r0
            L23:
                com.apple.android.music.common.MainActivity r5 = r5.f40518b
                r5.f40504b1 = r2
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.internal.NavigationMenuView f40519a;

        public c(com.google.android.material.internal.NavigationMenuView r1) {
                r0 = this;
                r0.<init>()
                r0.f40519a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                com.google.android.material.internal.NavigationMenuView r0 = r0.f40519a
                android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
                if (r2 == 0) goto L17
                android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
                int r1 = r1.getHeight()
                r2.bottomMargin = r1
                r0.setLayoutParams(r2)
                return
            L17:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivity$setupNavDrawerFooter$3", f = "MainActivity.kt", l = {861}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.O f40521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.Account f40523d;

        public d(Nj.O r1, com.apple.android.music.common.MainActivity r2, com.apple.android.music.storeapi.model.Account r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f40521b = r1
                r0.f40522c = r2
                r0.f40523d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.common.MainActivity$d r3 = new com.apple.android.music.common.MainActivity$d
                com.apple.android.music.storeapi.model.Account r0 = r2.f40523d
                Nj.O r1 = r2.f40521b
                com.apple.android.music.common.MainActivity r2 = r2.f40522c
                r3.<init>(r1, r2, r0, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.MainActivity$d r0 = (com.apple.android.music.common.MainActivity.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f40520a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L23
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                r5.f40520a = r2
                Nj.O r6 = r5.f40521b
                java.lang.Object r6 = r6.O(r5)
                if (r6 != r0) goto L23
                return r0
            L23:
                ai.q r6 = (p020ai.q) r6
                java.lang.Object r6 = r6.f29111a
                boolean r0 = r6 instanceof ai.q.a
                r1 = 0
                if (r0 != 0) goto L32
                if (r0 == 0) goto L2f
                r6 = r1
            L2f:
                android.graphics.drawable.Drawable r6 = (android.graphics.drawable.Drawable) r6
                goto L38
            L32:
                int r0 = com.apple.android.music.common.MainActivity.f40503n1
                p020ai.q.a(r6)
                r6 = r1
            L38:
                if (r6 == 0) goto L93
                com.apple.android.music.common.MainActivity r0 = r5.f40522c
                q8.S r3 = r0.f40505c1
                java.lang.String r4 = "binding"
                if (r3 == 0) goto L8f
                androidx.constraintlayout.widget.ConstraintLayout r3 = r3.f71050a0
                if (r3 == 0) goto L49
                r3.removeAllViews()
            L49:
                android.view.LayoutInflater r3 = r0.getLayoutInflater()
                q8.S r0 = r0.f40505c1
                if (r0 == 0) goto L8b
                q8.W2 r1 = androidx.databinding.g.f30585b
                r4 = 2131558917(0x7f0d0205, float:1.8743163E38)
                androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f71050a0
                androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r3, r4, r0, r2, r1)
                q8.g3 r0 = (p338q8.AbstractC5904g3) r0
                r0.p0(r6)
                com.apple.android.music.storeapi.model.Account r5 = r5.f40523d
                java.lang.String r6 = r5.getFirstName()
                java.lang.String r5 = r5.getLastName()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r6)
                java.lang.String r6 = " "
                r1.append(r6)
                r1.append(r5)
                java.lang.String r5 = r1.toString()
                java.lang.CharSequence r5 = Gj.A.k0(r5)
                java.lang.String r5 = r5.toString()
                r0.o0(r5)
                goto L93
            L8b:
                kotlin.jvm.internal.l.m(r4)
                throw r1
            L8f:
                kotlin.jvm.internal.l.m(r4)
                throw r1
            L93:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivity$setupNavDrawerFooter$profileImageDeferred$1", f = "MainActivity.kt", l = {851, 851}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p020ai.q<? extends android.graphics.drawable.Drawable>>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f40525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f40526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.Account f40527d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40528e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f40529f;

        public e(com.apple.android.music.storeapi.model.Account r1, com.apple.android.music.common.MainActivity r2, int r3, kotlin.coroutines.Continuation<? super com.apple.android.music.common.MainActivity.e> r4) {
                r0 = this;
                r0.f40527d = r1
                r0.f40528e = r2
                r0.f40529f = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.common.MainActivity$e r0 = new com.apple.android.music.common.MainActivity$e
                com.apple.android.music.common.MainActivity r1 = r3.f40528e
                int r2 = r3.f40529f
                com.apple.android.music.storeapi.model.Account r3 = r3.f40527d
                r0.<init>(r3, r1, r2, r5)
                r0.f40526c = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p020ai.q<? extends android.graphics.drawable.Drawable>> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.MainActivity$e r0 = (com.apple.android.music.common.MainActivity.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f40525b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L6d
                goto L6a
            L10:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L18:
                int r1 = r8.f40524a
                java.lang.Object r3 = r8.f40526c
                com.apple.android.music.common.MainActivity r3 = (com.apple.android.music.common.MainActivity) r3
                p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L6d
                goto L57
            L22:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f40526c
                Nj.G r9 = (Nj.G) r9
                com.apple.android.music.storeapi.model.Account r9 = r8.f40527d
                lb.b r1 = D1.v.e()     // Catch: java.lang.Throwable -> L6d
                com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r1 = r1.i()     // Catch: java.lang.Throwable -> L6d
                long r4 = r9.getDsid()     // Catch: java.lang.Throwable -> L6d
                com.apple.android.music.storeapi.model.UserProfile r1 = r1.userProfile(r4)     // Catch: java.lang.Throwable -> L6d
                com.apple.android.music.common.MainActivity r4 = r8.f40528e
                int r5 = r8.f40529f
                if (r1 != 0) goto L5c
                D1.v.e()     // Catch: java.lang.Throwable -> L6d
                long r6 = r9.getDsid()     // Catch: java.lang.Throwable -> L6d
                r8.f40526c = r4     // Catch: java.lang.Throwable -> L6d
                r8.f40524a = r5     // Catch: java.lang.Throwable -> L6d
                r8.f40525b = r3     // Catch: java.lang.Throwable -> L6d
                java.lang.Object r9 = p516zb.q.a(r6, r8)     // Catch: java.lang.Throwable -> L6d
                if (r9 != r0) goto L55
                goto L69
            L55:
                r3 = r4
                r1 = r5
            L57:
                com.apple.android.music.storeapi.model.UserProfile r9 = (com.apple.android.music.storeapi.model.UserProfile) r9     // Catch: java.lang.Throwable -> L6d
                r5 = r1
                r4 = r3
                r1 = r9
            L5c:
                r9 = 0
                if (r1 == 0) goto L72
                r8.f40526c = r9     // Catch: java.lang.Throwable -> L6d
                r8.f40525b = r2     // Catch: java.lang.Throwable -> L6d
                java.lang.Object r9 = com.apple.android.music.utils.ExtensionsKt.i(r1, r4, r5, r5, r8)     // Catch: java.lang.Throwable -> L6d
                if (r9 != r0) goto L6a
            L69:
                return r0
            L6a:
                android.graphics.drawable.Drawable r9 = (android.graphics.drawable.Drawable) r9     // Catch: java.lang.Throwable -> L6d
                goto L72
            L6d:
                r8 = move-exception
                ai.q$a r9 = p020ai.r.a(r8)
            L72:
                ai.q r8 = new ai.q
                r8.<init>(r9)
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40530a;

        public f(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40530a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40530a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40531a;

        public g(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40531a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40531a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40532a;

        public h(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40532a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40532a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40533a;

        public i(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40533a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40533a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40534a;

        public j(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40534a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40534a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40535a;

        public k(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40535a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40535a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40536a;

        public l(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40536a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40536a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40537a;

        public m(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40537a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40537a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40538a;

        public n(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40538a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40538a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40539a;

        public o(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40539a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40539a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40540a;

        public p(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40540a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40540a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40541a;

        public q(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40541a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40541a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40542a;

        public r(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40542a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40542a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40543a;

        public s(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40543a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40543a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40544a;

        public t(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.f40544a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.MainActivity r0 = r0.f40544a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    public MainActivity() {
            r6 = this;
            r6.<init>()
            com.apple.android.music.common.MainActivity$l r0 = new com.apple.android.music.common.MainActivity$l
            r0.<init>(r6)
            androidx.lifecycle.d0 r1 = new androidx.lifecycle.d0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r3 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.common.MainActivity$m r4 = new com.apple.android.music.common.MainActivity$m
            r4.<init>(r6)
            com.apple.android.music.common.MainActivity$n r5 = new com.apple.android.music.common.MainActivity$n
            r5.<init>(r6)
            r1.<init>(r3, r4, r0, r5)
            r6.f40507e1 = r1
            com.apple.android.music.common.MainActivity$o r0 = new com.apple.android.music.common.MainActivity$o
            r0.<init>(r6)
            androidx.lifecycle.d0 r1 = new androidx.lifecycle.d0
            java.lang.Class<com.apple.android.music.common.NavTabsViewModel> r3 = com.apple.android.music.common.NavTabsViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.common.MainActivity$p r4 = new com.apple.android.music.common.MainActivity$p
            r4.<init>(r6)
            com.apple.android.music.common.MainActivity$q r5 = new com.apple.android.music.common.MainActivity$q
            r5.<init>(r6)
            r1.<init>(r3, r4, r0, r5)
            r6.f40508f1 = r1
            com.apple.android.music.common.MainActivity$r r0 = new com.apple.android.music.common.MainActivity$r
            r0.<init>(r6)
            androidx.lifecycle.d0 r1 = new androidx.lifecycle.d0
            java.lang.Class<com.apple.android.music.common.banner.ActionBannerViewModel> r3 = com.apple.android.music.common.banner.ActionBannerViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.common.MainActivity$s r4 = new com.apple.android.music.common.MainActivity$s
            r4.<init>(r6)
            com.apple.android.music.common.MainActivity$t r5 = new com.apple.android.music.common.MainActivity$t
            r5.<init>(r6)
            r1.<init>(r3, r4, r0, r5)
            r6.f40509g1 = r1
            com.apple.android.music.common.MainActivity$f r0 = new com.apple.android.music.common.MainActivity$f
            r0.<init>(r6)
            androidx.lifecycle.d0 r1 = new androidx.lifecycle.d0
            java.lang.Class<com.apple.android.music.mli.MLIViewModel> r3 = com.apple.android.music.mli.MLIViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.common.MainActivity$g r4 = new com.apple.android.music.common.MainActivity$g
            r4.<init>(r6)
            com.apple.android.music.common.MainActivity$h r5 = new com.apple.android.music.common.MainActivity$h
            r5.<init>(r6)
            r1.<init>(r3, r4, r0, r5)
            r6.f40510h1 = r1
            com.apple.android.music.common.MainActivity$i r0 = new com.apple.android.music.common.MainActivity$i
            r0.<init>(r6)
            androidx.lifecycle.d0 r1 = new androidx.lifecycle.d0
            java.lang.Class<com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel> r3 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.common.MainActivity$j r3 = new com.apple.android.music.common.MainActivity$j
            r3.<init>(r6)
            com.apple.android.music.common.MainActivity$k r4 = new com.apple.android.music.common.MainActivity$k
            r4.<init>(r6)
            r1.<init>(r2, r3, r0, r4)
            r6.f40511i1 = r1
            F7.n r0 = new F7.n
            r1 = 4
            r0.<init>(r6, r1)
            ai.t r0 = p020ai.l.b(r0)
            r6.f40515m1 = r0
            return
    }

    public static final java.lang.Object e1(com.apple.android.music.common.MainActivity r5, com.apple.android.music.common.C3453c0 r6) {
            boolean r0 = A.b.g()
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r1 = r5.V()
            boolean r1 = r1.isAnyOffersPageVisible()
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r2 = r5.V()
            boolean r2 = r2.isAnyStorePageVisible()
            com.apple.android.music.account.DialogConnectorViewModel r3 = r5.U()
            boolean r3 = r3.isAnyDialogVisible()
            androidx.fragment.app.H r4 = r5.M()
            boolean r4 = r4.Q()
            if (r0 != 0) goto L29
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L29:
            if (r1 != 0) goto L41
            if (r2 != 0) goto L41
            if (r3 == 0) goto L30
            goto L41
        L30:
            if (r4 == 0) goto L35
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L35:
            java.lang.Object r5 = r5.m1(r6)
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            if (r5 != r6) goto L3e
            return r5
        L3e:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L41:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    public static void j1(android.content.Intent r9) {
            java.lang.String r0 = "intent_key_show_downloads"
            r1 = 0
            boolean r1 = r9.getBooleanExtra(r0, r1)
            if (r1 != 0) goto La
            return
        La:
            r9.removeExtra(r0)
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r4)
            com.apple.android.music.navigation.deeplink.b r2 = new com.apple.android.music.navigation.deeplink.b
            r6 = 0
            r7 = 1
            r3 = 2131362585(0x7f0a0319, float:1.8344955E38)
            r5 = 0
            r8 = 12
            r2.<init>(r3, r4, r5, r6, r7, r8)
            Pj.c r9 = M9.p.f12363f
            r9.e(r2)
            return
    }

    @Override // com.apple.android.music.mli.MLIViewModel.a
    public final void C(java.lang.String r3) {
            r2 = this;
            android.content.Intent r0 = new android.content.Intent     // Catch: android.content.ActivityNotFoundException -> Le
            java.lang.String r1 = "android.intent.action.VIEW"
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: android.content.ActivityNotFoundException -> Le
            r0.<init>(r1, r3)     // Catch: android.content.ActivityNotFoundException -> Le
            r2.startActivity(r0)     // Catch: android.content.ActivityNotFoundException -> Le
        Le:
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d
    public final boolean R() {
            r9 = this;
            O4.w r0 = com.apple.android.music.library3.librarypin.q.i(r9)
            q8.S r1 = r9.f40505c1
            if (r1 == 0) goto L7d
            R4.m r2 = r0.f14735b
            O4.H r3 = r2.g()
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            int r5 = O4.H.f14643h
            O4.G r3 = O4.H.a.a(r3)
            R4.o r3 = r3.f14633b
            int r3 = r3.f16919e
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.add(r3)
            O4.G r2 = r2.f()
            r3 = 1
            androidx.drawerlayout.widget.DrawerLayout r1 = r1.f71051b0
            if (r1 == 0) goto L6d
            if (r2 == 0) goto L6d
            int r5 = O4.G.f14631f
            Fj.i r5 = O4.G.a.b(r2)
            java.util.Iterator r5 = r5.iterator()
        L39:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L6d
            java.lang.Object r6 = r5.next()
            O4.G r6 = (O4.G) r6
            R4.o r7 = r6.f14633b
            int r7 = r7.f16919e
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            boolean r7 = r4.contains(r7)
            if (r7 != r3) goto L39
            boolean r7 = r6 instanceof O4.H
            if (r7 == 0) goto L69
            R4.o r7 = r2.f14633b
            int r7 = r7.f16919e
            int r8 = O4.H.f14643h
            O4.H r6 = (O4.H) r6
            O4.G r6 = O4.H.a.a(r6)
            R4.o r6 = r6.f14633b
            int r6 = r6.f16919e
            if (r7 != r6) goto L39
        L69:
            r1.n()
            return r3
        L6d:
            boolean r0 = r0.f()
            if (r0 == 0) goto L74
            goto L7a
        L74:
            boolean r9 = super.R()
            if (r9 == 0) goto L7b
        L7a:
            return r3
        L7b:
            r9 = 0
            return r9
        L7d:
            java.lang.String r9 = "binding"
            kotlin.jvm.internal.l.m(r9)
            r9 = 0
            throw r9
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity
    public final com.apple.android.music.common.BaseActivityFragment Y0() {
            r4 = this;
            androidx.navigation.fragment.NavHostFragment r0 = M9.p.g(r4)
            r1 = 0
            if (r0 == 0) goto L6c
            boolean r2 = r0.isAdded()
            if (r2 != 0) goto Le
            goto L6c
        Le:
            O4.J r2 = r0.d1()     // Catch: java.lang.IllegalStateException -> L6c
            R4.m r2 = r2.f14735b     // Catch: java.lang.IllegalStateException -> L6c
            O4.T r2 = r2.f16906s     // Catch: java.lang.IllegalStateException -> L6c
            java.lang.Class<androidx.navigation.fragment.b> r3 = androidx.navigation.fragment.b.class
            r2.getClass()     // Catch: java.lang.IllegalStateException -> L6c
            java.lang.String r3 = O4.T.a.a(r3)     // Catch: java.lang.IllegalStateException -> L6c
            O4.S r2 = r2.b(r3)     // Catch: java.lang.IllegalStateException -> L6c
            androidx.navigation.fragment.b r2 = (androidx.navigation.fragment.b) r2     // Catch: java.lang.IllegalStateException -> L6c
            m1.o r3 = com.apple.android.music.utils.ExtensionsKt.f51081a     // Catch: java.lang.IllegalStateException -> L6c
            O4.U r2 = r2.b()     // Catch: java.lang.IllegalStateException -> L6c
            Qj.l0 r2 = r2.f14702e     // Catch: java.lang.IllegalStateException -> L6c
            Qj.j0 r2 = r2.f16135a     // Catch: java.lang.IllegalStateException -> L6c
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.IllegalStateException -> L6c
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.IllegalStateException -> L6c
            java.lang.Object r2 = p042bi.v.m0(r2)     // Catch: java.lang.IllegalStateException -> L6c
            O4.s r2 = (O4.C1808s) r2     // Catch: java.lang.IllegalStateException -> L6c
            if (r2 == 0) goto L40
            java.lang.String r2 = r2.f14725f     // Catch: java.lang.IllegalStateException -> L6c
            goto L41
        L40:
            r2 = r1
        L41:
            if (r2 == 0) goto L4c
            androidx.fragment.app.G r0 = r0.getChildFragmentManager()     // Catch: java.lang.IllegalStateException -> L6c
            androidx.fragment.app.o r0 = r0.E(r2)     // Catch: java.lang.IllegalStateException -> L6c
            goto L4d
        L4c:
            r0 = r1
        L4d:
            boolean r2 = r0 instanceof com.apple.android.music.collection.fragment.DialogHostFragment     // Catch: java.lang.IllegalStateException -> L6c
            if (r2 == 0) goto L5e
            com.apple.android.music.collection.fragment.DialogHostFragment r0 = (com.apple.android.music.collection.fragment.DialogHostFragment) r0     // Catch: java.lang.IllegalStateException -> L6c
            androidx.fragment.app.G r4 = r0.getChildFragmentManager()     // Catch: java.lang.IllegalStateException -> L6c
            java.lang.String r0 = r0.f38415a     // Catch: java.lang.IllegalStateException -> L6c
            androidx.fragment.app.o r4 = r4.E(r0)     // Catch: java.lang.IllegalStateException -> L6c
            goto L62
        L5e:
            com.apple.android.music.common.BaseActivityFragment r4 = r4.Z0()     // Catch: java.lang.IllegalStateException -> L6c
        L62:
            boolean r0 = r4 instanceof com.apple.android.music.common.BaseActivityFragment     // Catch: java.lang.IllegalStateException -> L6c
            if (r0 == 0) goto L69
            com.apple.android.music.common.BaseActivityFragment r4 = (com.apple.android.music.common.BaseActivityFragment) r4     // Catch: java.lang.IllegalStateException -> L6c
            return r4
        L69:
            java.util.Objects.toString(r4)     // Catch: java.lang.IllegalStateException -> L6c
        L6c:
            return r1
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity
    public final com.apple.android.music.common.BaseActivityFragment Z0() {
            r2 = this;
            androidx.navigation.fragment.NavHostFragment r2 = M9.p.g(r2)
            r0 = 0
            if (r2 == 0) goto L1f
            boolean r1 = r2.isAdded()
            if (r1 != 0) goto Le
            goto L1f
        Le:
            androidx.fragment.app.G r2 = r2.getChildFragmentManager()     // Catch: java.lang.IllegalStateException -> L1f
            androidx.fragment.app.o r2 = r2.f30903y     // Catch: java.lang.IllegalStateException -> L1f
            boolean r1 = r2 instanceof com.apple.android.music.common.BaseActivityFragment     // Catch: java.lang.IllegalStateException -> L1f
            if (r1 == 0) goto L1c
            com.apple.android.music.common.BaseActivityFragment r2 = (com.apple.android.music.common.BaseActivityFragment) r2     // Catch: java.lang.IllegalStateException -> L1f
            r0 = r2
            goto L1f
        L1c:
            java.util.Objects.toString(r2)     // Catch: java.lang.IllegalStateException -> L1f
        L1f:
            return r0
    }

    public final androidx.drawerlayout.widget.DrawerLayout f1() {
            r0 = this;
            q8.S r0 = r0.f40505c1
            if (r0 == 0) goto L7
            androidx.drawerlayout.widget.DrawerLayout r0 = r0.f71051b0
            return r0
        L7:
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final com.google.android.material.navigation.NavigationView g1() {
            r0 = this;
            q8.S r0 = r0.f40505c1
            if (r0 == 0) goto L7
            com.google.android.material.navigation.NavigationView r0 = r0.f71052c0
            return r0
        L7:
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final com.apple.android.music.mli.MLIViewModel h1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40510h1
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.mli.MLIViewModel r0 = (com.apple.android.music.mli.MLIViewModel) r0
            return r0
    }

    public final com.apple.android.music.common.MainActivityViewModel i1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40507e1
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.MainActivityViewModel r0 = (com.apple.android.music.common.MainActivityViewModel) r0
            return r0
    }

    @Override // com.apple.android.music.mli.MLIViewModel.a
    public final void j() {
            r3 = this;
            java.lang.String r0 = p202ja.Y.k()
            int r0 = r0.length()
            if (r0 <= 0) goto L1d
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "mliPageType"
            java.lang.String r2 = "mliPageTypeReview"
            r0.putString(r1, r2)
            r1 = 4
            r2 = 2131363740(0x7f0a079c, float:1.8347297E38)
            M9.p.d(r3, r2, r0, r1)
        L1d:
            return
    }

    public final void k1(android.content.Intent r3) {
            r2 = this;
            Ea.a r0 = Ea.a.f3290a
            r0.getClass()
            java.lang.String r0 = r3.getAction()
            java.lang.String r1 = "android.media.action.MEDIA_PLAY_FROM_SEARCH"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1f
            java.lang.String r0 = r3.getAction()
            java.lang.String r1 = "android.intent.action.MEDIA_SEARCH"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1e
            goto L1f
        L1e:
            return
        L1f:
            S.V r0 = new S.V
            r1 = 1
            r0.<init>(r3, r1, r2)
            r2.a0(r2, r0)
            return
    }

    @Override // com.apple.android.music.mli.MLIViewModel.a
    public final void l() {
            r1 = this;
            androidx.lifecycle.d0 r1 = r1.f40509g1
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.banner.ActionBannerViewModel r1 = (com.apple.android.music.common.banner.ActionBannerViewModel) r1
            r0 = 1
            r1.notifySortBubbleTipVisible(r0)
            return
    }

    @android.annotation.SuppressLint({"RestrictedApi"})
    public final void l1() {
            r8 = this;
            q8.S r0 = r8.f40505c1
            java.lang.String r1 = "binding"
            r2 = 0
            if (r0 == 0) goto L166
            com.google.android.material.navigation.NavigationView r0 = r0.f71052c0
            if (r0 == 0) goto L165
            int r3 = r0.getChildCount()
            if (r3 == 0) goto L165
            r3 = 0
            android.view.View r4 = r0.getChildAt(r3)
            boolean r5 = r4 instanceof com.google.android.material.internal.NavigationMenuView
            if (r5 == 0) goto L1d
            com.google.android.material.internal.NavigationMenuView r4 = (com.google.android.material.internal.NavigationMenuView) r4
            goto L1e
        L1d:
            r4 = r2
        L1e:
            if (r4 == 0) goto L15e
            q8.S r0 = r8.f40505c1
            if (r0 == 0) goto L15a
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f71050a0
            if (r0 == 0) goto L56
            boolean r3 = r0.isLaidOut()
            if (r3 == 0) goto L4e
            boolean r3 = r0.isLayoutRequested()
            if (r3 != 0) goto L4e
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
            if (r3 == 0) goto L46
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            int r0 = r0.getHeight()
            r3.bottomMargin = r0
            r4.setLayoutParams(r3)
            goto L56
        L46:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r8.<init>(r0)
            throw r8
        L4e:
            com.apple.android.music.common.MainActivity$c r3 = new com.apple.android.music.common.MainActivity$c
            r3.<init>(r4)
            r0.addOnLayoutChangeListener(r3)
        L56:
            q8.S r0 = r8.f40505c1
            if (r0 == 0) goto L156
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f71050a0
            if (r0 == 0) goto L61
            r0.removeAllViews()
        L61:
            q8.S r0 = r8.f40505c1
            if (r0 == 0) goto L152
            r0.s0(r2)
            gc.d r0 = p144gc.d.d()
            r0.getClass()
            boolean r0 = p144gc.d.f(r8)
            if (r0 == 0) goto L165
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            com.apple.android.music.storeapi.model.Account r0 = r0.activeAccount()
            r3 = 1
            if (r0 == 0) goto L12a
            android.view.LayoutInflater r4 = r8.getLayoutInflater()
            q8.S r5 = r8.f40505c1
            if (r5 == 0) goto L126
            q8.W2 r6 = androidx.databinding.g.f30585b
            r7 = 2131558916(0x7f0d0204, float:1.8743161E38)
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f71050a0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r4, r7, r5, r3, r6)
            q8.e3 r3 = (p338q8.AbstractC5870e3) r3
            java.lang.String r4 = r0.getFirstName()
            java.lang.Character r4 = Gj.B.o0(r4)
            java.lang.String r5 = ""
            if (r4 != 0) goto La6
            r4 = r5
        La6:
            java.lang.String r6 = r0.getLastName()
            java.lang.Character r6 = Gj.B.o0(r6)
            if (r6 != 0) goto Lb1
            goto Lb2
        Lb1:
            r5 = r6
        Lb2:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            java.util.Locale r5 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toUpperCase(r5)
            java.lang.String r5 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r3.p0(r4)
            java.lang.String r4 = r0.getFirstName()
            java.lang.String r5 = r0.getLastName()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            java.lang.String r4 = " "
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            java.lang.CharSequence r4 = Gj.A.k0(r4)
            java.lang.String r4 = r4.toString()
            r3.o0(r4)
            android.content.res.Resources r3 = r8.getResources()
            r4 = 2131165476(0x7f070124, float:1.794517E38)
            int r3 = r3.getDimensionPixelSize(r4)
            androidx.lifecycle.x r4 = E.a.g(r8)
            com.apple.android.music.common.MainActivity$e r5 = new com.apple.android.music.common.MainActivity$e
            r5.<init>(r0, r8, r3, r2)
            r3 = 3
            Nj.O r4 = Nj.C1699g.a(r4, r2, r2, r5, r3)
            Nj.J0 r5 = r8.f40514l1
            if (r5 == 0) goto L116
            r5.a(r2)
        L116:
            androidx.lifecycle.x r5 = E.a.g(r8)
            com.apple.android.music.common.MainActivity$d r6 = new com.apple.android.music.common.MainActivity$d
            r6.<init>(r4, r8, r0, r2)
            Nj.J0 r0 = Nj.C1699g.c(r5, r2, r2, r6, r3)
            r8.f40514l1 = r0
            goto L13c
        L126:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        L12a:
            android.view.LayoutInflater r0 = r8.getLayoutInflater()
            q8.S r4 = r8.f40505c1
            if (r4 == 0) goto L14e
            q8.W2 r5 = androidx.databinding.g.f30585b
            r6 = 2131558918(0x7f0d0206, float:1.8743165E38)
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.f71050a0
            androidx.databinding.g.d(r0, r6, r4, r3, r5)
        L13c:
            q8.S r0 = r8.f40505c1
            if (r0 == 0) goto L14a
            Sb.K1 r1 = new Sb.K1
            r2 = 5
            r1.<init>(r8, r2)
            r0.s0(r1)
            return
        L14a:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        L14e:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        L152:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        L156:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        L15a:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        L15e:
            android.view.View r8 = r0.getChildAt(r3)
            java.util.Objects.toString(r8)
        L165:
            return
        L166:
            kotlin.jvm.internal.l.m(r1)
            throw r2
    }

    @Override // com.apple.android.music.mli.MLIViewModel.a
    public final void m() {
            r3 = this;
            androidx.appcompat.app.d$a r0 = new androidx.appcompat.app.d$a
            r0.<init>(r3)
            androidx.appcompat.app.AlertController$b r3 = r0.f29340a
            android.view.ContextThemeWrapper r1 = r3.f29312a
            r2 = 2132018925(0x7f1406ed, float:1.967617E38)
            java.lang.CharSequence r1 = r1.getText(r2)
            r3.f29315d = r1
            r3 = 2132018924(0x7f1406ec, float:1.9676168E38)
            r0.a(r3)
            com.apple.android.music.common.P r3 = new com.apple.android.music.common.P
            r3.<init>()
            r1 = 2132018930(0x7f1406f2, float:1.967618E38)
            androidx.appcompat.app.d$a r3 = r0.setPositiveButton(r1, r3)
            r3.d()
            return
    }

    public final java.lang.Object m1(p150gi.c r9) {
            r8 = this;
            boolean r0 = r9 instanceof com.apple.android.music.common.Z
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.common.Z r0 = (com.apple.android.music.common.Z) r0
            int r1 = r0.f40722e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f40722e = r1
            goto L18
        L13:
            com.apple.android.music.common.Z r0 = new com.apple.android.music.common.Z
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f40720c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f40722e
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L37
            if (r2 != r4) goto L2f
            int r8 = r0.f40719b
            com.apple.android.music.common.MainActivity r0 = r0.f40718a
            p020ai.r.b(r9)
            goto L7b
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            com.apple.android.music.common.MainActivity r8 = r0.f40718a
            p020ai.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L5e java.lang.Exception -> L60
            goto L54
        L3d:
            p020ai.r.b(r9)
            Xj.c r9 = Nj.Y.f13596a     // Catch: java.util.concurrent.CancellationException -> L5e java.lang.Exception -> L60
            Xj.b r9 = Xj.b.f26480b     // Catch: java.util.concurrent.CancellationException -> L5e java.lang.Exception -> L60
            com.apple.android.music.common.a0 r2 = new com.apple.android.music.common.a0     // Catch: java.util.concurrent.CancellationException -> L5e java.lang.Exception -> L60
            r2.<init>(r4, r3)     // Catch: java.util.concurrent.CancellationException -> L5e java.lang.Exception -> L60
            r0.f40718a = r8     // Catch: java.util.concurrent.CancellationException -> L5e java.lang.Exception -> L60
            r0.f40722e = r5     // Catch: java.util.concurrent.CancellationException -> L5e java.lang.Exception -> L60
            java.lang.Object r9 = Nj.C1699g.f(r9, r2, r0)     // Catch: java.util.concurrent.CancellationException -> L5e java.lang.Exception -> L60
            if (r9 != r1) goto L54
            goto L77
        L54:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.util.concurrent.CancellationException -> L5e java.lang.Exception -> L60
            boolean r9 = r9.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L5e java.lang.Exception -> L60
            r7 = r9
            r9 = r8
            r8 = r7
            goto L62
        L5e:
            r8 = move-exception
            goto Lb7
        L60:
            r9 = r8
            r8 = r5
        L62:
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.common.b0 r6 = new com.apple.android.music.common.b0
            r6.<init>(r4, r3)
            r0.f40718a = r9
            r0.f40719b = r8
            r0.f40722e = r4
            java.lang.Object r0 = Nj.C1699g.f(r2, r6, r0)
            if (r0 != r1) goto L78
        L77:
            return r1
        L78:
            r7 = r0
            r0 = r9
            r9 = r7
        L7b:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r8 != 0) goto L88
            if (r9 == 0) goto L88
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L88:
            if (r8 == 0) goto L8c
            r8 = r5
            goto L8d
        L8c:
            r8 = 0
        L8d:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "needs_privacy_acceptance"
            r1.<init>(r2, r8)
            r8 = r9 ^ 1
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r2 = "show_whats_new"
            r9.<init>(r2, r8)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r1, r9}
            android.os.Bundle r8 = p352r2.c.a(r8)
            r9 = 4
            r1 = 2131364722(0x7f0a0b72, float:1.834929E38)
            M9.p.d(r0, r1, r8, r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lb7:
            throw r8
    }

    public final void n1() {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L17
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L17
            com.apple.android.music.mli.MLIViewModel r0 = r4.h1()
            r0.startFlow(r4)
            return
        L17:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L22
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            goto L23
        L22:
            r0 = 0
        L23:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS
            if (r0 == r1) goto L30
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS
            if (r0 != r1) goto L2c
            goto L30
        L2c:
            r0 = 2132018677(0x7f1405f5, float:1.9675667E38)
            goto L33
        L30:
            r0 = 2132018719(0x7f14061f, float:1.9675753E38)
        L33:
            androidx.appcompat.app.d$a r1 = new androidx.appcompat.app.d$a
            r1.<init>(r4)
            androidx.appcompat.app.AlertController$b r4 = r1.f29340a
            android.view.ContextThemeWrapper r2 = r4.f29312a
            r3 = 2132018917(0x7f1406e5, float:1.9676154E38)
            java.lang.CharSequence r2 = r2.getText(r3)
            r4.f29315d = r2
            r1.a(r0)
            com.apple.android.music.common.Q r4 = new com.apple.android.music.common.Q
            r4.<init>()
            r0 = 2132018930(0x7f1406f2, float:1.967618E38)
            androidx.appcompat.app.d$a r4 = r1.setPositiveButton(r0, r4)
            r4.d()
            return
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r14) {
            r13 = this;
            r0 = 2
            Z.k r1 = new Z.k
            r2 = 6
            r1.<init>(r13, r2)
            r13.a0(r13, r1)
            com.apple.android.music.common.MainActivityViewModel r1 = r13.i1()
            androidx.lifecycle.d0 r2 = r13.f40508f1
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.common.NavTabsViewModel r2 = (com.apple.android.music.common.NavTabsViewModel) r2
            androidx.lifecycle.H r2 = r2.getLiveIsLastSeenBottomTabRetrieved()
            r1.addInitializationCondition(r2)
            com.apple.android.music.common.MainActivityViewModel r1 = r13.i1()
            com.apple.android.music.common.MainActivityViewModel r2 = r13.i1()
            androidx.lifecycle.H r2 = r2.getLiveIsConsumptionOnlyResolved()
            r1.addInitializationCondition(r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto L38
            u2.d r1 = new u2.d
            r1.<init>(r13)
            goto L3d
        L38:
            u2.e r1 = new u2.e
            r1.<init>(r13)
        L3d:
            r1.a()
            r2 = 3
            r3 = 0
            r4 = 0
            if (r14 != 0) goto L53
            r13.f40504b1 = r3
            androidx.lifecycle.x r5 = E.a.g(r13)
            com.apple.android.music.common.MainActivity$b r6 = new com.apple.android.music.common.MainActivity$b
            r6.<init>(r13, r4)
            Nj.C1699g.c(r5, r4, r4, r6, r2)
        L53:
            java.lang.String r5 = "connectivity"
            java.lang.Object r5 = r13.getSystemService(r5)
            boolean r6 = r5 instanceof android.net.ConnectivityManager
            if (r6 == 0) goto L60
            android.net.ConnectivityManager r5 = (android.net.ConnectivityManager) r5
            goto L61
        L60:
            r5 = r4
        L61:
            r13.f40512j1 = r5
            Oa.e r6 = Oa.e.f14891a
            r6.getClass()
            Oa.e.f14895e = r5
            android.net.ConnectivityManager r5 = Oa.e.f14895e
            if (r5 == 0) goto L73
            android.net.Network r6 = r5.getActiveNetwork()
            goto L74
        L73:
            r6 = r4
        L74:
            if (r5 == 0) goto L7b
            android.net.NetworkCapabilities r5 = r5.getNetworkCapabilities(r6)
            goto L7c
        L7b:
            r5 = r4
        L7c:
            if (r5 == 0) goto Lcd
            gc.d r7 = p144gc.d.d()
            r7.getClass()
            r7 = 16
            r5.hasCapability(r7)
            r8 = 12
            r5.hasCapability(r8)
            r9 = 19
            r5.hasCapability(r9)
            boolean r7 = r5.hasCapability(r7)
            if (r7 == 0) goto Lcd
            boolean r7 = r5.hasCapability(r8)
            if (r7 == 0) goto Lcd
            boolean r5 = r5.hasCapability(r9)
            if (r5 == 0) goto Lcd
            java.util.Set<android.net.Network> r5 = Oa.e.f14892b
            java.lang.String r7 = "availableNetworks"
            kotlin.jvm.internal.l.f(r5, r7)
            monitor-enter(r5)
            if (r6 == 0) goto Lb6
            r5.add(r6)     // Catch: java.lang.Throwable -> Lb4
            goto Lb6
        Lb4:
            r13 = move-exception
            goto Lcb
        Lb6:
            Oa.g r6 = Oa.e.a()     // Catch: java.lang.Throwable -> Lb4
            Qj.y0 r7 = Oa.e.f14893c     // Catch: java.lang.Throwable -> Lb4
            Oa.f$a r8 = new Oa.f$a     // Catch: java.lang.Throwable -> Lb4
            r8.<init>(r6)     // Catch: java.lang.Throwable -> Lb4
            r7.getClass()     // Catch: java.lang.Throwable -> Lb4
            r7.j(r4, r8)     // Catch: java.lang.Throwable -> Lb4
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lb4
            monitor-exit(r5)
            goto Lde
        Lcb:
            monitor-exit(r5)
            throw r13
        Lcd:
            Qj.y0 r5 = Oa.e.f14893c
            Oa.f$b r6 = Oa.f.b.f14902a
            r5.setValue(r6)
            P9.a r5 = new P9.a
            com.apple.android.music.viewmodel.e r6 = com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE
            r5.<init>(r6, r4)
            P9.f.a(r5)
        Lde:
            com.apple.android.music.utils.i1 r5 = com.apple.android.music.utils.i1.f51301b
            r5.getClass()
            com.apple.android.music.utils.K r5 = com.apple.android.music.utils.i1.x()
            com.apple.android.music.utils.K r6 = com.apple.android.music.utils.K.FOLDABLE
            if (r5 != r6) goto L101
            java.lang.Integer r5 = com.apple.android.music.utils.i1.y()
            if (r5 == 0) goto Lff
            int r5 = r5.intValue()
            r6 = 600(0x258, float:8.41E-43)
            if (r5 < r6) goto Lfc
            com.apple.android.music.utils.K r5 = com.apple.android.music.utils.K.TABLET
            goto L101
        Lfc:
            com.apple.android.music.utils.K r5 = com.apple.android.music.utils.K.PHONE
            goto L101
        Lff:
            com.apple.android.music.utils.K r5 = com.apple.android.music.utils.K.TABLET
        L101:
            com.apple.android.music.utils.K r6 = com.apple.android.music.utils.K.TABLET
            r7 = 1
            if (r5 != r6) goto L108
            r6 = r7
            goto L109
        L108:
            r6 = r3
        L109:
            java.util.Objects.toString(r5)
            r5 = -1
            if (r6 == 0) goto L111
            r6 = r5
            goto L112
        L111:
            r6 = 7
        L112:
            r13.setRequestedOrientation(r6)
            android.content.res.Resources r6 = r13.getResources()
            java.lang.String r8 = "getResources(...)"
            kotlin.jvm.internal.l.f(r6, r8)
            boolean r6 = com.apple.android.music.utils.ExtensionsKt.p(r6)
            if (r6 == 0) goto L12f
            e.G r6 = new e.G
            e.E r8 = p089e.E.f56982a
            r6.<init>(r3, r3, r0, r8)
            p089e.n.b(r13, r6)
            goto L139
        L12f:
            e.G r6 = new e.G
            e.F r8 = p089e.F.f56983a
            r6.<init>(r3, r3, r7, r8)
            p089e.n.b(r13, r6)
        L139:
            android.view.Window r6 = r13.getWindow()
            p468x2.T.a(r6, r3)
            super.onCreate(r14)
            boolean r6 = r13.isFinishing()
            if (r6 == 0) goto L14b
            goto L49a
        L14b:
            J4.k0 r6 = new J4.k0
            r6.<init>(r13, r0)
            r1.b(r6)
            r1 = 2131558463(0x7f0d003f, float:1.8742243E38)
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.g.e(r13, r1)
            q8.S r1 = (p338q8.S) r1
            androidx.drawerlayout.widget.DrawerLayout r6 = r1.f71051b0
            if (r6 == 0) goto L163
            r6.setStatusBarBackground(r4)
        L163:
            com.apple.android.music.utils.i r6 = com.apple.android.music.utils.C4153i.f51285a
            r6.getClass()
            java.lang.String r6 = android.os.Build.MANUFACTURER
            java.lang.String r8 = "google"
            boolean r6 = Gj.w.y(r6, r8, r7)
            r9 = 0
            if (r6 != 0) goto L17b
            java.lang.String r6 = android.os.Build.BRAND
            boolean r6 = Gj.w.y(r6, r8, r7)
            if (r6 == 0) goto L182
        L17b:
            androidx.drawerlayout.widget.DrawerLayout r6 = r1.f71051b0
            if (r6 == 0) goto L182
            r6.setDrawerElevation(r9)
        L182:
            eightbitlab.com.blurview.BlurView r6 = r1.f71049Z
            if (r6 == 0) goto L1a8
            eightbitlab.com.blurview.BlurTarget r6 = r1.f71047X
            if (r6 == 0) goto L1a8
            android.view.Window r8 = r13.getWindow()
            android.view.View r8 = r8.getDecorView()
            java.lang.String r10 = "getDecorView(...)"
            kotlin.jvm.internal.l.f(r8, r10)
            eightbitlab.com.blurview.BlurView r10 = r1.f71049Z
            nh.a r6 = r10.b(r6)
            nh.a r6 = r6.c()
            android.graphics.drawable.Drawable r8 = r8.getBackground()
            r6.d(r8)
        L1a8:
            androidx.compose.ui.platform.ComposeView r6 = r1.f71048Y
            java.lang.String r8 = "dialogsHost"
            kotlin.jvm.internal.l.f(r6, r8)
            com.apple.android.music.commerce.activities.p.T(r6)
            r1.g0(r13)
            com.apple.android.music.common.MainActivityViewModel r6 = r13.i1()
            androidx.lifecycle.MutableLiveData r6 = r6.getLiveStatusBarHeight()
            r1.u0(r6)
            com.apple.android.music.common.MainActivityViewModel r6 = r13.i1()
            androidx.lifecycle.MutableLiveData r6 = r6.getLiveNavBarHeight()
            r1.t0(r6)
            com.apple.android.music.common.MainActivityViewModel r6 = r13.i1()
            androidx.lifecycle.MutableLiveData r6 = r6.getActionBarTitleTranslationY()
            r1.r0(r6)
            com.apple.android.music.common.MainActivityViewModel r6 = r13.i1()
            androidx.lifecycle.MutableLiveData r6 = r6.getActionBarTitleColor()
            r1.q0(r6)
            com.apple.android.music.common.MainActivityViewModel r6 = r13.i1()
            androidx.lifecycle.MutableLiveData r6 = r6.getActionBarTitle()
            r1.p0(r6)
            com.apple.android.music.common.MainActivityViewModel r6 = r13.i1()
            androidx.lifecycle.MutableLiveData r6 = r6.getActionBarMainTitleTextSize()
            r1.o0(r6)
            r13.f40505c1 = r1
            com.apple.android.music.common.T r6 = r13.f40506d1
            if (r6 != 0) goto L204
            com.apple.android.music.common.T r6 = new com.apple.android.music.common.T
            r6.<init>(r13)
            r13.f40506d1 = r6
        L204:
            java.lang.String r6 = "binding"
            androidx.fragment.app.FragmentContainerView r1 = r1.f71056g0
            androidx.fragment.app.o r1 = r1.getFragment()
            androidx.navigation.fragment.NavHostFragment r1 = (androidx.navigation.fragment.NavHostFragment) r1
            O4.J r1 = r1.d1()
            com.apple.android.music.common.T r8 = r13.f40506d1
            if (r8 == 0) goto L21c
            r1.h(r8)
            r1.a(r8)
        L21c:
            q8.S r1 = r13.f40505c1
            if (r1 == 0) goto L4c1
            p1.i1$a r6 = p1.i1.a.f67930a
            androidx.compose.ui.platform.ComposeView r1 = r1.f71057h0
            r1.setViewCompositionStrategy(r6)
            H0.h r6 = com.apple.android.music.common.D.f40432b
            r1.setContent(r6)
            r13.l1()
            q8.S r1 = r13.f40505c1
            if (r1 == 0) goto L4bb
            androidx.appcompat.widget.Toolbar r1 = r1.f71055f0
            k.f r6 = r13.O()
            k.h r6 = (p212k.h) r6
            java.lang.Object r8 = r6.f61600k
            boolean r10 = r8 instanceof android.app.Activity
            if (r10 != 0) goto L242
            goto L27b
        L242:
            r6.G()
            k.a r10 = r6.f61580L
            boolean r11 = r10 instanceof p212k.y
            if (r11 != 0) goto L4b3
            r6.f61581M = r4
            if (r10 == 0) goto L252
            r10.h()
        L252:
            r6.f61580L = r4
            if (r1 == 0) goto L274
            k.v r10 = new k.v
            if (r8 == 0) goto L261
            android.app.Activity r8 = (android.app.Activity) r8
            java.lang.CharSequence r8 = r8.getTitle()
            goto L263
        L261:
            java.lang.CharSequence r8 = r6.f61582Q
        L263:
            k.h$h r11 = r6.f61616y
            r10.<init>(r1, r8, r11)
            r6.f61580L = r10
            k.h$h r8 = r6.f61616y
            k.v$e r10 = r10.f61675c
            r8.f61625b = r10
            r1.setBackInvokedCallbackEnabled(r7)
            goto L278
        L274:
            k.h$h r1 = r6.f61616y
            r1.f61625b = r4
        L278:
            r6.h()
        L27b:
            k.a r1 = r13.P()
            if (r1 == 0) goto L284
            r1.o(r3)
        L284:
            androidx.fragment.app.H r1 = r13.M()
            r6 = 2131363878(0x7f0a0826, float:1.8347577E38)
            androidx.fragment.app.o r1 = r1.D(r6)
            if (r1 == 0) goto L296
            O4.w r1 = E1.M.g(r1)
            goto L297
        L296:
            r1 = r4
        L297:
            if (r1 == 0) goto L4ab
            q8.S r6 = r13.f40505c1
            java.lang.String r8 = "binding"
            if (r6 == 0) goto L4a7
            R4.m r10 = r1.f14735b
            O4.H r10 = r10.g()
            java.util.HashSet r11 = new java.util.HashSet
            r11.<init>()
            int r12 = O4.H.f14643h
            O4.G r10 = O4.H.a.a(r10)
            R4.o r10 = r10.f14633b
            int r10 = r10.f16919e
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r11.add(r10)
            com.apple.android.music.common.U r10 = new com.apple.android.music.common.U
            r10.<init>()
            S4.a r12 = new S4.a
            androidx.drawerlayout.widget.DrawerLayout r6 = r6.f71051b0
            r12.<init>(r11, r6, r10)
            M9.d r6 = new M9.d
            r6.<init>(r13, r12)
            r1.a(r6)
            q8.S r1 = r13.f40505c1
            if (r1 == 0) goto L4a3
            r6 = 2131232235(0x7f0805eb, float:1.8080574E38)
            android.graphics.drawable.Drawable r6 = r13.getDrawable(r6)
            androidx.appcompat.widget.Toolbar r1 = r1.f71055f0
            r1.setOverflowIcon(r6)
            q8.S r1 = r13.f40505c1
            java.lang.String r6 = "binding"
            if (r1 == 0) goto L49f
            A6.j r8 = new A6.j
            r8.<init>(r13)
            java.util.WeakHashMap<android.view.View, x2.Q> r10 = p468x2.E.f82782a
            android.view.View r1 = r1.f30564d
            x2.E.d.m(r1, r8)
            com.apple.android.music.common.MainActivityViewModel r1 = r13.i1()
            androidx.lifecycle.MutableLiveData r1 = r1.getSystemBarAppearance()
            C9.k r8 = new C9.k
            r10 = 8
            r8.<init>(r13, r10)
            com.apple.android.music.common.MainActivity$sam$androidx_lifecycle_Observer$0 r10 = new com.apple.android.music.common.MainActivity$sam$androidx_lifecycle_Observer$0
            r10.<init>(r8)
            r1.observe(r13, r10)
            q8.S r1 = r13.f40505c1
            if (r1 == 0) goto L49b
            androidx.fragment.app.FragmentContainerView r1 = r1.f71056g0
            androidx.fragment.app.o r1 = r1.getFragment()
            androidx.navigation.fragment.NavHostFragment r1 = (androidx.navigation.fragment.NavHostFragment) r1
            androidx.fragment.app.G r1 = r1.getChildFragmentManager()
            com.apple.android.music.common.activity.TopNavigationActivity$a r8 = r13.f41299Y0
            r1.Y(r8, r7)
            androidx.lifecycle.x r1 = E.a.g(r13)
            com.apple.android.music.common.X r8 = new com.apple.android.music.common.X
            r8.<init>(r13, r4)
            Nj.C1699g.c(r1, r4, r4, r8, r2)
            com.google.android.material.navigation.NavigationView r1 = r13.g1()
            if (r1 == 0) goto L3aa
            boolean r2 = r1.isLaidOut()
            if (r2 == 0) goto L3a2
            boolean r2 = r1.isLayoutRequested()
            if (r2 != 0) goto L3a2
            android.content.res.Resources r2 = r13.getResources()
            r8 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r2 = r2.getBoolean(r8)
            q8.S r8 = r13.f40505c1
            if (r8 == 0) goto L39e
            eightbitlab.com.blurview.BlurView r8 = r8.f71049Z
            if (r8 == 0) goto L374
            androidx.drawerlayout.widget.DrawerLayout r10 = r13.f1()
            if (r10 == 0) goto L366
            r11 = 8388611(0x800003, float:1.1754948E-38)
            android.view.View r10 = r10.e(r11)
            if (r10 == 0) goto L362
            boolean r10 = androidx.drawerlayout.widget.DrawerLayout.l(r10)
            goto L363
        L362:
            r10 = r3
        L363:
            if (r10 != r7) goto L366
            goto L371
        L366:
            int r9 = r1.getWidth()
            float r9 = (float) r9
            if (r2 == 0) goto L36e
            goto L36f
        L36e:
            r7 = r5
        L36f:
            float r2 = (float) r7
            float r9 = r9 * r2
        L371:
            r8.setTranslationX(r9)
        L374:
            q8.S r2 = r13.f40505c1
            if (r2 == 0) goto L39a
            eightbitlab.com.blurview.BlurView r2 = r2.f71049Z
            if (r2 == 0) goto L3aa
            android.view.ViewGroup$LayoutParams r5 = r2.getLayoutParams()
            if (r5 == 0) goto L392
            int r6 = r1.getWidth()
            r5.width = r6
            int r1 = r1.getHeight()
            r5.height = r1
            r2.setLayoutParams(r5)
            goto L3aa
        L392:
            java.lang.NullPointerException r13 = new java.lang.NullPointerException
            java.lang.String r14 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r13.<init>(r14)
            throw r13
        L39a:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L39e:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L3a2:
            com.apple.android.music.common.W r2 = new com.apple.android.music.common.W
            r2.<init>(r13)
            r1.addOnLayoutChangeListener(r2)
        L3aa:
            androidx.drawerlayout.widget.DrawerLayout r1 = r13.f1()
            if (r1 == 0) goto L3b8
            com.apple.android.music.common.Y r2 = new com.apple.android.music.common.Y
            r2.<init>(r13)
            r1.a(r2)
        L3b8:
            androidx.lifecycle.d0 r1 = r13.f40508f1
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.NavTabsViewModel r1 = (com.apple.android.music.common.NavTabsViewModel) r1
            r1.getTabs()
            com.apple.android.music.mli.MLIViewModel r1 = r13.h1()
            S.g0 r2 = new S.g0
            r2.<init>(r13, r0)
            r1.setBannerHandler(r2)
            com.apple.android.music.mli.MLIViewModel r1 = r13.h1()
            com.apple.android.music.mli.o r1 = r1.evaluateStartupAction()
            com.apple.android.music.mli.o$a r2 = com.apple.android.music.mli.o.a.f45519a
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 != 0) goto L405
            com.apple.android.music.mli.o$b r2 = com.apple.android.music.mli.o.b.f45520a
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 == 0) goto L3ef
            com.apple.android.music.mli.MLIViewModel r1 = r13.h1()
            r1.postInitialTransferBanner(r13)
            goto L405
        L3ef:
            boolean r2 = r1 instanceof com.apple.android.music.mli.o.c
            if (r2 == 0) goto L3ff
            com.apple.android.music.mli.MLIViewModel r2 = r13.h1()
            com.apple.android.music.mli.o$c r1 = (com.apple.android.music.mli.o.c) r1
            java.lang.String r1 = r1.f45521a
            r2.startProgressBanner(r1, r13)
            goto L405
        L3ff:
            ai.n r13 = new ai.n
            r13.<init>()
            throw r13
        L405:
            if (r14 != 0) goto L49a
            android.content.Intent r14 = r13.getIntent()
            if (r14 == 0) goto L410
            r13.k1(r14)
        L410:
            android.content.Intent r14 = r13.getIntent()
            if (r14 == 0) goto L419
            j1(r14)
        L419:
            android.content.Intent r14 = r13.getIntent()
            if (r14 == 0) goto L432
            java.lang.String r1 = "com.apple.android.music.intent.showfullplayer"
            boolean r2 = r14.getBooleanExtra(r1, r3)
            if (r2 != 0) goto L428
            goto L432
        L428:
            r14.removeExtra(r1)
            com.apple.android.music.common.MainActivityViewModel r14 = r13.i1()
            r14.requestPlayerSheetExpand()
        L432:
            android.content.Intent r14 = r13.getIntent()
            if (r14 == 0) goto L443
            android.net.Uri r14 = r14.getData()
            if (r14 == 0) goto L443
            Pj.c r1 = M9.p.f12364g
            r1.e(r14)
        L443:
            ai.t r14 = r13.f40515m1
            java.lang.Object r14 = r14.getValue()
            com.apple.android.music.navigation.deeplink.z r14 = (com.apple.android.music.navigation.deeplink.z) r14
            U5.G r1 = new U5.G
            r1.<init>(r13, r0)
            r14.getClass()
            ja.c r13 = p202ja.C5107c.f60731a
            r13.getClass()
            ja.E0 r13 = p202ja.C5107c.f()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60737d
            java.lang.Object r13 = r13.d(r2, r0)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L46d
            goto L49a
        L46d:
            java.lang.ref.WeakReference<android.content.Context> r13 = r14.f45642a
            java.lang.Object r13 = r13.get()
            android.content.Context r13 = (android.content.Context) r13
            if (r13 != 0) goto L478
            goto L49a
        L478:
            t6.a r0 = new t6.a
            r0.<init>(r13)
            Ei.S r13 = new Ei.S     // Catch: java.lang.Exception -> L487
            r2 = 4
            r13.<init>(r0, r1, r14, r2)     // Catch: java.lang.Exception -> L487
            r0.i1(r13)     // Catch: java.lang.Exception -> L487
            return
        L487:
            ja.c r13 = p202ja.C5107c.f60731a
            r13.getClass()
            ja.E0 r13 = p202ja.C5107c.f()
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60737d
            r13.h(r0, r14)
            r1.invoke(r4)
        L49a:
            return
        L49b:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L49f:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L4a3:
            kotlin.jvm.internal.l.m(r8)
            throw r4
        L4a7:
            kotlin.jvm.internal.l.m(r8)
            throw r4
        L4ab:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "Could not obtain a NavController from the NavHostFragment at R.id.nav_host_fragment_activity_main. Something is very wrong."
            r13.<init>(r14)
            throw r13
        L4b3:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead."
            r13.<init>(r14)
            throw r13
        L4bb:
            java.lang.String r13 = "binding"
            kotlin.jvm.internal.l.m(r13)
            throw r4
        L4c1:
            kotlin.jvm.internal.l.m(r6)
            throw r4
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
            r4 = this;
            Oa.e r0 = Oa.e.f14891a
            r0.getClass()
            android.net.ConnectivityManager r1 = Oa.e.f14895e
            android.net.ConnectivityManager r2 = r4.f40512j1
            r3 = 0
            if (r1 != r2) goto L11
            r0.getClass()
            Oa.e.f14895e = r3
        L11:
            r4.f40512j1 = r3
            super.onDestroy()
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p398t8.c
    public final void onDownloadStateChanged(p398t8.b r5, p398t8.d r6) {
            r4 = this;
            super.onDownloadStateChanged(r5, r6)
            int[] r5 = com.apple.android.music.common.MainActivity.a.f40516a
            int r0 = r6.ordinal()
            r5 = r5[r0]
            r0 = 0
            r1 = 1
            switch(r5) {
                case 1: goto L4b;
                case 2: goto L4b;
                case 3: goto L1c;
                case 4: goto L11;
                case 5: goto L11;
                case 6: goto L11;
                default: goto L10;
            }
        L10:
            return
        L11:
            com.apple.android.music.library2.LibraryViewModel r5 = r4.f41163o0
            r5.setServiceDownloading(r0)
            com.apple.android.music.library2.LibraryViewModel r4 = r4.f41163o0
            r4.setRemainingDownloadsCount(r0)
            goto L50
        L1c:
            com.apple.android.music.download.controller.a r5 = com.apple.android.music.download.controller.a.f43025a
            r5.getClass()
            com.apple.android.music.download.controller.DownloadService$d r5 = com.apple.android.music.download.controller.a.f43027c
            if (r5 == 0) goto L36
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r5 = r5.f43022f
            java.lang.Object r5 = r5.get()
            com.apple.android.music.download.controller.DownloadService r5 = (com.apple.android.music.download.controller.DownloadService) r5
            if (r5 == 0) goto L36
            s8.g r5 = r5.f43006a
            int r5 = r5.b()
            goto L37
        L36:
            r5 = r0
        L37:
            com.apple.android.music.library2.LibraryViewModel r2 = r4.f41163o0
            boolean r3 = com.apple.android.music.download.controller.a.l()
            if (r3 == 0) goto L42
            if (r5 <= 0) goto L42
            r0 = r1
        L42:
            r2.setServiceDownloading(r0)
            com.apple.android.music.library2.LibraryViewModel r4 = r4.f41163o0
            r4.setRemainingDownloadsCount(r5)
            goto L50
        L4b:
            com.apple.android.music.library2.LibraryViewModel r4 = r4.f41163o0
            r4.setServiceDownloading(r1)
        L50:
            com.apple.android.music.download.controller.a r4 = com.apple.android.music.download.controller.a.f43025a
            r4.getClass()
            com.apple.android.music.download.controller.DownloadService$d r4 = com.apple.android.music.download.controller.a.f43027c
            if (r4 == 0) goto L68
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r4 = r4.f43022f
            java.lang.Object r4 = r4.get()
            com.apple.android.music.download.controller.DownloadService r4 = (com.apple.android.music.download.controller.DownloadService) r4
            if (r4 == 0) goto L68
            s8.g r4 = r4.f43006a
            r4.b()
        L68:
            com.apple.android.music.download.controller.a.l()
            com.apple.android.music.download.controller.a.m()
            r6.toString()
            return
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity
    public void onEventMainThread(com.apple.android.music.commerce.events.StoreFrontUpdateEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onEventMainThread(r2)
            androidx.lifecycle.d0 r1 = r1.f40508f1
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.NavTabsViewModel r1 = (com.apple.android.music.common.NavTabsViewModel) r1
            r1.getTabs()
            return
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, p089e.i, android.app.Activity
    public final void onNewIntent(android.content.Intent r4) {
            r3 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onNewIntent(r4)
            r3.k1(r4)
            android.net.Uri r0 = r4.getData()
            if (r0 != 0) goto L12
            goto L2a
        L12:
            android.os.Bundle r1 = r4.getExtras()
            if (r1 != 0) goto L19
            goto L2a
        L19:
            java.lang.String r2 = "medialibrary_pid"
            boolean r2 = r1.containsKey(r2)
            if (r2 != 0) goto L22
            goto L2a
        L22:
            r2 = 0
            r4.setData(r2)
            r2 = 4
            com.apple.android.music.navigation.deeplink.C3836e.c(r0, r3, r1, r2)
        L2a:
            j1(r4)
            java.lang.String r0 = "com.apple.android.music.intent.showfullplayer"
            r1 = 0
            boolean r2 = r4.getBooleanExtra(r0, r1)
            if (r2 != 0) goto L37
            goto L41
        L37:
            r4.removeExtra(r0)
            com.apple.android.music.common.MainActivityViewModel r0 = r3.i1()
            r0.requestPlayerSheetExpand()
        L41:
            android.net.Uri r0 = r4.getData()
            if (r0 == 0) goto L4c
            Pj.c r2 = M9.p.f12364g
            r2.e(r0)
        L4c:
            java.lang.String r0 = "intent_key_start_mli"
            boolean r1 = r4.getBooleanExtra(r0, r1)
            if (r1 == 0) goto L5a
            r3.n1()
            r4.removeExtra(r0)
        L5a:
            return
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onPostResume() {
            r3 = this;
            super.onPostResume()
            M9.p r0 = M9.p.f12358a
            r0.getClass()
            Pj.c r0 = M9.p.f12364g
            java.lang.Object r0 = r0.B()
            java.lang.Object r0 = Pj.l.b(r0)
            android.net.Uri r0 = (android.net.Uri) r0
            if (r0 == 0) goto L22
            r1 = 12
            r2 = 0
            com.apple.android.music.navigation.deeplink.C3836e.c(r0, r3, r2, r1)     // Catch: java.lang.Exception -> L1f
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L1f
            return
        L1f:
            r0.toString()
        L22:
            return
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onResume() {
            r3 = this;
            super.onResume()
            android.content.Intent r0 = r3.getIntent()
            r1 = 0
            java.lang.String r2 = "intent_key_start_mli"
            boolean r0 = r0.getBooleanExtra(r2, r1)
            if (r0 == 0) goto L1a
            r3.n1()
            android.content.Intent r0 = r3.getIntent()
            r0.removeExtra(r2)
        L1a:
            com.apple.android.music.mli.MLIViewModel r0 = r3.h1()
            com.apple.android.music.mli.o r0 = r0.evaluateResumeAction()
            boolean r1 = r0 instanceof com.apple.android.music.mli.o.c
            if (r1 == 0) goto L31
            com.apple.android.music.mli.MLIViewModel r1 = r3.h1()
            com.apple.android.music.mli.o$c r0 = (com.apple.android.music.mli.o.c) r0
            java.lang.String r0 = r0.f45521a
            r1.startProgressBanner(r0, r3)
        L31:
            return
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
            r2 = this;
            super.onStart()
            android.net.NetworkRequest$Builder r0 = new android.net.NetworkRequest$Builder
            r0.<init>()
            r1 = 16
            android.net.NetworkRequest$Builder r0 = r0.addCapability(r1)
            android.net.NetworkRequest r0 = r0.build()
            android.net.ConnectivityManager r2 = r2.f40512j1     // Catch: java.lang.Exception -> L1b
            if (r2 == 0) goto L1b
            Oa.e r1 = Oa.e.f14891a     // Catch: java.lang.Exception -> L1b
            r2.registerNetworkCallback(r0, r1)     // Catch: java.lang.Exception -> L1b
        L1b:
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStop() {
            r2 = this;
            android.net.ConnectivityManager r0 = r2.f40512j1     // Catch: java.lang.IllegalArgumentException -> L9
            if (r0 == 0) goto L9
            Oa.e r1 = Oa.e.f14891a     // Catch: java.lang.IllegalArgumentException -> L9
            r0.unregisterNetworkCallback(r1)     // Catch: java.lang.IllegalArgumentException -> L9
        L9:
            super.onStop()
            return
    }

    @Override // com.apple.android.music.mli.MLIViewModel.a
    public final void t() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "mliPageType"
            java.lang.String r2 = "mliPageTypeStart"
            r0.putString(r1, r2)
            r1 = 4
            r2 = 2131363740(0x7f0a079c, float:1.8347297E38)
            M9.p.d(r3, r2, r0, r1)
            return
    }

    @Override // com.apple.android.music.mli.MLIViewModel.a
    public final void x(java.lang.String r8, java.lang.String r9) {
            r7 = this;
            r0 = 2132018930(0x7f1406f2, float:1.967618E38)
            java.lang.String r2 = r7.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            r1 = 2132018929(0x7f1406f1, float:1.9676179E38)
            java.lang.String r3 = r7.getString(r1)
            kotlin.jvm.internal.l.f(r3, r0)
            com.apple.android.music.common.S r1 = new com.apple.android.music.common.S
            r4 = r7
            r5 = r8
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.appcompat.app.d$a r7 = new androidx.appcompat.app.d$a
            r7.<init>(r4)
            androidx.appcompat.app.d$a r7 = r7.setTitle(r5)
            androidx.appcompat.app.AlertController$b r8 = r7.f29340a
            r8.f29317f = r6
            r7.c(r2, r1)
            r7.b(r3, r1)
            r7.d()
            return
    }

    @Override // com.apple.android.music.common.activity.TopNavigationActivity, com.apple.android.music.common.activity.BaseActivity
    public final android.view.View y0() {
            r1 = this;
            q8.S r1 = r1.f40505c1
            if (r1 == 0) goto Lc
            java.lang.String r0 = "mainContainer"
            android.view.View r1 = r1.f71053d0
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Lc:
            java.lang.String r1 = "binding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }
}
