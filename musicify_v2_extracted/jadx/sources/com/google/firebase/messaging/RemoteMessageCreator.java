package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class RemoteMessageCreator implements Parcelable.Creator<RemoteMessage> {
    public static final int CONTENT_DESCRIPTION = 0;

    public static void writeToParcel(RemoteMessage remoteMessage, Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.k(parcel, 2, remoteMessage.bundle);
        C4609h0.y(parcel, iX);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public RemoteMessage createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        Bundle bundleA = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            if (((char) i10) != 2) {
                p304oe.b.u(parcel, i10);
            } else {
                bundleA = p304oe.b.a(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new RemoteMessage(bundleA);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public RemoteMessage[] newArray(int i10) {
        return new RemoteMessage[i10];
    }
}
