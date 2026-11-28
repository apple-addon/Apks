package p247Le;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p329Pe.BinderC4629m;
import p329Pe.C4628l;
import p329Pe.InterfaceC4630n;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Le.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3529z extends AbstractC21206a {
    public static final Parcelable.Creator<C3529z> CREATOR = new C3503A();

    /* JADX INFO: renamed from: a */
    public final int f11865a;

    /* JADX INFO: renamed from: b */
    public final C3527x f11866b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4630n f11867c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC3509f f11868d;

    public C3529z(int i10, C3527x c3527x, IBinder iBinder, IBinder iBinder2) {
        InterfaceC4630n c4628l;
        this.f11865a = i10;
        this.f11866b = c3527x;
        InterfaceC3509f c3507d = null;
        if (iBinder == null) {
            c4628l = null;
        } else {
            int i11 = BinderC4629m.f15616f;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
            c4628l = iInterfaceQueryLocalInterface instanceof InterfaceC4630n ? (InterfaceC4630n) iInterfaceQueryLocalInterface : new C4628l(iBinder, "com.google.android.gms.location.IDeviceOrientationListener");
        }
        this.f11867c = c4628l;
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            c3507d = iInterfaceQueryLocalInterface2 instanceof InterfaceC3509f ? (InterfaceC3509f) iInterfaceQueryLocalInterface2 : new C3507d(iBinder2);
        }
        this.f11868d = c3507d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f11865a);
        C17167h0.m21490r(parcel, 2, this.f11866b, i10);
        InterfaceC4630n interfaceC4630n = this.f11867c;
        C17167h0.m21485m(parcel, 3, interfaceC4630n == null ? null : interfaceC4630n.asBinder());
        InterfaceC3509f interfaceC3509f = this.f11868d;
        C17167h0.m21485m(parcel, 4, interfaceC3509f != null ? interfaceC3509f.asBinder() : null);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
