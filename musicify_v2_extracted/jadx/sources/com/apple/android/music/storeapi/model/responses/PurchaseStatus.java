package com.apple.android.music.storeapi.model.responses;

import Pb.e;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tHÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bHÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0080\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001d¨\u0006/"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;", "", EmojiClass.COLUMN_EMOJI_STATUS, "", "failureType", "", "errorCode", "customerMessage", "pings", "", "metrics", "", "cancelPurchaseBatch", "", "triggerDownload", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFailureType", "()Ljava/lang/String;", "getErrorCode", "getCustomerMessage", "getPings", "()Ljava/util/List;", "getMetrics", "()Ljava/util/Map;", "getCancelPurchaseBatch", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTriggerDownload", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;", "equals", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PurchaseStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("cancel-purchase-batch")
    private final Boolean cancelPurchaseBatch;
    private final String customerMessage;
    private final Integer errorCode;
    private final String failureType;
    private final Map<String, Object> metrics;
    private final List<Object> pings;
    private final Integer status;

    @SerializedName("trigger-download")
    private final Boolean triggerDownload;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;", "toPurchaseStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final PurchaseStatus toPurchaseStatus(f<? extends Response> fVar) {
            l.g(fVar, "<this>");
            Object objFromJson = new Gson().fromJson(new Gson().toJsonTree(e.d(fVar.f76211b)), (Class<Object>) PurchaseStatus.class);
            l.f(objFromJson, "fromJson(...)");
            return (PurchaseStatus) objFromJson;
        }

        private Companion() {
        }
    }

    public PurchaseStatus(Integer num, String str, Integer num2, String str2, List<? extends Object> list, Map<String, ? extends Object> map, Boolean bool, Boolean bool2) {
        this.status = num;
        this.failureType = str;
        this.errorCode = num2;
        this.customerMessage = str2;
        this.pings = list;
        this.metrics = map;
        this.cancelPurchaseBatch = bool;
        this.triggerDownload = bool2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PurchaseStatus copy$default(PurchaseStatus purchaseStatus, Integer num, String str, Integer num2, String str2, List list, Map map, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = purchaseStatus.status;
        }
        if ((i10 & 2) != 0) {
            str = purchaseStatus.failureType;
        }
        if ((i10 & 4) != 0) {
            num2 = purchaseStatus.errorCode;
        }
        if ((i10 & 8) != 0) {
            str2 = purchaseStatus.customerMessage;
        }
        if ((i10 & 16) != 0) {
            list = purchaseStatus.pings;
        }
        if ((i10 & 32) != 0) {
            map = purchaseStatus.metrics;
        }
        if ((i10 & 64) != 0) {
            bool = purchaseStatus.cancelPurchaseBatch;
        }
        if ((i10 & 128) != 0) {
            bool2 = purchaseStatus.triggerDownload;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        List list2 = list;
        Map map2 = map;
        return purchaseStatus.copy(num, str, num2, str2, list2, map2, bool3, bool4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFailureType() {
        return this.failureType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCustomerMessage() {
        return this.customerMessage;
    }

    public final List<Object> component5() {
        return this.pings;
    }

    public final Map<String, Object> component6() {
        return this.metrics;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getCancelPurchaseBatch() {
        return this.cancelPurchaseBatch;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getTriggerDownload() {
        return this.triggerDownload;
    }

    public final PurchaseStatus copy(Integer status, String failureType, Integer errorCode, String customerMessage, List<? extends Object> pings, Map<String, ? extends Object> metrics, Boolean cancelPurchaseBatch, Boolean triggerDownload) {
        return new PurchaseStatus(status, failureType, errorCode, customerMessage, pings, metrics, cancelPurchaseBatch, triggerDownload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseStatus)) {
            return false;
        }
        PurchaseStatus purchaseStatus = (PurchaseStatus) other;
        return l.c(this.status, purchaseStatus.status) && l.c(this.failureType, purchaseStatus.failureType) && l.c(this.errorCode, purchaseStatus.errorCode) && l.c(this.customerMessage, purchaseStatus.customerMessage) && l.c(this.pings, purchaseStatus.pings) && l.c(this.metrics, purchaseStatus.metrics) && l.c(this.cancelPurchaseBatch, purchaseStatus.cancelPurchaseBatch) && l.c(this.triggerDownload, purchaseStatus.triggerDownload);
    }

    public final Boolean getCancelPurchaseBatch() {
        return this.cancelPurchaseBatch;
    }

    public final String getCustomerMessage() {
        return this.customerMessage;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getFailureType() {
        return this.failureType;
    }

    public final Map<String, Object> getMetrics() {
        return this.metrics;
    }

    public final List<Object> getPings() {
        return this.pings;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Boolean getTriggerDownload() {
        return this.triggerDownload;
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.failureType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.errorCode;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.customerMessage;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Object> list = this.pings;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map = this.metrics;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.cancelPurchaseBatch;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.triggerDownload;
        return iHashCode7 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "PurchaseStatus(status=" + this.status + ", failureType=" + this.failureType + ", errorCode=" + this.errorCode + ", customerMessage=" + this.customerMessage + ", pings=" + this.pings + ", metrics=" + this.metrics + ", cancelPurchaseBatch=" + this.cancelPurchaseBatch + ", triggerDownload=" + this.triggerDownload + ")";
    }
}
