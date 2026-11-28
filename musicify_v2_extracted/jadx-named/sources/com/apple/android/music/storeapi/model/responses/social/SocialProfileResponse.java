package com.apple.android.music.storeapi.model.responses.social;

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
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B\u007f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0006\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u0015\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0006HÆ\u0003J\u001d\u0010\u0016\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0081\u0001\u0010\u0019\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u00062\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R$\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR*\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR$\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse;", "", "relationship", "", "", "socialData", "", "socialNetworkData", "storePlatformData", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/Object;)V", "getRelationship", "()Ljava/util/Map;", "getSocialData", "()Ljava/util/List;", "getSocialNetworkData", "getStorePlatformData", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SocialProfileResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("relationship")
    private final Map<String, Object> relationship;

    @SerializedName("socialData")
    private final List<Map<String, Object>> socialData;

    @SerializedName("socialNetworkData")
    private final List<Map<String, Object>> socialNetworkData;
    private final Object status;

    @SerializedName("storePlatformData")
    private final Map<String, Object> storePlatformData;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse;", "toSocialProfileResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SocialProfileResponse toSocialProfileResponse(C23313f<? extends Response> c23313f) {
            return (SocialProfileResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), SocialProfileResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public SocialProfileResponse() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SocialProfileResponse copy$default(SocialProfileResponse socialProfileResponse, Map map, List list, List list2, Map map2, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            map = socialProfileResponse.relationship;
        }
        if ((i10 & 2) != 0) {
            list = socialProfileResponse.socialData;
        }
        if ((i10 & 4) != 0) {
            list2 = socialProfileResponse.socialNetworkData;
        }
        if ((i10 & 8) != 0) {
            map2 = socialProfileResponse.storePlatformData;
        }
        if ((i10 & 16) != 0) {
            obj = socialProfileResponse.status;
        }
        Object obj3 = obj;
        List list3 = list2;
        return socialProfileResponse.copy(map, list, list3, map2, obj3);
    }

    public final Map<String, Object> component1() {
        return this.relationship;
    }

    public final List<Map<String, Object>> component2() {
        return this.socialData;
    }

    public final List<Map<String, Object>> component3() {
        return this.socialNetworkData;
    }

    public final Map<String, Object> component4() {
        return this.storePlatformData;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final SocialProfileResponse copy(Map<String, ? extends Object> relationship, List<? extends Map<String, ? extends Object>> socialData, List<? extends Map<String, ? extends Object>> socialNetworkData, Map<String, ? extends Object> storePlatformData, Object status) {
        return new SocialProfileResponse(relationship, socialData, socialNetworkData, storePlatformData, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialProfileResponse)) {
            return false;
        }
        SocialProfileResponse socialProfileResponse = (SocialProfileResponse) other;
        return C19981l.m26521c(this.relationship, socialProfileResponse.relationship) && C19981l.m26521c(this.socialData, socialProfileResponse.socialData) && C19981l.m26521c(this.socialNetworkData, socialProfileResponse.socialNetworkData) && C19981l.m26521c(this.storePlatformData, socialProfileResponse.storePlatformData) && C19981l.m26521c(this.status, socialProfileResponse.status);
    }

    public final Map<String, Object> getRelationship() {
        return this.relationship;
    }

    public final List<Map<String, Object>> getSocialData() {
        return this.socialData;
    }

    public final List<Map<String, Object>> getSocialNetworkData() {
        return this.socialNetworkData;
    }

    public final Object getStatus() {
        return this.status;
    }

    public final Map<String, Object> getStorePlatformData() {
        return this.storePlatformData;
    }

    public int hashCode() {
        Map<String, Object> map = this.relationship;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<Map<String, Object>> list = this.socialData;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Map<String, Object>> list2 = this.socialNetworkData;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, Object> map2 = this.storePlatformData;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Object obj = this.status;
        return iHashCode4 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "SocialProfileResponse(relationship=" + this.relationship + ", socialData=" + this.socialData + ", socialNetworkData=" + this.socialNetworkData + ", storePlatformData=" + this.storePlatformData + ", status=" + this.status + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SocialProfileResponse(Map<String, ? extends Object> map, List<? extends Map<String, ? extends Object>> list, List<? extends Map<String, ? extends Object>> list2, Map<String, ? extends Object> map2, Object obj) {
        this.relationship = map;
        this.socialData = list;
        this.socialNetworkData = list2;
        this.storePlatformData = map2;
        this.status = obj;
    }

    public /* synthetic */ SocialProfileResponse(Map map, List list, List list2, Map map2, Object obj, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : list2, (i10 & 8) != 0 ? null : map2, (i10 & 16) != 0 ? null : obj);
    }
}
