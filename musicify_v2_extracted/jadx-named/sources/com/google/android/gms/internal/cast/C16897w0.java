package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16897w0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        boolean zM27996l = false;
        ArrayList arrayListM27994j = null;
        boolean zM27996l2 = false;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                arrayListM27994j = C21207b.m27994j(parcel, i10, C16879u0.CREATOR);
            } else if (c10 == 2) {
                zM27996l = C21207b.m27996l(parcel, i10);
            } else if (c10 != 3) {
                C21207b.m28005u(parcel, i10);
            } else {
                zM27996l2 = C21207b.m27996l(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C16888v0(arrayListM27994j, zM27996l, zM27996l2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C16888v0[i10];
    }
}
