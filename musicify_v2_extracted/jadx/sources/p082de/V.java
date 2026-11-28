package p082de;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        int iQ = 0;
        int iQ2 = 0;
        int iQ3 = 0;
        int iQ4 = 0;
        int iQ5 = 0;
        int iQ6 = 0;
        int iQ7 = 0;
        int iQ8 = 0;
        int iQ9 = 0;
        int iQ10 = 0;
        int iQ11 = 0;
        int iQ12 = 0;
        int iQ13 = 0;
        int iQ14 = 0;
        int iQ15 = 0;
        int iQ16 = 0;
        int iQ17 = 0;
        int iQ18 = 0;
        int iQ19 = 0;
        int iQ20 = 0;
        int iQ21 = 0;
        int iQ22 = 0;
        int iQ23 = 0;
        int iQ24 = 0;
        int iQ25 = 0;
        int iQ26 = 0;
        int iQ27 = 0;
        boolean zL = false;
        boolean zL2 = false;
        ArrayList<String> arrayListH = null;
        int[] iArrC = null;
        String strG = null;
        IBinder iBinderP = null;
        long jS = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    arrayListH = b.h(parcel, i10);
                    break;
                case 3:
                    iArrC = b.c(parcel, i10);
                    break;
                case 4:
                    jS = b.s(parcel, i10);
                    break;
                case 5:
                    strG = b.g(parcel, i10);
                    break;
                case 6:
                    iQ = b.q(parcel, i10);
                    break;
                case 7:
                    iQ2 = b.q(parcel, i10);
                    break;
                case '\b':
                    iQ3 = b.q(parcel, i10);
                    break;
                case '\t':
                    iQ4 = b.q(parcel, i10);
                    break;
                case '\n':
                    iQ5 = b.q(parcel, i10);
                    break;
                case 11:
                    iQ6 = b.q(parcel, i10);
                    break;
                case '\f':
                    iQ7 = b.q(parcel, i10);
                    break;
                case '\r':
                    iQ8 = b.q(parcel, i10);
                    break;
                case 14:
                    iQ9 = b.q(parcel, i10);
                    break;
                case 15:
                    iQ10 = b.q(parcel, i10);
                    break;
                case 16:
                    iQ11 = b.q(parcel, i10);
                    break;
                case 17:
                    iQ12 = b.q(parcel, i10);
                    break;
                case 18:
                    iQ13 = b.q(parcel, i10);
                    break;
                case 19:
                    iQ14 = b.q(parcel, i10);
                    break;
                case 20:
                    iQ15 = b.q(parcel, i10);
                    break;
                case 21:
                    iQ16 = b.q(parcel, i10);
                    break;
                case 22:
                    iQ17 = b.q(parcel, i10);
                    break;
                case 23:
                    iQ18 = b.q(parcel, i10);
                    break;
                case 24:
                    iQ19 = b.q(parcel, i10);
                    break;
                case 25:
                    iQ20 = b.q(parcel, i10);
                    break;
                case 26:
                    iQ21 = b.q(parcel, i10);
                    break;
                case 27:
                    iQ22 = b.q(parcel, i10);
                    break;
                case 28:
                    iQ23 = b.q(parcel, i10);
                    break;
                case 29:
                    iQ24 = b.q(parcel, i10);
                    break;
                case 30:
                    iQ25 = b.q(parcel, i10);
                    break;
                case 31:
                    iQ26 = b.q(parcel, i10);
                    break;
                case ' ':
                    iQ27 = b.q(parcel, i10);
                    break;
                case '!':
                    iBinderP = b.p(parcel, i10);
                    break;
                case '\"':
                    zL = b.l(parcel, i10);
                    break;
                case '#':
                    zL2 = b.l(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C4928g(arrayListH, iArrC, jS, strG, iQ, iQ2, iQ3, iQ4, iQ5, iQ6, iQ7, iQ8, iQ9, iQ10, iQ11, iQ12, iQ13, iQ14, iQ15, iQ16, iQ17, iQ18, iQ19, iQ20, iQ21, iQ22, iQ23, iQ24, iQ25, iQ26, iQ27, iBinderP, zL, zL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C4928g[i10];
    }
}
