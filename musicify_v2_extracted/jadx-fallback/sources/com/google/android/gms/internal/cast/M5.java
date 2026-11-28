package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M5 extends com.google.android.gms.internal.cast.L5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.android.gms.internal.cast.S5, java.lang.Thread> f52955a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.android.gms.internal.cast.S5, com.google.android.gms.internal.cast.S5> f52956b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<? super com.google.android.gms.internal.cast.T5<?>, com.google.android.gms.internal.cast.S5> f52957c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<? super com.google.android.gms.internal.cast.T5<?>, com.google.android.gms.internal.cast.I5> f52958d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<? super com.google.android.gms.internal.cast.T5<?>, java.lang.Object> f52959e = null;

    static {
            java.lang.Class<java.lang.Thread> r0 = java.lang.Thread.class
            java.lang.String r1 = "a"
            java.lang.Class<com.google.android.gms.internal.cast.S5> r2 = com.google.android.gms.internal.cast.S5.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            com.google.android.gms.internal.cast.M5.f52955a = r0
            java.lang.String r0 = "b"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r2, r0)
            com.google.android.gms.internal.cast.M5.f52956b = r1
            java.lang.String r1 = "d"
            java.lang.Class<com.google.android.gms.internal.cast.T5> r3 = com.google.android.gms.internal.cast.T5.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r2, r1)
            com.google.android.gms.internal.cast.M5.f52957c = r1
            java.lang.Class<com.google.android.gms.internal.cast.I5> r1 = com.google.android.gms.internal.cast.I5.class
            java.lang.String r2 = "c"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r1, r2)
            com.google.android.gms.internal.cast.M5.f52958d = r1
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r1, r0)
            com.google.android.gms.internal.cast.M5.f52959e = r0
            return
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final void a(com.google.android.gms.internal.cast.S5 r1, java.lang.Thread r2) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.android.gms.internal.cast.S5, java.lang.Thread> r0 = com.google.android.gms.internal.cast.M5.f52955a
            r0.lazySet(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final void b(com.google.android.gms.internal.cast.S5 r1, com.google.android.gms.internal.cast.S5 r2) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.android.gms.internal.cast.S5, com.google.android.gms.internal.cast.S5> r0 = com.google.android.gms.internal.cast.M5.f52956b
            r0.lazySet(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean c(com.google.android.gms.internal.cast.T5 r2, com.google.android.gms.internal.cast.S5 r3, com.google.android.gms.internal.cast.S5 r4) {
            r1 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater<? super com.google.android.gms.internal.cast.T5<?>, com.google.android.gms.internal.cast.S5> r1 = com.google.android.gms.internal.cast.M5.f52957c
            boolean r0 = r1.compareAndSet(r2, r3, r4)
            if (r0 == 0) goto La
            r1 = 1
            return r1
        La:
            java.lang.Object r1 = r1.get(r2)
            if (r1 == r3) goto L0
            r1 = 0
            return r1
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean d(com.google.android.gms.internal.cast.K5 r2, com.google.android.gms.internal.cast.I5 r3, com.google.android.gms.internal.cast.I5 r4) {
            r1 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater<? super com.google.android.gms.internal.cast.T5<?>, com.google.android.gms.internal.cast.I5> r1 = com.google.android.gms.internal.cast.M5.f52958d
            boolean r0 = r1.compareAndSet(r2, r3, r4)
            if (r0 == 0) goto La
            r1 = 1
            return r1
        La:
            java.lang.Object r1 = r1.get(r2)
            if (r1 == r3) goto L0
            r1 = 0
            return r1
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final com.google.android.gms.internal.cast.S5 e(com.google.android.gms.internal.cast.K5 r2) {
            r1 = this;
            com.google.android.gms.internal.cast.S5 r1 = com.google.android.gms.internal.cast.S5.f52986c
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater<? super com.google.android.gms.internal.cast.T5<?>, com.google.android.gms.internal.cast.S5> r0 = com.google.android.gms.internal.cast.M5.f52957c
            java.lang.Object r1 = r0.getAndSet(r2, r1)
            com.google.android.gms.internal.cast.S5 r1 = (com.google.android.gms.internal.cast.S5) r1
            return r1
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final com.google.android.gms.internal.cast.I5 f(com.google.android.gms.internal.cast.K5 r1, com.google.android.gms.internal.cast.I5 r2) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater<? super com.google.android.gms.internal.cast.T5<?>, com.google.android.gms.internal.cast.I5> r0 = com.google.android.gms.internal.cast.M5.f52958d
            java.lang.Object r0 = r0.getAndSet(r1, r2)
            com.google.android.gms.internal.cast.I5 r0 = (com.google.android.gms.internal.cast.I5) r0
            return r0
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean g(com.google.android.gms.internal.cast.T5 r2, java.lang.Object r3, java.lang.Object r4) {
            r1 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater<? super com.google.android.gms.internal.cast.T5<?>, java.lang.Object> r1 = com.google.android.gms.internal.cast.M5.f52959e
            boolean r0 = r1.compareAndSet(r2, r3, r4)
            if (r0 == 0) goto La
            r1 = 1
            return r1
        La:
            java.lang.Object r1 = r1.get(r2)
            if (r1 == r3) goto L0
            r1 = 0
            return r1
    }
}
