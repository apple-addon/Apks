package com.apple.android.music.storeapi.model.responses.subscription;

import Hd.a;
import Hd.b;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;", "", OfferKt.SUBSCRIPTION_OFFER, "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)V", "getSubscription", "()Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubscriptionDetailResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("subscriptionDetail")
    private final SubscriptionDetail subscription;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;", "toSubscriptionDetailResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final SubscriptionDetailResponse toSubscriptionDetailResponse(f<? extends Response> fVar) {
            return (SubscriptionDetailResponse) b.a(fVar.f76211b, a.b(fVar, "<this>"), SubscriptionDetailResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubscriptionDetailResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SubscriptionDetailResponse copy$default(SubscriptionDetailResponse subscriptionDetailResponse, SubscriptionDetail subscriptionDetail, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            subscriptionDetail = subscriptionDetailResponse.subscription;
        }
        return subscriptionDetailResponse.copy(subscriptionDetail);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SubscriptionDetail getSubscription() {
        return this.subscription;
    }

    public final SubscriptionDetailResponse copy(SubscriptionDetail subscription) {
        return new SubscriptionDetailResponse(subscription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SubscriptionDetailResponse) && l.c(this.subscription, ((SubscriptionDetailResponse) other).subscription);
    }

    public final SubscriptionDetail getSubscription() {
        return this.subscription;
    }

    public int hashCode() {
        SubscriptionDetail subscriptionDetail = this.subscription;
        if (subscriptionDetail == null) {
            return 0;
        }
        return subscriptionDetail.hashCode();
    }

    public String toString() {
        return "SubscriptionDetailResponse(subscription=" + this.subscription + ")";
    }

    public SubscriptionDetailResponse(SubscriptionDetail subscriptionDetail) {
        this.subscription = subscriptionDetail;
    }

    public /* synthetic */ SubscriptionDetailResponse(SubscriptionDetail subscriptionDetail, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : subscriptionDetail);
    }
}
