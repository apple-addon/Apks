package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PartnerSubscriptionInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.commerce.model.PartnerSubscriptionInfo> CREATOR = null;
    private java.lang.String currentSkuId;
    private long expireDateMillis;
    private boolean isActive;
    private boolean isAutoRenewing;
    private boolean isOnFreeTrial;
    private java.lang.String renewingSkuId;


    static {
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo$1 r0 = new com.apple.android.music.commerce.model.PartnerSubscriptionInfo$1
            r0.<init>()
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo.CREATOR = r0
            return
    }

    public PartnerSubscriptionInfo(android.os.Parcel r4) {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = r4.readString()
            r3.currentSkuId = r0
            java.lang.String r0 = r4.readString()
            r3.renewingSkuId = r0
            byte r0 = r4.readByte()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L19
            r0 = r2
            goto L1a
        L19:
            r0 = r1
        L1a:
            r3.isAutoRenewing = r0
            byte r0 = r4.readByte()
            if (r0 == 0) goto L24
            r0 = r2
            goto L25
        L24:
            r0 = r1
        L25:
            r3.isActive = r0
            byte r0 = r4.readByte()
            if (r0 == 0) goto L2e
            r1 = r2
        L2e:
            r3.isOnFreeTrial = r1
            long r0 = r4.readLong()
            r3.expireDateMillis = r0
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getCurrentSkuId() {
            r0 = this;
            java.lang.String r0 = r0.currentSkuId
            return r0
    }

    public long getExpireDateMillis() {
            r2 = this;
            long r0 = r2.expireDateMillis
            return r0
    }

    public java.lang.String getRenewingSkuId() {
            r0 = this;
            java.lang.String r0 = r0.renewingSkuId
            return r0
    }

    public boolean isActive() {
            r0 = this;
            boolean r0 = r0.isActive
            return r0
    }

    public boolean isAutoRenewing() {
            r0 = this;
            boolean r0 = r0.isAutoRenewing
            return r0
    }

    public boolean isOnFreeTrial() {
            r0 = this;
            boolean r0 = r0.isOnFreeTrial
            return r0
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            java.lang.String r4 = r2.currentSkuId
            r3.writeString(r4)
            java.lang.String r4 = r2.renewingSkuId
            r3.writeString(r4)
            boolean r4 = r2.isAutoRenewing
            byte r4 = (byte) r4
            r3.writeByte(r4)
            boolean r4 = r2.isActive
            byte r4 = (byte) r4
            r3.writeByte(r4)
            boolean r4 = r2.isOnFreeTrial
            byte r4 = (byte) r4
            r3.writeByte(r4)
            long r0 = r2.expireDateMillis
            r3.writeLong(r0)
            return
    }
}
