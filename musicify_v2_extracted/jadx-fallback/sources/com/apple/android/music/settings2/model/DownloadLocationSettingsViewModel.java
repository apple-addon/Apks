package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\u00020\u0001:\u000278B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0014J\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020 ¢\u0006\u0004\b\u001e\u0010!J\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\"¢\u0006\u0004\b\u001e\u0010#J\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020$¢\u0006\u0004\b\u001e\u0010%R\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "summaryOverride", "", "reload", "(Ljava/lang/String;)V", "Lcom/apple/android/music/download/g;", "location", "onLocationSelected", "(Lcom/apple/android/music/download/g;)V", "destination", "startTransferService", "freeSpaceSummary", "(Lcom/apple/android/music/download/g;)Ljava/lang/String;", "onCleared", "()V", "Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;", "currentState", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;)Ljava/util/List;", "onDownloadInProgressDialogDismissed", "Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;", "event", "onEventMainThread", "(Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;)V", "Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;", "(Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;)V", "Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;", "(Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;)V", "Lcom/apple/android/music/download/events/ExternalSDCardMountedEvent;", "(Lcom/apple/android/music/download/events/ExternalSDCardMountedEvent;)V", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "LNj/r0;", "reloadJob", "LNj/r0;", "Companion", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadLocationSettingsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.a Companion = null;
    private static final java.lang.String TAG = "DownloadLocationSettingsViewModel";
    private final Qj.j0<com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b> _state;
    private Nj.InterfaceC1721r0 reloadJob;
    private final p202ja.E0 settingsManager;
    private final Qj.x0<com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.download.g f49705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f49707c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f49708d;

        public b(com.apple.android.music.download.g r2, boolean r3, java.lang.String r4, boolean r5) {
                r1 = this;
                java.lang.String r0 = "selected"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "summary"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f49705a = r2
                r1.f49706b = r3
                r1.f49707c = r4
                r1.f49708d = r5
                return
        }

        public static com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b a(com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b r1, com.apple.android.music.download.g r2, boolean r3, java.lang.String r4, boolean r5, int r6) {
                r0 = r6 & 1
                if (r0 == 0) goto L6
                com.apple.android.music.download.g r2 = r1.f49705a
            L6:
                r0 = r6 & 2
                if (r0 == 0) goto Lc
                boolean r3 = r1.f49706b
            Lc:
                r0 = r6 & 4
                if (r0 == 0) goto L12
                java.lang.String r4 = r1.f49707c
            L12:
                r6 = r6 & 8
                if (r6 == 0) goto L18
                boolean r5 = r1.f49708d
            L18:
                java.lang.String r1 = "selected"
                kotlin.jvm.internal.l.g(r2, r1)
                java.lang.String r1 = "summary"
                kotlin.jvm.internal.l.g(r4, r1)
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r1 = new com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b
                r1.<init>(r2, r3, r4, r5)
                return r1
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r5 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b) r5
                com.apple.android.music.download.g r1 = r5.f49705a
                com.apple.android.music.download.g r3 = r4.f49705a
                if (r3 == r1) goto L13
                return r2
            L13:
                boolean r1 = r4.f49706b
                boolean r3 = r5.f49706b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                java.lang.String r1 = r4.f49707c
                java.lang.String r3 = r5.f49707c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L25
                return r2
            L25:
                boolean r4 = r4.f49708d
                boolean r5 = r5.f49708d
                if (r4 == r5) goto L2c
                return r2
            L2c:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                com.apple.android.music.download.g r0 = r3.f49705a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.f49706b
                int r0 = F9.j.b(r0, r1, r2)
                java.lang.String r2 = r3.f49707c
                int r0 = J3.C.a(r0, r1, r2)
                boolean r3 = r3.f49708d
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DownloadLocationUiState(selected="
                r0.<init>(r1)
                com.apple.android.music.download.g r1 = r2.f49705a
                r0.append(r1)
                java.lang.String r1 = ", hasSdCard="
                r0.append(r1)
                boolean r1 = r2.f49706b
                r0.append(r1)
                java.lang.String r1 = ", summary="
                r0.append(r1)
                java.lang.String r1 = r2.f49707c
                r0.append(r1)
                java.lang.String r1 = ", isDownloadInProgressDialogShown="
                r0.append(r1)
                boolean r2 = r2.f49708d
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49709a = null;

        static {
                com.apple.android.music.download.g[] r0 = com.apple.android.music.download.g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.download.g r1 = com.apple.android.music.download.g.SDCARD     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.c.f49709a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$reload$1", f = "DownloadLocationSettingsViewModel.kt", l = {108}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel f49711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f49712c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$reload$1$snapshot$1", f = "DownloadLocationSettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f49713a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel f49714b;

            public a(com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                    r0 = this;
                    r0.f49713a = r2
                    r0.f49714b = r1
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$d$a r2 = new com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$d$a
                    java.lang.String r0 = r1.f49713a
                    com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r1 = r1.f49714b
                    r2.<init>(r1, r0, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$d$a r0 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.d.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r5)
                    com.apple.android.music.download.g r5 = p202ja.J.c()
                    com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r0 = new com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b
                    java.io.File r1 = p379s8.j.g()
                    r2 = 0
                    if (r1 == 0) goto L14
                    r1 = 1
                    goto L15
                L14:
                    r1 = r2
                L15:
                    java.lang.String r3 = r4.f49713a
                    if (r3 != 0) goto L1f
                    com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r4 = r4.f49714b
                    java.lang.String r3 = com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.access$freeSpaceSummary(r4, r5)
                L1f:
                    r0.<init>(r5, r1, r3, r2)
                    return r0
            }
        }

        public d(com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.d> r3) {
                r0 = this;
                r0.f49711b = r1
                r0.f49712c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$d r2 = new com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$d
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r0 = r1.f49711b
                java.lang.String r1 = r1.f49712c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$d r0 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f49710a
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r2 = r7.f49711b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r8)
                goto L2f
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L17:
                p020ai.r.b(r8)
                Xj.c r8 = Nj.Y.f13596a
                Xj.b r8 = Xj.b.f26480b
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$d$a r1 = new com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$d$a
                java.lang.String r4 = r7.f49712c
                r5 = 0
                r1.<init>(r2, r4, r5)
                r7.f49710a = r3
                java.lang.Object r8 = Nj.C1699g.f(r8, r1, r7)
                if (r8 != r0) goto L2f
                return r0
            L2f:
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r8 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b) r8
                Qj.j0 r7 = com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.access$get_state$p(r2)
            L35:
                java.lang.Object r0 = r7.getValue()
                r1 = r0
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r1 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b) r1
                if (r1 == 0) goto L4c
                com.apple.android.music.download.g r2 = r8.f49705a
                java.lang.String r4 = r8.f49707c
                r5 = 0
                boolean r3 = r8.f49706b
                r6 = 8
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r1 = com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b.a(r1, r2, r3, r4, r5, r6)
                goto L4d
            L4c:
                r1 = r8
            L4d:
                boolean r0 = r7.compareAndSet(r0, r1)
                if (r0 == 0) goto L35
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    static {
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$a r0 = new com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$a
            r0.<init>()
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.Companion = r0
            return
    }

    public DownloadLocationSettingsViewModel(android.app.Application r3) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            com.apple.android.music.AppleMusicApplication r3 = (com.apple.android.music.AppleMusicApplication) r3
            ja.E0 r3 = r3.e()
            r2.settingsManager = r3
            r3 = 0
            Qj.y0 r0 = Qj.z0.a(r3)
            r2._state = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r2.state = r0
            lh.b r0 = p248lh.b.b()
            r1 = 0
            r0.j(r1, r2, r1)
            r0 = 1
            reload$default(r2, r3, r0, r3)
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r0, com.apple.android.music.download.g r1) {
            kotlin.Unit r0 = getPreferenceItems$lambda$3$lambda$2(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$freeSpaceSummary(com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r0, com.apple.android.music.download.g r1) {
            java.lang.String r0 = r0.freeSpaceSummary(r1)
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_state$p(com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r0) {
            Qj.j0<com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b> r0 = r0._state
            return r0
    }

    private final java.lang.String freeSpaceSummary(com.apple.android.music.download.g r5) {
            r4 = this;
            com.apple.android.music.download.g r0 = com.apple.android.music.download.g.SDCARD
            if (r5 != r0) goto L12
            s8.j$a r0 = p379s8.j.e()     // Catch: java.lang.Exception -> Lf
            if (r0 == 0) goto Lf
            long r0 = r0.getFreeSpace()     // Catch: java.lang.Exception -> Lf
            goto L28
        Lf:
            r0 = 0
            goto L28
        L12:
            java.io.File r0 = android.os.Environment.getDataDirectory()
            android.os.StatFs r1 = new android.os.StatFs
            java.lang.String r0 = r0.getPath()
            r1.<init>(r0)
            long r2 = r1.getBlockSizeLong()
            long r0 = r1.getAvailableBlocksLong()
            long r0 = r0 * r2
        L28:
            java.util.Objects.toString(r5)
            android.app.Application r4 = r4.getApplication()
            android.content.Context r4 = r4.getApplicationContext()
            s8.j r5 = p379s8.j.f75496a
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r5 = android.text.format.Formatter.formatFileSize(r5, r0)
            java.lang.String r0 = "formatFileSize(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            r0 = 2132019924(0x7f140ad4, float:1.9678197E38)
            java.lang.String r4 = r4.getString(r0, r5)
            java.lang.String r5 = "getString(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    private static final kotlin.Unit getPreferenceItems$lambda$3$lambda$2(com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r0, com.apple.android.music.download.g r1) {
            r0.onLocationSelected(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final void onLocationSelected(com.apple.android.music.download.g r8) {
            r7 = this;
            Qj.j0<com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b> r0 = r7._state
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r0 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b) r0
            if (r0 != 0) goto Lb
            goto L39
        Lb:
            com.apple.android.music.download.g r0 = r0.f49705a
            if (r8 != r0) goto L10
            goto L39
        L10:
            com.apple.android.music.settings.services.MediaTransferService$b r0 = com.apple.android.music.settings.services.MediaTransferService.f49220f
            com.apple.android.music.settings.services.MediaTransferService$b r1 = com.apple.android.music.settings.services.MediaTransferService.b.ONGOING
            if (r0 != r1) goto L17
            goto L39
        L17:
            boolean r0 = com.apple.android.music.download.controller.a.l()
            if (r0 == 0) goto L3a
            Qj.j0<com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b> r0 = r7._state
        L1f:
            java.lang.Object r7 = r0.getValue()
            r1 = r7
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r1 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b) r1
            if (r1 == 0) goto L32
            r4 = 0
            r5 = 1
            r2 = 0
            r3 = 0
            r6 = 7
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r8 = com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b.a(r1, r2, r3, r4, r5, r6)
            goto L33
        L32:
            r8 = 0
        L33:
            boolean r7 = r0.compareAndSet(r7, r8)
            if (r7 == 0) goto L1f
        L39:
            return
        L3a:
            r7.startTransferService(r8)
            return
    }

    private final void reload(java.lang.String r4) {
            r3 = this;
            Nj.r0 r0 = r3.reloadJob
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$d r2 = new com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$d
            r2.<init>(r3, r4, r1)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r1, r1, r2, r4)
            r3.reloadJob = r4
            return
    }

    public static /* synthetic */ void reload$default(com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r0, java.lang.String r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.reload(r1)
            return
    }

    private final void startTransferService(com.apple.android.music.download.g r4) {
            r3 = this;
            android.app.Application r3 = r3.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.apple.android.music.settings.services.MediaTransferService> r1 = com.apple.android.music.settings.services.MediaTransferService.class
            r0.<init>(r3, r1)
            java.lang.String r1 = "media_transfer_event"
            java.lang.String r2 = "value_start_transfer"
            r0.putExtra(r1, r2)
            java.lang.String r1 = "destinationLocation"
            java.lang.String r4 = r4.name()
            r0.putExtra(r1, r4)
            r3.startService(r0)     // Catch: java.lang.IllegalStateException -> L22
        L22:
            return
    }

    public final java.util.List<com.apple.android.music.settings2.model.b> getPreferenceItems(com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b r18) {
            r17 = this;
            r1 = r18
            java.lang.String r0 = "currentState"
            kotlin.jvm.internal.l.g(r1, r0)
            android.app.Application r0 = r17.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2130903054(0x7f03000e, float:1.7412915E38)
            java.lang.String[] r2 = r0.getStringArray(r2)
            java.lang.String r3 = "getStringArray(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r4 = 2130903055(0x7f03000f, float:1.7412917E38)
            java.lang.String[] r4 = r0.getStringArray(r4)
            kotlin.jvm.internal.l.f(r4, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            int r0 = r4.length
            r3.<init>(r0)
            int r5 = r4.length
            r6 = 0
            r7 = r6
        L32:
            r8 = 0
            if (r7 >= r5) goto L52
            r0 = r4[r7]
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L3f
            com.apple.android.music.download.g r0 = com.apple.android.music.download.g.valueOf(r0)     // Catch: java.lang.Throwable -> L3f
            goto L44
        L3f:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
        L44:
            boolean r9 = r0 instanceof ai.q.a
            if (r9 == 0) goto L49
            goto L4a
        L49:
            r8 = r0
        L4a:
            com.apple.android.music.download.g r8 = (com.apple.android.music.download.g) r8
            r3.add(r8)
            int r7 = r7 + 1
            goto L32
        L52:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
            r4 = r6
        L5c:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto La3
            java.lang.Object r5 = r3.next()
            int r7 = r4 + 1
            if (r4 < 0) goto L9f
            com.apple.android.music.download.g r5 = (com.apple.android.music.download.g) r5
            if (r5 != 0) goto L70
            r9 = r8
            goto L98
        L70:
            com.apple.android.music.settings2.model.b$b$g r9 = new com.apple.android.music.settings2.model.b$b$g
            java.lang.Object r4 = p042bi.n.W(r4, r2)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L7e
            java.lang.String r4 = r5.name()
        L7e:
            r10 = r4
            com.apple.android.music.download.g r4 = r1.f49705a
            if (r5 != r4) goto L86
            r4 = 1
            r11 = r4
            goto L87
        L86:
            r11 = r6
        L87:
            Sa.q r15 = new Sa.q
            r4 = 0
            r12 = r17
            r15.<init>(r12, r4, r5)
            boolean r13 = r1.f49706b
            r14 = 0
            r12 = 0
            r16 = 20
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
        L98:
            if (r9 == 0) goto L9d
            r0.add(r9)
        L9d:
            r4 = r7
            goto L5c
        L9f:
            p042bi.o.z()
            throw r8
        La3:
            com.apple.android.music.settings2.model.b$a r2 = new com.apple.android.music.settings2.model.b$a
            r3 = 51
            java.lang.String r1 = r1.f49707c
            r2.<init>(r8, r0, r1, r3)
            java.util.List r0 = Bd.c.l(r2)
            return r0
    }

    public final p202ja.E0 getSettingsManager() {
            r0 = this;
            ja.E0 r0 = r0.settingsManager
            return r0
    }

    public final Qj.x0<com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b> getState() {
            r0 = this;
            Qj.x0<com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b> r0 = r0.state
            return r0
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            lh.b r0 = p248lh.b.b()
            r0.l(r1)
            super.onCleared()
            return
    }

    public final void onDownloadInProgressDialogDismissed() {
            r7 = this;
            Qj.j0<com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b> r7 = r7._state
        L2:
            java.lang.Object r0 = r7.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r1 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b) r1
            if (r1 == 0) goto L15
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r6 = 7
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r1 = com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b.a(r1, r2, r3, r4, r5, r6)
            goto L16
        L15:
            r1 = 0
        L16:
            boolean r0 = r7.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
    }

    public final void onEventMainThread(com.apple.android.music.download.events.ExternalSDCardMountedEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = 0
            r0 = 1
            reload$default(r1, r2, r0, r2)
            return
    }

    public final void onEventMainThread(com.apple.android.music.download.events.ExternalSDCardUnmountedEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = 0
            r0 = 1
            reload$default(r1, r2, r0, r2)
            return
    }

    public final void onEventMainThread(com.apple.android.music.settings.events.MediaTransferProgressEvent r9) {
            r8 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.android.music.download.g r0 = r9.f49121b
            if (r0 != 0) goto Lb
            r0 = -1
            goto L13
        Lb:
            int[] r1 = com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.c.f49709a
            int r0 = r0.ordinal()
            r0 = r1[r0]
        L13:
            r1 = 1
            if (r0 != r1) goto L1a
            r0 = 2132018910(0x7f1406de, float:1.967614E38)
            goto L1d
        L1a:
            r0 = 2132018909(0x7f1406dd, float:1.9676138E38)
        L1d:
            android.app.Application r1 = r8.getApplication()
            android.content.Context r1 = r1.getApplicationContext()
            int r2 = r9.f49120a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r9 = r9.f49122c
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r2, r9}
            java.lang.String r5 = r1.getString(r0, r9)
            java.lang.String r9 = "getString(...)"
            kotlin.jvm.internal.l.f(r5, r9)
            Qj.j0<com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b> r8 = r8._state
        L40:
            java.lang.Object r9 = r8.getValue()
            r2 = r9
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r2 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b) r2
            if (r2 == 0) goto L53
            r4 = 0
            r6 = 0
            r3 = 0
            r7 = 11
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r0 = com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b.a(r2, r3, r4, r5, r6, r7)
            goto L54
        L53:
            r0 = 0
        L54:
            boolean r9 = r8.compareAndSet(r9, r0)
            if (r9 == 0) goto L40
            return
    }

    public final void onEventMainThread(com.apple.android.music.settings.events.MediaTransferStatusEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            android.app.Application r0 = r1.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            com.apple.android.music.settings.events.MediaTransferStatusEvent$a r2 = r2.f49124b
            int r2 = r2.e()
            java.lang.String r2 = r0.getString(r2)
            r1.reload(r2)
            return
    }
}
