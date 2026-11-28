package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 >2\u00020\u0001:\u0003?@AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0012J3\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00102\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"R\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001f\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010+R\u001d\u00103\u001a\b\u0012\u0004\u0012\u0002010,8\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u00100R\u0016\u00105\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u000209088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006B"}, d2 = {"Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "loadOnStart", "()V", "Lkotlin/Function0;", "onOpenDeviceNotificationSettings", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;)Ljava/util/List;", "refreshDeviceNotificationsState", "", "areDeviceNotificationsEnabled", "()Z", "loadPushSettings", "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;", "readCachedPushSettings", "()Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;", "loadRenewalReceiptsSetting", "isSocialAvailable", "isInvoiceSettingsEnabled", "Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;", "type", "enabled", "Lkotlin/Function1;", "applyToState", "setPushSetting", "(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;ZLoi/l;)V", "setRenewalReceiptsEnabled", "(Z)V", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "LO2/e;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;", "_state", "state", "getState", "isInvoiceSeenByUser", "Z", "hasLoadedServerState", "", "LNj/r0;", "pushSettingJobs", "Ljava/util/Map;", "renewalReceiptsJob", "LNj/r0;", "Companion", "d", "b", "c", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationsSettingsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.settings2.model.NotificationsSettingsViewModel.c Companion = null;
    private static final java.lang.String TAG = "NotificationsSettingsViewModel";
    private final Qj.j0<O2.e> _preferencesStateFlow;
    private final Qj.j0<com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d> _state;
    private volatile boolean hasLoadedServerState;
    private volatile boolean isInvoiceSeenByUser;
    private final Qj.x0<O2.e> preferencesStateFlow;
    private final java.util.Map<com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType, Nj.InterfaceC1721r0> pushSettingJobs;
    private Nj.InterfaceC1721r0 renewalReceiptsJob;
    private final p202ja.E0 settingsManager;
    private final Qj.x0<com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d> state;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$1", f = "NotificationsSettingsViewModel.kt", l = {119}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.NotificationsSettingsViewModel f49789b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.NotificationsSettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0592a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.NotificationsSettingsViewModel f49790a;

            public C0592a(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49790a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    O2.e r1 = (O2.e) r1
                    com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0 = r0.f49790a
                    Qj.j0 r0 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$get_preferencesStateFlow$p(r0)
                    java.lang.Object r0 = r0.emit(r1, r2)
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    if (r0 != r1) goto L11
                    return r0
                L11:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.NotificationsSettingsViewModel.a> r2) {
                r0 = this;
                r0.f49789b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$a r1 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$a
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0 = r0.f49789b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$a r0 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49788a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L32
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel r5 = r4.f49789b
                ja.E0 r1 = r5.getSettingsManager()
                K2.i<O2.e> r1 = r1.f60418a
                Qj.g r1 = r1.getData()
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$a$a r3 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$a$a
                r3.<init>(r5)
                r4.f49788a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L32
                return r0
            L32:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f49791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f49793c;

        public b(boolean r1, boolean r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f49791a = r1
                r0.f49792b = r2
                r0.f49793c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.settings2.model.NotificationsSettingsViewModel.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$b r5 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.b) r5
                boolean r1 = r5.f49791a
                boolean r3 = r4.f49791a
                if (r3 == r1) goto L13
                return r2
            L13:
                boolean r1 = r4.f49792b
                boolean r3 = r5.f49792b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                boolean r4 = r4.f49793c
                boolean r5 = r5.f49793c
                if (r4 == r5) goto L21
                return r2
            L21:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                boolean r0 = r3.f49791a
                int r0 = java.lang.Boolean.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.f49792b
                int r0 = F9.j.b(r0, r1, r2)
                boolean r3 = r3.f49793c
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CachedPushSettings(newMusic="
                r0.<init>(r1)
                boolean r1 = r2.f49791a
                r0.append(r1)
                java.lang.String r1 = ", concerts="
                r0.append(r1)
                boolean r1 = r2.f49792b
                r0.append(r1)
                java.lang.String r1 = ", friends="
                r0.append(r1)
                boolean r2 = r2.f49793c
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f49794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f49796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f49797d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f49798e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f49799f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f49800g;

        public d() {
                r2 = this;
                r0 = 127(0x7f, float:1.78E-43)
                r1 = 0
                r2.<init>(r1, r0)
                return
        }

        public /* synthetic */ d(boolean r9, int r10) {
                r8 = this;
                r10 = r10 & 2
                if (r10 == 0) goto L5
                r9 = 1
            L5:
                r2 = r9
                r7 = 0
                r1 = 0
                r3 = 1
                r4 = 1
                r5 = 1
                r6 = 0
                r0 = r8
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return
        }

        public d(boolean r1, boolean r2, boolean r3, boolean r4, boolean r5, boolean r6, boolean r7) {
                r0 = this;
                r0.<init>()
                r0.f49794a = r1
                r0.f49795b = r2
                r0.f49796c = r3
                r0.f49797d = r4
                r0.f49798e = r5
                r0.f49799f = r6
                r0.f49800g = r7
                return
        }

        public static com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d a(com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d r10, boolean r11, boolean r12, boolean r13, boolean r14, boolean r15, int r16) {
                r0 = r16 & 1
                r1 = 1
                if (r0 == 0) goto L9
                boolean r0 = r10.f49794a
                r3 = r0
                goto La
            L9:
                r3 = r1
            La:
                r0 = r16 & 2
                if (r0 == 0) goto L10
                boolean r11 = r10.f49795b
            L10:
                r4 = r11
                r11 = r16 & 4
                if (r11 == 0) goto L17
                boolean r12 = r10.f49796c
            L17:
                r5 = r12
                r11 = r16 & 8
                if (r11 == 0) goto L1e
                boolean r13 = r10.f49797d
            L1e:
                r6 = r13
                r11 = r16 & 16
                if (r11 == 0) goto L25
                boolean r14 = r10.f49798e
            L25:
                r7 = r14
                r11 = r16 & 32
                if (r11 == 0) goto L2c
                boolean r15 = r10.f49799f
            L2c:
                r8 = r15
                r11 = r16 & 64
                if (r11 == 0) goto L33
                boolean r1 = r10.f49800g
            L33:
                r9 = r1
                r10.getClass()
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r2 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d
                r2.<init>(r3, r4, r5, r6, r7, r8, r9)
                return r2
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r5 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r5
                boolean r1 = r5.f49794a
                boolean r3 = r4.f49794a
                if (r3 == r1) goto L13
                return r2
            L13:
                boolean r1 = r4.f49795b
                boolean r3 = r5.f49795b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                boolean r1 = r4.f49796c
                boolean r3 = r5.f49796c
                if (r1 == r3) goto L21
                return r2
            L21:
                boolean r1 = r4.f49797d
                boolean r3 = r5.f49797d
                if (r1 == r3) goto L28
                return r2
            L28:
                boolean r1 = r4.f49798e
                boolean r3 = r5.f49798e
                if (r1 == r3) goto L2f
                return r2
            L2f:
                boolean r1 = r4.f49799f
                boolean r3 = r5.f49799f
                if (r1 == r3) goto L36
                return r2
            L36:
                boolean r4 = r4.f49800g
                boolean r5 = r5.f49800g
                if (r4 == r5) goto L3d
                return r2
            L3d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                boolean r0 = r3.f49794a
                int r0 = java.lang.Boolean.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.f49795b
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r3.f49796c
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r3.f49797d
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r3.f49798e
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r3.f49799f
                int r0 = F9.j.b(r0, r1, r2)
                boolean r3 = r3.f49800g
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "NotificationsState(isServerStateLoaded="
                r0.<init>(r1)
                boolean r1 = r2.f49794a
                r0.append(r1)
                java.lang.String r1 = ", areDeviceNotificationsEnabled="
                r0.append(r1)
                boolean r1 = r2.f49795b
                r0.append(r1)
                java.lang.String r1 = ", isNewMusicEnabled="
                r0.append(r1)
                boolean r1 = r2.f49796c
                r0.append(r1)
                java.lang.String r1 = ", isConcertsEnabled="
                r0.append(r1)
                boolean r1 = r2.f49797d
                r0.append(r1)
                java.lang.String r1 = ", isFriendsActivityEnabled="
                r0.append(r1)
                boolean r1 = r2.f49798e
                r0.append(r1)
                java.lang.String r1 = ", areRenewalReceiptsEnabled="
                r0.append(r1)
                boolean r1 = r2.f49799f
                r0.append(r1)
                java.lang.String r1 = ", areRenewalReceiptsLoaded="
                r0.append(r1)
                boolean r2 = r2.f49800g
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends kotlin.jvm.internal.C5267k implements p308oi.l<java.lang.Boolean, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Boolean r1) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel) r0
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$setRenewalReceiptsEnabled(r0, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$loadPushSettings$1", f = "NotificationsSettingsViewModel.kt", l = {175, 185}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.NotificationsSettingsViewModel f49802b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$loadPushSettings$1$cached$1", f = "NotificationsSettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.NotificationsSettingsViewModel.b>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.NotificationsSettingsViewModel f49803a;

            public a(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.NotificationsSettingsViewModel.f.a> r2) {
                    r0 = this;
                    r0.f49803a = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.settings2.model.NotificationsSettingsViewModel$f$a r1 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$f$a
                    com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0 = r0.f49803a
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.NotificationsSettingsViewModel.b> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.model.NotificationsSettingsViewModel$f$a r0 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.f.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    com.apple.android.music.settings2.model.NotificationsSettingsViewModel r1 = r1.f49803a
                    com.apple.android.music.settings2.model.NotificationsSettingsViewModel$b r1 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$readCachedPushSettings(r1)
                    return r1
            }
        }

        public f(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.NotificationsSettingsViewModel.f> r2) {
                r0 = this;
                r0.f49802b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$f r1 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$f
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0 = r0.f49802b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$f r0 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f49801a
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel r2 = r13.f49802b
                r3 = 0
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L1f
                if (r1 == r5) goto L1b
                if (r1 != r4) goto L13
                p020ai.r.b(r14)     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> Ld5
                goto L67
            L13:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L1b:
                p020ai.r.b(r14)
                goto L34
            L1f:
                p020ai.r.b(r14)
                Xj.c r14 = Nj.Y.f13596a
                Xj.b r14 = Xj.b.f26480b
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$f$a r1 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$f$a
                r1.<init>(r2, r3)
                r13.f49801a = r5
                java.lang.Object r14 = Nj.C1699g.f(r14, r1, r13)
                if (r14 != r0) goto L34
                goto L66
            L34:
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$b r14 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.b) r14
                Qj.j0 r1 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$get_state$p(r2)
            L3a:
                java.lang.Object r5 = r1.getValue()
                r6 = r5
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r6 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r6
                boolean r8 = r14.f49791a
                boolean r10 = r14.f49793c
                r11 = 0
                r7 = 0
                boolean r9 = r14.f49792b
                r12 = 99
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r6 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d.a(r6, r7, r8, r9, r10, r11, r12)
                boolean r5 = r1.compareAndSet(r5, r6)
                if (r5 == 0) goto L3a
                zh.m r14 = com.apple.android.music.pushnotifications.PushNotificationsHandler.getNotificationSettingsFromServer()     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> Ld5
                java.lang.String r1 = "getNotificationSettingsFromServer(...)"
                kotlin.jvm.internal.l.f(r14, r1)     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> Ld5
                r13.f49801a = r4     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> Ld5
                java.lang.Object r14 = B3.h.g(r14, r13)     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> Ld5
                if (r14 != r0) goto L67
            L66:
                return r0
            L67:
                com.apple.android.music.model.AccountNotificationsStateResponse r14 = (com.apple.android.music.model.AccountNotificationsStateResponse) r14     // Catch: java.lang.Exception -> L6b java.util.concurrent.CancellationException -> Ld5
                r3 = r14
                goto L6e
            L6b:
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$getTAG$cp()
            L6e:
                Qj.j0 r13 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$get_state$p(r2)
            L72:
                java.lang.Object r14 = r13.getValue()
                r4 = r14
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r4 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r4
                if (r3 == 0) goto L8f
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS
                com.apple.android.music.model.PushNotificationSetting r0 = r3.getSettingByType(r0)
                if (r0 == 0) goto L8f
                java.lang.Boolean r0 = r0.getIsEnabled()
                if (r0 == 0) goto L8f
                boolean r0 = r0.booleanValue()
            L8d:
                r6 = r0
                goto L92
            L8f:
                boolean r0 = r4.f49796c
                goto L8d
            L92:
                if (r3 == 0) goto La8
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS
                com.apple.android.music.model.PushNotificationSetting r0 = r3.getSettingByType(r0)
                if (r0 == 0) goto La8
                java.lang.Boolean r0 = r0.getIsEnabled()
                if (r0 == 0) goto La8
                boolean r0 = r0.booleanValue()
            La6:
                r7 = r0
                goto Lab
            La8:
                boolean r0 = r4.f49797d
                goto La6
            Lab:
                if (r3 == 0) goto Lc1
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS
                com.apple.android.music.model.PushNotificationSetting r0 = r3.getSettingByType(r0)
                if (r0 == 0) goto Lc1
                java.lang.Boolean r0 = r0.getIsEnabled()
                if (r0 == 0) goto Lc1
                boolean r0 = r0.booleanValue()
            Lbf:
                r8 = r0
                goto Lc4
            Lc1:
                boolean r0 = r4.f49798e
                goto Lbf
            Lc4:
                r5 = 0
                r9 = 0
                r10 = 98
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r0 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d.a(r4, r5, r6, r7, r8, r9, r10)
                boolean r14 = r13.compareAndSet(r14, r0)
                if (r14 == 0) goto L72
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            Ld5:
                r0 = move-exception
                r13 = r0
                throw r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$loadRenewalReceiptsSetting$1", f = "NotificationsSettingsViewModel.kt", l = {233}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.NotificationsSettingsViewModel f49805b;

        public g(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.NotificationsSettingsViewModel.g> r2) {
                r0 = this;
                r0.f49805b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$g r1 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$g
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0 = r0.f49805b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$g r0 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f49804a
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel r2 = r10.f49805b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r11)     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                goto L37
            Lf:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L17:
                p020ai.r.b(r11)
                com.google.gson.Gson r11 = p224kb.t.f62773a     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                kb.r r11 = new kb.r     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                r11.<init>()     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                Mh.a r1 = new Mh.a     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                r1.<init>(r11)     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                zh.l r11 = p502yh.a.a()     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                Mh.m r11 = r1.i(r11)     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                r10.f49804a = r3     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                java.lang.Object r11 = B3.h.g(r11, r10)     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                if (r11 != r0) goto L37
                return r0
            L37:
                java.lang.String r10 = "await(...)"
                kotlin.jvm.internal.l.f(r11, r10)     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                com.apple.android.music.model.InvoiceSettingsResponse r11 = (com.apple.android.music.model.InvoiceSettingsResponse) r11     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                boolean r10 = r11.isInvoiceDialogSeenByUser()     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$setInvoiceSeenByUser$p(r2, r10)     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                Qj.j0 r10 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$get_state$p(r2)     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
            L49:
                java.lang.Object r0 = r10.getValue()     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                r3 = r0
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r3 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r3     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                boolean r8 = r11.getCurrentInvoiceSetting()     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                r6 = 0
                r7 = 0
                r9 = 31
                r4 = 0
                r5 = 0
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r1 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d.a(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                boolean r0 = r10.compareAndSet(r0, r1)     // Catch: java.util.concurrent.CancellationException -> L65 java.lang.Exception -> L68
                if (r0 == 0) goto L49
                goto L87
            L65:
                r0 = move-exception
                r10 = r0
                goto L8a
            L68:
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$getTAG$cp()
                Qj.j0 r10 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$get_state$p(r2)
            L6f:
                java.lang.Object r11 = r10.getValue()
                r0 = r11
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r0 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r0
                r4 = 0
                r5 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r6 = 63
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r0 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d.a(r0, r1, r2, r3, r4, r5, r6)
                boolean r11 = r10.compareAndSet(r11, r0)
                if (r11 == 0) goto L6f
            L87:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            L8a:
                throw r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$setPushSetting$1", f = "NotificationsSettingsViewModel.kt", l = {373}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType f49807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f49808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.Boolean, kotlin.Unit> f49809d;

        public h(com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType r1, boolean r2, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.NotificationsSettingsViewModel.h> r4) {
                r0 = this;
                r0.f49807b = r1
                r0.f49808c = r2
                r0.f49809d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$h r3 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$h
                boolean r0 = r2.f49808c
                oi.l<java.lang.Boolean, kotlin.Unit> r1 = r2.f49809d
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r2 = r2.f49807b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$h r0 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f49806a
                oi.l<java.lang.Boolean, kotlin.Unit> r2 = r6.f49809d
                boolean r3 = r6.f49808c
                com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r4 = r6.f49807b
                r5 = 1
                if (r1 == 0) goto L1b
                if (r1 != r5) goto L13
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                goto L34
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                p020ai.r.b(r7)
                java.lang.String r7 = r4.getValue()     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                zh.m r7 = com.apple.android.music.pushnotifications.PushNotificationsHandler.setNotificationSettingsToServer(r7, r3)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                java.lang.String r1 = "setNotificationSettingsToServer(...)"
                kotlin.jvm.internal.l.f(r7, r1)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                r6.f49806a = r5     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                java.lang.Object r7 = B3.h.g(r7, r6)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                if (r7 != r0) goto L34
                return r0
            L34:
                java.lang.String r6 = "await(...)"
                kotlin.jvm.internal.l.f(r7, r6)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                com.apple.android.music.model.BaseResponse r7 = (com.apple.android.music.model.BaseResponse) r7     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                boolean r6 = r7.isSuccess()     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                if (r6 != r5) goto L4f
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$getTAG$cp()     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                r4.getValue()     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                java.lang.String r6 = r4.getValue()     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                com.apple.android.music.pushnotifications.PushNotificationsHandler.setNotificationChannel(r6, r3)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                goto L6e
            L4f:
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$getTAG$cp()     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                r4.getValue()     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                r6 = r3 ^ 1
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                r2.invoke(r6)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L71
                goto L6e
            L5f:
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$getTAG$cp()
                r4.getValue()
                r6 = r3 ^ 1
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                r2.invoke(r6)
            L6e:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L71:
                r6 = move-exception
                throw r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$setRenewalReceiptsEnabled$2", f = "NotificationsSettingsViewModel.kt", l = {401}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f49811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.NotificationsSettingsViewModel f49812c;

        public i(boolean r1, com.apple.android.music.settings2.model.NotificationsSettingsViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.NotificationsSettingsViewModel.i> r3) {
                r0 = this;
                r0.f49811b = r1
                r0.f49812c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$i r2 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$i
                boolean r0 = r1.f49811b
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel r1 = r1.f49812c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$i r0 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                r0 = 1
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r12.f49810a
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel r3 = r12.f49812c
                boolean r4 = r12.f49811b
                if (r2 == 0) goto L19
                if (r2 != r0) goto L11
                p020ai.r.b(r13)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                goto L53
            L11:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L19:
                p020ai.r.b(r13)
                boolean r13 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$isInvoiceSeenByUser$p(r3)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                gk.r r2 = com.apple.android.music.utils.B0.f51059a     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                com.apple.android.music.model.InvoiceSettingsResponse r2 = new com.apple.android.music.model.InvoiceSettingsResponse     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                r2.<init>(r4, r13)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                gk.r r13 = com.apple.android.music.utils.B0.f51059a     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                r13.getClass()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                com.apple.android.music.model.InvoiceSettingsResponse$Companion r5 = com.apple.android.music.model.InvoiceSettingsResponse.Companion     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                bk.c r5 = r5.serializer()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                java.lang.String r13 = r13.d(r5, r2)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                com.google.gson.Gson r2 = p224kb.t.f62773a     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                kb.s r2 = new kb.s     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                r2.<init>(r13)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                Mh.a r13 = new Mh.a     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                r13.<init>(r2)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                zh.l r2 = p502yh.a.a()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                Mh.m r13 = r13.i(r2)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                r12.f49810a = r0     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                java.lang.Object r13 = B3.h.g(r13, r12)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                if (r13 != r1) goto L53
                return r1
            L53:
                java.lang.String r12 = "await(...)"
                kotlin.jvm.internal.l.f(r13, r12)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                com.apple.android.music.model.InvoiceSettingsResponse r13 = (com.apple.android.music.model.InvoiceSettingsResponse) r13     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                boolean r12 = r13.isSuccess()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                if (r12 == 0) goto L68
                boolean r12 = r13.isInvoiceDialogSeenByUser()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$setInvoiceSeenByUser$p(r3, r12)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                goto La9
            L68:
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$getTAG$cp()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                Qj.j0 r12 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$get_state$p(r3)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
            L6f:
                java.lang.Object r13 = r12.getValue()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                r5 = r13
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r5 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r5     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                r10 = r4 ^ 1
                r8 = 0
                r9 = 0
                r11 = 95
                r6 = 0
                r7 = 0
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r1 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d.a(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                boolean r13 = r12.compareAndSet(r13, r1)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> Lac
                if (r13 == 0) goto L6f
                goto La9
            L89:
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$getTAG$cp()
                Qj.j0 r12 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.access$get_state$p(r3)
            L90:
                java.lang.Object r13 = r12.getValue()
                r5 = r13
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r5 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r5
                r10 = r4 ^ 1
                r8 = 0
                r9 = 0
                r6 = 0
                r7 = 0
                r11 = 95
                com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r1 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d.a(r5, r6, r7, r8, r9, r10, r11)
                boolean r13 = r12.compareAndSet(r13, r1)
                if (r13 == 0) goto L90
            La9:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            Lac:
                r0 = move-exception
                r12 = r0
                throw r12
        }
    }

    static {
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$c r0 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$c
            r0.<init>()
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel.Companion = r0
            return
    }

    public NotificationsSettingsViewModel(android.app.Application r4) {
            r3 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>(r4)
            com.apple.android.music.AppleMusicApplication r4 = (com.apple.android.music.AppleMusicApplication) r4
            ja.E0 r4 = r4.e()
            r3.settingsManager = r4
            r4 = 0
            Qj.y0 r0 = Qj.z0.a(r4)
            r3._preferencesStateFlow = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r3.preferencesStateFlow = r0
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r0 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d
            boolean r1 = r3.areDeviceNotificationsEnabled()
            r2 = 125(0x7d, float:1.75E-43)
            r0.<init>(r1, r2)
            Qj.y0 r0 = Qj.z0.a(r0)
            r3._state = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r3.state = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r3.pushSettingJobs = r0
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$a r1 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$a
            r1.<init>(r3, r4)
            r3 = 3
            Nj.C1699g.c(r0, r4, r4, r1, r3)
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0, boolean r1) {
            kotlin.Unit r0 = getPreferenceItems$lambda$8$lambda$7(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_preferencesStateFlow$p(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0) {
            Qj.j0<O2.e> r0 = r0._preferencesStateFlow
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_state$p(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0) {
            Qj.j0<com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d> r0 = r0._state
            return r0
    }

    public static final /* synthetic */ boolean access$isInvoiceSeenByUser$p(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0) {
            boolean r0 = r0.isInvoiceSeenByUser
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.settings2.model.NotificationsSettingsViewModel.b access$readCachedPushSettings(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0) {
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$b r0 = r0.readCachedPushSettings()
            return r0
    }

    public static final /* synthetic */ void access$setInvoiceSeenByUser$p(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0, boolean r1) {
            r0.isInvoiceSeenByUser = r1
            return
    }

    public static final /* synthetic */ void access$setRenewalReceiptsEnabled(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0, boolean r1) {
            r0.setRenewalReceiptsEnabled(r1)
            return
    }

    private final boolean areDeviceNotificationsEnabled() {
            r2 = this;
            android.app.Application r2 = r2.getApplication()
            android.content.Context r2 = r2.getApplicationContext()
            java.lang.Class<android.app.NotificationManager> r0 = android.app.NotificationManager.class
            java.lang.Object r2 = r2.getSystemService(r0)
            android.app.NotificationManager r2 = (android.app.NotificationManager) r2
            r0 = 1
            if (r2 != 0) goto L14
            return r0
        L14:
            boolean r1 = r2.areNotificationsEnabled()
            if (r1 == 0) goto L4c
            java.util.List r2 = r2.getNotificationChannels()
            if (r2 != 0) goto L22
            bi.x r2 = p042bi.x.f36258a
        L22:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r1 = r2 instanceof java.util.Collection
            if (r1 == 0) goto L32
            r1 = r2
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L32
            goto L4b
        L32:
            java.util.Iterator r2 = r2.iterator()
        L36:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L4b
            java.lang.Object r1 = r2.next()
            android.app.NotificationChannel r1 = (android.app.NotificationChannel) r1
            if (r1 == 0) goto L36
            int r1 = r1.getImportance()
            if (r1 != 0) goto L36
            goto L4c
        L4b:
            return r0
        L4c:
            r2 = 0
            return r2
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0, boolean r1) {
            kotlin.Unit r0 = getPreferenceItems$lambda$11$lambda$10(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0, boolean r1) {
            kotlin.Unit r0 = getPreferenceItems$lambda$5(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0, boolean r1) {
            kotlin.Unit r0 = getPreferenceItems$lambda$8(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit e() {
            kotlin.Unit r0 = getPreferenceItems$lambda$2()
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0, boolean r1) {
            kotlin.Unit r0 = getPreferenceItems$lambda$11(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit g(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0, boolean r1) {
            kotlin.Unit r0 = getPreferenceItems$lambda$5$lambda$4(r0, r1)
            return r0
    }

    public static /* synthetic */ java.util.List getPreferenceItems$default(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r0, p308oi.a r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            Sa.K r1 = new Sa.K
            r2 = 0
            r1.<init>(r2)
        La:
            java.util.List r0 = r0.getPreferenceItems(r1)
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$11(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r3, boolean r4) {
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS
            Sa.J r1 = new Sa.J
            r2 = 0
            r1.<init>(r3, r2)
            r3.setPushSetting(r0, r4, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit getPreferenceItems$lambda$11$lambda$10(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r8, boolean r9) {
            Qj.j0<com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d> r8 = r8._state
        L2:
            java.lang.Object r0 = r8.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r1 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r1
            r4 = 0
            r6 = 0
            r2 = 0
            r3 = 0
            r7 = 111(0x6f, float:1.56E-43)
            r5 = r9
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r9 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d.a(r1, r2, r3, r4, r5, r6, r7)
            boolean r9 = r8.compareAndSet(r0, r9)
            if (r9 == 0) goto L1d
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1d:
            r9 = r5
            goto L2
    }

    private static final kotlin.Unit getPreferenceItems$lambda$2() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$5(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r3, boolean r4) {
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS
            O4.D r1 = new O4.D
            r2 = 1
            r1.<init>(r3, r2)
            r3.setPushSetting(r0, r4, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit getPreferenceItems$lambda$5$lambda$4(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r8, boolean r9) {
            Qj.j0<com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d> r8 = r8._state
        L2:
            java.lang.Object r0 = r8.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r1 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r1
            r5 = 0
            r6 = 0
            r2 = 0
            r4 = 0
            r7 = 123(0x7b, float:1.72E-43)
            r3 = r9
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r9 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d.a(r1, r2, r3, r4, r5, r6, r7)
            boolean r9 = r8.compareAndSet(r0, r9)
            if (r9 == 0) goto L1d
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1d:
            r9 = r3
            goto L2
    }

    private static final kotlin.Unit getPreferenceItems$lambda$8(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r3, boolean r4) {
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS
            F7.r r1 = new F7.r
            r2 = 1
            r1.<init>(r3, r2)
            r3.setPushSetting(r0, r4, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit getPreferenceItems$lambda$8$lambda$7(com.apple.android.music.settings2.model.NotificationsSettingsViewModel r8, boolean r9) {
            Qj.j0<com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d> r8 = r8._state
        L2:
            java.lang.Object r0 = r8.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r1 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r1
            r5 = 0
            r6 = 0
            r2 = 0
            r3 = 0
            r7 = 119(0x77, float:1.67E-43)
            r4 = r9
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r9 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d.a(r1, r2, r3, r4, r5, r6, r7)
            boolean r9 = r8.compareAndSet(r0, r9)
            if (r9 == 0) goto L1d
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1d:
            r9 = r4
            goto L2
    }

    private final boolean isInvoiceSettingsEnabled() {
            r0 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto Lf
            boolean r0 = r0.isInvoiceSettingsEnabled()
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            return r0
        Lf:
            r0 = 1
            return r0
    }

    private final boolean isSocialAvailable() {
            r1 = this;
            boolean r0 = p202ja.T0.b()
            if (r0 != 0) goto L1b
            boolean r0 = p202ja.T0.d()
            if (r0 == 0) goto L1b
            android.app.Application r1 = r1.getApplication()
            r1.getApplicationContext()
            boolean r1 = Xa.c.e()
            if (r1 == 0) goto L1b
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    private final void loadPushSettings() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$f r1 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$f
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private final void loadRenewalReceiptsSetting() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$g r1 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$g
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private final com.apple.android.music.settings2.model.NotificationsSettingsViewModel.b readCachedPushSettings() {
            r5 = this;
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$b r0 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$b
            ja.E0 r1 = p202ja.C5141t0.a()
            boolean r2 = p202ja.C5141t0.f60949k
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            O2.e$a<java.lang.Boolean> r3 = p202ja.C5141t0.f60948j
            java.lang.Object r1 = r1.d(r3, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            ja.E0 r5 = r5.settingsManager
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r2 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS
            java.lang.String r2 = r2.getValue()
            java.lang.String r3 = "getValue(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            O2.e$a r2 = O2.h.a(r2)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            java.lang.Object r5 = r5.d(r2, r3)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            ja.E0 r2 = p202ja.C5141t0.a()
            boolean r3 = p202ja.C5141t0.f60950m
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            O2.e$a<java.lang.Boolean> r4 = p202ja.C5141t0.l
            java.lang.Object r2 = r2.d(r4, r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r0.<init>(r1, r5, r2)
            return r0
    }

    private final void refreshDeviceNotificationsState() {
            r9 = this;
            Qj.j0<com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d> r0 = r9._state
        L2:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r2 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r2
            boolean r3 = r9.areDeviceNotificationsEnabled()
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            r8 = 125(0x7d, float:1.75E-43)
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r2 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d.a(r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = r0.compareAndSet(r1, r2)
            if (r1 == 0) goto L2
            return
    }

    private final void setPushSetting(com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType r4, boolean r5, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r6) {
            r3 = this;
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            r6.invoke(r0)
            java.util.Map<com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType, Nj.r0> r0 = r3.pushSettingJobs
            java.lang.Object r0 = r0.remove(r4)
            Nj.r0 r0 = (Nj.InterfaceC1721r0) r0
            r1 = 0
            if (r0 == 0) goto L15
            r0.a(r1)
        L15:
            java.util.Map<com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType, Nj.r0> r0 = r3.pushSettingJobs
            u3.a r3 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$h r2 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$h
            r2.<init>(r4, r5, r6, r1)
            r5 = 3
            Nj.J0 r3 = Nj.C1699g.c(r3, r1, r1, r2, r5)
            r0.put(r4, r3)
            return
    }

    private final void setRenewalReceiptsEnabled(boolean r10) {
            r9 = this;
            Qj.j0<com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d> r0 = r9._state
        L2:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r2 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r2
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r8 = 95
            r7 = r10
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r10 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d.a(r2, r3, r4, r5, r6, r7, r8)
            boolean r10 = r0.compareAndSet(r1, r10)
            if (r10 == 0) goto L33
            Nj.r0 r10 = r9.renewalReceiptsJob
            r0 = 0
            if (r10 == 0) goto L22
            r10.a(r0)
        L22:
            u3.a r10 = androidx.lifecycle.c0.a(r9)
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$i r1 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$i
            r1.<init>(r7, r9, r0)
            r2 = 3
            Nj.J0 r10 = Nj.C1699g.c(r10, r0, r0, r1, r2)
            r9.renewalReceiptsJob = r10
            return
        L33:
            r10 = r7
            goto L2
    }

    public final java.util.List<com.apple.android.music.settings2.model.b> getPreferenceItems(p308oi.a<kotlin.Unit> r20) {
            r19 = this;
            r2 = r19
            r0 = 0
            r1 = 1
            java.lang.String r3 = "onOpenDeviceNotificationSettings"
            r10 = r20
            kotlin.jvm.internal.l.g(r10, r3)
            android.app.Application r3 = r2.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            Qj.j0<com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d> r4 = r2._state
            java.lang.Object r4 = r4.getValue()
            r7 = r4
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r7 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r7
            boolean r4 = r7.f49795b
            r12 = 0
            java.lang.String r5 = "getString(...)"
            if (r4 != 0) goto L50
            r0 = 2132017554(0x7f140192, float:1.967339E38)
            java.lang.String r0 = r3.getString(r0)
            r1 = 2132017553(0x7f140191, float:1.9673388E38)
            java.lang.String r1 = r3.getString(r1)
            kotlin.jvm.internal.l.f(r1, r5)
            com.apple.android.music.settings2.model.b$b$b r4 = new com.apple.android.music.settings2.model.b$b$b
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r11 = 254(0xfe, float:3.56E-43)
            r5 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            java.util.List r1 = Bd.c.l(r4)
            com.apple.android.music.settings2.model.b$a r2 = new com.apple.android.music.settings2.model.b$a
            r3 = 51
            r2.<init>(r12, r1, r0, r3)
            java.util.List r0 = Bd.c.l(r2)
            return r0
        L50:
            r4 = 2132017454(0x7f14012e, float:1.9673187E38)
            java.lang.String r15 = r3.getString(r4)
            kotlin.jvm.internal.l.f(r15, r5)
            r4 = 2132017455(0x7f14012f, float:1.9673189E38)
            java.lang.String r16 = r3.getString(r4)
            com.apple.android.music.settings2.model.b$b$e r13 = new com.apple.android.music.settings2.model.b$b$e
            Sa.L r4 = new Sa.L
            r4.<init>(r2, r0)
            boolean r14 = r7.f49796c
            boolean r6 = r7.f49794a
            r18 = r4
            r17 = r6
            r13.<init>(r14, r15, r16, r17, r18)
            com.apple.android.music.settings2.model.b$b[] r4 = new com.apple.android.music.settings2.model.b.AbstractC0601b[r1]
            r4[r0] = r13
            java.util.ArrayList r8 = p042bi.o.v(r4)
            boolean r4 = p200j8.w.c()
            if (r4 == 0) goto La7
            r4 = 2132018032(0x7f140370, float:1.967436E38)
            java.lang.String r15 = r3.getString(r4)
            kotlin.jvm.internal.l.f(r15, r5)
            r4 = 2132018031(0x7f14036f, float:1.9674357E38)
            java.lang.String r16 = r3.getString(r4)
            com.apple.android.music.settings2.model.b$b$e r13 = new com.apple.android.music.settings2.model.b$b$e
            Aa.a r4 = new Aa.a
            r4.<init>(r2, r1)
            boolean r14 = r7.f49797d
            boolean r6 = r7.f49794a
            r18 = r4
            r17 = r6
            r13.<init>(r14, r15, r16, r17, r18)
            r8.add(r13)
        La7:
            r4 = 2132017451(0x7f14012b, float:1.967318E38)
            java.lang.String r15 = r3.getString(r4)
            kotlin.jvm.internal.l.f(r15, r5)
            r4 = 2132017452(0x7f14012c, float:1.9673183E38)
            java.lang.String r16 = r3.getString(r4)
            boolean r4 = r7.f49794a
            if (r4 == 0) goto Lc5
            boolean r4 = r2.isSocialAvailable()
            if (r4 == 0) goto Lc5
            r17 = r1
            goto Lc7
        Lc5:
            r17 = r0
        Lc7:
            com.apple.android.music.settings2.model.b$b$e r13 = new com.apple.android.music.settings2.model.b$b$e
            S.M0 r0 = new S.M0
            r0.<init>(r2, r1)
            boolean r14 = r7.f49798e
            r18 = r0
            r13.<init>(r14, r15, r16, r17, r18)
            r8.add(r13)
            boolean r0 = r2.isInvoiceSettingsEnabled()
            if (r0 == 0) goto L10c
            r0 = 2132018623(0x7f1405bf, float:1.9675558E38)
            java.lang.String r15 = r3.getString(r0)
            kotlin.jvm.internal.l.f(r15, r5)
            r0 = 2132018622(0x7f1405be, float:1.9675556E38)
            java.lang.String r16 = r3.getString(r0)
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$e r0 = new com.apple.android.music.settings2.model.NotificationsSettingsViewModel$e
            java.lang.String r5 = "setRenewalReceiptsEnabled(Z)V"
            r6 = 0
            r1 = 1
            java.lang.Class<com.apple.android.music.settings2.model.NotificationsSettingsViewModel> r3 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.class
            java.lang.String r4 = "setRenewalReceiptsEnabled"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.apple.android.music.settings2.model.b$b$e r13 = new com.apple.android.music.settings2.model.b$b$e
            boolean r14 = r7.f49799f
            boolean r1 = r7.f49800g
            r18 = r0
            r17 = r1
            r13.<init>(r14, r15, r16, r17, r18)
            r8.add(r13)
        L10c:
            com.apple.android.music.settings2.model.b$a r0 = new com.apple.android.music.settings2.model.b$a
            r1 = 59
            r0.<init>(r12, r8, r12, r1)
            java.util.List r0 = Bd.c.l(r0)
            return r0
    }

    public final Qj.x0<O2.e> getPreferencesStateFlow() {
            r0 = this;
            Qj.x0<O2.e> r0 = r0.preferencesStateFlow
            return r0
    }

    public final p202ja.E0 getSettingsManager() {
            r0 = this;
            ja.E0 r0 = r0.settingsManager
            return r0
    }

    public final Qj.x0<com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d> getState() {
            r0 = this;
            Qj.x0<com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d> r0 = r0.state
            return r0
    }

    public final void loadOnStart() {
            r1 = this;
            r1.refreshDeviceNotificationsState()
            Qj.j0<com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d> r0 = r1._state
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d r0 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d) r0
            boolean r0 = r0.f49795b
            if (r0 != 0) goto L10
            goto L24
        L10:
            boolean r0 = r1.hasLoadedServerState
            if (r0 != 0) goto L24
            boolean r0 = A.b.g()
            if (r0 != 0) goto L1b
            goto L24
        L1b:
            r0 = 1
            r1.hasLoadedServerState = r0
            r1.loadPushSettings()
            r1.loadRenewalReceiptsSetting()
        L24:
            return
    }
}
