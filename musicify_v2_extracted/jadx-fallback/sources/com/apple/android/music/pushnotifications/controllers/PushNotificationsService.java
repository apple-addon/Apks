package com.apple.android.music.pushnotifications.controllers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class PushNotificationsService extends com.google.firebase.messaging.FirebaseMessagingService implements p182ia.a.InterfaceC0705a {
    private static final java.lang.String KEY_CONTENT_TYPE_GZIP = "application/gzip";
    private static final java.lang.String KEY_MESSAGE = "message";
    private static final int MAX_VERSION_SUPPORTED = 6;
    public static final java.lang.String NOTIFICATIONS_CHANNEL_SOCIAL = "SOCIAL";
    public static final java.lang.String NOTIFICATIONS_GROUP = "NOTIFICATIONS_GROUP";
    public static final int NOTIFICATIONS_GROUP_ID = 0;
    private static final java.lang.String TAG = "PushNotificationsService";
    private com.apple.android.music.model.notifications.Payload fuseEvictionAlertPayload;
    private com.apple.android.music.model.notifications.PushType pushType;



    /* JADX INFO: renamed from: com.apple.android.music.pushnotifications.controllers.PushNotificationsService$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes = null;
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType = null;
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$Payload$PayloadType = null;
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$PushType = null;

        static {
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes[] r0 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes = r0
                r1 = 1
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r2 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.TAP     // Catch: java.lang.NoSuchFieldError -> L12
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                r0 = 2
                int[] r2 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r3 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.BUTTON     // Catch: java.lang.NoSuchFieldError -> L1d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                r2 = 3
                int[] r3 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r4 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.OTHER     // Catch: java.lang.NoSuchFieldError -> L28
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                com.apple.android.music.model.notifications.Payload$NotificationType[] r3 = com.apple.android.music.model.notifications.Payload.NotificationType.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType = r3
                com.apple.android.music.model.notifications.Payload$NotificationType r4 = com.apple.android.music.model.notifications.Payload.NotificationType.SOCIAL     // Catch: java.lang.NoSuchFieldError -> L39
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L39
                r3[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L39
            L39:
                int[] r3 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType     // Catch: java.lang.NoSuchFieldError -> L43
                com.apple.android.music.model.notifications.Payload$NotificationType r4 = com.apple.android.music.model.notifications.Payload.NotificationType.CONTENT     // Catch: java.lang.NoSuchFieldError -> L43
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r3[r4] = r0     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                int[] r3 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType     // Catch: java.lang.NoSuchFieldError -> L4d
                com.apple.android.music.model.notifications.Payload$NotificationType r4 = com.apple.android.music.model.notifications.Payload.NotificationType.OTHER     // Catch: java.lang.NoSuchFieldError -> L4d
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4d
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L4d
            L4d:
                com.apple.android.music.model.notifications.PushType[] r3 = com.apple.android.music.model.notifications.PushType.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType = r3
                com.apple.android.music.model.notifications.PushType r4 = com.apple.android.music.model.notifications.PushType.LoudNotification     // Catch: java.lang.NoSuchFieldError -> L5e
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5e
                r3[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L5e
            L5e:
                int[] r3 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L68
                com.apple.android.music.model.notifications.PushType r4 = com.apple.android.music.model.notifications.PushType.FuseSlotEvictionAlertCustomMessage     // Catch: java.lang.NoSuchFieldError -> L68
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L68
                r3[r4] = r0     // Catch: java.lang.NoSuchFieldError -> L68
            L68:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L72
                com.apple.android.music.model.notifications.PushType r3 = com.apple.android.music.model.notifications.PushType.FuseSlotEvictionAlert     // Catch: java.lang.NoSuchFieldError -> L72
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L72
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L72
            L72:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L7d
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.SagaUpdate     // Catch: java.lang.NoSuchFieldError -> L7d
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7d
                r3 = 4
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L7d
            L7d:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L88
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.SubscribedPlaylistUpdate     // Catch: java.lang.NoSuchFieldError -> L88
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L88
                r3 = 5
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L88
            L88:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L93
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.FuseStatusUpdate     // Catch: java.lang.NoSuchFieldError -> L93
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L93
                r3 = 6
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L93
            L93:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L9e
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.BookkeeperUpdate     // Catch: java.lang.NoSuchFieldError -> L9e
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L9e
                r3 = 7
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L9e
            L9e:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> Laa
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.ForYouUpdated     // Catch: java.lang.NoSuchFieldError -> Laa
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> Laa
                r3 = 8
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> Laa
            Laa:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> Lb6
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.RadioRecentlyPlayedUpdated     // Catch: java.lang.NoSuchFieldError -> Lb6
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb6
                r3 = 9
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> Lb6
            Lb6:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> Lc2
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.FamilyPermissionRequested     // Catch: java.lang.NoSuchFieldError -> Lc2
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc2
                r3 = 10
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> Lc2
            Lc2:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> Lce
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.FamilyPermissionUpdated     // Catch: java.lang.NoSuchFieldError -> Lce
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lce
                r3 = 11
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> Lce
            Lce:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> Lda
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.FamilyLeaveEvent     // Catch: java.lang.NoSuchFieldError -> Lda
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lda
                r3 = 12
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> Lda
            Lda:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> Le6
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.StoreCreditUpdate     // Catch: java.lang.NoSuchFieldError -> Le6
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> Le6
                r3 = 13
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> Le6
            Le6:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> Lf2
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.GoToStoreUrl     // Catch: java.lang.NoSuchFieldError -> Lf2
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lf2
                r3 = 14
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> Lf2
            Lf2:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> Lfe
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.GoToNonStoreUrl     // Catch: java.lang.NoSuchFieldError -> Lfe
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lfe
                r3 = 15
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> Lfe
            Lfe:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L10a
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.ContentAvailable     // Catch: java.lang.NoSuchFieldError -> L10a
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10a
                r3 = 16
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L10a
            L10a:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L116
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.DelayedGotoCompleteEvent     // Catch: java.lang.NoSuchFieldError -> L116
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L116
                r3 = 17
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L116
            L116:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L122
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.RefreshFusePreferences     // Catch: java.lang.NoSuchFieldError -> L122
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L122
                r3 = 18
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L122
            L122:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L12e
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.OttStatusUpdate     // Catch: java.lang.NoSuchFieldError -> L12e
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12e
                r3 = 19
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L12e
            L12e:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L13a
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.NewInAppSubscriptionPurchase     // Catch: java.lang.NoSuchFieldError -> L13a
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L13a
                r3 = 20
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L13a
            L13a:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L146
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.IgnoreSubPriceIncrease     // Catch: java.lang.NoSuchFieldError -> L146
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L146
                r3 = 21
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L146
            L146:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L152
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.SubscriptionPriceIncrease     // Catch: java.lang.NoSuchFieldError -> L152
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L152
                r3 = 22
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L152
            L152:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L15e
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.WatchListUpdated     // Catch: java.lang.NoSuchFieldError -> L15e
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15e
                r3 = 23
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L15e
            L15e:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L16a
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.RichNotificationWithResponse     // Catch: java.lang.NoSuchFieldError -> L16a
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L16a
                r3 = 24
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L16a
            L16a:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L176
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.InAppLockerUpdated     // Catch: java.lang.NoSuchFieldError -> L176
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L176
                r3 = 25
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L176
            L176:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L182
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.PanamaPIC     // Catch: java.lang.NoSuchFieldError -> L182
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L182
                r3 = 26
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L182
            L182:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L18e
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.FuseCancelSub     // Catch: java.lang.NoSuchFieldError -> L18e
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L18e
                r3 = 27
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L18e
            L18e:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L19a
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.InappMessage     // Catch: java.lang.NoSuchFieldError -> L19a
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19a
                r3 = 28
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L19a
            L19a:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L1a6
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.UpdateExplicitVerificationPreference     // Catch: java.lang.NoSuchFieldError -> L1a6
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1a6
                r3 = 29
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L1a6
            L1a6:
                int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.NoSuchFieldError -> L1b2
                com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.MusicConcertsUpdate     // Catch: java.lang.NoSuchFieldError -> L1b2
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1b2
                r3 = 30
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L1b2
            L1b2:
                com.apple.android.music.model.notifications.Payload$PayloadType[] r0 = com.apple.android.music.model.notifications.Payload.PayloadType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Payload$PayloadType = r0
                com.apple.android.music.model.notifications.Payload$PayloadType r2 = com.apple.android.music.model.notifications.Payload.PayloadType.ProfileStatusChange     // Catch: java.lang.NoSuchFieldError -> L1c3
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1c3
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L1c3
            L1c3:
                return
        }
    }

    public PushNotificationsService() {
            r0 = this;
            r0.<init>()
            return
    }

    private android.net.Uri adjustDeepLink(java.lang.String r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r1 = 0
            return r1
        L4:
            android.net.Uri r1 = android.net.Uri.parse(r2)
            java.lang.String r2 = "ls"
            java.lang.String r0 = r1.getQueryParameter(r2)
            if (r0 == 0) goto L11
            return r1
        L11:
            android.net.Uri$Builder r1 = r1.buildUpon()
            java.lang.String r0 = "true"
            android.net.Uri$Builder r1 = r1.appendQueryParameter(r2, r0)
            android.net.Uri r1 = r1.build()
            return r1
    }

    public static /* synthetic */ void c(com.apple.android.medialibrary.results.j r0) {
            lambda$updateSubscribedPlaylist$2(r0)
            return
    }

    public static /* synthetic */ void d(com.apple.android.medialibrary.results.SVMediaError r0) {
            lambda$onMessageReceived$0(r0)
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.model.notifications.CloudPayload r0) {
            lambda$onMessageReceived$1(r0)
            return
    }

    private java.lang.String getAps(com.apple.android.music.model.notifications.Message r3) {
            r2 = this;
            gk.l r2 = r3.getAps()
            r0 = 0
            if (r2 != 0) goto L8
            return r0
        L8:
            java.lang.String r2 = r2.toString()
            java.lang.String r1 = "application/gzip"
            java.lang.String r3 = r3.getContentType()
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L22
            java.lang.String r0 = com.apple.android.music.pushnotifications.CompressionUtil.decompressGzipBase64(r2)     // Catch: java.lang.Exception -> L1d
            goto L23
        L1d:
            r2 = move-exception
            r2.printStackTrace()
            goto L23
        L22:
            r0 = r2
        L23:
            return r0
    }

    private android.app.PendingIntent getButtonPendingIntent(android.content.Context r9, com.apple.android.music.model.notifications.Button r10, int r11, com.apple.android.music.model.notifications.Payload r12) {
            r8 = this;
            r10.getTitle()
            java.lang.String r0 = r10.getClientActionDeepLink()
            android.net.Uri r0 = r8.adjustDeepLink(r0)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            java.lang.String r3 = "notificationUrl"
            java.lang.String r4 = "notificationText"
            java.lang.String r5 = "notificationTitle"
            java.lang.String r6 = "\"playlistCollaborationRequest\""
            r7 = 0
            if (r1 < r2) goto L89
            java.util.Objects.toString(r0)
            com.apple.android.music.model.notifications.ServerAction r1 = r10.getServerAction()
            if (r1 == 0) goto L2f
            com.apple.android.music.model.notifications.ServerAction r9 = r10.getServerAction()
            java.util.Objects.toString(r9)
            android.app.PendingIntent r8 = r8.getButtonPendingIntentWithBroadcast(r10, r11, r7)
            return r8
        L2f:
            r8 = 201326592(0xc000000, float:9.8607613E-32)
            if (r0 == 0) goto L7d
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "android.intent.action.VIEW"
            r1.<init>(r2, r0)
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r2 = r10.getType()
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r7 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.TAP
            if (r2 != r7) goto L73
            gk.l r2 = r10.getMetrics()
            if (r2 == 0) goto L73
            gk.l r10 = r10.getMetrics()
            java.lang.String r10 = r10.toString()
            boolean r10 = r10.contains(r6)
            if (r10 == 0) goto L73
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>()
            java.lang.String r2 = r12.getTitle()
            r10.putString(r5, r2)
            java.lang.String r12 = r12.getText()
            r10.putString(r4, r12)
            java.lang.String r12 = r0.toString()
            r10.putString(r3, r12)
            r1.putExtras(r10)
        L73:
            r0.toString()
            com.apple.android.music.utils.i r10 = com.apple.android.music.utils.C4153i.f51285a
            android.app.PendingIntent r8 = android.app.PendingIntent.getActivity(r9, r11, r1, r8)
            return r8
        L7d:
            android.content.Intent r10 = new android.content.Intent
            r10.<init>()
            com.apple.android.music.utils.i r12 = com.apple.android.music.utils.C4153i.f51285a
            android.app.PendingIntent r8 = android.app.PendingIntent.getActivity(r9, r11, r10, r8)
            return r8
        L89:
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r9 = r10.getType()
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r1 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.TAP
            if (r9 != r1) goto Lc4
            gk.l r9 = r10.getMetrics()
            if (r9 == 0) goto Lc4
            gk.l r9 = r10.getMetrics()
            java.lang.String r9 = r9.toString()
            boolean r9 = r9.contains(r6)
            if (r9 == 0) goto Lc4
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            java.lang.String r9 = r12.getTitle()
            r7.putString(r5, r9)
            java.lang.String r9 = r12.getText()
            r7.putString(r4, r9)
            if (r0 == 0) goto Lbf
            java.lang.String r9 = r0.toString()
            goto Lc1
        Lbf:
            java.lang.String r9 = ""
        Lc1:
            r7.putString(r3, r9)
        Lc4:
            android.app.PendingIntent r8 = r8.getButtonPendingIntentWithBroadcast(r10, r11, r7)
            return r8
    }

    private android.app.PendingIntent getButtonPendingIntentWithBroadcast(com.apple.android.music.model.notifications.Button r5, int r6, android.os.Bundle r7) {
            r4 = this;
            r5.getTitle()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "button"
            r0.<init>(r1)
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r1 = r5.getType()
            r0.append(r1)
            java.lang.String r1 = r5.getTitle()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.content.Intent r1 = new android.content.Intent
            r2 = 0
            java.lang.Class<com.apple.android.music.pushnotifications.NotificationBroadcastReceiver> r3 = com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.class
            r1.<init>(r0, r2, r4, r3)
            java.lang.String r0 = com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.NOTIFICATIONS_BUTTON
            r1.putExtra(r0, r5)
            java.lang.String r5 = com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.NOTIFICATION_ID
            r1.putExtra(r5, r6)
            if (r7 == 0) goto L33
            r1.putExtras(r7)
        L33:
            com.apple.android.music.utils.i r5 = com.apple.android.music.utils.C4153i.f51285a
            r5 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r4 = android.app.PendingIntent.getBroadcast(r4, r6, r1, r5)
            return r4
    }

    private static /* synthetic */ void lambda$onMessageReceived$0(com.apple.android.medialibrary.results.SVMediaError r0) throws java.lang.Throwable {
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r0.code()
            r0.name()
            return
    }

    private static /* synthetic */ void lambda$onMessageReceived$1(com.apple.android.music.model.notifications.CloudPayload r4) {
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L7
            goto L56
        L7:
            java.lang.String r4 = r4.getRevisionId()
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            long r0 = r0.q0()
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 != 0) goto L26
            boolean r2 = android.text.TextUtils.isDigitsOnly(r4)
            if (r2 == 0) goto L26
            long r2 = java.lang.Long.parseLong(r4)
            goto L28
        L26:
            r2 = 0
        L28:
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 <= 0) goto L56
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto L56
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            G6.g r4 = (G6.g) r4
            boolean r4 = r4.J()
            if (r4 == 0) goto L56
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.MediaLibrary$g r0 = com.apple.android.medialibrary.library.MediaLibrary.g.Push
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r4 = r4.v0(r0)
            I3.d r0 = new I3.d
            r0.<init>()
            Dh.e r1 = F9.o.e()
            r4.j(r0, r1)
        L56:
            return
    }

    private static /* synthetic */ void lambda$updateSubscribedPlaylist$2(com.apple.android.medialibrary.results.j r0) throws java.lang.Throwable {
            return
    }

    private com.apple.android.music.model.notifications.Payload parseNotification(com.apple.android.music.model.notifications.Message r2, boolean r3) {
            r1 = this;
            r0 = 0
            if (r2 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = r1.getAps(r2)
            if (r3 == 0) goto L19
            gk.r r2 = com.apple.android.music.utils.B0.f51059a
            com.apple.android.music.model.notifications.NotificationSerializer r2 = com.apple.android.music.model.notifications.NotificationSerializer.INSTANCE
            com.apple.android.music.model.notifications.SilentPayload r1 = r2.parseSilentPayload(r1)
            if (r1 == 0) goto L21
            com.apple.android.music.model.notifications.Payload r0 = r1.getPayload()
            goto L21
        L19:
            gk.r r2 = com.apple.android.music.utils.B0.f51059a
            com.apple.android.music.model.notifications.NotificationSerializer r2 = com.apple.android.music.model.notifications.NotificationSerializer.INSTANCE
            com.apple.android.music.model.notifications.Payload r0 = r2.parsePayload(r1)
        L21:
            if (r0 == 0) goto L5e
            int r1 = r0.getVersion()
            r2 = 6
            if (r1 <= r2) goto L2b
            goto L5e
        L2b:
            boolean r1 = r0.getIsExplicit()
            if (r1 == 0) goto L38
            boolean r1 = p202ja.L0.d()
            if (r1 != 0) goto L38
            goto L4a
        L38:
            int[] r1 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType
            com.apple.android.music.model.notifications.Payload$NotificationType r2 = r0.getCategory()
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L55
            r2 = 2
            if (r1 == r2) goto L4b
        L4a:
            return r0
        L4b:
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r1 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS
            java.lang.String r1 = r1.getValue()
            p202ja.I0.a(r1)
            return r0
        L55:
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r1 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS
            java.lang.String r1 = r1.getValue()
            p202ja.I0.a(r1)
        L5e:
            return r0
    }

    public static void saveFuseDialogEvent(com.apple.android.music.model.notifications.PushType r2, com.apple.android.music.model.notifications.Payload r3) {
            java.util.Objects.toString(r2)
            java.util.Objects.toString(r3)
            com.apple.android.music.pushnotifications.PendingDialog r0 = new com.apple.android.music.pushnotifications.PendingDialog
            int r1 = r2.getIndex()
            r0.<init>(r1, r3)
            java.lang.String r3 = com.apple.android.music.utils.B0.v(r0)
            int[] r0 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType
            int r1 = r2.ordinal()
            r0 = r0[r1]
            r1 = 2
            if (r0 == r1) goto L3c
            r1 = 3
            if (r0 == r1) goto L3c
            r1 = 26
            if (r0 == r1) goto L2d
            r1 = 27
            if (r0 == r1) goto L3c
            r2.toString()
            return
        L2d:
            ja.a1 r2 = p202ja.a1.f60659a
            r2.getClass()
            ja.E0 r2 = p202ja.a1.j()
            O2.e$a<java.lang.String> r0 = p202ja.a1.f60670m
            r2.h(r0, r3)
            return
        L3c:
            ja.c r2 = p202ja.C5107c.f60731a
            r2.getClass()
            ja.E0 r2 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r0 = p202ja.C5107c.f60709E
            r2.h(r0, r3)
            return
    }

    private p215k2.m setupInboxSummaryBundleNotification() {
            r2 = this;
            k2.m r0 = new k2.m
            java.lang.String r1 = "SOCIAL"
            r0.<init>(r2, r1)
            android.app.Notification r2 = r0.w
            r1 = 2131231562(0x7f08034a, float:1.8079209E38)
            r2.icon = r1
            r2 = 1
            r0.f61798o = r2
            r1 = 16
            r0.d(r1, r2)
            r2 = 2
            r0.f61794j = r2
            java.lang.String r2 = "NOTIFICATIONS_GROUP"
            r0.f61797n = r2
            return r0
    }

    private void updateSubscribedPlaylist(java.util.List<java.lang.String> r7) {
            r6 = this;
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            if (r6 == 0) goto L5d
            com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
            boolean r0 = r6.isReady()
            if (r0 != 0) goto Lf
            goto L5d
        Lf:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L18:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r7.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.trim()
            boolean r2 = android.text.TextUtils.isDigitsOnly(r1)
            if (r2 == 0) goto L18
            com.apple.android.medialibrary.library.MediaLibrary$e r2 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r3 = M6.d.b.ID_TYPE_SAGA_ID
            long r4 = java.lang.Long.parseLong(r1)
            M6.d r1 = new M6.d
            r1.<init>(r2, r3, r4)
            r0.add(r1)
            goto L18
        L3f:
            int r7 = r0.size()
            if (r7 <= 0) goto L5d
            com.apple.android.medialibrary.library.MediaLibrary$g r7 = com.apple.android.medialibrary.library.MediaLibrary.g.SubscribedPlaylistManual
            zh.m r6 = r6.w0(r0, r7)
            J3.m r7 = new J3.m
            r0 = 3
            r7.<init>(r0)
            com.apple.android.music.common.D0 r0 = new com.apple.android.music.common.D0
            r0.<init>()
            com.apple.android.music.common.D0$a r0 = r0.a()
            r6.j(r7, r0)
        L5d:
            return
    }

    @Override // p182ia.a.InterfaceC0705a
    public void onBrowserConnected(J4.C1483x r5) {
            r4 = this;
            android.os.Bundle r0 = r5.g()     // Catch: java.lang.Exception -> L52
            r1 = 0
            if (r0 == 0) goto L10
            java.lang.String r2 = "com.apple.android.music.IS_REMOTE_PLAYBACK"
            boolean r0 = r0.getBoolean(r2, r1)     // Catch: java.lang.Exception -> L52
            if (r0 == 0) goto L10
            r1 = 1
        L10:
            boolean r0 = r5.isPlaying()     // Catch: java.lang.Exception -> L52
            if (r1 != 0) goto L52
            if (r0 == 0) goto L52
            r5.stop()     // Catch: java.lang.Exception -> L52
            int[] r5 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType     // Catch: java.lang.Exception -> L52
            com.apple.android.music.model.notifications.PushType r0 = r4.pushType     // Catch: java.lang.Exception -> L52
            int r0 = r0.ordinal()     // Catch: java.lang.Exception -> L52
            r5 = r5[r0]     // Catch: java.lang.Exception -> L52
            r0 = 2
            if (r5 == r0) goto L37
            r0 = 3
            r1 = 0
            if (r5 == r0) goto L2e
            r5 = r1
            goto L3f
        L2e:
            com.apple.android.music.events.FuseEvictionAlertEvent r5 = new com.apple.android.music.events.FuseEvictionAlertEvent     // Catch: java.lang.Exception -> L52
            r5.<init>()     // Catch: java.lang.Exception -> L52
        L33:
            r3 = r1
            r1 = r5
            r5 = r3
            goto L3f
        L37:
            com.apple.android.music.model.notifications.Payload r1 = r4.fuseEvictionAlertPayload     // Catch: java.lang.Exception -> L52
            com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent r5 = new com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent     // Catch: java.lang.Exception -> L52
            r5.<init>(r1)     // Catch: java.lang.Exception -> L52
            goto L33
        L3f:
            if (r1 == 0) goto L52
            boolean r0 = com.apple.android.music.AMApplicationObserver.f37857h     // Catch: java.lang.Exception -> L52
            if (r0 == 0) goto L4b
            com.apple.android.music.model.notifications.PushType r4 = r4.pushType     // Catch: java.lang.Exception -> L52
            saveFuseDialogEvent(r4, r5)     // Catch: java.lang.Exception -> L52
            return
        L4b:
            lh.b r4 = p248lh.b.b()     // Catch: java.lang.Exception -> L52
            r4.f(r1)     // Catch: java.lang.Exception -> L52
        L52:
            return
    }

    @Override // p182ia.a.InterfaceC0705a
    public /* bridge */ /* synthetic */ void onConnectionFailed() {
            r0 = this;
            return
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService, android.app.Service
    public void onDestroy() {
            r0 = this;
            super.onDestroy()
            r0.toString()
            p182ia.a.f(r0)
            return
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(com.google.firebase.messaging.RemoteMessage r11) {
            r10 = this;
            r0 = 4
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.c()
            boolean r1 = com.apple.android.music.AppleMusicApplication.f()
            if (r1 == 0) goto Le
            goto L366
        Le:
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            boolean r1 = r1.isLoggedIn()
            r11.getFrom()
            if (r1 != 0) goto L21
            goto L366
        L21:
            r11.getFrom()
            ja.t0 r1 = p202ja.C5141t0.f60939a
            ja.E0 r1 = p202ja.C5141t0.a()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r3 = p202ja.C5141t0.f60942d
            java.lang.Object r1 = r1.d(r3, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L3c
            goto L366
        L3c:
            com.google.firebase.messaging.RemoteMessage$Notification r1 = r11.getNotification()
            if (r1 == 0) goto L49
            com.google.firebase.messaging.RemoteMessage$Notification r1 = r11.getNotification()
            r1.getBody()
        L49:
            java.util.Map r1 = r11.getData()
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L5e
            java.lang.Exception r10 = new java.lang.Exception
            java.lang.String r11 = "onMessageReceived() Empty message, returning early"
            r10.<init>(r11)
            p080dc.c.c(r10)
            return
        L5e:
            java.lang.String r2 = "message"
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            java.util.Map r11 = r11.getData()
            java.util.Objects.toString(r11)
            if (r1 != 0) goto L71
            goto L366
        L71:
            gk.r r11 = com.apple.android.music.utils.B0.f51059a
            com.apple.android.music.model.notifications.NotificationSerializer r11 = com.apple.android.music.model.notifications.NotificationSerializer.INSTANCE
            com.apple.android.music.model.notifications.Message r2 = r11.parseMessage(r1)
            java.util.Objects.toString(r2)
            if (r2 != 0) goto L8d
            java.lang.Exception r10 = new java.lang.Exception
            java.lang.String r11 = "onMessageReceived() Failed to parse message from messageString: "
            java.lang.String r11 = r11.concat(r1)
            r10.<init>(r11)
            p080dc.c.c(r10)
            return
        L8d:
            gk.l r3 = r2.getAps()
            com.apple.android.music.model.notifications.PushType r4 = r2.getPushType()
            r5 = 0
            if (r3 == 0) goto L9d
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Exception -> La9
            goto L9e
        L9d:
            r6 = r5
        L9e:
            com.apple.android.music.model.notifications.ApsPayload r11 = r11.parseApsPayload(r6)     // Catch: java.lang.Exception -> La9
            if (r11 == 0) goto Laa
            com.apple.android.music.model.notifications.PushType r4 = r11.getPushType()     // Catch: java.lang.Exception -> La9
            goto Laa
        La9:
            r11 = r5
        Laa:
            java.util.Objects.toString(r4)
            r10.pushType = r4
            int[] r6 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType
            int r4 = r4.ordinal()
            r4 = r6[r4]
            r6 = 0
            r7 = 1
            if (r4 == r7) goto L329
            r8 = 2
            if (r4 == r8) goto L30c
            r9 = 3
            if (r4 == r9) goto L317
            if (r4 == r0) goto L2b2
            switch(r4) {
                case 6: goto L2a3;
                case 7: goto L1f0;
                case 8: goto L1e2;
                case 9: goto L1d4;
                default: goto Lc6;
            }
        Lc6:
            switch(r4) {
                case 26: goto L181;
                case 27: goto L168;
                case 28: goto L130;
                case 29: goto L108;
                case 30: goto Lcb;
                default: goto Lc9;
            }
        Lc9:
            goto L354
        Lcb:
            if (r11 != 0) goto Ld1
            java.lang.String r5 = "MusicConcertsUpdate: apsPayload is null, skipping"
            goto L354
        Ld1:
            java.lang.String r10 = r11.getAps()
            ja.r r11 = p202ja.r.f60901a
            Xj.c r11 = Nj.Y.f13596a
            Xj.b r11 = Xj.b.f26480b
            ja.u r0 = new ja.u
            r0.<init>(r8, r5)
            java.lang.Object r11 = Nj.C1699g.d(r11, r0)
            j8.B r11 = (p200j8.B) r11
            if (r11 == 0) goto L354
            java.lang.String r11 = p200j8.J.f(r11)
            P8.a r0 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r0 = r0.a()
            java.lang.String r0 = r0.a()
            if (r10 == 0) goto L354
            if (r11 == 0) goto L354
            if (r0 == 0) goto L354
            com.apple.android.music.pushnotifications.ConcertPostNotificationEventData r2 = new com.apple.android.music.pushnotifications.ConcertPostNotificationEventData
            r2.<init>(r10, r11, r0)
            com.apple.android.music.pushnotifications.PushNotificationsHandler.postNotification(r2)
            goto L354
        L108:
            com.apple.android.music.model.notifications.AccountFlags r11 = r2.getAccountFlags()
            java.util.Objects.toString(r11)
            java.lang.String r10 = r10.getAps(r2)
            com.apple.android.music.model.notifications.NotificationSerializer r11 = com.apple.android.music.model.notifications.NotificationSerializer.INSTANCE
            com.apple.android.music.model.notifications.AccountFlags r10 = r11.parseAccountFlags(r10)
            if (r10 != 0) goto L11f
            java.lang.String r5 = "UpdateExplicitVerificationPreference: accountFlags is null, skipping"
            goto L354
        L11f:
            lh.b r11 = p248lh.b.b()
            com.apple.android.music.commerce.events.ExplicitTimeStampUpdatedEvent r0 = new com.apple.android.music.commerce.events.ExplicitTimeStampUpdatedEvent
            r10.getVerifiedExpirationDate()
            r0.<init>()
            r11.f(r0)
            goto L354
        L130:
            java.lang.String r10 = r10.getAps(r2)
            com.apple.android.music.model.notifications.InappPayloadAps r10 = com.apple.android.music.utils.B0.o(r10)
            if (r10 != 0) goto L13e
            java.lang.String r5 = "InappMessage: inappPayloadAps is null, skipping"
            goto L354
        L13e:
            com.apple.android.music.model.notifications.InappPayload r10 = r10.getPayload()
            if (r10 != 0) goto L148
            java.lang.String r5 = "InappMessage: null InappMessage payload!"
            goto L354
        L148:
            com.apple.android.music.AppleMusicApplication r11 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r11 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.model.notifications.NotificationsDB r11 = com.apple.android.music.model.notifications.InappNotificationsDB.getInstance(r11)
            r11.handleInappNotification(r10)
            long r10 = r10.getSerialNumber()
            ja.E0 r0 = p202ja.C5141t0.a()
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            O2.e$a<java.lang.Long> r11 = p202ja.C5141t0.f60940b
            r0.h(r11, r10)
            goto L354
        L168:
            boolean r11 = com.apple.android.music.AMApplicationObserver.f37857h
            if (r11 == 0) goto L173
            com.apple.android.music.model.notifications.PushType r10 = r10.pushType
            saveFuseDialogEvent(r10, r5)
            goto L354
        L173:
            lh.b r10 = p248lh.b.b()
            com.apple.android.music.events.FuseCancelSubscriptionEvent r11 = new com.apple.android.music.events.FuseCancelSubscriptionEvent
            r11.<init>()
            r10.f(r11)
            goto L354
        L181:
            if (r3 != 0) goto L187
            java.lang.String r5 = "PanamaPIC: messageAps is null, skipping"
            goto L354
        L187:
            java.lang.String r11 = r3.toString()
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r11, r0)
            gk.r r0 = com.apple.android.music.utils.B0.f51059a
            r0.getClass()
            com.apple.android.music.model.notifications.PUPayload$Companion r2 = com.apple.android.music.model.notifications.PUPayload.Companion
            bk.c r2 = r2.serializer()
            java.lang.Object r11 = r0.b(r2, r11)
            com.apple.android.music.model.notifications.PUPayload r11 = (com.apple.android.music.model.notifications.PUPayload) r11
            if (r11 == 0) goto L1ac
            boolean r0 = r11.shouldInvokePriceChangeFlow()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L1ae
        L1ac:
            java.lang.String r0 = "null"
        L1ae:
            r0.toString()
            if (r11 != 0) goto L1b7
            java.lang.String r5 = "PanamaPIC: priceUpdatePayload is null, skipping"
            goto L354
        L1b7:
            boolean r0 = r11.shouldInvokePriceChangeFlow()
            if (r0 == 0) goto L1c4
            com.apple.android.music.model.notifications.PushType r10 = r10.pushType
            saveFuseDialogEvent(r10, r11)
            goto L354
        L1c4:
            ja.a1 r10 = p202ja.a1.f60659a
            r10.getClass()
            ja.E0 r10 = p202ja.a1.j()
            O2.e$a<java.lang.String> r11 = p202ja.a1.f60670m
            r10.h(r11, r5)
            goto L354
        L1d4:
            lh.b r10 = p248lh.b.b()
            com.apple.android.music.events.RadioRecentlyPlayedUpdateEvent r11 = new com.apple.android.music.events.RadioRecentlyPlayedUpdateEvent
            r11.<init>()
            r10.f(r11)
            goto L354
        L1e2:
            lh.b r10 = p248lh.b.b()
            com.apple.android.music.events.RecentlyPlayedUpdateEvent r11 = new com.apple.android.music.events.RecentlyPlayedUpdateEvent
            r11.<init>()
            r10.f(r11)
            goto L354
        L1f0:
            if (r3 != 0) goto L1f6
            java.lang.String r5 = "BookkeeperUpdate: messageAps is null, skipping"
            goto L354
        L1f6:
            java.lang.String r10 = r3.toString()
            java.lang.String r11 = "version"
            java.lang.String r0 = "domain"
            java.lang.String r2 = "dsid"
            if (r10 == 0) goto L28a
            int r3 = r10.length()
            if (r3 != 0) goto L20a
            goto L28a
        L20a:
            gk.r r3 = com.apple.android.music.utils.B0.f51059a     // Catch: java.lang.Exception -> L28a
            gk.l r10 = r3.e(r10)     // Catch: java.lang.Exception -> L28a
            boolean r3 = r10 instanceof gk.y     // Catch: java.lang.Exception -> L28a
            if (r3 == 0) goto L28a
            java.lang.Class<com.apple.android.music.model.notifications.BookkeeperPayload> r3 = com.apple.android.music.model.notifications.BookkeeperPayload.class
            java.lang.Class[] r4 = new java.lang.Class[r6]     // Catch: java.lang.Exception -> L28a
            java.lang.reflect.Constructor r3 = r3.getDeclaredConstructor(r4)     // Catch: java.lang.Exception -> L28a
            r3.setAccessible(r7)     // Catch: java.lang.Exception -> L28a
            java.lang.Object[] r4 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L28a
            java.lang.Object r3 = r3.newInstance(r4)     // Catch: java.lang.Exception -> L28a
            com.apple.android.music.model.notifications.BookkeeperPayload r3 = (com.apple.android.music.model.notifications.BookkeeperPayload) r3     // Catch: java.lang.Exception -> L28a
            r4 = r10
            gk.y r4 = (gk.y) r4     // Catch: java.lang.Exception -> L28a
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Exception -> L28a
            gk.l r4 = (gk.l) r4     // Catch: java.lang.Exception -> L28a
            if (r4 == 0) goto L248
            gk.B r4 = gk.m.l(r4)     // Catch: java.lang.Exception -> L28a
            boolean r6 = r4 instanceof gk.w     // Catch: java.lang.Exception -> L28a
            if (r6 == 0) goto L23c
            r4 = r5
            goto L240
        L23c:
            java.lang.String r4 = r4.d()     // Catch: java.lang.Exception -> L28a
        L240:
            if (r4 == 0) goto L248
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Exception -> L28a
            com.apple.android.music.utils.B0.u(r3, r2, r4)     // Catch: java.lang.Exception -> L28a
        L248:
            r2 = r10
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L28a
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Exception -> L28a
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L28a
            if (r2 == 0) goto L269
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L28a
            boolean r4 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L28a
            if (r4 == 0) goto L25d
            r2 = r5
            goto L261
        L25d:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L28a
        L261:
            if (r2 == 0) goto L269
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Exception -> L28a
            com.apple.android.music.utils.B0.u(r3, r0, r2)     // Catch: java.lang.Exception -> L28a
        L269:
            gk.y r10 = (gk.y) r10     // Catch: java.lang.Exception -> L28a
            java.lang.Object r10 = r10.get(r11)     // Catch: java.lang.Exception -> L28a
            gk.l r10 = (gk.l) r10     // Catch: java.lang.Exception -> L28a
            if (r10 == 0) goto L28b
            gk.B r10 = gk.m.l(r10)     // Catch: java.lang.Exception -> L28a
            boolean r0 = r10 instanceof gk.w     // Catch: java.lang.Exception -> L28a
            if (r0 == 0) goto L27d
            r10 = r5
            goto L281
        L27d:
            java.lang.String r10 = r10.d()     // Catch: java.lang.Exception -> L28a
        L281:
            if (r10 == 0) goto L28b
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Exception -> L28a
            com.apple.android.music.utils.B0.u(r3, r11, r10)     // Catch: java.lang.Exception -> L28a
            goto L28b
        L28a:
            r3 = r5
        L28b:
            if (r3 == 0) goto L29f
            java.lang.String r10 = r3.getVersion()
            boolean r10 = android.text.TextUtils.isDigitsOnly(r10)
            if (r10 == 0) goto L29f
            U9.d.b()
            r3.getVersion()
            goto L354
        L29f:
            java.lang.String r5 = "BookkeeperUpdate: bookkeeperPayload is null or invalid, ignoring sync"
            goto L354
        L2a3:
            Qb.a r11 = Qb.a.f15781a
            com.apple.android.music.pushnotifications.controllers.PushNotificationsService$2 r0 = new com.apple.android.music.pushnotifications.controllers.PushNotificationsService$2
            r0.<init>(r10)
            r11.getClass()
            Qb.a.c(r7, r7, r0)
            goto L354
        L2b2:
            com.apple.android.medialibrary.library.MediaLibrary r11 = com.apple.android.medialibrary.library.a.d0()
            if (r11 == 0) goto L309
            if (r3 != 0) goto L2bb
            goto L309
        L2bb:
            java.lang.String r11 = r3.toString()
            com.apple.android.music.model.notifications.NotificationSerializer r2 = com.apple.android.music.model.notifications.NotificationSerializer.INSTANCE
            com.apple.android.music.model.notifications.CloudPayload r11 = r2.parseCloudPayload(r11)
            if (r11 != 0) goto L2cb
            java.lang.String r5 = "SagaUpdate: cloudPayload is null!"
            goto L354
        L2cb:
            java.lang.String r2 = r11.getCloudIds()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L2f7
            int r3 = r2.length()
            if (r3 <= r8) goto L2f7
            java.util.ArrayList r11 = new java.util.ArrayList
            int r0 = r2.length()
            int r0 = r0 - r7
            java.lang.String r0 = r2.substring(r7, r0)
            java.lang.String r2 = ","
            java.lang.String[] r0 = r0.split(r2)
            java.util.List r0 = java.util.Arrays.asList(r0)
            r11.<init>(r0)
            r10.updateSubscribedPlaylist(r11)
            goto L354
        L2f7:
            android.os.Handler r10 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r10.<init>(r2)
            R1.a r2 = new R1.a
            r2.<init>(r11, r0)
            r10.post(r2)
            goto L354
        L309:
            java.lang.String r5 = "SagaUpdate: library not ready or messageAps is null, skipping"
            goto L354
        L30c:
            if (r3 == 0) goto L315
            com.apple.android.music.model.notifications.Payload r11 = r10.parseNotification(r2, r7)
            r10.fuseEvictionAlertPayload = r11
            goto L317
        L315:
            java.lang.String r5 = "FuseSlotEvictionAlertCustomMessage: messageAps is null, skipping"
        L317:
            android.os.Handler r11 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r11.<init>(r0)
            com.apple.android.music.pushnotifications.controllers.PushNotificationsService$1 r0 = new com.apple.android.music.pushnotifications.controllers.PushNotificationsService$1
            r0.<init>(r10)
            r11.post(r0)
            goto L354
        L329:
            if (r3 != 0) goto L32e
            java.lang.String r5 = "LoudNotification: messageAps is null, skipping"
            goto L354
        L32e:
            com.apple.android.music.model.notifications.Payload r11 = r10.parseNotification(r2, r6)
            if (r11 != 0) goto L337
            java.lang.String r5 = "LoudNotification: loudPayload is null, skipping"
            goto L354
        L337:
            com.apple.android.music.model.notifications.Payload$PayloadType r0 = r11.getPayloadType()
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L351
            int[] r10 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Payload$PayloadType
            int r11 = r0.ordinal()
            r10 = r10[r11]
            if (r10 == r7) goto L34b
            goto L354
        L34b:
            Xa.h$a r10 = Xa.h.f26124a
            Xa.h.a.c()
            goto L354
        L351:
            r10.showNotification(r11)
        L354:
            if (r5 == 0) goto L366
            java.lang.Exception r10 = new java.lang.Exception
            java.lang.String r11 = "PushNotificationsService::onMessageReceived() "
            java.lang.String r0 = ", message: "
            java.lang.String r11 = J4.C1480w1.d(r11, r5, r0, r1)
            r10.<init>(r11)
            p080dc.c.c(r10)
        L366:
            return
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(java.lang.String r1) {
            r0 = this;
            super.onNewToken(r1)
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.c()
            boolean r0 = com.apple.android.music.AppleMusicApplication.f()
            if (r0 == 0) goto Lf
            goto L1c
        Lf:
            boolean r0 = A.b.g()
            if (r0 == 0) goto L1c
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.pushnotifications.PushNotificationsHandler.sendRegistrationToServer(r0, r1)
        L1c:
            return
    }

    public void showNotification(com.apple.android.music.model.notifications.Payload r12) {
            r11 = this;
            android.content.Context r0 = r11.getBaseContext()
            k2.q r1 = new k2.q
            r1.<init>(r0)
            android.app.NotificationManager r0 = r1.f61816a
            r0.areNotificationsEnabled()
            java.lang.String r0 = r12.getNotAfter()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L2c
            boolean r1 = android.text.TextUtils.isDigitsOnly(r0)
            if (r1 == 0) goto L2c
            long r0 = java.lang.Long.parseLong(r0)
            long r2 = java.lang.System.currentTimeMillis()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L2c
            goto L1f1
        L2c:
            java.lang.String r0 = r12.getTitle()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L42
            java.lang.String r0 = r12.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L42
            goto L1f1
        L42:
            com.apple.android.music.pushnotifications.NotificationChannelType r0 = com.apple.android.music.pushnotifications.NotificationChannelType.ARTIST_AND_SHOWS
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r1 = r0.getNotificationType()
            java.lang.String r1 = r1.getValue()
            com.apple.android.music.model.notifications.Payload$NotificationType r2 = r12.getCategory()
            com.apple.android.music.model.notifications.Payload$NotificationType r3 = com.apple.android.music.model.notifications.Payload.NotificationType.SOCIAL
            if (r2 != r3) goto L5f
            com.apple.android.music.pushnotifications.NotificationChannelType r0 = com.apple.android.music.pushnotifications.NotificationChannelType.FRIENDS
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = r0.getNotificationType()
            java.lang.String r1 = r0.getValue()
            goto L77
        L5f:
            com.apple.android.music.model.notifications.Payload$NotificationType r2 = r12.getCategory()
            com.apple.android.music.model.notifications.Payload$NotificationType r3 = com.apple.android.music.model.notifications.Payload.NotificationType.CONTENT
            if (r2 != r3) goto L70
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r0 = r0.getNotificationType()
            java.lang.String r1 = r0.getValue()
            goto L77
        L70:
            com.apple.android.music.model.notifications.Payload$NotificationType r0 = r12.getCategory()
            java.util.Objects.toString(r0)
        L77:
            com.apple.android.music.model.notifications.Payload$NotificationType r0 = r12.getCategory()
            java.util.Objects.toString(r0)
            r0 = 1
            com.apple.android.music.pushnotifications.PushNotificationsHandler.setNotificationChannel(r1, r0)
            ja.c r2 = p202ja.C5107c.f60731a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ja.j r3 = new ja.j
            r4 = 2
            r5 = 0
            r3.<init>(r4, r5)
            java.lang.Object r2 = Nj.C1699g.d(r2, r3)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            k2.m r3 = new k2.m
            r3.<init>(r11, r1)
            android.app.Notification r1 = r3.w
            java.lang.String r5 = r12.getTitle()
            java.lang.CharSequence r5 = p215k2.m.b(r5)
            r3.f61789e = r5
            r3.f61794j = r4
            java.lang.String r5 = r12.getText()
            java.lang.CharSequence r5 = p215k2.m.b(r5)
            r3.f61790f = r5
            r5 = 2131231562(0x7f08034a, float:1.8079209E38)
            r1.icon = r5
            r5 = 16
            r3.d(r5, r0)
            java.lang.String r5 = "NOTIFICATIONS_GROUP"
            r3.f61797n = r5
            k2.l r5 = new k2.l
            r5.<init>()
            java.lang.String r6 = r12.getText()
            java.lang.CharSequence r6 = p215k2.m.b(r6)
            r5.f61784b = r6
            r3.f(r5)
            android.net.Uri r5 = android.provider.Settings.System.DEFAULT_NOTIFICATION_URI
            r1.sound = r5
            r5 = -1
            r1.audioStreamType = r5
            android.media.AudioAttributes$Builder r5 = k2.m.a.b()
            r6 = 4
            android.media.AudioAttributes$Builder r5 = k2.m.a.c(r5, r6)
            r6 = 5
            android.media.AudioAttributes$Builder r5 = k2.m.a.d(r5, r6)
            android.media.AudioAttributes r5 = k2.m.a.a(r5)
            r1.audioAttributes = r5
            r3.f61802s = r0
            java.util.HashMap r1 = r12.getAdditionalProperties()
            java.util.List r5 = r12.getButtons()
            r6 = 0
            if (r5 == 0) goto L14c
            java.util.List r5 = r12.getButtons()
            java.util.Iterator r5 = r5.iterator()
        L106:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L14c
            java.lang.Object r7 = r5.next()
            com.apple.android.music.model.notifications.Button r7 = (com.apple.android.music.model.notifications.Button) r7
            if (r7 != 0) goto L115
            goto L106
        L115:
            r7.getTitle()
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r8 = r7.getType()
            java.util.Objects.toString(r8)
            r7.getTargetId()
            android.app.PendingIntent r8 = r11.getButtonPendingIntent(r11, r7, r2, r12)
            int[] r9 = com.apple.android.music.pushnotifications.controllers.PushNotificationsService.AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r10 = r7.getType()
            int r10 = r10.ordinal()
            r9 = r9[r10]
            if (r9 == r0) goto L149
            if (r9 == r4) goto L13a
            r10 = 3
            if (r9 == r10) goto L13a
            goto L106
        L13a:
            java.lang.String r7 = r7.getTitle()
            java.util.ArrayList<k2.j> r9 = r3.f61786b
            k2.j r10 = new k2.j
            r10.<init>(r6, r8, r7)
            r9.add(r10)
            goto L106
        L149:
            r3.f61791g = r8
            goto L106
        L14c:
            gk.l r0 = r12.getNotificationMetrics()
            if (r0 == 0) goto L16c
            gk.l r0 = r12.getNotificationMetrics()
            java.lang.String r0 = r0.toString()
            com.apple.android.music.metrics.b r4 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.NotificationsEvent r4 = new com.apple.android.music.figarometrics.events.NotificationsEvent
            com.apple.android.music.figarometrics.events.Event$EventType r5 = com.apple.android.music.figarometrics.events.Event.EventType.notificationRequest
            com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType r7 = com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType.notification
            r4.<init>(r5, r7, r0)
            N8.j r0 = N8.j.c()
            r0.d(r4)
        L16c:
            java.lang.String r0 = "notification"
            java.lang.Object r0 = r11.getSystemService(r0)
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            k2.m r4 = r11.setupInboxSummaryBundleNotification()
            if (r4 == 0) goto L183
            if (r0 == 0) goto L183
            android.app.Notification r4 = r4.a()
            r0.notify(r6, r4)
        L183:
            java.lang.String r4 = r12.getArtworkUrl()
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L195
            java.lang.String r5 = "isq08"
            java.lang.String r6 = "is3"
            java.lang.String r4 = r4.replace(r5, r6)
        L195:
            android.content.Context r5 = r11.getApplicationContext()     // Catch: java.lang.Exception -> L1c3
            com.bumptech.glide.l r5 = com.bumptech.glide.c.d(r5)     // Catch: java.lang.Exception -> L1c3
            com.bumptech.glide.k r5 = r5.p(r4)     // Catch: java.lang.Exception -> L1c3
            ad.f r6 = new ad.f     // Catch: java.lang.Exception -> L1c3
            r6.<init>()     // Catch: java.lang.Exception -> L1c3
            ed.e$b r7 = p103ed.e.f57229b     // Catch: java.lang.Exception -> L1c3
            r5.P(r6, r6, r5, r7)     // Catch: java.lang.Exception -> L1c3
            java.lang.Object r5 = r6.get()     // Catch: java.lang.Exception -> L1c3
            java.io.File r5 = (java.io.File) r5     // Catch: java.lang.Exception -> L1c3
            java.lang.String r5 = r5.getPath()     // Catch: java.lang.Exception -> L1c3
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeFile(r5)     // Catch: java.lang.Exception -> L1c3
            r3.e(r5)     // Catch: java.lang.Exception -> L1c3
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L1e8
            goto L1c7
        L1c3:
            r4 = move-exception
            r4.printStackTrace()
        L1c7:
            com.apple.android.music.model.notifications.Payload$NotificationType r12 = r12.getCategory()
            com.apple.android.music.model.notifications.Payload$NotificationType r4 = com.apple.android.music.model.notifications.Payload.NotificationType.SOCIAL
            if (r12 != r4) goto L1e8
            if (r1 == 0) goto L1e8
            java.lang.String r12 = "followerName"
            java.lang.Object r12 = r1.get(r12)
            java.lang.String r12 = (java.lang.String) r12
            if (r12 == 0) goto L1e8
            android.content.Context r11 = r11.getBaseContext()
            android.graphics.Bitmap r11 = com.apple.android.music.pushnotifications.PushNotificationsHandler.createNotificationMonogram(r11, r12)
            if (r11 == 0) goto L1e8
            r3.e(r11)
        L1e8:
            if (r0 == 0) goto L1f1
            android.app.Notification r11 = r3.a()
            r0.notify(r2, r11)
        L1f1:
            return
    }
}
