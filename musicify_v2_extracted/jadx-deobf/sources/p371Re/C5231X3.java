package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: Re.X3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5231X3 implements Parcelable.Creator<C5216U3> {
    @Override // android.os.Parcelable.Creator
    public final C5216U3 createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        ArrayList<Integer> arrayListM27988d = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                C21207b.m28005u(parcel, i10);
            } else {
                arrayListM27988d = C21207b.m27988d(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C5216U3(arrayListM27988d);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C5216U3[] newArray(int i10) {
        return new C5216U3[i10];
    }
}
