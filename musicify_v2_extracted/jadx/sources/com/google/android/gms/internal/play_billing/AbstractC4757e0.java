package com.google.android.gms.internal.play_billing;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4757e0<V> extends AbstractC4816t0 implements InterfaceFutureC4801p0<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f54093d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4797o0 f54094e = new C4797o0(Y.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f54095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Z f54096g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f54097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile W f54098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile C4753d0 f54099c;

    static {
        boolean z10;
        Z c4745b0;
        Throwable th2;
        Throwable th3;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f54095f = z10;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th4 = null;
        if (property == null || property.contains("Android")) {
            try {
                c4745b0 = new C4749c0();
            } catch (Error | Exception e10) {
                try {
                    c4745b0 = new C4741a0();
                } catch (Error | Exception e11) {
                    th4 = e11;
                    c4745b0 = new C4745b0();
                }
                th2 = th4;
                th3 = e10;
            }
        } else {
            try {
                c4745b0 = new C4741a0();
            } catch (NoClassDefFoundError unused2) {
                c4745b0 = new C4745b0();
            }
        }
        th2 = null;
        th3 = null;
        f54096g = c4745b0;
        if (th2 != null) {
            C4797o0 c4797o0 = f54094e;
            Logger loggerA = c4797o0.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th3);
            c4797o0.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    public final void b(C4753d0 c4753d0) {
        c4753d0.f54090a = null;
        while (true) {
            C4753d0 c4753d1 = this.f54099c;
            if (c4753d1 != C4753d0.f54089c) {
                C4753d0 c4753d2 = null;
                while (c4753d1 != null) {
                    C4753d0 c4753d3 = c4753d1.f54091b;
                    if (c4753d1.f54090a != null) {
                        c4753d2 = c4753d1;
                    } else if (c4753d2 != null) {
                        c4753d2.f54091b = c4753d3;
                        if (c4753d2.f54090a == null) {
                        }
                    } else if (!f54096g.g(this, c4753d1, c4753d3)) {
                    }
                    c4753d1 = c4753d3;
                }
                return;
            }
            return;
        }
    }
}
