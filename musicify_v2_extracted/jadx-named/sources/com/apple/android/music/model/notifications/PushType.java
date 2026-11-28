package com.apple.android.music.model.notifications;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b%\b\u0086\u0081\u0002\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001'B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006("}, m26487d2 = {"Lcom/apple/android/music/model/notifications/PushType;", "", "index", "", "<init>", "(Ljava/lang/String;II)V", "getIndex", "()I", "Unknown", "LoudNotification", "FuseSlotEvictionAlert", "ForYouUpdated", "FuseStatusUpdate", "FamilyPermissionRequested", "FamilyPermissionUpdated", "FamilyLeaveEvent", "StoreCreditUpdate", "GoToStoreUrl", "GoToNonStoreUrl", "ContentAvailable", "DelayedGotoCompleteEvent", "RefreshFusePreferences", "OttStatusUpdate", "NewInAppSubscriptionPurchase", "SubscriptionPriceIncrease", "IgnoreSubPriceIncrease", "WatchListUpdated", "RichNotificationWithResponse", "InAppLockerUpdated", "InappMessage", "UpdateExplicitVerificationPreference", "MusicConcertsUpdate", "SagaUpdate", "SubscribedPlaylistUpdate", "BookkeeperUpdate", "FuseSlotEvictionAlertCustomMessage", "FuseCancelSub", "PanamaPIC", "RadioRecentlyPlayedUpdated", "Companion", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum PushType {
    Unknown(-1),
    LoudNotification(0),
    FuseSlotEvictionAlert(12),
    ForYouUpdated(20),
    FuseStatusUpdate(14),
    FamilyPermissionRequested(8),
    FamilyPermissionUpdated(9),
    FamilyLeaveEvent(10),
    StoreCreditUpdate(6),
    GoToStoreUrl(1),
    GoToNonStoreUrl(4),
    ContentAvailable(7),
    DelayedGotoCompleteEvent(13),
    RefreshFusePreferences(15),
    OttStatusUpdate(16),
    NewInAppSubscriptionPurchase(17),
    SubscriptionPriceIncrease(18),
    IgnoreSubPriceIncrease(19),
    WatchListUpdated(21),
    RichNotificationWithResponse(22),
    InAppLockerUpdated(23),
    InappMessage(25),
    UpdateExplicitVerificationPreference(26),
    MusicConcertsUpdate(45),
    SagaUpdate(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE),
    SubscribedPlaylistUpdate(1001),
    BookkeeperUpdate(1002),
    FuseSlotEvictionAlertCustomMessage(1003),
    FuseCancelSub(1004),
    PanamaPIC(1005),
    RadioRecentlyPlayedUpdated(2000);

    private final int index;
    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/PushType$Companion;", "", "<init>", "()V", "getPushType", "Lcom/apple/android/music/model/notifications/PushType;", "index", "", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final PushType getPushType(int index) {
            for (PushType pushType : PushType.getEntries()) {
                if (pushType.getIndex() == index) {
                    return pushType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    PushType(int i10) {
        this.index = i10;
    }

    public static InterfaceC18961a<PushType> getEntries() {
        return $ENTRIES;
    }

    public static final PushType getPushType(int i10) {
        return INSTANCE.getPushType(i10);
    }

    public final int getIndex() {
        return this.index;
    }
}
