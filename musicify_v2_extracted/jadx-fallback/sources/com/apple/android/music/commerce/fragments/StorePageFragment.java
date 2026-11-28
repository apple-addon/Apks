package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\f\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/commerce/fragments/StorePageFragment;", "Lcom/apple/android/music/commerce/fragments/F;", "", "Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;", "<init>", "()V", "Lcom/apple/android/music/commerce/events/InitiateSubscriptionPurchaseEvent;", "event", "", "onEvent", "(Lcom/apple/android/music/commerce/events/InitiateSubscriptionPurchaseEvent;)V", "Lcom/apple/android/music/commerce/events/CreateAccountEvent;", "onEventMainThread", "(Lcom/apple/android/music/commerce/events/CreateAccountEvent;)V", "Lcom/apple/android/music/commerce/events/LogoutEvent;", "(Lcom/apple/android/music/commerce/events/LogoutEvent;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class StorePageFragment extends com.apple.android.music.commerce.fragments.F implements com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f40134L = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p152h.c<p152h.j> f40135H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.widget.FrameLayout f40136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G7.e f40137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.content.Intent f40138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f40139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.commerce.fragments.D f40140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f40141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.appcompat.widget.Toolbar f40142h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView f40143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40144k;
    public java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40145x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40146y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40147a = null;

        static {
                Qb.g[] r0 = Qb.g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Qb.g r1 = Qb.g.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Qb.g r1 = Qb.g.CANCELLED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Qb.g r1 = Qb.g.FAILED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.commerce.fragments.StorePageFragment.a.f40147a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$initiateSubscriptionPurchase$1$1", f = "StorePageFragment.kt", l = {624}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f40149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40150c;

        public b(java.lang.String r1, com.apple.android.music.commerce.fragments.StorePageFragment r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.StorePageFragment.b> r3) {
                r0 = this;
                r0.f40149b = r1
                r0.f40150c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.fragments.StorePageFragment$b r2 = new com.apple.android.music.commerce.fragments.StorePageFragment$b
                java.lang.String r0 = r1.f40149b
                com.apple.android.music.commerce.fragments.StorePageFragment r1 = r1.f40150c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.fragments.StorePageFragment$b r0 = (com.apple.android.music.commerce.fragments.StorePageFragment.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f40148a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L28
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Qb.a r4 = Qb.a.f15781a
                r3.f40148a = r2
                r4.getClass()
                java.lang.String r4 = r3.f40149b
                java.lang.Object r4 = Qb.a.l(r4, r3)
                if (r4 != r0) goto L28
                return r0
            L28:
                Qb.g r4 = (Qb.g) r4
                com.apple.android.music.commerce.fragments.StorePageFragment r3 = r3.f40150c
                com.apple.android.music.commerce.fragments.StorePageFragment.l1(r3, r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements androidx.lifecycle.InterfaceC2910h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40151a;

        public c(com.apple.android.music.commerce.fragments.StorePageFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f40151a = r1
                return
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onStart(androidx.lifecycle.C r2) {
                r1 = this;
                java.lang.String r0 = "owner"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.commerce.fragments.StorePageFragment r1 = r1.f40151a
                androidx.lifecycle.d0 r1 = r1.f40146y
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r1 = (com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel) r1
                r1.onStorePageStarted()
                return
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onStop(androidx.lifecycle.C r1) {
                r0 = this;
                com.apple.android.music.commerce.fragments.StorePageFragment r0 = r0.f40151a
                androidx.lifecycle.d0 r0 = r0.f40146y
                java.lang.Object r0 = r0.getValue()
                com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r0 = (com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel) r0
                r0.onStorePageStopped()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p089e.t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40152d;

        public d(com.apple.android.music.commerce.fragments.StorePageFragment r1) {
                r0 = this;
                r0.f40152d = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p089e.t
        public final void b() {
                r3 = this;
                com.apple.android.music.commerce.fragments.StorePageFragment r0 = r3.f40152d
                com.apple.android.music.commerce.WebViewModel r1 = r0.A1()
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r1 = r1.getCurrentUpButton()
                java.util.Objects.toString(r1)
                com.apple.android.music.commerce.WebViewModel r1 = r0.A1()
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r1 = r1.getCurrentUpButton()
                if (r1 == 0) goto L1b
                r0.J1(r1)
                return
            L1b:
                androidx.fragment.app.t r1 = r0.requireActivity()
                androidx.fragment.app.H r1 = r1.M()
                boolean r1 = r1.Q()
                if (r1 == 0) goto L2a
                return
            L2a:
                r1 = 0
                r2 = 0
                r0.O1(r1, r2)
                r3.f(r1)
                r0.dismiss()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40153a;

        public e(com.apple.android.music.commerce.fragments.StorePageFragment r1) {
                r0 = this;
                r0.f40153a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.StorePageFragment r0 = r0.f40153a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40154a;

        public f(com.apple.android.music.commerce.fragments.StorePageFragment r1) {
                r0 = this;
                r0.f40154a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.StorePageFragment r0 = r0.f40154a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40155a;

        public g(com.apple.android.music.commerce.fragments.StorePageFragment r1) {
                r0 = this;
                r0.f40155a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.commerce.fragments.StorePageFragment r1 = r1.f40155a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40156a;

        public h(com.apple.android.music.commerce.fragments.StorePageFragment r1) {
                r0 = this;
                r0.f40156a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.StorePageFragment r0 = r0.f40156a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40157a;

        public i(com.apple.android.music.commerce.fragments.StorePageFragment r1) {
                r0 = this;
                r0.f40157a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.StorePageFragment r0 = r0.f40157a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40158a;

        public j(com.apple.android.music.commerce.fragments.StorePageFragment r1) {
                r0 = this;
                r0.f40158a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.commerce.fragments.StorePageFragment r1 = r1.f40158a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40159a;

        public k(com.apple.android.music.commerce.fragments.StorePageFragment r1) {
                r0 = this;
                r0.f40159a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.StorePageFragment r0 = r0.f40159a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment.k f40160a;

        public l(com.apple.android.music.commerce.fragments.StorePageFragment.k r1) {
                r0 = this;
                r0.f40160a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.StorePageFragment$k r0 = r0.f40160a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40161a;

        public m(p020ai.k r1) {
                r0 = this;
                r0.f40161a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f40161a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40162a;

        public n(p020ai.k r1) {
                r0 = this;
                r0.f40162a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f40162a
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
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40164b;

        public o(com.apple.android.music.commerce.fragments.StorePageFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f40163a = r1
                r0.f40164b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f40164b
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
                com.apple.android.music.commerce.fragments.StorePageFragment r2 = r2.f40163a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public StorePageFragment() {
            r6 = this;
            r6.<init>()
            com.apple.android.music.commerce.fragments.StorePageFragment$k r0 = new com.apple.android.music.commerce.fragments.StorePageFragment$k
            r0.<init>(r6)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.commerce.fragments.StorePageFragment$l r2 = new com.apple.android.music.commerce.fragments.StorePageFragment$l
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.commerce.WebViewModel> r2 = com.apple.android.music.commerce.WebViewModel.class
            vi.d r2 = r1.b(r2)
            com.apple.android.music.commerce.fragments.StorePageFragment$m r3 = new com.apple.android.music.commerce.fragments.StorePageFragment$m
            r3.<init>(r0)
            com.apple.android.music.commerce.fragments.StorePageFragment$n r4 = new com.apple.android.music.commerce.fragments.StorePageFragment$n
            r4.<init>(r0)
            com.apple.android.music.commerce.fragments.StorePageFragment$o r5 = new com.apple.android.music.commerce.fragments.StorePageFragment$o
            r5.<init>(r6, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r2, r3, r4, r5)
            r6.f40144k = r0
            java.lang.Class<com.apple.android.music.account.DialogConnectorViewModel> r0 = com.apple.android.music.account.DialogConnectorViewModel.class
            vi.d r0 = r1.b(r0)
            com.apple.android.music.commerce.fragments.StorePageFragment$e r2 = new com.apple.android.music.commerce.fragments.StorePageFragment$e
            r2.<init>(r6)
            com.apple.android.music.commerce.fragments.StorePageFragment$f r3 = new com.apple.android.music.commerce.fragments.StorePageFragment$f
            r3.<init>(r6)
            com.apple.android.music.commerce.fragments.StorePageFragment$g r4 = new com.apple.android.music.commerce.fragments.StorePageFragment$g
            r4.<init>(r6)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r0, r2, r3, r4)
            r6.f40145x = r0
            java.lang.Class<com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel> r0 = com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel.class
            vi.d r0 = r1.b(r0)
            com.apple.android.music.commerce.fragments.StorePageFragment$h r1 = new com.apple.android.music.commerce.fragments.StorePageFragment$h
            r1.<init>(r6)
            com.apple.android.music.commerce.fragments.StorePageFragment$i r2 = new com.apple.android.music.commerce.fragments.StorePageFragment$i
            r2.<init>(r6)
            com.apple.android.music.commerce.fragments.StorePageFragment$j r3 = new com.apple.android.music.commerce.fragments.StorePageFragment$j
            r3.<init>(r6)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r0, r1, r2, r3)
            r6.f40146y = r0
            return
    }

    public static final void l1(com.apple.android.music.commerce.fragments.StorePageFragment r7, Qb.g r8) {
            r7.getClass()
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            java.util.Objects.toString(r8)
            int[] r0 = com.apple.android.music.commerce.fragments.StorePageFragment.a.f40147a
            int r8 = r8.ordinal()
            r8 = r0[r8]
            java.lang.String r0 = "');"
            java.lang.String r1 = "javascript:"
            r2 = 0
            r3 = 1
            if (r8 == r3) goto L7a
            r3 = 2
            if (r8 == r3) goto L76
            r3 = 3
            if (r8 != r3) goto L70
            long r3 = Qb.a.f15787g
            java.lang.Long r8 = java.lang.Long.valueOf(r3)
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L2e
            goto L2f
        L2e:
            r8 = 0
        L2f:
            if (r8 == 0) goto L37
            long r3 = r8.longValue()
            int r8 = (int) r3
            goto L39
        L37:
            int r8 = Qb.a.f15786f
        L39:
            r7.showLoader(r2)
            com.apple.android.music.commerce.WebViewModel r3 = r7.A1()
            r3.getBuyCallback()
            com.apple.android.music.commerce.WebViewModel r3 = r7.A1()
            java.lang.String r3 = r3.getBuyCallback()
            com.apple.android.music.commerce.WebViewModel r4 = r7.A1()
            java.lang.String r4 = r4.getBuyParams()
            java.lang.String r5 = "('error', '"
            java.lang.String r6 = "','"
            java.lang.StringBuilder r1 = A6.m.b(r1, r3, r5, r4, r6)
            r1.append(r8)
            r1.append(r0)
            java.lang.String r8 = r1.toString()
            r7.M1(r8)
            com.apple.android.music.commerce.WebViewModel r7 = r7.A1()
            r7.setPurchaseWasInProcess(r2)
            return
        L70:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        L76:
            r7.K1()
            return
        L7a:
            com.apple.android.music.commerce.WebViewModel r8 = r7.A1()
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r4 = Qb.a.f15788h
            r8.setSubscriptionStatus(r4)
            com.apple.android.music.commerce.WebViewModel r8 = r7.A1()
            java.lang.String r8 = r8.getBuyCallback()
            r7.showLoader(r2)
            com.apple.android.music.commerce.WebViewModel r2 = r7.A1()
            r2.setSubscriptionWasSuccess(r3)
            if (r8 == 0) goto La8
            com.apple.android.music.commerce.WebViewModel r2 = r7.A1()
            java.lang.String r2 = r2.getBuyParams()
            java.lang.String r3 = "('success', '"
            java.lang.String r8 = J3.C1344j.e(r1, r8, r3, r2, r0)
            r7.M1(r8)
        La8:
            com.apple.android.music.commerce.WebViewModel r8 = r7.A1()
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r8 = r8.getSubscriptionStatus()
            if (r8 == 0) goto Lb5
            r7.P1(r8)
        Lb5:
            return
    }

    public com.apple.android.music.commerce.WebViewModel A1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40144k
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.commerce.WebViewModel r0 = (com.apple.android.music.commerce.WebViewModel) r0
            return r0
    }

    public final void B1(java.lang.String r5) {
            r4 = this;
            r4.toString()
            if (r5 == 0) goto L23
            int r0 = r5.length()
            if (r0 != 0) goto Lc
            goto L23
        Lc:
            java.lang.String r0 = "<key>kind</key><string>authorization</string>"
            java.lang.String r1 = "<key>kind</key><string>default</string>"
            java.lang.String r5 = Gj.w.B(r5, r0, r1)
            lb.b r0 = D1.v.e()
            bi.y r1 = p042bi.y.f36259a
            com.apple.android.music.commerce.fragments.J r2 = new com.apple.android.music.commerce.fragments.J
            r3 = 0
            r2.<init>(r4, r3)
            p476xb.c.b(r0, r1, r5, r2)
        L23:
            return
    }

    public void C1(java.lang.Throwable r3) {
            r2 = this;
            boolean r0 = r3 instanceof android.accounts.NetworkErrorException
            r1 = 0
            if (r0 == 0) goto L8
            r2.showLoader(r1)
        L8:
            java.util.Objects.toString(r3)
            r3 = 0
            r2.O1(r1, r3)
            com.apple.android.music.utils.ExtensionsKt.w(r2)
            return
    }

    public void D1(com.apple.android.music.storeapi.modelprivate.Response r3) {
            r2 = this;
            if (r3 == 0) goto L11
            java.lang.String r0 = r3.getRequestUrl()
            com.apple.android.music.commerce.WebViewModel r1 = r2.A1()
            r1.setUrl(r0)
            r2.H1(r3)
            return
        L11:
            r3 = 0
            r0 = 0
            r2.O1(r3, r0)
            return
    }

    public final void E1(android.app.Dialog r2) {
            r1 = this;
            if (r2 == 0) goto L29
            android.view.View r0 = r2.getCurrentFocus()
            if (r0 == 0) goto L29
            androidx.fragment.app.t r1 = r1.requireActivity()
            java.lang.String r0 = "input_method"
            java.lang.Object r1 = r1.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            kotlin.jvm.internal.l.e(r1, r0)
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            android.view.View r2 = r2.getCurrentFocus()
            if (r2 == 0) goto L24
            android.os.IBinder r2 = r2.getWindowToken()
            goto L25
        L24:
            r2 = 0
        L25:
            r0 = 0
            r1.hideSoftInputFromWindow(r2, r0)
        L29:
            return
    }

    public final void F1(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            com.apple.android.music.commerce.WebViewModel r0 = r3.A1()
            r0.isPurchaseWasInProcess()
            r3.toString()
            com.apple.android.music.commerce.WebViewModel r0 = r3.A1()
            r0.setBuyParams(r4)
            if (r5 == 0) goto L1a
            com.apple.android.music.commerce.WebViewModel r0 = r3.A1()
            r0.setBuyCallback(r5)
        L1a:
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            boolean r5 = r5.isPurchaseWasInProcess()
            r0 = 1
            if (r5 == 0) goto L29
            r3.L1()
            goto L40
        L29:
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            r5.setPurchaseWasInProcess(r0)
            if (r4 == 0) goto L40
            androidx.lifecycle.x r5 = E.a.g(r3)
            com.apple.android.music.commerce.fragments.StorePageFragment$b r1 = new com.apple.android.music.commerce.fragments.StorePageFragment$b
            r2 = 0
            r1.<init>(r4, r3, r2)
            r4 = 3
            Nj.C1699g.c(r5, r2, r2, r1, r4)
        L40:
            r3.showLoader(r0)
            return
    }

    public boolean G1() {
            r0 = this;
            com.apple.android.music.commerce.WebViewModel r0 = r0.A1()
            boolean r0 = r0.isPurchaseWasInProcess()
            return r0
    }

    public final void H1(com.apple.android.music.storeapi.modelprivate.Response r14) {
            r13 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r14, r0)
            com.apple.android.music.commerce.WebViewModel r0 = r13.A1()
            java.lang.String r0 = r0.getUrl()
            if (r0 == 0) goto L177
            androidx.fragment.app.t r1 = r13.getActivity()
            com.apple.android.music.commerce.WebViewModel r2 = r13.A1()
            r2.getReason()
            java.util.Objects.toString(r1)
            androidx.fragment.app.t r1 = r13.getActivity()
            if (r1 == 0) goto L177
            boolean r1 = r1.isFinishing()
            if (r1 != 0) goto L177
            G7.e r1 = r13.f40137c
            if (r1 == 0) goto L177
            r2 = 0
            r1.clearCache(r2)
            com.apple.android.music.commerce.WebViewModel r1 = r13.A1()
            r1.initITunes(r0, r13)
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r14.getHeaders()
            java.util.List r1 = r1.getEntries()
            android.webkit.CookieManager r3 = android.webkit.CookieManager.getInstance()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.Iterator r1 = r1.iterator()
        L4d:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L152
            java.lang.Object r5 = r1.next()
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r6 = r5.getSecond()
            boolean r6 = r6 instanceof java.lang.String
            if (r6 == 0) goto L4d
            java.lang.Object r6 = r5.getSecond()
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.l.e(r6, r7)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r5.getFirst()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r8 = "set-cookie"
            r9 = 1
            boolean r7 = Gj.w.y(r7, r8, r9)
            if (r7 == 0) goto L88
            java.lang.String r5 = "wosid-lite=;"
            boolean r5 = Gj.A.F(r6, r5, r2)
            if (r5 == 0) goto L84
            goto L4d
        L84:
            r3.setCookie(r0, r6)
            goto L4d
        L88:
            java.lang.Object r7 = r5.getFirst()
            java.lang.String r7 = (java.lang.String) r7
            java.util.Locale r8 = java.util.Locale.getDefault()
            java.lang.String r10 = "getDefault(...)"
            kotlin.jvm.internal.l.f(r8, r10)
            java.lang.String r7 = r7.toLowerCase(r8)
            java.lang.String r8 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            java.lang.String r11 = "x-apple"
            boolean r7 = Gj.w.E(r7, r11, r2)
            if (r7 != 0) goto Lc4
            java.lang.Object r7 = r5.getFirst()
            java.lang.String r7 = (java.lang.String) r7
            java.util.Locale r11 = java.util.Locale.getDefault()
            kotlin.jvm.internal.l.f(r11, r10)
            java.lang.String r7 = r7.toLowerCase(r11)
            kotlin.jvm.internal.l.f(r7, r8)
            java.lang.String r8 = "expires"
            boolean r7 = Gj.w.E(r7, r8, r2)
            if (r7 == 0) goto L4d
        Lc4:
            java.lang.Object r5 = r5.getFirst()
            java.lang.String r5 = (java.lang.String) r5
            int r7 = r5.length()
            int r7 = r7 - r9
            r8 = r2
            r10 = r8
        Ld1:
            r11 = 32
            if (r8 > r7) goto Lf6
            if (r10 != 0) goto Ld9
            r12 = r8
            goto Lda
        Ld9:
            r12 = r7
        Lda:
            char r12 = r5.charAt(r12)
            int r12 = kotlin.jvm.internal.l.h(r12, r11)
            if (r12 > 0) goto Le6
            r12 = r9
            goto Le7
        Le6:
            r12 = r2
        Le7:
            if (r10 != 0) goto Lf0
            if (r12 != 0) goto Led
            r10 = r9
            goto Ld1
        Led:
            int r8 = r8 + 1
            goto Ld1
        Lf0:
            if (r12 != 0) goto Lf3
            goto Lf6
        Lf3:
            int r7 = r7 + (-1)
            goto Ld1
        Lf6:
            int r7 = r7 + 1
            java.lang.CharSequence r5 = r5.subSequence(r8, r7)
            java.lang.String r5 = r5.toString()
            int r7 = r6.length()
            int r7 = r7 - r9
            r8 = r2
            r10 = r8
        L107:
            if (r8 > r7) goto L12a
            if (r10 != 0) goto L10d
            r12 = r8
            goto L10e
        L10d:
            r12 = r7
        L10e:
            char r12 = r6.charAt(r12)
            int r12 = kotlin.jvm.internal.l.h(r12, r11)
            if (r12 > 0) goto L11a
            r12 = r9
            goto L11b
        L11a:
            r12 = r2
        L11b:
            if (r10 != 0) goto L124
            if (r12 != 0) goto L121
            r10 = r9
            goto L107
        L121:
            int r8 = r8 + 1
            goto L107
        L124:
            if (r12 != 0) goto L127
            goto L12a
        L127:
            int r7 = r7 + (-1)
            goto L107
        L12a:
            int r7 = r7 + 1
            java.lang.CharSequence r6 = r6.subSequence(r8, r7)
            java.lang.String r6 = r6.toString()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r5)
            java.lang.String r5 = "="
            r7.append(r5)
            r7.append(r6)
            java.lang.String r5 = r7.toString()
            r3.setCookie(r0, r5)
            java.lang.String r6 = "Cookie"
            r4.put(r6, r5)
            goto L4d
        L152:
            com.apple.android.music.commerce.WebViewModel r1 = r13.A1()
            r1.setCookies(r4)
            java.lang.String r1 = ""
            java.lang.String r1 = Gj.w.B(r0, r0, r1)
            G7.e r4 = r13.f40137c
            if (r4 == 0) goto L174
            java.lang.String r5 = r0.concat(r1)
            java.lang.String r6 = r14.bodyAsString()
            java.lang.String r9 = "about:blank"
            java.lang.String r7 = "text/html"
            java.lang.String r8 = "UTF-8"
            r4.loadDataWithBaseURL(r5, r6, r7, r8, r9)
        L174:
            r3.flush()
        L177:
            return
    }

    public final void I1(java.lang.String r10, java.util.Map r11, java.util.HashMap r12) {
            r9 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r10, r0)
            java.util.Objects.toString(r12)
            java.util.Objects.toString(r11)
            r0 = 1
            if (r11 == 0) goto La8
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L16:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto Le6
            java.lang.Object r1 = r11.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            int r3 = r2.length()
            int r3 = r3 - r0
            r4 = 0
            r5 = r4
            r6 = r5
        L36:
            r7 = 32
            if (r5 > r3) goto L5b
            if (r6 != 0) goto L3e
            r8 = r5
            goto L3f
        L3e:
            r8 = r3
        L3f:
            char r8 = r2.charAt(r8)
            int r8 = kotlin.jvm.internal.l.h(r8, r7)
            if (r8 > 0) goto L4b
            r8 = r0
            goto L4c
        L4b:
            r8 = r4
        L4c:
            if (r6 != 0) goto L55
            if (r8 != 0) goto L52
            r6 = r0
            goto L36
        L52:
            int r5 = r5 + 1
            goto L36
        L55:
            if (r8 != 0) goto L58
            goto L5b
        L58:
            int r3 = r3 + (-1)
            goto L36
        L5b:
            int r3 = r3 + 1
            java.lang.CharSequence r2 = r2.subSequence(r5, r3)
            java.lang.String r2 = r2.toString()
            int r3 = r1.length()
            int r3 = r3 - r0
            r5 = r4
            r6 = r5
        L6c:
            if (r5 > r3) goto L8f
            if (r6 != 0) goto L72
            r8 = r5
            goto L73
        L72:
            r8 = r3
        L73:
            char r8 = r1.charAt(r8)
            int r8 = kotlin.jvm.internal.l.h(r8, r7)
            if (r8 > 0) goto L7f
            r8 = r0
            goto L80
        L7f:
            r8 = r4
        L80:
            if (r6 != 0) goto L89
            if (r8 != 0) goto L86
            r6 = r0
            goto L6c
        L86:
            int r5 = r5 + 1
            goto L6c
        L89:
            if (r8 != 0) goto L8c
            goto L8f
        L8c:
            int r3 = r3 + (-1)
            goto L6c
        L8f:
            int r3 = r3 + 1
            java.lang.CharSequence r1 = r1.subSequence(r5, r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "="
            java.lang.String r1 = J3.C1334e.a(r2, r3, r1)
            android.webkit.CookieManager r2 = android.webkit.CookieManager.getInstance()
            r2.setCookie(r10, r1)
            goto L16
        La8:
            if (r12 == 0) goto Le6
            java.lang.String r11 = "Cookie"
            boolean r1 = r12.containsKey(r11)
            if (r1 != r0) goto Le6
            java.lang.Object r0 = r12.get(r11)
            java.util.Objects.toString(r0)
            java.lang.Object r11 = r12.get(r11)
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto Le6
            java.lang.String r0 = ";"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 6
            java.util.List r11 = Gj.A.a0(r11, r0, r1)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        Ld2:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Le6
            java.lang.Object r0 = r11.next()
            java.lang.String r0 = (java.lang.String) r0
            android.webkit.CookieManager r1 = android.webkit.CookieManager.getInstance()
            r1.setCookie(r10, r0)
            goto Ld2
        Le6:
            G7.e r9 = r9.f40137c
            if (r9 == 0) goto Lf3
            if (r12 != 0) goto Lf0
            r9.loadUrl(r10)
            return
        Lf0:
            r9.loadUrl(r10, r12)
        Lf3:
            return
    }

    public final void J1(com.apple.android.music.commerce.jsinterface.ITunes.JSButtons r4) {
            r3 = this;
            java.lang.String r4 = r4.getActionOnClick()
            java.lang.String r0 = "javascript:iTunes.clickFunction('"
            java.lang.String r1 = "');"
            java.lang.String r4 = F9.j.c(r0, r4, r1)
            com.apple.android.music.commerce.WebViewModel r0 = r3.A1()
            com.apple.android.music.commerce.jsinterface.ITunes r0 = r0.getITunes()
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.getProtocolString()
            if (r0 != 0) goto L1e
        L1c:
            java.lang.String r0 = ""
        L1e:
            com.apple.android.music.commerce.WebViewModel r1 = r3.A1()
            r2 = 1
            java.util.Map r0 = r1.getCookies(r2, r0)
            java.lang.String r1 = "url"
            kotlin.jvm.internal.l.g(r4, r1)
            r1 = 0
            r3.I1(r4, r0, r1)
            return
    }

    public final void K1() {
            r6 = this;
            r0 = 0
            r6.showLoader(r0)
            com.apple.android.music.commerce.WebViewModel r1 = r6.A1()
            java.lang.String r1 = r1.getBuyCallback()
            if (r1 == 0) goto L23
            com.apple.android.music.commerce.WebViewModel r2 = r6.A1()
            java.lang.String r2 = r2.getBuyParams()
            java.lang.String r3 = "javascript:"
            java.lang.String r4 = "('canceled', '"
            java.lang.String r5 = "');"
            java.lang.String r1 = J3.C1344j.e(r3, r1, r4, r2, r5)
            r6.M1(r1)
        L23:
            com.apple.android.music.commerce.WebViewModel r6 = r6.A1()
            r6.setPurchaseWasInProcess(r0)
            return
    }

    public final void L1() {
            r5 = this;
            r5.toString()
            r0 = 0
            r5.showLoader(r0)
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            java.lang.String r0 = r0.getBuyCallback()
            androidx.fragment.app.t r1 = r5.getActivity()
            java.util.Objects.toString(r1)
            if (r0 == 0) goto L2d
            com.apple.android.music.commerce.WebViewModel r1 = r5.A1()
            java.lang.String r1 = r1.getBuyParams()
            java.lang.String r2 = "javascript:"
            java.lang.String r3 = "('reinitiated', '"
            java.lang.String r4 = "');"
            java.lang.String r0 = J3.C1344j.e(r2, r0, r3, r1, r4)
            r5.M1(r0)
        L2d:
            return
    }

    public final void M1(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "js"
            kotlin.jvm.internal.l.g(r3, r0)
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L25
            r2.getActivity()
            androidx.fragment.app.t r0 = r2.getActivity()
            if (r0 == 0) goto L2d
            com.apple.android.music.commerce.fragments.G r1 = new com.apple.android.music.commerce.fragments.G
            r1.<init>(r3, r2)
            r0.runOnUiThread(r1)
            return
        L25:
            G7.e r2 = r2.f40137c
            if (r2 == 0) goto L2d
            r0 = 0
            r2.evaluateJavascript(r3, r0)
        L2d:
            return
    }

    public final void N1(java.lang.String r7, boolean r8, boolean r9, java.lang.String r10, java.lang.String r11) {
            r6 = this;
            r3 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r10
            r5 = r11
            android.content.Intent r6 = r0.z1(r1, r2, r3, r4, r5)
            if (r6 == 0) goto L15
            android.os.Bundle r6 = r6.getExtras()
            if (r6 == 0) goto L15
            r6.size()
        L15:
            r3 = r9
            android.content.Intent r6 = r0.z1(r1, r2, r3, r4, r5)
            java.util.Objects.toString(r6)
            r7 = 0
            r8 = 0
            if (r6 == 0) goto L3b
            android.os.Bundle r9 = r6.getExtras()
            if (r9 == 0) goto L3b
            int r9 = r9.size()
            if (r9 <= 0) goto L37
            java.lang.String r7 = "page_context"
            r6.putExtra(r7, r1)
            r7 = -1
            r0.O1(r7, r6)
            goto L3e
        L37:
            r0.O1(r8, r7)
            goto L3e
        L3b:
            r0.O1(r8, r7)
        L3e:
            com.apple.android.music.commerce.WebViewModel r6 = r0.A1()
            r6.onPageClosed()
            r0.dismissAllowingStateLoss()
            return
    }

    public final void O1(int r4, android.content.Intent r5) {
            r3 = this;
            com.apple.android.music.commerce.WebViewModel r0 = r3.A1()
            androidx.fragment.app.o r0 = r0.getTargetFragment()
            androidx.fragment.app.t r1 = r3.getActivity()
            com.apple.android.music.commerce.WebViewModel r2 = r3.A1()
            r2.getRequestCode()
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r1)
            r3.toString()
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.apple.android.music.commerce.fragments.K r1 = new com.apple.android.music.commerce.fragments.K
            r1.<init>(r3, r4, r5)
            r0.post(r1)
            return
    }

    public final void P1(com.apple.android.music.storeapi.model.responses.SubscriptionStatus r3) {
            r2 = this;
            java.lang.String r3 = com.apple.android.music.commerce.jsinterface.ITunes.getSubscriptionResponseWrapped(r3)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "javascript:Android.subscriptionStatusChange( '"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = "');"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.M1(r3)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public void f1() {
            r1 = this;
            boolean r0 = r1.f40141g
            if (r0 == 0) goto L7
            super.f1()
        L7:
            return
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public void g1(com.apple.android.music.storeapi.model.Error r7) {
            r6 = this;
            com.apple.android.music.commerce.WebViewModel r0 = r6.A1()
            android.os.Bundle r0 = r0.getHttpRequestResumeBundle()
            com.apple.android.music.commerce.WebViewModel r1 = r6.A1()
            r1.getPageType()
            java.util.Objects.toString(r0)
            r1 = 0
            if (r0 == 0) goto L47
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r0 = com.apple.android.music.utils.StoreListener.f51171a
            com.apple.android.music.utils.StoreListener$a r0 = com.apple.android.music.utils.StoreListener.a.DISMISS_SIGNIN_DIALOG
            java.lang.String r2 = "value"
            kotlin.jvm.internal.l.g(r0, r2)
            r0.toString()
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener$a> r2 = com.apple.android.music.utils.StoreListener.f51176f
            if (r2 == 0) goto L28
            r2.postEvent(r0)
        L28:
            com.apple.android.music.commerce.WebViewModel r0 = r6.A1()
            com.apple.android.music.commerce.WebViewModel r2 = r6.A1()
            android.os.Bundle r2 = r2.getHttpRequestResumeBundle()
            if (r2 != 0) goto L3b
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
        L3b:
            r0.makeHttpRequest(r2)
            com.apple.android.music.commerce.WebViewModel r0 = r6.A1()
            r0.setHttpRequestResumeBundle(r1)
            goto Lc1
        L47:
            com.apple.android.music.commerce.WebViewModel r0 = r6.A1()
            r0.getPageType()
            com.apple.android.music.model.subscription.MusicStatus r0 = p202ja.a1.i()
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r7)
            com.apple.android.music.commerce.WebViewModel r0 = r6.A1()
            java.lang.String r0 = r0.getAuthenticationCallback()
            r2 = 3
            r3 = 0
            if (r0 == 0) goto L7e
            r6.showLoader(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "javascript:"
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = "('success');"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r6.M1(r0)
            goto L90
        L7e:
            androidx.lifecycle.x r0 = E.a.g(r6)
            com.apple.android.music.commerce.fragments.V r4 = new com.apple.android.music.commerce.fragments.V
            r5 = 2
            r4.<init>(r5, r1)
            Nj.C1699g.c(r0, r1, r1, r4, r2)
            java.lang.String r0 = "javascript:Android.accountChanged()"
            r6.M1(r0)
        L90:
            lb.b r0 = D1.v.e()
            r0.k()
            com.apple.android.music.commerce.WebViewModel r0 = r6.A1()
            r0.isPurchaseWasInProcess()
            com.apple.android.music.commerce.WebViewModel r0 = r6.A1()
            r0.isPurchaseWasInProcess()
            com.apple.android.music.commerce.WebViewModel r0 = r6.A1()
            boolean r0 = r0.isPurchaseWasInProcess()
            if (r0 == 0) goto Lc1
            r6.L1()
            r6.showLoader(r3)
            androidx.lifecycle.x r0 = E.a.g(r6)
            com.apple.android.music.commerce.fragments.O r3 = new com.apple.android.music.commerce.fragments.O
            r3.<init>(r6, r1)
            Nj.C1699g.c(r0, r1, r1, r3, r2)
        Lc1:
            super.g1(r7)
            return
    }

    @Override // com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener
    public final android.content.Context getAppContext() {
            r1 = this;
            androidx.fragment.app.t r1 = r1.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public final com.apple.android.music.common.views.Loader getLoader() {
            r1 = this;
            r0 = 0
            com.apple.android.music.common.views.Loader r1 = r1.y1(r0)
            return r1
    }

    public void handleMessage(int r13, android.os.Bundle r14) {
            r12 = this;
            if (r14 != 0) goto L7
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>()
        L7:
            boolean r0 = r12.isAdded()
            if (r0 != 0) goto Lf
            goto L25b
        Lf:
            com.apple.android.music.commerce.WebViewModel r0 = r12.A1()
            r0.getCurrentlyLoadedUrl()
            r12.isAdded()
            r12.toString()
            r0 = 0
            r1 = 3
            r2 = 0
            java.lang.String r3 = "key_button_position"
            java.lang.String r4 = ""
            r5 = 1
            java.lang.String r6 = "key_string_callback"
            switch(r13) {
                case 0: goto L2c8;
                case 1: goto L2a4;
                case 2: goto L28a;
                case 3: goto L27c;
                case 4: goto L22f;
                case 5: goto L225;
                case 6: goto L1e0;
                case 7: goto L1bb;
                case 8: goto L1a1;
                case 9: goto L189;
                case 10: goto L145;
                case 11: goto L29;
                case 12: goto Ld7;
                case 13: goto Ld3;
                case 14: goto L29;
                case 15: goto Lcb;
                case 16: goto Lbf;
                case 17: goto La6;
                case 18: goto L98;
                case 19: goto L78;
                case 20: goto L70;
                case 21: goto L4d;
                case 22: goto L2b;
                default: goto L29;
            }
        L29:
            goto L25b
        L2b:
            com.apple.android.music.commerce.WebViewModel r13 = r12.A1()
            r13.setIsNativeBuyFlow(r5)
            O4.w r6 = E1.M.g(r12)     // Catch: java.lang.Throwable -> L41
            r11 = 14
            r7 = 2131363937(0x7f0a0861, float:1.8347697E38)
            r8 = 0
            r9 = 0
            r10 = 0
            M9.p.p(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L41
        L41:
            com.apple.android.music.commerce.WebViewModel r13 = r12.A1()
            r13.onPageClosed()
            r12.dismissAllowingStateLoss()
            goto L25b
        L4d:
            java.lang.String r12 = "key_json_string_metric_event"
            java.lang.String r12 = r14.getString(r12)
            com.apple.android.music.figarometrics.events.Event r13 = new com.apple.android.music.figarometrics.events.Event
            r13.<init>(r12)
            java.util.HashMap r12 = r13.getEventData()
            if (r12 == 0) goto L25b
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L66
            goto L25b
        L66:
            com.apple.android.music.metrics.b r12 = com.apple.android.music.metrics.b.INSTANCE
            N8.j r12 = N8.j.c()
            r12.d(r13)
            return
        L70:
            com.apple.android.music.commerce.WebViewModel r12 = r12.A1()
            r12.startListeningForSMS()
            return
        L78:
            r14.toString()
            java.lang.String r13 = "key_page_icon"
            r14.putInt(r13, r0)
            java.lang.String r13 = "content_description"
            r0 = 2132017713(0x7f140231, float:1.9673712E38)
            r14.putInt(r13, r0)
            java.lang.String r13 = "toolbar_visible"
            r14.putBoolean(r13, r5)
            com.apple.android.music.commerce.WebViewModel r13 = r12.A1()
            r13.setToolbarBundle(r14)
            r12.q1(r14)
            return
        L98:
            com.apple.android.music.commerce.WebViewModel r12 = r12.A1()
            Rb.i r13 = new Rb.i
            r14 = 5
            r13.<init>(r14)
            r12.signOut(r13)
            return
        La6:
            com.apple.android.music.commerce.WebViewModel r12 = r12.A1()
            java.lang.String r13 = "key_id"
            java.lang.String r13 = r14.getString(r13)
            if (r13 != 0) goto Lb3
            r13 = r4
        Lb3:
            java.lang.String r14 = r14.getString(r6)
            if (r14 != 0) goto Lba
            goto Lbb
        Lba:
            r4 = r14
        Lbb:
            r12.getStorePlatformData(r13, r4)
            return
        Lbf:
            java.lang.String r13 = "key_stringJs"
            java.lang.String r13 = r14.getString(r13)
            if (r13 == 0) goto L25b
            r12.M1(r13)
            return
        Lcb:
            com.apple.android.music.commerce.WebViewModel r12 = r12.A1()
            r12.makeHttpRequest(r14)
            return
        Ld3:
            r12.t1(r14)
            return
        Ld7:
            java.lang.String r13 = "key_carrierbundlestatus"
            java.lang.String r13 = r14.getString(r13)
            if (r13 == 0) goto L25b
            com.apple.android.music.utils.y$c r13 = com.apple.android.music.utils.C4184y.c.valueOf(r13)
            com.apple.android.music.commerce.WebViewModel r14 = r12.A1()
            com.apple.android.music.utils.y$c r14 = r14.getCarrierStatus()
            com.apple.android.music.utils.y$c r0 = com.apple.android.music.utils.C4184y.c.STATUS_UNLINKED
            if (r14 == r0) goto Lf9
            com.apple.android.music.commerce.WebViewModel r14 = r12.A1()
            com.apple.android.music.utils.y$c r14 = r14.getCarrierStatus()
            if (r14 != 0) goto L11c
        Lf9:
            com.apple.android.music.utils.y$c r14 = com.apple.android.music.utils.C4184y.c.STATUS_ELIGIBLE
            if (r13 != r14) goto L11c
            com.apple.android.music.commerce.WebViewModel r14 = r12.A1()
            r14.setCarrierLinked(r5)
            ja.a1 r14 = p202ja.a1.f60659a
            r14.getClass()
            ja.E0 r14 = p202ja.a1.j()
            O2.e$a<java.lang.String> r0 = p202ja.a1.f60665g
            r14.h(r0, r2)
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent r14 = new com.apple.android.music.figarometrics.events.BuyConfirmedEvent
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r0 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.CARRIER_LINK
            r14.<init>(r0, r2)
            com.apple.android.music.metrics.b.s(r14)
        L11c:
            com.apple.android.music.commerce.WebViewModel r14 = r12.A1()
            com.apple.android.music.utils.y$c r14 = r14.getCarrierStatus()
            com.apple.android.music.commerce.WebViewModel r0 = r12.A1()
            r0.isCarrierLinked()
            java.util.Objects.toString(r14)
            java.util.Objects.toString(r13)
            com.apple.android.music.commerce.WebViewModel r14 = r12.A1()
            r14.setCarrierStatus(r13)
            androidx.lifecycle.x r13 = E.a.g(r12)
            com.apple.android.music.commerce.fragments.N r14 = new com.apple.android.music.commerce.fragments.N
            r14.<init>(r5, r2, r12, r2)
            Nj.C1699g.c(r13, r2, r2, r14, r1)
            return
        L145:
            java.lang.String r13 = r14.getString(r6)
            com.apple.android.music.commerce.WebViewModel r14 = r12.A1()
            r14.setAuthenticationCallback(r13)
            com.apple.android.music.commerce.WebViewModel r13 = r12.A1()
            java.lang.String r13 = r13.getCipAccountType()
            if (r13 == 0) goto L180
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.apple.android.music.commerce.WebViewModel r13 = r12.A1()
            r13.getCipAccountType()
            com.apple.android.music.commerce.WebViewModel r13 = r12.A1()
            java.lang.String r13 = r13.getCipAccountType()
            java.lang.String r14 = "intent_key_auth_context"
            r2.putString(r14, r13)
            com.apple.android.music.commerce.WebViewModel r12 = r12.A1()
            java.lang.String r12 = r12.getUrl()
            java.lang.String r13 = "url"
            r2.putString(r13, r12)
        L180:
            com.apple.android.music.utils.StoreListener$c r12 = new com.apple.android.music.utils.StoreListener$c
            r12.<init>(r2)
            com.apple.android.music.utils.StoreListener.c(r12)
            return
        L189:
            java.lang.String r13 = r14.getString(r6)
            java.lang.String r0 = "key_isdeeplink"
            boolean r0 = r14.getBoolean(r0)
            java.lang.String r1 = "key_isinternallink"
            boolean r14 = r14.getBoolean(r1)
            com.apple.android.music.commerce.WebViewModel r1 = r12.A1()
            r1.checkCarrierStatus(r12, r13, r0, r14)
            return
        L1a1:
            r14.getString(r6)
            java.lang.String r13 = r14.getString(r6)
            java.lang.String r0 = "key_forcecheck_subscriptionstatus"
            boolean r14 = r14.getBoolean(r0)
            androidx.lifecycle.x r0 = E.a.g(r12)
            com.apple.android.music.commerce.fragments.N r3 = new com.apple.android.music.commerce.fragments.N
            r3.<init>(r14, r13, r12, r2)
            Nj.C1699g.c(r0, r2, r2, r3, r1)
            return
        L1bb:
            java.lang.String r13 = "key_externalurl"
            java.lang.String r13 = r14.getString(r13)
            if (r13 == 0) goto L25b
            android.content.Intent r14 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            android.net.Uri r13 = android.net.Uri.parse(r13)
            r14.<init>(r0, r13)
            androidx.fragment.app.t r13 = r12.requireActivity()
            android.content.pm.PackageManager r13 = r13.getPackageManager()
            android.content.ComponentName r13 = r14.resolveActivity(r13)
            if (r13 == 0) goto L25b
            r12.startActivity(r14)
            return
        L1e0:
            androidx.fragment.app.t r13 = r12.requireActivity()
            androidx.fragment.app.H r13 = r13.M()
            java.lang.Class<com.apple.android.music.commerce.fragments.D> r14 = com.apple.android.music.commerce.fragments.D.class
            java.lang.String r0 = r14.getSimpleName()
            androidx.fragment.app.o r13 = r13.E(r0)
            com.apple.android.music.commerce.fragments.D r13 = (com.apple.android.music.commerce.fragments.D) r13
            r12.f40140f = r13
            if (r13 != 0) goto L207
            android.os.Bundle r13 = new android.os.Bundle
            r13.<init>()
            com.apple.android.music.commerce.fragments.D r0 = new com.apple.android.music.commerce.fragments.D
            r0.<init>()
            r0.setArguments(r13)
            r12.f40140f = r0
        L207:
            com.apple.android.music.commerce.fragments.D r13 = r12.f40140f
            if (r13 == 0) goto L213
            Di.s r0 = new Di.s
            r1 = 4
            r0.<init>(r12, r1)
            r13.f40061a = r0
        L213:
            if (r13 == 0) goto L25b
            androidx.fragment.app.t r12 = r12.requireActivity()
            androidx.fragment.app.H r12 = r12.M()
            java.lang.String r14 = r14.getSimpleName()
            r13.show(r12, r14)
            return
        L225:
            java.lang.String r13 = "key_protocolstring"
            java.lang.String r13 = r14.getString(r13)
            r12.B1(r13)
            return
        L22f:
            java.lang.String r13 = "key_message"
            java.lang.String r13 = r14.getString(r13)
            java.lang.String r3 = "key_title"
            java.lang.String r3 = r14.getString(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r1)
            java.lang.String r1 = "key_negativebuttontitle"
            java.lang.String r5 = "key_negativebuttoncallback"
            r12.m1(r4, r14, r1, r5)
            java.lang.String r1 = "key_neutralbuttontitle"
            java.lang.String r5 = "key_neutralbuttoncallback"
            r12.m1(r4, r14, r1, r5)
            java.lang.String r1 = "key_positivebuttontitle"
            java.lang.String r5 = "key_positivebuttoncallback"
            r12.m1(r4, r14, r1, r5)
            androidx.fragment.app.t r14 = r12.getActivity()
            if (r14 != 0) goto L25c
        L25b:
            return
        L25c:
            boolean r14 = r4.isEmpty()
            if (r14 == 0) goto L278
            com.apple.android.music.commerce.fragments.b$d r14 = new com.apple.android.music.commerce.fragments.b$d
            r1 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r1 = r12.getString(r1)
            r14.<init>(r1, r2)
            r14.f40232d = r0
            com.apple.android.music.commerce.fragments.b$d[] r14 = new com.apple.android.music.commerce.fragments.C3368b.d[]{r14}
            java.util.ArrayList r4 = p042bi.o.p(r14)
        L278:
            r12.k1(r3, r13, r4, r0)
            return
        L27c:
            java.lang.String r13 = "key_buy_params"
            java.lang.String r13 = r14.getString(r13)
            java.lang.String r14 = r14.getString(r6)
            r12.F1(r13, r14)
            return
        L28a:
            com.apple.android.music.commerce.WebViewModel r13 = r12.A1()
            com.apple.android.music.commerce.WebViewModel r0 = r12.A1()
            java.lang.String r0 = r0.getCurrentlyLoadedUrl()
            r13.mapOriginalUrlToRemoveBtn(r0, r14)
            com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction r13 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.REMOVE
            r14.getString(r3)
            java.lang.String r14 = "back"
            r12.v1(r13, r14, r4)
            return
        L2a4:
            java.lang.String r13 = "key_button_label"
            java.lang.String r13 = r14.getString(r13)
            java.lang.String r0 = "key_button_actiononclick"
            java.lang.String r0 = r14.getString(r0)
            r14.getString(r3)
            com.apple.android.music.commerce.WebViewModel r1 = r12.A1()
            com.apple.android.music.commerce.WebViewModel r2 = r12.A1()
            java.lang.String r2 = r2.getCurrentlyLoadedUrl()
            r1.mapOriginalUrlToCreateBtn(r2, r14)
            com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction r14 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.CREATE
            r12.v1(r14, r13, r0)
            return
        L2c8:
            com.apple.android.music.commerce.WebViewModel r13 = r12.A1()
            java.lang.String r13 = r13.getCipAccountType()
            if (r13 == 0) goto L2e8
            com.apple.android.music.commerce.WebViewModel r13 = r12.A1()
            r13.getCipAccountType()
            com.apple.android.music.commerce.WebViewModel r13 = r12.A1()
            r13.setWaitForLatestSubStatusToCloseBundle(r14)
            com.apple.android.music.commerce.WebViewModel r12 = r12.A1()
            r12.checkSubscriptionStatus(r5, r2)
            return
        L2e8:
            r12.r1(r14)
            return
    }

    @Override // com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener
    public final void handleMessageInMainThread(int r3, android.os.Bundle r4) {
            r2 = this;
            com.apple.android.music.commerce.WebViewModel r0 = r2.A1()
            r0.getCurrentlyLoadedUrl()
            androidx.fragment.app.t r0 = r2.requireActivity()
            com.apple.android.music.commerce.fragments.M r1 = new com.apple.android.music.commerce.fragments.M
            r1.<init>(r2, r3, r4)
            r0.runOnUiThread(r1)
            return
    }

    public final void m1(java.util.ArrayList<com.apple.android.music.commerce.fragments.C3368b.d> r2, android.os.Bundle r3, java.lang.String r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r4 = r3.getString(r4)
            if (r4 != 0) goto L7
            return
        L7:
            java.lang.String r3 = r3.getString(r5)
            com.apple.android.music.commerce.fragments.b$d r5 = new com.apple.android.music.commerce.fragments.b$d
            com.apple.android.music.commerce.fragments.I r0 = new com.apple.android.music.commerce.fragments.I
            r0.<init>(r3, r1)
            r5.<init>(r4, r0)
            r1 = 0
            r5.f40232d = r1
            r2.add(r5)
            return
    }

    public void n1(java.lang.String r7, java.lang.String r8, boolean r9) {
            r6 = this;
            r5 = 0
            r2 = 1
            r0 = r6
            r1 = r7
            r4 = r8
            r3 = r9
            r0.o1(r1, r2, r3, r4, r5)
            return
    }

    public final void o1(java.lang.String r11, boolean r12, boolean r13, java.lang.String r14, java.lang.String r15) {
            r10 = this;
            r10.l = r14
            com.apple.android.music.commerce.WebViewModel r0 = r10.A1()
            r0.getPageType()
            com.apple.android.music.commerce.WebViewModel r0 = r10.A1()
            r0.getUrl()
            r10.toString()
            r10.toString()
            G7.e r0 = r10.f40137c
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5c
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r3 = r0.f5082d
            java.util.Objects.toString(r3)
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r3 = r0.f5082d
            if (r3 == 0) goto L5c
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L5c
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r3 = r0.f5082d
            r3.size()
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r3 = r0.f5082d
            int r4 = r3.size()
            int r4 = r4 - r2
            java.lang.Object r3 = r3.get(r4)
            android.util.Pair r3 = (android.util.Pair) r3
            java.lang.Object r3 = r3.first
            java.lang.String r3 = (java.lang.String) r3
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r0 = r0.f5082d
            int r3 = r0.size()
            int r3 = r3 - r2
            java.lang.Object r0 = r0.get(r3)
            android.util.Pair r0 = (android.util.Pair) r0
            java.lang.Object r0 = r0.first
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r3 = "http"
            boolean r0 = r0.startsWith(r3)
            if (r0 == 0) goto L5c
            r0 = r2
            goto L5d
        L5c:
            r0 = r1
        L5d:
            com.apple.android.music.commerce.WebViewModel r3 = r10.A1()
            r3.isSubscriptionWasSuccess()
            if (r0 == 0) goto L140
            com.apple.android.music.commerce.WebViewModel r0 = r10.A1()
            boolean r0 = r0.isSubscriptionWasSuccess()
            if (r0 != 0) goto L140
            G7.e r13 = r10.f40137c
            if (r13 == 0) goto L100
            monitor-enter(r13)
            android.webkit.WebBackForwardList r0 = r13.copyBackForwardList()     // Catch: java.lang.Throwable -> L9c
            android.webkit.WebHistoryItem r3 = r0.getCurrentItem()     // Catch: java.lang.Throwable -> L9c
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r4 = r13.f5082d     // Catch: java.lang.Throwable -> L9c
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L9c
            int r5 = r5 - r2
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Throwable -> L9c
            android.util.Pair r4 = (android.util.Pair) r4     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r5 = r4.first     // Catch: java.lang.Throwable -> L9c
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r4 = r4.second     // Catch: java.lang.Throwable -> L9c
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L9c
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L9c
            if (r3 != 0) goto L9f
            r13.goBack()     // Catch: java.lang.Throwable -> L9c
            goto Lfc
        L9c:
            r0 = move-exception
            r10 = r0
            goto Lfe
        L9f:
            int r3 = r0.getCurrentIndex()     // Catch: java.lang.Throwable -> L9c
            r6 = r2
        La4:
            if (r3 < 0) goto Lf4
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r7 = r13.f5082d     // Catch: java.lang.Throwable -> L9c
            boolean r7 = r7.isEmpty()     // Catch: java.lang.Throwable -> L9c
            if (r7 != 0) goto Lb7
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r7 = r13.f5082d     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r7 = r7.pop()     // Catch: java.lang.Throwable -> L9c
            android.util.Pair r7 = (android.util.Pair) r7     // Catch: java.lang.Throwable -> L9c
            goto Lb8
        Lb7:
            r7 = 0
        Lb8:
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r8 = r13.f5082d     // Catch: java.lang.Throwable -> L9c
            r8.size()     // Catch: java.lang.Throwable -> L9c
            android.webkit.WebHistoryItem r8 = r0.getItemAtIndex(r3)     // Catch: java.lang.Throwable -> L9c
            r8.getOriginalUrl()     // Catch: java.lang.Throwable -> L9c
            r8.getUrl()     // Catch: java.lang.Throwable -> L9c
            java.lang.String r9 = r8.getOriginalUrl()     // Catch: java.lang.Throwable -> L9c
            boolean r9 = r9.equals(r5)     // Catch: java.lang.Throwable -> L9c
            if (r9 != 0) goto Ldb
            int r6 = r6 + 1
            if (r7 == 0) goto Lf1
            java.util.Stack<android.util.Pair<java.lang.String, java.lang.Integer>> r8 = r13.f5082d     // Catch: java.lang.Throwable -> L9c
            r8.add(r7)     // Catch: java.lang.Throwable -> L9c
            goto Lf1
        Ldb:
            java.lang.String r9 = r8.getOriginalUrl()     // Catch: java.lang.Throwable -> L9c
            java.lang.String r8 = r8.getUrl()     // Catch: java.lang.Throwable -> L9c
            boolean r8 = r9.equals(r8)     // Catch: java.lang.Throwable -> L9c
            if (r8 != 0) goto Lf1
            int r6 = r6 + r4
            if (r7 == 0) goto Lf4
            java.lang.Object r0 = r7.first     // Catch: java.lang.Throwable -> L9c
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L9c
            goto Lf4
        Lf1:
            int r3 = r3 + (-1)
            goto La4
        Lf4:
            if (r1 >= r6) goto Lfc
            r13.goBack()     // Catch: java.lang.Throwable -> L9c
            int r1 = r1 + 1
            goto Lf4
        Lfc:
            monitor-exit(r13)
            goto L100
        Lfe:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L9c
            throw r10
        L100:
            com.apple.android.music.commerce.WebViewModel r13 = r10.A1()
            r13.updateButtonsOnPageFinished(r2)
            java.lang.String r13 = "javascript:Android.didDisappear()"
            r10.M1(r13)
            java.lang.String r13 = "javascript:Android.didDisappear()"
            r10.M1(r13)
            com.apple.android.music.commerce.WebViewModel r13 = r10.A1()
            r13.isAccountCreated()
            com.apple.android.music.commerce.WebViewModel r13 = r10.A1()
            r13.isPurchaseWasInProcess()
            r10.toString()
            com.apple.android.music.commerce.WebViewModel r13 = r10.A1()
            boolean r13 = r13.isAccountCreated()
            if (r13 == 0) goto L13f
            com.apple.android.music.commerce.WebViewModel r13 = r10.A1()
            boolean r13 = r13.isPurchaseWasInProcess()
            if (r13 != 0) goto L13f
            r3 = 0
            r0 = r10
            r1 = r11
            r2 = r12
            r4 = r14
            r5 = r15
            r0.N1(r1, r2, r3, r4, r5)
        L13f:
            return
        L140:
            r10.N1(r11, r12, r13, r14, r15)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.ComponentCallbacksC2867o
    public void onActivityResult(int r4, int r5, android.content.Intent r6) {
            r3 = this;
            androidx.fragment.app.t r0 = r3.getActivity()
            java.util.Objects.toString(r0)
            r3.toString()
            r0 = 1003(0x3eb, float:1.406E-42)
            if (r4 == r0) goto L2c
            r0 = 1007(0x3ef, float:1.411E-42)
            if (r4 == r0) goto L16
            super.onActivityResult(r4, r5, r6)
            return
        L16:
            Qb.a r4 = Qb.a.f15781a
            r4.getClass()
            boolean r4 = Qb.a.h()
            if (r4 == 0) goto Lcf
            com.apple.android.music.commerce.WebViewModel r4 = r3.A1()
            r4.onPageClosed()
            r3.dismissAllowingStateLoss()
            return
        L2c:
            r4 = -1
            if (r5 != r4) goto Ld0
            java.util.Objects.toString(r6)
            if (r6 == 0) goto Lcf
            r5 = 1
            r3.showLoader(r5)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r6)
            r3.f40138d = r0
            com.apple.android.music.commerce.WebViewModel r6 = r3.A1()
            r6.getUrl()
            android.content.Intent r6 = r3.f40138d
            r3.toString()
            java.util.Objects.toString(r6)
            android.content.Intent r6 = r3.f40138d
            if (r6 == 0) goto Lcf
            java.lang.String r0 = "key_protocol_string"
            java.lang.String r6 = r6.getStringExtra(r0)
            if (r6 == 0) goto L65
            int r0 = r6.length()
            if (r0 != 0) goto L61
            goto L65
        L61:
            r3.B1(r6)
            return
        L65:
            androidx.fragment.app.t r6 = r3.getActivity()
            java.util.Objects.toString(r6)
            android.content.Intent r6 = r3.f40138d
            r0 = 0
            if (r6 == 0) goto Lcc
            java.lang.String r1 = "key_carrier_linked"
            boolean r6 = r6.hasExtra(r1)
            if (r6 != r5) goto Lcc
            com.apple.android.music.commerce.WebViewModel r6 = r3.A1()
            android.content.Intent r2 = r3.f40138d
            if (r2 == 0) goto L86
            boolean r1 = r2.getBooleanExtra(r1, r0)
            goto L87
        L86:
            r1 = r0
        L87:
            r6.setCarrierLinked(r1)
            android.content.Intent r6 = r3.f40138d
            if (r6 == 0) goto Lc8
            java.lang.String r1 = "key_carrier_status"
            boolean r6 = r6.hasExtra(r1)
            if (r6 != r5) goto Lc8
            com.apple.android.music.common.views.Loader r6 = r3.f40139e
            if (r6 == 0) goto L9d
            r6.setBackgroundColor(r4)
        L9d:
            r3.showLoader(r5)
            android.content.Intent r4 = r3.f40138d
            if (r4 == 0) goto La7
            r4.getStringExtra(r1)
        La7:
            android.content.Intent r4 = r3.f40138d
            if (r4 == 0) goto Lb0
            java.lang.String r4 = r4.getStringExtra(r1)
            goto Lb1
        Lb0:
            r4 = 0
        Lb1:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "javascript:Android.carrierStatusChange( '"
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = "');"
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.M1(r4)
            return
        Lc8:
            r3.showLoader(r0)
            return
        Lcc:
            r3.showLoader(r0)
        Lcf:
            return
        Ld0:
            r3.K1()
            return
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            r2 = 0
            r1.setHasOptionsMenu(r2)
            androidx.lifecycle.u r2 = r1.getLifecycle()
            com.apple.android.music.commerce.fragments.StorePageFragment$c r0 = new com.apple.android.music.commerce.fragments.StorePageFragment$c
            r0.<init>(r1)
            r2.a(r0)
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r5) {
            r4 = this;
            r4.p1()
            android.os.Bundle r5 = r4.getArguments()
            if (r5 == 0) goto L1e
            android.os.Bundle r5 = r4.requireArguments()
            java.lang.String r0 = "display_as_sheet"
            boolean r5 = r5.containsKey(r0)
            if (r5 == 0) goto L1e
            android.os.Bundle r5 = r4.requireArguments()
            boolean r5 = r5.getBoolean(r0)
            goto L29
        L1e:
            android.content.res.Resources r5 = r4.getResources()
            r0 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r5 = r5.getBoolean(r0)
        L29:
            r4.f40141g = r5
            if (r5 == 0) goto L70
            e.m r5 = new e.m
            android.content.Context r0 = r4.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 2132083416(0x7f1502d8, float:1.9806974E38)
            r5.<init>(r0, r1)
            android.content.Context r0 = r4.getContext()
            int r1 = com.apple.android.music.utils.f1.f51264a
            if (r0 != 0) goto L48
            r0 = 0
            goto L52
        L48:
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            java.lang.String r1 = "org.chromium.arc.device_management"
            boolean r0 = r0.hasSystemFeature(r1)
        L52:
            if (r0 != 0) goto L63
            int r0 = r4.w1()
            if (r0 <= 0) goto L63
            android.view.Window r1 = r5.getWindow()
            if (r1 == 0) goto L63
            r1.setWindowAnimations(r0)
        L63:
            android.view.Window r0 = r5.getWindow()
            if (r0 == 0) goto L81
            r1 = 17301683(0x10800b3, float:2.4979757E-38)
            r0.setBackgroundDrawableResource(r1)
            goto L81
        L70:
            e.m r5 = new e.m
            androidx.fragment.app.t r0 = r4.requireActivity()
            java.lang.String r1 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 2132083415(0x7f1502d7, float:1.9806972E38)
            r5.<init>(r0, r1)
        L81:
            android.view.Window r0 = r5.getWindow()
            if (r0 == 0) goto L8c
            r1 = 16
            r0.setSoftInputMode(r1)
        L8c:
            android.os.Bundle r1 = r4.getArguments()
            if (r1 == 0) goto La1
            java.lang.String r2 = "fragment_cancelable"
            boolean r3 = r1.containsKey(r2)
            if (r3 == 0) goto La1
            boolean r1 = r1.getBoolean(r2)
            r4.setCancelable(r1)
        La1:
            boolean r1 = r4.isCancelable()
            r5.setCancelable(r1)
            com.apple.android.music.commerce.fragments.StorePageFragment$d r1 = new com.apple.android.music.commerce.fragments.StorePageFragment$d
            r1.<init>(r4)
            e.y r2 = r5.f57035c
            r2.a(r4, r1)
            r4.E1(r5)
            if (r0 == 0) goto Lc5
            android.content.res.Resources r1 = r4.getResources()
            r2 = 2131099698(0x7f060032, float:1.7811757E38)
            int r1 = r1.getColor(r2)
            r0.setNavigationBarColor(r1)
        Lc5:
            i.g r0 = new i.g
            r0.<init>()
            G8.e r1 = new G8.e
            r2 = 1
            r1.<init>(r4, r2)
            h.c r0 = r4.registerForActivityResult(r0, r1)
            r4.f40135H = r0
            return r5
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
            r3 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onCreateView(r4, r5, r6)
            int r6 = r3.x1()
            r0 = 0
            android.view.View r4 = r4.inflate(r6, r5, r0)
            r5 = 2131364595(0x7f0a0af3, float:1.8349032E38)
            android.view.View r5 = r4.findViewById(r5)
            androidx.appcompat.widget.Toolbar r5 = (androidx.appcompat.widget.Toolbar) r5
            r3.f40142h = r5
            if (r5 == 0) goto L21
            r5.getVisibility()
        L21:
            r3.toString()
            androidx.appcompat.widget.Toolbar r5 = r3.f40142h
            r6 = 0
            if (r5 == 0) goto L33
            r0 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
            android.view.View r5 = r5.findViewById(r0)
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            goto L34
        L33:
            r5 = r6
        L34:
            r3.f40143j = r5
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener$b> r5 = com.apple.android.music.utils.StoreListener.f51172b
            if (r5 == 0) goto L4c
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            Ck.l0 r1 = new Ck.l0
            r2 = 4
            r1.<init>(r3, r2)
            com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r1)
            r5.observe(r0, r2)
        L4c:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener$a> r5 = com.apple.android.music.utils.StoreListener.f51176f
            if (r5 == 0) goto L62
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            K.P r1 = new K.P
            r2 = 6
            r1.<init>(r3, r2)
            com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r1)
            r5.observe(r0, r2)
        L62:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a$b> r5 = com.apple.android.music.utils.StoreListener.f51174d
            if (r5 == 0) goto L78
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            b9.a r1 = new b9.a
            r2 = 3
            r1.<init>(r3, r2)
            com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r1)
            r5.observe(r0, r2)
        L78:
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            android.content.Context r0 = r3.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r5.createWebView(r0)
            r3.s1(r4)
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            androidx.lifecycle.x r5 = E.a.g(r5)
            com.apple.android.music.commerce.fragments.T r0 = new com.apple.android.music.commerce.fragments.T
            r0.<init>(r3, r6)
            r1 = 3
            Nj.C1699g.c(r5, r6, r6, r0, r1)
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            com.apple.android.music.viewmodel.SingleLiveEventObservable r5 = r5.getPostJsLiveData()
            androidx.lifecycle.C r6 = r3.getViewLifecycleOwner()
            U5.e r0 = new U5.e
            r1 = 4
            r0.<init>(r3, r1)
            com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r5.observe(r6, r1)
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            com.apple.android.music.viewmodel.SingleLiveEventObservable r5 = r5.getUrlRequestLiveData()
            androidx.lifecycle.C r6 = r3.getViewLifecycleOwner()
            Vb.B r0 = new Vb.B
            r1 = 5
            r0.<init>(r3, r1)
            com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r5.observe(r6, r1)
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            com.apple.android.music.viewmodel.SingleLiveEventObservable r5 = r5.getLoaderLiveData()
            androidx.lifecycle.C r6 = r3.getViewLifecycleOwner()
            Fj.n r0 = new Fj.n
            r1 = 4
            r0.<init>(r3, r1)
            com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r5.observe(r6, r1)
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            androidx.lifecycle.H r5 = r5.getCipEligibleLiveResult()
            androidx.lifecycle.C r6 = r3.getViewLifecycleOwner()
            D0.b r0 = new D0.b
            r1 = 4
            r0.<init>(r3, r1)
            com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.commerce.fragments.StorePageFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r0)
            r5.observe(r6, r3)
            return r4
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            super.onDestroyView()
            G7.e r0 = r3.f40137c
            r1 = 0
            if (r0 == 0) goto Lb
            r0.setCustomWebChromeClient(r1)
        Lb:
            G7.e r0 = r3.f40137c
            if (r0 == 0) goto L12
            r0.setCustomWebViewClient(r1)
        L12:
            G7.e r0 = r3.f40137c
            if (r0 == 0) goto L1b
            java.lang.String r2 = "iTunes"
            r0.removeJavascriptInterface(r2)
        L1b:
            android.widget.FrameLayout r0 = r3.f40136b
            if (r0 == 0) goto L22
            r0.removeAllViews()
        L22:
            com.apple.android.music.commerce.WebViewModel r0 = r3.A1()
            r0.updateITunesListener(r1)
            com.apple.android.music.commerce.WebViewModel r0 = r3.A1()
            r0.clear()
            r3.f40139e = r1
            r3.f40142h = r1
            r3.f40143j = r1
            r3.f40136b = r1
            return
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(android.content.DialogInterface r2) {
            r1 = this;
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.toString()
            Pj.c r0 = com.apple.android.music.utils.W.f51194a
            com.apple.android.music.utils.Q r0 = com.apple.android.music.utils.Q.f51164a
            com.apple.android.music.utils.W.a(r0)
            java.lang.String r0 = "javascript:Android.didDisappear()"
            r1.M1(r0)
            androidx.fragment.app.G r0 = r1.getParentFragmentManager()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L1f
            return
        L1f:
            super.onDismiss(r2)
            return
    }

    public final void onEvent(com.apple.android.music.commerce.events.InitiateSubscriptionPurchaseEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.isVisible()
            r1.isVisible()
            r2 = 0
            r1.F1(r2, r2)
            return
    }

    public final void onEventMainThread(com.apple.android.music.commerce.events.CreateAccountEvent r1) {
            r0 = this;
            r0.isVisible()
            r1 = 0
            r0.t1(r1)
            return
    }

    public final void onEventMainThread(com.apple.android.music.commerce.events.LogoutEvent r2) {
            r1 = this;
            r1.isVisible()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r0 = 18
            r1.handleMessage(r0, r2)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r1 = this;
            super.onPause()
            java.lang.String r0 = "javascript:Android.didDisappear()"
            r1.M1(r0)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public void onSignInCancelled() {
            r3 = this;
            com.apple.android.music.commerce.WebViewModel r0 = r3.A1()
            java.lang.String r0 = r0.getAuthenticationCallback()
            if (r0 == 0) goto L20
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "javascript:"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = "('cancel');"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r3.M1(r0)
        L20:
            return
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r3 = this;
            super.onStop()
            android.app.Dialog r0 = r3.getDialog()
            r3.E1(r0)
            android.os.Bundle r0 = r3.getArguments()
            if (r0 == 0) goto L1d
            java.lang.String r1 = "dismiss_fragment_onstop"
            r2 = 0
            boolean r0 = r0.getBoolean(r1, r2)
            r1 = 1
            if (r0 != r1) goto L1d
            r3.dismissAllowingStateLoss()
        L1d:
            return
    }

    public void p1() {
            r3 = this;
            r3.toString()
            java.lang.String r0 = "korAgeVerificationUrl"
            r1 = 0
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L29
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r2 = "key_page_title"
            r0.putString(r2, r1)
            java.lang.String r1 = "key_page_icon"
            r2 = 2131231991(0x7f0804f7, float:1.8080079E38)
            r0.putInt(r1, r2)
            java.lang.String r1 = "content_description"
            r2 = 2132017713(0x7f140231, float:1.9673712E38)
            r0.putInt(r1, r2)
            r3.q1(r0)
        L29:
            return
    }

    public final void q1(android.os.Bundle r7) {
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L1d
            java.lang.String r1 = "key_page_title"
            java.lang.String r1 = r7.getString(r1)
            java.lang.String r2 = "key_page_icon"
            int r2 = r7.getInt(r2)
            java.lang.String r3 = "content_description"
            int r3 = r7.getInt(r3)
            java.lang.String r4 = "toolbar_visible"
            r5 = 1
            boolean r4 = r7.getBoolean(r4, r5)
            goto L21
        L1d:
            r1 = 0
            r2 = r0
            r3 = r2
            r4 = r3
        L21:
            if (r4 == 0) goto L51
            androidx.appcompat.widget.Toolbar r4 = r6.f40142h
            if (r4 == 0) goto L51
            if (r4 == 0) goto L38
            int r4 = r4.getVisibility()
            r5 = 8
            if (r4 != r5) goto L38
            androidx.appcompat.widget.Toolbar r4 = r6.f40142h
            if (r4 == 0) goto L38
            r4.setVisibility(r0)
        L38:
            if (r2 <= 0) goto L48
            androidx.appcompat.widget.Toolbar r0 = r6.f40142h
            if (r0 == 0) goto L41
            r0.setNavigationIcon(r2)
        L41:
            androidx.appcompat.widget.Toolbar r0 = r6.f40142h
            if (r0 == 0) goto L48
            r0.setNavigationContentDescription(r3)
        L48:
            if (r1 == 0) goto L51
            com.apple.android.music.common.views.CustomTextView r0 = r6.f40143j
            if (r0 == 0) goto L51
            r0.setText(r1)
        L51:
            com.apple.android.music.commerce.WebViewModel r6 = r6.A1()
            r6.setToolbarBundle(r7)
            return
    }

    public final void r1(android.os.Bundle r14) {
            r13 = this;
            java.lang.String r0 = "isInternal"
            java.lang.String r1 = "key_close_action_details"
            java.lang.String r2 = "key_contextstring"
            if (r14 == 0) goto L9a
            java.lang.String r3 = "key_close_action_type"
            boolean r4 = r14.containsKey(r3)
            r5 = 1
            if (r4 != r5) goto L9a
            java.lang.String r3 = r14.getString(r3)     // Catch: org.json.JSONException -> L4e
            java.lang.String r4 = r14.getString(r1)     // Catch: org.json.JSONException -> L4e
            if (r4 == 0) goto L9a
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L4e
            r6.<init>(r4)     // Catch: org.json.JSONException -> L4e
            if (r3 == 0) goto L5f
            java.util.Locale r4 = java.util.Locale.getDefault()     // Catch: org.json.JSONException -> L4e
            java.lang.String r7 = "getDefault(...)"
            kotlin.jvm.internal.l.f(r4, r7)     // Catch: org.json.JSONException -> L4e
            java.lang.String r4 = r3.toLowerCase(r4)     // Catch: org.json.JSONException -> L4e
            java.lang.String r7 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r4, r7)     // Catch: org.json.JSONException -> L4e
            java.lang.String r7 = "openurl"
            boolean r4 = r4.equals(r7)     // Catch: org.json.JSONException -> L4e
            if (r4 == 0) goto L5f
            java.lang.String r1 = "url"
            java.lang.String r12 = r6.getString(r1)     // Catch: org.json.JSONException -> L4e
            boolean r1 = r6.has(r0)     // Catch: org.json.JSONException -> L4e
            if (r1 == 0) goto L4c
            boolean r5 = r6.getBoolean(r0)     // Catch: org.json.JSONException -> L4e
        L4c:
            r9 = r5
            goto L51
        L4e:
            r0 = move-exception
            r7 = r13
            goto L9c
        L51:
            java.lang.String r8 = r14.getString(r2)     // Catch: org.json.JSONException -> L4e
            kotlin.jvm.internal.l.d(r12)     // Catch: org.json.JSONException -> L4e
            r10 = 0
            r11 = 0
            r7 = r13
            r7.o1(r8, r9, r10, r11, r12)     // Catch: org.json.JSONException -> L98
            return
        L5f:
            r7 = r13
            if (r3 == 0) goto L9f
            java.lang.String r13 = "PIPLTerms"
            boolean r13 = r3.equals(r13)     // Catch: org.json.JSONException -> L98
            if (r13 == 0) goto L9f
            java.lang.String r13 = "action"
            r6.getString(r13)     // Catch: org.json.JSONException -> L98
            java.lang.String r13 = r14.getString(r1)     // Catch: org.json.JSONException -> L98
            android.content.Intent r0 = new android.content.Intent     // Catch: org.json.JSONException -> L95
            r0.<init>()     // Catch: org.json.JSONException -> L91
            java.lang.String r1 = "key_terms_result"
            r0.putExtra(r1, r3)     // Catch: org.json.JSONException -> L91
            java.lang.String r1 = "key_terms_result_details"
            r0.putExtra(r1, r13)     // Catch: org.json.JSONException -> L91
            r13 = -1
            r7.O1(r13, r0)     // Catch: org.json.JSONException -> L91
            com.apple.android.music.commerce.WebViewModel r13 = r7.A1()     // Catch: org.json.JSONException -> L91
            r13.onPageClosed()     // Catch: org.json.JSONException -> L91
            r7.dismissAllowingStateLoss()     // Catch: org.json.JSONException -> L91
            return
        L91:
            r0 = move-exception
            r13 = r0
            r0 = r13
            goto L9c
        L95:
            r0 = move-exception
            r13 = r0
            goto L9c
        L98:
            r0 = move-exception
            goto L9c
        L9a:
            r7 = r13
            goto L9f
        L9c:
            r0.printStackTrace()
        L9f:
            r13 = 0
            if (r14 == 0) goto La7
            java.lang.String r0 = r14.getString(r2)
            goto La8
        La7:
            r0 = r13
        La8:
            if (r14 == 0) goto Lb0
            java.lang.String r13 = "key_protocolstring"
            java.lang.String r13 = r14.getString(r13)
        Lb0:
            r14 = 0
            r7.n1(r0, r13, r14)
            return
    }

    public void s1(android.view.View r4) {
            r3 = this;
            r0 = 2131361869(0x7f0a004d, float:1.8343503E38)
            android.view.View r0 = r4.findViewById(r0)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r3.f40136b = r0
            com.apple.android.music.common.views.Loader r4 = r3.y1(r4)
            r3.f40139e = r4
            android.os.Bundle r4 = r3.getArguments()
            if (r4 == 0) goto L1e
            com.apple.android.music.commerce.WebViewModel r0 = r3.A1()
            r0.populateParamsFromBundle(r4)
        L1e:
            com.apple.android.music.commerce.WebViewModel r4 = r3.A1()
            androidx.fragment.app.o r0 = r3.getTargetFragment()
            r4.setTargetFragment(r0)
            com.apple.android.music.commerce.WebViewModel r4 = r3.A1()
            G7.e r4 = r4.getWebView()
            r3.f40137c = r4
            if (r4 == 0) goto L3d
            com.apple.android.music.commerce.fragments.P r0 = new com.apple.android.music.commerce.fragments.P
            r0.<init>(r3)
            r4.setCustomWebViewClient(r0)
        L3d:
            android.widget.FrameLayout r4 = r3.f40136b
            if (r4 == 0) goto L4c
            G7.e r0 = r3.f40137c
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r2 = -1
            r1.<init>(r2, r2)
            r4.addView(r0, r1)
        L4c:
            com.apple.android.music.common.views.Loader r4 = r3.f40139e
            if (r4 == 0) goto L54
            r0 = 0
            r4.setBackgroundColor(r0)
        L54:
            G7.e r4 = r3.f40137c
            if (r4 == 0) goto L5b
            r4.getUrl()
        L5b:
            G7.e r4 = r3.f40137c
            if (r4 == 0) goto L64
            java.lang.String r4 = r4.getUrl()
            goto L65
        L64:
            r4 = 0
        L65:
            if (r4 != 0) goto L73
            com.apple.android.music.commerce.WebViewModel r4 = r3.A1()
            r4.doRequestAfterInitData()
            r4 = 1
            r3.showLoader(r4)
            goto L90
        L73:
            com.apple.android.music.commerce.WebViewModel r4 = r3.A1()
            android.os.Bundle r4 = r4.getToolbarBundle()
            r3.q1(r4)
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r4.<init>(r0)
            com.apple.android.music.commerce.fragments.L r0 = new com.apple.android.music.commerce.fragments.L
            r1 = 0
            r0.<init>(r3, r1)
            r4.post(r0)
        L90:
            com.apple.android.music.commerce.WebViewModel r4 = r3.A1()
            r4.updateITunesListener(r3)
            return
    }

    public final void t1(android.os.Bundle r7) {
            r6 = this;
            com.apple.android.music.commerce.WebViewModel r0 = r6.A1()
            java.lang.String r0 = r0.getPageType()
            com.apple.android.music.commerce.fragments.AccountCreationFragment r1 = new com.apple.android.music.commerce.fragments.AccountCreationFragment
            r1.<init>()
            android.os.Bundle r2 = r6.getArguments()
            if (r2 != 0) goto L18
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
        L18:
            java.lang.String r3 = "key_create_account_type"
            if (r7 == 0) goto L23
            java.lang.String r7 = r7.getString(r3)
            r2.putString(r3, r7)
        L23:
            r7 = 1
            java.lang.String r4 = "carrier"
            if (r0 == 0) goto L3b
            boolean r5 = r0.equals(r4)
            if (r5 != 0) goto L36
            java.lang.String r5 = "carrierAccountLinking"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L3b
        L36:
            java.lang.String r0 = "intent_key_allow_signup_no_cc"
            r2.putBoolean(r0, r7)
        L3b:
            com.apple.android.music.commerce.WebViewModel r0 = r6.A1()
            java.lang.String r0 = r0.getCipAccountType()
            if (r0 == 0) goto L59
            com.apple.android.music.commerce.WebViewModel r0 = r6.A1()
            r0.getCipAccountType()
            com.apple.android.music.commerce.WebViewModel r0 = r6.A1()
            java.lang.String r0 = r0.getCipAccountType()
            java.lang.String r5 = "cip_account_type"
            r2.putString(r5, r0)
        L59:
            java.lang.String r0 = "fragment_requestcode"
            r5 = 1003(0x3eb, float:1.406E-42)
            r2.putInt(r0, r5)
            r1.setArguments(r2)
            r1.setTargetFragment(r6, r5)
            androidx.fragment.app.t r0 = r6.requireActivity()
            androidx.fragment.app.H r0 = r0.M()
            r0.getClass()
            androidx.fragment.app.a r5 = new androidx.fragment.app.a
            r5.<init>(r0)
            java.lang.String r0 = "AccountCreationFragment"
            r1.show(r5, r0)
            r1.toString()
            java.lang.String r0 = r2.getString(r3)
            if (r0 == 0) goto La3
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto La3
            com.apple.android.music.common.views.Loader r0 = r6.f40139e
            java.util.Objects.toString(r0)
            r0 = 0
            com.apple.android.music.common.views.Loader r1 = r6.y1(r0)
            if (r1 == 0) goto L9a
            r2 = -1
            r1.setBackgroundColor(r2)
        L9a:
            com.apple.android.music.common.views.Loader r6 = r6.y1(r0)
            if (r6 == 0) goto La3
            r6.e(r7)
        La3:
            return
    }

    public final void u1(int r4, android.os.Bundle r5) {
            r3 = this;
            r0 = 1
            java.lang.String r1 = "key_button_position"
            if (r4 == r0) goto L16
            r0 = 2
            if (r4 == r0) goto L9
            return
        L9:
            com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction r4 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.REMOVE
            r5.getString(r1)
            java.lang.String r5 = "back"
            java.lang.String r0 = ""
            r3.v1(r4, r5, r0)
            return
        L16:
            java.lang.String r4 = "key_button_label"
            java.lang.String r4 = r5.getString(r4)
            java.lang.String r0 = "key_button_actiononclick"
            java.lang.String r0 = r5.getString(r0)
            r5.getString(r1)
            com.apple.android.music.commerce.WebViewModel r1 = r3.A1()
            com.apple.android.music.commerce.WebViewModel r2 = r3.A1()
            java.lang.String r2 = r2.getCurrentlyLoadedUrl()
            r1.mapOriginalUrlToCreateBtn(r2, r5)
            com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction r5 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.CREATE
            r3.v1(r5, r4, r0)
            return
    }

    public void v1(com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.appcompat.widget.Toolbar r0 = r1.f40142h
            r2.toString()
            java.util.Objects.toString(r0)
            androidx.appcompat.widget.Toolbar r0 = r1.f40142h
            if (r0 == 0) goto L9f
            com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r3 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtons.getByLabel(r3)
            r3.setActionOnClick(r4)
            com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction r4 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.REMOVE
            if (r2 != r4) goto L2e
            com.apple.android.music.commerce.WebViewModel r2 = r1.A1()
            r3 = 0
            r2.setCurrentUpButton(r3)
            androidx.appcompat.widget.Toolbar r1 = r1.f40142h
            if (r1 == 0) goto L9f
            r2 = 8
            r1.setVisibility(r2)
            return
        L2e:
            androidx.appcompat.widget.Toolbar r2 = r1.f40142h
            if (r2 == 0) goto L36
            r4 = 0
            r2.setVisibility(r4)
        L36:
            com.apple.android.music.commerce.WebViewModel r2 = r1.A1()
            r2.setCurrentUpButton(r3)
            com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r2 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtons.SYSTEM_BUTTON_CANCEL
            if (r3 != r2) goto L6b
            androidx.appcompat.widget.Toolbar r2 = r1.f40142h
            if (r2 == 0) goto L4b
            r3 = 2131231991(0x7f0804f7, float:1.8080079E38)
            r2.setNavigationIcon(r3)
        L4b:
            androidx.appcompat.widget.Toolbar r2 = r1.f40142h
            if (r2 == 0) goto L58
            com.apple.android.music.collection.mediaapi.fragment.U r3 = new com.apple.android.music.collection.mediaapi.fragment.U
            r4 = 1
            r3.<init>(r1, r4)
            r2.setNavigationOnClickListener(r3)
        L58:
            androidx.appcompat.widget.Toolbar r2 = r1.f40142h
            if (r2 == 0) goto L9f
            android.content.res.Resources r1 = r1.getResources()
            r3 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r1 = r1.getString(r3)
            r2.setNavigationContentDescription(r1)
            return
        L6b:
            com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r2 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtons.SYSTEM_BUTTON_UP
            if (r3 != r2) goto L9f
            androidx.appcompat.widget.Toolbar r2 = r1.f40142h
            if (r2 == 0) goto L81
            androidx.fragment.app.t r4 = r1.requireActivity()
            r0 = 2131231436(0x7f0802cc, float:1.8078953E38)
            android.graphics.drawable.Drawable r4 = r4.getDrawable(r0)
            r2.setNavigationIcon(r4)
        L81:
            androidx.appcompat.widget.Toolbar r2 = r1.f40142h
            if (r2 == 0) goto L8d
            com.apple.android.music.commerce.fragments.H r4 = new com.apple.android.music.commerce.fragments.H
            r4.<init>(r1, r3)
            r2.setNavigationOnClickListener(r4)
        L8d:
            androidx.appcompat.widget.Toolbar r2 = r1.f40142h
            if (r2 == 0) goto L9f
            android.content.res.Resources r1 = r1.getResources()
            r3 = 2132017761(0x7f140261, float:1.967381E38)
            java.lang.String r1 = r1.getString(r3)
            r2.setNavigationContentDescription(r1)
        L9f:
            return
    }

    public int w1() {
            r0 = this;
            r0 = 2132083837(0x7f15047d, float:1.9807828E38)
            return r0
    }

    public int x1() {
            r0 = this;
            r0 = 2131560286(0x7f0d075e, float:1.874594E38)
            return r0
    }

    public final com.apple.android.music.common.views.Loader y1(android.view.View r2) {
            r1 = this;
            com.apple.android.music.common.views.Loader r0 = r1.f40139e
            if (r0 == 0) goto L5
            return r0
        L5:
            if (r2 != 0) goto Lb
            android.view.View r2 = r1.getView()
        Lb:
            if (r2 == 0) goto L17
            r0 = 2131364442(0x7f0a0a5a, float:1.8348721E38)
            android.view.View r2 = r2.findViewById(r0)
            com.apple.android.music.common.views.Loader r2 = (com.apple.android.music.common.views.Loader) r2
            goto L18
        L17:
            r2 = 0
        L18:
            r1.f40139e = r2
            if (r2 == 0) goto L20
            r0 = 0
            r2.setEnableFadeOutAnimation(r0)
        L20:
            com.apple.android.music.common.views.Loader r1 = r1.f40139e
            return r1
    }

    public final android.content.Intent z1(java.lang.String r6, boolean r7, boolean r8, java.lang.String r9, java.lang.String r10) {
            r5 = this;
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            java.lang.String r0 = r0.getPageType()
            com.apple.android.music.commerce.WebViewModel r1 = r5.A1()
            boolean r1 = r1.isSubscriptionWasSuccess()
            r2 = 0
            if (r0 == 0) goto L2b
            java.lang.String r3 = "carrier"
            boolean r4 = r0.equals(r3)
            if (r4 != 0) goto L23
            java.lang.String r4 = "carrierAccountLinking"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L2b
        L23:
            com.apple.android.music.commerce.WebViewModel r6 = r5.A1()
            r6.setPageType(r2)
            r6 = r3
        L2b:
            if (r6 == 0) goto L1a8
            java.lang.String r0 = "welcome"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L1a8
            com.apple.android.music.commerce.WebViewModel r6 = r5.A1()
            r6.isCarrierDoubled()
            com.apple.android.music.commerce.WebViewModel r6 = r5.A1()
            r6.isCarrierDoubledExternal()
            com.apple.android.music.commerce.WebViewModel r6 = r5.A1()
            r6.isCarrierLinked()
            com.apple.android.music.commerce.WebViewModel r6 = r5.A1()
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r6 = r6.getSubscriptionStatus()
            java.util.Objects.toString(r6)
            java.lang.String r6 = "key_carrier_status"
            if (r1 != 0) goto Lad
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            boolean r0 = r0.isCarrierLinked()
            if (r0 != 0) goto Lad
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            boolean r0 = r0.isCarrierDoubled()
            if (r0 != 0) goto Lad
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            boolean r0 = r0.isCarrierDoubledExternal()
            if (r0 == 0) goto L78
            goto Lad
        L78:
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            com.apple.android.music.utils.y$c r0 = r0.getCarrierStatus()
            java.util.Objects.toString(r0)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            com.apple.android.music.commerce.WebViewModel r1 = r5.A1()
            com.apple.android.music.utils.y$c r1 = r1.getCarrierStatus()
            if (r1 == 0) goto La3
            com.apple.android.music.commerce.WebViewModel r5 = r5.A1()
            com.apple.android.music.utils.y$c r5 = r5.getCarrierStatus()
            if (r5 == 0) goto La0
            java.lang.String r2 = r5.name()
        La0:
            r0.putExtra(r6, r2)
        La3:
            if (r9 == 0) goto Laa
            java.lang.String r5 = "key_protocol_string"
            r0.putExtra(r5, r9)
        Laa:
            r2 = r0
            goto L199
        Lad:
            android.content.Intent r9 = new android.content.Intent
            r9.<init>()
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = r0.getSubscriptionStatus()
            java.lang.String r0 = com.apple.android.music.commerce.jsinterface.ITunes.getSubscriptionResponseWrapped(r0)
            java.lang.String r1 = "PURCHASE_SUCCESS_SUBSCRIPTION_STATUS"
            r9.putExtra(r1, r0)
            androidx.fragment.app.t r0 = r5.getActivity()
            java.util.Objects.toString(r0)
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            com.apple.android.music.model.subscription.MusicReason r0 = p202ja.a1.h()
            com.apple.android.music.model.subscription.MusicReason r1 = com.apple.android.music.model.subscription.MusicReason.FAMILY
            r3 = 1
            if (r0 != r1) goto L10c
            java.lang.String r0 = "key_needs_family_setup"
            r9.putExtra(r0, r3)
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            r0.getUserName()
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            r0.getPassword()
            androidx.fragment.app.t r0 = r5.getActivity()
            java.util.Objects.toString(r0)
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            java.lang.String r0 = r0.getUserName()
            java.lang.String r1 = "username"
            r9.putExtra(r1, r0)
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            java.lang.String r0 = r0.getPassword()
            java.lang.String r1 = "password"
            r9.putExtra(r1, r0)
        L10c:
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            boolean r0 = r0.isCarrierDoubled()
            if (r0 != 0) goto L160
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            boolean r0 = r0.isCarrierDoubledExternal()
            if (r0 != 0) goto L160
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            r0.isCarrierLinked()
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            com.apple.android.music.utils.y$c r0 = r0.getCarrierStatus()
            java.util.Objects.toString(r0)
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            boolean r0 = r0.isCarrierLinked()
            if (r0 == 0) goto L198
            r5.toString()
            java.lang.String r0 = "key_carrier_linked"
            r9.putExtra(r0, r3)
            com.apple.android.music.commerce.WebViewModel r0 = r5.A1()
            com.apple.android.music.utils.y$c r0 = r0.getCarrierStatus()
            if (r0 == 0) goto L198
            com.apple.android.music.commerce.WebViewModel r5 = r5.A1()
            com.apple.android.music.utils.y$c r5 = r5.getCarrierStatus()
            if (r5 == 0) goto L15c
            java.lang.String r2 = r5.name()
        L15c:
            r9.putExtra(r6, r2)
            goto L198
        L160:
            com.apple.android.music.commerce.WebViewModel r6 = r5.A1()
            boolean r6 = r6.isCarrierDoubled()
            if (r6 == 0) goto L170
            java.lang.String r5 = "key_needs_subscription_management"
            r9.putExtra(r5, r3)
            goto L198
        L170:
            com.apple.android.music.commerce.WebViewModel r6 = r5.A1()
            boolean r6 = r6.isCarrierDoubledExternal()
            if (r6 == 0) goto L198
            com.apple.android.music.commerce.WebViewModel r6 = r5.A1()
            java.lang.String r6 = r6.getExternalUrl()
            if (r6 == 0) goto L198
            com.apple.android.music.commerce.WebViewModel r6 = r5.A1()
            r6.getExternalUrl()
            com.apple.android.music.commerce.WebViewModel r5 = r5.A1()
            java.lang.String r5 = r5.getExternalUrl()
            java.lang.String r6 = "key_cancel_url"
            r9.putExtra(r6, r5)
        L198:
            r2 = r9
        L199:
            if (r10 == 0) goto L1a5
            java.lang.String r5 = "key_close_goto_url"
            r2.putExtra(r5, r10)
            java.lang.String r5 = "key_close_goto_url_internal"
            r2.putExtra(r5, r7)
        L1a5:
            r2.toString()
        L1a8:
            if (r2 != 0) goto L1b7
            if (r8 == 0) goto L1b7
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            java.lang.String r6 = "navigate_to_home"
            r5.putExtra(r6, r8)
            return r5
        L1b7:
            return r2
    }
}
