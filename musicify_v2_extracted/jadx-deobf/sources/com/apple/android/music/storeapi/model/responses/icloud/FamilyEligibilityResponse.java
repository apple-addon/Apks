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
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0002\u0010\u0007R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;", "", "isEligible", "", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(Ljava/lang/Boolean;Ljava/lang/Object;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;", "equals", "other", "hashCode", "", "toString", "", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class FamilyEligibilityResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("isEligible")
    private final Boolean isEligible;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;", "toFamilyEligibilityResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final FamilyEligibilityResponse toFamilyEligibilityResponse(C23313f<? extends Response> c23313f) {
            return (FamilyEligibilityResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), FamilyEligibilityResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FamilyEligibilityResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FamilyEligibilityResponse copy$default(FamilyEligibilityResponse familyEligibilityResponse, Boolean bool, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            bool = familyEligibilityResponse.isEligible;
        }
        if ((i10 & 2) != 0) {
            obj = familyEligibilityResponse.status;
        }
        return familyEligibilityResponse.copy(bool, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsEligible() {
        return this.isEligible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final FamilyEligibilityResponse copy(Boolean isEligible, Object status) {
        return new FamilyEligibilityResponse(isEligible, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FamilyEligibilityResponse)) {
            return false;
        }
        FamilyEligibilityResponse familyEligibilityResponse = (FamilyEligibilityResponse) other;
        return C19981l.m26521c(this.isEligible, familyEligibilityResponse.isEligible) && C19981l.m26521c(this.status, familyEligibilityResponse.status);
    }

    public final Object getStatus() {
        return this.status;
    }

    public int hashCode() {
        Boolean bool = this.isEligible;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Object obj = this.status;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final Boolean isEligible() {
        return this.isEligible;
    }

    public String toString() {
        return "FamilyEligibilityResponse(isEligible=" + this.isEligible + ", status=" + this.status + ")";
    }

    public FamilyEligibilityResponse(Boolean bool, Object obj) {
        this.isEligible = bool;
        this.status = obj;
    }

    public /* synthetic */ FamilyEligibilityResponse(Boolean bool, Object obj, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : obj);
    }
}
