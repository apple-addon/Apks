package ne;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: ne.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20808B implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = -1;
        int iM28001q2 = 0;
        int iM28001q3 = 0;
        int iM28001q4 = 0;
        int iM28001q5 = 0;
        String strM27991g = null;
        String strM27991g2 = null;
        long jM28003s = 0;
        long jM28003s2 = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iM28001q2 = C21207b.m28001q(parcel, i10);
                    break;
                case 2:
                    iM28001q3 = C21207b.m28001q(parcel, i10);
                    break;
                case 3:
                    iM28001q4 = C21207b.m28001q(parcel, i10);
                    break;
                case 4:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 5:
                    jM28003s2 = C21207b.m28003s(parcel, i10);
                    break;
                case 6:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 7:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case '\b':
                    iM28001q5 = C21207b.m28001q(parcel, i10);
                    break;
                case '\t':
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C20852k(iM28001q2, iM28001q3, iM28001q4, jM28003s, jM28003s2, strM27991g, strM27991g2, iM28001q5, iM28001q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C20852k[i10];
    }
}
