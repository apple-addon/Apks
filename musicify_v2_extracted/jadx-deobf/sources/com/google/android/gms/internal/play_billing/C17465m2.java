package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p296O2.C4315j;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17465m2 extends AbstractC17443i0 {

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceFieldUpdater f55578a;

    /* JADX INFO: renamed from: b */
    public final AtomicReferenceFieldUpdater f55579b;

    /* JADX INFO: renamed from: c */
    public final AtomicReferenceFieldUpdater f55580c;

    /* JADX INFO: renamed from: d */
    public final AtomicReferenceFieldUpdater f55581d;

    /* JADX INFO: renamed from: e */
    public final AtomicReferenceFieldUpdater f55582e;

    public C17465m2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f55578a = atomicReferenceFieldUpdater;
        this.f55579b = atomicReferenceFieldUpdater2;
        this.f55580c = atomicReferenceFieldUpdater3;
        this.f55581d = atomicReferenceFieldUpdater4;
        this.f55582e = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17443i0
    /* JADX INFO: renamed from: a */
    public final void mo22027a(C17461l3 c17461l3, C17461l3 c17461l4) {
        this.f55579b.lazySet(c17461l3, c17461l4);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17443i0
    /* JADX INFO: renamed from: b */
    public final void mo22028b(C17461l3 c17461l3, Thread thread) {
        this.f55578a.lazySet(c17461l3, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17443i0
    /* JADX INFO: renamed from: c */
    public final boolean mo22029c(C17466m3 c17466m3, C17522z1 c17522z1, C17522z1 c17522z2) {
        return C4315j.m6558m(this.f55581d, c17466m3, c17522z1, c17522z2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17443i0
    /* JADX INFO: renamed from: d */
    public final boolean mo22030d(C17466m3 c17466m3, Object obj, Object obj2) {
        return C4315j.m6558m(this.f55582e, c17466m3, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17443i0
    /* JADX INFO: renamed from: e */
    public final boolean mo22031e(C17466m3 c17466m3, C17461l3 c17461l3, C17461l3 c17461l4) {
        return C4315j.m6558m(this.f55580c, c17466m3, c17461l3, c17461l4);
    }
}
