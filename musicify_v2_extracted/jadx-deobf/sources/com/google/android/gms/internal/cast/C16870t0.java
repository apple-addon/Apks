package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16870t0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        byte[] bArrM27986b = null;
        ArrayList<Integer> arrayListM27988d = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 == 2) {
                bArrM27986b = C21207b.m27986b(parcel, i10);
            } else if (c10 != 3) {
                C21207b.m28005u(parcel, i10);
            } else {
                arrayListM27988d = C21207b.m27988d(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C16879u0(strM27991g, bArrM27986b, arrayListM27988d);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C16879u0[i10];
    }
}
