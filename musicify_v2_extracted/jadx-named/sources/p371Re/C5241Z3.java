package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: Re.Z3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5241Z3 implements Parcelable.Creator<C5226W3> {
    @Override // android.os.Parcelable.Creator
    public final C5226W3 createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        ArrayList arrayListM27994j = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                C21207b.m28005u(parcel, i10);
            } else {
                arrayListM27994j = C21207b.m27994j(parcel, i10, C5201R3.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C5226W3(arrayListM27994j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C5226W3[] newArray(int i10) {
        return new C5226W3[i10];
    }
}
