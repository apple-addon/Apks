package com.apple.android.music.storeapi.model.responses.subscription;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.AMSException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p174I3.C2212d;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus;", "", AMSException.ErrorStatusCode, "", "subKeyBag", "", "failureType", "customerMessage", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSubKeyBag", "()Ljava/lang/String;", "getFailureType", "getCustomerMessage", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus;", "equals", "", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class FairplaySubscriptionStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "FairplaySubscriptionStatus";
    private final String customerMessage;
    private final String failureType;
    private final Integer statusCode;
    private final String subKeyBag;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus;", "toFairplaySubscriptionStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final FairplaySubscriptionStatus toFairplaySubscriptionStatus(C23313f<? extends Response> c23313f) {
            FairplaySubscriptionStatus fairplaySubscriptionStatus = (FairplaySubscriptionStatus) C1938a.m3232b(c23313f, "<this>").fromJson(c23313f.f77956b.bodyAsString(), FairplaySubscriptionStatus.class);
            C19981l.m26522d(fairplaySubscriptionStatus);
            return fairplaySubscriptionStatus;
        }

        private Companion() {
        }
    }

    public FairplaySubscriptionStatus() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ FairplaySubscriptionStatus copy$default(FairplaySubscriptionStatus fairplaySubscriptionStatus, Integer num, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = fairplaySubscriptionStatus.statusCode;
        }
        if ((i10 & 2) != 0) {
            str = fairplaySubscriptionStatus.subKeyBag;
        }
        if ((i10 & 4) != 0) {
            str2 = fairplaySubscriptionStatus.failureType;
        }
        if ((i10 & 8) != 0) {
            str3 = fairplaySubscriptionStatus.customerMessage;
        }
        return fairplaySubscriptionStatus.copy(num, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubKeyBag() {
        return this.subKeyBag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFailureType() {
        return this.failureType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCustomerMessage() {
        return this.customerMessage;
    }

    public final FairplaySubscriptionStatus copy(Integer statusCode, String subKeyBag, String failureType, String customerMessage) {
        return new FairplaySubscriptionStatus(statusCode, subKeyBag, failureType, customerMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FairplaySubscriptionStatus)) {
            return false;
        }
        FairplaySubscriptionStatus fairplaySubscriptionStatus = (FairplaySubscriptionStatus) other;
        return C19981l.m26521c(this.statusCode, fairplaySubscriptionStatus.statusCode) && C19981l.m26521c(this.subKeyBag, fairplaySubscriptionStatus.subKeyBag) && C19981l.m26521c(this.failureType, fairplaySubscriptionStatus.failureType) && C19981l.m26521c(this.customerMessage, fairplaySubscriptionStatus.customerMessage);
    }

    public final String getCustomerMessage() {
        return this.customerMessage;
    }

    public final String getFailureType() {
        return this.failureType;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getSubKeyBag() {
        return this.subKeyBag;
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.subKeyBag;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.failureType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.customerMessage;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.statusCode;
        String str = this.subKeyBag;
        String str2 = this.failureType;
        String str3 = this.customerMessage;
        StringBuilder sb2 = new StringBuilder("FairplaySubscriptionStatus(statusCode=");
        sb2.append(num);
        sb2.append(", subKeyBag=");
        sb2.append(str);
        sb2.append(", failureType=");
        return C2212d.m3578e(sb2, str2, ", customerMessage=", str3, ")");
    }

    public FairplaySubscriptionStatus(Integer num, String str, String str2, String str3) {
        this.statusCode = num;
        this.subKeyBag = str;
        this.failureType = str2;
        this.customerMessage = str3;
    }

    public /* synthetic */ FairplaySubscriptionStatus(Integer num, String str, String str2, String str3, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
    }
}
