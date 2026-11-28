package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements Ic.k<java.io.InputStream, android.graphics.Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rc.n f17080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lc.g f17081b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Rc.n.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rc.x f17082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p103ed.d f17083b;

        public a(Rc.x r1, p103ed.d r2) {
                r0 = this;
                r0.<init>()
                r0.f17082a = r1
                r0.f17083b = r2
                return
        }

        @Override // Rc.n.b
        public final void a() {
                r1 = this;
                Rc.x r1 = r1.f17082a
                monitor-enter(r1)
                byte[] r0 = r1.f17159a     // Catch: java.lang.Throwable -> La
                int r0 = r0.length     // Catch: java.lang.Throwable -> La
                r1.f17161c = r0     // Catch: java.lang.Throwable -> La
                monitor-exit(r1)
                return
            La:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> La
                throw r0
        }

        @Override // Rc.n.b
        public final void b(Lc.b r1, android.graphics.Bitmap r2) throws java.io.IOException {
                r0 = this;
                ed.d r0 = r0.f17083b
                java.io.IOException r0 = r0.f57227b
                if (r0 == 0) goto Lc
                if (r2 == 0) goto Lb
                r1.c(r2)
            Lb:
                throw r0
            Lc:
                return
        }
    }

    public A(Rc.n r1, Lc.g r2) {
            r0 = this;
            r0.<init>()
            r0.f17080a = r1
            r0.f17081b = r2
            return
    }

    @Override // Ic.k
    public final boolean a(java.io.InputStream r1, Ic.i r2) throws java.io.IOException {
            r0 = this;
            java.io.InputStream r1 = (java.io.InputStream) r1
            r0 = 1
            return r0
    }

    @Override // Ic.k
    public final Kc.v<android.graphics.Bitmap> b(java.io.InputStream r12, int r13, int r14, Ic.i r15) throws java.io.IOException {
            r11 = this;
            java.io.InputStream r12 = (java.io.InputStream) r12
            boolean r0 = r12 instanceof Rc.x
            if (r0 == 0) goto Lb
            Rc.x r12 = (Rc.x) r12
            r0 = 0
            r1 = r0
            goto L15
        Lb:
            Rc.x r0 = new Rc.x
            Lc.g r1 = r11.f17081b
            r0.<init>(r12, r1)
            r12 = 1
            r1 = r12
            r12 = r0
        L15:
            java.util.ArrayDeque r2 = p103ed.d.f57225c
            monitor-enter(r2)
            java.lang.Object r0 = r2.poll()     // Catch: java.lang.Throwable -> L70
            ed.d r0 = (p103ed.d) r0     // Catch: java.lang.Throwable -> L70
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L70
            if (r0 != 0) goto L26
            ed.d r0 = new ed.d
            r0.<init>()
        L26:
            r3 = r0
            r3.f57226a = r12
            ed.j r0 = new ed.j
            r0.<init>(r3)
            Rc.A$a r9 = new Rc.A$a
            r9.<init>(r12, r3)
            r10 = 0
            Rc.n r4 = r11.f17080a     // Catch: java.lang.Throwable -> L59
            Rc.t$b r5 = new Rc.t$b     // Catch: java.lang.Throwable -> L59
            java.util.ArrayList r11 = r4.f17135d     // Catch: java.lang.Throwable -> L59
            Lc.g r6 = r4.f17134c     // Catch: java.lang.Throwable -> L59
            r5.<init>(r0, r11, r6)     // Catch: java.lang.Throwable -> L59
            r6 = r13
            r7 = r14
            r8 = r15
            Rc.e r11 = r4.a(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L59
            r3.f57227b = r10
            r3.f57226a = r10
            monitor-enter(r2)
            r2.offer(r3)     // Catch: java.lang.Throwable -> L55
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L54
            r12.b()
        L54:
            return r11
        L55:
            r0 = move-exception
            r11 = r0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L55
            throw r11
        L59:
            r0 = move-exception
            r11 = r0
            r3.f57227b = r10
            r3.f57226a = r10
            java.util.ArrayDeque r13 = p103ed.d.f57225c
            monitor-enter(r13)
            r13.offer(r3)     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L6b
            r12.b()
        L6b:
            throw r11
        L6c:
            r0 = move-exception
            r11 = r0
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L6c
            throw r11
        L70:
            r0 = move-exception
            r11 = r0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L70
            throw r11
    }
}
