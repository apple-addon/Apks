package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17406a3 extends AbstractC17443i0 {
    @Override // com.google.android.gms.internal.play_billing.AbstractC17443i0
    /* JADX INFO: renamed from: a */
    public final void mo22027a(C17461l3 c17461l3, C17461l3 c17461l4) {
        c17461l3.f55575b = c17461l4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17443i0
    /* JADX INFO: renamed from: b */
    public final void mo22028b(C17461l3 c17461l3, Thread thread) {
        c17461l3.f55574a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17443i0
    /* JADX INFO: renamed from: c */
    public final boolean mo22029c(C17466m3 c17466m3, C17522z1 c17522z1, C17522z1 c17522z2) {
        synchronized (c17466m3) {
            try {
                if (c17466m3.f55588b != c17522z1) {
                    return false;
                }
                c17466m3.f55588b = c17522z2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17443i0
    /* JADX INFO: renamed from: d */
    public final boolean mo22030d(C17466m3 c17466m3, Object obj, Object obj2) {
        synchronized (c17466m3) {
            try {
                if (c17466m3.f55587a != obj) {
                    return false;
                }
                c17466m3.f55587a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17443i0
    /* JADX INFO: renamed from: e */
    public final boolean mo22031e(C17466m3 c17466m3, C17461l3 c17461l3, C17461l3 c17461l4) {
        synchronized (c17466m3) {
            try {
                if (c17466m3.f55589c != c17461l3) {
                    return false;
                }
                c17466m3.f55589c = c17461l4;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
