package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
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
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse;", "", "childDsid", "", "appleId", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getChildDsid", "()Ljava/lang/String;", "getAppleId", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class CreateChildAccountResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("appleId")
    private final String appleId;

    @SerializedName("childDsid")
    private final String childDsid;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse;", "toCreateChildAccountResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final CreateChildAccountResponse toCreateChildAccountResponse(C23313f<? extends Response> c23313f) {
            return (CreateChildAccountResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), CreateChildAccountResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public CreateChildAccountResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CreateChildAccountResponse copy$default(CreateChildAccountResponse createChildAccountResponse, String str, String str2, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = createChildAccountResponse.childDsid;
        }
        if ((i10 & 2) != 0) {
            str2 = createChildAccountResponse.appleId;
        }
        if ((i10 & 4) != 0) {
            obj = createChildAccountResponse.status;
        }
        return createChildAccountResponse.copy(str, str2, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChildDsid() {
        return this.childDsid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppleId() {
        return this.appleId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final CreateChildAccountResponse copy(String childDsid, String appleId, Object status) {
        return new CreateChildAccountResponse(childDsid, appleId, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateChildAccountResponse)) {
            return false;
        }
        CreateChildAccountResponse createChildAccountResponse = (CreateChildAccountResponse) other;
        return C19981l.m26521c(this.childDsid, createChildAccountResponse.childDsid) && C19981l.m26521c(this.appleId, createChildAccountResponse.appleId) && C19981l.m26521c(this.status, createChildAccountResponse.status);
    }

    public final String getAppleId() {
        return this.appleId;
    }

    public final String getChildDsid() {
        return this.childDsid;
    }

    public final Object getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.childDsid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.appleId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.status;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        String str = this.childDsid;
        String str2 = this.appleId;
        Object obj = this.status;
        StringBuilder sbM226b = C0087m.m226b("CreateChildAccountResponse(childDsid=", str, ", appleId=", str2, ", status=");
        sbM226b.append(obj);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public CreateChildAccountResponse(String str, String str2, Object obj) {
        this.childDsid = str;
        this.appleId = str2;
        this.status = obj;
    }

    public /* synthetic */ CreateChildAccountResponse(String str, String str2, Object obj, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : obj);
    }
}
