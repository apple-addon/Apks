package com.apple.android.music.storeapi.model.responses.connect;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p134G4.C1505A;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p170I.C2084W;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0001HÆ\u0003Jg\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0004HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006("}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;", "", EmojiClass.COLUMN_EMOJI_STATUS, "errorNumber", "", "errorMessage", "", "errorMessageKey", "message", "userPresentableErrorMessage", "code", "dialog", "<init>", "(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "getStatus", "()Ljava/lang/Object;", "getErrorNumber", "()I", "getErrorMessage", "()Ljava/lang/String;", "getErrorMessageKey", "getMessage", "getUserPresentableErrorMessage", "getCode", "getDialog", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class BaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("code")
    private final Object code;

    @SerializedName("dialog")
    private final Object dialog;

    @SerializedName("errorMessage")
    private final String errorMessage;

    @SerializedName("errorMessageKey")
    private final String errorMessageKey;

    @SerializedName("errorNumber")
    private final int errorNumber;

    @SerializedName("message")
    private final String message;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    @SerializedName("userPresentableErrorMessage")
    private final String userPresentableErrorMessage;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;", "toBaseResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final BaseResponse toBaseResponse(C23313f<? extends Response> c23313f) {
            return (BaseResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), BaseResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public BaseResponse() {
        this(null, 0, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ BaseResponse copy$default(BaseResponse baseResponse, Object obj, int i10, String str, String str2, String str3, String str4, Object obj2, Object obj3, int i11, Object obj4) {
        if ((i11 & 1) != 0) {
            obj = baseResponse.status;
        }
        if ((i11 & 2) != 0) {
            i10 = baseResponse.errorNumber;
        }
        if ((i11 & 4) != 0) {
            str = baseResponse.errorMessage;
        }
        if ((i11 & 8) != 0) {
            str2 = baseResponse.errorMessageKey;
        }
        if ((i11 & 16) != 0) {
            str3 = baseResponse.message;
        }
        if ((i11 & 32) != 0) {
            str4 = baseResponse.userPresentableErrorMessage;
        }
        if ((i11 & 64) != 0) {
            obj2 = baseResponse.code;
        }
        if ((i11 & 128) != 0) {
            obj3 = baseResponse.dialog;
        }
        Object obj5 = obj2;
        Object obj6 = obj3;
        String str5 = str3;
        String str6 = str4;
        return baseResponse.copy(obj, i10, str, str2, str5, str6, obj5, obj6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getErrorNumber() {
        return this.errorNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorMessageKey() {
        return this.errorMessageKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUserPresentableErrorMessage() {
        return this.userPresentableErrorMessage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Object getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Object getDialog() {
        return this.dialog;
    }

    public final BaseResponse copy(Object status, int errorNumber, String errorMessage, String errorMessageKey, String message, String userPresentableErrorMessage, Object code, Object dialog) {
        return new BaseResponse(status, errorNumber, errorMessage, errorMessageKey, message, userPresentableErrorMessage, code, dialog);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseResponse)) {
            return false;
        }
        BaseResponse baseResponse = (BaseResponse) other;
        return C19981l.m26521c(this.status, baseResponse.status) && this.errorNumber == baseResponse.errorNumber && C19981l.m26521c(this.errorMessage, baseResponse.errorMessage) && C19981l.m26521c(this.errorMessageKey, baseResponse.errorMessageKey) && C19981l.m26521c(this.message, baseResponse.message) && C19981l.m26521c(this.userPresentableErrorMessage, baseResponse.userPresentableErrorMessage) && C19981l.m26521c(this.code, baseResponse.code) && C19981l.m26521c(this.dialog, baseResponse.dialog);
    }

    public final Object getCode() {
        return this.code;
    }

    public final Object getDialog() {
        return this.dialog;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getErrorMessageKey() {
        return this.errorMessageKey;
    }

    public final int getErrorNumber() {
        return this.errorNumber;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Object getStatus() {
        return this.status;
    }

    public final String getUserPresentableErrorMessage() {
        return this.userPresentableErrorMessage;
    }

    public int hashCode() {
        Object obj = this.status;
        int iM3470a = C2084W.m3470a(this.errorNumber, (obj == null ? 0 : obj.hashCode()) * 31, 31);
        String str = this.errorMessage;
        int iHashCode = (iM3470a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorMessageKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.message;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.userPresentableErrorMessage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Object obj2 = this.code;
        int iHashCode5 = (iHashCode4 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.dialog;
        return iHashCode5 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public String toString() {
        Object obj = this.status;
        int i10 = this.errorNumber;
        String str = this.errorMessage;
        String str2 = this.errorMessageKey;
        String str3 = this.message;
        String str4 = this.userPresentableErrorMessage;
        Object obj2 = this.code;
        Object obj3 = this.dialog;
        StringBuilder sb2 = new StringBuilder("BaseResponse(status=");
        sb2.append(obj);
        sb2.append(", errorNumber=");
        sb2.append(i10);
        sb2.append(", errorMessage=");
        C1505A.m2596c(sb2, str, ", errorMessageKey=", str2, ", message=");
        C1505A.m2596c(sb2, str3, ", userPresentableErrorMessage=", str4, ", code=");
        sb2.append(obj2);
        sb2.append(", dialog=");
        sb2.append(obj3);
        sb2.append(")");
        return sb2.toString();
    }

    public BaseResponse(Object obj, int i10, String str, String str2, String str3, String str4, Object obj2, Object obj3) {
        this.status = obj;
        this.errorNumber = i10;
        this.errorMessage = str;
        this.errorMessageKey = str2;
        this.message = str3;
        this.userPresentableErrorMessage = str4;
        this.code = obj2;
        this.dialog = obj3;
    }

    public /* synthetic */ BaseResponse(Object obj, int i10, String str, String str2, String str3, String str4, Object obj2, Object obj3, int i11, C19976g c19976g) {
        this((i11 & 1) != 0 ? null : obj, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : obj2, (i11 & 128) != 0 ? null : obj3);
    }
}
