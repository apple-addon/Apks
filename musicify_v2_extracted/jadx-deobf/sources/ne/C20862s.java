package ne;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: ne.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20862s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        ArrayList arrayListM27994j = null;
        int iM28001q = 0;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 != 2) {
                C21207b.m28005u(parcel, i10);
            } else {
                arrayListM27994j = C21207b.m27994j(parcel, i10, C20852k.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C20859p(iM28001q, arrayListM27994j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C20859p[i10];
    }
}
