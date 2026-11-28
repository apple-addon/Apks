package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: ze.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25879e0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        ArrayList arrayListM27994j = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                C21207b.m28005u(parcel, i10);
            } else {
                arrayListM27994j = C21207b.m27994j(parcel, i10, C25873b0.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C25877d0(arrayListM27994j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C25877d0[i10];
    }
}
