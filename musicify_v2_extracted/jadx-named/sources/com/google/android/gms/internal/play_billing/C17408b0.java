package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17408b0 extends AbstractC17398Z {
    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: a */
    public final C17386W mo22010a(AbstractC17394Y abstractC17394Y, C17386W c17386w) {
        C17386W c17386w2;
        synchronized (abstractC17394Y) {
            try {
                c17386w2 = abstractC17394Y.f55543b;
                if (c17386w2 != c17386w) {
                    abstractC17394Y.f55543b = c17386w;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c17386w2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: b */
    public final C17418d0 mo22011b(AbstractC17394Y abstractC17394Y) {
        C17418d0 c17418d0;
        C17418d0 c17418d1 = C17418d0.f55534c;
        synchronized (abstractC17394Y) {
            try {
                c17418d0 = abstractC17394Y.f55544c;
                if (c17418d0 != c17418d1) {
                    abstractC17394Y.f55544c = c17418d1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c17418d0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: c */
    public final void mo22012c(C17418d0 c17418d0, C17418d0 c17418d1) {
        c17418d0.f55536b = c17418d1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: d */
    public final void mo22013d(C17418d0 c17418d0, Thread thread) {
        c17418d0.f55535a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: e */
    public final boolean mo22014e(AbstractC17394Y abstractC17394Y, C17386W c17386w, C17386W c17386w2) {
        synchronized (abstractC17394Y) {
            try {
                if (abstractC17394Y.f55543b != c17386w) {
                    return false;
                }
                abstractC17394Y.f55543b = c17386w2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: f */
    public final boolean mo22015f(AbstractC17423e0 abstractC17423e0, Object obj, Object obj2) {
        synchronized (abstractC17423e0) {
            try {
                if (abstractC17423e0.f55542a != obj) {
                    return false;
                }
                abstractC17423e0.f55542a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: g */
    public final boolean mo22016g(AbstractC17423e0 abstractC17423e0, C17418d0 c17418d0, C17418d0 c17418d1) {
        synchronized (abstractC17423e0) {
            try {
                if (abstractC17423e0.f55544c != c17418d0) {
                    return false;
                }
                abstractC17423e0.f55544c = c17418d1;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
