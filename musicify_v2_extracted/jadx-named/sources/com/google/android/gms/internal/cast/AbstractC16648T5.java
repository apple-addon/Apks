package com.google.android.gms.internal.cast;

import java.util.logging.Level;
import java.util.logging.Logger;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.T5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16648T5<V> extends AbstractC16709b1 implements InterfaceFutureC8297q<V> {

    /* JADX INFO: renamed from: e */
    public static final Object f54428e = new Object();

    /* JADX INFO: renamed from: f */
    public static final C16705a6 f54429f = new C16705a6();

    /* JADX INFO: renamed from: g */
    public static final boolean f54430g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC16585L5 f54431h;

    /* JADX INFO: renamed from: b */
    public volatile Object f54432b;

    /* JADX INFO: renamed from: c */
    public volatile C16561I5 f54433c;

    /* JADX INFO: renamed from: d */
    public volatile C16640S5 f54434d;

    static {
        boolean z10;
        AbstractC16585L5 c16601n5;
        Throwable th2;
        Throwable th3;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f54430g = z10;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th4 = null;
        if (property == null || property.contains("Android")) {
            try {
                c16601n5 = new C16632R5();
            } catch (Error | Exception e10) {
                try {
                    c16601n5 = new C16593M5();
                } catch (Error | Exception e11) {
                    th4 = e11;
                    c16601n5 = new C16601N5();
                }
                th2 = th4;
                th3 = e10;
            }
        } else {
            try {
                c16601n5 = new C16593M5();
            } catch (NoClassDefFoundError unused2) {
                c16601n5 = new C16601N5();
            }
        }
        th2 = null;
        th3 = null;
        f54431h = c16601n5;
        if (th2 != null) {
            C16705a6 c16705a6 = f54429f;
            Logger loggerM20488a = c16705a6.m20488a();
            Level level = Level.SEVERE;
            loggerM20488a.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th3);
            c16705a6.m20488a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    public AbstractC16648T5() {
        super(1);
    }

    /* JADX INFO: renamed from: a */
    public final void m20457a(C16640S5 c16640s5) {
        c16640s5.f54423a = null;
        while (true) {
            C16640S5 c16640s6 = this.f54434d;
            if (c16640s6 != C16640S5.f54422c) {
                C16640S5 c16640s7 = null;
                while (c16640s6 != null) {
                    C16640S5 c16640s8 = c16640s6.f54424b;
                    if (c16640s6.f54423a != null) {
                        c16640s7 = c16640s6;
                    } else if (c16640s7 != null) {
                        c16640s7.f54424b = c16640s8;
                        if (c16640s7.f54423a == null) {
                        }
                    } else if (!f54431h.mo20428c(this, c16640s6, c16640s8)) {
                    }
                    c16640s6 = c16640s8;
                }
                return;
            }
            return;
        }
    }
}
