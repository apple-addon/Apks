package ne;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
import je.C19512b;
import p185Ie.HandlerC2392k;
import re.C22956a;

/* JADX INFO: renamed from: ne.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20843f0 extends AbstractC20846h {

    /* JADX INFO: renamed from: d */
    public final HashMap f67666d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final Context f67667e;

    /* JADX INFO: renamed from: f */
    public volatile HandlerC2392k f67668f;

    /* JADX INFO: renamed from: g */
    public final C22956a f67669g;

    /* JADX INFO: renamed from: h */
    public final long f67670h;

    /* JADX INFO: renamed from: i */
    public final long f67671i;

    public C20843f0(Context context, Looper looper) {
        C20841e0 c20841e0 = new C20841e0(this);
        this.f67667e = context.getApplicationContext();
        HandlerC2392k handlerC2392k = new HandlerC2392k(looper, c20841e0);
        Looper.getMainLooper();
        this.f67668f = handlerC2392k;
        this.f67669g = C22956a.m29271b();
        this.f67670h = 5000L;
        this.f67671i = 300000L;
    }

    /* JADX INFO: renamed from: b */
    public final C19512b m27414b(C20837c0 c20837c0, ServiceConnectionC20826U serviceConnectionC20826U, String str, Executor executor) {
        C19512b c19512bM27413a;
        HashMap map = this.f67666d;
        synchronized (map) {
            try {
                ServiceConnectionC20839d0 serviceConnectionC20839d0 = (ServiceConnectionC20839d0) map.get(c20837c0);
                if (executor == null) {
                    executor = null;
                }
                if (serviceConnectionC20839d0 == null) {
                    serviceConnectionC20839d0 = new ServiceConnectionC20839d0(this, c20837c0);
                    serviceConnectionC20839d0.f67636a.put(serviceConnectionC20826U, serviceConnectionC20826U);
                    c19512bM27413a = serviceConnectionC20839d0.m27413a(str, executor);
                    map.put(c20837c0, serviceConnectionC20839d0);
                } else {
                    this.f67668f.removeMessages(0, c20837c0);
                    if (serviceConnectionC20839d0.f67636a.containsKey(serviceConnectionC20826U)) {
                        String string = c20837c0.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(string);
                        throw new IllegalStateException(sb2.toString());
                    }
                    serviceConnectionC20839d0.f67636a.put(serviceConnectionC20826U, serviceConnectionC20826U);
                    int i10 = serviceConnectionC20839d0.f67637b;
                    if (i10 == 1) {
                        serviceConnectionC20826U.onServiceConnected(serviceConnectionC20839d0.f67641f, serviceConnectionC20839d0.f67639d);
                    } else if (i10 == 2) {
                        c19512bM27413a = serviceConnectionC20839d0.m27413a(str, executor);
                    }
                    c19512bM27413a = null;
                }
                if (serviceConnectionC20839d0.f67638c) {
                    return C19512b.f62728f;
                }
                if (c19512bM27413a == null) {
                    c19512bM27413a = new C19512b(-1, null, null);
                }
                return c19512bM27413a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m27415c(C20837c0 c20837c0, ServiceConnection serviceConnection) {
        C20856m.m27428i(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f67666d;
        synchronized (map) {
            try {
                ServiceConnectionC20839d0 serviceConnectionC20839d0 = (ServiceConnectionC20839d0) map.get(c20837c0);
                if (serviceConnectionC20839d0 == null) {
                    String string = c20837c0.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!serviceConnectionC20839d0.f67636a.containsKey(serviceConnection)) {
                    String string2 = c20837c0.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(string2);
                    throw new IllegalStateException(sb3.toString());
                }
                serviceConnectionC20839d0.f67636a.remove(serviceConnection);
                if (serviceConnectionC20839d0.f67636a.isEmpty()) {
                    this.f67668f.sendMessageDelayed(this.f67668f.obtainMessage(0, c20837c0), this.f67670h);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
