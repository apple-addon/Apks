package com.apple.android.music.storeapi.model.responses.commerce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0004\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;", "", "totalCredit", "", "isAMCCard", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getTotalCredit", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RedeemedCredit {

    @com.google.gson.annotations.SerializedName("isAMCCard")
    private final java.lang.Boolean isAMCCard;

    @com.google.gson.annotations.SerializedName("totalCredit")
    private final java.lang.String totalCredit;

    public RedeemedCredit() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public RedeemedCredit(java.lang.String r1, java.lang.Boolean r2) {
            r0 = this;
            r0.<init>()
            r0.totalCredit = r1
            r0.isAMCCard = r2
            return
    }

    public /* synthetic */ RedeemedCredit(java.lang.String r2, java.lang.Boolean r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit copy$default(com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r0, java.lang.String r1, java.lang.Boolean r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.totalCredit
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.Boolean r2 = r0.isAMCCard
        Lc:
            com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.totalCredit
            return r0
    }

    public final java.lang.Boolean component2() {
            r0 = this;
            java.lang.Boolean r0 = r0.isAMCCard
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit copy(java.lang.String r1, java.lang.Boolean r2) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r0 = new com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit r5 = (com.apple.android.music.storeapi.model.responses.commerce.RedeemedCredit) r5
            java.lang.String r1 = r4.totalCredit
            java.lang.String r3 = r5.totalCredit
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Boolean r4 = r4.isAMCCard
            java.lang.Boolean r5 = r5.isAMCCard
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.String getTotalCredit() {
            r0 = this;
            java.lang.String r0 = r0.totalCredit
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.totalCredit
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Boolean r2 = r2.isAMCCard
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.Boolean isAMCCard() {
            r0 = this;
            java.lang.Boolean r0 = r0.isAMCCard
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = r3.totalCredit
            java.lang.Boolean r3 = r3.isAMCCard
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "RedeemedCredit(totalCredit="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", isAMCCard="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
