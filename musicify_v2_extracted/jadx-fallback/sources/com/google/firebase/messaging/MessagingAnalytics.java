package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MessagingAnalytics {
    private static final int DEFAULT_PRODUCT_ID = 111881503;
    private static final java.lang.String DELIVERY_METRICS_EXPORT_TO_BIG_QUERY_PREF = "export_to_big_query";
    private static final java.lang.String FCM_PREFERENCES = "com.google.firebase.messaging";
    private static final java.lang.String MANIFEST_DELIVERY_METRICS_EXPORT_TO_BIG_QUERY_ENABLED = "delivery_metrics_exported_to_big_query_enabled";
    private static final java.lang.String REENGAGEMENT_MEDIUM = "notification";
    private static final java.lang.String REENGAGEMENT_SOURCE = "Firebase";

    public MessagingAnalytics() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean deliveryMetricsExportToBigQueryEnabled() {
            java.lang.String r0 = "delivery_metrics_exported_to_big_query_enabled"
            r1 = 0
            p229kg.f.c()     // Catch: java.lang.Throwable -> L45
            kg.f r2 = p229kg.f.c()
            r2.a()
            java.lang.String r3 = "com.google.firebase.messaging"
            android.content.Context r2 = r2.f62893a
            android.content.SharedPreferences r3 = r2.getSharedPreferences(r3, r1)
            java.lang.String r4 = "export_to_big_query"
            boolean r5 = r3.contains(r4)
            if (r5 == 0) goto L22
            boolean r0 = r3.getBoolean(r4, r1)
            return r0
        L22:
            android.content.pm.PackageManager r3 = r2.getPackageManager()
            if (r3 == 0) goto L45
            java.lang.String r2 = r2.getPackageName()
            r4 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r2 = r3.getApplicationInfo(r2, r4)
            if (r2 == 0) goto L45
            android.os.Bundle r3 = r2.metaData
            if (r3 == 0) goto L45
            boolean r3 = r3.containsKey(r0)
            if (r3 == 0) goto L45
            android.os.Bundle r2 = r2.metaData
            boolean r0 = r2.getBoolean(r0, r1)
            return r0
        L45:
            return r1
    }

    public static com.google.firebase.messaging.reporting.MessagingClientEvent eventToProto(com.google.firebase.messaging.reporting.MessagingClientEvent.Event r4, android.content.Intent r5) {
            if (r5 != 0) goto L4
            r4 = 0
            return r4
        L4:
            android.os.Bundle r5 = r5.getExtras()
            if (r5 != 0) goto Lc
            android.os.Bundle r5 = android.os.Bundle.EMPTY
        Lc:
            com.google.firebase.messaging.reporting.MessagingClientEvent$Builder r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.newBuilder()
            int r1 = getTtl(r5)
            com.google.firebase.messaging.reporting.MessagingClientEvent$Builder r0 = r0.setTtl(r1)
            com.google.firebase.messaging.reporting.MessagingClientEvent$Builder r4 = r0.setEvent(r4)
            java.lang.String r0 = getInstanceId(r5)
            com.google.firebase.messaging.reporting.MessagingClientEvent$Builder r4 = r4.setInstanceId(r0)
            java.lang.String r0 = getPackageName()
            com.google.firebase.messaging.reporting.MessagingClientEvent$Builder r4 = r4.setPackageName(r0)
            com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform.ANDROID
            com.google.firebase.messaging.reporting.MessagingClientEvent$Builder r4 = r4.setSdkPlatform(r0)
            com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r0 = getMessageTypeForFirelog(r5)
            com.google.firebase.messaging.reporting.MessagingClientEvent$Builder r4 = r4.setMessageType(r0)
            int r0 = getMessagePriorityForFirelog(r5)
            com.google.firebase.messaging.reporting.MessagingClientEvent$Builder r4 = r4.setPriority(r0)
            java.lang.String r0 = getMessageId(r5)
            if (r0 == 0) goto L4b
            r4.setMessageId(r0)
        L4b:
            java.lang.String r0 = getTopic(r5)
            if (r0 == 0) goto L54
            r4.setTopic(r0)
        L54:
            java.lang.String r0 = getCollapseKey(r5)
            if (r0 == 0) goto L5d
            r4.setCollapseKey(r0)
        L5d:
            java.lang.String r0 = getMessageLabel(r5)
            if (r0 == 0) goto L66
            r4.setAnalyticsLabel(r0)
        L66:
            java.lang.String r0 = getComposerLabel(r5)
            if (r0 == 0) goto L6f
            r4.setComposerLabel(r0)
        L6f:
            long r0 = getProjectNumber(r5)
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 <= 0) goto L7c
            r4.setProjectNumber(r0)
        L7c:
            com.google.firebase.messaging.reporting.MessagingClientEvent r4 = r4.build()
            return r4
    }

    public static java.lang.String getCollapseKey(android.os.Bundle r1) {
            java.lang.String r0 = "collapse_key"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public static java.lang.String getComposerId(android.os.Bundle r1) {
            java.lang.String r0 = "google.c.a.c_id"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public static java.lang.String getComposerLabel(android.os.Bundle r1) {
            java.lang.String r0 = "google.c.a.c_l"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public static java.lang.String getInstanceId(android.os.Bundle r1) {
            java.lang.String r0 = "google.to"
            java.lang.String r1 = r1.getString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Ld
            return r1
        Ld:
            kg.f r1 = p229kg.f.c()     // Catch: java.lang.Throwable -> L26
            java.lang.Object r0 = Qg.f.f15835m     // Catch: java.lang.Throwable -> L26
            java.lang.Class<Qg.g> r0 = Qg.g.class
            java.lang.Object r1 = r1.b(r0)     // Catch: java.lang.Throwable -> L26
            Qg.f r1 = (Qg.f) r1     // Catch: java.lang.Throwable -> L26
            Ve.F r1 = r1.getId()     // Catch: java.lang.Throwable -> L26
            java.lang.Object r1 = Ve.n.a(r1)     // Catch: java.lang.Throwable -> L26
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L26
            return r1
        L26:
            r1 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            throw r0
    }

    public static java.lang.String getMessageChannel(android.os.Bundle r1) {
            java.lang.String r0 = "google.c.a.m_c"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public static java.lang.String getMessageId(android.os.Bundle r1) {
            java.lang.String r0 = "google.message_id"
            java.lang.String r0 = r1.getString(r0)
            if (r0 != 0) goto Lf
            java.lang.String r0 = "message_id"
            java.lang.String r1 = r1.getString(r0)
            return r1
        Lf:
            return r0
    }

    public static java.lang.String getMessageLabel(android.os.Bundle r1) {
            java.lang.String r0 = "google.c.a.m_l"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    private static int getMessagePriority(java.lang.String r1) {
            java.lang.String r0 = "high"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La
            r1 = 1
            return r1
        La:
            java.lang.String r0 = "normal"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L14
            r1 = 2
            return r1
        L14:
            r1 = 0
            return r1
    }

    public static int getMessagePriorityForFirelog(android.os.Bundle r1) {
            int r1 = getPriority(r1)
            r0 = 2
            if (r1 != r0) goto L9
            r1 = 5
            return r1
        L9:
            r0 = 1
            if (r1 != r0) goto Lf
            r1 = 10
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public static java.lang.String getMessageTime(android.os.Bundle r1) {
            java.lang.String r0 = "google.c.a.ts"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public static com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType getMessageTypeForFirelog(android.os.Bundle r0) {
            if (r0 == 0) goto Lb
            boolean r0 = com.google.firebase.messaging.NotificationParams.isNotification(r0)
            if (r0 == 0) goto Lb
            com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.DISPLAY_NOTIFICATION
            return r0
        Lb:
            com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType.DATA_MESSAGE
            return r0
    }

    public static java.lang.String getMessageTypeForScion(android.os.Bundle r0) {
            if (r0 == 0) goto Lb
            boolean r0 = com.google.firebase.messaging.NotificationParams.isNotification(r0)
            if (r0 == 0) goto Lb
            java.lang.String r0 = "display"
            return r0
        Lb:
            java.lang.String r0 = "data"
            return r0
    }

    public static java.lang.String getPackageName() {
            kg.f r0 = p229kg.f.c()
            r0.a()
            android.content.Context r0 = r0.f62893a
            java.lang.String r0 = r0.getPackageName()
            return r0
    }

    public static int getPriority(android.os.Bundle r2) {
            java.lang.String r0 = "google.delivered_priority"
            java.lang.String r0 = r2.getString(r0)
            if (r0 != 0) goto L1e
            java.lang.String r0 = "google.priority_reduced"
            java.lang.String r0 = r2.getString(r0)
            java.lang.String r1 = "1"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L18
            r2 = 2
            return r2
        L18:
            java.lang.String r0 = "google.priority"
            java.lang.String r0 = r2.getString(r0)
        L1e:
            int r2 = getMessagePriority(r0)
            return r2
    }

    public static long getProjectNumber(android.os.Bundle r4) {
            java.lang.String r0 = "google.c.sender.id"
            boolean r1 = r4.containsKey(r0)
            if (r1 == 0) goto L11
            java.lang.String r4 = r4.getString(r0)     // Catch: java.lang.NumberFormatException -> L11
            long r0 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> L11
            return r0
        L11:
            kg.f r4 = p229kg.f.c()
            r4.a()
            kg.g r0 = r4.f62895c
            java.lang.String r1 = r0.f62910e
            if (r1 == 0) goto L23
            long r0 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L23
            return r0
        L23:
            r4.a()
            java.lang.String r4 = r0.f62907b
            java.lang.String r0 = "1:"
            boolean r0 = r4.startsWith(r0)
            r1 = 0
            if (r0 != 0) goto L37
            long r0 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> L51
            return r0
        L37:
            java.lang.String r0 = ":"
            java.lang.String[] r4 = r4.split(r0)
            int r0 = r4.length
            r3 = 2
            if (r0 >= r3) goto L42
            return r1
        L42:
            r0 = 1
            r4 = r4[r0]
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L4c
            return r1
        L4c:
            long r0 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> L51
            return r0
        L51:
            return r1
    }

    public static java.lang.String getTopic(android.os.Bundle r1) {
            java.lang.String r0 = "from"
            java.lang.String r1 = r1.getString(r0)
            if (r1 == 0) goto L11
            java.lang.String r0 = "/topics/"
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto L11
            return r1
        L11:
            r1 = 0
            return r1
    }

    public static int getTtl(android.os.Bundle r1) {
            java.lang.String r0 = "google.ttl"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L11
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            return r1
        L11:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L20
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NumberFormatException -> L1d
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L1d
            return r1
        L1d:
            java.util.Objects.toString(r1)
        L20:
            r1 = 0
            return r1
    }

    public static java.lang.String getUseDeviceTime(android.os.Bundle r2) {
            java.lang.String r0 = "google.c.a.udt"
            boolean r1 = r2.containsKey(r0)
            if (r1 == 0) goto Ld
            java.lang.String r2 = r2.getString(r0)
            return r2
        Ld:
            r2 = 0
            return r2
    }

    private static boolean isDirectBootMessage(android.content.Intent r1) {
            java.lang.String r0 = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT"
            java.lang.String r1 = r1.getAction()
            boolean r1 = r0.equals(r1)
            return r1
    }

    public static void logNotificationDismiss(android.content.Intent r1) {
            java.lang.String r0 = "_nd"
            android.os.Bundle r1 = r1.getExtras()
            logToScion(r0, r1)
            return
    }

    public static void logNotificationForeground(android.content.Intent r1) {
            java.lang.String r0 = "_nf"
            android.os.Bundle r1 = r1.getExtras()
            logToScion(r0, r1)
            return
    }

    public static void logNotificationOpen(android.os.Bundle r1) {
            setUserPropertyIfRequired(r1)
            java.lang.String r0 = "_no"
            logToScion(r0, r1)
            return
    }

    public static void logNotificationReceived(android.content.Intent r2) {
            boolean r0 = shouldUploadScionMetrics(r2)
            if (r0 == 0) goto Lf
            java.lang.String r0 = "_nr"
            android.os.Bundle r1 = r2.getExtras()
            logToScion(r0, r1)
        Lf:
            boolean r0 = shouldUploadFirelogAnalytics(r2)
            if (r0 == 0) goto L1e
            com.google.firebase.messaging.reporting.MessagingClientEvent$Event r0 = com.google.firebase.messaging.reporting.MessagingClientEvent.Event.MESSAGE_DELIVERED
            Ed.i r1 = com.google.firebase.messaging.FirebaseMessaging.getTransportFactory()
            logToFirelog(r0, r2, r1)
        L1e:
            return
    }

    private static void logToFirelog(com.google.firebase.messaging.reporting.MessagingClientEvent.Event r4, android.content.Intent r5, Ed.i r6) {
            if (r6 != 0) goto L3
            goto L4c
        L3:
            com.google.firebase.messaging.reporting.MessagingClientEvent r4 = eventToProto(r4, r5)
            if (r4 != 0) goto La
            goto L4c
        La:
            java.lang.String r0 = "google.product_id"
            r1 = 111881503(0x6ab2d1f, float:6.438935E-35)
            int r5 = r5.getIntExtra(r0, r1)     // Catch: java.lang.RuntimeException -> L4c
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.RuntimeException -> L4c
            Ed.b r0 = new Ed.b     // Catch: java.lang.RuntimeException -> L4c
            r0.<init>(r5)     // Catch: java.lang.RuntimeException -> L4c
            java.lang.String r5 = "FCM_CLIENT_EVENT_LOGGING"
            java.lang.String r1 = "proto"
            Ed.c r2 = new Ed.c     // Catch: java.lang.RuntimeException -> L4c
            r2.<init>(r1)     // Catch: java.lang.RuntimeException -> L4c
            F9.j r1 = new F9.j     // Catch: java.lang.RuntimeException -> L4c
            r3 = 5
            r1.<init>(r3)     // Catch: java.lang.RuntimeException -> L4c
            Hd.x r5 = r6.a(r5, r2, r1)     // Catch: java.lang.RuntimeException -> L4c
            com.google.firebase.messaging.reporting.MessagingClientEventExtension$Builder r6 = com.google.firebase.messaging.reporting.MessagingClientEventExtension.newBuilder()     // Catch: java.lang.RuntimeException -> L4c
            com.google.firebase.messaging.reporting.MessagingClientEventExtension$Builder r4 = r6.setMessagingClientEvent(r4)     // Catch: java.lang.RuntimeException -> L4c
            com.google.firebase.messaging.reporting.MessagingClientEventExtension r4 = r4.build()     // Catch: java.lang.RuntimeException -> L4c
            Ed.a r6 = new Ed.a     // Catch: java.lang.RuntimeException -> L4c
            Ed.e r1 = Ed.e.DEFAULT     // Catch: java.lang.RuntimeException -> L4c
            r2 = 0
            r6.<init>(r2, r4, r1, r0)     // Catch: java.lang.RuntimeException -> L4c
            Hd.w r4 = new Hd.w     // Catch: java.lang.RuntimeException -> L4c
            r0 = 0
            r4.<init>(r0)     // Catch: java.lang.RuntimeException -> L4c
            r5.a(r6, r4)     // Catch: java.lang.RuntimeException -> L4c
        L4c:
            return
    }

    public static void logToScion(java.lang.String r3, android.os.Bundle r4) {
            p229kg.f.c()     // Catch: java.lang.IllegalStateException -> La4
            if (r4 != 0) goto La
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
        La:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = getComposerId(r4)
            if (r1 == 0) goto L1a
            java.lang.String r2 = "_nmid"
            r0.putString(r2, r1)
        L1a:
            java.lang.String r1 = getComposerLabel(r4)
            if (r1 == 0) goto L25
            java.lang.String r2 = "_nmn"
            r0.putString(r2, r1)
        L25:
            java.lang.String r1 = getMessageLabel(r4)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L34
            java.lang.String r2 = "label"
            r0.putString(r2, r1)
        L34:
            java.lang.String r1 = getMessageChannel(r4)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L43
            java.lang.String r2 = "message_channel"
            r0.putString(r2, r1)
        L43:
            java.lang.String r1 = getTopic(r4)
            if (r1 == 0) goto L4e
            java.lang.String r2 = "_nt"
            r0.putString(r2, r1)
        L4e:
            java.lang.String r1 = getMessageTime(r4)
            if (r1 == 0) goto L5d
            java.lang.String r2 = "_nmt"
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L5d
            r0.putInt(r2, r1)     // Catch: java.lang.NumberFormatException -> L5d
        L5d:
            java.lang.String r1 = getUseDeviceTime(r4)
            if (r1 == 0) goto L6c
            java.lang.String r2 = "_ndt"
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L6c
            r0.putInt(r2, r1)     // Catch: java.lang.NumberFormatException -> L6c
        L6c:
            java.lang.String r4 = getMessageTypeForScion(r4)
            java.lang.String r1 = "_nr"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L80
            java.lang.String r1 = "_nf"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L85
        L80:
            java.lang.String r1 = "_nmc"
            r0.putString(r1, r4)
        L85:
            java.lang.String r4 = "FirebaseMessaging"
            r1 = 3
            boolean r4 = android.util.Log.isLoggable(r4, r1)
            if (r4 == 0) goto L91
            r0.toString()
        L91:
            kg.f r4 = p229kg.f.c()
            java.lang.Class<mg.a> r1 = p267mg.a.class
            java.lang.Object r4 = r4.b(r1)
            mg.a r4 = (p267mg.a) r4
            if (r4 == 0) goto La4
            java.lang.String r1 = "fcm"
            r4.a(r1, r3, r0)
        La4:
            return
    }

    public static void setDeliveryMetricsExportToBigQuery(boolean r3) {
            kg.f r0 = p229kg.f.c()
            r0.a()
            java.lang.String r1 = "com.google.firebase.messaging"
            r2 = 0
            android.content.Context r0 = r0.f62893a
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = "export_to_big_query"
            android.content.SharedPreferences$Editor r3 = r0.putBoolean(r1, r3)
            r3.apply()
            return
    }

    private static void setUserPropertyIfRequired(android.os.Bundle r4) {
            if (r4 != 0) goto L3
            goto L4d
        L3:
            java.lang.String r0 = "google.c.a.tc"
            java.lang.String r0 = r4.getString(r0)
            java.lang.String r1 = "1"
            boolean r0 = r1.equals(r0)
            r1 = 3
            java.lang.String r2 = "FirebaseMessaging"
            if (r0 == 0) goto L4e
            kg.f r0 = p229kg.f.c()
            java.lang.Class<mg.a> r3 = p267mg.a.class
            java.lang.Object r0 = r0.b(r3)
            mg.a r0 = (p267mg.a) r0
            android.util.Log.isLoggable(r2, r1)
            if (r0 == 0) goto L4d
            java.lang.String r1 = "google.c.a.c_id"
            java.lang.String r4 = r4.getString(r1)
            r0.c(r4)
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "source"
            java.lang.String r3 = "Firebase"
            r1.putString(r2, r3)
            java.lang.String r2 = "medium"
            java.lang.String r3 = "notification"
            r1.putString(r2, r3)
            java.lang.String r2 = "campaign"
            r1.putString(r2, r4)
            java.lang.String r4 = "_cmp"
            java.lang.String r2 = "fcm"
            r0.a(r2, r4, r1)
        L4d:
            return
        L4e:
            android.util.Log.isLoggable(r2, r1)
            return
    }

    public static boolean shouldUploadFirelogAnalytics(android.content.Intent r0) {
            if (r0 == 0) goto Le
            boolean r0 = isDirectBootMessage(r0)
            if (r0 == 0) goto L9
            goto Le
        L9:
            boolean r0 = deliveryMetricsExportToBigQueryEnabled()
            return r0
        Le:
            r0 = 0
            return r0
    }

    public static boolean shouldUploadScionMetrics(android.content.Intent r1) {
            if (r1 == 0) goto L12
            boolean r0 = isDirectBootMessage(r1)
            if (r0 == 0) goto L9
            goto L12
        L9:
            android.os.Bundle r1 = r1.getExtras()
            boolean r1 = shouldUploadScionMetrics(r1)
            return r1
        L12:
            r1 = 0
            return r1
    }

    public static boolean shouldUploadScionMetrics(android.os.Bundle r1) {
            if (r1 != 0) goto L4
            r1 = 0
            return r1
        L4:
            java.lang.String r0 = "google.c.a.e"
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "1"
            boolean r1 = r0.equals(r1)
            return r1
    }
}
