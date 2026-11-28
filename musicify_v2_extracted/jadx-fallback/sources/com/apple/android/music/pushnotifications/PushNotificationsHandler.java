package com.apple.android.music.pushnotifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class PushNotificationsHandler {
    private static final java.lang.String TAG = "PushNotificationsHandler";
    public static final java.lang.String TAG_INAPP_NOTIF_PERIODIC_WORK_REQUEST = "inapp_notification_periodic_sync";
    public static final java.lang.String TAG_RESTORE_WORK = "single_restore_work";
    public static final java.lang.String TAG_SINGLE_SYNC_WORK = "single_sync_work";
    private static final java.util.Set<java.lang.String> notificationChannelIds = null;



    /* JADX INFO: renamed from: com.apple.android.music.pushnotifications.PushNotificationsHandler$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public class AnonymousClass3 implements Dh.g<com.apple.android.music.model.AccountNotificationsStateResponse, p522zh.m<java.lang.String>> {
        final /* synthetic */ java.lang.String val$currentDateString;

        public AnonymousClass3(java.lang.String r1) {
                r0 = this;
                r0.val$currentDateString = r1
                r0.<init>()
                return
        }

        public static /* synthetic */ java.lang.String a(java.lang.String r0, com.apple.android.music.model.BaseResponse r1) {
                java.lang.String r0 = lambda$apply$0(r0, r1)
                return r0
        }

        private static /* synthetic */ java.lang.String lambda$apply$0(java.lang.String r0, com.apple.android.music.model.BaseResponse r1) throws java.lang.Throwable {
                return r0
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public /* bridge */ /* synthetic */ p522zh.m<java.lang.String> mo3apply(com.apple.android.music.model.AccountNotificationsStateResponse r1) throws java.lang.Throwable {
                r0 = this;
                com.apple.android.music.model.AccountNotificationsStateResponse r1 = (com.apple.android.music.model.AccountNotificationsStateResponse) r1
                zh.m r0 = r0.apply2(r1)
                return r0
        }

        /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
        public p522zh.m<java.lang.String> apply2(com.apple.android.music.model.AccountNotificationsStateResponse r5) throws java.lang.Exception {
                r4 = this;
                java.util.List r5 = r5.getPushNotificationSettings()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                int r1 = r5.size()
                if (r1 <= 0) goto L57
                java.util.Iterator r5 = r5.iterator()
            L13:
                boolean r1 = r5.hasNext()
                if (r1 == 0) goto L57
                java.lang.Object r1 = r5.next()
                com.apple.android.music.model.PushNotificationSetting r1 = (com.apple.android.music.model.PushNotificationSetting) r1
                java.lang.String r2 = r1.getName()
                if (r2 == 0) goto L13
                java.lang.Boolean r2 = r1.getIsEnabled()
                if (r2 == 0) goto L33
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L33
                r2 = 1
                goto L34
            L33:
                r2 = 0
            L34:
                java.lang.String r3 = r1.getName()
                boolean r3 = p202ja.I0.a(r3)
                if (r3 == r2) goto L13
                if (r2 != 0) goto L13
                com.apple.android.music.model.PushNotificationSetting r2 = new com.apple.android.music.model.PushNotificationSetting
                r2.<init>()
                java.lang.String r1 = r1.getName()
                r2.setName(r1)
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
                r2.setIsEnabled(r1)
                r0.add(r2)
                goto L13
            L57:
                int r5 = r0.size()
                if (r5 <= 0) goto L6d
                zh.m r5 = com.apple.android.music.pushnotifications.PushNotificationsHandler.getSetNotificationsSettingsRequest(r0)
                java.lang.String r4 = r4.val$currentDateString
                com.apple.android.music.pushnotifications.e r0 = new com.apple.android.music.pushnotifications.e
                r0.<init>(r4)
                Mh.l r4 = r5.h(r0)
                return r4
            L6d:
                java.lang.String r4 = r4.val$currentDateString
                Mh.k r4 = p522zh.m.g(r4)
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.pushnotifications.PushNotificationsHandler$4, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$PushType = null;

        static {
                com.apple.android.music.model.notifications.PushType[] r0 = com.apple.android.music.model.notifications.PushType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.pushnotifications.PushNotificationsHandler.AnonymousClass4.$SwitchMap$com$apple$android$music$model$notifications$PushType = r0
                com.apple.android.music.model.notifications.PushType r1 = com.apple.android.music.model.notifications.PushType.FuseSlotEvictionAlert     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.pushnotifications.PushNotificationsHandler.AnonymousClass4.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.model.notifications.PushType r1 = com.apple.android.music.model.notifications.PushType.FuseSlotEvictionAlertCustomMessage     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.pushnotifications.PushNotificationsHandler.AnonymousClass4.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.model.notifications.PushType r1 = com.apple.android.music.model.notifications.PushType.FuseCancelSub     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.pushnotifications.PushNotificationsHandler.AnonymousClass4.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.model.notifications.PushType r1 = com.apple.android.music.model.notifications.PushType.Unknown     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    static {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.apple.android.music.pushnotifications.PushNotificationsHandler.notificationChannelIds = r0
            return
    }

    public PushNotificationsHandler() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void a(boolean r0) {
            lambda$sendNotificationAllowExplicitRequest$2(r0)
            return
    }

    public static /* synthetic */ void b(java.lang.String r0) {
            lambda$checkNotificationsSettingsInSync$4(r0)
            return
    }

    public static /* synthetic */ void c(android.content.Context r0, java.lang.String r1) {
            lambda$sendRegistrationToServer$0(r0, r1)
            return
    }

    public static void checkNotificationsSettingsInSync() {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r1 = isOnBoarded()
            if (r1 == 0) goto L97
            boolean r1 = A.b.g()
            if (r1 == 0) goto L97
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.lang.String r2 = "dd-MM-yyyy"
            java.util.Locale r3 = java.util.Locale.US
            r1.<init>(r2, r3)
            ja.t0 r2 = p202ja.C5141t0.f60939a
            ja.E0 r2 = p202ja.C5141t0.a()
            O2.e$a<java.lang.String> r3 = p202ja.C5141t0.f60944f
            java.lang.String r4 = p202ja.C5141t0.f60945g
            java.lang.Object r2 = r2.d(r3, r4)
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = r2.equals(r4)
            java.util.Calendar r5 = java.util.Calendar.getInstance()
            java.util.Date r5 = r5.getTime()
            java.lang.String r5 = r1.format(r5)
            boolean r4 = r2.equals(r4)
            if (r4 != 0) goto L5f
            java.util.Date r2 = r1.parse(r2)     // Catch: java.text.ParseException -> L5f
            java.util.Date r1 = r1.parse(r5)     // Catch: java.text.ParseException -> L5f
            long r6 = r1.getTime()     // Catch: java.text.ParseException -> L5f
            long r1 = r2.getTime()     // Catch: java.text.ParseException -> L5f
            long r6 = r6 - r1
            r1 = 86400000(0x5265c00, double:4.2687272E-316)
            long r6 = r6 / r1
            int r1 = (int) r6
            goto L60
        L5f:
            r1 = 0
        L60:
            if (r3 != 0) goto L64
            if (r1 <= 0) goto L97
        L64:
            gc.d r1 = p144gc.d.d()
            r1.getClass()
            boolean r1 = p144gc.d.f(r0)
            if (r1 == 0) goto L97
            zh.m r1 = getNotificationsSettingsRequest()
            com.apple.android.music.pushnotifications.PushNotificationsHandler$3 r2 = new com.apple.android.music.pushnotifications.PushNotificationsHandler$3
            r2.<init>(r5)
            Mh.i r1 = r1.f(r2)
            zh.l r2 = p502yh.a.a()
            Mh.m r1 = r1.i(r2)
            J3.i r2 = new J3.i
            r2.<init>()
            com.apple.android.music.common.D0 r3 = new com.apple.android.music.common.D0
            r3.<init>()
            com.apple.android.music.common.D0$a r3 = r3.a()
            r1.j(r2, r3)
        L97:
            boolean r1 = getAllowExplicitNeedSync()
            if (r1 == 0) goto La4
            boolean r1 = p202ja.L0.d()
            sendNotificationAllowExplicitRequest(r0, r1)
        La4:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            k2.q r1 = new k2.q
            r1.<init>(r0)
            android.app.NotificationManager r0 = r1.f61816a
            boolean r0 = r0.areNotificationsEnabled()
            boolean r1 = getMusicEnabledNeedSync(r0)
            if (r1 == 0) goto Lc2
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            sendNotificationEnableMusicRequest(r1, r0)
        Lc2:
            return
    }

    @android.annotation.TargetApi(26)
    public static void createNotificationChannel(java.lang.String r3, int r4, int r5) {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r1 = "notification"
            java.lang.Object r1 = r0.getSystemService(r1)
            android.app.NotificationManager r1 = (android.app.NotificationManager) r1
            android.app.NotificationChannel r2 = new android.app.NotificationChannel
            java.lang.String r4 = r0.getString(r4)
            r2.<init>(r3, r4, r5)
            r4 = 0
            r2.enableVibration(r4)
            r2.enableLights(r4)
            if (r1 == 0) goto L28
            r1.createNotificationChannel(r2)
            java.util.Set<java.lang.String> r4 = com.apple.android.music.pushnotifications.PushNotificationsHandler.notificationChannelIds
            r4.add(r3)
        L28:
            return
    }

    public static android.graphics.Bitmap createNotificationMonogram(android.content.Context r4, java.lang.String r5) {
            android.content.res.Resources r0 = r4.getResources()
            r1 = 17104901(0x1050005, float:2.4428256E-38)
            float r0 = r0.getDimension(r1)
            int r0 = (int) r0
            android.widget.FrameLayout r1 = new android.widget.FrameLayout
            r1.<init>(r4)
            android.content.res.Resources r2 = r4.getResources()
            r3 = 2131232592(0x7f080750, float:1.8081298E38)
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r3)
            r1.setBackground(r2)
            android.view.ViewGroup$LayoutParams r2 = new android.view.ViewGroup$LayoutParams
            r2.<init>(r0, r0)
            r1.setLayoutParams(r2)
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            r2 = 2131560342(0x7f0d0796, float:1.8746054E38)
            r3 = 1
            android.view.View r4 = r4.inflate(r2, r1, r3)
            r1 = 2131363750(0x7f0a07a6, float:1.8347318E38)
            android.view.View r1 = r4.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            int r2 = com.apple.android.music.common.views.Monogram.f42389f
            java.lang.String r5 = com.apple.android.music.utils.C4153i.f(r5)
            int r2 = r5.length()
            r3 = 2
            int r2 = java.lang.Math.min(r2, r3)
            r3 = 0
            java.lang.String r5 = r5.substring(r3, r2)
            r1.setText(r5)
            r5 = 1103101952(0x41c00000, float:24.0)
            r1.setTextSize(r5)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            r4.measure(r5, r1)
            r4.layout(r3, r3, r0, r0)
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createBitmap(r0, r0, r5)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r5)
            r4.draw(r0)
            return r5
    }

    private static p400tb.c createRequestOperation(java.lang.String r2, com.apple.android.music.storeapi.bplist.a r3) {
            tb.c$a r0 = new tb.c$a
            r0.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r0.e(r1)
            r0.f(r2)
            java.lang.String r2 = "Content-Type"
            java.lang.String r1 = "application/x-apple-plist"
            r0.c(r2, r1)
            java.lang.String r2 = com.apple.android.music.storeapi.bplist.i.a(r3)
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r2 = r2.getBytes(r3)
            r0.b(r2)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r2 = r0.f76198j
            r2.streamMode()
            tb.b r2 = r0.a()
            return r2
    }

    private static com.apple.android.music.model.AccountNotificationsStateResponse createSettingsListRequestBody(java.lang.String r2, boolean r3) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.model.PushNotificationSetting r1 = new com.apple.android.music.model.PushNotificationSetting
            r1.<init>()
            r1.setName(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            r1.setIsEnabled(r2)
            r0.add(r1)
            com.apple.android.music.model.AccountNotificationsStateResponse r2 = new com.apple.android.music.model.AccountNotificationsStateResponse
            r2.<init>()
            r2.setPushNotificationSettings(r0)
            return r2
    }

    public static /* synthetic */ void d(boolean r0) {
            lambda$sendNotificationEnableMusicRequest$3(r0)
            return
    }

    @android.annotation.TargetApi(26)
    public static void deleteAllNotificationChannels() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r1 = "notification"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            if (r0 == 0) goto L37
            java.util.List r1 = r0.getNotificationChannels()
            java.util.Iterator r1 = r1.iterator()
        L18:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L37
            java.lang.Object r2 = r1.next()
            android.app.NotificationChannel r2 = (android.app.NotificationChannel) r2
            java.lang.String r2 = r2.getId()
            java.util.Set<java.lang.String> r3 = com.apple.android.music.pushnotifications.PushNotificationsHandler.notificationChannelIds
            boolean r4 = r3.contains(r2)
            if (r4 == 0) goto L18
            r0.deleteNotificationChannel(r2)
            r3.remove(r2)
            goto L18
        L37:
            return
    }

    @android.annotation.TargetApi(26)
    public static void deleteAllSocialNotificationChannels() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r1 = "notification"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            if (r0 == 0) goto L40
            com.apple.android.music.pushnotifications.NotificationChannelType[] r1 = com.apple.android.music.pushnotifications.NotificationChannelType.values()
            int r2 = r1.length
            r3 = 0
        L16:
            if (r3 >= r2) goto L3b
            r4 = r1[r3]
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r5 = r4.getNotificationType()
            java.lang.String r5 = r5.getValue()
            java.util.Set<java.lang.String> r6 = com.apple.android.music.pushnotifications.PushNotificationsHandler.notificationChannelIds
            boolean r7 = r6.contains(r5)
            if (r7 == 0) goto L38
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r4 = r4.getNotificationType()
            java.lang.String r4 = r4.getValue()
            r0.deleteNotificationChannel(r4)
            r6.remove(r5)
        L38:
            int r3 = r3 + 1
            goto L16
        L3b:
            java.lang.String r1 = "SOCIAL"
            r0.deleteNotificationChannel(r1)
        L40:
            return
    }

    @android.annotation.TargetApi(26)
    public static void deleteNotificationChannelById(java.lang.String r3) {
            java.util.Set<java.lang.String> r0 = com.apple.android.music.pushnotifications.PushNotificationsHandler.notificationChannelIds
            boolean r1 = r0.contains(r3)
            if (r1 == 0) goto L24
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r2 = "notification"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.app.NotificationManager r1 = (android.app.NotificationManager) r1
            if (r1 == 0) goto L24
            android.app.NotificationChannel r2 = r1.getNotificationChannel(r3)
            if (r2 == 0) goto L24
            r1.deleteNotificationChannel(r3)
            r0.remove(r3)
        L24:
            return
    }

    public static /* synthetic */ void e(java.lang.String r0, boolean r1) {
            lambda$sendRegistrationToServer$1(r1, r0)
            return
    }

    public static void enqueueRestoreInappNotificationsJob() {
            N5.Z r0 = N5.Z.e()
            if (r0 == 0) goto L36
            M5.u$a r1 = new M5.u$a
            java.lang.Class<com.apple.android.music.pushnotifications.jobschedule.InappNotificationRestoreWorker> r2 = com.apple.android.music.pushnotifications.jobschedule.InappNotificationRestoreWorker.class
            r1.<init>(r2)
            java.util.Set<java.lang.String> r2 = r1.f12245c
            java.lang.String r3 = "single_restore_work"
            r2.add(r3)
            M5.E r1 = r1.a()
            java.util.List r1 = Bd.c.l(r1)
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L2e
            N5.C r2 = new N5.C
            M5.j r3 = M5.j.KEEP
            r4 = 0
            r2.<init>(r0, r4, r3, r1)
            r2.h1()
            return
        L2e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "enqueue needs at least one WorkRequest."
            r0.<init>(r1)
            throw r0
        L36:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider."
            r0.<init>(r1)
            throw r0
    }

    public static void forceInappNotificationsSyncJob() {
            N5.Z r0 = N5.Z.e()
            if (r0 == 0) goto L36
            M5.u$a r1 = new M5.u$a
            java.lang.Class<com.apple.android.music.pushnotifications.jobschedule.InappNotificationSyncWorker> r2 = com.apple.android.music.pushnotifications.jobschedule.InappNotificationSyncWorker.class
            r1.<init>(r2)
            java.util.Set<java.lang.String> r2 = r1.f12245c
            java.lang.String r3 = "single_sync_work"
            r2.add(r3)
            M5.E r1 = r1.a()
            java.util.List r1 = Bd.c.l(r1)
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L2e
            N5.C r2 = new N5.C
            M5.j r3 = M5.j.KEEP
            r4 = 0
            r2.<init>(r0, r4, r3, r1)
            r2.h1()
            return
        L2e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "enqueue needs at least one WorkRequest."
            r0.<init>(r1)
            throw r0
        L36:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider."
            r0.<init>(r1)
            throw r0
    }

    private static com.apple.android.music.storeapi.bplist.a getAllowExplicitBPlist(java.lang.String r1, boolean r2) {
            java.lang.String r0 = "guid"
            java.util.HashMap r1 = J3.B.b(r0, r1)
            if (r2 == 0) goto Lb
            java.lang.String r2 = "true"
            goto Ld
        Lb:
            java.lang.String r2 = "false"
        Ld:
            java.lang.String r0 = "enabled"
            r1.put(r0, r2)
            java.lang.String r2 = "notification-type"
            java.lang.String r0 = "purchase"
            r1.put(r2, r0)
            com.apple.android.music.storeapi.bplist.a r2 = new com.apple.android.music.storeapi.bplist.a
            r2.<init>()
            r2.a(r1)
            return r2
    }

    private static boolean getAllowExplicitNeedSync() {
            ja.t0 r0 = p202ja.C5141t0.f60939a
            ja.E0 r0 = p202ja.C5141t0.a()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5141t0.f60943e
            java.lang.Object r0 = r0.d(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static com.apple.android.music.storeapi.bplist.a getMusicEnabledBPlist(java.lang.String r1, boolean r2) {
            java.lang.String r0 = "guid"
            java.util.HashMap r1 = J3.B.b(r0, r1)
            if (r2 == 0) goto Lb
            java.lang.String r2 = "1"
            goto Ld
        Lb:
            java.lang.String r2 = "0"
        Ld:
            java.lang.String r0 = "enableSocial"
            r1.put(r0, r2)
            com.apple.android.music.storeapi.bplist.a r2 = new com.apple.android.music.storeapi.bplist.a
            r2.<init>()
            r2.a(r1)
            return r2
    }

    private static boolean getMusicEnabledNeedSync(boolean r3) {
            ja.t0 r0 = p202ja.C5141t0.f60939a
            ja.E0 r0 = p202ja.C5141t0.a()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5141t0.f60946h
            java.lang.Object r0 = r0.d(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == r3) goto L18
            r3 = 1
            goto L19
        L18:
            r3 = 0
        L19:
            if (r3 == 0) goto L24
            ja.E0 r0 = p202ja.C5141t0.a()
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5141t0.f60947i
            r0.h(r2, r1)
        L24:
            return r3
    }

    public static p522zh.m<com.apple.android.music.model.AccountNotificationsStateResponse> getNotificationSettingsFromServer() {
            zh.m r0 = getNotificationsSettingsRequest()
            com.apple.android.music.pushnotifications.PushNotificationsHandler$2 r1 = new com.apple.android.music.pushnotifications.PushNotificationsHandler$2
            r1.<init>()
            Mh.l r0 = r0.h(r1)
            return r0
    }

    public static p522zh.m<com.apple.android.music.model.AccountNotificationsStateResponse> getNotificationsSettingsRequest() {
            com.google.gson.Gson r0 = p224kb.q.f62764a
            kb.m r0 = new kb.m
            r0.<init>()
            Mh.a r1 = new Mh.a
            r1.<init>(r0)
            zh.l r0 = p502yh.a.a()
            Mh.m r0 = r1.i(r0)
            return r0
    }

    private static com.apple.android.music.storeapi.bplist.a getRegistrationBPlist(java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            lb.a r1 = Oc.c.h()
            Ck.b0 r1 = r1.a()
            java.lang.String r1 = r1.J0()
            java.lang.String r2 = "device-name"
            r0.put(r2, r1)
            java.lang.String r1 = "environment"
            r0.put(r1, r3)
            java.lang.String r3 = "guid"
            r0.put(r3, r5)
            java.lang.String r3 = "token"
            byte[] r4 = r4.getBytes()
            r0.put(r3, r4)
            com.apple.android.music.storeapi.bplist.a r3 = new com.apple.android.music.storeapi.bplist.a
            r3.<init>()
            r3.a(r0)
            return r3
    }

    public static p522zh.m<com.apple.android.music.model.BaseResponse> getSetNotificationsSettingsRequest(com.apple.android.music.model.AccountNotificationsStateResponse r3) {
            gk.r r0 = com.apple.android.music.utils.B0.f51059a
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r3, r0)
            gk.z r0 = new gk.z
            r0.<init>()
            Ck.W r1 = new Ck.W
            r2 = 4
            r1.<init>(r3, r2)
            java.lang.String r3 = "pushNotificationSettings"
            gk.e r2 = new gk.e
            r2.<init>()
            r1.invoke(r2)
            gk.d r1 = r2.b()
            r0.b(r1, r3)
            gk.y r3 = r0.a()
            java.lang.String r3 = r3.toString()
            com.google.gson.Gson r0 = p224kb.q.f62764a
            java.lang.String r0 = "jsonBody"
            kotlin.jvm.internal.l.g(r3, r0)
            kb.o r0 = new kb.o
            r0.<init>(r3)
            Mh.a r3 = new Mh.a
            r3.<init>(r0)
            zh.l r0 = p502yh.a.a()
            Mh.m r3 = r3.i(r0)
            return r3
    }

    public static p522zh.m<com.apple.android.music.model.BaseResponse> getSetNotificationsSettingsRequest(java.util.List<com.apple.android.music.model.PushNotificationSetting> r1) {
            com.apple.android.music.model.AccountNotificationsStateResponse r0 = new com.apple.android.music.model.AccountNotificationsStateResponse
            r0.<init>()
            r0.setPushNotificationSettings(r1)
            zh.m r1 = getSetNotificationsSettingsRequest(r0)
            return r1
    }

    private static boolean isOnBoarded() {
            r0 = 1
            return r0
    }

    private static void lambda$checkNotificationsSettingsInSync$4(java.lang.String r2) throws java.lang.Throwable {
            ja.t0 r0 = p202ja.C5141t0.f60939a
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            ja.t0 r0 = p202ja.C5141t0.f60939a
            ja.E0 r0 = p202ja.C5141t0.a()
            O2.e$a<java.lang.String> r1 = p202ja.C5141t0.f60944f
            r0.h(r1, r2)
            return
    }

    private static void lambda$sendNotificationAllowExplicitRequest$2(boolean r3) {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            com.apple.android.music.storeapi.model.BagConfig r0 = r0.lastBagConfig()
            if (r0 == 0) goto L1a
            android.net.Uri r0 = r0.getPushAllowExplicitUrl()
            goto L1b
        L1a:
            r0 = 0
        L1b:
            if (r0 != 0) goto L1e
            goto L54
        L1e:
            P8.a r1 = p242la.C5335f0.z()     // Catch: java.lang.Exception -> L54
            com.apple.android.music.foothill.impl.d r1 = r1.a()     // Catch: java.lang.Exception -> L54
            java.lang.String r1 = r1.a()     // Catch: java.lang.Exception -> L54
            com.apple.android.music.storeapi.bplist.a r3 = getAllowExplicitBPlist(r1, r3)     // Catch: java.lang.Exception -> L54
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L54
            tb.c r3 = createRequestOperation(r0, r3)     // Catch: java.lang.Exception -> L54
            Nj.T0 r0 = Nj.Y.f13597b     // Catch: java.lang.Exception -> L54
            tb.f r3 = r3.b(r0)     // Catch: java.lang.Exception -> L54
            B extends com.apple.android.music.storeapi.modelprivate.Response r0 = r3.f76211b     // Catch: java.lang.Exception -> L54
            com.apple.android.music.storeapi.modelprivate.Error r0 = r0.getError()     // Catch: java.lang.Exception -> L54
            if (r0 != 0) goto L4f
            ja.E0 r0 = p202ja.C5141t0.a()     // Catch: java.lang.Exception -> L54
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L54
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5141t0.f60943e     // Catch: java.lang.Exception -> L54
            r0.h(r2, r1)     // Catch: java.lang.Exception -> L54
        L4f:
            B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b     // Catch: java.lang.Exception -> L54
            r3.bodyAsString()     // Catch: java.lang.Exception -> L54
        L54:
            return
    }

    private static void lambda$sendNotificationEnableMusicRequest$3(boolean r3) {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            com.apple.android.music.storeapi.model.BagConfig r0 = r0.lastBagConfig()
            if (r0 == 0) goto L1a
            android.net.Uri r0 = r0.getPushMusicEnableUrl()
            goto L1b
        L1a:
            r0 = 0
        L1b:
            if (r0 != 0) goto L1e
            goto L5e
        L1e:
            P8.a r1 = p242la.C5335f0.z()     // Catch: java.lang.Exception -> L5e
            com.apple.android.music.foothill.impl.d r1 = r1.a()     // Catch: java.lang.Exception -> L5e
            java.lang.String r1 = r1.a()     // Catch: java.lang.Exception -> L5e
            com.apple.android.music.storeapi.bplist.a r1 = getMusicEnabledBPlist(r1, r3)     // Catch: java.lang.Exception -> L5e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L5e
            tb.c r0 = createRequestOperation(r0, r1)     // Catch: java.lang.Exception -> L5e
            Nj.T0 r1 = Nj.Y.f13597b     // Catch: java.lang.Exception -> L5e
            tb.f r0 = r0.b(r1)     // Catch: java.lang.Exception -> L5e
            B extends com.apple.android.music.storeapi.modelprivate.Response r0 = r0.f76211b     // Catch: java.lang.Exception -> L5e
            com.apple.android.music.storeapi.modelprivate.Error r0 = r0.getError()     // Catch: java.lang.Exception -> L5e
            if (r0 != 0) goto L5e
            ja.E0 r0 = p202ja.C5141t0.a()     // Catch: java.lang.Exception -> L5e
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L5e
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5141t0.f60947i     // Catch: java.lang.Exception -> L5e
            r0.h(r2, r1)     // Catch: java.lang.Exception -> L5e
            ja.t0 r0 = p202ja.C5141t0.f60939a     // Catch: java.lang.Exception -> L5e
            ja.E0 r0 = p202ja.C5141t0.a()     // Catch: java.lang.Exception -> L5e
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Exception -> L5e
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5141t0.f60946h     // Catch: java.lang.Exception -> L5e
            r0.h(r1, r3)     // Catch: java.lang.Exception -> L5e
        L5e:
            return
    }

    private static /* synthetic */ void lambda$sendRegistrationToServer$0(android.content.Context r0, java.lang.String r1) {
            sendRegistrationToServer(r0, r1)
            return
    }

    private static void lambda$sendRegistrationToServer$1(boolean r3, java.lang.String r4) {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            ja.t0 r0 = p202ja.C5141t0.f60939a
            ja.E0 r0 = p202ja.C5141t0.a()
            O2.e$a<java.lang.String> r1 = p202ja.C5141t0.f60952o
            java.lang.String r2 = p202ja.C5141t0.f60953p
            java.lang.Object r0 = r0.d(r1, r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r3 != 0) goto L26
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L26
            boolean r3 = r0.equals(r4)
            if (r3 == 0) goto L26
            goto L7c
        L26:
            com.apple.android.music.storeapi.model.BagConfig r3 = H.C1151a.b()
            if (r3 == 0) goto L31
            android.net.Uri r0 = r3.getPushRegisterUrl()
            goto L32
        L31:
            r0 = 0
        L32:
            if (r0 != 0) goto L3e
            ja.E0 r3 = p202ja.C5141t0.a()
            java.lang.String r4 = ""
            r3.h(r1, r4)
            return
        L3e:
            java.lang.String r3 = r3.getPushEnvironment()     // Catch: java.lang.Exception -> L7c
            r0.toString()     // Catch: java.lang.Exception -> L7c
            P8.a r2 = p242la.C5335f0.z()     // Catch: java.lang.Exception -> L7c
            com.apple.android.music.foothill.impl.d r2 = r2.a()     // Catch: java.lang.Exception -> L7c
            java.lang.String r2 = r2.a()     // Catch: java.lang.Exception -> L7c
            com.apple.android.music.storeapi.bplist.a r3 = getRegistrationBPlist(r3, r4, r2)     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L7c
            tb.c r3 = createRequestOperation(r0, r3)     // Catch: java.lang.Exception -> L7c
            Nj.T0 r0 = Nj.Y.f13597b     // Catch: java.lang.Exception -> L7c
            tb.f r3 = r3.b(r0)     // Catch: java.lang.Exception -> L7c
            B extends com.apple.android.music.storeapi.modelprivate.Response r0 = r3.f76211b     // Catch: java.lang.Exception -> L7c
            com.apple.android.music.storeapi.modelprivate.Error r0 = r0.getError()     // Catch: java.lang.Exception -> L7c
            if (r0 != 0) goto L77
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)     // Catch: java.lang.Exception -> L7c
            ja.E0 r0 = p202ja.C5141t0.a()     // Catch: java.lang.Exception -> L7c
            r0.h(r1, r4)     // Catch: java.lang.Exception -> L7c
        L77:
            B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b     // Catch: java.lang.Exception -> L7c
            r3.bodyAsString()     // Catch: java.lang.Exception -> L7c
        L7c:
            return
    }

    public static void postNotification(com.apple.android.music.pushnotifications.ConcertPostNotificationEventData r2) {
            P9.d r0 = new P9.d
            r1 = 87
            r0.<init>(r1, r2)
            P9.f.a(r0)
            return
    }

    public static final p522zh.m<com.apple.android.music.model.notifications.InAppSyncResponse> restoreInappNotifications(android.content.Context r4) {
            long r0 = J3.F.b()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L30
            P8.a r4 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r4 = r4.a()
            java.lang.String r4 = r4.a()
            com.google.gson.Gson r0 = p224kb.q.f62764a
            java.lang.String r0 = "guid"
            kotlin.jvm.internal.l.g(r4, r0)
            kb.n r0 = new kb.n
            r0.<init>(r4)
            Mh.a r4 = new Mh.a
            r4.<init>(r0)
            zh.l r0 = p502yh.a.a()
            Mh.m r4 = r4.i(r0)
            return r4
        L30:
            java.lang.Throwable r4 = new java.lang.Throwable
            java.lang.String r0 = "PushNotificationsHnalder restoreInappNotifications error no dsid"
            r4.<init>(r0)
            Mh.h r4 = p522zh.m.e(r4)
            return r4
    }

    public static void sendNotificationAllowExplicitRequest(android.content.Context r3, boolean r4) {
            java.lang.String r3 = com.apple.android.music.pushnotifications.PushNotificationsHandler.TAG
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            ja.E0 r0 = p202ja.C5141t0.a()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5141t0.f60943e
            r0.h(r2, r1)
            com.apple.android.music.pushnotifications.d r0 = new com.apple.android.music.pushnotifications.d
            r0.<init>(r4)
            com.apple.android.music.utils.H.b(r3, r0)
            return
    }

    public static void sendNotificationEnableMusicRequest(android.content.Context r3, boolean r4) {
            java.lang.String r3 = com.apple.android.music.pushnotifications.PushNotificationsHandler.TAG
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            ja.E0 r0 = p202ja.C5141t0.a()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5141t0.f60947i
            r0.h(r2, r1)
            com.apple.android.music.pushnotifications.b r0 = new com.apple.android.music.pushnotifications.b
            r0.<init>(r4)
            com.apple.android.music.utils.H.b(r3, r0)
            return
    }

    public static void sendRegistrationToServer(android.content.Context r2) {
            com.google.firebase.messaging.FirebaseMessaging r0 = com.google.firebase.messaging.FirebaseMessaging.getInstance()
            Ve.k r0 = r0.getToken()
            J4.K0 r1 = new J4.K0
            r1.<init>(r2)
            r0.f(r1)
            return
    }

    public static void sendRegistrationToServer(android.content.Context r1, java.lang.String r2) {
            r0 = 0
            sendRegistrationToServer(r1, r2, r0)
            return
    }

    public static void sendRegistrationToServer(android.content.Context r1, java.lang.String r2, boolean r3) {
            java.lang.String r1 = com.apple.android.music.pushnotifications.PushNotificationsHandler.TAG
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            boolean r0 = r0.isLoggedIn()
            if (r0 != 0) goto L18
            goto L1a
        L18:
            if (r2 != 0) goto L1b
        L1a:
            return
        L1b:
            com.apple.android.music.pushnotifications.c r0 = new com.apple.android.music.pushnotifications.c
            r0.<init>(r3, r2)
            com.apple.android.music.utils.H.b(r1, r0)
            return
    }

    @android.annotation.TargetApi(26)
    public static void setNotificationChannel(java.lang.String r1, boolean r2) {
            if (r2 == 0) goto L14
            com.apple.android.music.pushnotifications.NotificationChannelType r2 = com.apple.android.music.pushnotifications.NotificationChannelType.getNotificationChannelType(r1)
            java.util.Objects.toString(r2)
            if (r2 == 0) goto L13
            int r2 = r2.getTitleResId()
            r0 = 3
            createNotificationChannel(r1, r2, r0)
        L13:
            return
        L14:
            deleteNotificationChannelById(r1)
            return
    }

    public static p522zh.m<com.apple.android.music.model.BaseResponse> setNotificationSettingsToServer(java.lang.String r2, boolean r3) {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 1
            sendNotificationEnableMusicRequest(r0, r1)
            com.apple.android.music.model.AccountNotificationsStateResponse r0 = createSettingsListRequestBody(r2, r3)
            zh.m r0 = getSetNotificationsSettingsRequest(r0)
            com.apple.android.music.pushnotifications.PushNotificationsHandler$1 r1 = new com.apple.android.music.pushnotifications.PushNotificationsHandler$1
            r1.<init>(r2, r3)
            Mh.l r2 = r0.h(r1)
            return r2
    }

    public static void showPendingDialogs() {
            ja.c r0 = p202ja.C5107c.f60731a
            r0.getClass()
            ja.E0 r1 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60709E
            java.lang.String r3 = ""
            java.lang.Object r1 = r1.d(r2, r3)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r3 = r1.length()
            r4 = 0
            if (r3 != 0) goto L1b
            r1 = r4
        L1b:
            java.lang.String r1 = (java.lang.String) r1
            r0.getClass()
            ja.E0 r0 = p202ja.C5107c.f()
            r0.h(r2, r4)
            if (r1 == 0) goto L9b
            com.apple.android.music.pushnotifications.PendingDialog r0 = com.apple.android.music.utils.B0.h(r1)     // Catch: java.lang.Exception -> L97
            if (r0 == 0) goto L9b
            int r1 = r0.getPushType()     // Catch: java.lang.Exception -> L97
            if (r1 <= 0) goto L9b
            int r1 = r0.getPushType()     // Catch: java.lang.Exception -> L97
            com.apple.android.music.model.notifications.PushType r1 = com.apple.android.music.model.notifications.PushType.getPushType(r1)     // Catch: java.lang.Exception -> L97
            if (r1 == 0) goto L9b
            int[] r2 = com.apple.android.music.pushnotifications.PushNotificationsHandler.AnonymousClass4.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.Exception -> L97
            int r1 = r1.ordinal()     // Catch: java.lang.Exception -> L97
            r1 = r2[r1]     // Catch: java.lang.Exception -> L97
            r2 = 1
            r5 = 600000(0x927c0, double:2.964394E-318)
            if (r1 == r2) goto L76
            r2 = 2
            if (r1 == r2) goto L5a
            r0 = 3
            if (r1 == r0) goto L54
            goto L8d
        L54:
            com.apple.android.music.events.FuseCancelSubscriptionEvent r4 = new com.apple.android.music.events.FuseCancelSubscriptionEvent     // Catch: java.lang.Exception -> L97
            r4.<init>()     // Catch: java.lang.Exception -> L97
            goto L8d
        L5a:
            java.util.Date r1 = new java.util.Date     // Catch: java.lang.Exception -> L97
            r1.<init>()     // Catch: java.lang.Exception -> L97
            long r1 = r1.getTime()     // Catch: java.lang.Exception -> L97
            long r7 = r0.getTimestamp()     // Catch: java.lang.Exception -> L97
            long r1 = r1 - r7
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 >= 0) goto L8d
            com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent r4 = new com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent     // Catch: java.lang.Exception -> L97
            com.apple.android.music.model.notifications.Payload r0 = r0.getPayload()     // Catch: java.lang.Exception -> L97
            r4.<init>(r0)     // Catch: java.lang.Exception -> L97
            goto L8d
        L76:
            java.util.Date r1 = new java.util.Date     // Catch: java.lang.Exception -> L97
            r1.<init>()     // Catch: java.lang.Exception -> L97
            long r1 = r1.getTime()     // Catch: java.lang.Exception -> L97
            long r7 = r0.getTimestamp()     // Catch: java.lang.Exception -> L97
            long r1 = r1 - r7
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 >= 0) goto L8d
            com.apple.android.music.events.FuseEvictionAlertEvent r4 = new com.apple.android.music.events.FuseEvictionAlertEvent     // Catch: java.lang.Exception -> L97
            r4.<init>()     // Catch: java.lang.Exception -> L97
        L8d:
            if (r4 == 0) goto L9b
            lh.b r0 = p248lh.b.b()     // Catch: java.lang.Exception -> L97
            r0.f(r4)     // Catch: java.lang.Exception -> L97
            return
        L97:
            r0 = move-exception
            r0.getMessage()
        L9b:
            return
    }

    public static void showPendingPriceChangeDialog() {
            ja.a1 r0 = p202ja.a1.f60659a     // Catch: java.lang.Exception -> L53
            r0.getClass()     // Catch: java.lang.Exception -> L53
            ja.E0 r0 = p202ja.a1.j()     // Catch: java.lang.Exception -> L53
            O2.e$a<java.lang.String> r1 = p202ja.a1.f60670m     // Catch: java.lang.Exception -> L53
            java.lang.String r2 = ""
            java.lang.Object r0 = r0.d(r1, r2)     // Catch: java.lang.Exception -> L53
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L53
            if (r0 == 0) goto L57
            com.apple.android.music.pushnotifications.PendingDialog r0 = com.apple.android.music.utils.B0.h(r0)     // Catch: java.lang.Exception -> L53
            java.util.Objects.toString(r0)     // Catch: java.lang.Exception -> L53
            if (r0 == 0) goto L57
            int r1 = r0.getPushType()     // Catch: java.lang.Exception -> L53
            if (r1 <= 0) goto L57
            int r1 = r0.getPushType()     // Catch: java.lang.Exception -> L53
            com.apple.android.music.model.notifications.PushType r1 = com.apple.android.music.model.notifications.PushType.getPushType(r1)     // Catch: java.lang.Exception -> L53
            com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.PanamaPIC     // Catch: java.lang.Exception -> L53
            if (r1 != r2) goto L57
            lh.b r1 = p248lh.b.b()     // Catch: java.lang.Exception -> L53
            com.apple.android.music.events.FusePUEvent r2 = new com.apple.android.music.events.FusePUEvent     // Catch: java.lang.Exception -> L53
            r2.<init>()     // Catch: java.lang.Exception -> L53
            r3 = 0
            r2.f43082a = r3     // Catch: java.lang.Exception -> L53
            com.apple.android.music.model.notifications.Payload r4 = r0.getPayload()     // Catch: java.lang.Exception -> L53
            boolean r4 = r4 instanceof com.apple.android.music.model.notifications.PUPayload     // Catch: java.lang.Exception -> L53
            if (r4 == 0) goto L4d
            com.apple.android.music.model.notifications.Payload r0 = r0.getPayload()     // Catch: java.lang.Exception -> L53
            com.apple.android.music.model.notifications.PUPayload r0 = (com.apple.android.music.model.notifications.PUPayload) r0     // Catch: java.lang.Exception -> L53
            r2.f43082a = r0     // Catch: java.lang.Exception -> L53
            goto L4f
        L4d:
            r2.f43082a = r3     // Catch: java.lang.Exception -> L53
        L4f:
            r1.f(r2)     // Catch: java.lang.Exception -> L53
            return
        L53:
            r0 = move-exception
            r0.getMessage()
        L57:
            return
    }

    public static final p522zh.m<com.apple.android.music.model.notifications.InAppSyncResponse> syncInappNotifications(android.content.Context r4) {
            long r0 = J3.F.b()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L46
            ja.t0 r4 = p202ja.C5141t0.f60939a
            ja.E0 r4 = p202ja.C5141t0.a()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            O2.e$a<java.lang.Long> r1 = p202ja.C5141t0.f60940b
            java.lang.Object r4 = r4.d(r1, r0)
            java.lang.Number r4 = (java.lang.Number) r4
            long r0 = r4.longValue()
            P8.a r4 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r4 = r4.a()
            java.lang.String r4 = r4.a()
            com.google.gson.Gson r2 = p224kb.q.f62764a
            java.lang.String r2 = "guid"
            kotlin.jvm.internal.l.g(r4, r2)
            kb.p r2 = new kb.p
            r2.<init>(r0, r4)
            Mh.a r4 = new Mh.a
            r4.<init>(r2)
            zh.l r0 = p502yh.a.a()
            Mh.m r4 = r4.i(r0)
            return r4
        L46:
            java.lang.Throwable r4 = new java.lang.Throwable
            java.lang.String r0 = "PushNotificationsHnalder syncInappNotifications error no dsid"
            r4.<init>(r0)
            Mh.h r4 = p522zh.m.e(r4)
            return r4
    }
}
