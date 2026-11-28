package com.apple.android.music.storeapi.model.responses.radio;

import bi.C10085x;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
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
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B/\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006HÆ\u0003J1\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioRecentlyPlayedResponse;", "", "contentIds", "", "", "storePlatformData", "", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "getContentIds", "()Ljava/util/List;", "getStorePlatformData", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class RadioRecentlyPlayedResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("contentIds")
    private final List<String> contentIds;

    @SerializedName("storePlatformData")
    private final Map<String, Object> storePlatformData;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t*\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u0007\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioRecentlyPlayedResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/radio/RadioRecentlyPlayedResponse;", "toRadioRecentlyPlayedResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/radio/RadioRecentlyPlayedResponse;", "T", "Ljava/lang/Class;", "clazz", "(Ltb/f;Ljava/lang/Class;)Ljava/lang/Object;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final RadioRecentlyPlayedResponse toRadioRecentlyPlayedResponse(C23313f<? extends Response> c23313f) {
            return (RadioRecentlyPlayedResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), RadioRecentlyPlayedResponse.class, "fromJson(...)");
        }

        private Companion() {
        }

        public final <T> T toRadioRecentlyPlayedResponse(C23313f<? extends Response> c23313f, Class<T> clazz) {
            C19981l.m26525g(c23313f, "<this>");
            C19981l.m26525g(clazz, "clazz");
            return (T) new Gson().fromJson(c23313f.f77956b.bodyAsString(), (Class) clazz);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RadioRecentlyPlayedResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RadioRecentlyPlayedResponse copy$default(RadioRecentlyPlayedResponse radioRecentlyPlayedResponse, List list, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = radioRecentlyPlayedResponse.contentIds;
        }
        if ((i10 & 2) != 0) {
            map = radioRecentlyPlayedResponse.storePlatformData;
        }
        return radioRecentlyPlayedResponse.copy(list, map);
    }

    public final List<String> component1() {
        return this.contentIds;
    }

    public final Map<String, Object> component2() {
        return this.storePlatformData;
    }

    public final RadioRecentlyPlayedResponse copy(List<String> contentIds, Map<String, ? extends Object> storePlatformData) {
        C19981l.m26525g(contentIds, "contentIds");
        return new RadioRecentlyPlayedResponse(contentIds, storePlatformData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioRecentlyPlayedResponse)) {
            return false;
        }
        RadioRecentlyPlayedResponse radioRecentlyPlayedResponse = (RadioRecentlyPlayedResponse) other;
        return C19981l.m26521c(this.contentIds, radioRecentlyPlayedResponse.contentIds) && C19981l.m26521c(this.storePlatformData, radioRecentlyPlayedResponse.storePlatformData);
    }

    public final List<String> getContentIds() {
        return this.contentIds;
    }

    public final Map<String, Object> getStorePlatformData() {
        return this.storePlatformData;
    }

    public int hashCode() {
        int iHashCode = this.contentIds.hashCode() * 31;
        Map<String, Object> map = this.storePlatformData;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return "RadioRecentlyPlayedResponse(contentIds=" + this.contentIds + ", storePlatformData=" + this.storePlatformData + ")";
    }

    public RadioRecentlyPlayedResponse(List<String> contentIds, Map<String, ? extends Object> map) {
        C19981l.m26525g(contentIds, "contentIds");
        this.contentIds = contentIds;
        this.storePlatformData = map;
    }

    public /* synthetic */ RadioRecentlyPlayedResponse(List list, Map map, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? C10085x.f36819a : list, (i10 & 2) != 0 ? null : map);
    }
}
