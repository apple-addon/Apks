package p206je;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C4609h0;
import p283ne.j0;
import p283ne.k0;
import p304oe.a;
import p441ve.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends a {
    public static final Parcelable.Creator<E> CREATOR = new F();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f61130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f61132d;

    public E(String str, v vVar, boolean z10, boolean z11) {
        this.f61129a = str;
        this.f61130b = vVar;
        this.f61131c = z10;
        this.f61132d = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 1, this.f61129a);
        v vVar = this.f61130b;
        if (vVar == null) {
            vVar = null;
        }
        C4609h0.m(parcel, 2, vVar);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f61131c ? 1 : 0);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f61132d ? 1 : 0);
        C4609h0.y(parcel, iX);
    }

    public E(String str, IBinder iBinder, boolean z10, boolean z11) {
        this.f61129a = str;
        v vVar = null;
        if (iBinder != null) {
            try {
                int i10 = u.f61169g;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                p441ve.a aVarF = (iInterfaceQueryLocalInterface instanceof k0 ? (k0) iInterfaceQueryLocalInterface : new j0(iBinder, "com.google.android.gms.common.internal.ICertData")).f();
                byte[] bArr = aVarF == null ? null : (byte[]) b.j1(aVarF);
                if (bArr != null) {
                    vVar = new v(bArr);
                }
            } catch (RemoteException unused) {
            }
        }
        this.f61130b = vVar;
        this.f61131c = z10;
        this.f61132d = z11;
    }
}
