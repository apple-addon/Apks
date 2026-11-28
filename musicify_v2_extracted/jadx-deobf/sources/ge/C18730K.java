package ge;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import be.C9953A;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16863s2;
import je.C19514d;
import ke.C19922c;
import ne.AbstractC20844g;
import ne.C20838d;
import p750le.C20385y;

/* JADX INFO: renamed from: ge.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18730K extends AbstractC20844g {

    /* JADX INFO: renamed from: j0 */
    public static final C18732b f60321j0 = new C18732b("CastClientImplCxless", null);

    /* JADX INFO: renamed from: f0 */
    public final CastDevice f60322f0;

    /* JADX INFO: renamed from: g0 */
    public final long f60323g0;

    /* JADX INFO: renamed from: h0 */
    public final Bundle f60324h0;

    /* JADX INFO: renamed from: i0 */
    public final String f60325i0;

    public C18730K(Context context, Looper looper, C20838d c20838d, CastDevice castDevice, long j10, Bundle bundle, String str, C20385y c20385y, C20385y c20385y2) {
        super(context, looper, 10, c20838d, c20385y, c20385y2);
        this.f60322f0 = castDevice;
        this.f60323g0 = j10;
        this.f60324h0 = bundle;
        this.f60325i0 = str;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: A */
    public final String mo1500A() {
        return "com.google.android.gms.cast.internal.ICastDeviceController";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: B */
    public final String mo1501B() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: F */
    public final boolean mo1502F() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: j */
    public final void mo5455j() {
        try {
            try {
                C18740j c18740j = (C18740j) m27411z();
                C19922c c19922cM20649a = C16863s2.m20649a();
                Parcel parcelM20487s = c18740j.m20487s();
                C16717c0.m20495b(parcelM20487s, c19922cM20649a);
                c18740j.m20485M3(parcelM20487s, 1);
            } catch (RemoteException | IllegalStateException unused) {
                f60321j0.m24857b("Error while disconnecting the controller interface", new Object[0]);
            }
        } finally {
            super.mo5455j();
        }
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 19390000;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: s */
    public final /* synthetic */ IInterface mo1505s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        return iInterfaceQueryLocalInterface instanceof C18740j ? (C18740j) iInterfaceQueryLocalInterface : new C18740j(iBinder);
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: u */
    public final C19514d[] mo1796u() {
        return C9953A.f36454e;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: x */
    public final Bundle mo1506x() {
        Bundle bundle = new Bundle();
        f60321j0.m24856a("getRemoteService()", new Object[0]);
        CastDevice castDevice = this.f60322f0;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", this.f60323g0);
        bundle.putString("connectionless_client_record_id", this.f60325i0);
        Bundle bundle2 = this.f60324h0;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        return bundle;
    }
}
