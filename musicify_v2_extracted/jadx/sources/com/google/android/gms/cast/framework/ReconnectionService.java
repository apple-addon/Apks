package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.G;
import com.google.android.gms.internal.cast.L;
import p060ce.A;
import p060ce.C3202b;
import p060ce.C3206f;
import p060ce.C3210j;
import p060ce.C3214n;
import p060ce.F;
import p060ce.InterfaceC3223x;
import p146ge.C4993b;
import p283ne.C5538m;
import p441ve.a;
import p441ve.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ReconnectionService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4993b f52800b = new C4993b("ReconnectionService", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public A f52801a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        A a10 = this.f52801a;
        if (a10 != null) {
            try {
                return a10.n0(intent);
            } catch (RemoteException unused) {
                f52800b.b("Unable to call %s on %s.", "onBind", A.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        a aVarN;
        a aVarD;
        C3202b c3202bE = C3202b.e(this);
        C3210j c3210jC = c3202bE.c();
        c3210jC.getClass();
        A aH0 = null;
        try {
            aVarN = c3210jC.f37272a.n();
        } catch (RemoteException unused) {
            C3210j.f37271c.b("Unable to call %s on %s.", "getWrappedThis", F.class.getSimpleName());
            aVarN = null;
        }
        C5538m.d("Must be called from the main thread.");
        C3214n c3214n = c3202bE.f37227d;
        c3214n.getClass();
        try {
            aVarD = c3214n.f37278a.d();
        } catch (RemoteException unused2) {
            C3214n.f37277b.b("Unable to call %s on %s.", "getWrappedThis", InterfaceC3223x.class.getSimpleName());
            aVarD = null;
        }
        C4993b c4993b = G.f52907a;
        if (aVarN != null && aVarD != null) {
            try {
                aH0 = G.a(getApplicationContext()).h0(new b(this), aVarN, aVarD);
            } catch (RemoteException | C3206f unused3) {
                G.f52907a.b("Unable to call %s on %s.", "newReconnectionServiceImpl", L.class.getSimpleName());
            }
        }
        this.f52801a = aH0;
        if (aH0 != null) {
            try {
                aH0.y3();
            } catch (RemoteException unused4) {
                f52800b.b("Unable to call %s on %s.", "onCreate", A.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        A a10 = this.f52801a;
        if (a10 != null) {
            try {
                a10.g();
            } catch (RemoteException unused) {
                f52800b.b("Unable to call %s on %s.", "onDestroy", A.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        A a10 = this.f52801a;
        if (a10 != null) {
            try {
                return a10.S1(i10, i11, intent);
            } catch (RemoteException unused) {
                f52800b.b("Unable to call %s on %s.", "onStartCommand", A.class.getSimpleName());
            }
        }
        return 2;
    }
}
