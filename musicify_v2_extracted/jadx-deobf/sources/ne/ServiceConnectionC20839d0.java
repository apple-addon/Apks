package ne;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import je.C19512b;
import re.C22956a;
import se.C23196j;

/* JADX INFO: renamed from: ne.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC20839d0 implements ServiceConnection, InterfaceC20845g0 {

    /* JADX INFO: renamed from: a */
    public final HashMap f67636a;

    /* JADX INFO: renamed from: b */
    public int f67637b;

    /* JADX INFO: renamed from: c */
    public boolean f67638c;

    /* JADX INFO: renamed from: d */
    public IBinder f67639d;

    /* JADX INFO: renamed from: e */
    public final C20837c0 f67640e;

    /* JADX INFO: renamed from: f */
    public ComponentName f67641f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C20843f0 f67642g;

    public ServiceConnectionC20839d0(C20843f0 c20843f0, C20837c0 c20837c0) {
        Objects.requireNonNull(c20843f0);
        this.f67642g = c20843f0;
        this.f67640e = c20837c0;
        this.f67636a = new HashMap();
        this.f67637b = 2;
    }

    /* JADX INFO: renamed from: a */
    public final C19512b m27413a(String str, Executor executor) {
        try {
            Intent intentM27393a = C20822P.m27393a(this.f67642g.f67667e, this.f67640e);
            this.f67637b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(C23196j.m29493a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                C20843f0 c20843f0 = this.f67642g;
                C22956a c22956a = c20843f0.f67669g;
                Context context = c20843f0.f67667e;
                C20837c0 c20837c0 = this.f67640e;
                boolean zM29274d = c22956a.m29274d(context, str, intentM27393a, this, 4225, executor);
                this.f67638c = zM29274d;
                if (zM29274d) {
                    c20843f0.f67668f.sendMessageDelayed(c20843f0.f67668f.obtainMessage(1, c20837c0), c20843f0.f67671i);
                    return C19512b.f62728f;
                }
                this.f67637b = 2;
                try {
                    c20843f0.f67669g.m29273c(c20843f0.f67667e, this);
                } catch (IllegalArgumentException unused) {
                }
                return new C19512b(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (C20820N e10) {
            return e10.f67574a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C20843f0 c20843f0 = this.f67642g;
        synchronized (c20843f0.f67666d) {
            try {
                c20843f0.f67668f.removeMessages(1, this.f67640e);
                this.f67639d = iBinder;
                this.f67641f = componentName;
                Iterator it = this.f67636a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f67637b = 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C20843f0 c20843f0 = this.f67642g;
        synchronized (c20843f0.f67666d) {
            try {
                c20843f0.f67668f.removeMessages(1, this.f67640e);
                this.f67639d = null;
                this.f67641f = componentName;
                Iterator it = this.f67636a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f67637b = 2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
