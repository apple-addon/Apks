package p519ze;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        C7092h c7092h = null;
        d0 d0Var = null;
        C7103t c7103t = null;
        i0 i0Var = null;
        C7107x c7107x = null;
        C7109z c7109z = null;
        f0 f0Var = null;
        C c10 = null;
        C7093i c7093i = null;
        G g10 = null;
        P p8 = null;
        E e10 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    c7092h = (C7092h) b.f(parcel, i10, C7092h.CREATOR);
                    break;
                case 3:
                    d0Var = (d0) b.f(parcel, i10, d0.CREATOR);
                    break;
                case 4:
                    c7103t = (C7103t) b.f(parcel, i10, C7103t.CREATOR);
                    break;
                case 5:
                    i0Var = (i0) b.f(parcel, i10, i0.CREATOR);
                    break;
                case 6:
                    c7107x = (C7107x) b.f(parcel, i10, C7107x.CREATOR);
                    break;
                case 7:
                    c7109z = (C7109z) b.f(parcel, i10, C7109z.CREATOR);
                    break;
                case '\b':
                    f0Var = (f0) b.f(parcel, i10, f0.CREATOR);
                    break;
                case '\t':
                    c10 = (C) b.f(parcel, i10, C.CREATOR);
                    break;
                case '\n':
                    c7093i = (C7093i) b.f(parcel, i10, C7093i.CREATOR);
                    break;
                case 11:
                    g10 = (G) b.f(parcel, i10, G.CREATOR);
                    break;
                case '\f':
                    p8 = (P) b.f(parcel, i10, P.CREATOR);
                    break;
                case '\r':
                    e10 = (E) b.f(parcel, i10, E.CREATOR);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C7088d(c7092h, d0Var, c7103t, i0Var, c7107x, c7109z, f0Var, c10, c7093i, g10, p8, e10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7088d[i10];
    }
}
