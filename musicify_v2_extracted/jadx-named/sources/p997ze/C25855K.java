package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: ze.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25855K implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        Integer numM28002r = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 != 3) {
                C21207b.m28005u(parcel, i10);
            } else {
                numM28002r = C21207b.m28002r(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C25890l(strM27991g, numM28002r.intValue());
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C25890l[i10];
    }
}
