package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/settings/fragment/SettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "signIn", "()V", "", "isStarted", "notifyLifecycleStarted", "(Z)V", "LQj/j0;", "isLifecycleStarted", "LQj/j0;", "isLoggedIn", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SettingsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.settings.fragment.SettingsViewModel.a Companion = null;
    private static final java.lang.String TAG = "SettingsViewModel";
    private final Qj.j0<java.lang.Boolean> isLifecycleStarted;
    private final Qj.j0<java.lang.Boolean> isLoggedIn;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.fragment.SettingsViewModel$signIn$1", f = "SettingsViewModel.kt", l = {27, 29}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f49165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f49166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.fragment.SettingsViewModel f49167c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings.fragment.SettingsViewModel$signIn$1$1", f = "SettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f49168a;

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.settings.fragment.SettingsViewModel$b$a r1 = new com.apple.android.music.settings.fragment.SettingsViewModel$b$a
                    r0 = 2
                    r1.<init>(r0, r3)
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    r1.f49168a = r2
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    r1.booleanValue()
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings.fragment.SettingsViewModel$b$a r0 = (com.apple.android.music.settings.fragment.SettingsViewModel.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    boolean r1 = r1.f49168a
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    return r1
            }
        }

        public b(com.apple.android.music.settings.fragment.SettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings.fragment.SettingsViewModel.b> r2) {
                r0 = this;
                r0.f49167c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings.fragment.SettingsViewModel$b r1 = new com.apple.android.music.settings.fragment.SettingsViewModel$b
                com.apple.android.music.settings.fragment.SettingsViewModel r0 = r0.f49167c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings.fragment.SettingsViewModel$b r0 = (com.apple.android.music.settings.fragment.SettingsViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f49166b
                com.apple.android.music.settings.fragment.SettingsViewModel r2 = r6.f49167c
                r3 = 0
                r4 = 1
                r5 = 2
                if (r1 == 0) goto L21
                if (r1 == r4) goto L1d
                if (r1 != r5) goto L15
                boolean r6 = r6.f49165a
                p020ai.r.b(r7)
                goto L4e
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                p020ai.r.b(r7)
                goto L33
            L21:
                p020ai.r.b(r7)
                com.apple.android.music.settings.fragment.SettingsViewModel.access$getTAG$cp()
                X6.e r7 = X6.e.f25863a
                r6.f49166b = r4
                r1 = 3
                java.lang.Object r7 = X6.e.c(r7, r3, r6, r1)
                if (r7 != r0) goto L33
                goto L4c
            L33:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                Qj.j0 r1 = com.apple.android.music.settings.fragment.SettingsViewModel.access$isLifecycleStarted$p(r2)
                com.apple.android.music.settings.fragment.SettingsViewModel$b$a r4 = new com.apple.android.music.settings.fragment.SettingsViewModel$b$a
                r4.<init>(r5, r3)
                r6.f49165a = r7
                r6.f49166b = r5
                java.lang.Object r6 = com.apple.android.music.library3.Q0.y(r1, r4, r6)
                if (r6 != r0) goto L4d
            L4c:
                return r0
            L4d:
                r6 = r7
            L4e:
                Qj.j0 r7 = com.apple.android.music.settings.fragment.SettingsViewModel.access$isLoggedIn$p(r2)
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                r7.setValue(r6)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            com.apple.android.music.settings.fragment.SettingsViewModel$a r0 = new com.apple.android.music.settings.fragment.SettingsViewModel$a
            r0.<init>()
            com.apple.android.music.settings.fragment.SettingsViewModel.Companion = r0
            return
    }

    public SettingsViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            Qj.y0 r2 = Qj.z0.a(r2)
            r1.isLifecycleStarted = r2
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            boolean r2 = r2.isLoggedIn()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            Qj.y0 r2 = Qj.z0.a(r2)
            r1.isLoggedIn = r2
            return
    }

    public static /* synthetic */ kotlin.Unit a(java.lang.Throwable r0) {
            kotlin.Unit r0 = signIn$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.settings.fragment.SettingsViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$isLifecycleStarted$p(com.apple.android.music.settings.fragment.SettingsViewModel r0) {
            Qj.j0<java.lang.Boolean> r0 = r0.isLifecycleStarted
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$isLoggedIn$p(com.apple.android.music.settings.fragment.SettingsViewModel r0) {
            Qj.j0<java.lang.Boolean> r0 = r0.isLoggedIn
            return r0
    }

    private static final kotlin.Unit signIn$lambda$0(java.lang.Throwable r0) {
            boolean r0 = r0 instanceof java.util.concurrent.CancellationException
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final void notifyLifecycleStarted(boolean r1) {
            r0 = this;
            Qj.j0<java.lang.Boolean> r0 = r0.isLifecycleStarted
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void signIn() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.settings.fragment.SettingsViewModel$b r1 = new com.apple.android.music.settings.fragment.SettingsViewModel$b
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.J0 r3 = Nj.C1699g.c(r0, r2, r2, r1, r3)
            Bc.b r0 = new Bc.b
            r1 = 4
            r0.<init>(r1)
            r3.G(r0)
            return
    }
}
