package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4745b0 extends Z {
    @Override // com.google.android.gms.internal.play_billing.Z
    public final W a(Y y10, W w) {
        W w10;
        synchronized (y10) {
            try {
                w10 = y10.f54098b;
                if (w10 != w) {
                    y10.f54098b = w;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return w10;
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final C4753d0 b(Y y10) {
        C4753d0 c4753d0;
        C4753d0 c4753d1 = C4753d0.f54089c;
        synchronized (y10) {
            try {
                c4753d0 = y10.f54099c;
                if (c4753d0 != c4753d1) {
                    y10.f54099c = c4753d1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4753d0;
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final void c(C4753d0 c4753d0, C4753d0 c4753d1) {
        c4753d0.f54091b = c4753d1;
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final void d(C4753d0 c4753d0, Thread thread) {
        c4753d0.f54090a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean e(Y y10, W w, W w10) {
        synchronized (y10) {
            try {
                if (y10.f54098b != w) {
                    return false;
                }
                y10.f54098b = w10;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean f(AbstractC4757e0 abstractC4757e0, Object obj, Object obj2) {
        synchronized (abstractC4757e0) {
            try {
                if (abstractC4757e0.f54097a != obj) {
                    return false;
                }
                abstractC4757e0.f54097a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean g(AbstractC4757e0 abstractC4757e0, C4753d0 c4753d0, C4753d0 c4753d1) {
        synchronized (abstractC4757e0) {
            try {
                if (abstractC4757e0.f54099c != c4753d0) {
                    return false;
                }
                abstractC4757e0.f54099c = c4753d1;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
