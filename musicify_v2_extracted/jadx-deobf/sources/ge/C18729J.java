package ge;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import be.C10015y;
import be.C9984d;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16863s2;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
import je.C19512b;
import ke.C19922c;
import ne.AbstractC20844g;
import ne.C20838d;
import ne.C20856m;
import p582ce.C10306W;
import p750le.C20385y;
import p750le.InterfaceC20356c;

/* JADX INFO: renamed from: ge.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18729J extends AbstractC20844g {

    /* JADX INFO: renamed from: f0 */
    public C9984d f60302f0;

    /* JADX INFO: renamed from: g0 */
    public final CastDevice f60303g0;

    /* JADX INFO: renamed from: h0 */
    public final C10306W f60304h0;

    /* JADX INFO: renamed from: i0 */
    public final HashMap f60305i0;

    /* JADX INFO: renamed from: j0 */
    public final long f60306j0;

    /* JADX INFO: renamed from: k0 */
    public final Bundle f60307k0;

    /* JADX INFO: renamed from: l0 */
    public BinderC18728I f60308l0;

    /* JADX INFO: renamed from: m0 */
    public String f60309m0;

    /* JADX INFO: renamed from: n0 */
    public boolean f60310n0;

    /* JADX INFO: renamed from: o0 */
    public boolean f60311o0;

    /* JADX INFO: renamed from: p0 */
    public boolean f60312p0;

    /* JADX INFO: renamed from: q0 */
    public double f60313q0;

    /* JADX INFO: renamed from: r0 */
    public C10015y f60314r0;

    /* JADX INFO: renamed from: s0 */
    public int f60315s0;

    /* JADX INFO: renamed from: t0 */
    public int f60316t0;

    /* JADX INFO: renamed from: u0 */
    public String f60317u0;

    /* JADX INFO: renamed from: v0 */
    public String f60318v0;

    /* JADX INFO: renamed from: w0 */
    public Bundle f60319w0;

    /* JADX INFO: renamed from: x0 */
    public final HashMap f60320x0;

    /* JADX INFO: renamed from: y0 */
    public static final C18732b f60300y0 = new C18732b("CastClientImpl", null);

    /* JADX INFO: renamed from: z0 */
    public static final Object f60301z0 = new Object();

    /* JADX INFO: renamed from: A0 */
    public static final Object f60299A0 = new Object();

    public C18729J(Context context, Looper looper, C20838d c20838d, CastDevice castDevice, long j10, C10306W c10306w, Bundle bundle, C20385y c20385y, C20385y c20385y2) {
        super(context, looper, 10, c20838d, c20385y, c20385y2);
        this.f60303g0 = castDevice;
        this.f60304h0 = c10306w;
        this.f60306j0 = j10;
        this.f60307k0 = bundle;
        this.f60305i0 = new HashMap();
        new AtomicLong(0L);
        this.f60320x0 = new HashMap();
        this.f60315s0 = -1;
        this.f60316t0 = -1;
        this.f60302f0 = null;
        this.f60309m0 = null;
        this.f60313q0 = 0.0d;
        m24846I();
        this.f60310n0 = false;
        this.f60314r0 = null;
        m24846I();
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
    /* JADX INFO: renamed from: D */
    public final void mo24844D(C19512b c19512b) {
        super.mo24844D(c19512b);
        m24848K();
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: E */
    public final void mo24845E(int i10, IBinder iBinder, Bundle bundle, int i11) {
        f60300y0.m24856a("in onPostInitHandler; statusCode=%d", Integer.valueOf(i10));
        if (i10 == 0 || i10 == 2300) {
            this.f60311o0 = true;
            this.f60312p0 = true;
        }
        if (i10 == 2300) {
            Bundle bundle2 = new Bundle();
            this.f60319w0 = bundle2;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_APP_NO_LONGER_RUNNING", true);
            i10 = 0;
        }
        super.mo24845E(i10, iBinder, bundle, i11);
    }

    /* JADX INFO: renamed from: I */
    public final void m24846I() {
        CastDevice castDevice = this.f60303g0;
        C20856m.m27428i(castDevice, "device should not be null");
        C18723D c18723d = castDevice.f54189j;
        if (c18723d.m24841a(C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) || !c18723d.m24841a(4) || c18723d.m24841a(1)) {
            return;
        }
        "Chromecast Audio".equals(castDevice.f54185e);
    }

    /* JADX INFO: renamed from: J */
    public final void m24847J(int i10, long j10) {
        InterfaceC20356c interfaceC20356c;
        HashMap map = this.f60320x0;
        synchronized (map) {
            interfaceC20356c = (InterfaceC20356c) map.remove(Long.valueOf(j10));
        }
        if (interfaceC20356c != null) {
            interfaceC20356c.m26817a(new Status(i10, null, null, null));
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m24848K() {
        f60300y0.m24856a("removing all MessageReceivedCallbacks", new Object[0]);
        HashMap map = this.f60305i0;
        synchronized (map) {
            map.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: j */
    public final void mo5455j() {
        Object[] objArr = {this.f60308l0, Boolean.valueOf(m27402k())};
        C18732b c18732b = f60300y0;
        c18732b.m24856a("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        BinderC18728I binderC18728I = this.f60308l0;
        C18729J c18729j = null;
        this.f60308l0 = null;
        if (binderC18728I != null) {
            C18729J c18729j2 = (C18729J) binderC18728I.f60297f.getAndSet(null);
            if (c18729j2 != null) {
                c18729j2.f60315s0 = -1;
                c18729j2.f60316t0 = -1;
                c18729j2.f60302f0 = null;
                c18729j2.f60309m0 = null;
                c18729j2.f60313q0 = 0.0d;
                c18729j2.m24846I();
                c18729j2.f60310n0 = false;
                c18729j2.f60314r0 = null;
                c18729j = c18729j2;
            }
            if (c18729j != null) {
                m24848K();
                try {
                    try {
                        C18740j c18740j = (C18740j) m27411z();
                        C19922c c19922cM20649a = C16863s2.m20649a();
                        Parcel parcelM20487s = c18740j.m20487s();
                        C16717c0.m20495b(parcelM20487s, c19922cM20649a);
                        c18740j.m20485M3(parcelM20487s, 1);
                    } catch (RemoteException | IllegalStateException unused) {
                        c18732b.m24857b("Error while disconnecting the controller interface", new Object[0]);
                    }
                    return;
                } finally {
                    super.mo5455j();
                }
            }
        }
        c18732b.m24856a("already disposed, so short-circuiting", new Object[0]);
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 12800000;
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
    /* JADX INFO: renamed from: w */
    public final Bundle mo24849w() {
        Bundle bundle = this.f60319w0;
        if (bundle == null) {
            return null;
        }
        this.f60319w0 = null;
        return bundle;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: x */
    public final Bundle mo1506x() {
        Bundle bundle = new Bundle();
        f60300y0.m24856a("getRemoteService(): mLastApplicationId=%s, mLastSessionId=%s", this.f60317u0, this.f60318v0);
        CastDevice castDevice = this.f60303g0;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", this.f60306j0);
        Bundle bundle2 = this.f60307k0;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        BinderC18728I binderC18728I = new BinderC18728I(this);
        this.f60308l0 = binderC18728I;
        bundle.putParcelable("listener", new BinderWrapper(binderC18728I));
        String str = this.f60317u0;
        if (str != null) {
            bundle.putString("last_application_id", str);
            String str2 = this.f60318v0;
            if (str2 != null) {
                bundle.putString("last_session_id", str2);
            }
        }
        return bundle;
    }
}
