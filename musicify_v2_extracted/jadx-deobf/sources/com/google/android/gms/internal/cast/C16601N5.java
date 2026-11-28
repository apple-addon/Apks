package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.N5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16601N5 extends AbstractC16585L5 {
    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: a */
    public final void mo20426a(C16640S5 c16640s5, Thread thread) {
        c16640s5.f54423a = thread;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: b */
    public final void mo20427b(C16640S5 c16640s5, C16640S5 c16640s6) {
        c16640s5.f54424b = c16640s6;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: c */
    public final boolean mo20428c(AbstractC16648T5 abstractC16648T5, C16640S5 c16640s5, C16640S5 c16640s6) {
        synchronized (abstractC16648T5) {
            try {
                if (abstractC16648T5.f54434d != c16640s5) {
                    return false;
                }
                abstractC16648T5.f54434d = c16640s6;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: d */
    public final boolean mo20429d(AbstractC16577K5 abstractC16577K5, C16561I5 c16561i5, C16561I5 c16561i6) {
        synchronized (abstractC16577K5) {
            try {
                if (abstractC16577K5.f54433c != c16561i5) {
                    return false;
                }
                abstractC16577K5.f54433c = c16561i6;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: e */
    public final C16640S5 mo20430e(AbstractC16577K5 abstractC16577K5) {
        C16640S5 c16640s5;
        C16640S5 c16640s6 = C16640S5.f54422c;
        synchronized (abstractC16577K5) {
            try {
                c16640s5 = abstractC16577K5.f54434d;
                if (c16640s5 != c16640s6) {
                    abstractC16577K5.f54434d = c16640s6;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16640s5;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: f */
    public final C16561I5 mo20431f(AbstractC16577K5 abstractC16577K5, C16561I5 c16561i5) {
        C16561I5 c16561i6;
        synchronized (abstractC16577K5) {
            try {
                c16561i6 = abstractC16577K5.f54433c;
                if (c16561i6 != c16561i5) {
                    abstractC16577K5.f54433c = c16561i5;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16561i6;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: g */
    public final boolean mo20432g(AbstractC16648T5 abstractC16648T5, Object obj, Object obj2) {
        synchronized (abstractC16648T5) {
            try {
                if (abstractC16648T5.f54432b != obj) {
                    return false;
                }
                abstractC16648T5.f54432b = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
