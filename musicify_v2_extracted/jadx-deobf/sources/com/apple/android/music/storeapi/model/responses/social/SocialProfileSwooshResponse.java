package com.apple.android.music.storeapi.model.responses.social;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018BC\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0003JE\u0010\u0011\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R$\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSwooshResponse;", "", "pageModule", "", "", "storePlatformData", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/lang/Object;)V", "getPageModule", "()Ljava/util/Map;", "getStorePlatformData", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SocialProfileSwooshResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("pageModule")
    private final Map<String, Object> pageModule;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    @SerializedName("storePlatformData")
    private final Map<String, Object> storePlatformData;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSwooshResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSwooshResponse;", "toSocialProfileSwooshResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSwooshResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SocialProfileSwooshResponse toSocialProfileSwooshResponse(C23313f<? extends Response> c23313f) {
            return (SocialProfileSwooshResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), SocialProfileSwooshResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public SocialProfileSwooshResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SocialProfileSwooshResponse copy$default(SocialProfileSwooshResponse socialProfileSwooshResponse, Map map, Map map2, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            map = socialProfileSwooshResponse.pageModule;
        }
        if ((i10 & 2) != 0) {
            map2 = socialProfileSwooshResponse.storePlatformData;
        }
        if ((i10 & 4) != 0) {
            obj = socialProfileSwooshResponse.status;
        }
        return socialProfileSwooshResponse.copy(map, map2, obj);
    }

    public final Map<String, Object> component1() {
        return this.pageModule;
    }

    public final Map<String, Object> component2() {
        return this.storePlatformData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final SocialProfileSwooshResponse copy(Map<String, ? extends Object> pageModule, Map<String, ? extends Object> storePlatformData, Object status) {
        return new SocialProfileSwooshResponse(pageModule, storePlatformData, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialProfileSwooshResponse)) {
            return false;
        }
        SocialProfileSwooshResponse socialProfileSwooshResponse = (SocialProfileSwooshResponse) other;
        return C19981l.m26521c(this.pageModule, socialProfileSwooshResponse.pageModule) && C19981l.m26521c(this.storePlatformData, socialProfileSwooshResponse.storePlatformData) && C19981l.m26521c(this.status, socialProfileSwooshResponse.status);
    }

    public final Map<String, Object> getPageModule() {
        return this.pageModule;
    }

    public final Object getStatus() {
        return this.status;
    }

    public final Map<String, Object> getStorePlatformData() {
        return this.storePlatformData;
    }

    public int hashCode() {
        Map<String, Object> map = this.pageModule;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Object> map2 = this.storePlatformData;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Object obj = this.status;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "SocialProfileSwooshResponse(pageModule=" + this.pageModule + ", storePlatformData=" + this.storePlatformData + ", status=" + this.status + ")";
    }

    public SocialProfileSwooshResponse(Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Object obj) {
        this.pageModule = map;
        this.storePlatformData = map2;
        this.status = obj;
    }

    public /* synthetic */ SocialProfileSwooshResponse(Map map, Map map2, Object obj, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : map2, (i10 & 4) != 0 ? null : obj);
    }
}
