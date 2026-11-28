package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JD\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\tHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;", "", BaseResponse.SUCCESS, "", "usernameErrorCode", "", "passwordErrorCode", "suggestions", "", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUsernameErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPasswordErrorCode", "getSuggestions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;", "equals", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AppleIdAvailabilityResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("passwordErrorCode")
    private final Integer passwordErrorCode;

    @SerializedName(BaseResponse.SUCCESS)
    private final Boolean success;

    @SerializedName("suggestions")
    private final List<String> suggestions;

    @SerializedName("usernameErrorCode")
    private final Integer usernameErrorCode;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;", "toAppleIdAvailabilityResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AppleIdAvailabilityResponse toAppleIdAvailabilityResponse(C23313f<? extends Response> c23313f) {
            return (AppleIdAvailabilityResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), AppleIdAvailabilityResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public AppleIdAvailabilityResponse() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppleIdAvailabilityResponse copy$default(AppleIdAvailabilityResponse appleIdAvailabilityResponse, Boolean bool, Integer num, Integer num2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = appleIdAvailabilityResponse.success;
        }
        if ((i10 & 2) != 0) {
            num = appleIdAvailabilityResponse.usernameErrorCode;
        }
        if ((i10 & 4) != 0) {
            num2 = appleIdAvailabilityResponse.passwordErrorCode;
        }
        if ((i10 & 8) != 0) {
            list = appleIdAvailabilityResponse.suggestions;
        }
        return appleIdAvailabilityResponse.copy(bool, num, num2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getUsernameErrorCode() {
        return this.usernameErrorCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPasswordErrorCode() {
        return this.passwordErrorCode;
    }

    public final List<String> component4() {
        return this.suggestions;
    }

    public final AppleIdAvailabilityResponse copy(Boolean success, Integer usernameErrorCode, Integer passwordErrorCode, List<String> suggestions) {
        return new AppleIdAvailabilityResponse(success, usernameErrorCode, passwordErrorCode, suggestions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppleIdAvailabilityResponse)) {
            return false;
        }
        AppleIdAvailabilityResponse appleIdAvailabilityResponse = (AppleIdAvailabilityResponse) other;
        return C19981l.m26521c(this.success, appleIdAvailabilityResponse.success) && C19981l.m26521c(this.usernameErrorCode, appleIdAvailabilityResponse.usernameErrorCode) && C19981l.m26521c(this.passwordErrorCode, appleIdAvailabilityResponse.passwordErrorCode) && C19981l.m26521c(this.suggestions, appleIdAvailabilityResponse.suggestions);
    }

    public final Integer getPasswordErrorCode() {
        return this.passwordErrorCode;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public final List<String> getSuggestions() {
        return this.suggestions;
    }

    public final Integer getUsernameErrorCode() {
        return this.usernameErrorCode;
    }

    public int hashCode() {
        Boolean bool = this.success;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.usernameErrorCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.passwordErrorCode;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list = this.suggestions;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "AppleIdAvailabilityResponse(success=" + this.success + ", usernameErrorCode=" + this.usernameErrorCode + ", passwordErrorCode=" + this.passwordErrorCode + ", suggestions=" + this.suggestions + ")";
    }

    public AppleIdAvailabilityResponse(Boolean bool, Integer num, Integer num2, List<String> list) {
        this.success = bool;
        this.usernameErrorCode = num;
        this.passwordErrorCode = num2;
        this.suggestions = list;
    }

    public /* synthetic */ AppleIdAvailabilityResponse(Boolean bool, Integer num, Integer num2, List list, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : num2, (i10 & 8) != 0 ? null : list);
    }
}
