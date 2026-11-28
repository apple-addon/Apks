package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements G3.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.HashSet<java.io.File> f4620j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.File f4621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G3.o f4622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G3.j f4623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G3.e f4624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, java.util.ArrayList<G3.a.b>> f4625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Random f4626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public G3.a.C0053a f4629i;

    static {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            G3.r.f4620j = r0
            return
    }

    public r(java.io.File r5, G3.o r6, E3.b r7) {
            r4 = this;
            G3.j r0 = new G3.j
            r0.<init>(r7, r5)
            if (r7 == 0) goto Ld
            G3.e r1 = new G3.e
            r1.<init>(r7)
            goto Le
        Ld:
            r1 = 0
        Le:
            r4.<init>()
            java.lang.Class<G3.r> r7 = G3.r.class
            monitor-enter(r7)
            java.util.HashSet<java.io.File> r2 = G3.r.f4620j     // Catch: java.lang.Throwable -> L5b
            java.io.File r3 = r5.getAbsoluteFile()     // Catch: java.lang.Throwable -> L5b
            boolean r2 = r2.add(r3)     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r7)
            if (r2 == 0) goto L4f
            r4.f4621a = r5
            r4.f4622b = r6
            r4.f4623c = r0
            r4.f4624d = r1
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r4.f4625e = r5
            java.util.Random r5 = new java.util.Random
            r5.<init>()
            r4.f4626f = r5
            r5 = 1
            r4.f4627g = r5
            r5 = -1
            r4.f4628h = r5
            android.os.ConditionVariable r5 = new android.os.ConditionVariable
            r5.<init>()
            G3.q r6 = new G3.q
            r6.<init>(r4, r5)
            r6.start()
            r5.block()
            return
        L4f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r6 = "Another SimpleCache instance uses the folder: "
            java.lang.String r5 = J3.G.b(r5, r6)
            r4.<init>(r5)
            throw r4
        L5b:
            r4 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L5b
            throw r4
    }

    public static void e(G3.r r11) {
            G3.j r0 = r11.f4623c
            java.io.File r1 = r11.f4621a
            boolean r2 = r1.exists()
            if (r2 != 0) goto L13
            h(r1)     // Catch: G3.a.C0053a -> Le
            goto L13
        Le:
            r0 = move-exception
            r11.f4629i = r0
            goto Lfc
        L13:
            java.io.File[] r2 = r1.listFiles()
            if (r2 != 0) goto L32
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to list cache directory files: "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.d(r0)
            G3.a$a r1 = new G3.a$a
            r1.<init>(r0)
            r11.f4629i = r1
            return
        L32:
            int r3 = r2.length
            r4 = 0
            r5 = r4
        L35:
            r6 = -1
            if (r5 >= r3) goto L6f
            r8 = r2[r5]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = ".uid"
            boolean r10 = r9.endsWith(r10)
            if (r10 == 0) goto L6c
            r10 = 46
            int r10 = r9.indexOf(r10)     // Catch: java.lang.NumberFormatException -> L58
            java.lang.String r9 = r9.substring(r4, r10)     // Catch: java.lang.NumberFormatException -> L58
            r10 = 16
            long r3 = java.lang.Long.parseLong(r9, r10)     // Catch: java.lang.NumberFormatException -> L58
            goto L70
        L58:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Malformed UID file: "
            r6.<init>(r7)
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            C3.C1005x.d(r6)
            r8.delete()
        L6c:
            int r5 = r5 + 1
            goto L35
        L6f:
            r3 = r6
        L70:
            r11.f4628h = r3
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L97
            long r3 = i(r1)     // Catch: java.io.IOException -> L7d
            r11.f4628h = r3     // Catch: java.io.IOException -> L7d
            goto L97
        L7d:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to create cache UID: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            C3.C1005x.e(r1, r0)
            G3.a$a r2 = new G3.a$a
            r2.<init>(r1, r0)
            r11.f4629i = r2
            goto Lfc
        L97:
            long r3 = r11.f4628h     // Catch: java.io.IOException -> Lb5
            r0.e(r3)     // Catch: java.io.IOException -> Lb5
            r3 = 1
            G3.e r4 = r11.f4624d
            if (r4 == 0) goto Lb7
            long r5 = r11.f4628h     // Catch: java.io.IOException -> Lb5
            r4.b(r5)     // Catch: java.io.IOException -> Lb5
            java.util.HashMap r5 = r4.a()     // Catch: java.io.IOException -> Lb5
            r11.k(r1, r3, r2, r5)     // Catch: java.io.IOException -> Lb5
            java.util.Set r2 = r5.keySet()     // Catch: java.io.IOException -> Lb5
            r4.c(r2)     // Catch: java.io.IOException -> Lb5
            goto Lbb
        Lb5:
            r0 = move-exception
            goto Le4
        Lb7:
            r4 = 0
            r11.k(r1, r3, r2, r4)     // Catch: java.io.IOException -> Lb5
        Lbb:
            java.util.HashMap<java.lang.String, G3.i> r11 = r0.f4594a
            java.util.Set r11 = r11.keySet()
            Uf.L r11 = Uf.L.y(r11)
            Uf.z0 r11 = r11.r()
        Lc9:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto Ld9
            java.lang.Object r1 = r11.next()
            java.lang.String r1 = (java.lang.String) r1
            r0.f(r1)
            goto Lc9
        Ld9:
            r0.g()     // Catch: java.io.IOException -> Ldd
            goto Lfc
        Ldd:
            r11 = move-exception
            java.lang.String r0 = "Storing index file failed"
            C3.C1005x.e(r0, r11)
            goto Lfc
        Le4:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to initialize cache indices: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            C3.C1005x.e(r1, r0)
            G3.a$a r2 = new G3.a$a
            r2.<init>(r1, r0)
            r11.f4629i = r2
        Lfc:
            return
    }

    public static void h(java.io.File r2) throws G3.a.C0053a {
            boolean r0 = r2.mkdirs()
            if (r0 != 0) goto L24
            boolean r0 = r2.isDirectory()
            if (r0 == 0) goto Ld
            goto L24
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to create cache directory: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            C3.C1005x.d(r2)
            G3.a$a r0 = new G3.a$a
            r0.<init>(r2)
            throw r0
        L24:
            return
    }

    public static long i(java.io.File r5) throws java.io.IOException {
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            long r0 = r0.nextLong()
            r2 = -9223372036854775808
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L12
            r0 = 0
            goto L16
        L12:
            long r0 = java.lang.Math.abs(r0)
        L16:
            r2 = 16
            java.lang.String r2 = java.lang.Long.toString(r0, r2)
            java.io.File r3 = new java.io.File
            java.lang.String r4 = ".uid"
            java.lang.String r2 = A.c.d(r2, r4)
            r3.<init>(r5, r2)
            boolean r5 = r3.createNewFile()
            if (r5 == 0) goto L2e
            return r0
        L2e:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r0 = "Failed to create UID file: "
            java.lang.String r0 = J3.G.b(r3, r0)
            r5.<init>(r0)
            throw r5
    }

    @Override // G3.a
    public final synchronized G3.s a(long r11, java.lang.String r13, long r14) throws G3.a.C0053a {
            r10 = this;
            monitor-enter(r10)
            r10.g()     // Catch: java.lang.Throwable -> L12
            G3.s r14 = r10.j(r11, r13, r14)     // Catch: java.lang.Throwable -> L12
            boolean r15 = r14.f4584d     // Catch: java.lang.Throwable -> L12
            if (r15 == 0) goto L15
            G3.s r11 = r10.n(r13, r14)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r10)
            return r11
        L12:
            r0 = move-exception
            r11 = r0
            goto L5b
        L15:
            G3.j r15 = r10.f4623c     // Catch: java.lang.Throwable -> L12
            G3.i r13 = r15.d(r13)     // Catch: java.lang.Throwable -> L12
            long r0 = r14.f4583c     // Catch: java.lang.Throwable -> L12
            r15 = 0
        L1e:
            java.util.ArrayList<G3.i$a> r2 = r13.f4590d     // Catch: java.lang.Throwable -> L12
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L12
            if (r15 >= r3) goto L51
            java.lang.Object r2 = r2.get(r15)     // Catch: java.lang.Throwable -> L12
            G3.i$a r2 = (G3.i.a) r2     // Catch: java.lang.Throwable -> L12
            long r3 = r2.f4592a     // Catch: java.lang.Throwable -> L12
            int r5 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            r6 = -1
            if (r5 > 0) goto L40
            long r8 = r2.f4593b     // Catch: java.lang.Throwable -> L12
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r2 == 0) goto L4e
            long r3 = r3 + r8
            int r2 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r2 <= 0) goto L4b
            goto L4e
        L40:
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 == 0) goto L4e
            long r5 = r11 + r0
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 <= 0) goto L4b
            goto L4e
        L4b:
            int r15 = r15 + 1
            goto L1e
        L4e:
            monitor-exit(r10)
            r10 = 0
            return r10
        L51:
            G3.i$a r13 = new G3.i$a     // Catch: java.lang.Throwable -> L12
            r13.<init>(r11, r0)     // Catch: java.lang.Throwable -> L12
            r2.add(r13)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r10)
            return r14
        L5b:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L12
            throw r11
    }

    @Override // G3.a
    public final synchronized void b(java.lang.String r3, G3.l r4) throws G3.a.C0053a {
            r2 = this;
            monitor-enter(r2)
            r2.g()     // Catch: java.lang.Throwable -> L24
            G3.j r0 = r2.f4623c     // Catch: java.lang.Throwable -> L24
            G3.i r3 = r0.d(r3)     // Catch: java.lang.Throwable -> L24
            G3.m r1 = r3.f4591e     // Catch: java.lang.Throwable -> L24
            G3.m r4 = r1.b(r4)     // Catch: java.lang.Throwable -> L24
            r3.f4591e = r4     // Catch: java.lang.Throwable -> L24
            boolean r4 = r4.equals(r1)     // Catch: java.lang.Throwable -> L24
            if (r4 != 0) goto L1d
            G3.j$c r4 = r0.f4598e     // Catch: java.lang.Throwable -> L24
            r4.b(r3)     // Catch: java.lang.Throwable -> L24
        L1d:
            G3.j r3 = r2.f4623c     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L26
            r3.g()     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L26
            monitor-exit(r2)
            return
        L24:
            r3 = move-exception
            goto L2d
        L26:
            r3 = move-exception
            G3.a$a r4 = new G3.a$a     // Catch: java.lang.Throwable -> L24
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L24
            throw r4     // Catch: java.lang.Throwable -> L24
        L2d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
            throw r3
    }

    @Override // G3.a
    public final synchronized void c(G3.h r7) {
            r6 = this;
            monitor-enter(r6)
            G3.j r0 = r6.f4623c     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = r7.f4581a     // Catch: java.lang.Throwable -> L32
            G3.i r0 = r0.c(r1)     // Catch: java.lang.Throwable -> L32
            r0.getClass()     // Catch: java.lang.Throwable -> L32
            long r1 = r7.f4582b     // Catch: java.lang.Throwable -> L32
            r7 = 0
        Lf:
            java.util.ArrayList<G3.i$a> r3 = r0.f4590d     // Catch: java.lang.Throwable -> L32
            int r4 = r3.size()     // Catch: java.lang.Throwable -> L32
            if (r7 >= r4) goto L37
            java.lang.Object r4 = r3.get(r7)     // Catch: java.lang.Throwable -> L32
            G3.i$a r4 = (G3.i.a) r4     // Catch: java.lang.Throwable -> L32
            long r4 = r4.f4592a     // Catch: java.lang.Throwable -> L32
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L34
            r3.remove(r7)     // Catch: java.lang.Throwable -> L32
            G3.j r7 = r6.f4623c     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = r0.f4588b     // Catch: java.lang.Throwable -> L32
            r7.f(r0)     // Catch: java.lang.Throwable -> L32
            r6.notifyAll()     // Catch: java.lang.Throwable -> L32
            monitor-exit(r6)
            return
        L32:
            r7 = move-exception
            goto L3d
        L34:
            int r7 = r7 + 1
            goto Lf
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L32
            r7.<init>()     // Catch: java.lang.Throwable -> L32
            throw r7     // Catch: java.lang.Throwable -> L32
        L3d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L32
            throw r7
    }

    @Override // G3.a
    public final synchronized void commitFile(java.io.File r7, long r8) throws G3.a.C0053a {
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r7.exists()     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto L9
            monitor-exit(r6)
            return
        L9:
            r0 = 0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 != 0) goto L18
            r7.delete()     // Catch: java.lang.Throwable -> L14
            monitor-exit(r6)
            return
        L14:
            r0 = move-exception
            r7 = r0
            goto L88
        L18:
            G3.j r5 = r6.f4623c     // Catch: java.lang.Throwable -> L14
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0 = r7
            r1 = r8
            G3.s r7 = G3.s.e(r0, r1, r3, r5)     // Catch: java.lang.Throwable -> L14
            r7.getClass()     // Catch: java.lang.Throwable -> L14
            G3.j r8 = r6.f4623c     // Catch: java.lang.Throwable -> L14
            java.lang.String r9 = r7.f4581a     // Catch: java.lang.Throwable -> L14
            G3.i r8 = r8.c(r9)     // Catch: java.lang.Throwable -> L14
            r8.getClass()     // Catch: java.lang.Throwable -> L14
            long r1 = r7.f4582b     // Catch: java.lang.Throwable -> L14
            long r3 = r7.f4583c     // Catch: java.lang.Throwable -> L14
            boolean r9 = r8.a(r1, r3)     // Catch: java.lang.Throwable -> L14
            F3.m.y(r9)     // Catch: java.lang.Throwable -> L14
            G3.m r8 = r8.f4591e     // Catch: java.lang.Throwable -> L14
            long r8 = G3.k.a(r8)     // Catch: java.lang.Throwable -> L14
            r1 = -1
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 == 0) goto L59
            long r1 = r7.f4582b     // Catch: java.lang.Throwable -> L14
            long r3 = r7.f4583c     // Catch: java.lang.Throwable -> L14
            long r1 = r1 + r3
            int r8 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r8 > 0) goto L55
            r8 = 1
            goto L56
        L55:
            r8 = 0
        L56:
            F3.m.y(r8)     // Catch: java.lang.Throwable -> L14
        L59:
            G3.e r8 = r6.f4624d     // Catch: java.lang.Throwable -> L14
            if (r8 == 0) goto L73
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Throwable -> L14
            G3.e r0 = r6.f4624d     // Catch: java.lang.Throwable -> L14 java.io.IOException -> L6b
            long r2 = r7.f4583c     // Catch: java.lang.Throwable -> L14 java.io.IOException -> L6b
            long r4 = r7.f4586f     // Catch: java.lang.Throwable -> L14 java.io.IOException -> L6b
            r0.d(r1, r2, r4)     // Catch: java.lang.Throwable -> L14 java.io.IOException -> L6b
            goto L73
        L6b:
            r0 = move-exception
            r7 = r0
            G3.a$a r8 = new G3.a$a     // Catch: java.lang.Throwable -> L14
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L14
            throw r8     // Catch: java.lang.Throwable -> L14
        L73:
            r6.f(r7)     // Catch: java.lang.Throwable -> L14
            G3.j r7 = r6.f4623c     // Catch: java.lang.Throwable -> L14 java.io.IOException -> L80
            r7.g()     // Catch: java.lang.Throwable -> L14 java.io.IOException -> L80
            r6.notifyAll()     // Catch: java.lang.Throwable -> L14
            monitor-exit(r6)
            return
        L80:
            r0 = move-exception
            r7 = r0
            G3.a$a r8 = new G3.a$a     // Catch: java.lang.Throwable -> L14
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L14
            throw r8     // Catch: java.lang.Throwable -> L14
        L88:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L14
            throw r7
    }

    @Override // G3.a
    public final synchronized G3.s d(long r2, java.lang.String r4, long r5) throws java.lang.InterruptedException, G3.a.C0053a {
            r1 = this;
            monitor-enter(r1)
            r1.g()     // Catch: java.lang.Throwable -> L10
        L4:
            G3.s r0 = r1.a(r2, r4, r5)     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Lc
            monitor-exit(r1)
            return r0
        Lc:
            r1.wait()     // Catch: java.lang.Throwable -> L10
            goto L4
        L10:
            r0 = move-exception
            r2 = r0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    public final void f(G3.s r4) {
            r3 = this;
            G3.j r0 = r3.f4623c
            java.lang.String r1 = r4.f4581a
            G3.i r0 = r0.d(r1)
            java.util.TreeSet<G3.s> r0 = r0.f4589c
            r0.add(r4)
            java.util.HashMap<java.lang.String, java.util.ArrayList<G3.a$b>> r0 = r3.f4625e
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L2b
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L1d:
            if (r1 < 0) goto L2b
            java.lang.Object r2 = r0.get(r1)
            G3.a$b r2 = (G3.a.b) r2
            r2.c(r3, r4)
            int r1 = r1 + (-1)
            goto L1d
        L2b:
            G3.o r0 = r3.f4622b
            r0.c(r3, r4)
            return
    }

    public final synchronized void g() throws G3.a.C0053a {
            r1 = this;
            monitor-enter(r1)
            G3.a$a r0 = r1.f4629i     // Catch: java.lang.Throwable -> L8
            if (r0 != 0) goto L7
            monitor-exit(r1)
            return
        L7:
            throw r0     // Catch: java.lang.Throwable -> L8
        L8:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    @Override // G3.a
    public final synchronized G3.m getContentMetadata(java.lang.String r2) {
            r1 = this;
            monitor-enter(r1)
            G3.j r0 = r1.f4623c     // Catch: java.lang.Throwable -> L10
            G3.i r2 = r0.c(r2)     // Catch: java.lang.Throwable -> L10
            if (r2 == 0) goto Lc
            G3.m r2 = r2.f4591e     // Catch: java.lang.Throwable -> L10
            goto Le
        Lc:
            G3.m r2 = G3.m.f4612c     // Catch: java.lang.Throwable -> L10
        Le:
            monitor-exit(r1)
            return r2
        L10:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    public final G3.s j(long r16, java.lang.String r18, long r19) {
            r15 = this;
            G3.j r0 = r15.f4623c
            r1 = r18
            G3.i r0 = r0.c(r1)
            if (r0 != 0) goto L1a
            G3.s r0 = new G3.s
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = 0
            r2 = r16
            r4 = r19
            r0.<init>(r1, r2, r4, r6, r8)
            return r0
        L1a:
            r4 = r19
        L1c:
            G3.s r6 = new G3.s
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 0
            java.lang.String r7 = r0.f4588b
            r10 = -1
            r8 = r16
            r6.<init>(r7, r8, r10, r12, r14)
            java.util.TreeSet<G3.s> r1 = r0.f4589c
            java.lang.Object r2 = r1.floor(r6)
            G3.s r2 = (G3.s) r2
            if (r2 == 0) goto L41
            long r7 = r2.f4582b
            long r9 = r2.f4583c
            long r7 = r7 + r9
            int r3 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r3 <= 0) goto L41
            goto L6b
        L41:
            java.lang.Object r1 = r1.ceiling(r6)
            G3.s r1 = (G3.s) r1
            if (r1 == 0) goto L5a
            long r1 = r1.f4582b
            long r1 = r1 - r16
            r6 = -1
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 != 0) goto L54
            goto L58
        L54:
            long r1 = java.lang.Math.min(r1, r4)
        L58:
            r10 = r1
            goto L5b
        L5a:
            r10 = r4
        L5b:
            G3.s r6 = new G3.s
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 0
            java.lang.String r7 = r0.f4588b
            r8 = r16
            r6.<init>(r7, r8, r10, r12, r14)
            r2 = r6
        L6b:
            boolean r1 = r2.f4584d
            if (r1 == 0) goto L82
            java.io.File r1 = r2.f4585e
            r1.getClass()
            long r6 = r1.length()
            long r8 = r2.f4583c
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 == 0) goto L82
            r15.m()
            goto L1c
        L82:
            return r2
    }

    public final void k(java.io.File r9, boolean r10, java.io.File[] r11, java.util.HashMap r12) {
            r8 = this;
            if (r11 == 0) goto L64
            int r0 = r11.length
            if (r0 != 0) goto L6
            goto L64
        L6:
            int r9 = r11.length
            r0 = 0
            r1 = r0
        L9:
            if (r1 >= r9) goto L69
            r2 = r11[r1]
            java.lang.String r3 = r2.getName()
            if (r10 == 0) goto L24
            r4 = 46
            int r4 = r3.indexOf(r4)
            r5 = -1
            if (r4 != r5) goto L24
            java.io.File[] r3 = r2.listFiles()
            r8.k(r2, r0, r3, r12)
            goto L61
        L24:
            if (r10 == 0) goto L37
            java.lang.String r4 = "cached_content_index.exi"
            boolean r4 = r3.startsWith(r4)
            if (r4 != 0) goto L61
            java.lang.String r4 = ".uid"
            boolean r4 = r3.endsWith(r4)
            if (r4 == 0) goto L37
            goto L61
        L37:
            if (r12 == 0) goto L40
            java.lang.Object r3 = r12.remove(r3)
            G3.d r3 = (G3.d) r3
            goto L41
        L40:
            r3 = 0
        L41:
            if (r3 == 0) goto L4a
            long r4 = r3.f4575a
            long r6 = r3.f4576b
        L47:
            r3 = r4
            r5 = r6
            goto L52
        L4a:
            r4 = -1
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L47
        L52:
            G3.j r7 = r8.f4623c
            G3.s r3 = G3.s.e(r2, r3, r5, r7)
            if (r3 == 0) goto L5e
            r8.f(r3)
            goto L61
        L5e:
            r2.delete()
        L61:
            int r1 = r1 + 1
            goto L9
        L64:
            if (r10 != 0) goto L69
            r9.delete()
        L69:
            return
    }

    public final void l(G3.h r8) {
            r7 = this;
            java.lang.String r0 = r8.f4581a
            G3.j r1 = r7.f4623c
            G3.i r0 = r1.c(r0)
            if (r0 == 0) goto L71
            java.util.TreeSet<G3.s> r2 = r0.f4589c
            boolean r2 = r2.remove(r8)
            if (r2 == 0) goto L71
            java.io.File r2 = r8.f4585e
            if (r2 == 0) goto L19
            r2.delete()
        L19:
            G3.e r3 = r7.f4624d
            if (r3 == 0) goto L47
            r2.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.String r4 = r3.f4579b     // Catch: java.io.IOException -> L42
            r4.getClass()     // Catch: java.io.IOException -> L42
            E3.b r4 = r3.f4578a     // Catch: android.database.SQLException -> L3b java.io.IOException -> L42
            android.database.sqlite.SQLiteDatabase r4 = r4.getWritableDatabase()     // Catch: android.database.SQLException -> L3b java.io.IOException -> L42
            java.lang.String r3 = r3.f4579b     // Catch: android.database.SQLException -> L3b java.io.IOException -> L42
            java.lang.String r5 = "name = ?"
            java.lang.String[] r6 = new java.lang.String[]{r2}     // Catch: android.database.SQLException -> L3b java.io.IOException -> L42
            r4.delete(r3, r5, r6)     // Catch: android.database.SQLException -> L3b java.io.IOException -> L42
            goto L47
        L3b:
            r3 = move-exception
            E3.a r4 = new E3.a     // Catch: java.io.IOException -> L42
            r4.<init>(r3)     // Catch: java.io.IOException -> L42
            throw r4     // Catch: java.io.IOException -> L42
        L42:
            java.lang.String r3 = "Failed to remove file index entry for: "
            C3.C0993k.g(r3, r2)
        L47:
            java.lang.String r0 = r0.f4588b
            r1.f(r0)
            java.util.HashMap<java.lang.String, java.util.ArrayList<G3.a$b>> r0 = r7.f4625e
            java.lang.String r1 = r8.f4581a
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L6c
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L5e:
            if (r1 < 0) goto L6c
            java.lang.Object r2 = r0.get(r1)
            G3.a$b r2 = (G3.a.b) r2
            r2.a(r8)
            int r1 = r1 + (-1)
            goto L5e
        L6c:
            G3.o r7 = r7.f4622b
            r7.a(r8)
        L71:
            return
    }

    public final void m() {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            G3.j r1 = r8.f4623c
            java.util.HashMap<java.lang.String, G3.i> r1 = r1.f4594a
            java.util.Collection r1 = r1.values()
            java.util.Collection r1 = java.util.Collections.unmodifiableCollection(r1)
            java.util.Iterator r1 = r1.iterator()
        L15:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L46
            java.lang.Object r2 = r1.next()
            G3.i r2 = (G3.i) r2
            java.util.TreeSet<G3.s> r2 = r2.f4589c
            java.util.Iterator r2 = r2.iterator()
        L27:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L15
            java.lang.Object r3 = r2.next()
            G3.h r3 = (G3.h) r3
            java.io.File r4 = r3.f4585e
            r4.getClass()
            long r4 = r4.length()
            long r6 = r3.f4583c
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L27
            r0.add(r3)
            goto L27
        L46:
            r1 = 0
        L47:
            int r2 = r0.size()
            if (r1 >= r2) goto L59
            java.lang.Object r2 = r0.get(r1)
            G3.h r2 = (G3.h) r2
            r8.l(r2)
            int r1 = r1 + 1
            goto L47
        L59:
            return
    }

    public final G3.s n(java.lang.String r18, G3.s r19) {
            r17 = this;
            r0 = r17
            r1 = r19
            boolean r2 = r0.f4627g
            if (r2 != 0) goto L9
            return r1
        L9:
            java.io.File r2 = r1.f4585e
            r2.getClass()
            java.lang.String r4 = r2.getName()
            long r5 = r1.f4583c
            long r13 = java.lang.System.currentTimeMillis()
            r16 = 1
            G3.e r3 = r0.f4624d
            if (r3 == 0) goto L2b
            r7 = r13
            r3.d(r4, r5, r7)     // Catch: java.io.IOException -> L23
            goto L29
        L23:
            r13 = r7
            java.lang.String r3 = "Failed to update index with new touch timestamp."
            C3.C1005x.g(r3)
        L29:
            r3 = 0
            goto L2d
        L2b:
            r3 = r16
        L2d:
            G3.j r4 = r0.f4623c
            r5 = r18
            G3.i r4 = r4.c(r5)
            r4.getClass()
            java.util.TreeSet<G3.s> r5 = r4.f4589c
            boolean r6 = r5.remove(r1)
            F3.m.y(r6)
            r2.getClass()
            if (r3 == 0) goto L77
            java.io.File r7 = r2.getParentFile()
            r7.getClass()
            long r9 = r1.f4582b
            int r8 = r4.f4587a
            r11 = r13
            java.io.File r3 = G3.s.g(r7, r8, r9, r11)
            boolean r4 = r2.renameTo(r3)
            if (r4 == 0) goto L5e
            r15 = r3
            goto L78
        L5e:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to rename "
            r4.<init>(r6)
            r4.append(r2)
            java.lang.String r6 = " to "
            r4.append(r6)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            C3.C1005x.g(r3)
        L77:
            r15 = r2
        L78:
            boolean r2 = r1.f4584d
            F3.m.y(r2)
            G3.s r7 = new G3.s
            java.lang.String r8 = r1.f4581a
            long r9 = r1.f4582b
            long r11 = r1.f4583c
            r7.<init>(r8, r9, r11, r13, r15)
            r5.add(r7)
            java.util.HashMap<java.lang.String, java.util.ArrayList<G3.a$b>> r2 = r0.f4625e
            java.lang.String r3 = r1.f4581a
            java.lang.Object r2 = r2.get(r3)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 == 0) goto Lab
            int r3 = r2.size()
            int r3 = r3 + (-1)
        L9d:
            if (r3 < 0) goto Lab
            java.lang.Object r4 = r2.get(r3)
            G3.a$b r4 = (G3.a.b) r4
            r4.b(r0, r1, r7)
            int r3 = r3 + (-1)
            goto L9d
        Lab:
            G3.o r2 = r0.f4622b
            r2.b(r0, r1, r7)
            return r7
    }

    @Override // G3.a
    public final synchronized java.io.File startFile(java.lang.String r7, long r8, long r10) throws G3.a.C0053a {
            r6 = this;
            monitor-enter(r6)
            r6.g()     // Catch: java.lang.Throwable -> L25
            G3.j r0 = r6.f4623c     // Catch: java.lang.Throwable -> L25
            G3.i r7 = r0.c(r7)     // Catch: java.lang.Throwable -> L25
            r7.getClass()     // Catch: java.lang.Throwable -> L25
            boolean r0 = r7.a(r8, r10)     // Catch: java.lang.Throwable -> L25
            F3.m.y(r0)     // Catch: java.lang.Throwable -> L25
            java.io.File r0 = r6.f4621a     // Catch: java.lang.Throwable -> L25
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L25
            if (r0 != 0) goto L28
            java.io.File r0 = r6.f4621a     // Catch: java.lang.Throwable -> L25
            h(r0)     // Catch: java.lang.Throwable -> L25
            r6.m()     // Catch: java.lang.Throwable -> L25
            goto L28
        L25:
            r0 = move-exception
            r7 = r0
            goto L7e
        L28:
            G3.o r0 = r6.f4622b     // Catch: java.lang.Throwable -> L25
            r1 = -1
            int r1 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r1 == 0) goto L52
        L30:
            long r1 = r0.f4616b     // Catch: java.lang.Throwable -> L25
            long r1 = r1 + r10
            r3 = 104857600(0x6400000, double:5.1806538E-316)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L55
            java.util.TreeSet<G3.h> r1 = r0.f4615a     // Catch: java.lang.Throwable -> L25
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L25
            if (r2 != 0) goto L55
            java.lang.Object r1 = r1.first()     // Catch: java.lang.Throwable -> L25
            G3.h r1 = (G3.h) r1     // Catch: java.lang.Throwable -> L25
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L25
            r6.l(r1)     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L25
            goto L30
        L4e:
            r0 = move-exception
            r7 = r0
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L4e
            throw r7     // Catch: java.lang.Throwable -> L25
        L52:
            r0.getClass()     // Catch: java.lang.Throwable -> L25
        L55:
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L25
            java.io.File r10 = r6.f4621a     // Catch: java.lang.Throwable -> L25
            java.util.Random r11 = r6.f4626f     // Catch: java.lang.Throwable -> L25
            r1 = 10
            int r11 = r11.nextInt(r1)     // Catch: java.lang.Throwable -> L25
            java.lang.String r11 = java.lang.Integer.toString(r11)     // Catch: java.lang.Throwable -> L25
            r0.<init>(r10, r11)     // Catch: java.lang.Throwable -> L25
            boolean r10 = r0.exists()     // Catch: java.lang.Throwable -> L25
            if (r10 != 0) goto L71
            h(r0)     // Catch: java.lang.Throwable -> L25
        L71:
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L25
            int r1 = r7.f4587a     // Catch: java.lang.Throwable -> L25
            r2 = r8
            java.io.File r7 = G3.s.g(r0, r1, r2, r4)     // Catch: java.lang.Throwable -> L25
            monitor-exit(r6)
            return r7
        L7e:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L25
            throw r7
    }
}
