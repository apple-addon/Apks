package com.apple.android.music.storeapi.model.responses.radio;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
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
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B7\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J9\u0010\r\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R$\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioGroupingResponse;", "", "pageData", "", "", "storePlatformData", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getPageData", "()Ljava/util/Map;", "getStorePlatformData", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class RadioGroupingResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("pageData")
    private final Map<String, Object> pageData;

    @SerializedName("storePlatformData")
    private final Map<String, Object> storePlatformData;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t*\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u0007\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioGroupingResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/radio/RadioGroupingResponse;", "toRadioGroupingResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/radio/RadioGroupingResponse;", "T", "Ljava/lang/Class;", "clazz", "(Ltb/f;Ljava/lang/Class;)Ljava/lang/Object;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final RadioGroupingResponse toRadioGroupingResponse(C23313f<? extends Response> c23313f) {
            return (RadioGroupingResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), RadioGroupingResponse.class, "fromJson(...)");
        }

        private Companion() {
        }

        public final <T> T toRadioGroupingResponse(C23313f<? extends Response> c23313f, Class<T> clazz) {
            C19981l.m26525g(c23313f, "<this>");
            C19981l.m26525g(clazz, "clazz");
            return (T) new Gson().fromJson(c23313f.f77956b.bodyAsString(), (Class) clazz);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RadioGroupingResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RadioGroupingResponse copy$default(RadioGroupingResponse radioGroupingResponse, Map map, Map map2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = radioGroupingResponse.pageData;
        }
        if ((i10 & 2) != 0) {
            map2 = radioGroupingResponse.storePlatformData;
        }
        return radioGroupingResponse.copy(map, map2);
    }

    public final Map<String, Object> component1() {
        return this.pageData;
    }

    public final Map<String, Object> component2() {
        return this.storePlatformData;
    }

    public final RadioGroupingResponse copy(Map<String, ? extends Object> pageData, Map<String, ? extends Object> storePlatformData) {
        return new RadioGroupingResponse(pageData, storePlatformData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioGroupingResponse)) {
            return false;
        }
        RadioGroupingResponse radioGroupingResponse = (RadioGroupingResponse) other;
        return C19981l.m26521c(this.pageData, radioGroupingResponse.pageData) && C19981l.m26521c(this.storePlatformData, radioGroupingResponse.storePlatformData);
    }

    public final Map<String, Object> getPageData() {
        return this.pageData;
    }

    public final Map<String, Object> getStorePlatformData() {
        return this.storePlatformData;
    }

    public int hashCode() {
        Map<String, Object> map = this.pageData;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Object> map2 = this.storePlatformData;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "RadioGroupingResponse(pageData=" + this.pageData + ", storePlatformData=" + this.storePlatformData + ")";
    }

    public RadioGroupingResponse(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.pageData = map;
        this.storePlatformData = map2;
    }

    public /* synthetic */ RadioGroupingResponse(Map map, Map map2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : map2);
    }
}
