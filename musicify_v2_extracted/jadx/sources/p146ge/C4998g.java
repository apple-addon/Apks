package p146ge;

import android.os.Parcel;
import android.os.Parcelable;
import p038be.C3115d;
import p038be.C3135y;
import p304oe.b;

/* JADX INFO: renamed from: ge.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4998g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        double dN = 0.0d;
        double dN2 = 0.0d;
        C3115d c3115d = null;
        C3135y c3135y = null;
        boolean zL = false;
        int iQ = 0;
        int iQ2 = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    dN = b.n(parcel, i10);
                    break;
                case 3:
                    zL = b.l(parcel, i10);
                    break;
                case 4:
                    iQ = b.q(parcel, i10);
                    break;
                case 5:
                    c3115d = (C3115d) b.f(parcel, i10, C3115d.CREATOR);
                    break;
                case 6:
                    iQ2 = b.q(parcel, i10);
                    break;
                case 7:
                    c3135y = (C3135y) b.f(parcel, i10, C3135y.CREATOR);
                    break;
                case '\b':
                    dN2 = b.n(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C4997f(dN, zL, iQ, c3115d, iQ2, c3135y, dN2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C4997f[i10];
    }
}
