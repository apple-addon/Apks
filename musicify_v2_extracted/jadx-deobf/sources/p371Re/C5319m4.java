package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Re.m4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5319m4 implements Parcelable.Creator<C5295i4> {
    @Override // android.os.Parcelable.Creator
    public final C5295i4 createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 0;
        String strM27991g = null;
        Long lValueOf = null;
        Float fValueOf = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        Double dValueOf = null;
        long jM28003s = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 2:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 3:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 4:
                    int iM28004t = C21207b.m28004t(parcel, i10);
                    if (iM28004t != 0) {
                        C21207b.m28008x(parcel, iM28004t, 8);
                        lValueOf = Long.valueOf(parcel.readLong());
                    } else {
                        lValueOf = null;
                    }
                    break;
                case 5:
                    int iM28004t2 = C21207b.m28004t(parcel, i10);
                    if (iM28004t2 != 0) {
                        C21207b.m28008x(parcel, iM28004t2, 4);
                        fValueOf = Float.valueOf(parcel.readFloat());
                    } else {
                        fValueOf = null;
                    }
                    break;
                case 6:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case 7:
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case '\b':
                    int iM28004t3 = C21207b.m28004t(parcel, i10);
                    if (iM28004t3 != 0) {
                        C21207b.m28008x(parcel, iM28004t3, 8);
                        dValueOf = Double.valueOf(parcel.readDouble());
                    } else {
                        dValueOf = null;
                    }
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C5295i4(iM28001q, strM27991g, jM28003s, lValueOf, fValueOf, strM27991g2, strM27991g3, dValueOf);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C5295i4[] newArray(int i10) {
        return new C5295i4[i10];
    }
}
