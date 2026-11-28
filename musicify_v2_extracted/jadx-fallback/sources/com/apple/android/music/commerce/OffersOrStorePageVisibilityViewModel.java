package com.apple.android.music.commerce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0003J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0003R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"¨\u0006%"}, d2 = {"Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "LQj/j0;", "", "", "increment", "(LQj/j0;)V", "decrement", "onPrivacyPageStarted", "onPrivacyPageStopped", "onPrivacyPagePending", "onPrivacyPageSettled", "awaitPrivacyPageStarted", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isOffersOrStorePagesVisible", "()Z", "isAnyOffersPageVisible", "isAnyStorePageVisible", "onOffersPageStarted", "onOffersPageStopped", "onStorePageStarted", "onStorePageStopped", "startedOffersPages", "LQj/j0;", "startedStorePages", "startedPrivacyPages", "pendingPrivacyPages", "LQj/g;", "offersOrStorePagesVisible", "LQj/g;", "getOffersOrStorePagesVisible", "()LQj/g;", "privacyPageVisible", "getPrivacyPageVisible", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffersOrStorePageVisibilityViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final Qj.InterfaceC1832g<java.lang.Boolean> offersOrStorePagesVisible;
    private final Qj.j0<java.lang.Integer> pendingPrivacyPages;
    private final Qj.InterfaceC1832g<java.lang.Boolean> privacyPageVisible;
    private final Qj.j0<java.lang.Integer> startedOffersPages;
    private final Qj.j0<java.lang.Integer> startedPrivacyPages;
    private final Qj.j0<java.lang.Integer> startedStorePages;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$awaitPrivacyPageStarted$2", f = "OffersOrStorePageVisibilityViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<java.lang.Integer, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ int f39897a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$a r1 = new com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$a
                r0 = 2
                r1.<init>(r0, r3)
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r1.f39897a = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Integer r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$a r0 = (com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r1 = r1.f39897a
                if (r1 <= 0) goto Lb
                r1 = 1
                goto Lc
            Lb:
                r1 = 0
            Lc:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$offersOrStorePagesVisible$1", f = "OffersOrStorePageVisibilityViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.q<java.lang.Integer, java.lang.Integer, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ int f39898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ int f39899b;

        @Override // p308oi.q
        public final java.lang.Object invoke(java.lang.Integer r2, java.lang.Integer r3, kotlin.coroutines.Continuation<? super java.lang.Boolean> r4) {
                r1 = this;
                java.lang.Number r2 = (java.lang.Number) r2
                int r1 = r2.intValue()
                java.lang.Number r3 = (java.lang.Number) r3
                int r2 = r3.intValue()
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$b r3 = new com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$b
                r0 = 3
                r3.<init>(r0, r4)
                r3.f39898a = r1
                r3.f39899b = r2
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r3.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r2 = r1.f39898a
                int r1 = r1.f39899b
                if (r2 > 0) goto L10
                if (r1 <= 0) goto Le
                goto L10
            Le:
                r1 = 0
                goto L11
            L10:
                r1 = 1
            L11:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$privacyPageVisible$1", f = "OffersOrStorePageVisibilityViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.q<java.lang.Integer, java.lang.Integer, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ int f39900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ int f39901b;

        @Override // p308oi.q
        public final java.lang.Object invoke(java.lang.Integer r2, java.lang.Integer r3, kotlin.coroutines.Continuation<? super java.lang.Boolean> r4) {
                r1 = this;
                java.lang.Number r2 = (java.lang.Number) r2
                int r1 = r2.intValue()
                java.lang.Number r3 = (java.lang.Number) r3
                int r2 = r3.intValue()
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$c r3 = new com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$c
                r0 = 3
                r3.<init>(r0, r4)
                r3.f39900a = r1
                r3.f39901b = r2
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r3.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r2 = r1.f39900a
                int r1 = r1.f39901b
                if (r2 > 0) goto L10
                if (r1 <= 0) goto Le
                goto L10
            Le:
                r1 = 0
                goto L11
            L10:
                r1 = 1
            L11:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    public OffersOrStorePageVisibilityViewModel() {
            r8 = this;
            r8.<init>()
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            Qj.y0 r1 = Qj.z0.a(r0)
            r8.startedOffersPages = r1
            Qj.y0 r2 = Qj.z0.a(r0)
            r8.startedStorePages = r2
            Qj.y0 r3 = Qj.z0.a(r0)
            r8.startedPrivacyPages = r3
            Qj.y0 r0 = Qj.z0.a(r0)
            r8.pendingPrivacyPages = r0
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$b r4 = new com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$b
            r5 = 3
            r6 = 0
            r4.<init>(r5, r6)
            Qj.f0 r7 = new Qj.f0
            r7.<init>(r1, r2, r4)
            Qj.g r1 = com.apple.android.music.library3.Q0.o(r7)
            r8.offersOrStorePagesVisible = r1
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$c r1 = new com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$c
            r1.<init>(r5, r6)
            Qj.f0 r2 = new Qj.f0
            r2.<init>(r3, r0, r1)
            Qj.g r0 = com.apple.android.music.library3.Q0.o(r2)
            r8.privacyPageVisible = r0
            return
    }

    private final void decrement(Qj.j0<java.lang.Integer> r2) {
            r1 = this;
        L0:
            java.lang.Object r1 = r2.getValue()
            r0 = r1
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 + (-1)
            if (r0 >= 0) goto L10
            r0 = 0
        L10:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r1 = r2.compareAndSet(r1, r0)
            if (r1 == 0) goto L0
            return
    }

    private final void increment(Qj.j0<java.lang.Integer> r2) {
            r1 = this;
        L0:
            java.lang.Object r1 = r2.getValue()
            r0 = r1
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r1 = r2.compareAndSet(r1, r0)
            if (r1 == 0) goto L0
            return
    }

    public final java.lang.Object awaitPrivacyPageStarted(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            Qj.j0<java.lang.Integer> r3 = r3.startedPrivacyPages
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$a r0 = new com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$a
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            java.lang.Object r3 = com.apple.android.music.library3.Q0.w(r3, r0, r4)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L12
            return r3
        L12:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public final Qj.InterfaceC1832g<java.lang.Boolean> getOffersOrStorePagesVisible() {
            r0 = this;
            Qj.g<java.lang.Boolean> r0 = r0.offersOrStorePagesVisible
            return r0
    }

    public final Qj.InterfaceC1832g<java.lang.Boolean> getPrivacyPageVisible() {
            r0 = this;
            Qj.g<java.lang.Boolean> r0 = r0.privacyPageVisible
            return r0
    }

    public final boolean isAnyOffersPageVisible() {
            r0 = this;
            Qj.j0<java.lang.Integer> r0 = r0.startedOffersPages
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 <= 0) goto L10
            r0 = 1
            return r0
        L10:
            r0 = 0
            return r0
    }

    public final boolean isAnyStorePageVisible() {
            r0 = this;
            Qj.j0<java.lang.Integer> r0 = r0.startedStorePages
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 <= 0) goto L10
            r0 = 1
            return r0
        L10:
            r0 = 0
            return r0
    }

    public final boolean isOffersOrStorePagesVisible() {
            r1 = this;
            boolean r0 = r1.isAnyOffersPageVisible()
            if (r0 != 0) goto Lf
            boolean r1 = r1.isAnyStorePageVisible()
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final void onOffersPageStarted() {
            r1 = this;
            Qj.j0<java.lang.Integer> r0 = r1.startedOffersPages
            r1.increment(r0)
            return
    }

    public final void onOffersPageStopped() {
            r1 = this;
            Qj.j0<java.lang.Integer> r0 = r1.startedOffersPages
            r1.decrement(r0)
            return
    }

    public final void onPrivacyPagePending() {
            r1 = this;
            Qj.j0<java.lang.Integer> r0 = r1.pendingPrivacyPages
            r1.increment(r0)
            return
    }

    public final void onPrivacyPageSettled() {
            r1 = this;
            Qj.j0<java.lang.Integer> r0 = r1.pendingPrivacyPages
            r1.decrement(r0)
            return
    }

    public final void onPrivacyPageStarted() {
            r1 = this;
            Qj.j0<java.lang.Integer> r0 = r1.startedPrivacyPages
            r1.increment(r0)
            return
    }

    public final void onPrivacyPageStopped() {
            r1 = this;
            Qj.j0<java.lang.Integer> r0 = r1.startedPrivacyPages
            r1.decrement(r0)
            return
    }

    public final void onStorePageStarted() {
            r1 = this;
            Qj.j0<java.lang.Integer> r0 = r1.startedStorePages
            r1.increment(r0)
            return
    }

    public final void onStorePageStopped() {
            r1 = this;
            Qj.j0<java.lang.Integer> r0 = r1.startedStorePages
            r1.decrement(r0)
            return
    }
}
