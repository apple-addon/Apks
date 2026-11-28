package Xd;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        boolean zL = false;
        int iQ = 0;
        boolean zL2 = false;
        a.d dVar = null;
        a.C0278a c0278a = null;
        String strG = null;
        a.c cVar = null;
        a.b bVar = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    dVar = (a.d) p304oe.b.f(parcel, i10, a.d.CREATOR);
                    break;
                case 2:
                    c0278a = (a.C0278a) p304oe.b.f(parcel, i10, a.C0278a.CREATOR);
                    break;
                case 3:
                    strG = p304oe.b.g(parcel, i10);
                    break;
                case 4:
                    zL = p304oe.b.l(parcel, i10);
                    break;
                case 5:
                    iQ = p304oe.b.q(parcel, i10);
                    break;
                case 6:
                    cVar = (a.c) p304oe.b.f(parcel, i10, a.c.CREATOR);
                    break;
                case 7:
                    bVar = (a.b) p304oe.b.f(parcel, i10, a.b.CREATOR);
                    break;
                case '\b':
                    zL2 = p304oe.b.l(parcel, i10);
                    break;
                default:
                    p304oe.b.u(parcel, i10);
                    break;
            }
        }
        p304oe.b.k(parcel, iV);
        return new a(dVar, c0278a, strG, zL, iQ, cVar, bVar, zL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a[i10];
    }
}
