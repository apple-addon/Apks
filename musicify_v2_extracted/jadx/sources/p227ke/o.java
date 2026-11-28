package p227ke;

import android.os.Parcel;
import android.os.Parcelable;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f62884a = new o();

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        if (parcel.readInt() != -204102970) {
            parcel.setDataPosition(iDataPosition - 4);
            return c.f62859d;
        }
        int iV = b.v(parcel);
        boolean zL = false;
        e eVar = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                eVar = (e) b.f(parcel, i10, e.CREATOR);
            } else if (c10 != 2) {
                b.u(parcel, i10);
            } else {
                zL = b.l(parcel, i10);
            }
        }
        b.k(parcel, iV);
        return new c(eVar, zL);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new c[i10];
    }
}
