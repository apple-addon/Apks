package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: renamed from: be.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3131u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        String strG6 = null;
        String strG7 = null;
        String strG8 = null;
        String strG9 = null;
        C3129s c3129s = null;
        long jS = 0;
        long jS2 = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = b.g(parcel, i10);
                    break;
                case 4:
                    jS = b.s(parcel, i10);
                    break;
                case 5:
                    strG3 = b.g(parcel, i10);
                    break;
                case 6:
                    strG4 = b.g(parcel, i10);
                    break;
                case 7:
                    strG5 = b.g(parcel, i10);
                    break;
                case '\b':
                    strG6 = b.g(parcel, i10);
                    break;
                case '\t':
                    strG7 = b.g(parcel, i10);
                    break;
                case '\n':
                    strG8 = b.g(parcel, i10);
                    break;
                case 11:
                    jS2 = b.s(parcel, i10);
                    break;
                case '\f':
                    strG9 = b.g(parcel, i10);
                    break;
                case '\r':
                    c3129s = (C3129s) b.f(parcel, i10, C3129s.CREATOR);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C3112a(strG, strG2, jS, strG3, strG4, strG5, strG6, strG7, strG8, jS2, strG9, c3129s);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3112a[i10];
    }
}
