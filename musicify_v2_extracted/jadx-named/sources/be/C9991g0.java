package be;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9991g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        String strM27991g2 = null;
        int iM28001q = 0;
        int iM28001q2 = 0;
        int iM28001q3 = 0;
        int iM28001q4 = 0;
        int iM28001q5 = 0;
        int iM28001q6 = 0;
        int iM28001q7 = 0;
        int iM28001q8 = 0;
        int iM28001q9 = 0;
        float fM27999o = 0.0f;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    fM27999o = C21207b.m27999o(parcel, i10);
                    break;
                case 3:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 4:
                    iM28001q2 = C21207b.m28001q(parcel, i10);
                    break;
                case 5:
                    iM28001q3 = C21207b.m28001q(parcel, i10);
                    break;
                case 6:
                    iM28001q4 = C21207b.m28001q(parcel, i10);
                    break;
                case 7:
                    iM28001q5 = C21207b.m28001q(parcel, i10);
                    break;
                case '\b':
                    iM28001q6 = C21207b.m28001q(parcel, i10);
                    break;
                case '\t':
                    iM28001q7 = C21207b.m28001q(parcel, i10);
                    break;
                case '\n':
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 11:
                    iM28001q8 = C21207b.m28001q(parcel, i10);
                    break;
                case '\f':
                    iM28001q9 = C21207b.m28001q(parcel, i10);
                    break;
                case '\r':
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C10008r(fM27999o, iM28001q, iM28001q2, iM28001q3, iM28001q4, iM28001q5, iM28001q6, iM28001q7, strM27991g, iM28001q8, iM28001q9, strM27991g2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10008r[i10];
    }
}
