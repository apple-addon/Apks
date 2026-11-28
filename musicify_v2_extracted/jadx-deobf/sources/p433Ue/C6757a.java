package p433Ue;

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
import ne.C20856m;
import p287Ne.C3988a;
import p287Ne.C3989b;
import p742l2.C20117a;
import p899ue.C23514c;
import se.C23187a;
import se.C23193g;
import se.C23195i;

/* JADX INFO: renamed from: Ue.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6757a {

    /* JADX INFO: renamed from: n */
    public static final long f22937n = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: o */
    public static volatile ScheduledExecutorService f22938o = null;

    /* JADX INFO: renamed from: p */
    public static final Object f22939p = new Object();

    /* JADX INFO: renamed from: a */
    public final Object f22940a;

    /* JADX INFO: renamed from: b */
    public final PowerManager.WakeLock f22941b;

    /* JADX INFO: renamed from: c */
    public int f22942c;

    /* JADX INFO: renamed from: d */
    public ScheduledFuture f22943d;

    /* JADX INFO: renamed from: e */
    public long f22944e;

    /* JADX INFO: renamed from: f */
    public final HashSet f22945f;

    /* JADX INFO: renamed from: g */
    public boolean f22946g;

    /* JADX INFO: renamed from: h */
    public C3988a f22947h;

    /* JADX INFO: renamed from: i */
    public final C23187a f22948i;

    /* JADX INFO: renamed from: j */
    public final String f22949j;

    /* JADX INFO: renamed from: k */
    public final HashMap f22950k;

    /* JADX INFO: renamed from: l */
    public final AtomicInteger f22951l;

    /* JADX INFO: renamed from: m */
    public final ScheduledExecutorService f22952m;

    public C6757a(Context context) {
        boolean zBooleanValue;
        String packageName = context.getPackageName();
        this.f22940a = new Object();
        this.f22942c = 0;
        this.f22945f = new HashSet();
        this.f22946g = true;
        this.f22948i = C23187a.f77409a;
        this.f22950k = new HashMap();
        this.f22951l = new AtomicInteger(0);
        C20856m.m27425f("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f22947h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f22949j = "wake:com.google.firebase.iid.WakeLockHolder";
        } else {
            this.f22949j = "wake:com.google.firebase.iid.WakeLockHolder".length() != 0 ? "*gcore*:".concat("wake:com.google.firebase.iid.WakeLockHolder") : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new C3989b(sb2.toString());
        }
        this.f22941b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
        Method method = C23195i.f77419a;
        synchronized (C23195i.class) {
            Boolean bool = C23195i.f77421c;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = C20117a.m26661a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
                C23195i.f77421c = Boolean.valueOf(zBooleanValue);
            }
        }
        if (zBooleanValue) {
            int i10 = C23193g.f77418a;
            packageName = packageName == null || packageName.trim().isEmpty() ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo applicationInfoM29835a = C23514c.m29838a(context).m29835a(0, packageName);
                    if (applicationInfoM29835a == null) {
                        "Could not get applicationInfo from package: ".concat(packageName);
                    } else {
                        int i11 = applicationInfoM29835a.uid;
                        workSource = new WorkSource();
                        Method method2 = C23195i.f77420b;
                        try {
                            if (method2 != null) {
                                method2.invoke(workSource, Integer.valueOf(i11), packageName);
                            } else {
                                Method method3 = C23195i.f77419a;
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
                    this.f22941b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e10) {
                    e10.toString();
                }
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f22938o;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f22939p) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f22938o;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f22938o = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f22952m = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    public final void m9087a(long j10) {
        this.f22951l.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f22937n), 1L);
        if (j10 > 0) {
            jMax = Math.min(j10, jMax);
        }
        synchronized (this.f22940a) {
            try {
                if (!m9088b()) {
                    this.f22947h = C3988a.f13603a;
                    this.f22941b.acquire();
                    this.f22948i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f22942c++;
                if (this.f22946g) {
                    TextUtils.isEmpty(null);
                }
                C6759c c6759c = (C6759c) this.f22950k.get(null);
                if (c6759c == null) {
                    c6759c = new C6759c();
                    this.f22950k.put(null, c6759c);
                }
                c6759c.f22954a++;
                this.f22948i.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j11 = Long.MAX_VALUE - jElapsedRealtime > jMax ? jElapsedRealtime + jMax : Long.MAX_VALUE;
                if (j11 > this.f22944e) {
                    this.f22944e = j11;
                    ScheduledFuture scheduledFuture = this.f22943d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f22943d = this.f22952m.schedule(new Runnable() { // from class: Ue.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            C6757a c6757a = this.f22953a;
                            synchronized (c6757a.f22940a) {
                                try {
                                    if (c6757a.m9088b()) {
                                        String.valueOf(c6757a.f22949j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **");
                                        c6757a.m9090d();
                                        if (c6757a.m9088b()) {
                                            c6757a.f22942c = 1;
                                            c6757a.m9091e();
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

    /* JADX INFO: renamed from: b */
    public final boolean m9088b() {
        boolean z10;
        synchronized (this.f22940a) {
            z10 = this.f22942c > 0;
        }
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m9089c() {
        if (this.f22951l.decrementAndGet() < 0) {
            String.valueOf(this.f22949j).concat(" release without a matched acquire!");
        }
        synchronized (this.f22940a) {
            try {
                if (this.f22946g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f22950k.containsKey(null)) {
                    C6759c c6759c = (C6759c) this.f22950k.get(null);
                    if (c6759c != null) {
                        int i10 = c6759c.f22954a - 1;
                        c6759c.f22954a = i10;
                        if (i10 == 0) {
                            this.f22950k.remove(null);
                        }
                    }
                } else {
                    String.valueOf(this.f22949j).concat(" counter does not exist");
                }
                m9091e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9090d() {
        HashSet hashSet = this.f22945f;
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

    /* JADX INFO: renamed from: e */
    public final void m9091e() {
        synchronized (this.f22940a) {
            try {
                if (m9088b()) {
                    if (this.f22946g) {
                        int i10 = this.f22942c - 1;
                        this.f22942c = i10;
                        if (i10 > 0) {
                            return;
                        }
                    } else {
                        this.f22942c = 0;
                    }
                    m9090d();
                    Iterator it = this.f22950k.values().iterator();
                    while (it.hasNext()) {
                        ((C6759c) it.next()).f22954a = 0;
                    }
                    this.f22950k.clear();
                    ScheduledFuture scheduledFuture = this.f22943d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f22943d = null;
                        this.f22944e = 0L;
                    }
                    if (this.f22941b.isHeld()) {
                        try {
                            try {
                                this.f22941b.release();
                                if (this.f22947h != null) {
                                    this.f22947h = null;
                                }
                            } catch (RuntimeException e10) {
                                if (!e10.getClass().equals(RuntimeException.class)) {
                                    throw e10;
                                }
                                String.valueOf(this.f22949j).concat(" failed to release!");
                                if (this.f22947h != null) {
                                    this.f22947h = null;
                                }
                            }
                        } catch (Throwable th2) {
                            if (this.f22947h != null) {
                                this.f22947h = null;
                            }
                            throw th2;
                        }
                    } else {
                        String.valueOf(this.f22949j).concat(" should be held!");
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
