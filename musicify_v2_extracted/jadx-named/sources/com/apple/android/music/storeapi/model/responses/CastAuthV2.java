package com.apple.android.music.storeapi.model.responses;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/CastAuthV2;", "", MVPDLinkQueryParameters.TOKEN, "", "expiryInSeconds", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getToken", "()Ljava/lang/String;", "getExpiryInSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/apple/android/music/storeapi/model/responses/CastAuthV2;", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class CastAuthV2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long expiryInSeconds;
    private final String token;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/CastAuthV2$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/CastAuthV2;", "toCastAuthV2", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/CastAuthV2;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final CastAuthV2 toCastAuthV2(C23313f<? extends Response> c23313f) {
            return (CastAuthV2) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), CastAuthV2.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public CastAuthV2(String token, Long l) {
        C19981l.m26525g(token, "token");
        this.token = token;
        this.expiryInSeconds = l;
    }

    public static /* synthetic */ CastAuthV2 copy$default(CastAuthV2 castAuthV2, String str, Long l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = castAuthV2.token;
        }
        if ((i10 & 2) != 0) {
            l = castAuthV2.expiryInSeconds;
        }
        return castAuthV2.copy(str, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getExpiryInSeconds() {
        return this.expiryInSeconds;
    }

    public final CastAuthV2 copy(String token, Long expiryInSeconds) {
        C19981l.m26525g(token, "token");
        return new CastAuthV2(token, expiryInSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastAuthV2)) {
            return false;
        }
        CastAuthV2 castAuthV2 = (CastAuthV2) other;
        return C19981l.m26521c(this.token, castAuthV2.token) && C19981l.m26521c(this.expiryInSeconds, castAuthV2.expiryInSeconds);
    }

    public final Long getExpiryInSeconds() {
        return this.expiryInSeconds;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        int iHashCode = this.token.hashCode() * 31;
        Long l = this.expiryInSeconds;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "CastAuthV2(token=" + this.token + ", expiryInSeconds=" + this.expiryInSeconds + ")";
    }
}
