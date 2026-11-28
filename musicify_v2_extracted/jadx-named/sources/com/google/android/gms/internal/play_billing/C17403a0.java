package com.google.android.gms.internal.play_billing;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p292Nj.C4060K;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17403a0 extends AbstractC17398Z {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater<C17418d0, Thread> f55516a = AtomicReferenceFieldUpdater.newUpdater(C17418d0.class, Thread.class, CarrierLinkQueryParameters.ADAM_ID);

    /* JADX INFO: renamed from: b */
    public static final AtomicReferenceFieldUpdater<C17418d0, C17418d0> f55517b = AtomicReferenceFieldUpdater.newUpdater(C17418d0.class, C17418d0.class, "b");

    /* JADX INFO: renamed from: c */
    public static final AtomicReferenceFieldUpdater<? super AbstractC17423e0<?>, C17418d0> f55518c = AtomicReferenceFieldUpdater.newUpdater(AbstractC17423e0.class, C17418d0.class, "c");

    /* JADX INFO: renamed from: d */
    public static final AtomicReferenceFieldUpdater<? super AbstractC17423e0<?>, C17386W> f55519d = AtomicReferenceFieldUpdater.newUpdater(AbstractC17423e0.class, C17386W.class, "b");

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater<? super AbstractC17423e0<?>, Object> f55520e = AtomicReferenceFieldUpdater.newUpdater(AbstractC17423e0.class, Object.class, CarrierLinkQueryParameters.ADAM_ID);

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: a */
    public final C17386W mo22010a(AbstractC17394Y abstractC17394Y, C17386W c17386w) {
        return f55519d.getAndSet(abstractC17394Y, c17386w);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: b */
    public final C17418d0 mo22011b(AbstractC17394Y abstractC17394Y) {
        return f55518c.getAndSet(abstractC17394Y, C17418d0.f55534c);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: c */
    public final void mo22012c(C17418d0 c17418d0, C17418d0 c17418d1) {
        f55517b.lazySet(c17418d0, c17418d1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: d */
    public final void mo22013d(C17418d0 c17418d0, Thread thread) {
        f55516a.lazySet(c17418d0, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: e */
    public final boolean mo22014e(AbstractC17394Y abstractC17394Y, C17386W c17386w, C17386W c17386w2) {
        return C4060K.m6161m(f55519d, abstractC17394Y, c17386w, c17386w2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: f */
    public final boolean mo22015f(AbstractC17423e0 abstractC17423e0, Object obj, Object obj2) {
        return C4060K.m6161m(f55520e, abstractC17423e0, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: g */
    public final boolean mo22016g(AbstractC17423e0 abstractC17423e0, C17418d0 c17418d0, C17418d0 c17418d1) {
        return C4060K.m6161m(f55518c, abstractC17423e0, c17418d0, c17418d1);
    }
}
