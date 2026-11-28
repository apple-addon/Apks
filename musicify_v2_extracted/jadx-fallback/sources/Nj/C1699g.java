package Nj;

/* JADX INFO: renamed from: Nj.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1699g {
    public static Nj.O a(Nj.G r1, p108ei.e r2, Nj.I r3, p308oi.p r4, int r5) {
            r0 = r5 & 1
            if (r0 == 0) goto L6
            ei.f r2 = p108ei.f.f57341a
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lc
            Nj.I r3 = Nj.I.DEFAULT
        Lc:
            ei.e r1 = Nj.A.b(r1, r2)
            r3.getClass()
            Nj.I r2 = Nj.I.LAZY
            if (r3 != r2) goto L1d
            Nj.z0 r2 = new Nj.z0
            r2.<init>(r1, r4)
            goto L23
        L1d:
            Nj.O r2 = new Nj.O
            r5 = 1
            r2.<init>(r1, r5)
        L23:
            r2.B0(r3, r2, r4)
            return r2
    }

    public static final Nj.J0 b(Nj.G r1, p108ei.e r2, Nj.I r3, p308oi.p r4) {
            ei.e r1 = Nj.A.b(r1, r2)
            r3.getClass()
            Nj.I r2 = Nj.I.LAZY
            if (r3 != r2) goto L11
            Nj.A0 r2 = new Nj.A0
            r2.<init>(r1, r4)
            goto L17
        L11:
            Nj.J0 r2 = new Nj.J0
            r0 = 1
            r2.<init>(r1, r0)
        L17:
            r2.B0(r3, r2, r4)
            return r2
    }

    public static /* synthetic */ Nj.J0 c(Nj.G r1, p108ei.e r2, Nj.I r3, p308oi.p r4, int r5) {
            r0 = r5 & 1
            if (r0 == 0) goto L6
            ei.f r2 = p108ei.f.f57341a
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lc
            Nj.I r3 = Nj.I.DEFAULT
        Lc:
            Nj.J0 r1 = b(r1, r2, r3, r4)
            return r1
    }

    public static final <T> T d(p108ei.e r6, p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r7) throws java.lang.InterruptedException {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            ei.d$a r1 = ei.d.a.f57340a
            ei.e$a r2 = r6.get(r1)
            ei.d r2 = (p108ei.d) r2
            ei.f r3 = p108ei.f.f57341a
            r4 = 1
            if (r2 != 0) goto L2c
            Nj.e0 r2 = Nj.N0.a()
            ei.e r6 = r6.plus(r2)
            ei.e r6 = Nj.A.a(r3, r6, r4)
            Xj.c r3 = Nj.Y.f13596a
            if (r6 == r3) goto L4c
            ei.e$a r1 = r6.get(r1)
            if (r1 != 0) goto L4c
            ei.e r6 = r6.plus(r3)
            goto L4c
        L2c:
            boolean r5 = r2 instanceof Nj.AbstractC1696e0
            if (r5 == 0) goto L32
            Nj.e0 r2 = (Nj.AbstractC1696e0) r2
        L32:
            java.lang.ThreadLocal<Nj.e0> r2 = Nj.N0.f13574a
            java.lang.Object r2 = r2.get()
            Nj.e0 r2 = (Nj.AbstractC1696e0) r2
            ei.e r6 = Nj.A.a(r3, r6, r4)
            Xj.c r3 = Nj.Y.f13596a
            if (r6 == r3) goto L4c
            ei.e$a r1 = r6.get(r1)
            if (r1 != 0) goto L4c
            ei.e r6 = r6.plus(r3)
        L4c:
            Nj.e r1 = new Nj.e
            r1.<init>(r6, r0, r2)
            Nj.I r6 = Nj.I.DEFAULT
            r1.B0(r6, r1, r7)
            r6 = 0
            Nj.e0 r7 = r1.f13615e
            if (r7 == 0) goto L60
            int r0 = Nj.AbstractC1696e0.f13616e
            r7.D0(r6)
        L60:
            if (r7 == 0) goto L69
            long r2 = r7.L0()     // Catch: java.lang.Throwable -> L67
            goto L6e
        L67:
            r0 = move-exception
            goto La6
        L69:
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L6e:
            boolean r0 = r1.z()     // Catch: java.lang.Throwable -> L67
            if (r0 != 0) goto L86
            java.util.concurrent.locks.LockSupport.parkNanos(r1, r2)     // Catch: java.lang.Throwable -> L67
            boolean r0 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto L60
            java.lang.InterruptedException r0 = new java.lang.InterruptedException     // Catch: java.lang.Throwable -> L67
            r0.<init>()     // Catch: java.lang.Throwable -> L67
            r1.P(r0)     // Catch: java.lang.Throwable -> L67
            goto L60
        L86:
            if (r7 == 0) goto L8d
            int r0 = Nj.AbstractC1696e0.f13616e
            r7.z0(r6)
        L8d:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = Nj.C1733x0.f13666a
            java.lang.Object r6 = r6.get(r1)
            java.lang.Object r6 = Nj.y0.a(r6)
            boolean r7 = r6 instanceof Nj.C1726u
            if (r7 == 0) goto L9f
            r7 = r6
            Nj.u r7 = (Nj.C1726u) r7
            goto La0
        L9f:
            r7 = 0
        La0:
            if (r7 != 0) goto La3
            return r6
        La3:
            java.lang.Throwable r6 = r7.f13662a
            throw r6
        La6:
            if (r7 == 0) goto Lad
            int r1 = Nj.AbstractC1696e0.f13616e
            r7.z0(r6)
        Lad:
            throw r0
    }

    public static /* synthetic */ java.lang.Object e(p308oi.p r1) throws java.lang.InterruptedException {
            ei.f r0 = p108ei.f.f57341a
            java.lang.Object r1 = d(r0, r1)
            return r1
    }

    public static final <T> java.lang.Object f(p108ei.e r5, p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super T> r7) {
            r0 = 0
            ei.e r1 = r7.getContext()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            Nj.x r3 = new Nj.x
            r3.<init>(r0)
            java.lang.Object r2 = r5.fold(r2, r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L1d
            ei.e r5 = r1.plus(r5)
            goto L21
        L1d:
            ei.e r5 = Nj.A.a(r1, r5, r0)
        L21:
            Nj.C1727u0.i(r5)
            r2 = 1
            if (r5 != r1) goto L31
            Uj.u r0 = new Uj.u
            r0.<init>(r7, r5)
            java.lang.Object r5 = H1.a.l(r0, r2, r0, r6)
            goto L9c
        L31:
            ei.d$a r3 = ei.d.a.f57340a
            ei.e$a r4 = r5.get(r3)
            ei.e$a r1 = r1.get(r3)
            boolean r1 = kotlin.jvm.internal.l.c(r4, r1)
            if (r1 == 0) goto L5b
            Nj.U0 r0 = new Nj.U0
            r0.<init>(r7, r5)
            r5 = 0
            ei.e r7 = r0.f13599c
            java.lang.Object r5 = Uj.C.c(r7, r5)
            java.lang.Object r6 = H1.a.l(r0, r2, r0, r6)     // Catch: java.lang.Throwable -> L56
            Uj.C.a(r7, r5)
            r5 = r6
            goto L9c
        L56:
            r6 = move-exception
            Uj.C.a(r7, r5)
            throw r6
        L5b:
            Nj.V r1 = new Nj.V
            r1.<init>(r7, r5)
            kotlin.coroutines.Continuation r5 = com.apple.android.music.library3.W.b(r1, r1, r6)     // Catch: java.lang.Throwable -> L9f
            kotlin.coroutines.Continuation r5 = com.apple.android.music.library3.W.c(r5)     // Catch: java.lang.Throwable -> L9f
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L9f
            Uj.C2509h.a(r6, r5)     // Catch: java.lang.Throwable -> L9f
        L6d:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = Nj.V.f13590e
            int r6 = r5.get(r1)
            if (r6 == 0) goto L94
            r5 = 2
            if (r6 != r5) goto L8c
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = Nj.C1733x0.f13666a
            java.lang.Object r5 = r5.get(r1)
            java.lang.Object r5 = Nj.y0.a(r5)
            boolean r6 = r5 instanceof Nj.C1726u
            if (r6 != 0) goto L87
            goto L9c
        L87:
            Nj.u r5 = (Nj.C1726u) r5
            java.lang.Throwable r5 = r5.f13662a
            throw r5
        L8c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Already suspended"
            r5.<init>(r6)
            throw r5
        L94:
            boolean r5 = r5.compareAndSet(r1, r0, r2)
            if (r5 == 0) goto L6d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
        L9c:
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            return r5
        L9f:
            r5 = move-exception
            boolean r6 = r5 instanceof Nj.U
            if (r6 == 0) goto La8
            Nj.U r5 = (Nj.U) r5
            java.lang.Throwable r5 = r5.f13588a
        La8:
            ai.q$a r6 = p020ai.r.a(r5)
            r1.resumeWith(r6)
            throw r5
    }
}
