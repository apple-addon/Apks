package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import ge.C18731a;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9974W implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        long jM28003s = 0;
        long jM28003s2 = 0;
        MediaInfo mediaInfo = null;
        C10002m c10002m = null;
        Boolean boolM27997m = null;
        long[] jArrM27989e = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        String strM27991g4 = null;
        String strM27991g5 = null;
        double dM27998n = 0.0d;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    mediaInfo = (MediaInfo) C21207b.m27990f(parcel, i10, MediaInfo.CREATOR);
                    break;
                case 3:
                    c10002m = (C10002m) C21207b.m27990f(parcel, i10, C10002m.CREATOR);
                    break;
                case 4:
                    boolM27997m = C21207b.m27997m(parcel, i10);
                    break;
                case 5:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 6:
                    dM27998n = C21207b.m27998n(parcel, i10);
                    break;
                case 7:
                    jArrM27989e = C21207b.m27989e(parcel, i10);
                    break;
                case '\b':
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case '\t':
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case '\n':
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case 11:
                    strM27991g4 = C21207b.m27991g(parcel, i10);
                    break;
                case '\f':
                    strM27991g5 = C21207b.m27991g(parcel, i10);
                    break;
                case '\r':
                    jM28003s2 = C21207b.m28003s(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C9996j(mediaInfo, c10002m, boolM27997m, jM28003s, dM27998n, jArrM27989e, C18731a.m24850a(strM27991g), strM27991g2, strM27991g3, strM27991g4, strM27991g5, jM28003s2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9996j[i10];
    }
}
