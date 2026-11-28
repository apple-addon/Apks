package be;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9977Z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 0;
        long jM28003s = 0;
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        C10000l c10000l = null;
        ArrayList arrayListM27994j = null;
        int iM28001q2 = 0;
        int iM28001q3 = 0;
        boolean zM27996l = false;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 3:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case 4:
                    iM28001q = C21207b.m28001q(parcel, i10);
                    break;
                case 5:
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case 6:
                    c10000l = (C10000l) C21207b.m27990f(parcel, i10, C10000l.CREATOR);
                    break;
                case 7:
                    iM28001q2 = C21207b.m28001q(parcel, i10);
                    break;
                case '\b':
                    arrayListM27994j = C21207b.m27994j(parcel, i10, C10004n.CREATOR);
                    break;
                case '\t':
                    iM28001q3 = C21207b.m28001q(parcel, i10);
                    break;
                case '\n':
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 11:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        C10002m c10002m = new C10002m();
        c10002m.f36588a = strM27991g;
        c10002m.f36589b = strM27991g2;
        c10002m.f36590c = iM28001q;
        c10002m.f36591d = strM27991g3;
        c10002m.f36592e = c10000l;
        c10002m.f36593f = iM28001q2;
        c10002m.f36594g = arrayListM27994j;
        c10002m.f36595h = iM28001q3;
        c10002m.f36596j = jM28003s;
        c10002m.f36597k = zM27996l;
        return c10002m;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10002m[i10];
    }
}
