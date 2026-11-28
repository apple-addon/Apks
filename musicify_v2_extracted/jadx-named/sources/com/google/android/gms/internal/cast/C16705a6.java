package com.google.android.gms.internal.cast;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.a6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16705a6 {

    /* JADX INFO: renamed from: a */
    public final C16700a1 f54496a = new C16700a1();

    /* JADX INFO: renamed from: b */
    public final String f54497b = AbstractC16577K5.class.getName();

    /* JADX INFO: renamed from: c */
    public volatile Logger f54498c;

    /* JADX INFO: renamed from: a */
    public final Logger m20488a() {
        Logger logger = this.f54498c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f54496a) {
            try {
                Logger logger2 = this.f54498c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f54497b);
                this.f54498c = logger3;
                return logger3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
