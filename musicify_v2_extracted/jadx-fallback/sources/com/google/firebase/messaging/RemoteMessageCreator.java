package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class RemoteMessageCreator implements android.os.Parcelable.Creator<com.google.firebase.messaging.RemoteMessage> {
    public static final int CONTENT_DESCRIPTION = 0;

    public RemoteMessageCreator() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void writeToParcel(com.google.firebase.messaging.RemoteMessage r1, android.os.Parcel r2, int r3) {
            r3 = 20293(0x4f45, float:2.8437E-41)
            int r3 = com.google.android.gms.internal.measurement.C4609h0.x(r2, r3)
            android.os.Bundle r1 = r1.bundle
            r0 = 2
            com.google.android.gms.internal.measurement.C4609h0.k(r2, r0, r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r2, r3)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public com.google.firebase.messaging.RemoteMessage createFromParcel(android.os.Parcel r5) {
            r4 = this;
            int r4 = p304oe.b.v(r5)
            r0 = 0
        L5:
            int r1 = r5.dataPosition()
            if (r1 >= r4) goto L1c
            int r1 = r5.readInt()
            char r2 = (char) r1
            r3 = 2
            if (r2 == r3) goto L17
            p304oe.b.u(r5, r1)
            goto L5
        L17:
            android.os.Bundle r0 = p304oe.b.a(r5, r1)
            goto L5
        L1c:
            p304oe.b.k(r5, r4)
            com.google.firebase.messaging.RemoteMessage r4 = new com.google.firebase.messaging.RemoteMessage
            r4.<init>(r0)
            return r4
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ com.google.firebase.messaging.RemoteMessage createFromParcel(android.os.Parcel r1) {
            r0 = this;
            com.google.firebase.messaging.RemoteMessage r0 = r0.createFromParcel(r1)
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public com.google.firebase.messaging.RemoteMessage[] newArray(int r1) {
            r0 = this;
            com.google.firebase.messaging.RemoteMessage[] r0 = new com.google.firebase.messaging.RemoteMessage[r1]
            return r0
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ com.google.firebase.messaging.RemoteMessage[] newArray(int r1) {
            r0 = this;
            com.google.firebase.messaging.RemoteMessage[] r0 = r0.newArray(r1)
            return r0
    }
}
