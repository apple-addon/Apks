package com.apple.android.music.storeapi.model.responses.radio;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\"\b\u0002\u0010\u0002\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0003HÆ\u0003J-\u0010\n\u001a\u00020\u00002\"\b\u0002\u0010\u0002\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R+\u0010\u0002\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/radio/RadioMetadataContent;", "", "results", "", "", "<init>", "(Ljava/util/Map;)V", "getResults", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class RadioMetadataContent {
    private final Map<String, Map<String, Object>> results;

    /* JADX WARN: Multi-variable type inference failed */
    public RadioMetadataContent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RadioMetadataContent copy$default(RadioMetadataContent radioMetadataContent, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = radioMetadataContent.results;
        }
        return radioMetadataContent.copy(map);
    }

    public final Map<String, Map<String, Object>> component1() {
        return this.results;
    }

    public final RadioMetadataContent copy(Map<String, ? extends Map<String, ? extends Object>> results) {
        return new RadioMetadataContent(results);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RadioMetadataContent) && C19981l.m26521c(this.results, ((RadioMetadataContent) other).results);
    }

    public final Map<String, Map<String, Object>> getResults() {
        return this.results;
    }

    public int hashCode() {
        Map<String, Map<String, Object>> map = this.results;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        return "RadioMetadataContent(results=" + this.results + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RadioMetadataContent(Map<String, ? extends Map<String, ? extends Object>> map) {
        this.results = map;
    }

    public /* synthetic */ RadioMetadataContent(Map map, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : map);
    }
}
