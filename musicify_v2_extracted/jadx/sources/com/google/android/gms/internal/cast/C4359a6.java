package com.google.android.gms.internal.cast;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.a6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4359a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4354a1 f53059a = new C4354a1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53060b = K5.class.getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Logger f53061c;

    public final Logger a() {
        Logger logger = this.f53061c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f53059a) {
            try {
                Logger logger2 = this.f53061c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f53060b);
                this.f53061c = logger3;
                return logger3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
