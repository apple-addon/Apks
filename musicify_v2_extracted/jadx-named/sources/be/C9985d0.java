package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaTrack;
import ge.C18731a;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9985d0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        String strM27991g4 = null;
        String strM27991g5 = null;
        ArrayList<String> arrayListM27992h = null;
        int iM28001q = 0;
        int iM28001q2 = 0;
        long jM28003s = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 3:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 4:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case 5:
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case 6:
                    strM27991g4 = C21207b.m27991g(parcel, i10);
                    break;
                case 7:
                    strM27991g5 = C21207b.m27991g(parcel, i10);
                    break;
                case '\b':
                    iM28001q2 = C21207b.m28001q(parcel, i10);
                    break;
                case '\t':
                    arrayListM27992h = C21207b.m27992h(parcel, i10);
                    break;
                case '\n':
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new MediaTrack(jM28003s, iM28001q, strM27991g2, strM27991g3, strM27991g4, strM27991g5, iM28001q2, arrayListM27992h, C18731a.m24850a(strM27991g));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MediaTrack[i10];
    }
}
