package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9972U implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        String strM27991g2 = null;
        C9998k c9998k = null;
        ArrayList arrayListM27994j = null;
        C10008r c10008r = null;
        String strM27991g3 = null;
        ArrayList arrayListM27994j2 = null;
        ArrayList arrayListM27994j3 = null;
        String strM27991g4 = null;
        C10009s c10009s = null;
        String strM27991g5 = null;
        String strM27991g6 = null;
        String strM27991g7 = null;
        String strM27991g8 = null;
        long jM28003s = 0;
        long jM28003s2 = 0;
        int iM28001q = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 3:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 4:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case 5:
                    c9998k = (C9998k) C21207b.m27990f(parcel, i10, C9998k.CREATOR);
                    break;
                case 6:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 7:
                    arrayListM27994j = C21207b.m27994j(parcel, i10, MediaTrack.CREATOR);
                    break;
                case '\b':
                    c10008r = (C10008r) C21207b.m27990f(parcel, i10, C10008r.CREATOR);
                    break;
                case '\t':
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case '\n':
                    arrayListM27994j2 = C21207b.m27994j(parcel, i10, C9980b.CREATOR);
                    break;
                case 11:
                    arrayListM27994j3 = C21207b.m27994j(parcel, i10, C9978a.CREATOR);
                    break;
                case '\f':
                    strM27991g4 = C21207b.m27991g(parcel, i10);
                    break;
                case '\r':
                    c10009s = (C10009s) C21207b.m27990f(parcel, i10, C10009s.CREATOR);
                    break;
                case 14:
                    jM28003s2 = C21207b.m28003s(parcel, i10);
                    break;
                case 15:
                    strM27991g5 = C21207b.m27991g(parcel, i10);
                    break;
                case 16:
                    strM27991g6 = C21207b.m27991g(parcel, i10);
                    break;
                case 17:
                    strM27991g7 = C21207b.m27991g(parcel, i10);
                    break;
                case 18:
                    strM27991g8 = C21207b.m27991g(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new MediaInfo(strM27991g, iM28001q, strM27991g2, c9998k, jM28003s, arrayListM27994j, c10008r, strM27991g3, arrayListM27994j2, arrayListM27994j3, strM27991g4, c10009s, jM28003s2, strM27991g5, strM27991g6, strM27991g7, strM27991g8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MediaInfo[i10];
    }
}
