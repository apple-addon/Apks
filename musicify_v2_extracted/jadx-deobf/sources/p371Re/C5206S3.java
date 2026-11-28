package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: Re.S3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5206S3 implements Parcelable.Creator<C5307k4> {
    @Override // android.os.Parcelable.Creator
    public final C5307k4 createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        String strM27991g4 = null;
        String strM27991g5 = null;
        String strM27991g6 = null;
        String strM27991g7 = null;
        Boolean boolM27997m = null;
        ArrayList<String> arrayListM27992h = null;
        String strM27991g8 = null;
        String strM27991g9 = null;
        String strM27991g10 = null;
        long jM28003s = 0;
        long jM28003s2 = 0;
        long jM28003s3 = 0;
        long jM28003s4 = 0;
        long jM28003s5 = 0;
        long jM28003s6 = 0;
        long jM28003s7 = 0;
        boolean zM27996l = true;
        boolean zM27996l2 = true;
        boolean zM27996l3 = false;
        int iM28001q = 0;
        boolean zM27996l4 = false;
        boolean zM27996l5 = false;
        int iM28001q2 = 0;
        int iM28001q3 = 0;
        long jM28003s8 = -2147483648L;
        String strM27991g11 = "";
        String strM27991g12 = strM27991g11;
        String strM27991g13 = strM27991g12;
        String strM27991g14 = strM27991g13;
        int iM28001q4 = 100;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 3:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case 4:
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case 5:
                    strM27991g4 = C21207b.m27991g(parcel, i10);
                    break;
                case 6:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 7:
                    jM28003s2 = C21207b.m28003s(parcel, i10);
                    break;
                case '\b':
                    strM27991g5 = C21207b.m27991g(parcel, i10);
                    break;
                case '\t':
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case '\n':
                    zM27996l3 = C21207b.m27996l(parcel, i10);
                    break;
                case 11:
                    jM28003s8 = C21207b.m28003s(parcel, i10);
                    break;
                case '\f':
                    strM27991g6 = C21207b.m27991g(parcel, i10);
                    break;
                case '\r':
                case 17:
                case 20:
                case '!':
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
                case 14:
                    jM28003s3 = C21207b.m28003s(parcel, i10);
                    break;
                case 15:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 16:
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                case 18:
                    zM27996l4 = C21207b.m27996l(parcel, i10);
                    break;
                case 19:
                    strM27991g7 = C21207b.m27991g(parcel, i10);
                    break;
                case 21:
                    boolM27997m = C21207b.m27997m(parcel, i10);
                    break;
                case 22:
                    jM28003s4 = C21207b.m28003s(parcel, i10);
                    break;
                case 23:
                    arrayListM27992h = C21207b.m27992h(parcel, i10);
                    break;
                case 24:
                    strM27991g8 = C21207b.m27991g(parcel, i10);
                    break;
                case 25:
                    strM27991g11 = C21207b.m27991g(parcel, i10);
                    break;
                case 26:
                    strM27991g12 = C21207b.m27991g(parcel, i10);
                    break;
                case 27:
                    strM27991g9 = C21207b.m27991g(parcel, i10);
                    break;
                case 28:
                    zM27996l5 = C21207b.m27996l(parcel, i10);
                    break;
                case 29:
                    jM28003s5 = C21207b.m28003s(parcel, i10);
                    break;
                case 30:
                    iM28001q4 = C21207b.m28001q(parcel, i10);
                    break;
                case 31:
                    strM27991g13 = C21207b.m27991g(parcel, i10);
                    break;
                case ' ':
                    iM28001q2 = C21207b.m28001q(parcel, i10);
                    break;
                case '\"':
                    jM28003s6 = C21207b.m28003s(parcel, i10);
                    break;
                case '#':
                    strM27991g10 = C21207b.m27991g(parcel, i10);
                    break;
                case '$':
                    strM27991g14 = C21207b.m27991g(parcel, i10);
                    break;
                case '%':
                    jM28003s7 = C21207b.m28003s(parcel, i10);
                    break;
                case '&':
                    iM28001q3 = C21207b.m28001q(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C5307k4(strM27991g, strM27991g2, strM27991g3, strM27991g4, jM28003s, jM28003s2, strM27991g5, zM27996l, zM27996l3, jM28003s8, strM27991g6, jM28003s3, iM28001q, zM27996l2, zM27996l4, strM27991g7, boolM27997m, jM28003s4, arrayListM27992h, strM27991g8, strM27991g11, strM27991g12, strM27991g9, zM27996l5, jM28003s5, iM28001q4, strM27991g13, iM28001q2, jM28003s6, strM27991g10, strM27991g14, jM28003s7, iM28001q3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C5307k4[] newArray(int i10) {
        return new C5307k4[i10];
    }
}
