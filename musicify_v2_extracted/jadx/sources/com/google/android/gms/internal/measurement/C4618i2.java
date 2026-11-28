package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4618i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4632k2 f53781a;

    static {
        C4632k2 c4632k2;
        synchronized (C4625j2.class) {
            try {
                if (C4625j2.f53784b == null) {
                    C4632k2 c4632k3 = new C4632k2();
                    synchronized (C4625j2.class) {
                        if (C4625j2.f53784b != null) {
                            throw new IllegalStateException("init() already called");
                        }
                        C4625j2.f53784b = c4632k3;
                    }
                }
                c4632k2 = C4625j2.f53784b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f53781a = c4632k2;
    }
}
