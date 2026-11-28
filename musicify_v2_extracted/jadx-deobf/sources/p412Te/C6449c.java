package p412Te;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Te.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6449c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        Intent intent = null;
        int iM28001q = 0;
        int iM28001q2 = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 == 2) {
                iM28001q2 = C21207b.m28001q(parcel, i10);
            } else if (c10 != 3) {
                C21207b.m28005u(parcel, i10);
            } else {
                intent = (Intent) C21207b.m27990f(parcel, i10, Intent.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C6448b(iM28001q, iM28001q2, intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C6448b[i10];
    }
}
