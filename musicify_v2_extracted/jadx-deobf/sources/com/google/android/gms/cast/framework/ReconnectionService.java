package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16539G;
import com.google.android.gms.internal.cast.InterfaceC16579L;
import ge.C18732b;
import ne.C20856m;
import p582ce.C10309b;
import p582ce.C10313f;
import p582ce.C10317j;
import p582ce.C10321n;
import p582ce.InterfaceC10285A;
import p582ce.InterfaceC10290F;
import p582ce.InterfaceC10331x;
import ve.BinderC23744b;
import ve.InterfaceC23743a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ReconnectionService extends Service {

    /* JADX INFO: renamed from: b */
    public static final C18732b f54234b = new C18732b("ReconnectionService", null);

    /* JADX INFO: renamed from: a */
    public InterfaceC10285A f54235a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        InterfaceC10285A interfaceC10285A = this.f54235a;
        if (interfaceC10285A != null) {
            try {
                return interfaceC10285A.mo14761n0(intent);
            } catch (RemoteException unused) {
                f54234b.m24857b("Unable to call %s on %s.", "onBind", InterfaceC10285A.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        InterfaceC23743a interfaceC23743aMo14774n;
        InterfaceC23743a interfaceC23743aMo14819d;
        C10309b c10309bM14779e = C10309b.m14779e(this);
        C10317j c10317jM14783c = c10309bM14779e.m14783c();
        c10317jM14783c.getClass();
        InterfaceC10285A interfaceC10285AMo20405h0 = null;
        try {
            interfaceC23743aMo14774n = c10317jM14783c.f37854a.mo14774n();
        } catch (RemoteException unused) {
            C10317j.f37853c.m24857b("Unable to call %s on %s.", "getWrappedThis", InterfaceC10290F.class.getSimpleName());
            interfaceC23743aMo14774n = null;
        }
        C20856m.m27423d("Must be called from the main thread.");
        C10321n c10321n = c10309bM14779e.f37806d;
        c10321n.getClass();
        try {
            interfaceC23743aMo14819d = c10321n.f37860a.mo14819d();
        } catch (RemoteException unused2) {
            C10321n.f37859b.m24857b("Unable to call %s on %s.", "getWrappedThis", InterfaceC10331x.class.getSimpleName());
            interfaceC23743aMo14819d = null;
        }
        C18732b c18732b = C16539G.f54343a;
        if (interfaceC23743aMo14774n != null && interfaceC23743aMo14819d != null) {
            try {
                interfaceC10285AMo20405h0 = C16539G.m20387a(getApplicationContext()).mo20405h0(new BinderC23744b(this), interfaceC23743aMo14774n, interfaceC23743aMo14819d);
            } catch (RemoteException | C10313f unused3) {
                C16539G.f54343a.m24857b("Unable to call %s on %s.", "newReconnectionServiceImpl", InterfaceC16579L.class.getSimpleName());
            }
        }
        this.f54235a = interfaceC10285AMo20405h0;
        if (interfaceC10285AMo20405h0 != null) {
            try {
                interfaceC10285AMo20405h0.mo14762y3();
            } catch (RemoteException unused4) {
                f54234b.m24857b("Unable to call %s on %s.", "onCreate", InterfaceC10285A.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        InterfaceC10285A interfaceC10285A = this.f54235a;
        if (interfaceC10285A != null) {
            try {
                interfaceC10285A.mo14760g();
            } catch (RemoteException unused) {
                f54234b.m24857b("Unable to call %s on %s.", "onDestroy", InterfaceC10285A.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        InterfaceC10285A interfaceC10285A = this.f54235a;
        if (interfaceC10285A != null) {
            try {
                return interfaceC10285A.mo14759S1(i10, i11, intent);
            } catch (RemoteException unused) {
                f54234b.m24857b("Unable to call %s on %s.", "onStartCommand", InterfaceC10285A.class.getSimpleName());
            }
        }
        return 2;
    }
}
