package Nj;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: Nj.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1695e<T> extends AbstractC1687a<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Thread f13614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC1696e0 f13615e;

    public C1695e(p108ei.e eVar, Thread thread, AbstractC1696e0 abstractC1696e0) {
        super(eVar, true);
        this.f13614d = thread;
        this.f13615e = abstractC1696e0;
    }

    @Override // Nj.C1733x0
    public final void K(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f13614d;
        if (kotlin.jvm.internal.l.c(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
