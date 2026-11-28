package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9979a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        MediaInfo mediaInfo = null;
        long[] jArrM27989e = null;
        String strM27991g = null;
        double dM27998n = 0.0d;
        double dM27998n2 = 0.0d;
        double dM27998n3 = 0.0d;
        int iM28001q = 0;
        boolean zM27996l = false;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    mediaInfo = (MediaInfo) C21207b.m27990f(parcel, i10, MediaInfo.CREATOR);
                    break;
                case 3:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 4:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 5:
                    dM27998n = C21207b.m27998n(parcel, i10);
                    break;
                case 6:
                    dM27998n2 = C21207b.m27998n(parcel, i10);
                    break;
                case 7:
                    dM27998n3 = C21207b.m27998n(parcel, i10);
                    break;
                case '\b':
                    jArrM27989e = C21207b.m27989e(parcel, i10);
                    break;
                case '\t':
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C10004n(mediaInfo, iM28001q, zM27996l, dM27998n, dM27998n2, dM27998n3, jArrM27989e, strM27991g);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10004n[i10];
    }
}
