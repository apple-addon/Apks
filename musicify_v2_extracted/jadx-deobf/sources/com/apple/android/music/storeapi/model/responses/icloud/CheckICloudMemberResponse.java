package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p195J3.C2501h;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000e¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;", "", "accountType", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;", "isValidICloudAccount", "", "isSendInvitationOnly", "statusMessage", "", "isTermsAccepted", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;ZZLjava/lang/String;Z)V", "getAccountType", "()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;", "()Z", "getStatusMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class CheckICloudMemberResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("account-type")
    private final ICloudAccountType accountType;

    @SerializedName("send-invitation-only")
    private final boolean isSendInvitationOnly;

    @SerializedName("terms-accepted")
    private final boolean isTermsAccepted;

    @SerializedName("is-valid-icloud-account")
    private final boolean isValidICloudAccount;

    @SerializedName("status-message")
    private final String statusMessage;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;", "toCheckICloudMemberResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final CheckICloudMemberResponse toCheckICloudMemberResponse(C23313f<? extends Response> c23313f) {
            return (CheckICloudMemberResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), CheckICloudMemberResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public CheckICloudMemberResponse() {
        this(null, false, false, null, false, 31, null);
    }

    public static /* synthetic */ CheckICloudMemberResponse copy$default(CheckICloudMemberResponse checkICloudMemberResponse, ICloudAccountType iCloudAccountType, boolean z10, boolean z11, String str, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iCloudAccountType = checkICloudMemberResponse.accountType;
        }
        if ((i10 & 2) != 0) {
            z10 = checkICloudMemberResponse.isValidICloudAccount;
        }
        if ((i10 & 4) != 0) {
            z11 = checkICloudMemberResponse.isSendInvitationOnly;
        }
        if ((i10 & 8) != 0) {
            str = checkICloudMemberResponse.statusMessage;
        }
        if ((i10 & 16) != 0) {
            z12 = checkICloudMemberResponse.isTermsAccepted;
        }
        boolean z13 = z12;
        boolean z14 = z11;
        return checkICloudMemberResponse.copy(iCloudAccountType, z10, z14, str, z13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ICloudAccountType getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsValidICloudAccount() {
        return this.isValidICloudAccount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSendInvitationOnly() {
        return this.isSendInvitationOnly;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsTermsAccepted() {
        return this.isTermsAccepted;
    }

    public final CheckICloudMemberResponse copy(ICloudAccountType accountType, boolean isValidICloudAccount, boolean isSendInvitationOnly, String statusMessage, boolean isTermsAccepted) {
        return new CheckICloudMemberResponse(accountType, isValidICloudAccount, isSendInvitationOnly, statusMessage, isTermsAccepted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckICloudMemberResponse)) {
            return false;
        }
        CheckICloudMemberResponse checkICloudMemberResponse = (CheckICloudMemberResponse) other;
        return this.accountType == checkICloudMemberResponse.accountType && this.isValidICloudAccount == checkICloudMemberResponse.isValidICloudAccount && this.isSendInvitationOnly == checkICloudMemberResponse.isSendInvitationOnly && C19981l.m26521c(this.statusMessage, checkICloudMemberResponse.statusMessage) && this.isTermsAccepted == checkICloudMemberResponse.isTermsAccepted;
    }

    public final ICloudAccountType getAccountType() {
        return this.accountType;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public int hashCode() {
        ICloudAccountType iCloudAccountType = this.accountType;
        int iM2296b = C1364j.m2296b(C1364j.m2296b((iCloudAccountType == null ? 0 : iCloudAccountType.hashCode()) * 31, 31, this.isValidICloudAccount), 31, this.isSendInvitationOnly);
        String str = this.statusMessage;
        return Boolean.hashCode(this.isTermsAccepted) + ((iM2296b + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final boolean isSendInvitationOnly() {
        return this.isSendInvitationOnly;
    }

    public final boolean isTermsAccepted() {
        return this.isTermsAccepted;
    }

    public final boolean isValidICloudAccount() {
        return this.isValidICloudAccount;
    }

    public String toString() {
        ICloudAccountType iCloudAccountType = this.accountType;
        boolean z10 = this.isValidICloudAccount;
        boolean z11 = this.isSendInvitationOnly;
        String str = this.statusMessage;
        boolean z12 = this.isTermsAccepted;
        StringBuilder sb2 = new StringBuilder("CheckICloudMemberResponse(accountType=");
        sb2.append(iCloudAccountType);
        sb2.append(", isValidICloudAccount=");
        sb2.append(z10);
        sb2.append(", isSendInvitationOnly=");
        sb2.append(z11);
        sb2.append(", statusMessage=");
        sb2.append(str);
        sb2.append(", isTermsAccepted=");
        return C2501h.m3991b(sb2, z12, ")");
    }

    public CheckICloudMemberResponse(ICloudAccountType iCloudAccountType, boolean z10, boolean z11, String str, boolean z12) {
        this.accountType = iCloudAccountType;
        this.isValidICloudAccount = z10;
        this.isSendInvitationOnly = z11;
        this.statusMessage = str;
        this.isTermsAccepted = z12;
    }

    public /* synthetic */ CheckICloudMemberResponse(ICloudAccountType iCloudAccountType, boolean z10, boolean z11, String str, boolean z12, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : iCloudAccountType, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? false : z12);
    }
}
