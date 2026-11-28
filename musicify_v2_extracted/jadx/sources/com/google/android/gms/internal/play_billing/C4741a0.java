package com.google.android.gms.internal.play_billing;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4741a0 extends Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<C4753d0, Thread> f54071a = AtomicReferenceFieldUpdater.newUpdater(C4753d0.class, Thread.class, CarrierLinkQueryParameters.ADAM_ID);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<C4753d0, C4753d0> f54072b = AtomicReferenceFieldUpdater.newUpdater(C4753d0.class, C4753d0.class, "b");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<? super AbstractC4757e0<?>, C4753d0> f54073c = AtomicReferenceFieldUpdater.newUpdater(AbstractC4757e0.class, C4753d0.class, "c");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<? super AbstractC4757e0<?>, W> f54074d = AtomicReferenceFieldUpdater.newUpdater(AbstractC4757e0.class, W.class, "b");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<? super AbstractC4757e0<?>, Object> f54075e = AtomicReferenceFieldUpdater.newUpdater(AbstractC4757e0.class, Object.class, CarrierLinkQueryParameters.ADAM_ID);

    @Override // com.google.android.gms.internal.play_billing.Z
    public final W a(Y y10, W w) {
        return f54074d.getAndSet(y10, w);
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final C4753d0 b(Y y10) {
        return f54073c.getAndSet(y10, C4753d0.f54089c);
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final void c(C4753d0 c4753d0, C4753d0 c4753d1) {
        f54072b.lazySet(c4753d0, c4753d1);
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final void d(C4753d0 c4753d0, Thread thread) {
        f54071a.lazySet(c4753d0, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean e(Y y10, W w, W w10) {
        return Nj.K.m(f54074d, y10, w, w10);
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean f(AbstractC4757e0 abstractC4757e0, Object obj, Object obj2) {
        return Nj.K.m(f54075e, abstractC4757e0, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean g(AbstractC4757e0 abstractC4757e0, C4753d0 c4753d0, C4753d0 c4753d1) {
        return Nj.K.m(f54073c, abstractC4757e0, c4753d0, c4753d1);
    }
}
