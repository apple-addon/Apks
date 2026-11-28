package ie;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: ie.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19149d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        Intent intent = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                C21207b.m28005u(parcel, i10);
            } else {
                intent = (Intent) C21207b.m27990f(parcel, i10, Intent.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C19146a(intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C19146a[i10];
    }
}
