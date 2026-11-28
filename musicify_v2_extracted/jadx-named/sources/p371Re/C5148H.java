package p371Re;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: Re.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5148H implements Parcelable.Creator<C5138F> {
    @Override // android.os.Parcelable.Creator
    public final C5138F createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        Bundle bundleM27985a = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            if (((char) i10) != 2) {
                C21207b.m28005u(parcel, i10);
            } else {
                bundleM27985a = C21207b.m27985a(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C5138F(bundleM27985a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C5138F[] newArray(int i10) {
        return new C5138F[i10];
    }
}
