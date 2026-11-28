package p283ne;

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
import p206je.C5155b;
import p364re.a;
import p384se.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements ServiceConnection, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f65979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f65980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IBinder f65982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0 f65983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ComponentName f65984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f65985g;

    public d0(f0 f0Var, c0 c0Var) {
        Objects.requireNonNull(f0Var);
        this.f65985g = f0Var;
        this.f65983e = c0Var;
        this.f65979a = new HashMap();
        this.f65980b = 2;
    }

    public final C5155b a(String str, Executor executor) {
        try {
            Intent intentA = P.a(this.f65985g.f66009e, this.f65983e);
            this.f65980b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(j.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                f0 f0Var = this.f65985g;
                a aVar = f0Var.f66011g;
                Context context = f0Var.f66009e;
                c0 c0Var = this.f65983e;
                boolean zD = aVar.d(context, str, intentA, this, 4225, executor);
                this.f65981c = zD;
                if (zD) {
                    f0Var.f66010f.sendMessageDelayed(f0Var.f66010f.obtainMessage(1, c0Var), f0Var.f66013i);
                    return C5155b.f61139f;
                }
                this.f65980b = 2;
                try {
                    f0Var.f66011g.c(f0Var.f66009e, this);
                } catch (IllegalArgumentException unused) {
                }
                return new C5155b(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (N e10) {
            return e10.f65918a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        f0 f0Var = this.f65985g;
        synchronized (f0Var.f66008d) {
            try {
                f0Var.f66010f.removeMessages(1, this.f65983e);
                this.f65982d = iBinder;
                this.f65984f = componentName;
                Iterator it = this.f65979a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f65980b = 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        f0 f0Var = this.f65985g;
        synchronized (f0Var.f66008d) {
            try {
                f0Var.f66010f.removeMessages(1, this.f65983e);
                this.f65982d = null;
                this.f65984f = componentName;
                Iterator it = this.f65979a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f65980b = 2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
