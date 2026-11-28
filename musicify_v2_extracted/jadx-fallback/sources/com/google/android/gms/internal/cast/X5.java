package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X5 extends java.util.concurrent.locks.AbstractOwnableSynchronizer implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4407g6 f53031a;

    public /* synthetic */ X5(com.google.android.gms.internal.cast.C4407g6 r1) {
            r0 = this;
            r0.<init>()
            r0.f53031a = r1
            return
    }

    public final /* synthetic */ void a(java.lang.Thread r1) {
            r0 = this;
            r0.setExclusiveOwnerThread(r1)
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r0 = this;
            return
    }

    public final java.lang.String toString() {
            r0 = this;
            com.google.android.gms.internal.cast.g6 r0 = r0.f53031a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
