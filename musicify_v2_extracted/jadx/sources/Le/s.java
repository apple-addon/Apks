package Le;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends p304oe.a {
    public static final Parcelable.Creator<s> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f11715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pe.t f11716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PendingIntent f11717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pe.q f11718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f11719f;

    public s(int i10, q qVar, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, IBinder iBinder3) {
        Pe.t rVar;
        Pe.q oVar;
        this.f11714a = i10;
        this.f11715b = qVar;
        f dVar = null;
        if (iBinder == null) {
            rVar = null;
        } else {
            int i11 = Pe.s.f15427f;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            rVar = iInterfaceQueryLocalInterface instanceof Pe.t ? (Pe.t) iInterfaceQueryLocalInterface : new Pe.r(iBinder, "com.google.android.gms.location.ILocationListener");
        }
        this.f11716c = rVar;
        this.f11717d = pendingIntent;
        if (iBinder2 == null) {
            oVar = null;
        } else {
            int i12 = Pe.p.f15426f;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            oVar = iInterfaceQueryLocalInterface2 instanceof Pe.q ? (Pe.q) iInterfaceQueryLocalInterface2 : new Pe.o(iBinder2, "com.google.android.gms.location.ILocationCallback");
        }
        this.f11718e = oVar;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            dVar = iInterfaceQueryLocalInterface3 instanceof f ? (f) iInterfaceQueryLocalInterface3 : new d(iBinder3);
        }
        this.f11719f = dVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f11714a);
        C4609h0.r(parcel, 2, this.f11715b, i10);
        Pe.t tVar = this.f11716c;
        C4609h0.m(parcel, 3, tVar == null ? null : tVar.asBinder());
        C4609h0.r(parcel, 4, this.f11717d, i10);
        Pe.q qVar = this.f11718e;
        C4609h0.m(parcel, 5, qVar == null ? null : qVar.asBinder());
        f fVar = this.f11719f;
        C4609h0.m(parcel, 6, fVar != null ? fVar.asBinder() : null);
        C4609h0.y(parcel, iX);
    }
}
