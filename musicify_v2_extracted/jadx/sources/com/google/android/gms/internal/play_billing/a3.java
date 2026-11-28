package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a3 extends AbstractC4773i0 {
    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final void a(l3 l3Var, l3 l3Var2) {
        l3Var.f54130b = l3Var2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final void b(l3 l3Var, Thread thread) {
        l3Var.f54129a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final boolean c(m3 m3Var, C4841z1 c4841z1, C4841z1 c4841z2) {
        synchronized (m3Var) {
            try {
                if (m3Var.f54143b != c4841z1) {
                    return false;
                }
                m3Var.f54143b = c4841z2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final boolean d(m3 m3Var, Object obj, Object obj2) {
        synchronized (m3Var) {
            try {
                if (m3Var.f54142a != obj) {
                    return false;
                }
                m3Var.f54142a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final boolean e(m3 m3Var, l3 l3Var, l3 l3Var2) {
        synchronized (m3Var) {
            try {
                if (m3Var.f54144c != l3Var) {
                    return false;
                }
                m3Var.f54144c = l3Var2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
