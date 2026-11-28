package p247Le;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Le.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3503A implements Parcelable.Creator<C3529z> {
    @Override // android.os.Parcelable.Creator
    public final C3529z createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        C3527x c3527x = null;
        int iM28001q = 1;
        IBinder iBinderM28000p = null;
        IBinder iBinderM28000p2 = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 == 2) {
                c3527x = (C3527x) C21207b.m27990f(parcel, i10, C3527x.CREATOR);
            } else if (c10 == 3) {
                iBinderM28000p = C21207b.m28000p(parcel, i10);
            } else if (c10 != 4) {
                C21207b.m28005u(parcel, i10);
            } else {
                iBinderM28000p2 = C21207b.m28000p(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C3529z(iM28001q, c3527x, iBinderM28000p, iBinderM28000p2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C3529z[] newArray(int i10) {
        return new C3529z[i10];
    }
}
