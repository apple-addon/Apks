package ae;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: ae.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8493c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        Bundle bundleM27985a = null;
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
                bundleM27985a = C21207b.m27985a(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C8491a(iM28001q, iM28001q2, bundleM27985a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C8491a[i10];
    }
}
