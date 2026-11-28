package Le;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends p304oe.a {
    public static final Parcelable.Creator<z> CREATOR = new A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f11730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pe.n f11731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f11732d;

    public z(int i10, x xVar, IBinder iBinder, IBinder iBinder2) {
        Pe.n lVar;
        this.f11729a = i10;
        this.f11730b = xVar;
        f dVar = null;
        if (iBinder == null) {
            lVar = null;
        } else {
            int i11 = Pe.m.f15425f;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
            lVar = iInterfaceQueryLocalInterface instanceof Pe.n ? (Pe.n) iInterfaceQueryLocalInterface : new Pe.l(iBinder, "com.google.android.gms.location.IDeviceOrientationListener");
        }
        this.f11731c = lVar;
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            dVar = iInterfaceQueryLocalInterface2 instanceof f ? (f) iInterfaceQueryLocalInterface2 : new d(iBinder2);
        }
        this.f11732d = dVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f11729a);
        C4609h0.r(parcel, 2, this.f11730b, i10);
        Pe.n nVar = this.f11731c;
        C4609h0.m(parcel, 3, nVar == null ? null : nVar.asBinder());
        f fVar = this.f11732d;
        C4609h0.m(parcel, 4, fVar != null ? fVar.asBinder() : null);
        C4609h0.y(parcel, iX);
    }
}
