package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface z {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final R3.InterfaceC1871v.b f16843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.CopyOnWriteArrayList<R3.z.a.C0185a> f16844c;

        /* JADX INFO: renamed from: R3.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0185a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public android.os.Handler f16845a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public java.lang.Object f16846b;
        }

        public a(java.util.concurrent.CopyOnWriteArrayList<R3.z.a.C0185a> r1, int r2, R3.InterfaceC1871v.b r3) {
                r0 = this;
                r0.<init>()
                r0.f16844c = r1
                r0.f16842a = r2
                r0.f16843b = r3
                return
        }

        public final void a(C3.InterfaceC0997o<R3.z> r5) {
                r4 = this;
                java.util.concurrent.CopyOnWriteArrayList<R3.z$a$a> r4 = r4.f16844c
                java.util.Iterator r4 = r4.iterator()
            L6:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L20
                java.lang.Object r0 = r4.next()
                R3.z$a$a r0 = (R3.z.a.C0185a) r0
                java.lang.Object r1 = r0.f16846b
                J4.U2 r2 = new J4.U2
                r3 = 1
                r2.<init>(r5, r3, r1)
                android.os.Handler r0 = r0.f16845a
                C3.d0.S(r0, r2)
                goto L6
            L20:
                return
        }

        public final void b(R3.C1867q r11, int r12, int r13, p509z3.r r14, int r15, java.lang.Object r16, long r17, long r19) {
                r10 = this;
                R3.t r0 = new R3.t
                long r6 = C3.d0.e0(r17)
                long r8 = C3.d0.e0(r19)
                r1 = r12
                r2 = r13
                r3 = r14
                r4 = r15
                r5 = r16
                r0.<init>(r1, r2, r3, r4, r5, r6, r8)
                Od.l r12 = new Od.l
                r12.<init>(r10, r11, r0)
                r10.a(r12)
                return
        }

        public final void c(R3.C1867q r11, int r12, int r13, p509z3.r r14, int r15, java.lang.Object r16, long r17, long r19) {
                r10 = this;
                R3.t r0 = new R3.t
                long r6 = C3.d0.e0(r17)
                long r8 = C3.d0.e0(r19)
                r1 = r12
                r2 = r13
                r3 = r14
                r4 = r15
                r5 = r16
                r0.<init>(r1, r2, r3, r4, r5, r6, r8)
                Od.k r12 = new Od.k
                r13 = 1
                r12.<init>(r10, r11, r0, r13)
                r10.a(r12)
                return
        }

        public final void d(R3.C1867q r11, int r12, int r13, p509z3.r r14, int r15, java.lang.Object r16, long r17, long r19, java.io.IOException r21, boolean r22) {
                r10 = this;
                R3.t r0 = new R3.t
                long r6 = C3.d0.e0(r17)
                long r8 = C3.d0.e0(r19)
                r1 = r12
                r2 = r13
                r3 = r14
                r4 = r15
                r5 = r16
                r0.<init>(r1, r2, r3, r4, r5, r6, r8)
                r15 = r0
                R3.x r12 = new R3.x
                r13 = r10
                r14 = r11
                r16 = r21
                r17 = r22
                r12.<init>(r13, r14, r15, r16, r17)
                r10.a(r12)
                return
        }

        public final void e(R3.C1867q r11, int r12, int r13, p509z3.r r14, int r15, java.lang.Object r16, long r17, long r19, int r21) {
                r10 = this;
                R3.t r0 = new R3.t
                long r6 = C3.d0.e0(r17)
                long r8 = C3.d0.e0(r19)
                r1 = r12
                r2 = r13
                r3 = r14
                r4 = r15
                r5 = r16
                r0.<init>(r1, r2, r3, r4, r5, r6, r8)
                R3.w r12 = new R3.w
                r13 = r21
                r12.<init>(r10, r11, r0, r13)
                r10.a(r12)
                return
        }
    }

    default void i(int r1, R3.InterfaceC1871v.b r2, R3.C1867q r3, R3.C1869t r4) {
            r0 = this;
            return
    }

    default void j(int r1, R3.InterfaceC1871v.b r2, R3.C1869t r3) {
            r0 = this;
            return
    }

    default void l(int r1, R3.InterfaceC1871v.b r2, R3.C1869t r3) {
            r0 = this;
            return
    }

    default void m(int r1, R3.InterfaceC1871v.b r2, R3.C1867q r3, R3.C1869t r4) {
            r0 = this;
            return
    }

    default void u(int r1, R3.InterfaceC1871v.b r2, R3.C1867q r3, R3.C1869t r4, java.io.IOException r5, boolean r6) {
            r0 = this;
            return
    }

    default void y(int r1, R3.InterfaceC1871v.b r2, R3.C1867q r3, R3.C1869t r4, int r5) {
            r0 = this;
            return
    }
}
