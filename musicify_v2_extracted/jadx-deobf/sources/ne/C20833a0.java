package ne;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: ne.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20833a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        C20858o c20858o = null;
        int[] iArrM27987c = null;
        int[] iArrM27987c2 = null;
        boolean zM27996l = false;
        boolean zM27996l2 = false;
        int iM28001q = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    c20858o = (C20858o) C21207b.m27990f(parcel, i10, C20858o.CREATOR);
                    break;
                case 2:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 3:
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                case 4:
                    iArrM27987c = C21207b.m27987c(parcel, i10);
                    break;
                case 5:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 6:
                    iArrM27987c2 = C21207b.m27987c(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C20840e(c20858o, zM27996l, zM27996l2, iArrM27987c, iM28001q, iArrM27987c2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C20840e[i10];
    }
}
