package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CommonNotificationBuilder {
    private static final java.lang.String ACTION_RECEIVER = "com.google.android.c2dm.intent.RECEIVE";
    public static final java.lang.String FCM_FALLBACK_NOTIFICATION_CHANNEL = "fcm_fallback_notification_channel";
    public static final java.lang.String FCM_FALLBACK_NOTIFICATION_CHANNEL_LABEL = "fcm_fallback_notification_channel_label";
    private static final java.lang.String FCM_FALLBACK_NOTIFICATION_CHANNEL_NAME_NO_RESOURCE = "Misc";
    private static final int ILLEGAL_RESOURCE_ID = 0;
    public static final java.lang.String METADATA_DEFAULT_CHANNEL_ID = "com.google.firebase.messaging.default_notification_channel_id";
    public static final java.lang.String METADATA_DEFAULT_COLOR = "com.google.firebase.messaging.default_notification_color";
    public static final java.lang.String METADATA_DEFAULT_ICON = "com.google.firebase.messaging.default_notification_icon";
    private static final java.util.concurrent.atomic.AtomicInteger requestCodeProvider = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class DisplayNotificationInfo {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public final int f55567id;
        public final p215k2.m notificationBuilder;
        public final java.lang.String tag;

        public DisplayNotificationInfo(p215k2.m r1, java.lang.String r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.notificationBuilder = r1
                r0.tag = r2
                r0.f55567id = r3
                return
        }
    }

    static {
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            long r1 = android.os.SystemClock.elapsedRealtime()
            int r1 = (int) r1
            r0.<init>(r1)
            com.google.firebase.messaging.CommonNotificationBuilder.requestCodeProvider = r0
            return
    }

    private CommonNotificationBuilder() {
            r0 = this;
            r0.<init>()
            return
    }

    private static android.app.PendingIntent createContentIntent(android.content.Context r0, com.google.firebase.messaging.NotificationParams r1, java.lang.String r2, android.content.pm.PackageManager r3) {
            android.content.Intent r2 = createTargetIntent(r2, r1, r3)
            if (r2 != 0) goto L8
            r0 = 0
            return r0
        L8:
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            r2.addFlags(r3)
            android.os.Bundle r3 = r1.paramsWithReservedKeysRemoved()
            r2.putExtras(r3)
            boolean r3 = shouldUploadMetrics(r1)
            if (r3 == 0) goto L23
            java.lang.String r3 = "gcm.n.analytics_data"
            android.os.Bundle r1 = r1.paramsForAnalyticsIntent()
            r2.putExtra(r3, r1)
        L23:
            int r1 = generatePendingIntentRequestCode()
            r3 = 1073741824(0x40000000, float:2.0)
            int r3 = getPendingIntentFlags(r3)
            android.app.PendingIntent r0 = android.app.PendingIntent.getActivity(r0, r1, r2, r3)
            return r0
    }

    private static android.app.PendingIntent createDeleteIntent(android.content.Context r2, android.content.Context r3, com.google.firebase.messaging.NotificationParams r4) {
            boolean r0 = shouldUploadMetrics(r4)
            if (r0 != 0) goto L8
            r2 = 0
            return r2
        L8:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "com.google.firebase.messaging.NOTIFICATION_DISMISS"
            r0.<init>(r1)
            android.os.Bundle r4 = r4.paramsForAnalyticsIntent()
            android.content.Intent r4 = r0.putExtras(r4)
            android.app.PendingIntent r2 = createMessagingPendingIntent(r2, r3, r4)
            return r2
    }

    private static android.app.PendingIntent createMessagingPendingIntent(android.content.Context r3, android.content.Context r4, android.content.Intent r5) {
            int r0 = generatePendingIntentRequestCode()
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "com.google.android.c2dm.intent.RECEIVE"
            r1.<init>(r2)
            java.lang.String r4 = r4.getPackageName()
            android.content.Intent r4 = r1.setPackage(r4)
            java.lang.String r1 = "wrapped_intent"
            android.content.Intent r4 = r4.putExtra(r1, r5)
            r5 = 1073741824(0x40000000, float:2.0)
            int r5 = getPendingIntentFlags(r5)
            android.app.PendingIntent r3 = android.app.PendingIntent.getBroadcast(r3, r0, r4, r5)
            return r3
    }

    public static com.google.firebase.messaging.CommonNotificationBuilder.DisplayNotificationInfo createNotificationInfo(android.content.Context r6, android.content.Context r7, com.google.firebase.messaging.NotificationParams r8, java.lang.String r9, android.os.Bundle r10) {
            java.lang.String r0 = r7.getPackageName()
            android.content.res.Resources r1 = r7.getResources()
            android.content.pm.PackageManager r2 = r7.getPackageManager()
            k2.m r3 = new k2.m
            r3.<init>(r7, r9)
            java.lang.String r9 = "gcm.n.title"
            java.lang.String r9 = r8.getPossiblyLocalizedString(r1, r0, r9)
            boolean r4 = android.text.TextUtils.isEmpty(r9)
            if (r4 != 0) goto L23
            java.lang.CharSequence r9 = p215k2.m.b(r9)
            r3.f61789e = r9
        L23:
            java.lang.String r9 = "gcm.n.body"
            java.lang.String r9 = r8.getPossiblyLocalizedString(r1, r0, r9)
            boolean r4 = android.text.TextUtils.isEmpty(r9)
            if (r4 != 0) goto L40
            r3.c(r9)
            k2.l r4 = new k2.l
            r4.<init>()
            java.lang.CharSequence r9 = p215k2.m.b(r9)
            r4.f61784b = r9
            r3.f(r4)
        L40:
            java.lang.String r9 = "gcm.n.icon"
            java.lang.String r9 = r8.getString(r9)
            int r9 = getSmallIcon(r2, r1, r0, r9, r10)
            android.app.Notification r4 = r3.w
            r4.icon = r9
            android.net.Uri r9 = getSound(r0, r8, r1)
            r1 = 4
            if (r9 == 0) goto L6f
            android.app.Notification r4 = r3.w
            r4.sound = r9
            r9 = -1
            r4.audioStreamType = r9
            android.media.AudioAttributes$Builder r9 = k2.m.a.b()
            android.media.AudioAttributes$Builder r9 = k2.m.a.c(r9, r1)
            r5 = 5
            android.media.AudioAttributes$Builder r9 = k2.m.a.d(r9, r5)
            android.media.AudioAttributes r9 = k2.m.a.a(r9)
            r4.audioAttributes = r9
        L6f:
            android.app.PendingIntent r9 = createContentIntent(r6, r8, r0, r2)
            r3.f61791g = r9
            android.app.PendingIntent r6 = createDeleteIntent(r6, r7, r8)
            if (r6 == 0) goto L7f
            android.app.Notification r9 = r3.w
            r9.deleteIntent = r6
        L7f:
            java.lang.String r6 = "gcm.n.color"
            java.lang.String r6 = r8.getString(r6)
            java.lang.Integer r6 = getColor(r7, r6, r10)
            if (r6 == 0) goto L91
            int r6 = r6.intValue()
            r3.f61801r = r6
        L91:
            java.lang.String r6 = "gcm.n.sticky"
            boolean r6 = r8.getBoolean(r6)
            r7 = 1
            r6 = r6 ^ r7
            r9 = 16
            r3.d(r9, r6)
            java.lang.String r6 = "gcm.n.local_only"
            boolean r6 = r8.getBoolean(r6)
            r3.f61799p = r6
            java.lang.String r6 = "gcm.n.ticker"
            java.lang.String r6 = r8.getString(r6)
            if (r6 == 0) goto Lb6
            android.app.Notification r9 = r3.w
            java.lang.CharSequence r6 = p215k2.m.b(r6)
            r9.tickerText = r6
        Lb6:
            java.lang.Integer r6 = r8.getNotificationPriority()
            if (r6 == 0) goto Lc2
            int r6 = r6.intValue()
            r3.f61794j = r6
        Lc2:
            java.lang.Integer r6 = r8.getVisibility()
            if (r6 == 0) goto Lce
            int r6 = r6.intValue()
            r3.f61802s = r6
        Lce:
            java.lang.Integer r6 = r8.getNotificationCount()
            if (r6 == 0) goto Lda
            int r6 = r6.intValue()
            r3.f61793i = r6
        Lda:
            java.lang.String r6 = "gcm.n.event_time"
            java.lang.Long r6 = r8.getLong(r6)
            if (r6 == 0) goto Lec
            r3.f61795k = r7
            long r9 = r6.longValue()
            android.app.Notification r6 = r3.w
            r6.when = r9
        Lec:
            long[] r6 = r8.getVibrateTimings()
            if (r6 == 0) goto Lf6
            android.app.Notification r9 = r3.w
            r9.vibrate = r6
        Lf6:
            int[] r6 = r8.getLightSettings()
            r9 = 0
            if (r6 == 0) goto L11a
            r10 = r6[r9]
            r0 = r6[r7]
            r2 = 2
            r6 = r6[r2]
            android.app.Notification r2 = r3.w
            r2.ledARGB = r10
            r2.ledOnMS = r0
            r2.ledOffMS = r6
            if (r0 == 0) goto L112
            if (r6 == 0) goto L112
            r6 = r7
            goto L113
        L112:
            r6 = r9
        L113:
            int r10 = r2.flags
            r10 = r10 & (-2)
            r6 = r6 | r10
            r2.flags = r6
        L11a:
            int r6 = getConsolidatedDefaults(r8)
            android.app.Notification r10 = r3.w
            r10.defaults = r6
            r6 = r6 & r1
            if (r6 == 0) goto L12a
            int r6 = r10.flags
            r6 = r6 | r7
            r10.flags = r6
        L12a:
            com.google.firebase.messaging.CommonNotificationBuilder$DisplayNotificationInfo r6 = new com.google.firebase.messaging.CommonNotificationBuilder$DisplayNotificationInfo
            java.lang.String r7 = getTag(r8)
            r6.<init>(r3, r7, r9)
            return r6
    }

    public static com.google.firebase.messaging.CommonNotificationBuilder.DisplayNotificationInfo createNotificationInfo(android.content.Context r2, com.google.firebase.messaging.NotificationParams r3) {
            android.content.pm.PackageManager r0 = r2.getPackageManager()
            java.lang.String r1 = r2.getPackageName()
            android.os.Bundle r0 = getManifestMetadata(r0, r1)
            java.lang.String r1 = r3.getNotificationChannelId()
            java.lang.String r1 = getOrCreateChannel(r2, r1, r0)
            com.google.firebase.messaging.CommonNotificationBuilder$DisplayNotificationInfo r2 = createNotificationInfo(r2, r2, r3, r1, r0)
            return r2
    }

    private static android.content.Intent createTargetIntent(java.lang.String r2, com.google.firebase.messaging.NotificationParams r3, android.content.pm.PackageManager r4) {
            java.lang.String r0 = "gcm.n.click_action"
            java.lang.String r0 = r3.getString(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L1a
            android.content.Intent r3 = new android.content.Intent
            r3.<init>(r0)
            r3.setPackage(r2)
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r3.setFlags(r2)
            return r3
        L1a:
            android.net.Uri r3 = r3.getLink()
            if (r3 == 0) goto L2e
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r4.<init>(r0)
            r4.setPackage(r2)
            r4.setData(r3)
            return r4
        L2e:
            android.content.Intent r2 = r4.getLaunchIntentForPackage(r2)
            return r2
    }

    private static int generatePendingIntentRequestCode() {
            java.util.concurrent.atomic.AtomicInteger r0 = com.google.firebase.messaging.CommonNotificationBuilder.requestCodeProvider
            int r0 = r0.incrementAndGet()
            return r0
    }

    private static java.lang.Integer getColor(android.content.Context r1, java.lang.String r2, android.os.Bundle r3) {
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Lf
            int r2 = android.graphics.Color.parseColor(r2)     // Catch: java.lang.IllegalArgumentException -> Lf
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.IllegalArgumentException -> Lf
            return r1
        Lf:
            java.lang.String r2 = "com.google.firebase.messaging.default_notification_color"
            r0 = 0
            int r2 = r3.getInt(r2, r0)
            if (r2 == 0) goto L21
            int r1 = r1.getColor(r2)     // Catch: android.content.res.Resources.NotFoundException -> L21
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: android.content.res.Resources.NotFoundException -> L21
            return r1
        L21:
            r1 = 0
            return r1
    }

    private static int getConsolidatedDefaults(com.google.firebase.messaging.NotificationParams r2) {
            java.lang.String r0 = "gcm.n.default_sound"
            boolean r0 = r2.getBoolean(r0)
            java.lang.String r1 = "gcm.n.default_vibrate_timings"
            boolean r1 = r2.getBoolean(r1)
            if (r1 == 0) goto L10
            r0 = r0 | 2
        L10:
            java.lang.String r1 = "gcm.n.default_light_settings"
            boolean r2 = r2.getBoolean(r1)
            if (r2 == 0) goto L1b
            r2 = r0 | 4
            return r2
        L1b:
            return r0
    }

    private static android.os.Bundle getManifestMetadata(android.content.pm.PackageManager r1, java.lang.String r2) {
            r0 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo(r2, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            if (r1 == 0) goto L11
            android.os.Bundle r1 = r1.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            if (r1 == 0) goto L11
            return r1
        Ld:
            r1 = move-exception
            r1.toString()
        L11:
            android.os.Bundle r1 = android.os.Bundle.EMPTY
            return r1
    }

    @android.annotation.TargetApi(26)
    public static java.lang.String getOrCreateChannel(android.content.Context r4, java.lang.String r5, android.os.Bundle r6) {
            r0 = 0
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            java.lang.String r2 = r4.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            r3 = 0
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            int r1 = r1.targetSdkVersion     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L68
            r2 = 26
            if (r1 >= r2) goto L15
            return r0
        L15:
            java.lang.Class<android.app.NotificationManager> r0 = android.app.NotificationManager.class
            java.lang.Object r0 = r4.getSystemService(r0)
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 != 0) goto L2a
            android.app.NotificationChannel r1 = r0.getNotificationChannel(r5)
            if (r1 == 0) goto L2a
            return r5
        L2a:
            java.lang.String r5 = "com.google.firebase.messaging.default_notification_channel_id"
            java.lang.String r5 = r6.getString(r5)
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 != 0) goto L3d
            android.app.NotificationChannel r6 = r0.getNotificationChannel(r5)
            if (r6 == 0) goto L3d
            return r5
        L3d:
            java.lang.String r5 = "fcm_fallback_notification_channel"
            android.app.NotificationChannel r6 = r0.getNotificationChannel(r5)
            if (r6 != 0) goto L67
            android.content.res.Resources r6 = r4.getResources()
            java.lang.String r1 = "string"
            java.lang.String r2 = r4.getPackageName()
            java.lang.String r3 = "fcm_fallback_notification_channel_label"
            int r6 = r6.getIdentifier(r3, r1, r2)
            if (r6 != 0) goto L5a
            java.lang.String r4 = "Misc"
            goto L5e
        L5a:
            java.lang.String r4 = r4.getString(r6)
        L5e:
            android.app.NotificationChannel r6 = new android.app.NotificationChannel
            r1 = 3
            r6.<init>(r5, r4, r1)
            r0.createNotificationChannel(r6)
        L67:
            return r5
        L68:
            return r0
    }

    private static int getPendingIntentFlags(int r1) {
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            r1 = r1 | r0
            return r1
    }

    private static int getSmallIcon(android.content.pm.PackageManager r2, android.content.res.Resources r3, java.lang.String r4, java.lang.String r5, android.os.Bundle r6) {
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L24
            java.lang.String r0 = "drawable"
            int r0 = r3.getIdentifier(r5, r0, r4)
            if (r0 == 0) goto L15
            boolean r1 = isValidIcon(r3, r0)
            if (r1 == 0) goto L15
            return r0
        L15:
            java.lang.String r0 = "mipmap"
            int r5 = r3.getIdentifier(r5, r0, r4)
            if (r5 == 0) goto L24
            boolean r0 = isValidIcon(r3, r5)
            if (r0 == 0) goto L24
            return r5
        L24:
            java.lang.String r5 = "com.google.firebase.messaging.default_notification_icon"
            r0 = 0
            int r5 = r6.getInt(r5, r0)
            if (r5 == 0) goto L33
            boolean r6 = isValidIcon(r3, r5)
            if (r6 != 0) goto L3e
        L33:
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo(r4, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3a
            int r5 = r2.icon     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3a
            goto L3e
        L3a:
            r2 = move-exception
            r2.toString()
        L3e:
            if (r5 == 0) goto L46
            boolean r2 = isValidIcon(r3, r5)
            if (r2 != 0) goto L49
        L46:
            r5 = 17301651(0x1080093, float:2.4979667E-38)
        L49:
            return r5
    }

    private static android.net.Uri getSound(java.lang.String r1, com.google.firebase.messaging.NotificationParams r2, android.content.res.Resources r3) {
            java.lang.String r2 = r2.getSoundResourceName()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto Lc
            r1 = 0
            return r1
        Lc:
            java.lang.String r0 = "default"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L37
            java.lang.String r0 = "raw"
            int r3 = r3.getIdentifier(r2, r0, r1)
            if (r3 == 0) goto L37
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "android.resource://"
            r3.<init>(r0)
            r3.append(r1)
            java.lang.String r1 = "/raw/"
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            android.net.Uri r1 = android.net.Uri.parse(r1)
            return r1
        L37:
            r1 = 2
            android.net.Uri r1 = android.media.RingtoneManager.getDefaultUri(r1)
            return r1
    }

    private static java.lang.String getTag(com.google.firebase.messaging.NotificationParams r2) {
            java.lang.String r0 = "gcm.n.tag"
            java.lang.String r2 = r2.getString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Ld
            return r2
        Ld:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "FCM-Notification:"
            r2.<init>(r0)
            long r0 = android.os.SystemClock.uptimeMillis()
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    @android.annotation.TargetApi(26)
    private static boolean isValidIcon(android.content.res.Resources r0, int r1) {
            r0 = 1
            return r0
    }

    public static boolean shouldUploadMetrics(com.google.firebase.messaging.NotificationParams r1) {
            java.lang.String r0 = "google.c.a.e"
            boolean r1 = r1.getBoolean(r0)
            return r1
    }
}
