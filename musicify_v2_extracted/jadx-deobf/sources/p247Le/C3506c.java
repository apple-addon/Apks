package p247Le;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p799oe.C21207b;

/* JADX INFO: renamed from: Le.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3506c implements Parcelable.Creator<C3505b> {
    @Override // android.os.Parcelable.Creator
    public final C3505b createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        Status status = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                C21207b.m28005u(parcel, i10);
            } else {
                status = (Status) C21207b.m27990f(parcel, i10, Status.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C3505b(status);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C3505b[] newArray(int i10) {
        return new C3505b[i10];
    }
}
