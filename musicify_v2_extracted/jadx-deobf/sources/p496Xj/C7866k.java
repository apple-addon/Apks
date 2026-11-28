package p496Xj;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Xj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7866k {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f26849b = AtomicReferenceFieldUpdater.newUpdater(C7866k.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f26850c = AtomicIntegerFieldUpdater.newUpdater(C7866k.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f26851d = AtomicIntegerFieldUpdater.newUpdater(C7866k.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f26852e = AtomicIntegerFieldUpdater.newUpdater(C7866k.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceArray<AbstractRunnableC7862g> f26853a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* JADX INFO: renamed from: a */
    public final AbstractRunnableC7862g m10312a(AbstractRunnableC7862g abstractRunnableC7862g) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f26850c;
        if (atomicIntegerFieldUpdater.get(this) - f26851d.get(this) == 127) {
            return abstractRunnableC7862g;
        }
        if (abstractRunnableC7862g.f26840b) {
            f26852e.incrementAndGet(this);
        }
        int i10 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray<AbstractRunnableC7862g> atomicReferenceArray = this.f26853a;
            if (atomicReferenceArray.get(i10) == null) {
                atomicReferenceArray.lazySet(i10, abstractRunnableC7862g);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractRunnableC7862g m10313b() {
        AbstractRunnableC7862g andSet;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f26851d;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 - f26850c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 + 1) && (andSet = this.f26853a.getAndSet(i11, null)) != null) {
                if (andSet.f26840b) {
                    f26852e.decrementAndGet(this);
                }
                return andSet;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractRunnableC7862g m10314c(int i10, boolean z10) {
        int i11 = i10 & 127;
        AtomicReferenceArray<AbstractRunnableC7862g> atomicReferenceArray = this.f26853a;
        AbstractRunnableC7862g abstractRunnableC7862g = atomicReferenceArray.get(i11);
        if (abstractRunnableC7862g != null && abstractRunnableC7862g.f26840b == z10) {
            while (!atomicReferenceArray.compareAndSet(i11, abstractRunnableC7862g, null)) {
                if (atomicReferenceArray.get(i11) != abstractRunnableC7862g) {
                }
            }
            if (z10) {
                f26852e.decrementAndGet(this);
            }
            return abstractRunnableC7862g;
        }
        return null;
    }
}
