package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16952D0 implements Parcelable.Creator<C16931A0> {
    @Override // android.os.Parcelable.Creator
    public final C16931A0 createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 0;
        String strM27991g = null;
        Intent intent = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 == 2) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 != 3) {
                C21207b.m28005u(parcel, i10);
            } else {
                intent = (Intent) C21207b.m27990f(parcel, i10, Intent.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C16931A0(iM28001q, strM27991g, intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C16931A0[] newArray(int i10) {
        return new C16931A0[i10];
    }
}
