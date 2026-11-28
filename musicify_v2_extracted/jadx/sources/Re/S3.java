package Re;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S3 implements Parcelable.Creator<k4> {
    @Override // android.os.Parcelable.Creator
    public final k4 createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        String strG6 = null;
        String strG7 = null;
        Boolean boolM = null;
        ArrayList<String> arrayListH = null;
        String strG8 = null;
        String strG9 = null;
        String strG10 = null;
        long jS = 0;
        long jS2 = 0;
        long jS3 = 0;
        long jS4 = 0;
        long jS5 = 0;
        long jS6 = 0;
        long jS7 = 0;
        boolean zL = true;
        boolean zL2 = true;
        boolean zL3 = false;
        int iQ = 0;
        boolean zL4 = false;
        boolean zL5 = false;
        int iQ2 = 0;
        int iQ3 = 0;
        long jS8 = -2147483648L;
        String strG11 = "";
        String strG12 = strG11;
        String strG13 = strG12;
        String strG14 = strG13;
        int iQ4 = 100;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = p304oe.b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = p304oe.b.g(parcel, i10);
                    break;
                case 4:
                    strG3 = p304oe.b.g(parcel, i10);
                    break;
                case 5:
                    strG4 = p304oe.b.g(parcel, i10);
                    break;
                case 6:
                    jS = p304oe.b.s(parcel, i10);
                    break;
                case 7:
                    jS2 = p304oe.b.s(parcel, i10);
                    break;
                case '\b':
                    strG5 = p304oe.b.g(parcel, i10);
                    break;
                case '\t':
                    zL = p304oe.b.l(parcel, i10);
                    break;
                case '\n':
                    zL3 = p304oe.b.l(parcel, i10);
                    break;
                case 11:
                    jS8 = p304oe.b.s(parcel, i10);
                    break;
                case '\f':
                    strG6 = p304oe.b.g(parcel, i10);
                    break;
                case '\r':
                case 17:
                case 20:
                case '!':
                default:
                    p304oe.b.u(parcel, i10);
                    break;
                case 14:
                    jS3 = p304oe.b.s(parcel, i10);
                    break;
                case 15:
                    iQ = p304oe.b.q(parcel, i10);
                    break;
                case 16:
                    zL2 = p304oe.b.l(parcel, i10);
                    break;
                case 18:
                    zL4 = p304oe.b.l(parcel, i10);
                    break;
                case 19:
                    strG7 = p304oe.b.g(parcel, i10);
                    break;
                case 21:
                    boolM = p304oe.b.m(parcel, i10);
                    break;
                case 22:
                    jS4 = p304oe.b.s(parcel, i10);
                    break;
                case 23:
                    arrayListH = p304oe.b.h(parcel, i10);
                    break;
                case 24:
                    strG8 = p304oe.b.g(parcel, i10);
                    break;
                case 25:
                    strG11 = p304oe.b.g(parcel, i10);
                    break;
                case 26:
                    strG12 = p304oe.b.g(parcel, i10);
                    break;
                case 27:
                    strG9 = p304oe.b.g(parcel, i10);
                    break;
                case 28:
                    zL5 = p304oe.b.l(parcel, i10);
                    break;
                case 29:
                    jS5 = p304oe.b.s(parcel, i10);
                    break;
                case 30:
                    iQ4 = p304oe.b.q(parcel, i10);
                    break;
                case 31:
                    strG13 = p304oe.b.g(parcel, i10);
                    break;
                case ' ':
                    iQ2 = p304oe.b.q(parcel, i10);
                    break;
                case '\"':
                    jS6 = p304oe.b.s(parcel, i10);
                    break;
                case '#':
                    strG10 = p304oe.b.g(parcel, i10);
                    break;
                case '$':
                    strG14 = p304oe.b.g(parcel, i10);
                    break;
                case '%':
                    jS7 = p304oe.b.s(parcel, i10);
                    break;
                case '&':
                    iQ3 = p304oe.b.q(parcel, i10);
                    break;
            }
        }
        p304oe.b.k(parcel, iV);
        return new k4(strG, strG2, strG3, strG4, jS, jS2, strG5, zL, zL3, jS8, strG6, jS3, iQ, zL2, zL4, strG7, boolM, jS4, arrayListH, strG8, strG11, strG12, strG9, zL5, jS5, iQ4, strG13, iQ2, jS6, strG10, strG14, jS7, iQ3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ k4[] newArray(int i10) {
        return new k4[i10];
    }
}
