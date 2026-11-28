package p146ge;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.exoplayer2.C;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4498s2;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
import p038be.C3115d;
import p038be.C3135y;
import p060ce.W;
import p206je.C5155b;
import p227ke.c;
import p245le.C5419y;
import p245le.InterfaceC5398c;
import p283ne.AbstractC5532g;
import p283ne.C5529d;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public C3115d f58744f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final CastDevice f58745g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final W f58746h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final HashMap f58747i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final long f58748j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Bundle f58749k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public I f58750l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public String f58751m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f58752n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f58753o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f58754p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public double f58755q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public C3135y f58756r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f58757s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f58758t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public String f58759u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public String f58760v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public Bundle f58761w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final HashMap f58762x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final C4993b f58742y0 = new C4993b("CastClientImpl", null);

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final Object f58743z0 = new Object();

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final Object f58741A0 = new Object();

    public J(Context context, Looper looper, C5529d c5529d, CastDevice castDevice, long j10, W w, Bundle bundle, C5419y c5419y, C5419y c5419y2) {
        super(context, looper, 10, c5529d, c5419y, c5419y2);
        this.f58745g0 = castDevice;
        this.f58746h0 = w;
        this.f58748j0 = j10;
        this.f58749k0 = bundle;
        this.f58747i0 = new HashMap();
        new AtomicLong(0L);
        this.f58762x0 = new HashMap();
        this.f58757s0 = -1;
        this.f58758t0 = -1;
        this.f58744f0 = null;
        this.f58751m0 = null;
        this.f58755q0 = 0.0d;
        I();
        this.f58752n0 = false;
        this.f58756r0 = null;
        I();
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
    public final void D(C5155b c5155b) {
        super.D(c5155b);
        K();
    }

    @Override // p283ne.AbstractC5527b
    public final void E(int i10, IBinder iBinder, Bundle bundle, int i11) {
        f58742y0.a("in onPostInitHandler; statusCode=%d", Integer.valueOf(i10));
        if (i10 == 0 || i10 == 2300) {
            this.f58753o0 = true;
            this.f58754p0 = true;
        }
        if (i10 == 2300) {
            Bundle bundle2 = new Bundle();
            this.f58761w0 = bundle2;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_APP_NO_LONGER_RUNNING", true);
            i10 = 0;
        }
        super.E(i10, iBinder, bundle, i11);
    }

    public final void I() {
        CastDevice castDevice = this.f58745g0;
        C5538m.i(castDevice, "device should not be null");
        D d10 = castDevice.f52757j;
        if (d10.a(C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) || !d10.a(4) || d10.a(1)) {
            return;
        }
        "Chromecast Audio".equals(castDevice.f52753e);
    }

    public final void J(int i10, long j10) {
        InterfaceC5398c interfaceC5398c;
        HashMap map = this.f58762x0;
        synchronized (map) {
            interfaceC5398c = (InterfaceC5398c) map.remove(Long.valueOf(j10));
        }
        if (interfaceC5398c != null) {
            interfaceC5398c.a(new Status(i10, null, null, null));
        }
    }

    public final void K() {
        f58742y0.a("removing all MessageReceivedCallbacks", new Object[0]);
        HashMap map = this.f58747i0;
        synchronized (map) {
            map.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p283ne.AbstractC5527b, ke.a.f
    public final void j() {
        Object[] objArr = {this.f58750l0, Boolean.valueOf(k())};
        C4993b c4993b = f58742y0;
        c4993b.a("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        I i10 = this.f58750l0;
        J j10 = null;
        this.f58750l0 = null;
        if (i10 != null) {
            J j11 = (J) i10.f58739f.getAndSet(null);
            if (j11 != null) {
                j11.f58757s0 = -1;
                j11.f58758t0 = -1;
                j11.f58744f0 = null;
                j11.f58751m0 = null;
                j11.f58755q0 = 0.0d;
                j11.I();
                j11.f58752n0 = false;
                j11.f58756r0 = null;
                j10 = j11;
            }
            if (j10 != null) {
                K();
                try {
                    try {
                        C5001j c5001j = (C5001j) z();
                        c cVarA = C4498s2.a();
                        Parcel parcelS = c5001j.s();
                        C4369c0.b(parcelS, cVarA);
                        c5001j.M3(parcelS, 1);
                    } catch (RemoteException | IllegalStateException unused) {
                        c4993b.b("Error while disconnecting the controller interface", new Object[0]);
                    }
                    return;
                } finally {
                    super.j();
                }
            }
        }
        c4993b.a("already disposed, so short-circuiting", new Object[0]);
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 12800000;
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
    public final Bundle w() {
        Bundle bundle = this.f58761w0;
        if (bundle == null) {
            return null;
        }
        this.f58761w0 = null;
        return bundle;
    }

    @Override // p283ne.AbstractC5527b
    public final Bundle x() {
        Bundle bundle = new Bundle();
        f58742y0.a("getRemoteService(): mLastApplicationId=%s, mLastSessionId=%s", this.f58759u0, this.f58760v0);
        CastDevice castDevice = this.f58745g0;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", this.f58748j0);
        Bundle bundle2 = this.f58749k0;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        I i10 = new I(this);
        this.f58750l0 = i10;
        bundle.putParcelable("listener", new BinderWrapper(i10));
        String str = this.f58759u0;
        if (str != null) {
            bundle.putString("last_application_id", str);
            String str2 = this.f58760v0;
            if (str2 != null) {
                bundle.putString("last_session_id", str2);
            }
        }
        return bundle;
    }
}
