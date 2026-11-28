package p283ne;

import Ie.k;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
import p206je.C5155b;
import p364re.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends AbstractC5533h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f66008d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f66009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile k f66010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f66011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f66012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f66013i;

    public f0(Context context, Looper looper) {
        e0 e0Var = new e0(this);
        this.f66009e = context.getApplicationContext();
        k kVar = new k(looper, e0Var);
        Looper.getMainLooper();
        this.f66010f = kVar;
        this.f66011g = a.b();
        this.f66012h = 5000L;
        this.f66013i = 300000L;
    }

    public final C5155b b(c0 c0Var, U u9, String str, Executor executor) {
        C5155b c5155bA;
        HashMap map = this.f66008d;
        synchronized (map) {
            try {
                d0 d0Var = (d0) map.get(c0Var);
                if (executor == null) {
                    executor = null;
                }
                if (d0Var == null) {
                    d0Var = new d0(this, c0Var);
                    d0Var.f65979a.put(u9, u9);
                    c5155bA = d0Var.a(str, executor);
                    map.put(c0Var, d0Var);
                } else {
                    this.f66010f.removeMessages(0, c0Var);
                    if (d0Var.f65979a.containsKey(u9)) {
                        String string = c0Var.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(string);
                        throw new IllegalStateException(sb2.toString());
                    }
                    d0Var.f65979a.put(u9, u9);
                    int i10 = d0Var.f65980b;
                    if (i10 == 1) {
                        u9.onServiceConnected(d0Var.f65984f, d0Var.f65982d);
                    } else if (i10 == 2) {
                        c5155bA = d0Var.a(str, executor);
                    }
                    c5155bA = null;
                }
                if (d0Var.f65981c) {
                    return C5155b.f61139f;
                }
                if (c5155bA == null) {
                    c5155bA = new C5155b(-1, null, null);
                }
                return c5155bA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(c0 c0Var, ServiceConnection serviceConnection) {
        C5538m.i(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f66008d;
        synchronized (map) {
            try {
                d0 d0Var = (d0) map.get(c0Var);
                if (d0Var == null) {
                    String string = c0Var.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!d0Var.f65979a.containsKey(serviceConnection)) {
                    String string2 = c0Var.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(string2);
                    throw new IllegalStateException(sb3.toString());
                }
                d0Var.f65979a.remove(serviceConnection);
                if (d0Var.f65979a.isEmpty()) {
                    this.f66010f.sendMessageDelayed(this.f66010f.obtainMessage(0, c0Var), this.f66012h);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
