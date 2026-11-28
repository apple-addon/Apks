package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N5 extends L5 {
    @Override // com.google.android.gms.internal.cast.L5
    public final void a(S5 s10, Thread thread) {
        s10.f52987a = thread;
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final void b(S5 s10, S5 s11) {
        s10.f52988b = s11;
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean c(T5 t9, S5 s10, S5 s11) {
        synchronized (t9) {
            try {
                if (t9.f52998d != s10) {
                    return false;
                }
                t9.f52998d = s11;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean d(K5 k10, I5 i10, I5 i11) {
        synchronized (k10) {
            try {
                if (k10.f52997c != i10) {
                    return false;
                }
                k10.f52997c = i11;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final S5 e(K5 k10) {
        S5 s10;
        S5 s11 = S5.f52986c;
        synchronized (k10) {
            try {
                s10 = k10.f52998d;
                if (s10 != s11) {
                    k10.f52998d = s11;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return s10;
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final I5 f(K5 k10, I5 i10) {
        I5 i11;
        synchronized (k10) {
            try {
                i11 = k10.f52997c;
                if (i11 != i10) {
                    k10.f52997c = i10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i11;
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean g(T5 t9, Object obj, Object obj2) {
        synchronized (t9) {
            try {
                if (t9.f52996b != obj) {
                    return false;
                }
                t9.f52996b = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
