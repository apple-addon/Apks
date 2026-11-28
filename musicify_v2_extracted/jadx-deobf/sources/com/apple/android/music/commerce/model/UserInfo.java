package com.apple.android.music.commerce.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class UserInfo implements Parcelable {
    public static final Parcelable.Creator<UserInfo> CREATOR = new Parcelable.Creator<UserInfo>() { // from class: com.apple.android.music.commerce.model.UserInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UserInfo createFromParcel(Parcel parcel) {
            return new UserInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UserInfo[] newArray(int i10) {
            return new UserInfo[i10];
        }
    };

    @Expose
    private boolean isEligibleForFreeTrial;

    @Expose
    private boolean isStudent;

    @Expose
    private boolean isValidStudent;

    @SerializedName("subscriptionInfo")
    private PartnerSubscriptionInfo partnerSubscriptionInfo;

    public UserInfo(Parcel parcel) {
        this.isEligibleForFreeTrial = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PartnerSubscriptionInfo getPartnerSubscriptionInfo() {
        return this.partnerSubscriptionInfo;
    }

    public boolean isEligibleForFreeTrial() {
        return this.isEligibleForFreeTrial;
    }

    public boolean isStudent() {
        return this.isStudent;
    }

    public boolean isValidStudent() {
        return this.isValidStudent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByte(this.isEligibleForFreeTrial ? (byte) 1 : (byte) 0);
    }
}
