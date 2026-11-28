package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: ze.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25868Y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        C25884h c25884h = null;
        C25877d0 c25877d0 = null;
        C25898t c25898t = null;
        C25887i0 c25887i0 = null;
        C25902x c25902x = null;
        C25904z c25904z = null;
        C25881f0 c25881f0 = null;
        C25847C c25847c = null;
        C25886i c25886i = null;
        C25851G c25851g = null;
        C25860P c25860p = null;
        C25849E c25849e = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    c25884h = (C25884h) C21207b.m27990f(parcel, i10, C25884h.CREATOR);
                    break;
                case 3:
                    c25877d0 = (C25877d0) C21207b.m27990f(parcel, i10, C25877d0.CREATOR);
                    break;
                case 4:
                    c25898t = (C25898t) C21207b.m27990f(parcel, i10, C25898t.CREATOR);
                    break;
                case 5:
                    c25887i0 = (C25887i0) C21207b.m27990f(parcel, i10, C25887i0.CREATOR);
                    break;
                case 6:
                    c25902x = (C25902x) C21207b.m27990f(parcel, i10, C25902x.CREATOR);
                    break;
                case 7:
                    c25904z = (C25904z) C21207b.m27990f(parcel, i10, C25904z.CREATOR);
                    break;
                case '\b':
                    c25881f0 = (C25881f0) C21207b.m27990f(parcel, i10, C25881f0.CREATOR);
                    break;
                case '\t':
                    c25847c = (C25847C) C21207b.m27990f(parcel, i10, C25847C.CREATOR);
                    break;
                case '\n':
                    c25886i = (C25886i) C21207b.m27990f(parcel, i10, C25886i.CREATOR);
                    break;
                case 11:
                    c25851g = (C25851G) C21207b.m27990f(parcel, i10, C25851G.CREATOR);
                    break;
                case '\f':
                    c25860p = (C25860P) C21207b.m27990f(parcel, i10, C25860P.CREATOR);
                    break;
                case '\r':
                    c25849e = (C25849E) C21207b.m27990f(parcel, i10, C25849E.CREATOR);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C25876d(c25884h, c25877d0, c25898t, c25887i0, c25902x, c25904z, c25881f0, c25847c, c25886i, c25851g, c25860p, c25849e);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C25876d[i10];
    }
}
