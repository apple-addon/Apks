package com.apple.android.music.storeapi.model.responses;

import Hd.a;
import Hd.b;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/KeyUrisTransformRequestResponse;", "", "keyUris", "", "", "<init>", "(Ljava/util/List;)V", "getKeyUris", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class KeyUrisTransformRequestResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<String> keyUris;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/KeyUrisTransformRequestResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/KeyUrisTransformRequestResponse;", "keyUrisTransformResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/KeyUrisTransformRequestResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final KeyUrisTransformRequestResponse keyUrisTransformResponse(f<? extends Response> fVar) {
            return (KeyUrisTransformRequestResponse) b.a(fVar.f76211b, a.b(fVar, "<this>"), KeyUrisTransformRequestResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public KeyUrisTransformRequestResponse(List<String> keyUris) {
        l.g(keyUris, "keyUris");
        this.keyUris = keyUris;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KeyUrisTransformRequestResponse copy$default(KeyUrisTransformRequestResponse keyUrisTransformRequestResponse, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = keyUrisTransformRequestResponse.keyUris;
        }
        return keyUrisTransformRequestResponse.copy(list);
    }

    public final List<String> component1() {
        return this.keyUris;
    }

    public final KeyUrisTransformRequestResponse copy(List<String> keyUris) {
        l.g(keyUris, "keyUris");
        return new KeyUrisTransformRequestResponse(keyUris);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof KeyUrisTransformRequestResponse) && l.c(this.keyUris, ((KeyUrisTransformRequestResponse) other).keyUris);
    }

    public final List<String> getKeyUris() {
        return this.keyUris;
    }

    public int hashCode() {
        return this.keyUris.hashCode();
    }

    public String toString() {
        return "KeyUrisTransformRequestResponse(keyUris=" + this.keyUris + ")";
    }
}
