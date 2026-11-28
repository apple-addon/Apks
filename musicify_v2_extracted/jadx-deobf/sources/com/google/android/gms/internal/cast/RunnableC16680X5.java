package com.google.android.gms.internal.cast;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.X5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC16680X5 extends AbstractOwnableSynchronizer implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C16759g6 f54467a;

    public /* synthetic */ RunnableC16680X5(C16759g6 c16759g6) {
        this.f54467a = c16759g6;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m20472a(Thread thread) {
        setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.f54467a.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
