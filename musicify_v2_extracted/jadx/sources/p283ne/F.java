package p283ne;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p206je.C5155b;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends a {
    public static final Parcelable.Creator<F> CREATOR = new G();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f65906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C5155b f65907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65909e;

    public F(int i10, IBinder iBinder, C5155b c5155b, boolean z10, boolean z11) {
        this.f65905a = i10;
        this.f65906b = iBinder;
        this.f65907c = c5155b;
        this.f65908d = z10;
        this.f65909e = z11;
    }

    public final boolean equals(Object obj) {
        Object i0Var;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        if (!this.f65907c.equals(f10.f65907c)) {
            return false;
        }
        Object i0Var2 = null;
        IBinder iBinder = this.f65906b;
        if (iBinder == null) {
            i0Var = null;
        } else {
            int i10 = InterfaceC5534i.a.f66022f;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            i0Var = iInterfaceQueryLocalInterface instanceof InterfaceC5534i ? (InterfaceC5534i) iInterfaceQueryLocalInterface : new i0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
        }
        IBinder iBinder2 = f10.f65906b;
        if (iBinder2 != null) {
            int i11 = InterfaceC5534i.a.f66022f;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            i0Var2 = iInterfaceQueryLocalInterface2 instanceof InterfaceC5534i ? (InterfaceC5534i) iInterfaceQueryLocalInterface2 : new i0(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor");
        }
        return C5537l.a(i0Var, i0Var2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f65905a);
        C4609h0.m(parcel, 2, this.f65906b);
        C4609h0.r(parcel, 3, this.f65907c, i10);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f65908d ? 1 : 0);
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(this.f65909e ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
