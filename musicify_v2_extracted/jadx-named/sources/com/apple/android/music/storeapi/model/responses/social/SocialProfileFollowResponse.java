package com.apple.android.music.storeapi.model.responses.social;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cBC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse;", "", "id", "", SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE, "socialProfile", "", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Object;)V", "getId", "()Ljava/lang/String;", "getFollowState", "getSocialProfile", "()Ljava/util/Map;", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SocialProfileFollowResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE)
    private final String followState;

    @SerializedName("id")
    private final String id;

    @SerializedName("socialProfile")
    private final Map<String, Object> socialProfile;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse;", "toSocialProfileFollowResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileFollowResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SocialProfileFollowResponse toSocialProfileFollowResponse(C23313f<? extends Response> c23313f) {
            return (SocialProfileFollowResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), SocialProfileFollowResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public SocialProfileFollowResponse() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SocialProfileFollowResponse copy$default(SocialProfileFollowResponse socialProfileFollowResponse, String str, String str2, Map map, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = socialProfileFollowResponse.id;
        }
        if ((i10 & 2) != 0) {
            str2 = socialProfileFollowResponse.followState;
        }
        if ((i10 & 4) != 0) {
            map = socialProfileFollowResponse.socialProfile;
        }
        if ((i10 & 8) != 0) {
            obj = socialProfileFollowResponse.status;
        }
        return socialProfileFollowResponse.copy(str, str2, map, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFollowState() {
        return this.followState;
    }

    public final Map<String, Object> component3() {
        return this.socialProfile;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final SocialProfileFollowResponse copy(String id2, String followState, Map<String, ? extends Object> socialProfile, Object status) {
        return new SocialProfileFollowResponse(id2, followState, socialProfile, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialProfileFollowResponse)) {
            return false;
        }
        SocialProfileFollowResponse socialProfileFollowResponse = (SocialProfileFollowResponse) other;
        return C19981l.m26521c(this.id, socialProfileFollowResponse.id) && C19981l.m26521c(this.followState, socialProfileFollowResponse.followState) && C19981l.m26521c(this.socialProfile, socialProfileFollowResponse.socialProfile) && C19981l.m26521c(this.status, socialProfileFollowResponse.status);
    }

    public final String getFollowState() {
        return this.followState;
    }

    public final String getId() {
        return this.id;
    }

    public final Map<String, Object> getSocialProfile() {
        return this.socialProfile;
    }

    public final Object getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.followState;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.socialProfile;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Object obj = this.status;
        return iHashCode3 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.followState;
        Map<String, Object> map = this.socialProfile;
        Object obj = this.status;
        StringBuilder sbM226b = C0087m.m226b("SocialProfileFollowResponse(id=", str, ", followState=", str2, ", socialProfile=");
        sbM226b.append(map);
        sbM226b.append(", status=");
        sbM226b.append(obj);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public SocialProfileFollowResponse(String str, String str2, Map<String, ? extends Object> map, Object obj) {
        this.id = str;
        this.followState = str2;
        this.socialProfile = map;
        this.status = obj;
    }

    public /* synthetic */ SocialProfileFollowResponse(String str, String str2, Map map, Object obj, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : map, (i10 & 8) != 0 ? null : obj);
    }
}
