package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudLoginResponse;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "tokens", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudToken;", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudToken;)V", "getTokens", "()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudToken;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ICloudLoginResponse extends ICloudBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("tokens")
    private final ICloudToken tokens;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudLoginResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudLoginResponse;", "toICloudLoginResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudLoginResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final ICloudLoginResponse toICloudLoginResponse(C23313f<? extends Response> c23313f) {
            return (ICloudLoginResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), ICloudLoginResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ICloudLoginResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ICloudLoginResponse copy$default(ICloudLoginResponse iCloudLoginResponse, ICloudToken iCloudToken, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iCloudToken = iCloudLoginResponse.tokens;
        }
        return iCloudLoginResponse.copy(iCloudToken);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ICloudToken getTokens() {
        return this.tokens;
    }

    public final ICloudLoginResponse copy(ICloudToken tokens) {
        return new ICloudLoginResponse(tokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ICloudLoginResponse) && C19981l.m26521c(this.tokens, ((ICloudLoginResponse) other).tokens);
    }

    public final ICloudToken getTokens() {
        return this.tokens;
    }

    public int hashCode() {
        ICloudToken iCloudToken = this.tokens;
        if (iCloudToken == null) {
            return 0;
        }
        return iCloudToken.hashCode();
    }

    public String toString() {
        return "ICloudLoginResponse(tokens=" + this.tokens + ")";
    }

    public /* synthetic */ ICloudLoginResponse(ICloudToken iCloudToken, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : iCloudToken);
    }

    public ICloudLoginResponse(ICloudToken iCloudToken) {
        this.tokens = iCloudToken;
    }
}
