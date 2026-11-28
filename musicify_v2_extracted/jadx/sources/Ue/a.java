package Ue;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p283ne.C5538m;
import p384se.g;
import p384se.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f22646n = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile ScheduledExecutorService f22647o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f22648p = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f22649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f22650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture f22652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f22653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f22654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ne.a f22656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p384se.a f22657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f22658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f22659k;
    public final AtomicInteger l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f22660m;

    public a(Context context) {
        boolean zBooleanValue;
        String packageName = context.getPackageName();
        this.f22649a = new Object();
        this.f22651c = 0;
        this.f22654f = new HashSet();
        this.f22655g = true;
        this.f22657i = p384se.a.f75675a;
        this.f22659k = new HashMap();
        this.l = new AtomicInteger(0);
        C5538m.f("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f22656h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f22658j = "wake:com.google.firebase.iid.WakeLockHolder";
        } else {
            this.f22658j = "wake:com.google.firebase.iid.WakeLockHolder".length() != 0 ? "*gcore*:".concat("wake:com.google.firebase.iid.WakeLockHolder") : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new Ne.b(sb2.toString());
        }
        this.f22650b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
        Method method = i.f75685a;
        synchronized (i.class) {
            Boolean bool = i.f75687c;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = p235l2.a.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
                i.f75687c = Boolean.valueOf(zBooleanValue);
            }
        }
        if (zBooleanValue) {
            int i10 = g.f75684a;
            packageName = packageName == null || packageName.trim().isEmpty() ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo applicationInfoA = p423ue.c.a(context).a(0, packageName);
                    if (applicationInfoA == null) {
                        "Could not get applicationInfo from package: ".concat(packageName);
                    } else {
                        int i11 = applicationInfoA.uid;
                        workSource = new WorkSource();
                        Method method2 = i.f75686b;
                        try {
                            if (method2 != null) {
                                method2.invoke(workSource, Integer.valueOf(i11), packageName);
                            } else {
                                Method method3 = i.f75685a;
                                if (method3 != null) {
                                    method3.invoke(workSource, Integer.valueOf(i11));
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    "Could not find package: ".concat(packageName);
                }
            }
            if (workSource != null) {
                try {
                    this.f22650b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e10) {
                    e10.toString();
                }
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f22647o;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f22648p) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f22647o;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f22647o = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f22660m = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public final void a(long j10) {
        this.l.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f22646n), 1L);
        if (j10 > 0) {
            jMax = Math.min(j10, jMax);
        }
        synchronized (this.f22649a) {
            try {
                if (!b()) {
                    this.f22656h = Ne.a.f13433a;
                    this.f22650b.acquire();
                    this.f22657i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f22651c++;
                if (this.f22655g) {
                    TextUtils.isEmpty(null);
                }
                c cVar = (c) this.f22659k.get(null);
                if (cVar == null) {
                    cVar = new c();
                    this.f22659k.put(null, cVar);
                }
                cVar.f22662a++;
                this.f22657i.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j11 = Long.MAX_VALUE - jElapsedRealtime > jMax ? jElapsedRealtime + jMax : Long.MAX_VALUE;
                if (j11 > this.f22653e) {
                    this.f22653e = j11;
                    ScheduledFuture scheduledFuture = this.f22652d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f22652d = this.f22660m.schedule(new Runnable() { // from class: Ue.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            a aVar = this.f22661a;
                            synchronized (aVar.f22649a) {
                                try {
                                    if (aVar.b()) {
                                        String.valueOf(aVar.f22658j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **");
                                        aVar.d();
                                        if (aVar.b()) {
                                            aVar.f22651c = 1;
                                            aVar.e();
                                        }
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }, jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b() {
        boolean z10;
        synchronized (this.f22649a) {
            z10 = this.f22651c > 0;
        }
        return z10;
    }

    public final void c() {
        if (this.l.decrementAndGet() < 0) {
            String.valueOf(this.f22658j).concat(" release without a matched acquire!");
        }
        synchronized (this.f22649a) {
            try {
                if (this.f22655g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f22659k.containsKey(null)) {
                    c cVar = (c) this.f22659k.get(null);
                    if (cVar != null) {
                        int i10 = cVar.f22662a - 1;
                        cVar.f22662a = i10;
                        if (i10 == 0) {
                            this.f22659k.remove(null);
                        }
                    }
                } else {
                    String.valueOf(this.f22658j).concat(" counter does not exist");
                }
                e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        HashSet hashSet = this.f22654f;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }

    public final void e() {
        synchronized (this.f22649a) {
            try {
                if (b()) {
                    if (this.f22655g) {
                        int i10 = this.f22651c - 1;
                        this.f22651c = i10;
                        if (i10 > 0) {
                            return;
                        }
                    } else {
                        this.f22651c = 0;
                    }
                    d();
                    Iterator it = this.f22659k.values().iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).f22662a = 0;
                    }
                    this.f22659k.clear();
                    ScheduledFuture scheduledFuture = this.f22652d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f22652d = null;
                        this.f22653e = 0L;
                    }
                    if (this.f22650b.isHeld()) {
                        try {
                            try {
                                this.f22650b.release();
                                if (this.f22656h != null) {
                                    this.f22656h = null;
                                }
                            } catch (RuntimeException e10) {
                                if (!e10.getClass().equals(RuntimeException.class)) {
                                    throw e10;
                                }
                                String.valueOf(this.f22658j).concat(" failed to release!");
                                if (this.f22656h != null) {
                                    this.f22656h = null;
                                }
                            }
                        } catch (Throwable th2) {
                            if (this.f22656h != null) {
                                this.f22656h = null;
                            }
                            throw th2;
                        }
                    } else {
                        String.valueOf(this.f22658j).concat(" should be held!");
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
