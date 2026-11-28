package com.google.android.gms.internal.cast;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class T5<V> extends AbstractC4362b1 implements Zf.q<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f52992e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4359a6 f52993f = new C4359a6();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f52994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final L5 f52995h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f52996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile I5 f52997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile S5 f52998d;

    static {
        boolean z10;
        L5 n10;
        Throwable th2;
        Throwable th3;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f52994g = z10;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th4 = null;
        if (property == null || property.contains("Android")) {
            try {
                n10 = new R5();
            } catch (Error | Exception e10) {
                try {
                    n10 = new M5();
                } catch (Error | Exception e11) {
                    th4 = e11;
                    n10 = new N5();
                }
                th2 = th4;
                th3 = e10;
            }
        } else {
            try {
                n10 = new M5();
            } catch (NoClassDefFoundError unused2) {
                n10 = new N5();
            }
        }
        th2 = null;
        th3 = null;
        f52995h = n10;
        if (th2 != null) {
            C4359a6 c4359a6 = f52993f;
            Logger loggerA = c4359a6.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th3);
            c4359a6.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    public T5() {
        super(1);
    }

    public final void a(S5 s10) {
        s10.f52987a = null;
        while (true) {
            S5 s11 = this.f52998d;
            if (s11 != S5.f52986c) {
                S5 s12 = null;
                while (s11 != null) {
                    S5 s13 = s11.f52988b;
                    if (s11.f52987a != null) {
                        s12 = s11;
                    } else if (s12 != null) {
                        s12.f52988b = s13;
                        if (s12.f52987a == null) {
                        }
                    } else if (!f52995h.c(this, s11, s13)) {
                    }
                    s11 = s13;
                }
                return;
            }
            return;
        }
    }
}
