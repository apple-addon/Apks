package p060ce;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p038be.C3119h;
import p082de.C4922a;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        boolean zL4 = false;
        boolean zL5 = false;
        boolean zL6 = false;
        boolean zL7 = false;
        boolean zL8 = false;
        boolean zL9 = false;
        boolean zL10 = false;
        String strG = null;
        ArrayList<String> arrayListH = null;
        C3119h c3119h = null;
        C4922a c4922a = null;
        ArrayList<String> arrayListH2 = null;
        O o10 = null;
        Q q2 = null;
        double dN = 0.0d;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = b.g(parcel, i10);
                    break;
                case 3:
                    arrayListH = b.h(parcel, i10);
                    break;
                case 4:
                    zL = b.l(parcel, i10);
                    break;
                case 5:
                    c3119h = (C3119h) b.f(parcel, i10, C3119h.CREATOR);
                    break;
                case 6:
                    zL2 = b.l(parcel, i10);
                    break;
                case 7:
                    c4922a = (C4922a) b.f(parcel, i10, C4922a.CREATOR);
                    break;
                case '\b':
                    zL3 = b.l(parcel, i10);
                    break;
                case '\t':
                    dN = b.n(parcel, i10);
                    break;
                case '\n':
                    zL4 = b.l(parcel, i10);
                    break;
                case 11:
                    zL5 = b.l(parcel, i10);
                    break;
                case '\f':
                    zL6 = b.l(parcel, i10);
                    break;
                case '\r':
                    arrayListH2 = b.h(parcel, i10);
                    break;
                case 14:
                    zL7 = b.l(parcel, i10);
                    break;
                case 15:
                    b.q(parcel, i10);
                    break;
                case 16:
                    zL8 = b.l(parcel, i10);
                    break;
                case 17:
                    o10 = (O) b.f(parcel, i10, O.CREATOR);
                    break;
                case 18:
                    q2 = (Q) b.f(parcel, i10, Q.CREATOR);
                    break;
                case 19:
                    zL9 = b.l(parcel, i10);
                    break;
                case 20:
                    zL10 = b.l(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C3203c(strG, arrayListH, zL, c3119h, zL2, c4922a, zL3, dN, zL4, zL5, zL6, arrayListH2, zL7, zL8, o10, q2, zL9, zL10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3203c[i10];
    }
}
