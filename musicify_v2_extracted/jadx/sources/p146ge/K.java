package p146ge;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4498s2;
import p038be.A;
import p206je.C5157d;
import p227ke.c;
import p245le.C5419y;
import p283ne.AbstractC5532g;
import p283ne.C5529d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends AbstractC5532g {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final C4993b f58763j0 = new C4993b("CastClientImplCxless", null);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CastDevice f58764f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final long f58765g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Bundle f58766h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final String f58767i0;

    public K(Context context, Looper looper, C5529d c5529d, CastDevice castDevice, long j10, Bundle bundle, String str, C5419y c5419y, C5419y c5419y2) {
        super(context, looper, 10, c5529d, c5419y, c5419y2);
        this.f58764f0 = castDevice;
        this.f58765g0 = j10;
        this.f58766h0 = bundle;
        this.f58767i0 = str;
    }

    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.cast.internal.ICastDeviceController";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // p283ne.AbstractC5527b
    public final boolean F() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p283ne.AbstractC5527b, ke.a.f
    public final void j() {
        try {
            try {
                C5001j c5001j = (C5001j) z();
                c cVarA = C4498s2.a();
                Parcel parcelS = c5001j.s();
                C4369c0.b(parcelS, cVarA);
                c5001j.M3(parcelS, 1);
            } catch (RemoteException | IllegalStateException unused) {
                f58763j0.b("Error while disconnecting the controller interface", new Object[0]);
            }
        } finally {
            super.j();
        }
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 19390000;
    }

    @Override // p283ne.AbstractC5527b
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        return iInterfaceQueryLocalInterface instanceof C5001j ? (C5001j) iInterfaceQueryLocalInterface : new C5001j(iBinder);
    }

    @Override // p283ne.AbstractC5527b
    public final C5157d[] u() {
        return A.f35899e;
    }

    @Override // p283ne.AbstractC5527b
    public final Bundle x() {
        Bundle bundle = new Bundle();
        f58763j0.a("getRemoteService()", new Object[0]);
        CastDevice castDevice = this.f58764f0;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", this.f58765g0);
        bundle.putString("connectionless_client_record_id", this.f58767i0);
        Bundle bundle2 = this.f58766h0;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        return bundle;
    }
}
