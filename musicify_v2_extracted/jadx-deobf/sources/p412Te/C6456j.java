package p412Te;

import android.os.Parcel;
import android.os.Parcelable;
import ne.C20810D;
import p799oe.C21207b;

/* JADX INFO: renamed from: Te.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6456j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        C20810D c20810d = null;
        int iM28001q = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 != 2) {
                C21207b.m28005u(parcel, i10);
            } else {
                c20810d = (C20810D) C21207b.m27990f(parcel, i10, C20810D.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C6455i(iM28001q, c20810d);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C6455i[i10];
    }
}
