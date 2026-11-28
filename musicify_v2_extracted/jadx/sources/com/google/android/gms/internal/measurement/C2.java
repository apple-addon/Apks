package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C2<T> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f53411g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile C4680r2 f53412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O2.j f53413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicInteger f53414j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K2 f53415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f53417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f53418d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile T f53419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f53420f;

    static {
        new AtomicReference();
        f53413i = new O2.j();
        f53414j = new AtomicInteger();
    }

    public C2(K2 k10, String str, Object obj) {
        k10.getClass();
        if (k10.f53469a == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f53415a = k10;
        this.f53416b = str;
        this.f53417c = obj;
        this.f53420f = true;
    }

    public final T a() {
        Tf.r<Tf.h<A2>> rVar;
        if (!this.f53420f) {
            O2.j jVar = f53413i;
            String str = this.f53416b;
            jVar.getClass();
            F3.m.u(str, "flagName must not be null");
        }
        int i10 = f53414j.get();
        if (this.f53418d < i10) {
            synchronized (this) {
                try {
                    if (this.f53418d < i10) {
                        C4680r2 c4680r2 = f53412h;
                        Tf.h<A2> hVar = Tf.a.f21469a;
                        String strA = null;
                        if (c4680r2 != null && (rVar = c4680r2.f53872b) != null) {
                            rVar.getClass();
                            hVar = rVar.get();
                            if (hVar.b()) {
                                A2 a2A = hVar.a();
                                K2 k10 = this.f53415a;
                                strA = a2A.a(k10.f53469a, k10.f53471c, this.f53416b);
                            }
                        }
                        F3.m.x("Must call PhenotypeFlagInitializer.maybeInit() first", c4680r2 != null);
                        this.f53415a.getClass();
                        T tD = d(c4680r2);
                        if (tD == null && (tD = b(c4680r2)) == null) {
                            tD = this.f53417c;
                        }
                        if (hVar.b()) {
                            tD = strA == null ? (T) this.f53417c : c(strA);
                        }
                        this.f53419e = (T) tD;
                        this.f53418d = i10;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f53419e;
    }

    public final Object b(C4680r2 c4680r2) {
        C4722x2 c4722x2;
        String strD;
        String str;
        if (!this.f53415a.f53472d) {
            Context context = c4680r2.f53871a;
            synchronized (C4722x2.class) {
                try {
                    if (C4722x2.f53925d == null) {
                        C4722x2.f53925d = L0.a.i(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new C4722x2(context) : new C4722x2();
                    }
                    C4722x2 c4722x3 = C4722x2.f53925d;
                    if (c4722x3 != null && c4722x3.f53927b != null && !c4722x3.f53928c) {
                        try {
                            context.getContentResolver().registerContentObserver(C4611h2.f53768a, true, C4722x2.f53925d.f53927b);
                            C4722x2 c4722x4 = C4722x2.f53925d;
                            c4722x4.getClass();
                            c4722x4.f53928c = true;
                        } catch (SecurityException unused) {
                        }
                    }
                    c4722x2 = C4722x2.f53925d;
                    c4722x2.getClass();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            K2 k10 = this.f53415a;
            if (k10.f53472d) {
                strD = null;
            } else {
                String str2 = k10.f53470b;
                strD = this.f53416b;
                if (str2 == null || !str2.isEmpty()) {
                    strD = A.c.d(str2, strD);
                }
            }
            if (strD != null && (str = (String) c4722x2.n(strD)) != null) {
                return c(str);
            }
        }
        return null;
    }

    public abstract T c(Object obj);

    public final Object d(C4680r2 c4680r2) {
        C4674q2 c4674q2A;
        ProviderInfo providerInfoResolveContentProvider;
        K2 k10 = this.f53415a;
        Uri uri = k10.f53469a;
        if (uri == null) {
            Context context = c4680r2.f53871a;
            k10.getClass();
            throw null;
        }
        Context context2 = c4680r2.f53871a;
        Tf.h<Boolean> hVar = B2.f53389a;
        boolean zBooleanValue = false;
        if ("com.google.android.gms.phenotype".equals(uri.getAuthority())) {
            if (B2.f53389a.b()) {
                zBooleanValue = B2.f53389a.a().booleanValue();
            } else {
                synchronized (B2.f53390b) {
                    try {
                        if (B2.f53389a.b()) {
                            zBooleanValue = B2.f53389a.a().booleanValue();
                        } else {
                            if ("com.google.android.gms".equals(context2.getPackageName()) || ((providerInfoResolveContentProvider = context2.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", 268435456)) != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName))) {
                                try {
                                    if ((context2.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                                        zBooleanValue = true;
                                    }
                                } catch (PackageManager.NameNotFoundException unused) {
                                }
                            }
                            B2.f53389a = new Tf.m(Boolean.valueOf(zBooleanValue));
                            zBooleanValue = B2.f53389a.a().booleanValue();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        if (zBooleanValue) {
            this.f53415a.getClass();
            c4674q2A = C4674q2.a(c4680r2.f53871a.getContentResolver(), this.f53415a.f53469a, new F2());
        } else {
            c4674q2A = null;
        }
        if (c4674q2A != null) {
            String str = this.f53415a.f53471c;
            String strD = this.f53416b;
            if (str == null || !str.isEmpty()) {
                strD = A.c.d(str, strD);
            }
            Object objN = c4674q2A.n(strD);
            if (objN != null) {
                return c(objN);
            }
        }
        return null;
    }
}
