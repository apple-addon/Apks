package be;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10011u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        String strM27991g4 = null;
        String strM27991g5 = null;
        String strM27991g6 = null;
        String strM27991g7 = null;
        String strM27991g8 = null;
        String strM27991g9 = null;
        C10009s c10009s = null;
        long jM28003s = 0;
        long jM28003s2 = 0;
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
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 5:
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case 6:
                    strM27991g4 = C21207b.m27991g(parcel, i10);
                    break;
                case 7:
                    strM27991g5 = C21207b.m27991g(parcel, i10);
                    break;
                case '\b':
                    strM27991g6 = C21207b.m27991g(parcel, i10);
                    break;
                case '\t':
                    strM27991g7 = C21207b.m27991g(parcel, i10);
                    break;
                case '\n':
                    strM27991g8 = C21207b.m27991g(parcel, i10);
                    break;
                case 11:
                    jM28003s2 = C21207b.m28003s(parcel, i10);
                    break;
                case '\f':
                    strM27991g9 = C21207b.m27991g(parcel, i10);
                    break;
                case '\r':
                    c10009s = (C10009s) C21207b.m27990f(parcel, i10, C10009s.CREATOR);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C9978a(strM27991g, strM27991g2, jM28003s, strM27991g3, strM27991g4, strM27991g5, strM27991g6, strM27991g7, strM27991g8, jM28003s2, strM27991g9, c10009s);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9978a[i10];
    }
}
