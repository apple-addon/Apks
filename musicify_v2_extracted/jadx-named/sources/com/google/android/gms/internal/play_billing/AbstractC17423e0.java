package com.google.android.gms.internal.play_billing;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17423e0<V> extends AbstractC17497t0 implements InterfaceFutureC17478p0<V> {

    /* JADX INFO: renamed from: d */
    public static final Object f55538d = new Object();

    /* JADX INFO: renamed from: e */
    public static final C17473o0 f55539e = new C17473o0(AbstractC17394Y.class);

    /* JADX INFO: renamed from: f */
    public static final boolean f55540f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC17398Z f55541g;

    /* JADX INFO: renamed from: a */
    public volatile Object f55542a;

    /* JADX INFO: renamed from: b */
    public volatile C17386W f55543b;

    /* JADX INFO: renamed from: c */
    public volatile C17418d0 f55544c;

    static {
        boolean z10;
        AbstractC17398Z c17408b0;
        Throwable th2;
        Throwable th3;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f55540f = z10;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th4 = null;
        if (property == null || property.contains("Android")) {
            try {
                c17408b0 = new C17413c0();
            } catch (Error | Exception e10) {
                try {
                    c17408b0 = new C17403a0();
                } catch (Error | Exception e11) {
                    th4 = e11;
                    c17408b0 = new C17408b0();
                }
                th2 = th4;
                th3 = e10;
            }
        } else {
            try {
                c17408b0 = new C17403a0();
            } catch (NoClassDefFoundError unused2) {
                c17408b0 = new C17408b0();
            }
        }
        th2 = null;
        th3 = null;
        f55541g = c17408b0;
        if (th2 != null) {
            C17473o0 c17473o0 = f55539e;
            Logger loggerM22124a = c17473o0.m22124a();
            Level level = Level.SEVERE;
            loggerM22124a.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th3);
            c17473o0.m22124a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m22049b(C17418d0 c17418d0) {
        c17418d0.f55535a = null;
        while (true) {
            C17418d0 c17418d1 = this.f55544c;
            if (c17418d1 != C17418d0.f55534c) {
                C17418d0 c17418d2 = null;
                while (c17418d1 != null) {
                    C17418d0 c17418d3 = c17418d1.f55536b;
                    if (c17418d1.f55535a != null) {
                        c17418d2 = c17418d1;
                    } else if (c17418d2 != null) {
                        c17418d2.f55536b = c17418d3;
                        if (c17418d2.f55535a == null) {
                        }
                    } else if (!f55541g.mo22016g(this, c17418d1, c17418d3)) {
                    }
                    c17418d1 = c17418d3;
                }
                return;
            }
            return;
        }
    }
}
