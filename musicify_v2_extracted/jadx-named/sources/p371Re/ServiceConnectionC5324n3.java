package p371Re;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import je.C19512b;
import ne.AbstractC20834b;
import ne.C20856m;
import re.C22956a;

/* JADX INFO: renamed from: Re.n3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC5324n3 implements ServiceConnection, AbstractC20834b.a, AbstractC20834b.b {

    /* JADX INFO: renamed from: a */
    public volatile boolean f18248a;

    /* JADX INFO: renamed from: b */
    public volatile C5285h0 f18249b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5166K2 f18250c;

    public ServiceConnectionC5324n3(C5166K2 c5166k2) {
        this.f18250c = c5166k2;
    }

    @Override // ne.AbstractC20834b.a
    /* JADX INFO: renamed from: A */
    public final void mo7801A(int i10) {
        C20856m.m27423d("MeasurementServiceConnection.onConnectionSuspended");
        C5166K2 c5166k2 = this.f18250c;
        c5166k2.mo7589j().f18231y.m7868b("Service connection suspended");
        c5166k2.mo7590k().m7526r(new RunnableC5342q3(this));
    }

    @Override // ne.AbstractC20834b.a
    /* JADX INFO: renamed from: a */
    public final void mo7802a(Bundle bundle) {
        C20856m.m27423d("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                C20856m.m27427h(this.f18249b);
                this.f18250c.mo7590k().m7526r(new RunnableC5209T1(this, 1, this.f18249b.m27411z()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f18249b = null;
                this.f18248a = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C20856m.m27423d("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f18248a = false;
                this.f18250c.mo7589j().f18224f.m7868b("Service connected with null binder");
                return;
            }
            InterfaceC5212U c5222w = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    c5222w = iInterfaceQueryLocalInterface instanceof InterfaceC5212U ? (InterfaceC5212U) iInterfaceQueryLocalInterface : new C5222W(iBinder);
                    this.f18250c.mo7589j().f18220H.m7868b("Bound to IMeasurementService interface");
                } else {
                    this.f18250c.mo7589j().f18224f.m7867a(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                this.f18250c.mo7589j().f18224f.m7868b("Service connect failed to get IMeasurementService");
            }
            if (c5222w == null) {
                this.f18248a = false;
                try {
                    C22956a c22956aM29271b = C22956a.m29271b();
                    C5166K2 c5166k2 = this.f18250c;
                    c22956aM29271b.m29273c(c5166k2.f18376a.f17811a, c5166k2.f17670c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f18250c.mo7590k().m7526r(new RunnableC5318m3(this, c5222w));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C20856m.m27423d("MeasurementServiceConnection.onServiceDisconnected");
        C5166K2 c5166k2 = this.f18250c;
        c5166k2.mo7589j().f18231y.m7868b("Service disconnected");
        c5166k2.mo7590k().m7526r(new RunnableC5330o3(this, componentName));
    }

    @Override // ne.AbstractC20834b.b
    /* JADX INFO: renamed from: s */
    public final void mo7803s(C19512b c19512b) {
        C20856m.m27423d("MeasurementServiceConnection.onConnectionFailed");
        C5315m0 c5315m0 = this.f18250c.f18376a.f17828j;
        if (c5315m0 == null || !c5315m0.f18443b) {
            c5315m0 = null;
        }
        if (c5315m0 != null) {
            c5315m0.f18227j.m7867a(c19512b, "Service connection failed");
        }
        synchronized (this) {
            this.f18248a = false;
            this.f18249b = null;
        }
        this.f18250c.mo7590k().m7526r(new RunnableC5336p3(this, c19512b));
    }
}
