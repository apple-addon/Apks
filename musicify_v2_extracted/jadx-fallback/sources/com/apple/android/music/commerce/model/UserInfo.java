package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class UserInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.commerce.model.UserInfo> CREATOR = null;

    @com.google.gson.annotations.Expose
    private boolean isEligibleForFreeTrial;

    @com.google.gson.annotations.Expose
    private boolean isStudent;

    @com.google.gson.annotations.Expose
    private boolean isValidStudent;

    @com.google.gson.annotations.SerializedName("subscriptionInfo")
    private com.apple.android.music.commerce.model.PartnerSubscriptionInfo partnerSubscriptionInfo;


    static {
            com.apple.android.music.commerce.model.UserInfo$1 r0 = new com.apple.android.music.commerce.model.UserInfo$1
            r0.<init>()
            com.apple.android.music.commerce.model.UserInfo.CREATOR = r0
            return
    }

    public UserInfo(android.os.Parcel r1) {
            r0 = this;
            r0.<init>()
            byte r1 = r1.readByte()
            if (r1 == 0) goto Lb
            r1 = 1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            r0.isEligibleForFreeTrial = r1
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public com.apple.android.music.commerce.model.PartnerSubscriptionInfo getPartnerSubscriptionInfo() {
            r0 = this;
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r0 = r0.partnerSubscriptionInfo
            return r0
    }

    public boolean isEligibleForFreeTrial() {
            r0 = this;
            boolean r0 = r0.isEligibleForFreeTrial
            return r0
    }

    public boolean isStudent() {
            r0 = this;
            boolean r0 = r0.isStudent
            return r0
    }

    public boolean isValidStudent() {
            r0 = this;
            boolean r0 = r0.isValidStudent
            return r0
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            boolean r0 = r0.isEligibleForFreeTrial
            byte r0 = (byte) r0
            r1.writeByte(r0)
            return
    }
}
