package be;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9959G implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        boolean zM27996l = false;
        boolean zM27996l2 = false;
        boolean zM27996l3 = false;
        String strM27991g = null;
        String[] strArr = null;
        long jM28003s = 0;
        long jM28003s2 = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 3:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 4:
                    jM28003s2 = C21207b.m28003s(parcel, i10);
                    break;
                case 5:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 6:
                    int iM28004t = C21207b.m28004t(parcel, i10);
                    int iDataPosition = parcel.dataPosition();
                    if (iM28004t != 0) {
                        String[] strArrCreateStringArray = parcel.createStringArray();
                        parcel.setDataPosition(iDataPosition + iM28004t);
                        strArr = strArrCreateStringArray;
                    } else {
                        strArr = null;
                    }
                    break;
                case 7:
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                case '\b':
                    zM27996l3 = C21207b.m27996l(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C9980b(jM28003s, strM27991g, jM28003s2, zM27996l, strArr, zM27996l2, zM27996l3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9980b[i10];
    }
}
