package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010JV\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0002\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\b\u0010\rR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010¨\u0006#"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;", "", "isMinor", "", "studentExpirationDate", "", "studentId", "", "isSuspectUnderage", "identityLastVerified", "verifiedExpirationDate", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStudentExpirationDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getStudentId", "()Ljava/lang/String;", "getIdentityLastVerified", "getVerifiedExpirationDate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubscriptionStatusAccount {
    private final java.lang.Long identityLastVerified;
    private final java.lang.Boolean isMinor;
    private final java.lang.Boolean isSuspectUnderage;
    private final java.lang.Long studentExpirationDate;
    private final java.lang.String studentId;
    private final java.lang.Long verifiedExpirationDate;

    public SubscriptionStatusAccount() {
            r9 = this;
            r7 = 63
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public SubscriptionStatusAccount(java.lang.Boolean r1, java.lang.Long r2, java.lang.String r3, java.lang.Boolean r4, java.lang.Long r5, java.lang.Long r6) {
            r0 = this;
            r0.<init>()
            r0.isMinor = r1
            r0.studentExpirationDate = r2
            r0.studentId = r3
            r0.isSuspectUnderage = r4
            r0.identityLastVerified = r5
            r0.verifiedExpirationDate = r6
            return
    }

    public /* synthetic */ SubscriptionStatusAccount(java.lang.Boolean r3, java.lang.Long r4, java.lang.String r5, java.lang.Boolean r6, java.lang.Long r7, java.lang.Long r8, int r9, kotlin.jvm.internal.C5263g r10) {
            r2 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L6
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto L10
            r0 = 0
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
        L10:
            r10 = r9 & 4
            if (r10 == 0) goto L15
            r5 = 0
        L15:
            r10 = r9 & 8
            if (r10 == 0) goto L1b
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
        L1b:
            r10 = r9 & 16
            r0 = -1
            if (r10 == 0) goto L25
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
        L25:
            r9 = r9 & 32
            if (r9 == 0) goto L2d
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
        L2d:
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r4 = r2
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount copy$default(com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r0, java.lang.Boolean r1, java.lang.Long r2, java.lang.String r3, java.lang.Boolean r4, java.lang.Long r5, java.lang.Long r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.Boolean r1 = r0.isMinor
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lc
            java.lang.Long r2 = r0.studentExpirationDate
        Lc:
            r8 = r7 & 4
            if (r8 == 0) goto L12
            java.lang.String r3 = r0.studentId
        L12:
            r8 = r7 & 8
            if (r8 == 0) goto L18
            java.lang.Boolean r4 = r0.isSuspectUnderage
        L18:
            r8 = r7 & 16
            if (r8 == 0) goto L1e
            java.lang.Long r5 = r0.identityLastVerified
        L1e:
            r7 = r7 & 32
            if (r7 == 0) goto L24
            java.lang.Long r6 = r0.verifiedExpirationDate
        L24:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r0 = r2.copy(r3, r4, r5, r6, r7, r8)
            return r0
    }

    public final java.lang.Boolean component1() {
            r0 = this;
            java.lang.Boolean r0 = r0.isMinor
            return r0
    }

    public final java.lang.Long component2() {
            r0 = this;
            java.lang.Long r0 = r0.studentExpirationDate
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.studentId
            return r0
    }

    public final java.lang.Boolean component4() {
            r0 = this;
            java.lang.Boolean r0 = r0.isSuspectUnderage
            return r0
    }

    public final java.lang.Long component5() {
            r0 = this;
            java.lang.Long r0 = r0.identityLastVerified
            return r0
    }

    public final java.lang.Long component6() {
            r0 = this;
            java.lang.Long r0 = r0.verifiedExpirationDate
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount copy(java.lang.Boolean r1, java.lang.Long r2, java.lang.String r3, java.lang.Boolean r4, java.lang.Long r5, java.lang.Long r6) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r0 = new com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r5 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount) r5
            java.lang.Boolean r1 = r4.isMinor
            java.lang.Boolean r3 = r5.isMinor
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Long r1 = r4.studentExpirationDate
            java.lang.Long r3 = r5.studentExpirationDate
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.studentId
            java.lang.String r3 = r5.studentId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Boolean r1 = r4.isSuspectUnderage
            java.lang.Boolean r3 = r5.isSuspectUnderage
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Long r1 = r4.identityLastVerified
            java.lang.Long r3 = r5.identityLastVerified
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.Long r4 = r4.verifiedExpirationDate
            java.lang.Long r5 = r5.verifiedExpirationDate
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4e
            return r2
        L4e:
            return r0
    }

    public final java.lang.Long getIdentityLastVerified() {
            r0 = this;
            java.lang.Long r0 = r0.identityLastVerified
            return r0
    }

    public final java.lang.Long getStudentExpirationDate() {
            r0 = this;
            java.lang.Long r0 = r0.studentExpirationDate
            return r0
    }

    public final java.lang.String getStudentId() {
            r0 = this;
            java.lang.String r0 = r0.studentId
            return r0
    }

    public final java.lang.Long getVerifiedExpirationDate() {
            r0 = this;
            java.lang.Long r0 = r0.verifiedExpirationDate
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.Boolean r0 = r3.isMinor
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Long r2 = r3.studentExpirationDate
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.studentId
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.isSuspectUnderage
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Long r2 = r3.identityLastVerified
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Long r3 = r3.verifiedExpirationDate
            if (r3 != 0) goto L46
            goto L4a
        L46:
            int r1 = r3.hashCode()
        L4a:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.Boolean isMinor() {
            r0 = this;
            java.lang.Boolean r0 = r0.isMinor
            return r0
    }

    public final java.lang.Boolean isSuspectUnderage() {
            r0 = this;
            java.lang.Boolean r0 = r0.isSuspectUnderage
            return r0
    }

    public java.lang.String toString() {
            r7 = this;
            java.lang.Boolean r0 = r7.isMinor
            java.lang.Long r1 = r7.studentExpirationDate
            java.lang.String r2 = r7.studentId
            java.lang.Boolean r3 = r7.isSuspectUnderage
            java.lang.Long r4 = r7.identityLastVerified
            java.lang.Long r7 = r7.verifiedExpirationDate
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "SubscriptionStatusAccount(isMinor="
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r0 = ", studentExpirationDate="
            r5.append(r0)
            r5.append(r1)
            java.lang.String r0 = ", studentId="
            r5.append(r0)
            r5.append(r2)
            java.lang.String r0 = ", isSuspectUnderage="
            r5.append(r0)
            r5.append(r3)
            java.lang.String r0 = ", identityLastVerified="
            r5.append(r0)
            r5.append(r4)
            java.lang.String r0 = ", verifiedExpirationDate="
            r5.append(r0)
            r5.append(r7)
            java.lang.String r7 = ")"
            r5.append(r7)
            java.lang.String r7 = r5.toString()
            return r7
    }
}
