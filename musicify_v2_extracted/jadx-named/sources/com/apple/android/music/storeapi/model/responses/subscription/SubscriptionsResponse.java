package com.apple.android.music.storeapi.model.responses.subscription;

import bi.C10085x;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B#\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;", "", "active", "", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "userInfo", "Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;", "<init>", "(Ljava/util/List;Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;)V", "getActive", "()Ljava/util/List;", "getUserInfo", "()Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SubscriptionsResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<SubscriptionDetail> active;
    private final UserInfo userInfo;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;", "toSubscriptionsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SubscriptionsResponse toSubscriptionsResponse(C23313f<? extends Response> c23313f) {
            return (SubscriptionsResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), SubscriptionsResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubscriptionsResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscriptionsResponse copy$default(SubscriptionsResponse subscriptionsResponse, List list, UserInfo userInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = subscriptionsResponse.active;
        }
        if ((i10 & 2) != 0) {
            userInfo = subscriptionsResponse.userInfo;
        }
        return subscriptionsResponse.copy(list, userInfo);
    }

    public final List<SubscriptionDetail> component1() {
        return this.active;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final SubscriptionsResponse copy(List<SubscriptionDetail> active, UserInfo userInfo) {
        C19981l.m26525g(active, "active");
        return new SubscriptionsResponse(active, userInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionsResponse)) {
            return false;
        }
        SubscriptionsResponse subscriptionsResponse = (SubscriptionsResponse) other;
        return C19981l.m26521c(this.active, subscriptionsResponse.active) && C19981l.m26521c(this.userInfo, subscriptionsResponse.userInfo);
    }

    public final List<SubscriptionDetail> getActive() {
        return this.active;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        int iHashCode = this.active.hashCode() * 31;
        UserInfo userInfo = this.userInfo;
        return iHashCode + (userInfo == null ? 0 : userInfo.hashCode());
    }

    public String toString() {
        return "SubscriptionsResponse(active=" + this.active + ", userInfo=" + this.userInfo + ")";
    }

    public SubscriptionsResponse(List<SubscriptionDetail> active, UserInfo userInfo) {
        C19981l.m26525g(active, "active");
        this.active = active;
        this.userInfo = userInfo;
    }

    public /* synthetic */ SubscriptionsResponse(List list, UserInfo userInfo, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? C10085x.f36819a : list, (i10 & 2) != 0 ? null : userInfo);
    }
}
