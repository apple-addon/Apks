package de;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: de.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18117V implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 0;
        int iM28001q2 = 0;
        int iM28001q3 = 0;
        int iM28001q4 = 0;
        int iM28001q5 = 0;
        int iM28001q6 = 0;
        int iM28001q7 = 0;
        int iM28001q8 = 0;
        int iM28001q9 = 0;
        int iM28001q10 = 0;
        int iM28001q11 = 0;
        int iM28001q12 = 0;
        int iM28001q13 = 0;
        int iM28001q14 = 0;
        int iM28001q15 = 0;
        int iM28001q16 = 0;
        int iM28001q17 = 0;
        int iM28001q18 = 0;
        int iM28001q19 = 0;
        int iM28001q20 = 0;
        int iM28001q21 = 0;
        int iM28001q22 = 0;
        int iM28001q23 = 0;
        int iM28001q24 = 0;
        int iM28001q25 = 0;
        int iM28001q26 = 0;
        int iM28001q27 = 0;
        boolean zM27996l = false;
        boolean zM27996l2 = false;
        ArrayList<String> arrayListM27992h = null;
        int[] iArrM27987c = null;
        String strM27991g = null;
        IBinder iBinderM28000p = null;
        long jM28003s = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    arrayListM27992h = C21207b.m27992h(parcel, i10);
                    break;
                case 3:
                    iArrM27987c = C21207b.m27987c(parcel, i10);
                    break;
                case 4:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 5:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 6:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 7:
                    iM28001q2 = C21207b.m28001q(parcel, i10);
                    break;
                case '\b':
                    iM28001q3 = C21207b.m28001q(parcel, i10);
                    break;
                case '\t':
                    iM28001q4 = C21207b.m28001q(parcel, i10);
                    break;
                case '\n':
                    iM28001q5 = C21207b.m28001q(parcel, i10);
                    break;
                case 11:
                    iM28001q6 = C21207b.m28001q(parcel, i10);
                    break;
                case '\f':
                    iM28001q7 = C21207b.m28001q(parcel, i10);
                    break;
                case '\r':
                    iM28001q8 = C21207b.m28001q(parcel, i10);
                    break;
                case 14:
                    iM28001q9 = C21207b.m28001q(parcel, i10);
                    break;
                case 15:
                    iM28001q10 = C21207b.m28001q(parcel, i10);
                    break;
                case 16:
                    iM28001q11 = C21207b.m28001q(parcel, i10);
                    break;
                case 17:
                    iM28001q12 = C21207b.m28001q(parcel, i10);
                    break;
                case 18:
                    iM28001q13 = C21207b.m28001q(parcel, i10);
                    break;
                case 19:
                    iM28001q14 = C21207b.m28001q(parcel, i10);
                    break;
                case 20:
                    iM28001q15 = C21207b.m28001q(parcel, i10);
                    break;
                case 21:
                    iM28001q16 = C21207b.m28001q(parcel, i10);
                    break;
                case 22:
                    iM28001q17 = C21207b.m28001q(parcel, i10);
                    break;
                case 23:
                    iM28001q18 = C21207b.m28001q(parcel, i10);
                    break;
                case 24:
                    iM28001q19 = C21207b.m28001q(parcel, i10);
                    break;
                case 25:
                    iM28001q20 = C21207b.m28001q(parcel, i10);
                    break;
                case 26:
                    iM28001q21 = C21207b.m28001q(parcel, i10);
                    break;
                case 27:
                    iM28001q22 = C21207b.m28001q(parcel, i10);
                    break;
                case 28:
                    iM28001q23 = C21207b.m28001q(parcel, i10);
                    break;
                case 29:
                    iM28001q24 = C21207b.m28001q(parcel, i10);
                    break;
                case 30:
                    iM28001q25 = C21207b.m28001q(parcel, i10);
                    break;
                case 31:
                    iM28001q26 = C21207b.m28001q(parcel, i10);
                    break;
                case ' ':
                    iM28001q27 = C21207b.m28001q(parcel, i10);
                    break;
                case '!':
                    iBinderM28000p = C21207b.m28000p(parcel, i10);
                    break;
                case '\"':
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case '#':
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C18126g(arrayListM27992h, iArrM27987c, jM28003s, strM27991g, iM28001q, iM28001q2, iM28001q3, iM28001q4, iM28001q5, iM28001q6, iM28001q7, iM28001q8, iM28001q9, iM28001q10, iM28001q11, iM28001q12, iM28001q13, iM28001q14, iM28001q15, iM28001q16, iM28001q17, iM28001q18, iM28001q19, iM28001q20, iM28001q21, iM28001q22, iM28001q23, iM28001q24, iM28001q25, iM28001q26, iM28001q27, iBinderM28000p, zM27996l, zM27996l2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C18126g[i10];
    }
}
