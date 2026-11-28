package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/AccountInfo;", "", "appleId", "", "address", "Lcom/apple/android/music/storeapi/model/responses/Address;", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/Address;)V", "getAppleId", "()Ljava/lang/String;", "getAddress", "()Lcom/apple/android/music/storeapi/model/responses/Address;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountInfo {
    private final com.apple.android.music.storeapi.model.responses.Address address;
    private final java.lang.String appleId;

    public AccountInfo(java.lang.String r1, com.apple.android.music.storeapi.model.responses.Address r2) {
            r0 = this;
            r0.<init>()
            r0.appleId = r1
            r0.address = r2
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.AccountInfo copy$default(com.apple.android.music.storeapi.model.responses.AccountInfo r0, java.lang.String r1, com.apple.android.music.storeapi.model.responses.Address r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.appleId
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            com.apple.android.music.storeapi.model.responses.Address r2 = r0.address
        Lc:
            com.apple.android.music.storeapi.model.responses.AccountInfo r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.appleId
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.Address component2() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.Address r0 = r0.address
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.AccountInfo copy(java.lang.String r1, com.apple.android.music.storeapi.model.responses.Address r2) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.AccountInfo r0 = new com.apple.android.music.storeapi.model.responses.AccountInfo
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.AccountInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.AccountInfo r5 = (com.apple.android.music.storeapi.model.responses.AccountInfo) r5
            java.lang.String r1 = r4.appleId
            java.lang.String r3 = r5.appleId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.android.music.storeapi.model.responses.Address r4 = r4.address
            com.apple.android.music.storeapi.model.responses.Address r5 = r5.address
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.Address getAddress() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.Address r0 = r0.address
            return r0
    }

    public final java.lang.String getAppleId() {
            r0 = this;
            java.lang.String r0 = r0.appleId
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.appleId
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.responses.Address r2 = r2.address
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = r3.appleId
            com.apple.android.music.storeapi.model.responses.Address r3 = r3.address
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "AccountInfo(appleId="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", address="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
