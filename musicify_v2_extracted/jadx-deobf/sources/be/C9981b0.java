package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9981b0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        MediaInfo mediaInfo = null;
        long[] jArrM27989e = null;
        String strM27991g = null;
        ArrayList arrayListM27994j = null;
        C9982c c9982c = null;
        C10010t c10010t = null;
        C9994i c9994i = null;
        C10002m c10002m = null;
        int iM28001q = 0;
        int iM28001q2 = 0;
        int iM28001q3 = 0;
        boolean zM27996l = false;
        int iM28001q4 = 0;
        int iM28001q5 = 0;
        int iM28001q6 = 0;
        boolean zM27996l2 = false;
        double dM27998n = 0.0d;
        double dM27998n2 = 0.0d;
        long jM28003s = 0;
        long jM28003s2 = 0;
        long jM28003s3 = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    mediaInfo = (MediaInfo) C21207b.m27990f(parcel, i10, MediaInfo.CREATOR);
                    break;
                case 3:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 4:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 5:
                    dM27998n = C21207b.m27998n(parcel, i10);
                    break;
                case 6:
                    iM28001q2 = C21207b.m28001q(parcel, i10);
                    break;
                case 7:
                    iM28001q3 = C21207b.m28001q(parcel, i10);
                    break;
                case '\b':
                    jM28003s2 = C21207b.m28003s(parcel, i10);
                    break;
                case '\t':
                    jM28003s3 = C21207b.m28003s(parcel, i10);
                    break;
                case '\n':
                    dM27998n2 = C21207b.m27998n(parcel, i10);
                    break;
                case 11:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case '\f':
                    jArrM27989e = C21207b.m27989e(parcel, i10);
                    break;
                case '\r':
                    iM28001q4 = C21207b.m28001q(parcel, i10);
                    break;
                case 14:
                    iM28001q5 = C21207b.m28001q(parcel, i10);
                    break;
                case 15:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 16:
                    iM28001q6 = C21207b.m28001q(parcel, i10);
                    break;
                case 17:
                    arrayListM27994j = C21207b.m27994j(parcel, i10, C10004n.CREATOR);
                    break;
                case 18:
                    zM27996l2 = C21207b.m27996l(parcel, i10);
                    break;
                case 19:
                    c9982c = (C9982c) C21207b.m27990f(parcel, i10, C9982c.CREATOR);
                    break;
                case 20:
                    c10010t = (C10010t) C21207b.m27990f(parcel, i10, C10010t.CREATOR);
                    break;
                case 21:
                    c9994i = (C9994i) C21207b.m27990f(parcel, i10, C9994i.CREATOR);
                    break;
                case 22:
                    c10002m = (C10002m) C21207b.m27990f(parcel, i10, C10002m.CREATOR);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C10006p(mediaInfo, jM28003s, iM28001q, dM27998n, iM28001q2, iM28001q3, jM28003s2, jM28003s3, dM27998n2, zM27996l, jArrM27989e, iM28001q4, iM28001q5, strM27991g, iM28001q6, arrayListM27994j, zM27996l2, c9982c, c10010t, c9994i, c10002m);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10006p[i10];
    }
}
