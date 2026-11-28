package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;", "", "accountType", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;", "isValidICloudAccount", "", "isSendInvitationOnly", "statusMessage", "", "isTermsAccepted", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;ZZLjava/lang/String;Z)V", "getAccountType", "()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;", "()Z", "getStatusMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CheckICloudMemberResponse {
    public static final com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("account-type")
    private final com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType accountType;

    @com.google.gson.annotations.SerializedName("send-invitation-only")
    private final boolean isSendInvitationOnly;

    @com.google.gson.annotations.SerializedName("terms-accepted")
    private final boolean isTermsAccepted;

    @com.google.gson.annotations.SerializedName("is-valid-icloud-account")
    private final boolean isValidICloudAccount;

    @com.google.gson.annotations.SerializedName("status-message")
    private final java.lang.String statusMessage;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;", "toCheckICloudMemberResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse toCheckICloudMemberResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse> r0 = com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse r2 = (com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse.Companion = r0
            return
    }

    public CheckICloudMemberResponse() {
            r8 = this;
            r6 = 31
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public CheckICloudMemberResponse(com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r1, boolean r2, boolean r3, java.lang.String r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.accountType = r1
            r0.isValidICloudAccount = r2
            r0.isSendInvitationOnly = r3
            r0.statusMessage = r4
            r0.isTermsAccepted = r5
            return
    }

    public /* synthetic */ CheckICloudMemberResponse(com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r3, boolean r4, boolean r5, java.lang.String r6, boolean r7, int r8, kotlin.jvm.internal.C5263g r9) {
            r2 = this;
            r9 = r8 & 1
            r0 = 0
            if (r9 == 0) goto L6
            r3 = r0
        L6:
            r9 = r8 & 2
            r1 = 0
            if (r9 == 0) goto Lc
            r4 = r1
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L11
            r5 = r1
        L11:
            r9 = r8 & 8
            if (r9 == 0) goto L16
            r6 = r0
        L16:
            r8 = r8 & 16
            if (r8 == 0) goto L1b
            r7 = r1
        L1b:
            r2.<init>(r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse copy$default(com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse r0, com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r1, boolean r2, boolean r3, java.lang.String r4, boolean r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L6
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r1 = r0.accountType
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            boolean r2 = r0.isValidICloudAccount
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L12
            boolean r3 = r0.isSendInvitationOnly
        L12:
            r7 = r6 & 8
            if (r7 == 0) goto L18
            java.lang.String r4 = r0.statusMessage
        L18:
            r6 = r6 & 16
            if (r6 == 0) goto L1e
            boolean r5 = r0.isTermsAccepted
        L1e:
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse r0 = r2.copy(r3, r4, r5, r6, r7)
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType component1() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r0 = r0.accountType
            return r0
    }

    public final boolean component2() {
            r0 = this;
            boolean r0 = r0.isValidICloudAccount
            return r0
    }

    public final boolean component3() {
            r0 = this;
            boolean r0 = r0.isSendInvitationOnly
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.statusMessage
            return r0
    }

    public final boolean component5() {
            r0 = this;
            boolean r0 = r0.isTermsAccepted
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse copy(com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r1, boolean r2, boolean r3, java.lang.String r4, boolean r5) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse r0 = new com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse r5 = (com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse) r5
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r1 = r4.accountType
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r3 = r5.accountType
            if (r1 == r3) goto L13
            return r2
        L13:
            boolean r1 = r4.isValidICloudAccount
            boolean r3 = r5.isValidICloudAccount
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r1 = r4.isSendInvitationOnly
            boolean r3 = r5.isSendInvitationOnly
            if (r1 == r3) goto L21
            return r2
        L21:
            java.lang.String r1 = r4.statusMessage
            java.lang.String r3 = r5.statusMessage
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2c
            return r2
        L2c:
            boolean r4 = r4.isTermsAccepted
            boolean r5 = r5.isTermsAccepted
            if (r4 == r5) goto L33
            return r2
        L33:
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType getAccountType() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r0 = r0.accountType
            return r0
    }

    public final java.lang.String getStatusMessage() {
            r0 = this;
            java.lang.String r0 = r0.statusMessage
            return r0
    }

    public int hashCode() {
            r4 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r0 = r4.accountType
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 * r2
            boolean r3 = r4.isValidICloudAccount
            int r0 = F9.j.b(r0, r2, r3)
            boolean r3 = r4.isSendInvitationOnly
            int r0 = F9.j.b(r0, r2, r3)
            java.lang.String r3 = r4.statusMessage
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r1 = r3.hashCode()
        L23:
            int r0 = r0 + r1
            int r0 = r0 * r2
            boolean r4 = r4.isTermsAccepted
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final boolean isSendInvitationOnly() {
            r0 = this;
            boolean r0 = r0.isSendInvitationOnly
            return r0
    }

    public final boolean isTermsAccepted() {
            r0 = this;
            boolean r0 = r0.isTermsAccepted
            return r0
    }

    public final boolean isValidICloudAccount() {
            r0 = this;
            boolean r0 = r0.isValidICloudAccount
            return r0
    }

    public java.lang.String toString() {
            r6 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r0 = r6.accountType
            boolean r1 = r6.isValidICloudAccount
            boolean r2 = r6.isSendInvitationOnly
            java.lang.String r3 = r6.statusMessage
            boolean r6 = r6.isTermsAccepted
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "CheckICloudMemberResponse(accountType="
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ", isValidICloudAccount="
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = ", isSendInvitationOnly="
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ", statusMessage="
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = ", isTermsAccepted="
            r4.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r6 = J3.C1340h.b(r4, r6, r0)
            return r6
    }
}
