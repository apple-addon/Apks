package Mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p103ed.i<Ic.f, java.lang.String> f12434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fd.a.c f12435b;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements fd.a.b<Mc.f.b> {
        @Override // fd.a.b
        public final Mc.f.b a() {
                r1 = this;
                Mc.f$b r1 = new Mc.f$b     // Catch: java.security.NoSuchAlgorithmException -> Lc
                java.lang.String r0 = "SHA-256"
                java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> Lc
                r1.<init>(r0)     // Catch: java.security.NoSuchAlgorithmException -> Lc
                return r1
            Lc:
                r1 = move-exception
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements fd.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.security.MessageDigest f12436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final fd.d.a f12437b;

        public b(java.security.MessageDigest r2) {
                r1 = this;
                r1.<init>()
                fd.d$a r0 = new fd.d$a
                r0.<init>()
                r1.f12437b = r0
                r1.f12436a = r2
                return
        }

        @Override // fd.a.d
        public final fd.d.a e() {
                r0 = this;
                fd.d$a r0 = r0.f12437b
                return r0
        }
    }

    public f() {
            r3 = this;
            r3.<init>()
            ed.i r0 = new ed.i
            r1 = 1000(0x3e8, double:4.94E-321)
            r0.<init>(r1)
            r3.f12434a = r0
            Mc.f$a r0 = new Mc.f$a
            r0.<init>()
            r1 = 10
            fd.a$c r0 = p124fd.a.a(r1, r0)
            r3.f12435b = r0
            return
    }

    public final java.lang.String a(Ic.f r9) {
            r8 = this;
            ed.i<Ic.f, java.lang.String> r0 = r8.f12434a
            monitor-enter(r0)
            ed.i<Ic.f, java.lang.String> r1 = r8.f12434a     // Catch: java.lang.Throwable -> L64
            java.lang.Object r1 = r1.a(r9)     // Catch: java.lang.Throwable -> L64
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L64
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L64
            if (r1 != 0) goto L57
            fd.a$c r0 = r8.f12435b
            java.lang.Object r0 = r0.a()
            Mc.f$b r0 = (Mc.f.b) r0
            java.security.MessageDigest r1 = r0.f12436a     // Catch: java.lang.Throwable -> L50
            r9.b(r1)     // Catch: java.lang.Throwable -> L50
            java.security.MessageDigest r1 = r0.f12436a     // Catch: java.lang.Throwable -> L50
            byte[] r1 = r1.digest()     // Catch: java.lang.Throwable -> L50
            char[] r2 = p103ed.l.f57243b     // Catch: java.lang.Throwable -> L50
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L50
            r3 = 0
        L25:
            int r4 = r1.length     // Catch: java.lang.Throwable -> L4d
            if (r3 >= r4) goto L41
            r4 = r1[r3]     // Catch: java.lang.Throwable -> L4d
            r5 = r4 & 255(0xff, float:3.57E-43)
            int r6 = r3 * 2
            int r5 = r5 >>> 4
            char[] r7 = p103ed.l.f57242a     // Catch: java.lang.Throwable -> L4d
            char r5 = r7[r5]     // Catch: java.lang.Throwable -> L4d
            r2[r6] = r5     // Catch: java.lang.Throwable -> L4d
            int r6 = r6 + 1
            r4 = r4 & 15
            char r4 = r7[r4]     // Catch: java.lang.Throwable -> L4d
            r2[r6] = r4     // Catch: java.lang.Throwable -> L4d
            int r3 = r3 + 1
            goto L25
        L41:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> L4d
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4d
            fd.a$c r2 = r8.f12435b
            r2.b(r0)
            goto L57
        L4d:
            r9 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4d
            throw r9     // Catch: java.lang.Throwable -> L50
        L50:
            r9 = move-exception
            fd.a$c r8 = r8.f12435b
            r8.b(r0)
            throw r9
        L57:
            ed.i<Ic.f, java.lang.String> r2 = r8.f12434a
            monitor-enter(r2)
            ed.i<Ic.f, java.lang.String> r8 = r8.f12434a     // Catch: java.lang.Throwable -> L61
            r8.d(r9, r1)     // Catch: java.lang.Throwable -> L61
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L61
            return r1
        L61:
            r8 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L61
            throw r8
        L64:
            r8 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L64
            throw r8
    }
}
