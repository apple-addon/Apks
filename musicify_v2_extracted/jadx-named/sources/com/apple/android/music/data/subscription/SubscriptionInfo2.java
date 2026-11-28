package com.apple.android.music.data.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.model.BaseResponse;
import com.google.gson.annotations.Expose;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SubscriptionInfo2 extends BaseResponse implements Parcelable {
    public static final Parcelable.Creator<SubscriptionInfo2> CREATOR = new Parcelable.Creator<SubscriptionInfo2>() { // from class: com.apple.android.music.data.subscription.SubscriptionInfo2.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubscriptionInfo2 createFromParcel(Parcel parcel) {
            return new SubscriptionInfo2(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubscriptionInfo2[] newArray(int i10) {
            return new SubscriptionInfo2[i10];
        }
    };

    @Expose
    private Subscription2 subscription;

    public SubscriptionInfo2(Parcel parcel) {
        this.status = Integer.valueOf(parcel.readInt());
        this.subscription = (Subscription2) parcel.readSerializable();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Subscription2 getSubscription() {
        return this.subscription;
    }

    public String toString() {
        return "SubscriptionInfo{status=" + this.status + ", subscription=" + this.subscription + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(((Integer) this.status).intValue());
        parcel.writeSerializable(this.subscription);
    }
}
