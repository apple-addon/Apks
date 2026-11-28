package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q<E> extends Pj.c<E> {
    public final Pj.a l;

    public q(int r1, Pj.a r2) {
            r0 = this;
            r0.<init>(r1)
            r0.l = r2
            Pj.a r0 = Pj.a.SUSPEND
            if (r2 == r0) goto L1f
            r0 = 1
            if (r1 < r0) goto Ld
            return
        Ld:
            java.lang.String r0 = "Buffered channel capacity must be at least 1, but "
            java.lang.String r2 = " was specified"
            java.lang.String r0 = J3.C1358q.d(r1, r0, r2)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L1f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "This implementation does not support suspension for senders, use "
            r0.<init>(r1)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<Pj.c> r2 = Pj.c.class
            vi.d r1 = r1.b(r2)
            java.lang.String r1 = r1.i()
            r0.append(r1)
            java.lang.String r1 = " instead"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    @Override // Pj.c, Pj.w
    public final java.lang.Object I(E r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            r2 = 1
            java.lang.Object r1 = r0.P(r1, r2)
            boolean r2 = r1 instanceof Pj.l.a
            if (r2 != 0) goto Lc
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lc:
            Pj.l.a(r1)
            java.lang.Throwable r0 = r0.p()
            throw r0
    }

    public final java.lang.Object P(E r14, boolean r15) {
            r13 = this;
            Pj.a r15 = Pj.a.DROP_LATEST
            Pj.a r0 = r13.l
            if (r0 != r15) goto L16
            java.lang.Object r13 = super.e(r14)
            boolean r14 = r13 instanceof Pj.l.b
            if (r14 == 0) goto L15
            boolean r14 = r13 instanceof Pj.l.a
            if (r14 == 0) goto L13
            goto L15
        L13:
            kotlin.Unit r13 = kotlin.Unit.f62964a
        L15:
            return r13
        L16:
            Uj.y r6 = Pj.g.f15526d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r15 = Pj.c.f15503f
            java.lang.Object r15 = r15.get(r13)
            Pj.m r15 = (Pj.m) r15
        L20:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15499b
            long r0 = r0.getAndIncrement(r13)
            r2 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r4 = r0 & r2
            r2 = 0
            boolean r7 = r13.t(r0, r2)
            int r8 = Pj.g.f15524b
            long r9 = (long) r8
            long r0 = r4 / r9
            long r2 = r4 % r9
            int r2 = (int) r2
            long r11 = r15.f22962c
            int r3 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r3 == 0) goto L56
            Pj.m r0 = Pj.c.b(r13, r0, r15)
            if (r0 != 0) goto L52
            if (r7 == 0) goto L20
            java.lang.Throwable r13 = r13.p()
            Pj.l$a r14 = new Pj.l$a
            r14.<init>(r13)
            return r14
        L52:
            r1 = r0
            r3 = r14
            r0 = r13
            goto L59
        L56:
            r1 = r15
            r0 = r13
            r3 = r14
        L59:
            int r13 = Pj.c.f(r0, r1, r2, r3, r4, r6, r7)
            r15 = r1
            if (r13 == 0) goto Lc1
            r14 = 1
            if (r13 == r14) goto Lbe
            r14 = 2
            if (r13 == r14) goto L95
            r14 = 3
            if (r13 == r14) goto L8d
            r14 = 4
            if (r13 == r14) goto L76
            r14 = 5
            if (r13 == r14) goto L70
            goto L73
        L70:
            r15.b()
        L73:
            r13 = r0
            r14 = r3
            goto L20
        L76:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r13 = Pj.c.f15500c
            long r13 = r13.get(r0)
            int r13 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r13 >= 0) goto L83
            r15.b()
        L83:
            java.lang.Throwable r13 = r0.p()
            Pj.l$a r14 = new Pj.l$a
            r14.<init>(r13)
            return r14
        L8d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            r13.<init>(r14)
            throw r13
        L95:
            if (r7 == 0) goto La4
            r15.i()
            java.lang.Throwable r13 = r0.p()
            Pj.l$a r14 = new Pj.l$a
            r14.<init>(r13)
            return r14
        La4:
            boolean r13 = r6 instanceof Nj.W0
            if (r13 == 0) goto Lab
            Nj.W0 r6 = (Nj.W0) r6
            goto Lac
        Lab:
            r6 = 0
        Lac:
            if (r6 == 0) goto Lb3
            int r13 = r2 + r8
            r6.c(r15, r13)
        Lb3:
            long r13 = r15.f22962c
            long r13 = r13 * r9
            long r1 = (long) r2
            long r13 = r13 + r1
            r0.k(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lbe:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lc1:
            r15.b()
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }

    @Override // Pj.c, Pj.w
    public final java.lang.Object e(E r2) {
            r1 = this;
            r0 = 0
            java.lang.Object r1 = r1.P(r2, r0)
            return r1
    }

    @Override // Pj.c
    public final boolean v() {
            r1 = this;
            Pj.a r1 = r1.l
            Pj.a r0 = Pj.a.DROP_OLDEST
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }
}
