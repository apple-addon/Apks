package Re;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Re.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1921h implements Parcelable.Creator<C1926i> {
    @Override // android.os.Parcelable.Creator
    public final C1926i createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        String strG = null;
        String strG2 = null;
        i4 i4Var = null;
        String strG3 = null;
        G g10 = null;
        G g11 = null;
        G g12 = null;
        long jS = 0;
        long jS2 = 0;
        long jS3 = 0;
        boolean zL = false;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = p304oe.b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = p304oe.b.g(parcel, i10);
                    break;
                case 4:
                    i4Var = (i4) p304oe.b.f(parcel, i10, i4.CREATOR);
                    break;
                case 5:
                    jS = p304oe.b.s(parcel, i10);
                    break;
                case 6:
                    zL = p304oe.b.l(parcel, i10);
                    break;
                case 7:
                    strG3 = p304oe.b.g(parcel, i10);
                    break;
                case '\b':
                    g10 = (G) p304oe.b.f(parcel, i10, G.CREATOR);
                    break;
                case '\t':
                    jS2 = p304oe.b.s(parcel, i10);
                    break;
                case '\n':
                    g11 = (G) p304oe.b.f(parcel, i10, G.CREATOR);
                    break;
                case 11:
                    jS3 = p304oe.b.s(parcel, i10);
                    break;
                case '\f':
                    g12 = (G) p304oe.b.f(parcel, i10, G.CREATOR);
                    break;
                default:
                    p304oe.b.u(parcel, i10);
                    break;
            }
        }
        p304oe.b.k(parcel, iV);
        return new C1926i(strG, strG2, i4Var, jS, zL, strG3, g10, jS2, g11, jS3, g12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C1926i[] newArray(int i10) {
        return new C1926i[i10];
    }
}
