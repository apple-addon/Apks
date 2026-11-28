package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Re.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5284h implements Parcelable.Creator<C5290i> {
    @Override // android.os.Parcelable.Creator
    public final C5290i createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        String strM27991g2 = null;
        C5295i4 c5295i4 = null;
        String strM27991g3 = null;
        C5143G c5143g = null;
        C5143G c5143g2 = null;
        C5143G c5143g3 = null;
        long jM28003s = 0;
        long jM28003s2 = 0;
        long jM28003s3 = 0;
        boolean zM27996l = false;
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
                    c5295i4 = (C5295i4) C21207b.m27990f(parcel, i10, C5295i4.CREATOR);
                    break;
                case 5:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 6:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 7:
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case '\b':
                    c5143g = (C5143G) C21207b.m27990f(parcel, i10, C5143G.CREATOR);
                    break;
                case '\t':
                    jM28003s2 = C21207b.m28003s(parcel, i10);
                    break;
                case '\n':
                    c5143g2 = (C5143G) C21207b.m27990f(parcel, i10, C5143G.CREATOR);
                    break;
                case 11:
                    jM28003s3 = C21207b.m28003s(parcel, i10);
                    break;
                case '\f':
                    c5143g3 = (C5143G) C21207b.m27990f(parcel, i10, C5143G.CREATOR);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C5290i(strM27991g, strM27991g2, c5295i4, jM28003s, zM27996l, strM27991g3, c5143g, jM28003s2, c5143g2, jM28003s3, c5143g3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C5290i[] newArray(int i10) {
        return new C5290i[i10];
    }
}
