package be;

import android.os.Parcel;
import android.os.Parcelable;
import ge.C18731a;
import p799oe.C21207b;

/* JADX INFO: renamed from: be.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9989f0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        C9996j c9996j = null;
        String strM27991g = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                c9996j = (C9996j) C21207b.m27990f(parcel, i10, C9996j.CREATOR);
            } else if (c10 != 3) {
                C21207b.m28005u(parcel, i10);
            } else {
                strM27991g = C21207b.m27991g(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C10007q(c9996j, C18731a.m24850a(strM27991g));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C10007q[i10];
    }
}
