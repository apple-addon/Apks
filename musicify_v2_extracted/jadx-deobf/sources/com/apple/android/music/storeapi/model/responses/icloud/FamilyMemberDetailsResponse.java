package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\rHÆ\u0003JW\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\rHÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0010R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "isMemberOfFamily", "", "family", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;", "familyInvitations", "", "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;", "familyMembers", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "isShowAddMemberButton", "maximumChildAccountAge", "", "<init>", "(ZLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;Ljava/util/List;Ljava/util/List;ZI)V", "()Z", "getFamily", "()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;", "getFamilyInvitations", "()Ljava/util/List;", "getFamilyMembers", "getMaximumChildAccountAge", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class FamilyMemberDetailsResponse extends ICloudBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("family")
    private final ICloudFamily family;
    private final List<InvitationsFromFamily> familyInvitations;
    private final List<ICloudFamilyMember> familyMembers;

    @SerializedName("isMemberOfFamily")
    private final boolean isMemberOfFamily;

    @SerializedName("showAddMemberButton")
    private final boolean isShowAddMemberButton;
    private final int maximumChildAccountAge;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "toFamilyMemberDetailsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final FamilyMemberDetailsResponse toFamilyMemberDetailsResponse(C23313f<? extends Response> c23313f) {
            return (FamilyMemberDetailsResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), FamilyMemberDetailsResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public FamilyMemberDetailsResponse() {
        this(false, null, null, null, false, 0, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FamilyMemberDetailsResponse copy$default(FamilyMemberDetailsResponse familyMemberDetailsResponse, boolean z10, ICloudFamily iCloudFamily, List list, List list2, boolean z11, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = familyMemberDetailsResponse.isMemberOfFamily;
        }
        if ((i11 & 2) != 0) {
            iCloudFamily = familyMemberDetailsResponse.family;
        }
        if ((i11 & 4) != 0) {
            list = familyMemberDetailsResponse.familyInvitations;
        }
        if ((i11 & 8) != 0) {
            list2 = familyMemberDetailsResponse.familyMembers;
        }
        if ((i11 & 16) != 0) {
            z11 = familyMemberDetailsResponse.isShowAddMemberButton;
        }
        if ((i11 & 32) != 0) {
            i10 = familyMemberDetailsResponse.maximumChildAccountAge;
        }
        boolean z12 = z11;
        int i12 = i10;
        return familyMemberDetailsResponse.copy(z10, iCloudFamily, list, list2, z12, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsMemberOfFamily() {
        return this.isMemberOfFamily;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ICloudFamily getFamily() {
        return this.family;
    }

    public final List<InvitationsFromFamily> component3() {
        return this.familyInvitations;
    }

    public final List<ICloudFamilyMember> component4() {
        return this.familyMembers;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsShowAddMemberButton() {
        return this.isShowAddMemberButton;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMaximumChildAccountAge() {
        return this.maximumChildAccountAge;
    }

    public final FamilyMemberDetailsResponse copy(boolean isMemberOfFamily, ICloudFamily family, List<InvitationsFromFamily> familyInvitations, List<ICloudFamilyMember> familyMembers, boolean isShowAddMemberButton, int maximumChildAccountAge) {
        return new FamilyMemberDetailsResponse(isMemberOfFamily, family, familyInvitations, familyMembers, isShowAddMemberButton, maximumChildAccountAge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FamilyMemberDetailsResponse)) {
            return false;
        }
        FamilyMemberDetailsResponse familyMemberDetailsResponse = (FamilyMemberDetailsResponse) other;
        return this.isMemberOfFamily == familyMemberDetailsResponse.isMemberOfFamily && C19981l.m26521c(this.family, familyMemberDetailsResponse.family) && C19981l.m26521c(this.familyInvitations, familyMemberDetailsResponse.familyInvitations) && C19981l.m26521c(this.familyMembers, familyMemberDetailsResponse.familyMembers) && this.isShowAddMemberButton == familyMemberDetailsResponse.isShowAddMemberButton && this.maximumChildAccountAge == familyMemberDetailsResponse.maximumChildAccountAge;
    }

    public final ICloudFamily getFamily() {
        return this.family;
    }

    public final List<InvitationsFromFamily> getFamilyInvitations() {
        return this.familyInvitations;
    }

    public final List<ICloudFamilyMember> getFamilyMembers() {
        return this.familyMembers;
    }

    public final int getMaximumChildAccountAge() {
        return this.maximumChildAccountAge;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isMemberOfFamily) * 31;
        ICloudFamily iCloudFamily = this.family;
        int iHashCode2 = (iHashCode + (iCloudFamily == null ? 0 : iCloudFamily.hashCode())) * 31;
        List<InvitationsFromFamily> list = this.familyInvitations;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<ICloudFamilyMember> list2 = this.familyMembers;
        return Integer.hashCode(this.maximumChildAccountAge) + C1364j.m2296b((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31, 31, this.isShowAddMemberButton);
    }

    public final boolean isMemberOfFamily() {
        return this.isMemberOfFamily;
    }

    public final boolean isShowAddMemberButton() {
        return this.isShowAddMemberButton;
    }

    public String toString() {
        return "FamilyMemberDetailsResponse(isMemberOfFamily=" + this.isMemberOfFamily + ", family=" + this.family + ", familyInvitations=" + this.familyInvitations + ", familyMembers=" + this.familyMembers + ", isShowAddMemberButton=" + this.isShowAddMemberButton + ", maximumChildAccountAge=" + this.maximumChildAccountAge + ")";
    }

    public /* synthetic */ FamilyMemberDetailsResponse(boolean z10, ICloudFamily iCloudFamily, List list, List list2, boolean z11, int i10, int i11, C19976g c19976g) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? null : iCloudFamily, (i11 & 4) != 0 ? null : list, (i11 & 8) != 0 ? null : list2, (i11 & 16) != 0 ? false : z11, (i11 & 32) != 0 ? 0 : i10);
    }

    public FamilyMemberDetailsResponse(boolean z10, ICloudFamily iCloudFamily, List<InvitationsFromFamily> list, List<ICloudFamilyMember> list2, boolean z11, int i10) {
        this.isMemberOfFamily = z10;
        this.family = iCloudFamily;
        this.familyInvitations = list;
        this.familyMembers = list2;
        this.isShowAddMemberButton = z11;
        this.maximumChildAccountAge = i10;
    }
}
