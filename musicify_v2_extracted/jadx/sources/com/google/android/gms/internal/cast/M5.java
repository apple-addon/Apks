package com.google.android.gms.internal.cast;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M5 extends L5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<S5, Thread> f52955a = AtomicReferenceFieldUpdater.newUpdater(S5.class, Thread.class, CarrierLinkQueryParameters.ADAM_ID);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<S5, S5> f52956b = AtomicReferenceFieldUpdater.newUpdater(S5.class, S5.class, "b");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<? super T5<?>, S5> f52957c = AtomicReferenceFieldUpdater.newUpdater(T5.class, S5.class, "d");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<? super T5<?>, I5> f52958d = AtomicReferenceFieldUpdater.newUpdater(T5.class, I5.class, "c");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<? super T5<?>, Object> f52959e = AtomicReferenceFieldUpdater.newUpdater(T5.class, Object.class, "b");

    @Override // com.google.android.gms.internal.cast.L5
    public final void a(S5 s10, Thread thread) {
        f52955a.lazySet(s10, thread);
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final void b(S5 s10, S5 s11) {
        f52956b.lazySet(s10, s11);
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean c(T5 t9, S5 s10, S5 s11) {
        AtomicReferenceFieldUpdater<? super T5<?>, S5> atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f52957c;
            if (atomicReferenceFieldUpdater.compareAndSet(t9, s10, s11)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(t9) == s10);
        return false;
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean d(K5 k10, I5 i10, I5 i11) {
        AtomicReferenceFieldUpdater<? super T5<?>, I5> atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f52958d;
            if (atomicReferenceFieldUpdater.compareAndSet(k10, i10, i11)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(k10) == i10);
        return false;
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final S5 e(K5 k10) {
        return f52957c.getAndSet(k10, S5.f52986c);
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final I5 f(K5 k10, I5 i10) {
        return f52958d.getAndSet(k10, i10);
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean g(T5 t9, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater<? super T5<?>, Object> atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f52959e;
            if (atomicReferenceFieldUpdater.compareAndSet(t9, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(t9) == obj);
        return false;
    }
}
