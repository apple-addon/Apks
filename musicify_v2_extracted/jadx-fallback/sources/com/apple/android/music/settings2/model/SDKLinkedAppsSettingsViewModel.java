package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002ABB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e*\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\u0004\b\u001b\u0010\u001cJQ\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0011\u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0 2\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\"¢\u0006\u0004\b%\u0010&R\u0017\u0010(\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020-008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>¨\u0006C"}, d2 = {"Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "loadLinkedApps", "()V", "", "musicId", "Lcom/apple/android/music/model/BaseResponse;", "revokeAppPermissions", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isSuccess", "(Lcom/apple/android/music/model/BaseResponse;)Z", "isEditMode", "setEditMode", "(Z)V", "appId", "isSelected", "setSelection", "(Ljava/lang/String;Z)V", "Lkotlin/Function1;", "", "onFinished", "revokeSelectedApps", "(Loi/l;)V", "", "LS9/e;", "apps", "", "selectedAppIds", "Lkotlin/Function2;", "onAppSelectionChanged", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Ljava/util/List;ZLjava/util/Set;Loi/p;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "Lcom/google/gson/Gson;", "gson$delegate", "getGson", "()Lcom/google/gson/Gson;", "gson", "Companion", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SDKLinkedAppsSettingsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.a Companion = null;
    private static final int REVOKE_STATUS_SUCCESS = 0;
    private static final java.lang.String TAG = "SDKLinkedAppsSettingsViewModel";
    private final Qj.j0<com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b> _state;
    private final p020ai.k gson$delegate;
    private final p020ai.k mediaApi$delegate;
    private final p202ja.E0 settingsManager;
    private final Qj.x0<com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<S9.e> f49853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.Set<java.lang.String> f49855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f49856d;

        public b() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public /* synthetic */ b(int r3) {
                r2 = this;
                bi.z r3 = p042bi.z.f36260a
                r0 = 0
                r1 = 0
                r2.<init>(r0, r1, r3, r1)
                return
        }

        public b(java.util.List<S9.e> r2, boolean r3, java.util.Set<java.lang.String> r4, boolean r5) {
                r1 = this;
                java.lang.String r0 = "selectedAppIds"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f49853a = r2
                r1.f49854b = r3
                r1.f49855c = r4
                r1.f49856d = r5
                return
        }

        public static com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b a(com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b r1, java.util.List r2, boolean r3, java.util.Set r4, int r5) {
                r0 = r5 & 1
                if (r0 == 0) goto L6
                java.util.List<S9.e> r2 = r1.f49853a
            L6:
                r0 = r5 & 2
                if (r0 == 0) goto Lc
                boolean r3 = r1.f49854b
            Lc:
                r0 = r5 & 4
                if (r0 == 0) goto L12
                java.util.Set<java.lang.String> r4 = r1.f49855c
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L19
                boolean r5 = r1.f49856d
                goto L1a
            L19:
                r5 = 1
            L1a:
                r1.getClass()
                java.lang.String r1 = "selectedAppIds"
                kotlin.jvm.internal.l.g(r4, r1)
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r1 = new com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b
                r1.<init>(r2, r3, r4, r5)
                return r1
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r5 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r5
                java.util.List<S9.e> r1 = r5.f49853a
                java.util.List<S9.e> r3 = r4.f49853a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                boolean r1 = r4.f49854b
                boolean r3 = r5.f49854b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                java.util.Set<java.lang.String> r1 = r4.f49855c
                java.util.Set<java.lang.String> r3 = r5.f49855c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L29
                return r2
            L29:
                boolean r4 = r4.f49856d
                boolean r5 = r5.f49856d
                if (r4 == r5) goto L30
                return r2
            L30:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.util.List<S9.e> r0 = r3.f49853a
                if (r0 != 0) goto L6
                r0 = 0
                goto La
            L6:
                int r0 = r0.hashCode()
            La:
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.f49854b
                int r0 = F9.j.b(r0, r1, r2)
                java.util.Set<java.lang.String> r2 = r3.f49855c
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                boolean r3 = r3.f49856d
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r2
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SDKLinkedAppsState(apps="
                r0.<init>(r1)
                java.util.List<S9.e> r1 = r2.f49853a
                r0.append(r1)
                java.lang.String r1 = ", isEditMode="
                r0.append(r1)
                boolean r1 = r2.f49854b
                r0.append(r1)
                java.lang.String r1 = ", selectedAppIds="
                r0.append(r1)
                java.util.Set<java.lang.String> r1 = r2.f49855c
                r0.append(r1)
                java.lang.String r1 = ", isRevoking="
                r0.append(r1)
                boolean r2 = r2.f49856d
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel f49857a;

        public c(com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f49857a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r5, java.lang.Throwable r6) {
                r4 = this;
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.access$getTAG$cp()
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r4 = r4.f49857a
                Qj.j0 r4 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.access$get_state$p(r4)
            L9:
                java.lang.Object r5 = r4.getValue()
                r6 = r5
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r6 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r6
                bi.x r0 = p042bi.x.f36258a
                r1 = 0
                r2 = 0
                r3 = 14
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r6 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b.a(r6, r0, r1, r2, r3)
                boolean r5 = r4.compareAndSet(r5, r6)
                if (r5 == 0) goto L9
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$loadLinkedApps$1", f = "SDKLinkedAppsSettingsViewModel.kt", l = {81}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel f49859b;

        public d(com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.d> r2) {
                r0 = this;
                r0.f49859b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$d r1 = new com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$d
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r0 = r0.f49859b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$d r0 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f49858a
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r2 = r5.f49859b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r6)
                goto L27
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                w9.a r6 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.access$getMediaApi(r2)
                r5.f49858a = r3
                java.lang.Object r6 = r6.E(r5)
                if (r6 != r0) goto L27
                return r0
            L27:
                S9.d r6 = (S9.d) r6
                r5 = 0
                if (r6 == 0) goto L2f
                java.util.List<S9.e> r6 = r6.f19198c
                goto L30
            L2f:
                r6 = r5
            L30:
                if (r6 != 0) goto L34
                bi.x r6 = p042bi.x.f36258a
            L34:
                Qj.j0 r0 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.access$get_state$p(r2)
            L38:
                java.lang.Object r1 = r0.getValue()
                r2 = r1
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r2 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r2
                r3 = 14
                r4 = 0
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r2 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b.a(r2, r6, r4, r5, r3)
                boolean r1 = r0.compareAndSet(r1, r2)
                if (r1 == 0) goto L38
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel", f = "SDKLinkedAppsSettingsViewModel.kt", l = {144}, m = "revokeAppPermissions")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel f49860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel f49862c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f49863d;

        public e(com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.e> r2) {
                r0 = this;
                r0.f49862c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f49861b = r2
                int r2 = r1.f49863d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f49863d = r2
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r2 = r1.f49862c
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.access$revokeAppPermissions(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$revokeSelectedApps$2", f = "SDKLinkedAppsSettingsViewModel.kt", l = {120}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel f49865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.Integer, kotlin.Unit> f49866c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.util.Set<java.lang.String> f49867d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$revokeSelectedApps$2$revoked$1", f = "SDKLinkedAppsSettingsViewModel.kt", l = {124}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.util.List<? extends java.lang.String>>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel f49868a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public java.util.Collection f49869b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public java.util.Iterator f49870c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public java.lang.Object f49871d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel f49872e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f49873f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ java.util.Set<java.lang.String> f49874g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel f49875h;

            public a(java.util.Set<java.lang.String> r1, com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.f.a> r3) {
                    r0 = this;
                    r0.f49874g = r1
                    r0.f49875h = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$f$a r2 = new com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$f$a
                    java.util.Set<java.lang.String> r0 = r1.f49874g
                    com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r1 = r1.f49875h
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.util.List<? extends java.lang.String>> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$f$a r0 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.f.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f49873f
                    r2 = 1
                    if (r1 == 0) goto L21
                    if (r1 != r2) goto L19
                    com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r1 = r7.f49872e
                    java.lang.Object r3 = r7.f49871d
                    java.util.Iterator r4 = r7.f49870c
                    java.util.Collection r5 = r7.f49869b
                    java.util.Collection r5 = (java.util.Collection) r5
                    com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r6 = r7.f49868a
                    p020ai.r.b(r8)
                    goto L5a
                L19:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L21:
                    p020ai.r.b(r8)
                    java.util.Set<java.lang.String> r8 = r7.f49874g
                    java.lang.Iterable r8 = (java.lang.Iterable) r8
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.util.Iterator r8 = r8.iterator()
                    com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r3 = r7.f49875h
                    r4 = r8
                    r5 = r1
                    r1 = r3
                L36:
                    boolean r8 = r4.hasNext()
                    if (r8 == 0) goto L67
                    java.lang.Object r3 = r4.next()
                    r8 = r3
                    java.lang.String r8 = (java.lang.String) r8
                    r7.f49868a = r1
                    r6 = r5
                    java.util.Collection r6 = (java.util.Collection) r6
                    r7.f49869b = r6
                    r7.f49870c = r4
                    r7.f49871d = r3
                    r7.f49872e = r1
                    r7.f49873f = r2
                    java.lang.Object r8 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.access$revokeAppPermissions(r1, r8, r7)
                    if (r8 != r0) goto L59
                    return r0
                L59:
                    r6 = r1
                L5a:
                    com.apple.android.music.model.BaseResponse r8 = (com.apple.android.music.model.BaseResponse) r8
                    boolean r8 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.access$isSuccess(r1, r8)
                    if (r8 == 0) goto L65
                    r5.add(r3)
                L65:
                    r1 = r6
                    goto L36
                L67:
                    java.util.List r5 = (java.util.List) r5
                    return r5
            }
        }

        public f(com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r1, p308oi.l<? super java.lang.Integer, kotlin.Unit> r2, java.util.Set<java.lang.String> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.f> r4) {
                r0 = this;
                r0.f49865b = r1
                r0.f49866c = r2
                r0.f49867d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$f r3 = new com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$f
                oi.l<java.lang.Integer, kotlin.Unit> r0 = r2.f49866c
                java.util.Set<java.lang.String> r1 = r2.f49867d
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r2 = r2.f49865b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$f r0 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f49864a
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r2 = r9.f49865b
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L18
                if (r1 != r4) goto L10
                p020ai.r.b(r10)
                goto L2f
            L10:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L18:
                p020ai.r.b(r10)
                Xj.c r10 = Nj.Y.f13596a
                Xj.b r10 = Xj.b.f26480b
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$f$a r1 = new com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$f$a
                java.util.Set<java.lang.String> r5 = r9.f49867d
                r1.<init>(r5, r2, r3)
                r9.f49864a = r4
                java.lang.Object r10 = Nj.C1699g.f(r10, r1, r9)
                if (r10 != r0) goto L2f
                return r0
            L2f:
                java.util.List r10 = (java.util.List) r10
                Qj.j0 r0 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.access$get_state$p(r2)
            L35:
                java.lang.Object r1 = r0.getValue()
                r2 = r1
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r2 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r2
                java.util.List<S9.e> r4 = r2.f49853a
                if (r4 == 0) goto L67
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.Iterator r4 = r4.iterator()
            L4b:
                boolean r6 = r4.hasNext()
                if (r6 == 0) goto L68
                java.lang.Object r6 = r4.next()
                r7 = r6
                S9.e r7 = (S9.e) r7
                r8 = r10
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                java.lang.String r7 = r7.f19200a
                boolean r7 = p042bi.v.T(r8, r7)
                if (r7 != 0) goto L4b
                r5.add(r6)
                goto L4b
            L67:
                r5 = r3
            L68:
                r4 = r10
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.Set r4 = p042bi.v.R0(r4)
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.Set<java.lang.String> r2 = r2.f49855c
                java.util.Set r2 = p042bi.L.s(r2, r4)
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r4 = new com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b
                r6 = 0
                r4.<init>(r5, r6, r2, r6)
                boolean r1 = r0.compareAndSet(r1, r4)
                if (r1 == 0) goto L35
                int r10 = r10.size()
                java.lang.Integer r0 = new java.lang.Integer
                r0.<init>(r10)
                oi.l<java.lang.Integer, kotlin.Unit> r9 = r9.f49866c
                r9.invoke(r0)
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    static {
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$a r0 = new com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$a
            r0.<init>()
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.Companion = r0
            return
    }

    public SDKLinkedAppsSettingsViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            com.apple.android.music.AppleMusicApplication r2 = (com.apple.android.music.AppleMusicApplication) r2
            ja.E0 r2 = r2.e()
            r1.settingsManager = r2
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r2 = new com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b
            r0 = 0
            r2.<init>(r0)
            Qj.y0 r2 = Qj.z0.a(r2)
            r1._state = r2
            Qj.l0 r2 = com.apple.android.music.library3.Q0.f(r2)
            r1.state = r2
            Sa.j r2 = new Sa.j
            r0 = 1
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mediaApi$delegate = r2
            G5.h r2 = new G5.h
            r0 = 2
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.gson$delegate = r2
            r1.loadLinkedApps()
            return
    }

    public static /* synthetic */ p455w9.InterfaceC6589a a() {
            w9.a r0 = mediaApi_delegate$lambda$0()
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMediaApi(com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r0) {
            w9.a r0 = r0.getMediaApi()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_state$p(com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r0) {
            Qj.j0<com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b> r0 = r0._state
            return r0
    }

    public static final /* synthetic */ boolean access$isSuccess(com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r0, com.apple.android.music.model.BaseResponse r1) {
            boolean r0 = r0.isSuccess(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$revokeAppPermissions(com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r0, java.lang.String r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.revokeAppPermissions(r1, r2)
            return r0
    }

    public static /* synthetic */ com.google.gson.Gson b() {
            com.google.gson.Gson r0 = gson_delegate$lambda$1()
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(S9.e r0, p308oi.p r1, boolean r2) {
            kotlin.Unit r0 = getPreferenceItems$lambda$9$lambda$8(r0, r1, r2)
            return r0
    }

    private final com.google.gson.Gson getGson() {
            r0 = this;
            ai.k r0 = r0.gson$delegate
            java.lang.Object r0 = r0.getValue()
            com.google.gson.Gson r0 = (com.google.gson.Gson) r0
            return r0
    }

    private final p455w9.InterfaceC6589a getMediaApi() {
            r0 = this;
            ai.k r0 = r0.mediaApi$delegate
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$9$lambda$8(S9.e r0, p308oi.p r1, boolean r2) {
            java.lang.String r0 = r0.f19200a
            if (r0 == 0) goto Lb
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.invoke(r0, r2)
        Lb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final com.google.gson.Gson gson_delegate$lambda$1() {
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            return r0
    }

    private final boolean isSuccess(com.apple.android.music.model.BaseResponse r2) {
            r1 = this;
            r1 = 0
            if (r2 == 0) goto L8
            java.lang.Object r2 = r2.getStatus()
            goto L9
        L8:
            r2 = r1
        L9:
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 == 0) goto L10
            r1 = r2
            java.lang.Integer r1 = (java.lang.Integer) r1
        L10:
            if (r1 != 0) goto L13
            goto L1b
        L13:
            int r1 = r1.intValue()
            if (r1 != 0) goto L1b
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    private final void loadLinkedApps() {
            r4 = this;
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$c r0 = new com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$c
            r0.<init>(r4)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$d r2 = new com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$d
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
    }

    private static final p455w9.InterfaceC6589a mediaApi_delegate$lambda$0() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r0 = r0.getMediaApiWithHTTPCache()
            return r0
    }

    private final java.lang.Object revokeAppPermissions(java.lang.String r5, kotlin.coroutines.Continuation<? super com.apple.android.music.model.BaseResponse> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.e
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$e r0 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.e) r0
            int r1 = r0.f49863d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49863d = r1
            goto L18
        L13:
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$e r0 = new com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$e
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f49861b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f49863d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r4 = r0.f49860a
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L51
            goto L42
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r6)
            D1.v.e()     // Catch: java.lang.Exception -> L51
            r0.f49860a = r4     // Catch: java.lang.Exception -> L51
            r0.f49863d = r3     // Catch: java.lang.Exception -> L51
            java.lang.Object r6 = Lb.b.a(r5, r0)     // Catch: java.lang.Exception -> L51
            if (r6 != r1) goto L42
            return r1
        L42:
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L51
            com.google.gson.Gson r4 = r4.getGson()     // Catch: java.lang.Exception -> L51
            java.lang.Class<com.apple.android.music.model.BaseResponse> r5 = com.apple.android.music.model.BaseResponse.class
            java.lang.Object r4 = r4.fromJson(r6, r5)     // Catch: java.lang.Exception -> L51
            com.apple.android.music.model.BaseResponse r4 = (com.apple.android.music.model.BaseResponse) r4     // Catch: java.lang.Exception -> L51
            return r4
        L51:
            r4 = 0
            return r4
    }

    public final java.util.List<com.apple.android.music.settings2.model.b> getPreferenceItems(java.util.List<S9.e> r19, boolean r20, java.util.Set<java.lang.String> r21, p308oi.p<? super java.lang.String, ? super java.lang.Boolean, kotlin.Unit> r22) {
            r18 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = 1
            r4 = 0
            java.lang.String r5 = "apps"
            kotlin.jvm.internal.l.g(r0, r5)
            java.lang.String r5 = "selectedAppIds"
            kotlin.jvm.internal.l.g(r1, r5)
            java.lang.String r5 = "onAppSelectionChanged"
            kotlin.jvm.internal.l.g(r2, r5)
            android.app.Application r5 = r18.getApplication()
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r6 = new java.util.ArrayList
            r7 = 10
            int r7 = p042bi.p.A(r0, r7)
            r6.<init>(r7)
            java.util.Iterator r0 = r0.iterator()
        L30:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L6a
            java.lang.Object r7 = r0.next()
            S9.e r7 = (S9.e) r7
            java.lang.String r8 = r7.f19201b
            if (r8 != 0) goto L42
            java.lang.String r8 = ""
        L42:
            r10 = r8
            java.lang.String r8 = r7.f19200a
            if (r8 == 0) goto L52
            r9 = r1
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            boolean r8 = p042bi.v.T(r9, r8)
            if (r8 == 0) goto L52
            r15 = r3
            goto L53
        L52:
            r15 = r4
        L53:
            com.apple.android.music.settings2.model.b$b$c r9 = new com.apple.android.music.settings2.model.b$b$c
            Sa.P r8 = new Sa.P
            r8.<init>(r7, r4, r2)
            r12 = 0
            r13 = 0
            r11 = 0
            r17 = 54
            r14 = r20
            r16 = r8
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            r6.add(r9)
            goto L30
        L6a:
            com.apple.android.music.settings2.model.b$b$j r0 = new com.apple.android.music.settings2.model.b$b$j
            r1 = 2132017617(0x7f1401d1, float:1.9673517E38)
            java.lang.String r1 = r5.getString(r1)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 12
            r5 = 0
            r0.<init>(r1, r5, r2)
            com.apple.android.music.settings2.model.b$a r1 = new com.apple.android.music.settings2.model.b$a
            r2 = 59
            r1.<init>(r5, r6, r5, r2)
            r2 = 2
            com.apple.android.music.settings2.model.b[] r2 = new com.apple.android.music.settings2.model.b[r2]
            r2[r4] = r0
            r2[r3] = r1
            java.util.List r0 = p042bi.o.t(r2)
            return r0
    }

    public final p202ja.E0 getSettingsManager() {
            r0 = this;
            ja.E0 r0 = r0.settingsManager
            return r0
    }

    public final Qj.x0<com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b> getState() {
            r0 = this;
            Qj.x0<com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b> r0 = r0.state
            return r0
    }

    public final void revokeSelectedApps(p308oi.l<? super java.lang.Integer, kotlin.Unit> r8) {
            r7 = this;
            java.lang.String r0 = "onFinished"
            kotlin.jvm.internal.l.g(r8, r0)
            Qj.j0<com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b> r0 = r7._state
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r0 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r0
            java.util.Set<java.lang.String> r0 = r0.f49855c
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L45
            Qj.j0<com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b> r1 = r7._state
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r1 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r1
            boolean r1 = r1.f49856d
            if (r1 == 0) goto L22
            goto L45
        L22:
            Qj.j0<com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b> r1 = r7._state
        L24:
            java.lang.Object r2 = r1.getValue()
            r3 = r2
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r3 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r3
            r4 = 7
            r5 = 0
            r6 = 0
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r3 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b.a(r3, r6, r5, r6, r4)
            boolean r2 = r1.compareAndSet(r2, r3)
            if (r2 == 0) goto L24
            u3.a r1 = androidx.lifecycle.c0.a(r7)
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$f r2 = new com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$f
            r2.<init>(r7, r8, r0, r6)
            r7 = 3
            Nj.C1699g.c(r1, r6, r6, r2, r7)
        L45:
            return
    }

    public final void setEditMode(boolean r6) {
            r5 = this;
            Qj.j0<com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b> r5 = r5._state
        L2:
            java.lang.Object r0 = r5.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r1 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r1
            if (r6 == 0) goto Le
            java.util.Set<java.lang.String> r2 = r1.f49855c
            goto L10
        Le:
            bi.z r2 = p042bi.z.f36260a
        L10:
            r3 = 9
            r4 = 0
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r1 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b.a(r1, r4, r6, r2, r3)
            boolean r0 = r5.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
    }

    public final void setSelection(java.lang.String r7, boolean r8) {
            r6 = this;
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.l.g(r7, r0)
            Qj.j0<com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b> r6 = r6._state
        L7:
            java.lang.Object r0 = r6.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r1 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r1
            if (r8 == 0) goto L17
            java.util.Set<java.lang.String> r2 = r1.f49855c
            java.util.LinkedHashSet r2 = p042bi.L.v(r2, r7)
            goto L1d
        L17:
            java.util.Set<java.lang.String> r2 = r1.f49855c
            java.util.LinkedHashSet r2 = p042bi.L.r(r2, r7)
        L1d:
            r3 = 0
            r4 = 0
            r5 = 11
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r1 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b.a(r1, r3, r4, r2, r5)
            boolean r0 = r6.compareAndSet(r0, r1)
            if (r0 == 0) goto L7
            return
    }
}
