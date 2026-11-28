package ge;

import android.os.Parcel;
import android.os.Parcelable;
import be.C10015y;
import be.C9984d;
import p799oe.C21207b;

/* JADX INFO: renamed from: ge.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18737g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        double dM27998n = 0.0d;
        double dM27998n2 = 0.0d;
        C9984d c9984d = null;
        C10015y c10015y = null;
        boolean zM27996l = false;
        int iM28001q = 0;
        int iM28001q2 = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    dM27998n = C21207b.m27998n(parcel, i10);
                    break;
                case 3:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 4:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 5:
                    c9984d = (C9984d) C21207b.m27990f(parcel, i10, C9984d.CREATOR);
                    break;
                case 6:
                    iM28001q2 = C21207b.m28001q(parcel, i10);
                    break;
                case 7:
                    c10015y = (C10015y) C21207b.m27990f(parcel, i10, C10015y.CREATOR);
                    break;
                case '\b':
                    dM27998n2 = C21207b.m27998n(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C18736f(dM27998n, zM27996l, iM28001q, c9984d, iM28001q2, c10015y, dM27998n2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C18736f[i10];
    }
}
