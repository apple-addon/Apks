package com.apple.android.music.storeapi.model.responses.social;

import bi.C10085x;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB_\u0012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÆ\u0003Ja\u0010\u0016\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R(\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR$\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse;", "", "followRequests", "", "", "", "storePlatformData", "pageData", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Object;)V", "getFollowRequests", "()Ljava/util/List;", "getStorePlatformData", "()Ljava/util/Map;", "getPageData", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SocialProfileFollowRequestsResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("followRequests")
    private final List<Map<String, Object>> followRequests;

    @SerializedName("pageData")
    private final Map<String, Object> pageData;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    @SerializedName("storePlatformData")
    private final Map<String, Object> storePlatformData;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse;", "toSocialProfileFollowRequestsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowRequestsResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SocialProfileFollowRequestsResponse toSocialProfileFollowRequestsResponse(C23313f<? extends Response> c23313f) {
            return (SocialProfileFollowRequestsResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), SocialProfileFollowRequestsResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public SocialProfileFollowRequestsResponse() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SocialProfileFollowRequestsResponse copy$default(SocialProfileFollowRequestsResponse socialProfileFollowRequestsResponse, List list, Map map, Map map2, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            list = socialProfileFollowRequestsResponse.followRequests;
        }
        if ((i10 & 2) != 0) {
            map = socialProfileFollowRequestsResponse.storePlatformData;
        }
        if ((i10 & 4) != 0) {
            map2 = socialProfileFollowRequestsResponse.pageData;
        }
        if ((i10 & 8) != 0) {
            obj = socialProfileFollowRequestsResponse.status;
        }
        return socialProfileFollowRequestsResponse.copy(list, map, map2, obj);
    }

    public final List<Map<String, Object>> component1() {
        return this.followRequests;
    }

    public final Map<String, Object> component2() {
        return this.storePlatformData;
    }

    public final Map<String, Object> component3() {
        return this.pageData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final SocialProfileFollowRequestsResponse copy(List<? extends Map<String, ? extends Object>> followRequests, Map<String, ? extends Object> storePlatformData, Map<String, ? extends Object> pageData, Object status) {
        C19981l.m26525g(followRequests, "followRequests");
        return new SocialProfileFollowRequestsResponse(followRequests, storePlatformData, pageData, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialProfileFollowRequestsResponse)) {
            return false;
        }
        SocialProfileFollowRequestsResponse socialProfileFollowRequestsResponse = (SocialProfileFollowRequestsResponse) other;
        return C19981l.m26521c(this.followRequests, socialProfileFollowRequestsResponse.followRequests) && C19981l.m26521c(this.storePlatformData, socialProfileFollowRequestsResponse.storePlatformData) && C19981l.m26521c(this.pageData, socialProfileFollowRequestsResponse.pageData) && C19981l.m26521c(this.status, socialProfileFollowRequestsResponse.status);
    }

    public final List<Map<String, Object>> getFollowRequests() {
        return this.followRequests;
    }

    public final Map<String, Object> getPageData() {
        return this.pageData;
    }

    public final Object getStatus() {
        return this.status;
    }

    public final Map<String, Object> getStorePlatformData() {
        return this.storePlatformData;
    }

    public int hashCode() {
        int iHashCode = this.followRequests.hashCode() * 31;
        Map<String, Object> map = this.storePlatformData;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.pageData;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Object obj = this.status;
        return iHashCode3 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "SocialProfileFollowRequestsResponse(followRequests=" + this.followRequests + ", storePlatformData=" + this.storePlatformData + ", pageData=" + this.pageData + ", status=" + this.status + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SocialProfileFollowRequestsResponse(List<? extends Map<String, ? extends Object>> followRequests, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Object obj) {
        C19981l.m26525g(followRequests, "followRequests");
        this.followRequests = followRequests;
        this.storePlatformData = map;
        this.pageData = map2;
        this.status = obj;
    }

    public /* synthetic */ SocialProfileFollowRequestsResponse(List list, Map map, Map map2, Object obj, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? C10085x.f36819a : list, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? null : map2, (i10 & 8) != 0 ? null : obj);
    }
}
