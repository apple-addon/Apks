package com.apple.android.music.storeapi.model.responses.search;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bHÆ\u0003JA\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;", "", "id", "", "type", "attributes", "Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchAttributes;", "relationships", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchAttributes;Ljava/util/Map;)V", "getId", "()Ljava/lang/String;", "getType", "getAttributes", "()Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchAttributes;", "getRelationships", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class VoiceSearchData {

    @SerializedName("attributes")
    private final VoiceSearchAttributes attributes;

    @SerializedName("id")
    private final String id;

    @SerializedName("relationships")
    private final Map<String, Object> relationships;

    @SerializedName("type")
    private final String type;

    public VoiceSearchData() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoiceSearchData copy$default(VoiceSearchData voiceSearchData, String str, String str2, VoiceSearchAttributes voiceSearchAttributes, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = voiceSearchData.id;
        }
        if ((i10 & 2) != 0) {
            str2 = voiceSearchData.type;
        }
        if ((i10 & 4) != 0) {
            voiceSearchAttributes = voiceSearchData.attributes;
        }
        if ((i10 & 8) != 0) {
            map = voiceSearchData.relationships;
        }
        return voiceSearchData.copy(str, str2, voiceSearchAttributes, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VoiceSearchAttributes getAttributes() {
        return this.attributes;
    }

    public final Map<String, Object> component4() {
        return this.relationships;
    }

    public final VoiceSearchData copy(String id2, String type, VoiceSearchAttributes attributes, Map<String, ? extends Object> relationships) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(type, "type");
        return new VoiceSearchData(id2, type, attributes, relationships);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceSearchData)) {
            return false;
        }
        VoiceSearchData voiceSearchData = (VoiceSearchData) other;
        return C19981l.m26521c(this.id, voiceSearchData.id) && C19981l.m26521c(this.type, voiceSearchData.type) && C19981l.m26521c(this.attributes, voiceSearchData.attributes) && C19981l.m26521c(this.relationships, voiceSearchData.relationships);
    }

    public final VoiceSearchAttributes getAttributes() {
        return this.attributes;
    }

    public final String getId() {
        return this.id;
    }

    public final Map<String, Object> getRelationships() {
        return this.relationships;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iM3853a = C2448C.m3853a(this.id.hashCode() * 31, 31, this.type);
        VoiceSearchAttributes voiceSearchAttributes = this.attributes;
        int iHashCode = (iM3853a + (voiceSearchAttributes == null ? 0 : voiceSearchAttributes.hashCode())) * 31;
        Map<String, Object> map = this.relationships;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.type;
        VoiceSearchAttributes voiceSearchAttributes = this.attributes;
        Map<String, Object> map = this.relationships;
        StringBuilder sbM226b = C0087m.m226b("VoiceSearchData(id=", str, ", type=", str2, ", attributes=");
        sbM226b.append(voiceSearchAttributes);
        sbM226b.append(", relationships=");
        sbM226b.append(map);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public VoiceSearchData(String id2, String type, VoiceSearchAttributes voiceSearchAttributes, Map<String, ? extends Object> map) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(type, "type");
        this.id = id2;
        this.type = type;
        this.attributes = voiceSearchAttributes;
        this.relationships = map;
    }

    public /* synthetic */ VoiceSearchData(String str, String str2, VoiceSearchAttributes voiceSearchAttributes, Map map, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? null : voiceSearchAttributes, (i10 & 8) != 0 ? null : map);
    }
}
