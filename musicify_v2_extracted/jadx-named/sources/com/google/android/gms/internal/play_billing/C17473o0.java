package com.google.android.gms.internal.play_billing;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17473o0 {

    /* JADX INFO: renamed from: a */
    public final C17512x f55596a = new C17512x();

    /* JADX INFO: renamed from: b */
    public final String f55597b;

    /* JADX INFO: renamed from: c */
    public volatile Logger f55598c;

    public C17473o0(Class cls) {
        this.f55597b = cls.getName();
    }

    /* JADX INFO: renamed from: a */
    public final Logger m22124a() {
        Logger logger = this.f55598c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f55596a) {
            try {
                Logger logger2 = this.f55598c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f55597b);
                this.f55598c = logger3;
                return logger3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
