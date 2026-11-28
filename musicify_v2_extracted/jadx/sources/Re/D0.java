package Re;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0 f17219b;

    public D0(C0 c10, String str) {
        this.f17219b = c10;
        this.f17218a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C0 c10 = this.f17219b;
        if (iBinder == null) {
            C1947m0 c1947m0 = c10.f17206a.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.b("Install Referrer connection returned with null binder");
            return;
        }
        try {
            int i10 = com.google.android.gms.internal.measurement.W.f53626f;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            com.google.android.gms.internal.measurement.X z10 = iInterfaceQueryLocalInterface instanceof com.google.android.gms.internal.measurement.X ? (com.google.android.gms.internal.measurement.X) iInterfaceQueryLocalInterface : new com.google.android.gms.internal.measurement.Z(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            if (z10 == null) {
                C1947m0 c1947m1 = c10.f17206a.f17600j;
                R0.h(c1947m1);
                c1947m1.f17994j.b("Install Referrer Service implementation was not found");
            } else {
                C1947m0 c1947m2 = c10.f17206a.f17600j;
                R0.h(c1947m2);
                c1947m2.f17987H.b("Install Referrer Service connected");
                O0 o10 = c10.f17206a.f17601k;
                R0.h(o10);
                o10.r(new RunnableC2010z(this, z10, this));
            }
        } catch (RuntimeException e10) {
            C1947m0 c1947m3 = c10.f17206a.f17600j;
            R0.h(c1947m3);
            c1947m3.f17994j.a(e10, "Exception occurred while calling Install Referrer API");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C1947m0 c1947m0 = this.f17219b.f17206a.f17600j;
        R0.h(c1947m0);
        c1947m0.f17987H.b("Install Referrer Service disconnected");
    }
}
