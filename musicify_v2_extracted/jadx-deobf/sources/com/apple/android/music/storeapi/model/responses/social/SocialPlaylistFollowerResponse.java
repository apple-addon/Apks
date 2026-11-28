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
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB=\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÆ\u0003J?\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistFollowerResponse;", "", "ids", "", "", "storePlatformData", "", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/Object;)V", "getIds", "()Ljava/util/List;", "getStorePlatformData", "()Ljava/util/Map;", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SocialPlaylistFollowerResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("ids")
    private final List<String> ids;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    @SerializedName("storePlatformData")
    private final Map<String, Object> storePlatformData;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistFollowerResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistFollowerResponse;", "toSocialPlaylistFollowerResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistFollowerResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SocialPlaylistFollowerResponse toSocialPlaylistFollowerResponse(C23313f<? extends Response> c23313f) {
            return (SocialPlaylistFollowerResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), SocialPlaylistFollowerResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public SocialPlaylistFollowerResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SocialPlaylistFollowerResponse copy$default(SocialPlaylistFollowerResponse socialPlaylistFollowerResponse, List list, Map map, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            list = socialPlaylistFollowerResponse.ids;
        }
        if ((i10 & 2) != 0) {
            map = socialPlaylistFollowerResponse.storePlatformData;
        }
        if ((i10 & 4) != 0) {
            obj = socialPlaylistFollowerResponse.status;
        }
        return socialPlaylistFollowerResponse.copy(list, map, obj);
    }

    public final List<String> component1() {
        return this.ids;
    }

    public final Map<String, Object> component2() {
        return this.storePlatformData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final SocialPlaylistFollowerResponse copy(List<String> ids, Map<String, ? extends Object> storePlatformData, Object status) {
        return new SocialPlaylistFollowerResponse(ids, storePlatformData, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialPlaylistFollowerResponse)) {
            return false;
        }
        SocialPlaylistFollowerResponse socialPlaylistFollowerResponse = (SocialPlaylistFollowerResponse) other;
        return C19981l.m26521c(this.ids, socialPlaylistFollowerResponse.ids) && C19981l.m26521c(this.storePlatformData, socialPlaylistFollowerResponse.storePlatformData) && C19981l.m26521c(this.status, socialPlaylistFollowerResponse.status);
    }

    public final List<String> getIds() {
        return this.ids;
    }

    public final Object getStatus() {
        return this.status;
    }

    public final Map<String, Object> getStorePlatformData() {
        return this.storePlatformData;
    }

    public int hashCode() {
        List<String> list = this.ids;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, Object> map = this.storePlatformData;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Object obj = this.status;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "SocialPlaylistFollowerResponse(ids=" + this.ids + ", storePlatformData=" + this.storePlatformData + ", status=" + this.status + ")";
    }

    public SocialPlaylistFollowerResponse(List<String> list, Map<String, ? extends Object> map, Object obj) {
        this.ids = list;
        this.storePlatformData = map;
        this.status = obj;
    }

    public /* synthetic */ SocialPlaylistFollowerResponse(List list, Map map, Object obj, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? null : obj);
    }
}
