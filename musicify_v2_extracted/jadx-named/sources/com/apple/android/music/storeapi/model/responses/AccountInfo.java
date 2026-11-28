package com.apple.android.music.storeapi.model.responses;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/AccountInfo;", "", "appleId", "", "address", "Lcom/apple/android/music/storeapi/model/responses/Address;", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/Address;)V", "getAppleId", "()Ljava/lang/String;", "getAddress", "()Lcom/apple/android/music/storeapi/model/responses/Address;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AccountInfo {
    private final Address address;
    private final String appleId;

    public AccountInfo(String str, Address address) {
        this.appleId = str;
        this.address = address;
    }

    public static /* synthetic */ AccountInfo copy$default(AccountInfo accountInfo, String str, Address address, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = accountInfo.appleId;
        }
        if ((i10 & 2) != 0) {
            address = accountInfo.address;
        }
        return accountInfo.copy(str, address);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppleId() {
        return this.appleId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    public final AccountInfo copy(String appleId, Address address) {
        return new AccountInfo(appleId, address);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountInfo)) {
            return false;
        }
        AccountInfo accountInfo = (AccountInfo) other;
        return C19981l.m26521c(this.appleId, accountInfo.appleId) && C19981l.m26521c(this.address, accountInfo.address);
    }

    public final Address getAddress() {
        return this.address;
    }

    public final String getAppleId() {
        return this.appleId;
    }

    public int hashCode() {
        String str = this.appleId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Address address = this.address;
        return iHashCode + (address != null ? address.hashCode() : 0);
    }

    public String toString() {
        return "AccountInfo(appleId=" + this.appleId + ", address=" + this.address + ")";
    }
}
