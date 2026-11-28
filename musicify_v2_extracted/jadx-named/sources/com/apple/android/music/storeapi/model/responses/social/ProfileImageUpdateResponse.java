package com.apple.android.music.storeapi.model.responses.social;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;", "", MVPDLinkQueryParameters.TOKEN, "", "tokenType", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getToken", "()Ljava/lang/String;", "getTokenType", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ProfileImageUpdateResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    @SerializedName(MVPDLinkQueryParameters.TOKEN)
    private final String token;

    @SerializedName("tokenType")
    private final String tokenType;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;", "toProfileImageUpdateResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final ProfileImageUpdateResponse toProfileImageUpdateResponse(C23313f<? extends Response> c23313f) {
            return (ProfileImageUpdateResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), ProfileImageUpdateResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public ProfileImageUpdateResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ProfileImageUpdateResponse copy$default(ProfileImageUpdateResponse profileImageUpdateResponse, String str, String str2, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = profileImageUpdateResponse.token;
        }
        if ((i10 & 2) != 0) {
            str2 = profileImageUpdateResponse.tokenType;
        }
        if ((i10 & 4) != 0) {
            obj = profileImageUpdateResponse.status;
        }
        return profileImageUpdateResponse.copy(str, str2, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTokenType() {
        return this.tokenType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final ProfileImageUpdateResponse copy(String token, String tokenType, Object status) {
        return new ProfileImageUpdateResponse(token, tokenType, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileImageUpdateResponse)) {
            return false;
        }
        ProfileImageUpdateResponse profileImageUpdateResponse = (ProfileImageUpdateResponse) other;
        return C19981l.m26521c(this.token, profileImageUpdateResponse.token) && C19981l.m26521c(this.tokenType, profileImageUpdateResponse.tokenType) && C19981l.m26521c(this.status, profileImageUpdateResponse.status);
    }

    public final Object getStatus() {
        return this.status;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public int hashCode() {
        String str = this.token;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tokenType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.status;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        String str = this.token;
        String str2 = this.tokenType;
        Object obj = this.status;
        StringBuilder sbM226b = C0087m.m226b("ProfileImageUpdateResponse(token=", str, ", tokenType=", str2, ", status=");
        sbM226b.append(obj);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public ProfileImageUpdateResponse(String str, String str2, Object obj) {
        this.token = str;
        this.tokenType = str2;
        this.status = obj;
    }

    public /* synthetic */ ProfileImageUpdateResponse(String str, String str2, Object obj, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : obj);
    }
}
