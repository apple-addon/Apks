package Vd;

import Ce.d;
import Ce.e;
import J3.B;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import p206je.C5159f;
import p206je.C5160g;
import p206je.ServiceConnectionC5154a;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ServiceConnectionC5154a f24158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f24159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f24161d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f24162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f24163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f24164g;

    /* JADX INFO: renamed from: Vd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0251a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f24165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f24166b;

        @Deprecated
        public C0251a(String str, boolean z10) {
            this.f24165a = str;
            this.f24166b = z10;
        }

        public final String toString() {
            String str = this.f24165a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
            sb2.append("{");
            sb2.append(str);
            sb2.append("}");
            sb2.append(this.f24166b);
            return sb2.toString();
        }
    }

    @VisibleForTesting
    public a(Context context) {
        C5538m.h(context);
        Context applicationContext = context.getApplicationContext();
        this.f24163f = applicationContext != null ? applicationContext : context;
        this.f24160c = false;
        this.f24164g = -1L;
    }

    public static C0251a a(Context context) throws IllegalStateException, C5160g, A6.a, IOException {
        a aVar = new a(context);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.c();
            C0251a c0251aE = aVar.e();
            d(c0251aE, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            aVar.b();
            return c0251aE;
        } catch (Throwable th2) {
            try {
                d(null, -1L, th2);
                throw th2;
            } catch (Throwable th3) {
                aVar.b();
                throw th3;
            }
        }
    }

    @VisibleForTesting
    public static void d(C0251a c0251a, long j10, Throwable th2) {
        if (Math.random() <= 0.0d) {
            HashMap mapB = B.b("app_context", "1");
            if (c0251a != null) {
                mapB.put("limit_ad_tracking", true != c0251a.f24166b ? "0" : "1");
                String str = c0251a.f24165a;
                if (str != null) {
                    mapB.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th2 != null) {
                mapB.put("error", th2.getClass().getName());
            }
            mapB.put("tag", "AdvertisingIdClient");
            mapB.put("time_spent", Long.toString(j10));
            new b(mapB).start();
        }
    }

    public final void b() {
        C5538m.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f24163f == null || this.f24158a == null) {
                    return;
                }
                try {
                    if (this.f24160c) {
                        p364re.a.b().c(this.f24163f, this.f24158a);
                    }
                } catch (Throwable unused) {
                }
                this.f24160c = false;
                this.f24159b = null;
                this.f24158a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @VisibleForTesting
    public final void c() throws IllegalStateException, C5160g, A6.a, IOException {
        C5538m.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f24160c) {
                    b();
                }
                Context context = this.f24163f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iB = C5159f.f61155b.b(context, 12451000);
                    if (iB != 0 && iB != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC5154a serviceConnectionC5154a = new ServiceConnectionC5154a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!p364re.a.b().a(context, intent, serviceConnectionC5154a, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f24158a = serviceConnectionC5154a;
                        try {
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            IBinder iBinderA = serviceConnectionC5154a.a();
                            int i10 = d.f2133f;
                            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.f24159b = iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new Ce.c(iBinderA);
                            this.f24160c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th2) {
                            throw new IOException(th2);
                        }
                    } catch (Throwable th3) {
                        throw new IOException(th3);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new C5160g();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final C0251a e() throws IOException {
        C0251a c0251a;
        C5538m.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f24160c) {
                    synchronized (this.f24161d) {
                        c cVar = this.f24162e;
                        if (cVar == null || !cVar.f24171d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        c();
                        if (!this.f24160c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e10) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                    }
                }
                C5538m.h(this.f24158a);
                C5538m.h(this.f24159b);
                try {
                    c0251a = new C0251a(this.f24159b.c(), this.f24159b.d());
                } catch (RemoteException unused) {
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f24161d) {
            c cVar2 = this.f24162e;
            if (cVar2 != null) {
                cVar2.f24170c.countDown();
                try {
                    this.f24162e.join();
                } catch (InterruptedException unused2) {
                }
            }
            long j10 = this.f24164g;
            if (j10 > 0) {
                this.f24162e = new c(this, j10);
            }
        }
        return c0251a;
    }

    public final void finalize() throws Throwable {
        b();
        super.finalize();
    }
}
