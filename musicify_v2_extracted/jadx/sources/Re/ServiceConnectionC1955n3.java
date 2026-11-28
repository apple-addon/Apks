package Re;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import p206je.C5155b;
import p283ne.AbstractC5527b;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC1955n3 implements ServiceConnection, AbstractC5527b.a, AbstractC5527b.InterfaceC0779b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f18014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile C1922h0 f18015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K2 f18016c;

    public ServiceConnectionC1955n3(K2 k10) {
        this.f18016c = k10;
    }

    @Override // p283ne.AbstractC5527b.a
    public final void A(int i10) {
        C5538m.d("MeasurementServiceConnection.onConnectionSuspended");
        K2 k10 = this.f18016c;
        k10.j().f17997y.b("Service connection suspended");
        k10.k().r(new RunnableC1970q3(this));
    }

    @Override // p283ne.AbstractC5527b.a
    public final void a(Bundle bundle) {
        C5538m.d("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                C5538m.h(this.f18015b);
                this.f18016c.k().r(new T1(this, 1, this.f18015b.z()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f18015b = null;
                this.f18014a = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C5538m.d("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f18014a = false;
                this.f18016c.j().f17991f.b("Service connected with null binder");
                return;
            }
            U w = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    w = iInterfaceQueryLocalInterface instanceof U ? (U) iInterfaceQueryLocalInterface : new W(iBinder);
                    this.f18016c.j().f17987H.b("Bound to IMeasurementService interface");
                } else {
                    this.f18016c.j().f17991f.a(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                this.f18016c.j().f17991f.b("Service connect failed to get IMeasurementService");
            }
            if (w == null) {
                this.f18014a = false;
                try {
                    p364re.a aVarB = p364re.a.b();
                    K2 k10 = this.f18016c;
                    aVarB.c(k10.f18141a.f17583a, k10.f17446c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f18016c.k().r(new RunnableC1950m3(this, w));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C5538m.d("MeasurementServiceConnection.onServiceDisconnected");
        K2 k10 = this.f18016c;
        k10.j().f17997y.b("Service disconnected");
        k10.k().r(new RunnableC1960o3(this, componentName));
    }

    @Override // p283ne.AbstractC5527b.InterfaceC0779b
    public final void s(C5155b c5155b) {
        C5538m.d("MeasurementServiceConnection.onConnectionFailed");
        C1947m0 c1947m0 = this.f18016c.f18141a.f17600j;
        if (c1947m0 == null || !c1947m0.f18207b) {
            c1947m0 = null;
        }
        if (c1947m0 != null) {
            c1947m0.f17994j.a(c5155b, "Service connection failed");
        }
        synchronized (this) {
            this.f18014a = false;
            this.f18015b = null;
        }
        this.f18016c.k().r(new RunnableC1965p3(this, c5155b));
    }
}
