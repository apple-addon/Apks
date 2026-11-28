package Ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class b implements Re.Q {
    public static final long b(float r4, boolean r5, boolean r6) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            r2 = 0
            if (r5 == 0) goto Lc
            r4 = 1
            goto Ld
        Lc:
            r4 = r2
        Ld:
            if (r6 == 0) goto L11
            r2 = 2
        L11:
            long r4 = r4 | r2
            r6 = 32
            long r0 = r0 << r6
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            return r4
    }

    public static final void c(Pj.v r1, java.lang.Throwable r2) {
            boolean r0 = r2 instanceof java.util.concurrent.CancellationException
            if (r0 == 0) goto L8
            r0 = r2
            java.util.concurrent.CancellationException r0 = (java.util.concurrent.CancellationException) r0
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 != 0) goto L11
            java.lang.String r0 = "Channel was consumed, consumer had failed"
            java.util.concurrent.CancellationException r0 = L0.a.c(r0, r2)
        L11:
            r1.a(r0)
            return
    }

    public static final void d(int r2, java.lang.String r3) {
            char r0 = r3.charAt(r2)
            r1 = 45
            if (r0 != r1) goto L9
            return
        L9:
            java.lang.String r0 = "Expected '-' (hyphen) at index "
            java.lang.String r1 = ", but was '"
            java.lang.StringBuilder r0 = J3.C1334e.c(r2, r0, r1)
            char r2 = r3.charAt(r2)
            r0.append(r2)
            r2 = 39
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public static final p426uj.d0 e(p426uj.d0 r4, Ei.g0 r5) {
            if (r5 == 0) goto L55
            uj.p0 r0 = r4.c()
            uj.p0 r1 = p426uj.p0.INVARIANT
            if (r0 != r1) goto Lb
            goto L55
        Lb:
            uj.p0 r5 = r5.B()
            uj.p0 r0 = r4.c()
            if (r5 != r0) goto L3d
            boolean r5 = r4.b()
            if (r5 == 0) goto L33
            uj.f0 r5 = new uj.f0
            uj.E r0 = new uj.E
            tj.c$a r1 = p408tj.c.f76299e
            java.lang.String r2 = "NO_LOCKS"
            kotlin.jvm.internal.l.f(r1, r2)
            H.h0 r2 = new H.h0
            r3 = 2
            r2.<init>(r4, r3)
            r0.<init>(r1, r2)
            r5.<init>(r0)
            return r5
        L33:
            uj.f0 r5 = new uj.f0
            uj.z r4 = r4.getType()
            r5.<init>(r4)
            return r5
        L3d:
            uj.f0 r5 = new uj.f0
            hj.a r0 = new hj.a
            hj.c r1 = new hj.c
            r1.<init>(r4)
            uj.W$a r2 = p426uj.W.f77019b
            r2.getClass()
            uj.W r2 = p426uj.W.f77020c
            r3 = 0
            r0.<init>(r4, r1, r3, r2)
            r5.<init>(r0)
            return r5
        L55:
            return r4
    }

    public static final void f(long r4, byte[] r6, int r7, int r8, int r9) {
            int r8 = 7 - r8
            int r9 = 8 - r9
            if (r9 > r8) goto L23
        L6:
            int r0 = r8 << 3
            long r0 = r4 >> r0
            r2 = 255(0xff, double:1.26E-321)
            long r0 = r0 & r2
            int r0 = (int) r0
            int[] r1 = Gj.d.f5529a
            r0 = r1[r0]
            int r1 = r7 + 1
            int r2 = r0 >> 8
            byte r2 = (byte) r2
            r6[r7] = r2
            int r7 = r7 + 2
            byte r0 = (byte) r0
            r6[r1] = r0
            if (r8 == r9) goto L23
            int r8 = r8 + (-1)
            goto L6
        L23:
            return
    }

    public static final void g(Nj.C1709l r2, kotlin.coroutines.Continuation r3, boolean r4) {
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1709l.f13638g
            java.lang.Object r0 = r0.get(r2)
            java.lang.Throwable r1 = r2.e(r0)
            if (r1 == 0) goto L11
            ai.q$a r2 = p020ai.r.a(r1)
            goto L15
        L11:
            java.lang.Object r2 = r2.h(r0)
        L15:
            if (r4 == 0) goto L54
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>"
            kotlin.jvm.internal.l.e(r3, r4)
            Uj.g r3 = (Uj.C2508g) r3
            gi.c r4 = r3.f22928e
            ei.e r0 = r4.getContext()
            java.lang.Object r3 = r3.f22930g
            java.lang.Object r3 = Uj.C.c(r0, r3)
            Uj.y r1 = Uj.C.f22905a
            if (r3 == r1) goto L33
            Nj.U0 r1 = Nj.A.c(r4, r0, r3)
            goto L34
        L33:
            r1 = 0
        L34:
            r4.resumeWith(r2)     // Catch: java.lang.Throwable -> L47
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L43
            boolean r2 = r1.D0()
            if (r2 == 0) goto L42
            goto L43
        L42:
            return
        L43:
            Uj.C.a(r0, r3)
            return
        L47:
            r2 = move-exception
            if (r1 == 0) goto L50
            boolean r4 = r1.D0()
            if (r4 == 0) goto L53
        L50:
            Uj.C.a(r0, r3)
        L53:
            throw r2
        L54:
            r3.resumeWith(r2)
            return
    }

    public static final void h(java.lang.CharSequence r2, char[] r3, int r4, int r5, int r6) {
            boolean r0 = r2 instanceof p213k0.b
            if (r0 == 0) goto Lc
            k0.b r2 = (p213k0.b) r2
            java.lang.CharSequence r2 = r2.f61738c
            h(r2, r3, r4, r5, r6)
            return
        Lc:
            if (r5 >= r6) goto L1a
            int r0 = r4 + 1
            char r1 = r2.charAt(r5)
            r3[r4] = r1
            int r5 = r5 + 1
            r4 = r0
            goto Lc
        L1a:
            return
    }

    public static final void i(Pj.w r2, java.lang.Object r3) {
            java.lang.Object r0 = r2.e(r3)
            boolean r1 = r0 instanceof Pj.l.b
            if (r1 != 0) goto Ld
            kotlin.Unit r0 = (kotlin.Unit) r0
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return
        Ld:
            Pj.n r0 = new Pj.n
            r1 = 0
            r0.<init>(r2, r3, r1)
            ei.f r2 = p108ei.f.f57341a
            java.lang.Object r2 = Nj.C1699g.d(r2, r0)
            Pj.l r2 = (Pj.l) r2
            java.lang.Object r2 = r2.f15546a
            return
    }

    public static p426uj.g0 j(p426uj.g0 r4) {
            boolean r0 = r4 instanceof p426uj.C6330w
            if (r0 == 0) goto L4d
            uj.w r4 = (p426uj.C6330w) r4
            uj.d0[] r0 = r4.f77082c
            Ei.g0[] r4 = r4.f77081b
            java.util.ArrayList r0 = p042bi.n.s0(r0, r4)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L1d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3d
            java.lang.Object r2 = r0.next()
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r3 = r2.getFirst()
            uj.d0 r3 = (p426uj.d0) r3
            java.lang.Object r2 = r2.getSecond()
            Ei.g0 r2 = (Ei.g0) r2
            uj.d0 r2 = e(r3, r2)
            r1.add(r2)
            goto L1d
        L3d:
            r0 = 0
            uj.d0[] r0 = new p426uj.d0[r0]
            java.lang.Object[] r0 = r1.toArray(r0)
            uj.d0[] r0 = (p426uj.d0[]) r0
            uj.w r1 = new uj.w
            r2 = 1
            r1.<init>(r4, r0, r2)
            return r1
        L4d:
            hj.d r0 = new hj.d
            r0.<init>(r4)
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.G()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }
}
