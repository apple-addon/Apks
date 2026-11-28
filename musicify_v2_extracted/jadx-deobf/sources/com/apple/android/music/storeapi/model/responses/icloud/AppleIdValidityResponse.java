package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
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
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÆ\u0003J<\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0005\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;", "", "isAuthenticated", "", "valid", "isUnder18", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Object;)V", "()Z", "getValid", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "(ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;", "equals", "other", "hashCode", "", "toString", "", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AppleIdValidityResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("isAuthenticated")
    private final boolean isAuthenticated;

    @SerializedName("isUnder18")
    private final Boolean isUnder18;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    @SerializedName("valid")
    private final Boolean valid;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;", "toAppleIdValidityResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AppleIdValidityResponse toAppleIdValidityResponse(C23313f<? extends Response> c23313f) {
            return (AppleIdValidityResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), AppleIdValidityResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public AppleIdValidityResponse() {
        this(false, null, null, null, 15, null);
    }

    public static /* synthetic */ AppleIdValidityResponse copy$default(AppleIdValidityResponse appleIdValidityResponse, boolean z10, Boolean bool, Boolean bool2, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            z10 = appleIdValidityResponse.isAuthenticated;
        }
        if ((i10 & 2) != 0) {
            bool = appleIdValidityResponse.valid;
        }
        if ((i10 & 4) != 0) {
            bool2 = appleIdValidityResponse.isUnder18;
        }
        if ((i10 & 8) != 0) {
            obj = appleIdValidityResponse.status;
        }
        return appleIdValidityResponse.copy(z10, bool, bool2, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsAuthenticated() {
        return this.isAuthenticated;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getValid() {
        return this.valid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsUnder18() {
        return this.isUnder18;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final AppleIdValidityResponse copy(boolean isAuthenticated, Boolean valid, Boolean isUnder18, Object status) {
        return new AppleIdValidityResponse(isAuthenticated, valid, isUnder18, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppleIdValidityResponse)) {
            return false;
        }
        AppleIdValidityResponse appleIdValidityResponse = (AppleIdValidityResponse) other;
        return this.isAuthenticated == appleIdValidityResponse.isAuthenticated && C19981l.m26521c(this.valid, appleIdValidityResponse.valid) && C19981l.m26521c(this.isUnder18, appleIdValidityResponse.isUnder18) && C19981l.m26521c(this.status, appleIdValidityResponse.status);
    }

    public final Object getStatus() {
        return this.status;
    }

    public final Boolean getValid() {
        return this.valid;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isAuthenticated) * 31;
        Boolean bool = this.valid;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isUnder18;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Object obj = this.status;
        return iHashCode3 + (obj != null ? obj.hashCode() : 0);
    }

    public final boolean isAuthenticated() {
        return this.isAuthenticated;
    }

    public final Boolean isUnder18() {
        return this.isUnder18;
    }

    public String toString() {
        return "AppleIdValidityResponse(isAuthenticated=" + this.isAuthenticated + ", valid=" + this.valid + ", isUnder18=" + this.isUnder18 + ", status=" + this.status + ")";
    }

    public AppleIdValidityResponse(boolean z10, Boolean bool, Boolean bool2, Object obj) {
        this.isAuthenticated = z10;
        this.valid = bool;
        this.isUnder18 = bool2;
        this.status = obj;
    }

    public /* synthetic */ AppleIdValidityResponse(boolean z10, Boolean bool, Boolean bool2, Object obj, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : bool2, (i10 & 8) != 0 ? null : obj);
    }
}
