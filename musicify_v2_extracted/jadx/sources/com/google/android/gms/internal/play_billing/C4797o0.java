package com.google.android.gms.internal.play_billing;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4797o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4831x f54151a = new C4831x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f54152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Logger f54153c;

    public C4797o0(Class cls) {
        this.f54152b = cls.getName();
    }

    public final Logger a() {
        Logger logger = this.f54153c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f54151a) {
            try {
                Logger logger2 = this.f54153c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f54152b);
                this.f54153c = logger3;
                return logger3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
