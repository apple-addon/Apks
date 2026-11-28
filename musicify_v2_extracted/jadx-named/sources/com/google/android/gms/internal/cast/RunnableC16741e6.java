package com.google.android.gms.internal.cast;

import p118F9.C1365k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.e6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC16741e6 extends AbstractC16569J5 implements Runnable {

    /* JADX INFO: renamed from: j */
    public final Runnable f54560j;

    public RunnableC16741e6(Runnable runnable) {
        runnable.getClass();
        this.f54560j = runnable;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16577K5
    /* JADX INFO: renamed from: q */
    public final String mo20412q() {
        String string = this.f54560j.toString();
        return C1365k.m2299c(new StringBuilder(string.length() + 7), "task=[", string, "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f54560j.run();
        } catch (Throwable th2) {
            if (AbstractC16648T5.f54431h.mo20432g(this, null, new C16553H5(th2))) {
                AbstractC16577K5.m20409s(this);
            }
            throw th2;
        }
    }
}
