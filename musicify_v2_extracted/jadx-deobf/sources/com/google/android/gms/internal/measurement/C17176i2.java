package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17176i2 {

    /* JADX INFO: renamed from: a */
    public static final C17190k2 f55225a;

    static {
        C17190k2 c17190k2;
        synchronized (C17183j2.class) {
            try {
                if (C17183j2.f55228b == null) {
                    C17190k2 c17190k3 = new C17190k2();
                    synchronized (C17183j2.class) {
                        if (C17183j2.f55228b != null) {
                            throw new IllegalStateException("init() already called");
                        }
                        C17183j2.f55228b = c17190k3;
                    }
                }
                c17190k2 = C17183j2.f55228b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f55225a = c17190k2;
    }
}
