package p490Xd;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Xd.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7819l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        boolean zM27996l = false;
        int iM28001q = 0;
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        String strM27991g4 = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 2:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case 3:
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case 4:
                    strM27991g4 = C21207b.m27991g(parcel, i10);
                    break;
                case 5:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 6:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C7811d(strM27991g, strM27991g2, strM27991g3, strM27991g4, zM27996l, iM28001q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7811d[i10];
    }
}
