package p451Vd;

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
import je.C19516f;
import je.C19517g;
import je.ServiceConnectionC19511a;
import ne.C20856m;
import p006A6.C0075a;
import p058Ce.AbstractBinderC0627d;
import p058Ce.C0626c;
import p058Ce.InterfaceC0628e;
import p195J3.C2446B;
import re.C22956a;

/* JADX INFO: renamed from: Vd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7182a {

    /* JADX INFO: renamed from: a */
    public ServiceConnectionC19511a f24477a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0628e f24478b;

    /* JADX INFO: renamed from: c */
    public boolean f24479c;

    /* JADX INFO: renamed from: d */
    public final Object f24480d = new Object();

    /* JADX INFO: renamed from: e */
    public C7184c f24481e;

    /* JADX INFO: renamed from: f */
    public final Context f24482f;

    /* JADX INFO: renamed from: g */
    public final long f24483g;

    /* JADX INFO: renamed from: Vd.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f24484a;

        /* JADX INFO: renamed from: b */
        public final boolean f24485b;

        @Deprecated
        public a(String str, boolean z10) {
            this.f24484a = str;
            this.f24485b = z10;
        }

        public final String toString() {
            String str = this.f24484a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
            sb2.append("{");
            sb2.append(str);
            sb2.append("}");
            sb2.append(this.f24485b);
            return sb2.toString();
        }
    }

    @VisibleForTesting
    public C7182a(Context context) {
        C20856m.m27427h(context);
        Context applicationContext = context.getApplicationContext();
        this.f24482f = applicationContext != null ? applicationContext : context;
        this.f24479c = false;
        this.f24483g = -1L;
    }

    /* JADX INFO: renamed from: a */
    public static a m9653a(Context context) throws IllegalStateException, C19517g, C0075a, IOException {
        C7182a c7182a = new C7182a(context);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c7182a.m9656c();
            a aVarM9657e = c7182a.m9657e();
            m9654d(aVarM9657e, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            c7182a.m9655b();
            return aVarM9657e;
        } catch (Throwable th2) {
            try {
                m9654d(null, -1L, th2);
                throw th2;
            } catch (Throwable th3) {
                c7182a.m9655b();
                throw th3;
            }
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: d */
    public static void m9654d(a aVar, long j10, Throwable th2) {
        if (Math.random() <= 0.0d) {
            HashMap mapM3848b = C2446B.m3848b("app_context", "1");
            if (aVar != null) {
                mapM3848b.put("limit_ad_tracking", true != aVar.f24485b ? "0" : "1");
                String str = aVar.f24484a;
                if (str != null) {
                    mapM3848b.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th2 != null) {
                mapM3848b.put("error", th2.getClass().getName());
            }
            mapM3848b.put("tag", "AdvertisingIdClient");
            mapM3848b.put("time_spent", Long.toString(j10));
            new C7183b(mapM3848b).start();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9655b() {
        C20856m.m27426g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f24482f == null || this.f24477a == null) {
                    return;
                }
                try {
                    if (this.f24479c) {
                        C22956a.m29271b().m29273c(this.f24482f, this.f24477a);
                    }
                } catch (Throwable unused) {
                }
                this.f24479c = false;
                this.f24478b = null;
                this.f24477a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: c */
    public final void m9656c() throws IllegalStateException, C19517g, C0075a, IOException {
        C20856m.m27426g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f24479c) {
                    m9655b();
                }
                Context context = this.f24482f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iM25890b = C19516f.f62744b.m25890b(context, 12451000);
                    if (iM25890b != 0 && iM25890b != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC19511a serviceConnectionC19511a = new ServiceConnectionC19511a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!C22956a.m29271b().m29272a(context, intent, serviceConnectionC19511a, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f24477a = serviceConnectionC19511a;
                        try {
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            IBinder iBinderM25880a = serviceConnectionC19511a.m25880a();
                            int i10 = AbstractBinderC0627d.f2130f;
                            IInterface iInterfaceQueryLocalInterface = iBinderM25880a.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.f24478b = iInterfaceQueryLocalInterface instanceof InterfaceC0628e ? (InterfaceC0628e) iInterfaceQueryLocalInterface : new C0626c(iBinderM25880a);
                            this.f24479c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th2) {
                            throw new IOException(th2);
                        }
                    } catch (Throwable th3) {
                        throw new IOException(th3);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new C19517g();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final a m9657e() throws IOException {
        a aVar;
        C20856m.m27426g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f24479c) {
                    synchronized (this.f24480d) {
                        C7184c c7184c = this.f24481e;
                        if (c7184c == null || !c7184c.f24490d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        m9656c();
                        if (!this.f24479c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e10) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                    }
                }
                C20856m.m27427h(this.f24477a);
                C20856m.m27427h(this.f24478b);
                try {
                    aVar = new a(this.f24478b.mo1188c(), this.f24478b.mo1189d());
                } catch (RemoteException unused) {
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f24480d) {
            C7184c c7184c2 = this.f24481e;
            if (c7184c2 != null) {
                c7184c2.f24489c.countDown();
                try {
                    this.f24481e.join();
                } catch (InterruptedException unused2) {
                }
            }
            long j10 = this.f24483g;
            if (j10 > 0) {
                this.f24481e = new C7184c(this, j10);
            }
        }
        return aVar;
    }

    public final void finalize() throws Throwable {
        m9655b();
        super.finalize();
    }
}
