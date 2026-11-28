package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        int iQ = 0;
        long jS = 0;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        C3123l c3123l = null;
        ArrayList arrayListJ = null;
        int iQ2 = 0;
        int iQ3 = 0;
        boolean zL = false;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = b.g(parcel, i10);
                    break;
                case 4:
                    iQ = b.q(parcel, i10);
                    break;
                case 5:
                    strG3 = b.g(parcel, i10);
                    break;
                case 6:
                    c3123l = (C3123l) b.f(parcel, i10, C3123l.CREATOR);
                    break;
                case 7:
                    iQ2 = b.q(parcel, i10);
                    break;
                case '\b':
                    arrayListJ = b.j(parcel, i10, C3125n.CREATOR);
                    break;
                case '\t':
                    iQ3 = b.q(parcel, i10);
                    break;
                case '\n':
                    jS = b.s(parcel, i10);
                    break;
                case 11:
                    zL = b.l(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        C3124m c3124m = new C3124m();
        c3124m.f36029a = strG;
        c3124m.f36030b = strG2;
        c3124m.f36031c = iQ;
        c3124m.f36032d = strG3;
        c3124m.f36033e = c3123l;
        c3124m.f36034f = iQ2;
        c3124m.f36035g = arrayListJ;
        c3124m.f36036h = iQ3;
        c3124m.f36037j = jS;
        c3124m.f36038k = zL;
        return c3124m;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3124m[i10];
    }
}
