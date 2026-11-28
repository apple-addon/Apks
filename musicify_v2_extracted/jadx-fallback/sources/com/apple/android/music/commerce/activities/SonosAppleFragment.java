package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/activities/SonosAppleFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SonosAppleFragment extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.AbstractC5985l0 f39953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, java.lang.String> f39954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.d0 f39955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f39956d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.activities.SonosAppleFragment$onCreate$1", f = "SonosAppleFragment.kt", l = {61}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.activities.SonosAppleFragment f39958b;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAppleFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0476a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.commerce.activities.SonosAppleFragment f39959a;

            /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAppleFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0477a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f39960a = null;

                static {
                        com.apple.android.music.viewmodel.e[] r0 = com.apple.android.music.viewmodel.e.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE     // Catch: java.lang.NoSuchFieldError -> L10
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                        r2 = 1
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                    L10:
                        com.apple.android.music.commerce.activities.SonosAppleFragment.a.C0476a.C0477a.f39960a = r0
                        return
                }
            }

            public C0476a(com.apple.android.music.commerce.activities.SonosAppleFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39959a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    P9.a r1 = (P9.a) r1
                    com.apple.android.music.viewmodel.e r1 = r1.f15327a
                    int[] r2 = com.apple.android.music.commerce.activities.SonosAppleFragment.a.C0476a.C0477a.f39960a
                    int r1 = r1.ordinal()
                    r1 = r2[r1]
                    r2 = 1
                    if (r1 != r2) goto L4d
                    boolean r1 = A.b.g()
                    com.apple.android.music.commerce.activities.SonosAppleFragment r0 = r0.f39959a
                    if (r1 != 0) goto L26
                    com.apple.android.music.commerce.SonosViewModel r1 = r0.e1()
                    java.lang.String r2 = "User Cancelled"
                    android.content.Intent r1 = r1.getErrorIntent(r2)
                    r2 = 0
                    r0.d1(r2, r1)
                    goto L4d
                L26:
                    Qb.a r1 = Qb.a.f15781a
                    r1.getClass()
                    boolean r1 = Qb.a.j()
                    if (r1 == 0) goto L35
                    r0.f1()
                    goto L4d
                L35:
                    androidx.fragment.app.t r0 = r0.getActivity()
                    boolean r1 = r0 instanceof com.apple.android.music.commerce.activities.p
                    if (r1 == 0) goto L40
                    com.apple.android.music.commerce.activities.p r0 = (com.apple.android.music.commerce.activities.p) r0
                    goto L41
                L40:
                    r0 = 0
                L41:
                    if (r0 == 0) goto L4d
                    com.apple.android.music.utils.K0 r1 = new com.apple.android.music.utils.K0
                    java.lang.String r2 = "sonosauth"
                    r1.<init>(r2)
                    r0.W(r1)
                L4d:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(com.apple.android.music.commerce.activities.SonosAppleFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.activities.SonosAppleFragment.a> r2) {
                r0 = this;
                r0.f39958b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.commerce.activities.SonosAppleFragment$a r1 = new com.apple.android.music.commerce.activities.SonosAppleFragment$a
                com.apple.android.music.commerce.activities.SonosAppleFragment r0 = r0.f39958b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.activities.SonosAppleFragment$a r0 = (com.apple.android.music.commerce.activities.SonosAppleFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39957a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L31
            L15:
                p020ai.r.b(r5)
                P9.f r5 = P9.f.f15333a
                r5.getClass()
                Qj.k0 r5 = P9.f.f15342j
                com.apple.android.music.commerce.activities.SonosAppleFragment$a$a r1 = new com.apple.android.music.commerce.activities.SonosAppleFragment$a$a
                com.apple.android.music.commerce.activities.SonosAppleFragment r3 = r4.f39958b
                r1.<init>(r3)
                r4.f39957a = r2
                Qj.i0 r5 = r5.f16132a
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L31
                return r0
            L31:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.activities.SonosAppleFragment f39961a;

        public b(com.apple.android.music.commerce.activities.SonosAppleFragment r1) {
                r0 = this;
                r0.f39961a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.commerce.activities.SonosAppleFragment r0 = r0.f39961a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.activities.SonosAppleFragment.b f39962a;

        public c(com.apple.android.music.commerce.activities.SonosAppleFragment.b r1) {
                r0 = this;
                r0.f39962a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.commerce.activities.SonosAppleFragment$b r0 = r0.f39962a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f39963a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f39963a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f39963a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f39964a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f39964a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f39964a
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
        public final /* synthetic */ com.apple.android.music.commerce.activities.SonosAppleFragment f39965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f39966b;

        public f(com.apple.android.music.commerce.activities.SonosAppleFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f39965a = r1
                r0.f39966b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f39966b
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
                com.apple.android.music.commerce.activities.SonosAppleFragment r2 = r2.f39965a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public SonosAppleFragment() {
            r5 = this;
            r5.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.f39954b = r0
            com.apple.android.music.commerce.activities.SonosAppleFragment$b r0 = new com.apple.android.music.commerce.activities.SonosAppleFragment$b
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.commerce.activities.SonosAppleFragment$c r2 = new com.apple.android.music.commerce.activities.SonosAppleFragment$c
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.commerce.SonosViewModel> r2 = com.apple.android.music.commerce.SonosViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.commerce.activities.SonosAppleFragment$d r2 = new com.apple.android.music.commerce.activities.SonosAppleFragment$d
            r2.<init>(r0)
            com.apple.android.music.commerce.activities.SonosAppleFragment$e r3 = new com.apple.android.music.commerce.activities.SonosAppleFragment$e
            r3.<init>(r0)
            com.apple.android.music.commerce.activities.SonosAppleFragment$f r4 = new com.apple.android.music.commerce.activities.SonosAppleFragment$f
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f39955c = r0
            return
    }

    public final void d1(int r4, android.content.Intent r5) {
            r3 = this;
            boolean r0 = r3.f39956d
            if (r0 == 0) goto L5
            goto L33
        L5:
            r0 = 1
            r3.f39956d = r0
            P9.a r0 = new P9.a
            com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.SONOS_AUTH_RESULT
            com.apple.android.music.commerce.activities.d r2 = new com.apple.android.music.commerce.activities.d
            r2.<init>(r4, r5)
            r0.<init>(r1, r2)
            P9.f.a(r0)
            O4.w r4 = E1.M.g(r3)     // Catch: java.lang.Throwable -> L24
            boolean r4 = r4.f()     // Catch: java.lang.Throwable -> L24
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L24
            goto L29
        L24:
            r4 = move-exception
            ai.q$a r4 = p020ai.r.a(r4)
        L29:
            java.lang.Throwable r4 = p020ai.q.a(r4)
            if (r4 != 0) goto L30
            goto L33
        L30:
            r3.dismissAllowingStateLoss()
        L33:
            return
    }

    public final com.apple.android.music.commerce.SonosViewModel e1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f39955c
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.commerce.SonosViewModel r0 = (com.apple.android.music.commerce.SonosViewModel) r0
            return r0
    }

    public final void f1() {
            r6 = this;
            android.os.Bundle r0 = r6.getArguments()
            if (r0 == 0) goto L4b
            java.lang.String r1 = "url"
            java.lang.String r0 = r0.getString(r1)
            if (r0 == 0) goto L4b
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.util.Set r1 = r0.getQueryParameterNames()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            kotlin.jvm.internal.l.d(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L29:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L3f
            java.lang.Object r4 = r1.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = r0.getQueryParameter(r4)
            if (r5 == 0) goto L29
            r3.put(r4, r5)
            goto L29
        L3f:
            java.lang.String r0 = "request_params"
            r2.putSerializable(r0, r3)
            com.apple.android.music.commerce.SonosViewModel r0 = r6.e1()
            r0.parseArguments(r2)
        L4b:
            q8.l0 r0 = r6.f39953a
            if (r0 == 0) goto L5b
            q8.jg r0 = r0.f72827Z
            if (r0 == 0) goto L5b
            android.view.View r0 = r0.f30564d
            if (r0 == 0) goto L5b
            r1 = 0
            r0.setVisibility(r1)
        L5b:
            q8.l0 r0 = r6.f39953a
            if (r0 == 0) goto L75
            q8.jg r0 = r0.f72827Z
            if (r0 == 0) goto L75
            android.view.View r0 = r0.f30564d
            if (r0 == 0) goto L75
            android.content.Context r1 = r6.requireContext()
            r2 = 2131232753(0x7f0807f1, float:1.8081624E38)
            android.graphics.drawable.Drawable r1 = r1.getDrawable(r2)
            r0.setBackground(r1)
        L75:
            q8.l0 r0 = r6.f39953a
            r1 = 8
            if (r0 == 0) goto L86
            q8.jg r0 = r0.f72827Z
            if (r0 == 0) goto L86
            com.apple.android.music.common.views.CustomTextView r0 = r0.f72757d0
            if (r0 == 0) goto L86
            r0.setVisibility(r1)
        L86:
            q8.l0 r0 = r6.f39953a
            if (r0 == 0) goto L95
            q8.jg r0 = r0.f72827Z
            if (r0 == 0) goto L95
            com.apple.android.music.common.views.CustomTextView r0 = r0.f72751X
            if (r0 == 0) goto L95
            r0.setVisibility(r1)
        L95:
            q8.l0 r0 = r6.f39953a
            if (r0 == 0) goto La4
            q8.jg r0 = r0.f72827Z
            if (r0 == 0) goto La4
            com.apple.android.music.common.views.CustomTextView r0 = r0.f72753Z
            if (r0 == 0) goto La4
            r0.setVisibility(r1)
        La4:
            q8.l0 r0 = r6.f39953a
            if (r0 == 0) goto Lba
            q8.jg r0 = r0.f72827Z
            if (r0 == 0) goto Lba
            com.apple.android.music.common.views.CustomTextView r0 = r0.f72758e0
            if (r0 == 0) goto Lba
            r1 = 2132019895(0x7f140ab7, float:1.9678138E38)
            java.lang.String r1 = r6.getString(r1)
            r0.setText(r1)
        Lba:
            q8.l0 r0 = r6.f39953a
            if (r0 == 0) goto Le0
            q8.jg r0 = r0.f72827Z
            if (r0 == 0) goto Le0
            com.apple.android.music.common.views.CustomTextView r0 = r0.f72754a0
            if (r0 == 0) goto Le0
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            java.lang.String r1 = r1.userEmail()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2132019894(0x7f140ab6, float:1.9678136E38)
            java.lang.String r1 = r6.getString(r2, r1)
            r0.setText(r1)
        Le0:
            q8.l0 r0 = r6.f39953a
            r1 = 0
            if (r0 == 0) goto Lec
            q8.jg r0 = r0.f72827Z
            if (r0 == 0) goto Lec
            com.apple.android.music.common.views.CustomTextButton r0 = r0.f72755b0
            goto Led
        Lec:
            r0 = r1
        Led:
            if (r0 == 0) goto Lf9
            r2 = 2132018073(0x7f140399, float:1.9674442E38)
            java.lang.String r2 = r6.getString(r2)
            r0.setText(r2)
        Lf9:
            if (r0 == 0) goto L104
            a7.f r2 = new a7.f
            r3 = 1
            r2.<init>(r6, r3)
            r0.setOnClickListener(r2)
        L104:
            q8.l0 r0 = r6.f39953a
            if (r0 == 0) goto L10e
            q8.jg r0 = r0.f72827Z
            if (r0 == 0) goto L10e
            android.widget.ImageView r1 = r0.f72752Y
        L10e:
            if (r1 == 0) goto L119
            a7.g r0 = new a7.g
            r2 = 1
            r0.<init>(r6, r2)
            r1.setOnClickListener(r0)
        L119:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @p020ai.InterfaceC2824d
    public final void onActivityResult(int r2, int r3, android.content.Intent r4) {
            r1 = this;
            r0 = 1007(0x3ef, float:1.411E-42)
            if (r2 != r0) goto Le
            r0 = -1
            if (r3 != r0) goto Le
            java.util.Objects.toString(r4)
            r1.f1()
            return
        Le:
            r0 = 1009(0x3f1, float:1.414E-42)
            if (r2 != r0) goto L16
            r1.d1(r3, r4)
            return
        L16:
            r2 = 0
            r3 = 0
            r1.d1(r2, r3)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            androidx.lifecycle.x r3 = E.a.g(r2)
            com.apple.android.music.commerce.activities.SonosAppleFragment$a r0 = new com.apple.android.music.commerce.activities.SonosAppleFragment$a
            r1 = 0
            r0.<init>(r2, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r5 = "inflater"
            kotlin.jvm.internal.l.g(r3, r5)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131558478(0x7f0d004e, float:1.8742273E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            q8.l0 r3 = (p338q8.AbstractC5985l0) r3
            r2.f39953a = r3
            if (r3 == 0) goto L18
            android.view.View r2 = r3.f30564d
            return r2
        L18:
            r2 = 0
            return r2
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            r0 = 0
            r1.f39953a = r0
            super.onDestroy()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r8 = this;
            androidx.fragment.app.t r0 = r8.getActivity()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L8f
            android.app.Dialog r0 = r8.getDialog()
            if (r0 == 0) goto Lc0
            android.app.Dialog r0 = r8.getDialog()
            kotlin.jvm.internal.l.d(r0)
            android.view.Window r0 = r0.getWindow()
            android.util.DisplayMetrics r3 = new android.util.DisplayMetrics
            r3.<init>()
            androidx.fragment.app.t r4 = r8.getActivity()
            if (r4 == 0) goto L2f
            java.lang.String r5 = "window"
            java.lang.Object r4 = r4.getSystemService(r5)
            goto L30
        L2f:
            r4 = r2
        L30:
            java.lang.String r5 = "null cannot be cast to non-null type android.view.WindowManager"
            kotlin.jvm.internal.l.e(r4, r5)
            android.view.WindowManager r4 = (android.view.WindowManager) r4
            android.view.Display r4 = r4.getDefaultDisplay()
            r4.getMetrics(r3)
            android.content.res.Resources r4 = r8.getResources()
            java.lang.String r5 = "getResources(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r5 = 2131165470(0x7f07011e, float:1.7945158E38)
            float r5 = r4.getDimension(r5)
            int r5 = (int) r5
            r6 = 2131165467(0x7f07011b, float:1.7945152E38)
            float r4 = r4.getDimension(r6)
            int r4 = (int) r4
            int r6 = r3.heightPixels
            androidx.fragment.app.t r7 = r8.getActivity()
            int r7 = com.apple.android.music.utils.f1.i(r7)
            if (r7 != 0) goto L68
            float r3 = r3.density
            int r3 = (int) r3
            int r7 = r3 * 21
        L68:
            int r7 = r7 * 2
            int r6 = r6 - r7
            int r3 = java.lang.Math.min(r6, r4)
            if (r0 == 0) goto L74
            r0.setLayout(r5, r3)
        L74:
            if (r0 == 0) goto L7b
            r3 = 17
            r0.setGravity(r3)
        L7b:
            if (r0 == 0) goto L81
            android.view.WindowManager$LayoutParams r2 = r0.getAttributes()
        L81:
            if (r2 == 0) goto L85
            r2.x = r1
        L85:
            if (r2 == 0) goto L89
            r2.y = r1
        L89:
            if (r0 == 0) goto Lc0
            r0.setAttributes(r2)
            goto Lc0
        L8f:
            android.app.Dialog r0 = r8.getDialog()
            if (r0 == 0) goto Lc0
            android.app.Dialog r0 = r8.getDialog()
            kotlin.jvm.internal.l.d(r0)
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto La6
            r3 = -1
            r0.setLayout(r3, r3)
        La6:
            if (r0 == 0) goto Lad
            r3 = 80
            r0.setGravity(r3)
        Lad:
            if (r0 == 0) goto Lb3
            android.view.WindowManager$LayoutParams r2 = r0.getAttributes()
        Lb3:
            if (r2 == 0) goto Lb7
            r2.x = r1
        Lb7:
            if (r2 == 0) goto Lbb
            r2.y = r1
        Lbb:
            if (r0 == 0) goto Lc0
            r0.setAttributes(r2)
        Lc0:
            super.onResume()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r11, android.os.Bundle r12) {
            r10 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r11, r0)
            super.onViewCreated(r11, r12)
            android.content.Context r11 = r10.getContext()
            java.lang.String r12 = "sonosauth"
            boolean r11 = com.apple.android.music.utils.J0.h(r11, r12)
            r0 = 0
            if (r11 == 0) goto L50
            q8.l0 r11 = r10.f39953a
            if (r11 == 0) goto L25
            q8.Vf r11 = r11.f72826Y
            if (r11 == 0) goto L25
            com.apple.android.music.common.views.Loader r11 = r11.f71396X
            if (r11 == 0) goto L25
            r1 = 1
            r11.e(r1)
        L25:
            Qb.a r11 = Qb.a.f15781a
            r11.getClass()
            boolean r11 = Qb.a.j()
            if (r11 != 0) goto L46
            androidx.fragment.app.t r10 = r10.getActivity()
            boolean r11 = r10 instanceof com.apple.android.music.commerce.activities.p
            if (r11 == 0) goto L3b
            r0 = r10
            com.apple.android.music.commerce.activities.p r0 = (com.apple.android.music.commerce.activities.p) r0
        L3b:
            if (r0 == 0) goto Lc4
            com.apple.android.music.utils.K0 r10 = new com.apple.android.music.utils.K0
            r10.<init>(r12)
            r0.W(r10)
            return
        L46:
            boolean r11 = Qb.a.j()
            if (r11 == 0) goto Lc4
            r10.f1()
            return
        L50:
            android.os.Bundle r11 = r10.getArguments()
            if (r11 == 0) goto L62
            java.lang.String r1 = "content_uri"
            java.lang.String r11 = r11.getString(r1)
            if (r11 == 0) goto L62
            android.net.Uri r0 = android.net.Uri.parse(r11)
        L62:
            java.util.Objects.toString(r0)
            if (r0 == 0) goto Lc4
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            r10.f39954b = r11
            java.util.Set r11 = r0.getQueryParameterNames()
            java.util.Iterator r11 = r11.iterator()
        L76:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L8c
            java.lang.Object r1 = r11.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r10.f39954b
            java.lang.String r3 = r0.getQueryParameter(r1)
            r2.put(r1, r3)
            goto L76
        L8c:
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.util.HashMap<java.lang.String, java.lang.String> r11 = r10.f39954b
            java.lang.String r1 = "deepLink"
            java.lang.String r2 = "true"
            r11.put(r1, r2)
            java.lang.String r11 = "url"
            java.lang.String r0 = r0.toString()
            r6.putString(r11, r0)
            java.lang.String r11 = "bag_key"
            r6.putString(r11, r12)
            java.util.HashMap<java.lang.String, java.lang.String> r11 = r10.f39954b
            java.lang.String r12 = "request_params"
            r6.putSerializable(r12, r11)
            java.lang.String r11 = "intentFlag"
            r12 = 33554432(0x2000000, float:9.403955E-38)
            r6.putInt(r11, r12)
            O4.w r4 = E1.M.g(r10)
            r7 = 0
            r8 = 0
            r5 = 2131364380(0x7f0a0a1c, float:1.8348595E38)
            r9 = 12
            M9.p.p(r4, r5, r6, r7, r8, r9)
        Lc4:
            return
    }
}
