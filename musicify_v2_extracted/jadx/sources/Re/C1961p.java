package Re;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Re.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1961p implements Parcelable.Creator<C1946m> {
    @Override // android.os.Parcelable.Creator
    public final C1946m createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        Bundle bundleA = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                p304oe.b.u(parcel, i10);
            } else {
                bundleA = p304oe.b.a(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new C1946m(bundleA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C1946m[] newArray(int i10) {
        return new C1946m[i10];
    }
}
