package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fBU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\\\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0002\u0010\fR$\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyDetailsResponse;", "", "isMemberOfFamily", "", "family", "", "", "familyMembers", "", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/List;Ljava/lang/Object;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFamily", "()Ljava/util/Map;", "getFamilyMembers", "()Ljava/util/List;", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/List;Ljava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyDetailsResponse;", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class FamilyDetailsResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("family")
    private final Map<String, Object> family;

    @SerializedName("familyMembers")
    private final List<Map<String, Object>> familyMembers;

    @SerializedName("isMemberOfFamily")
    private final Boolean isMemberOfFamily;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyDetailsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyDetailsResponse;", "toFamilyDetailsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyDetailsResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final FamilyDetailsResponse toFamilyDetailsResponse(C23313f<? extends Response> c23313f) {
            return (FamilyDetailsResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), FamilyDetailsResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public FamilyDetailsResponse() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FamilyDetailsResponse copy$default(FamilyDetailsResponse familyDetailsResponse, Boolean bool, Map map, List list, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            bool = familyDetailsResponse.isMemberOfFamily;
        }
        if ((i10 & 2) != 0) {
            map = familyDetailsResponse.family;
        }
        if ((i10 & 4) != 0) {
            list = familyDetailsResponse.familyMembers;
        }
        if ((i10 & 8) != 0) {
            obj = familyDetailsResponse.status;
        }
        return familyDetailsResponse.copy(bool, map, list, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsMemberOfFamily() {
        return this.isMemberOfFamily;
    }

    public final Map<String, Object> component2() {
        return this.family;
    }

    public final List<Map<String, Object>> component3() {
        return this.familyMembers;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final FamilyDetailsResponse copy(Boolean isMemberOfFamily, Map<String, ? extends Object> family, List<? extends Map<String, ? extends Object>> familyMembers, Object status) {
        return new FamilyDetailsResponse(isMemberOfFamily, family, familyMembers, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FamilyDetailsResponse)) {
            return false;
        }
        FamilyDetailsResponse familyDetailsResponse = (FamilyDetailsResponse) other;
        return C19981l.m26521c(this.isMemberOfFamily, familyDetailsResponse.isMemberOfFamily) && C19981l.m26521c(this.family, familyDetailsResponse.family) && C19981l.m26521c(this.familyMembers, familyDetailsResponse.familyMembers) && C19981l.m26521c(this.status, familyDetailsResponse.status);
    }

    public final Map<String, Object> getFamily() {
        return this.family;
    }

    public final List<Map<String, Object>> getFamilyMembers() {
        return this.familyMembers;
    }

    public final Object getStatus() {
        return this.status;
    }

    public int hashCode() {
        Boolean bool = this.isMemberOfFamily;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Map<String, Object> map = this.family;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<Map<String, Object>> list = this.familyMembers;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Object obj = this.status;
        return iHashCode3 + (obj != null ? obj.hashCode() : 0);
    }

    public final Boolean isMemberOfFamily() {
        return this.isMemberOfFamily;
    }

    public String toString() {
        return "FamilyDetailsResponse(isMemberOfFamily=" + this.isMemberOfFamily + ", family=" + this.family + ", familyMembers=" + this.familyMembers + ", status=" + this.status + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FamilyDetailsResponse(Boolean bool, Map<String, ? extends Object> map, List<? extends Map<String, ? extends Object>> list, Object obj) {
        this.isMemberOfFamily = bool;
        this.family = map;
        this.familyMembers = list;
        this.status = obj;
    }

    public /* synthetic */ FamilyDetailsResponse(Boolean bool, Map map, List list, Object obj, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : obj);
    }
}
