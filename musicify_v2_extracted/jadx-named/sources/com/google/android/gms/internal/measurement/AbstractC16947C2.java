package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p000A.C0002c;
import p112F3.C1255m;
import p234L0.C3408a;
import p296O2.C4315j;
import p413Tf.AbstractC6466h;
import p413Tf.C6459a;
import p413Tf.C6471m;
import p413Tf.InterfaceC6476r;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.C2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16947C2<T> {

    /* JADX INFO: renamed from: g */
    public static final Object f54852g = new Object();

    /* JADX INFO: renamed from: h */
    public static volatile C17239r2 f54853h;

    /* JADX INFO: renamed from: i */
    public static final C4315j f54854i;

    /* JADX INFO: renamed from: j */
    public static final AtomicInteger f54855j;

    /* JADX INFO: renamed from: a */
    public final C17003K2 f54856a;

    /* JADX INFO: renamed from: b */
    public final String f54857b;

    /* JADX INFO: renamed from: c */
    public final Object f54858c;

    /* JADX INFO: renamed from: d */
    public volatile int f54859d = -1;

    /* JADX INFO: renamed from: e */
    public volatile T f54860e;

    /* JADX INFO: renamed from: f */
    public final boolean f54861f;

    static {
        new AtomicReference();
        f54854i = new C4315j();
        f54855j = new AtomicInteger();
    }

    public AbstractC16947C2(C17003K2 c17003k2, String str, Object obj) {
        c17003k2.getClass();
        if (c17003k2.f54910a == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f54856a = c17003k2;
        this.f54857b = str;
        this.f54858c = obj;
        this.f54861f = true;
    }

    /* JADX INFO: renamed from: a */
    public final T m20753a() {
        InterfaceC6476r<AbstractC6466h<InterfaceC16933A2>> interfaceC6476r;
        if (!this.f54861f) {
            C4315j c4315j = f54854i;
            String str = this.f54857b;
            c4315j.getClass();
            C1255m.m2207u(str, "flagName must not be null");
        }
        int i10 = f54855j.get();
        if (this.f54859d < i10) {
            synchronized (this) {
                try {
                    if (this.f54859d < i10) {
                        C17239r2 c17239r2 = f54853h;
                        AbstractC6466h<InterfaceC16933A2> abstractC6466h = C6459a.f21735a;
                        String strMo20732a = null;
                        if (c17239r2 != null && (interfaceC6476r = c17239r2.f55317b) != null) {
                            interfaceC6476r.getClass();
                            abstractC6466h = interfaceC6476r.get();
                            if (abstractC6466h.mo8691b()) {
                                InterfaceC16933A2 interfaceC16933A2Mo8690a = abstractC6466h.mo8690a();
                                C17003K2 c17003k2 = this.f54856a;
                                strMo20732a = interfaceC16933A2Mo8690a.mo20732a(c17003k2.f54910a, c17003k2.f54912c, this.f54857b);
                            }
                        }
                        C1255m.m2210x("Must call PhenotypeFlagInitializer.maybeInit() first", c17239r2 != null);
                        this.f54856a.getClass();
                        T tM20756d = m20756d(c17239r2);
                        if (tM20756d == null && (tM20756d = m20754b(c17239r2)) == null) {
                            tM20756d = this.f54858c;
                        }
                        if (abstractC6466h.mo8691b()) {
                            tM20756d = strMo20732a == null ? (T) this.f54858c : mo20755c(strMo20732a);
                        }
                        this.f54860e = (T) tM20756d;
                        this.f54859d = i10;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f54860e;
    }

    /* JADX INFO: renamed from: b */
    public final Object m20754b(C17239r2 c17239r2) {
        C17281x2 c17281x2;
        String strM10d;
        String str;
        if (!this.f54856a.f54913d) {
            Context context = c17239r2.f55316a;
            synchronized (C17281x2.class) {
                try {
                    if (C17281x2.f55370d == null) {
                        C17281x2.f55370d = C3408a.m5304i(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new C17281x2(context) : new C17281x2();
                    }
                    C17281x2 c17281x3 = C17281x2.f55370d;
                    if (c17281x3 != null && c17281x3.f55372b != null && !c17281x3.f55373c) {
                        try {
                            context.getContentResolver().registerContentObserver(C17169h2.f55212a, true, C17281x2.f55370d.f55372b);
                            C17281x2 c17281x4 = C17281x2.f55370d;
                            c17281x4.getClass();
                            c17281x4.f55373c = true;
                        } catch (SecurityException unused) {
                        }
                    }
                    c17281x2 = C17281x2.f55370d;
                    c17281x2.getClass();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C17003K2 c17003k2 = this.f54856a;
            if (c17003k2.f54913d) {
                strM10d = null;
            } else {
                String str2 = c17003k2.f54911b;
                strM10d = this.f54857b;
                if (str2 == null || !str2.isEmpty()) {
                    strM10d = C0002c.m10d(str2, strM10d);
                }
            }
            if (strM10d != null && (str = (String) c17281x2.mo21012n(strM10d)) != null) {
                return mo20755c(str);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public abstract T mo20755c(Object obj);

    /* JADX INFO: renamed from: d */
    public final Object m20756d(C17239r2 c17239r2) {
        C17232q2 c17232q2M21643a;
        ProviderInfo providerInfoResolveContentProvider;
        C17003K2 c17003k2 = this.f54856a;
        Uri uri = c17003k2.f54910a;
        if (uri == null) {
            Context context = c17239r2.f55316a;
            c17003k2.getClass();
            throw null;
        }
        Context context2 = c17239r2.f55316a;
        AbstractC6466h<Boolean> abstractC6466h = C16940B2.f54830a;
        boolean zBooleanValue = false;
        if ("com.google.android.gms.phenotype".equals(uri.getAuthority())) {
            if (C16940B2.f54830a.mo8691b()) {
                zBooleanValue = C16940B2.f54830a.mo8690a().booleanValue();
            } else {
                synchronized (C16940B2.f54831b) {
                    try {
                        if (C16940B2.f54830a.mo8691b()) {
                            zBooleanValue = C16940B2.f54830a.mo8690a().booleanValue();
                        } else {
                            if ("com.google.android.gms".equals(context2.getPackageName()) || ((providerInfoResolveContentProvider = context2.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", 268435456)) != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName))) {
                                try {
                                    if ((context2.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                                        zBooleanValue = true;
                                    }
                                } catch (PackageManager.NameNotFoundException unused) {
                                }
                            }
                            C16940B2.f54830a = new C6471m(Boolean.valueOf(zBooleanValue));
                            zBooleanValue = C16940B2.f54830a.mo8690a().booleanValue();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        if (zBooleanValue) {
            this.f54856a.getClass();
            c17232q2M21643a = C17232q2.m21643a(c17239r2.f55316a.getContentResolver(), this.f54856a.f54910a, new RunnableC16968F2());
        } else {
            c17232q2M21643a = null;
        }
        if (c17232q2M21643a != null) {
            String str = this.f54856a.f54912c;
            String strM10d = this.f54857b;
            if (str == null || !str.isEmpty()) {
                strM10d = C0002c.m10d(str, strM10d);
            }
            Object objMo21012n = c17232q2M21643a.mo21012n(strM10d);
            if (objMo21012n != null) {
                return mo20755c(objMo21012n);
            }
        }
        return null;
    }
}
