package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SubscriptionsResponse extends com.apple.android.music.model.BaseResponse implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.data.subscription.SubscriptionsResponse> CREATOR = null;
    private java.util.List<com.apple.android.music.data.subscription.SubscriptionDetail> active;

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.SubscriptionsTypeAdapter.class)
    @com.google.gson.annotations.Expose
    @java.lang.Deprecated
    private java.util.List<com.apple.android.music.data.subscription.Subscription2> subscriptions;
    com.apple.android.music.data.subscription.UserInfo userInfo;


    static {
            com.apple.android.music.data.subscription.SubscriptionsResponse$1 r0 = new com.apple.android.music.data.subscription.SubscriptionsResponse$1
            r0.<init>()
            com.apple.android.music.data.subscription.SubscriptionsResponse.CREATOR = r0
            return
    }

    public SubscriptionsResponse(android.os.Parcel r1) {
            r0 = this;
            r0.<init>()
            java.io.Serializable r1 = r1.readSerializable()
            java.util.List r1 = (java.util.List) r1
            r0.subscriptions = r1
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.util.List<com.apple.android.music.data.subscription.SubscriptionDetail> getActive() {
            r0 = this;
            java.util.List<com.apple.android.music.data.subscription.SubscriptionDetail> r0 = r0.active
            return r0
    }

    public java.util.List<com.apple.android.music.data.subscription.Subscription2> getSubscriptions() {
            r0 = this;
            java.util.List<com.apple.android.music.data.subscription.Subscription2> r0 = r0.subscriptions
            return r0
    }

    public com.apple.android.music.data.subscription.UserInfo getUserInfo() {
            r0 = this;
            com.apple.android.music.data.subscription.UserInfo r0 = r0.userInfo
            return r0
    }

    public void setSubscriptions(java.util.List<com.apple.android.music.data.subscription.Subscription2> r1) {
            r0 = this;
            r0.subscriptions = r1
            return
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.util.List<com.apple.android.music.data.subscription.Subscription2> r0 = r0.subscriptions
            java.io.Serializable r0 = (java.io.Serializable) r0
            r1.writeSerializable(r0)
            return
    }
}
