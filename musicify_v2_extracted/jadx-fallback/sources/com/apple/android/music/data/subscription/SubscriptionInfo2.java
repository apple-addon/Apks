package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SubscriptionInfo2 extends com.apple.android.music.model.BaseResponse implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.data.subscription.SubscriptionInfo2> CREATOR = null;

    @com.google.gson.annotations.Expose
    private com.apple.android.music.data.subscription.Subscription2 subscription;


    static {
            com.apple.android.music.data.subscription.SubscriptionInfo2$1 r0 = new com.apple.android.music.data.subscription.SubscriptionInfo2$1
            r0.<init>()
            com.apple.android.music.data.subscription.SubscriptionInfo2.CREATOR = r0
            return
    }

    public SubscriptionInfo2(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.readInt()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.status = r0
            java.io.Serializable r2 = r2.readSerializable()
            com.apple.android.music.data.subscription.Subscription2 r2 = (com.apple.android.music.data.subscription.Subscription2) r2
            r1.subscription = r2
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public com.apple.android.music.data.subscription.Subscription2 getSubscription() {
            r0 = this;
            com.apple.android.music.data.subscription.Subscription2 r0 = r0.subscription
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SubscriptionInfo{status="
            r0.<init>(r1)
            java.lang.Object r1 = r2.status
            r0.append(r1)
            java.lang.String r1 = ", subscription="
            r0.append(r1)
            com.apple.android.music.data.subscription.Subscription2 r2 = r2.subscription
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.Object r2 = r0.status
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.writeInt(r2)
            com.apple.android.music.data.subscription.Subscription2 r0 = r0.subscription
            r1.writeSerializable(r0)
            return
    }
}
