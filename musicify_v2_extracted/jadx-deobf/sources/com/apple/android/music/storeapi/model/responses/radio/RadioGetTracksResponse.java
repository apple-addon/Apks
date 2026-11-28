package com.apple.android.music.storeapi.model.responses.radio;

import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.ByteArrayInputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p326Pb.C4603e;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B7\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J9\u0010\r\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;", "", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "", "", "error", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getContent", "()Ljava/util/Map;", "getError", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class RadioGetTracksResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Map<String, Object> content;
    private final Map<String, Object> error;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u00020\f*\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;", "toRadioGetTracksResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;", "", "getErrorCode", "(Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;)Ljava/lang/Integer;", "", "hasError", "(Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;)Z", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final Integer getErrorCode(RadioGetTracksResponse radioGetTracksResponse) {
            C19981l.m26525g(radioGetTracksResponse, "<this>");
            Map<String, Object> error = radioGetTracksResponse.getError();
            Object obj = error != null ? error.get(GetTracksResponseConstants.RESPONSE_KEY_ERROR_VALUE) : null;
            if (obj instanceof Integer) {
                return (Integer) obj;
            }
            return null;
        }

        public final boolean hasError(RadioGetTracksResponse radioGetTracksResponse) {
            C19981l.m26525g(radioGetTracksResponse, "<this>");
            return radioGetTracksResponse.getError() != null;
        }

        public final RadioGetTracksResponse toRadioGetTracksResponse(C23313f<? extends Response> c23313f) {
            C19981l.m26525g(c23313f, "<this>");
            byte[] bytes = c23313f.f77956b.getBody();
            C19981l.m26525g(bytes, "bytes");
            Map<String, Object> mapM6902c = C4603e.m6902c(new ByteArrayInputStream(bytes));
            Object obj = mapM6902c.get(GetTracksResponseConstants.RESPONSE_KEY_CONTENT);
            Map map = obj instanceof Map ? (Map) obj : null;
            Object obj2 = mapM6902c.get("error");
            RadioGetTracksResponse radioGetTracksResponse = new RadioGetTracksResponse(map, obj2 instanceof Map ? (Map) obj2 : null);
            if (radioGetTracksResponse.getContent() == null) {
                radioGetTracksResponse.getError();
            }
            return radioGetTracksResponse;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RadioGetTracksResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RadioGetTracksResponse copy$default(RadioGetTracksResponse radioGetTracksResponse, Map map, Map map2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = radioGetTracksResponse.content;
        }
        if ((i10 & 2) != 0) {
            map2 = radioGetTracksResponse.error;
        }
        return radioGetTracksResponse.copy(map, map2);
    }

    public final Map<String, Object> component1() {
        return this.content;
    }

    public final Map<String, Object> component2() {
        return this.error;
    }

    public final RadioGetTracksResponse copy(Map<String, ? extends Object> content, Map<String, ? extends Object> error) {
        return new RadioGetTracksResponse(content, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioGetTracksResponse)) {
            return false;
        }
        RadioGetTracksResponse radioGetTracksResponse = (RadioGetTracksResponse) other;
        return C19981l.m26521c(this.content, radioGetTracksResponse.content) && C19981l.m26521c(this.error, radioGetTracksResponse.error);
    }

    public final Map<String, Object> getContent() {
        return this.content;
    }

    public final Map<String, Object> getError() {
        return this.error;
    }

    public int hashCode() {
        Map<String, Object> map = this.content;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Object> map2 = this.error;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "RadioGetTracksResponse(content=" + this.content + ", error=" + this.error + ")";
    }

    public RadioGetTracksResponse(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.content = map;
        this.error = map2;
    }

    public /* synthetic */ RadioGetTracksResponse(Map map, Map map2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : map2);
    }
}
