package p412Te;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p799oe.C21207b;

/* JADX INFO: renamed from: Te.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6454h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        ArrayList<String> arrayListM27992h = null;
        String strM27991g = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                arrayListM27992h = C21207b.m27992h(parcel, i10);
            } else if (c10 != 2) {
                C21207b.m28005u(parcel, i10);
            } else {
                strM27991g = C21207b.m27991g(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C6453g(strM27991g, arrayListM27992h);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C6453g[i10];
    }
}
