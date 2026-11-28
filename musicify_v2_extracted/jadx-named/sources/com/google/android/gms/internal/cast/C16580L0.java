package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16580L0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 0;
        boolean zM27996l = false;
        int iM28001q2 = 0;
        boolean zM27996l2 = false;
        ArrayList<String> arrayListM27992h = null;
        String strM27991g = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 3:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 4:
                    arrayListM27992h = C21207b.m27992h(parcel, i10);
                    break;
                case 5:
                    iM28001q2 = C21207b.m28001q(parcel, i10);
                    break;
                case 6:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 7:
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C16572K0(iM28001q, zM27996l, arrayListM27992h, iM28001q2, strM27991g, zM27996l2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C16572K0[i10];
    }
}
