package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.android.music.model.BaseResponse;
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
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0017\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR$\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", BaseResponse.SUCCESS, "", "family", "", "", "", "<init>", "(Ljava/lang/Boolean;Ljava/util/Map;)V", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFamily", "()Ljava/util/Map;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/util/Map;)Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AcceptFamilyInvitationResponse extends ICloudBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("family")
    private final Map<String, Object> family;

    @SerializedName(BaseResponse.SUCCESS)
    private final Boolean success;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;", "toAcceptFamilyInvitationResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AcceptFamilyInvitationResponse toAcceptFamilyInvitationResponse(C23313f<? extends Response> c23313f) {
            return (AcceptFamilyInvitationResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), AcceptFamilyInvitationResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AcceptFamilyInvitationResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcceptFamilyInvitationResponse copy$default(AcceptFamilyInvitationResponse acceptFamilyInvitationResponse, Boolean bool, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = acceptFamilyInvitationResponse.success;
        }
        if ((i10 & 2) != 0) {
            map = acceptFamilyInvitationResponse.family;
        }
        return acceptFamilyInvitationResponse.copy(bool, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    public final Map<String, Object> component2() {
        return this.family;
    }

    public final AcceptFamilyInvitationResponse copy(Boolean success, Map<String, ? extends Object> family) {
        return new AcceptFamilyInvitationResponse(success, family);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcceptFamilyInvitationResponse)) {
            return false;
        }
        AcceptFamilyInvitationResponse acceptFamilyInvitationResponse = (AcceptFamilyInvitationResponse) other;
        return C19981l.m26521c(this.success, acceptFamilyInvitationResponse.success) && C19981l.m26521c(this.family, acceptFamilyInvitationResponse.family);
    }

    public final Map<String, Object> getFamily() {
        return this.family;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        Boolean bool = this.success;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Map<String, Object> map = this.family;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "AcceptFamilyInvitationResponse(success=" + this.success + ", family=" + this.family + ")";
    }

    public /* synthetic */ AcceptFamilyInvitationResponse(Boolean bool, Map map, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : map);
    }

    public AcceptFamilyInvitationResponse(Boolean bool, Map<String, ? extends Object> map) {
        this.success = bool;
        this.family = map;
    }
}
