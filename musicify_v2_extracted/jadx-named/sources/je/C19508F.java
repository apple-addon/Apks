package je;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: je.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19508F implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        boolean zM27996l = false;
        String strM27991g = null;
        IBinder iBinderM28000p = null;
        boolean zM27996l2 = false;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 == 2) {
                iBinderM28000p = C21207b.m28000p(parcel, i10);
            } else if (c10 == 3) {
                zM27996l = C21207b.m27996l(parcel, i10);
            } else if (c10 != 4) {
                C21207b.m28005u(parcel, i10);
            } else {
                zM27996l2 = C21207b.m27996l(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C19507E(strM27991g, iBinderM28000p, zM27996l, zM27996l2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C19507E[i10];
    }
}
