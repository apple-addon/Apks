package p038be;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p265me.a;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        int iQ = 0;
        String strG = null;
        String strG2 = null;
        ArrayList<String> arrayListH = null;
        String strG3 = null;
        Uri uri = null;
        String strG4 = null;
        String strG5 = null;
        Boolean boolM = null;
        Boolean boolM2 = null;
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
                    b.j(parcel, i10, a.CREATOR);
                    break;
                case 5:
                    arrayListH = b.h(parcel, i10);
                    break;
                case 6:
                    strG3 = b.g(parcel, i10);
                    break;
                case 7:
                    uri = (Uri) b.f(parcel, i10, Uri.CREATOR);
                    break;
                case '\b':
                    strG4 = b.g(parcel, i10);
                    break;
                case '\t':
                    strG5 = b.g(parcel, i10);
                    break;
                case '\n':
                    boolM = b.m(parcel, i10);
                    break;
                case 11:
                    boolM2 = b.m(parcel, i10);
                    break;
                case '\f':
                    iQ = b.q(parcel, i10);
                    break;
                default:
                    b.u(parcel, i10);
                    break;
            }
        }
        b.k(parcel, iV);
        return new C3115d(strG, strG2, arrayListH, strG3, uri, strG4, strG5, boolM, boolM2, iQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3115d[i10];
    }
}
