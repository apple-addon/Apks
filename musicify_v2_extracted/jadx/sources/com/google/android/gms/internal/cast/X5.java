package com.google.android.gms.internal.cast;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X5 extends AbstractOwnableSynchronizer implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4407g6 f53031a;

    public /* synthetic */ X5(C4407g6 c4407g6) {
        this.f53031a = c4407g6;
    }

    public final /* synthetic */ void a(Thread thread) {
        setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.f53031a.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
