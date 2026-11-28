package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b%\b\u0086\u0081\u0002\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001'B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006("}, d2 = {"Lcom/apple/android/music/model/notifications/PushType;", "", "index", "", "<init>", "(Ljava/lang/String;II)V", "getIndex", "()I", "Unknown", "LoudNotification", "FuseSlotEvictionAlert", "ForYouUpdated", "FuseStatusUpdate", "FamilyPermissionRequested", "FamilyPermissionUpdated", "FamilyLeaveEvent", "StoreCreditUpdate", "GoToStoreUrl", "GoToNonStoreUrl", "ContentAvailable", "DelayedGotoCompleteEvent", "RefreshFusePreferences", "OttStatusUpdate", "NewInAppSubscriptionPurchase", "SubscriptionPriceIncrease", "IgnoreSubPriceIncrease", "WatchListUpdated", "RichNotificationWithResponse", "InAppLockerUpdated", "InappMessage", "UpdateExplicitVerificationPreference", "MusicConcertsUpdate", "SagaUpdate", "SubscribedPlaylistUpdate", "BookkeeperUpdate", "FuseSlotEvictionAlertCustomMessage", "FuseCancelSub", "PanamaPIC", "RadioRecentlyPlayedUpdated", "Companion", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum PushType extends java.lang.Enum<com.apple.android.music.model.notifications.PushType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.model.notifications.PushType[] $VALUES = null;
    public static final com.apple.android.music.model.notifications.PushType BookkeeperUpdate = null;
    public static final com.apple.android.music.model.notifications.PushType.Companion Companion = null;
    public static final com.apple.android.music.model.notifications.PushType ContentAvailable = null;
    public static final com.apple.android.music.model.notifications.PushType DelayedGotoCompleteEvent = null;
    public static final com.apple.android.music.model.notifications.PushType FamilyLeaveEvent = null;
    public static final com.apple.android.music.model.notifications.PushType FamilyPermissionRequested = null;
    public static final com.apple.android.music.model.notifications.PushType FamilyPermissionUpdated = null;
    public static final com.apple.android.music.model.notifications.PushType ForYouUpdated = null;
    public static final com.apple.android.music.model.notifications.PushType FuseCancelSub = null;
    public static final com.apple.android.music.model.notifications.PushType FuseSlotEvictionAlert = null;
    public static final com.apple.android.music.model.notifications.PushType FuseSlotEvictionAlertCustomMessage = null;
    public static final com.apple.android.music.model.notifications.PushType FuseStatusUpdate = null;
    public static final com.apple.android.music.model.notifications.PushType GoToNonStoreUrl = null;
    public static final com.apple.android.music.model.notifications.PushType GoToStoreUrl = null;
    public static final com.apple.android.music.model.notifications.PushType IgnoreSubPriceIncrease = null;
    public static final com.apple.android.music.model.notifications.PushType InAppLockerUpdated = null;
    public static final com.apple.android.music.model.notifications.PushType InappMessage = null;
    public static final com.apple.android.music.model.notifications.PushType LoudNotification = null;
    public static final com.apple.android.music.model.notifications.PushType MusicConcertsUpdate = null;
    public static final com.apple.android.music.model.notifications.PushType NewInAppSubscriptionPurchase = null;
    public static final com.apple.android.music.model.notifications.PushType OttStatusUpdate = null;
    public static final com.apple.android.music.model.notifications.PushType PanamaPIC = null;
    public static final com.apple.android.music.model.notifications.PushType RadioRecentlyPlayedUpdated = null;
    public static final com.apple.android.music.model.notifications.PushType RefreshFusePreferences = null;
    public static final com.apple.android.music.model.notifications.PushType RichNotificationWithResponse = null;
    public static final com.apple.android.music.model.notifications.PushType SagaUpdate = null;
    public static final com.apple.android.music.model.notifications.PushType StoreCreditUpdate = null;
    public static final com.apple.android.music.model.notifications.PushType SubscribedPlaylistUpdate = null;
    public static final com.apple.android.music.model.notifications.PushType SubscriptionPriceIncrease = null;
    public static final com.apple.android.music.model.notifications.PushType Unknown = null;
    public static final com.apple.android.music.model.notifications.PushType UpdateExplicitVerificationPreference = null;
    public static final com.apple.android.music.model.notifications.PushType WatchListUpdated = null;
    private final int index;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/PushType$Companion;", "", "<init>", "()V", "getPushType", "Lcom/apple/android/music/model/notifications/PushType;", "index", "", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.model.notifications.PushType getPushType(int r3) {
                r2 = this;
                hi.a r2 = com.apple.android.music.model.notifications.PushType.getEntries()
                java.util.Iterator r2 = r2.iterator()
            L8:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L1b
                java.lang.Object r0 = r2.next()
                com.apple.android.music.model.notifications.PushType r0 = (com.apple.android.music.model.notifications.PushType) r0
                int r1 = r0.getIndex()
                if (r1 != r3) goto L8
                return r0
            L1b:
                r2 = 0
                return r2
        }
    }

    private static final /* synthetic */ com.apple.android.music.model.notifications.PushType[] $values() {
            com.apple.android.music.model.notifications.PushType r1 = com.apple.android.music.model.notifications.PushType.Unknown
            com.apple.android.music.model.notifications.PushType r2 = com.apple.android.music.model.notifications.PushType.LoudNotification
            com.apple.android.music.model.notifications.PushType r3 = com.apple.android.music.model.notifications.PushType.FuseSlotEvictionAlert
            com.apple.android.music.model.notifications.PushType r4 = com.apple.android.music.model.notifications.PushType.ForYouUpdated
            com.apple.android.music.model.notifications.PushType r5 = com.apple.android.music.model.notifications.PushType.FuseStatusUpdate
            com.apple.android.music.model.notifications.PushType r6 = com.apple.android.music.model.notifications.PushType.FamilyPermissionRequested
            com.apple.android.music.model.notifications.PushType r7 = com.apple.android.music.model.notifications.PushType.FamilyPermissionUpdated
            com.apple.android.music.model.notifications.PushType r8 = com.apple.android.music.model.notifications.PushType.FamilyLeaveEvent
            com.apple.android.music.model.notifications.PushType r9 = com.apple.android.music.model.notifications.PushType.StoreCreditUpdate
            com.apple.android.music.model.notifications.PushType r10 = com.apple.android.music.model.notifications.PushType.GoToStoreUrl
            com.apple.android.music.model.notifications.PushType r11 = com.apple.android.music.model.notifications.PushType.GoToNonStoreUrl
            com.apple.android.music.model.notifications.PushType r12 = com.apple.android.music.model.notifications.PushType.ContentAvailable
            com.apple.android.music.model.notifications.PushType r13 = com.apple.android.music.model.notifications.PushType.DelayedGotoCompleteEvent
            com.apple.android.music.model.notifications.PushType r14 = com.apple.android.music.model.notifications.PushType.RefreshFusePreferences
            com.apple.android.music.model.notifications.PushType r15 = com.apple.android.music.model.notifications.PushType.OttStatusUpdate
            com.apple.android.music.model.notifications.PushType r16 = com.apple.android.music.model.notifications.PushType.NewInAppSubscriptionPurchase
            com.apple.android.music.model.notifications.PushType r17 = com.apple.android.music.model.notifications.PushType.SubscriptionPriceIncrease
            com.apple.android.music.model.notifications.PushType r18 = com.apple.android.music.model.notifications.PushType.IgnoreSubPriceIncrease
            com.apple.android.music.model.notifications.PushType r19 = com.apple.android.music.model.notifications.PushType.WatchListUpdated
            com.apple.android.music.model.notifications.PushType r20 = com.apple.android.music.model.notifications.PushType.RichNotificationWithResponse
            com.apple.android.music.model.notifications.PushType r21 = com.apple.android.music.model.notifications.PushType.InAppLockerUpdated
            com.apple.android.music.model.notifications.PushType r22 = com.apple.android.music.model.notifications.PushType.InappMessage
            com.apple.android.music.model.notifications.PushType r23 = com.apple.android.music.model.notifications.PushType.UpdateExplicitVerificationPreference
            com.apple.android.music.model.notifications.PushType r24 = com.apple.android.music.model.notifications.PushType.MusicConcertsUpdate
            com.apple.android.music.model.notifications.PushType r25 = com.apple.android.music.model.notifications.PushType.SagaUpdate
            com.apple.android.music.model.notifications.PushType r26 = com.apple.android.music.model.notifications.PushType.SubscribedPlaylistUpdate
            com.apple.android.music.model.notifications.PushType r27 = com.apple.android.music.model.notifications.PushType.BookkeeperUpdate
            com.apple.android.music.model.notifications.PushType r28 = com.apple.android.music.model.notifications.PushType.FuseSlotEvictionAlertCustomMessage
            com.apple.android.music.model.notifications.PushType r29 = com.apple.android.music.model.notifications.PushType.FuseCancelSub
            com.apple.android.music.model.notifications.PushType r30 = com.apple.android.music.model.notifications.PushType.PanamaPIC
            com.apple.android.music.model.notifications.PushType r31 = com.apple.android.music.model.notifications.PushType.RadioRecentlyPlayedUpdated
            com.apple.android.music.model.notifications.PushType[] r0 = new com.apple.android.music.model.notifications.PushType[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31}
            return r0
    }

    static {
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "Unknown"
            r2 = 0
            r3 = -1
            r0.<init>(r1, r2, r3)
            com.apple.android.music.model.notifications.PushType.Unknown = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "LoudNotification"
            r3 = 1
            r0.<init>(r1, r3, r2)
            com.apple.android.music.model.notifications.PushType.LoudNotification = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "FuseSlotEvictionAlert"
            r2 = 2
            r4 = 12
            r0.<init>(r1, r2, r4)
            com.apple.android.music.model.notifications.PushType.FuseSlotEvictionAlert = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "ForYouUpdated"
            r2 = 3
            r5 = 20
            r0.<init>(r1, r2, r5)
            com.apple.android.music.model.notifications.PushType.ForYouUpdated = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "FuseStatusUpdate"
            r2 = 4
            r6 = 14
            r0.<init>(r1, r2, r6)
            com.apple.android.music.model.notifications.PushType.FuseStatusUpdate = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "FamilyPermissionRequested"
            r7 = 5
            r8 = 8
            r0.<init>(r1, r7, r8)
            com.apple.android.music.model.notifications.PushType.FamilyPermissionRequested = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "FamilyPermissionUpdated"
            r7 = 6
            r9 = 9
            r0.<init>(r1, r7, r9)
            com.apple.android.music.model.notifications.PushType.FamilyPermissionUpdated = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "FamilyLeaveEvent"
            r10 = 7
            r11 = 10
            r0.<init>(r1, r10, r11)
            com.apple.android.music.model.notifications.PushType.FamilyLeaveEvent = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "StoreCreditUpdate"
            r0.<init>(r1, r8, r7)
            com.apple.android.music.model.notifications.PushType.StoreCreditUpdate = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "GoToStoreUrl"
            r0.<init>(r1, r9, r3)
            com.apple.android.music.model.notifications.PushType.GoToStoreUrl = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "GoToNonStoreUrl"
            r0.<init>(r1, r11, r2)
            com.apple.android.music.model.notifications.PushType.GoToNonStoreUrl = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "ContentAvailable"
            r2 = 11
            r0.<init>(r1, r2, r10)
            com.apple.android.music.model.notifications.PushType.ContentAvailable = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "DelayedGotoCompleteEvent"
            r2 = 13
            r0.<init>(r1, r4, r2)
            com.apple.android.music.model.notifications.PushType.DelayedGotoCompleteEvent = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "RefreshFusePreferences"
            r3 = 15
            r0.<init>(r1, r2, r3)
            com.apple.android.music.model.notifications.PushType.RefreshFusePreferences = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "OttStatusUpdate"
            r2 = 16
            r0.<init>(r1, r6, r2)
            com.apple.android.music.model.notifications.PushType.OttStatusUpdate = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "NewInAppSubscriptionPurchase"
            r4 = 17
            r0.<init>(r1, r3, r4)
            com.apple.android.music.model.notifications.PushType.NewInAppSubscriptionPurchase = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "SubscriptionPriceIncrease"
            r3 = 18
            r0.<init>(r1, r2, r3)
            com.apple.android.music.model.notifications.PushType.SubscriptionPriceIncrease = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "IgnoreSubPriceIncrease"
            r2 = 19
            r0.<init>(r1, r4, r2)
            com.apple.android.music.model.notifications.PushType.IgnoreSubPriceIncrease = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "WatchListUpdated"
            r4 = 21
            r0.<init>(r1, r3, r4)
            com.apple.android.music.model.notifications.PushType.WatchListUpdated = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "RichNotificationWithResponse"
            r3 = 22
            r0.<init>(r1, r2, r3)
            com.apple.android.music.model.notifications.PushType.RichNotificationWithResponse = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "InAppLockerUpdated"
            r2 = 23
            r0.<init>(r1, r5, r2)
            com.apple.android.music.model.notifications.PushType.InAppLockerUpdated = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "InappMessage"
            r5 = 25
            r0.<init>(r1, r4, r5)
            com.apple.android.music.model.notifications.PushType.InappMessage = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "UpdateExplicitVerificationPreference"
            r4 = 26
            r0.<init>(r1, r3, r4)
            com.apple.android.music.model.notifications.PushType.UpdateExplicitVerificationPreference = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "MusicConcertsUpdate"
            r3 = 45
            r0.<init>(r1, r2, r3)
            com.apple.android.music.model.notifications.PushType.MusicConcertsUpdate = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            r1 = 1000(0x3e8, float:1.401E-42)
            java.lang.String r2 = "SagaUpdate"
            r3 = 24
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.notifications.PushType.SagaUpdate = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "SubscribedPlaylistUpdate"
            r2 = 1001(0x3e9, float:1.403E-42)
            r0.<init>(r1, r5, r2)
            com.apple.android.music.model.notifications.PushType.SubscribedPlaylistUpdate = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            java.lang.String r1 = "BookkeeperUpdate"
            r2 = 1002(0x3ea, float:1.404E-42)
            r0.<init>(r1, r4, r2)
            com.apple.android.music.model.notifications.PushType.BookkeeperUpdate = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            r1 = 1003(0x3eb, float:1.406E-42)
            java.lang.String r2 = "FuseSlotEvictionAlertCustomMessage"
            r3 = 27
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.notifications.PushType.FuseSlotEvictionAlertCustomMessage = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            r1 = 1004(0x3ec, float:1.407E-42)
            java.lang.String r2 = "FuseCancelSub"
            r3 = 28
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.notifications.PushType.FuseCancelSub = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            r1 = 1005(0x3ed, float:1.408E-42)
            java.lang.String r2 = "PanamaPIC"
            r3 = 29
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.notifications.PushType.PanamaPIC = r0
            com.apple.android.music.model.notifications.PushType r0 = new com.apple.android.music.model.notifications.PushType
            r1 = 2000(0x7d0, float:2.803E-42)
            java.lang.String r2 = "RadioRecentlyPlayedUpdated"
            r3 = 30
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.notifications.PushType.RadioRecentlyPlayedUpdated = r0
            com.apple.android.music.model.notifications.PushType[] r0 = $values()
            com.apple.android.music.model.notifications.PushType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.model.notifications.PushType.$ENTRIES = r0
            com.apple.android.music.model.notifications.PushType$Companion r0 = new com.apple.android.music.model.notifications.PushType$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.notifications.PushType.Companion = r0
            return
    }

    private PushType(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.index = r3
            return
    }

    public static p169hi.a<com.apple.android.music.model.notifications.PushType> getEntries() {
            hi.a r0 = com.apple.android.music.model.notifications.PushType.$ENTRIES
            return r0
    }

    public static final com.apple.android.music.model.notifications.PushType getPushType(int r1) {
            com.apple.android.music.model.notifications.PushType$Companion r0 = com.apple.android.music.model.notifications.PushType.Companion
            com.apple.android.music.model.notifications.PushType r1 = r0.getPushType(r1)
            return r1
    }

    public static com.apple.android.music.model.notifications.PushType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.model.notifications.PushType> r0 = com.apple.android.music.model.notifications.PushType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.model.notifications.PushType r1 = (com.apple.android.music.model.notifications.PushType) r1
            return r1
    }

    public static com.apple.android.music.model.notifications.PushType[] values() {
            com.apple.android.music.model.notifications.PushType[] r0 = com.apple.android.music.model.notifications.PushType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.model.notifications.PushType[] r0 = (com.apple.android.music.model.notifications.PushType[]) r0
            return r0
    }

    public final int getIndex() {
            r0 = this;
            int r0 = r0.index
            return r0
    }
}
