package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: ze.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25853I implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        C25891m c25891m = null;
        C25893o c25893o = null;
        byte[] bArrM27986b = null;
        ArrayList arrayListM27994j = null;
        Double dValueOf = null;
        ArrayList arrayListM27994j2 = null;
        C25878e c25878e = null;
        Integer numM28002r = null;
        C25897s c25897s = null;
        String strM27991g = null;
        C25876d c25876d = null;
        String strM27991g2 = null;
        ResultReceiver resultReceiver = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    c25891m = (C25891m) C21207b.m27990f(parcel, i10, C25891m.CREATOR);
                    break;
                case 3:
                    c25893o = (C25893o) C21207b.m27990f(parcel, i10, C25893o.CREATOR);
                    break;
                case 4:
                    bArrM27986b = C21207b.m27986b(parcel, i10);
                    break;
                case 5:
                    arrayListM27994j = C21207b.m27994j(parcel, i10, C25890l.CREATOR);
                    break;
                case 6:
                    int iM28004t = C21207b.m28004t(parcel, i10);
                    if (iM28004t != 0) {
                        C21207b.m28008x(parcel, iM28004t, 8);
                        dValueOf = Double.valueOf(parcel.readDouble());
                    } else {
                        dValueOf = null;
                    }
                    break;
                case 7:
                    arrayListM27994j2 = C21207b.m27994j(parcel, i10, C25889k.CREATOR);
                    break;
                case '\b':
                    c25878e = (C25878e) C21207b.m27990f(parcel, i10, C25878e.CREATOR);
                    break;
                case '\t':
                    numM28002r = C21207b.m28002r(parcel, i10);
                    break;
                case '\n':
                    c25897s = (C25897s) C21207b.m27990f(parcel, i10, C25897s.CREATOR);
                    break;
                case 11:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case '\f':
                    c25876d = (C25876d) C21207b.m27990f(parcel, i10, C25876d.CREATOR);
                    break;
                case '\r':
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case 14:
                    resultReceiver = (ResultReceiver) C21207b.m27990f(parcel, i10, ResultReceiver.CREATOR);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C25888j(c25891m, c25893o, bArrM27986b, arrayListM27994j, dValueOf, arrayListM27994j2, c25878e, numM28002r, c25897s, strM27991g, c25876d, strM27991g2, resultReceiver);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C25888j[i10];
    }
}
