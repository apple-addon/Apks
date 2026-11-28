package ne;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import je.C19512b;
import p799oe.C21207b;

/* JADX INFO: renamed from: ne.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20813G implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        int iM28001q = 0;
        boolean zM27996l = false;
        boolean zM27996l2 = false;
        IBinder iBinderM28000p = null;
        C19512b c19512b = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 == 2) {
                iBinderM28000p = C21207b.m28000p(parcel, i10);
            } else if (c10 == 3) {
                c19512b = (C19512b) C21207b.m27990f(parcel, i10, C19512b.CREATOR);
            } else if (c10 == 4) {
                zM27996l = C21207b.m27996l(parcel, i10);
            } else if (c10 != 5) {
                C21207b.m28005u(parcel, i10);
            } else {
                zM27996l2 = C21207b.m27996l(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C20812F(iM28001q, iBinderM28000p, c19512b, zM27996l, zM27996l2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C20812F[i10];
    }
}
