package com.google.android.gms.internal.cast;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.M5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16593M5 extends AbstractC16585L5 {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater<C16640S5, Thread> f54391a = AtomicReferenceFieldUpdater.newUpdater(C16640S5.class, Thread.class, CarrierLinkQueryParameters.ADAM_ID);

    /* JADX INFO: renamed from: b */
    public static final AtomicReferenceFieldUpdater<C16640S5, C16640S5> f54392b = AtomicReferenceFieldUpdater.newUpdater(C16640S5.class, C16640S5.class, "b");

    /* JADX INFO: renamed from: c */
    public static final AtomicReferenceFieldUpdater<? super AbstractC16648T5<?>, C16640S5> f54393c = AtomicReferenceFieldUpdater.newUpdater(AbstractC16648T5.class, C16640S5.class, "d");

    /* JADX INFO: renamed from: d */
    public static final AtomicReferenceFieldUpdater<? super AbstractC16648T5<?>, C16561I5> f54394d = AtomicReferenceFieldUpdater.newUpdater(AbstractC16648T5.class, C16561I5.class, "c");

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater<? super AbstractC16648T5<?>, Object> f54395e = AtomicReferenceFieldUpdater.newUpdater(AbstractC16648T5.class, Object.class, "b");

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: a */
    public final void mo20426a(C16640S5 c16640s5, Thread thread) {
        f54391a.lazySet(c16640s5, thread);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: b */
    public final void mo20427b(C16640S5 c16640s5, C16640S5 c16640s6) {
        f54392b.lazySet(c16640s5, c16640s6);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: c */
    public final boolean mo20428c(AbstractC16648T5 abstractC16648T5, C16640S5 c16640s5, C16640S5 c16640s6) {
        AtomicReferenceFieldUpdater<? super AbstractC16648T5<?>, C16640S5> atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f54393c;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC16648T5, c16640s5, c16640s6)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC16648T5) == c16640s5);
        return false;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: d */
    public final boolean mo20429d(AbstractC16577K5 abstractC16577K5, C16561I5 c16561i5, C16561I5 c16561i6) {
        AtomicReferenceFieldUpdater<? super AbstractC16648T5<?>, C16561I5> atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f54394d;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC16577K5, c16561i5, c16561i6)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC16577K5) == c16561i5);
        return false;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: e */
    public final C16640S5 mo20430e(AbstractC16577K5 abstractC16577K5) {
        return f54393c.getAndSet(abstractC16577K5, C16640S5.f54422c);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: f */
    public final C16561I5 mo20431f(AbstractC16577K5 abstractC16577K5, C16561I5 c16561i5) {
        return f54394d.getAndSet(abstractC16577K5, c16561i5);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: g */
    public final boolean mo20432g(AbstractC16648T5 abstractC16648T5, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater<? super AbstractC16648T5<?>, Object> atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f54395e;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC16648T5, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC16648T5) == obj);
        return false;
    }
}
