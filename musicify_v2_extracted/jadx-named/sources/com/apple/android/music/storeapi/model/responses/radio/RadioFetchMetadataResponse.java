package com.apple.android.music.storeapi.model.responses.radio;

import bi.C10083v;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import java.io.ByteArrayInputStream;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p326Pb.C4603e;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;", "", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "Lcom/apple/android/music/storeapi/model/responses/radio/RadioMetadataContent;", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/radio/RadioMetadataContent;)V", "getContent", "()Lcom/apple/android/music/storeapi/model/responses/radio/RadioMetadataContent;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class RadioFetchMetadataResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final RadioMetadataContent content;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t*\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;", "toRadioFetchMetadataResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;", "", "", "getFirstTrackMetadata", "(Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;)Ljava/util/Map;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final Map<String, Object> getFirstTrackMetadata(RadioFetchMetadataResponse radioFetchMetadataResponse) {
            Map<String, Map<String, Object>> results;
            Collection<Map<String, Object>> collectionValues;
            C19981l.m26525g(radioFetchMetadataResponse, "<this>");
            RadioMetadataContent content = radioFetchMetadataResponse.getContent();
            if (content == null || (results = content.getResults()) == null || (collectionValues = results.values()) == null) {
                return null;
            }
            return (Map) C10083v.m14447c0(collectionValues);
        }

        public final RadioFetchMetadataResponse toRadioFetchMetadataResponse(C23313f<? extends Response> c23313f) {
            C19981l.m26525g(c23313f, "<this>");
            byte[] bytes = c23313f.f77956b.getBody();
            C19981l.m26525g(bytes, "bytes");
            Object objFromJson = new Gson().fromJson(new Gson().toJsonTree(C4603e.m6902c(new ByteArrayInputStream(bytes))), (Class<Object>) RadioFetchMetadataResponse.class);
            C19981l.m26524f(objFromJson, "fromJson(...)");
            return (RadioFetchMetadataResponse) objFromJson;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RadioFetchMetadataResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RadioFetchMetadataResponse copy$default(RadioFetchMetadataResponse radioFetchMetadataResponse, RadioMetadataContent radioMetadataContent, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            radioMetadataContent = radioFetchMetadataResponse.content;
        }
        return radioFetchMetadataResponse.copy(radioMetadataContent);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RadioMetadataContent getContent() {
        return this.content;
    }

    public final RadioFetchMetadataResponse copy(RadioMetadataContent content) {
        return new RadioFetchMetadataResponse(content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RadioFetchMetadataResponse) && C19981l.m26521c(this.content, ((RadioFetchMetadataResponse) other).content);
    }

    public final RadioMetadataContent getContent() {
        return this.content;
    }

    public int hashCode() {
        RadioMetadataContent radioMetadataContent = this.content;
        if (radioMetadataContent == null) {
            return 0;
        }
        return radioMetadataContent.hashCode();
    }

    public String toString() {
        return "RadioFetchMetadataResponse(content=" + this.content + ")";
    }

    public RadioFetchMetadataResponse(RadioMetadataContent radioMetadataContent) {
        this.content = radioMetadataContent;
    }

    public /* synthetic */ RadioFetchMetadataResponse(RadioMetadataContent radioMetadataContent, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : radioMetadataContent);
    }
}
