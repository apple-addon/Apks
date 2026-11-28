package ne;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import je.C19512b;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ne.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20812F extends AbstractC21206a {
    public static final Parcelable.Creator<C20812F> CREATOR = new C20813G();

    /* JADX INFO: renamed from: a */
    public final int f67561a;

    /* JADX INFO: renamed from: b */
    public final IBinder f67562b;

    /* JADX INFO: renamed from: c */
    public final C19512b f67563c;

    /* JADX INFO: renamed from: d */
    public final boolean f67564d;

    /* JADX INFO: renamed from: e */
    public final boolean f67565e;

    public C20812F(int i10, IBinder iBinder, C19512b c19512b, boolean z10, boolean z11) {
        this.f67561a = i10;
        this.f67562b = iBinder;
        this.f67563c = c19512b;
        this.f67564d = z10;
        this.f67565e = z11;
    }

    public final boolean equals(Object obj) {
        Object c20849i0;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20812F)) {
            return false;
        }
        C20812F c20812f = (C20812F) obj;
        if (!this.f67563c.equals(c20812f.f67563c)) {
            return false;
        }
        Object c20849i1 = null;
        IBinder iBinder = this.f67562b;
        if (iBinder == null) {
            c20849i0 = null;
        } else {
            int i10 = InterfaceC20848i.a.f67680f;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            c20849i0 = iInterfaceQueryLocalInterface instanceof InterfaceC20848i ? (InterfaceC20848i) iInterfaceQueryLocalInterface : new C20849i0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
        }
        IBinder iBinder2 = c20812f.f67562b;
        if (iBinder2 != null) {
            int i11 = InterfaceC20848i.a.f67680f;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            c20849i1 = iInterfaceQueryLocalInterface2 instanceof InterfaceC20848i ? (InterfaceC20848i) iInterfaceQueryLocalInterface2 : new C20849i0(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor");
        }
        return C20854l.m27418a(c20849i0, c20849i1);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f67561a);
        C17167h0.m21485m(parcel, 2, this.f67562b);
        C17167h0.m21490r(parcel, 3, this.f67563c, i10);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f67564d ? 1 : 0);
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(this.f67565e ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
