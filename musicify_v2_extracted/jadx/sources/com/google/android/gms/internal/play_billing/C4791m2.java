package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4791m2 extends AbstractC4773i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f54133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f54134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f54135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f54136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f54137e;

    public C4791m2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f54133a = atomicReferenceFieldUpdater;
        this.f54134b = atomicReferenceFieldUpdater2;
        this.f54135c = atomicReferenceFieldUpdater3;
        this.f54136d = atomicReferenceFieldUpdater4;
        this.f54137e = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final void a(l3 l3Var, l3 l3Var2) {
        this.f54134b.lazySet(l3Var, l3Var2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final void b(l3 l3Var, Thread thread) {
        this.f54133a.lazySet(l3Var, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final boolean c(m3 m3Var, C4841z1 c4841z1, C4841z1 c4841z2) {
        return O2.j.m(this.f54136d, m3Var, c4841z1, c4841z2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final boolean d(m3 m3Var, Object obj, Object obj2) {
        return O2.j.m(this.f54137e, m3Var, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final boolean e(m3 m3Var, l3 l3Var, l3 l3Var2) {
        return O2.j.m(this.f54135c, m3Var, l3Var, l3Var2);
    }
}
