package p582ce;

import android.os.Parcel;
import android.os.Parcelable;
import be.C9992h;
import de.C18120a;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: ce.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10303T implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        boolean zM27996l = false;
        boolean zM27996l2 = false;
        boolean zM27996l3 = false;
        boolean zM27996l4 = false;
        boolean zM27996l5 = false;
        boolean zM27996l6 = false;
        boolean zM27996l7 = false;
        boolean zM27996l8 = false;
        boolean zM27996l9 = false;
        boolean zM27996l10 = false;
        String strM27991g = null;
        ArrayList<String> arrayListM27992h = null;
        C9992h c9992h = null;
        C18120a c18120a = null;
        ArrayList<String> arrayListM27992h2 = null;
        C10299O c10299o = null;
        C10301Q c10301q = null;
        double dM27998n = 0.0d;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 3:
                    arrayListM27992h = C21207b.m27992h(parcel, i10);
                    break;
                case 4:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 5:
                    c9992h = (C9992h) C21207b.m27990f(parcel, i10, C9992h.CREATOR);
                    break;
                case 6:
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                case 7:
                    c18120a = (C18120a) C21207b.m27990f(parcel, i10, C18120a.CREATOR);
                    break;
                case '\b':
                    zM27996l3 = C21207b.m27996l(parcel, i10);
                    break;
                case '\t':
                    dM27998n = C21207b.m27998n(parcel, i10);
                    break;
                case '\n':
                    zM27996l4 = C21207b.m27996l(parcel, i10);
                    break;
                case 11:
                    zM27996l5 = C21207b.m27996l(parcel, i10);
                    break;
                case '\f':
                    zM27996l6 = C21207b.m27996l(parcel, i10);
                    break;
                case '\r':
                    arrayListM27992h2 = C21207b.m27992h(parcel, i10);
                    break;
                case 14:
                    zM27996l7 = C21207b.m27996l(parcel, i10);
                    break;
                case 15:
                    C21207b.m28001q(parcel, i10);
                    break;
                case 16:
                    zM27996l8 = C21207b.m27996l(parcel, i10);
                    break;
                case 17:
                    c10299o = (C10299O) C21207b.m27990f(parcel, i10, C10299O.CREATOR);
                    break;
                case 18:
                    c10301q = (C10301Q) C21207b.m27990f(parcel, i10, C10301Q.CREATOR);
                    break;
                case 19:
                    zM27996l9 = C21207b.m27996l(parcel, i10);
                    break;
                case 20:
                    zM27996l10 = C21207b.m27996l(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C10310c(strM27991g, arrayListM27992h, zM27996l, c9992h, zM27996l2, c18120a, zM27996l3, dM27998n, zM27996l4, zM27996l5, zM27996l6, arrayListM27992h2, zM27996l7, zM27996l8, c10299o, c10301q, zM27996l9, zM27996l10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10310c[i10];
    }
}
