package Z3;

/* JADX INFO: renamed from: Z3.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2803k implements Z3.r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f28096g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Z3.C2803k.a f28097h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Z3.C2803k.a f28098j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Uf.l0 f28099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p450w4.e f28101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28104f;

    /* JADX INFO: renamed from: Z3.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.C2803k.a.InterfaceC0312a f28105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicBoolean f28106b;

        /* JADX INFO: renamed from: Z3.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public interface InterfaceC0312a {
            java.lang.reflect.Constructor<? extends Z3.InterfaceC2806n> a() throws java.lang.reflect.InvocationTargetException, java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException;
        }

        public a(Z3.C2803k.a.InterfaceC0312a r2) {
                r1 = this;
                r1.<init>()
                r1.f28105a = r2
                java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
                r0 = 0
                r2.<init>(r0)
                r1.f28106b = r2
                return
        }

        public final Z3.InterfaceC2806n a(java.lang.Object... r4) {
                r3 = this;
                java.util.concurrent.atomic.AtomicBoolean r0 = r3.f28106b
                monitor-enter(r0)
                java.util.concurrent.atomic.AtomicBoolean r1 = r3.f28106b     // Catch: java.lang.Throwable -> Lf
                boolean r1 = r1.get()     // Catch: java.lang.Throwable -> Lf
                r2 = 0
                if (r1 == 0) goto L11
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            Ld:
                r3 = r2
                goto L2a
            Lf:
                r3 = move-exception
                goto L3d
            L11:
                Z3.k$a$a r1 = r3.f28105a     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L19 java.lang.ClassNotFoundException -> L22
                java.lang.reflect.Constructor r3 = r1.a()     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L19 java.lang.ClassNotFoundException -> L22
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
                goto L2a
            L19:
                r3 = move-exception
                java.lang.RuntimeException r4 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Lf
                java.lang.String r1 = "Error instantiating extension"
                r4.<init>(r1, r3)     // Catch: java.lang.Throwable -> Lf
                throw r4     // Catch: java.lang.Throwable -> Lf
            L22:
                java.util.concurrent.atomic.AtomicBoolean r3 = r3.f28106b     // Catch: java.lang.Throwable -> Lf
                r1 = 1
                r3.set(r1)     // Catch: java.lang.Throwable -> Lf
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
                goto Ld
            L2a:
                if (r3 != 0) goto L2d
                return r2
            L2d:
                java.lang.Object r3 = r3.newInstance(r4)     // Catch: java.lang.Exception -> L34
                Z3.n r3 = (Z3.InterfaceC2806n) r3     // Catch: java.lang.Exception -> L34
                return r3
            L34:
                r3 = move-exception
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "Unexpected error creating extractor"
                r4.<init>(r0, r3)
                throw r4
            L3d:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
                throw r3
        }
    }

    static {
            r0 = 21
            int[] r0 = new int[r0]
            r0 = {x0022: FILL_ARRAY_DATA , data: [5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21} // fill-array
            Z3.C2803k.f28096g = r0
            Z3.k$a r0 = new Z3.k$a
            J3.s r1 = new J3.s
            r1.<init>()
            r0.<init>(r1)
            Z3.C2803k.f28097h = r0
            Z3.k$a r0 = new Z3.k$a
            J3.t r1 = new J3.t
            r1.<init>()
            r0.<init>(r1)
            Z3.C2803k.f28098j = r0
            return
    }

    public C2803k() {
            r1 = this;
            r1.<init>()
            w4.e r0 = new w4.e
            r0.<init>()
            r1.f28101c = r0
            r0 = 1
            r1.f28100b = r0
            r0 = 3
            r1.f28102d = r0
            return
    }

    @Override // Z3.r
    public final synchronized Z3.InterfaceC2806n[] a(android.net.Uri r7, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r8) {
            r6 = this;
            monitor-enter(r6)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L48
            int[] r1 = Z3.C2803k.f28096g     // Catch: java.lang.Throwable -> L48
            r2 = 21
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L48
            java.lang.String r3 = "Content-Type"
            java.lang.Object r8 = r8.get(r3)     // Catch: java.lang.Throwable -> L48
            java.util.List r8 = (java.util.List) r8     // Catch: java.lang.Throwable -> L48
            r3 = 0
            if (r8 == 0) goto L23
            boolean r4 = r8.isEmpty()     // Catch: java.lang.Throwable -> L48
            if (r4 == 0) goto L1c
            goto L23
        L1c:
            java.lang.Object r8 = r8.get(r3)     // Catch: java.lang.Throwable -> L48
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L48
            goto L24
        L23:
            r8 = 0
        L24:
            int r8 = Gj.C1149a.o(r8)     // Catch: java.lang.Throwable -> L48
            r4 = -1
            if (r8 == r4) goto L2e
            r6.b(r8, r0)     // Catch: java.lang.Throwable -> L48
        L2e:
            int r7 = Gj.C1149a.p(r7)     // Catch: java.lang.Throwable -> L48
            if (r7 == r4) goto L39
            if (r7 == r8) goto L39
            r6.b(r7, r0)     // Catch: java.lang.Throwable -> L48
        L39:
            r4 = r3
        L3a:
            if (r4 >= r2) goto L4a
            r5 = r1[r4]     // Catch: java.lang.Throwable -> L48
            if (r5 == r8) goto L45
            if (r5 == r7) goto L45
            r6.b(r5, r0)     // Catch: java.lang.Throwable -> L48
        L45:
            int r4 = r4 + 1
            goto L3a
        L48:
            r7 = move-exception
            goto L54
        L4a:
            Z3.n[] r7 = new Z3.InterfaceC2806n[r3]     // Catch: java.lang.Throwable -> L48
            java.lang.Object[] r7 = r0.toArray(r7)     // Catch: java.lang.Throwable -> L48
            Z3.n[] r7 = (Z3.InterfaceC2806n[]) r7     // Catch: java.lang.Throwable -> L48
            monitor-exit(r6)
            return r7
        L54:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L48
            throw r7
    }

    public final void b(int r10, java.util.ArrayList r11) {
            r9 = this;
            r0 = 2
            r1 = 0
            switch(r10) {
                case 0: goto L143;
                case 1: goto L13a;
                case 2: goto L131;
                case 3: goto L128;
                case 4: goto L10b;
                case 5: goto L102;
                case 6: goto Lf2;
                case 7: goto Le9;
                case 8: goto La0;
                case 9: goto L97;
                case 10: goto L8e;
                case 11: goto L66;
                case 12: goto L5d;
                case 13: goto L5;
                case 14: goto L52;
                case 15: goto L44;
                case 16: goto L35;
                case 17: goto L2c;
                case 18: goto L23;
                case 19: goto L1a;
                case 20: goto Lf;
                case 21: goto L6;
                default: goto L5;
            }
        L5:
            goto L51
        L6:
            c4.a r9 = new c4.a
            r9.<init>()
            r11.add(r9)
            return
        Lf:
            g4.b r10 = new g4.b
            int r9 = r9.f28104f
            r10.<init>(r9)
            r11.add(r10)
            return
        L1a:
            d4.a r9 = new d4.a
            r9.<init>()
            r11.add(r9)
            return
        L23:
            I4.a r9 = new I4.a
            r9.<init>()
            r11.add(r9)
            return
        L2c:
            v4.a r9 = new v4.a
            r9.<init>()
            r11.add(r9)
            return
        L35:
            b4.b r10 = new b4.b
            boolean r0 = r9.f28100b
            r0 = r0 ^ 1
            w4.e r9 = r9.f28101c
            r10.<init>(r0, r9)
            r11.add(r10)
            return
        L44:
            Z3.k$a r9 = Z3.C2803k.f28098j
            java.lang.Object[] r10 = new java.lang.Object[r1]
            Z3.n r9 = r9.a(r10)
            if (r9 == 0) goto L51
            r11.add(r9)
        L51:
            return
        L52:
            h4.a r10 = new h4.a
            int r9 = r9.f28103e
            r10.<init>(r9)
            r11.add(r10)
            return
        L5d:
            H4.c r9 = new H4.c
            r9.<init>()
            r11.add(r9)
            return
        L66:
            Uf.l0 r10 = r9.f28099a
            if (r10 != 0) goto L70
            Uf.E$b r10 = Uf.E.f22670b
            Uf.l0 r10 = Uf.l0.f22820e
            r9.f28099a = r10
        L70:
            G4.J r2 = new G4.J
            boolean r10 = r9.f28100b
            r4 = r10 ^ 1
            w4.e r5 = r9.f28101c
            C3.U r6 = new C3.U
            r7 = 0
            r6.<init>(r7)
            G4.i r7 = new G4.i
            Uf.l0 r9 = r9.f28099a
            r7.<init>(r1, r9)
            r3 = 1
            r2.<init>(r3, r4, r5, r6, r7)
            r11.add(r2)
            return
        L8e:
            G4.B r9 = new G4.B
            r9.<init>()
            r11.add(r9)
            return
        L97:
            u4.c r9 = new u4.c
            r9.<init>()
            r11.add(r9)
            return
        La0:
            t4.d r10 = new t4.d
            w4.e r2 = r9.f28101c
            int r3 = r9.f28102d
            r4 = r3 & 1
            if (r4 == 0) goto Lad
            r4 = 64
            goto Lae
        Lad:
            r4 = r1
        Lae:
            r3 = r3 & r0
            if (r3 == 0) goto Lb3
            r4 = r4 | 128(0x80, float:1.8E-43)
        Lb3:
            boolean r3 = r9.f28100b
            r5 = 32
            if (r3 == 0) goto Lbb
            r3 = r1
            goto Lbc
        Lbb:
            r3 = r5
        Lbc:
            r3 = r3 | r4
            Uf.E$b r4 = Uf.E.f22670b
            Uf.l0 r4 = Uf.l0.f22820e
            r6 = 0
            r10.<init>(r2, r3, r6, r4)
            r11.add(r10)
            t4.g r10 = new t4.g
            w4.e r2 = r9.f28101c
            int r3 = r9.f28102d
            r4 = r3 & 1
            if (r4 == 0) goto Ld3
            goto Ld4
        Ld3:
            r5 = r1
        Ld4:
            r0 = r0 & r3
            if (r0 == 0) goto Ld9
            r5 = r5 | 128(0x80, float:1.8E-43)
        Ld9:
            boolean r9 = r9.f28100b
            if (r9 == 0) goto Lde
            goto Le0
        Lde:
            r1 = 16
        Le0:
            r9 = r5 | r1
            r10.<init>(r2, r9)
            r11.add(r10)
            return
        Le9:
            s4.d r9 = new s4.d
            r9.<init>(r1)
            r11.add(r9)
            return
        Lf2:
            r4.b r10 = new r4.b
            w4.e r2 = r9.f28101c
            boolean r9 = r9.f28100b
            if (r9 == 0) goto Lfb
            r0 = r1
        Lfb:
            r10.<init>(r2, r0)
            r11.add(r10)
            return
        L102:
            f4.b r9 = new f4.b
            r9.<init>()
            r11.add(r9)
            return
        L10b:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            Z3.k$a r10 = Z3.C2803k.f28097h
            Z3.n r9 = r10.a(r9)
            if (r9 == 0) goto L11f
            r11.add(r9)
            return
        L11f:
            e4.b r9 = new e4.b
            r9.<init>()
            r11.add(r9)
            return
        L128:
            a4.a r9 = new a4.a
            r9.<init>()
            r11.add(r9)
            return
        L131:
            G4.g r9 = new G4.g
            r9.<init>()
            r11.add(r9)
            return
        L13a:
            G4.d r9 = new G4.d
            r9.<init>()
            r11.add(r9)
            return
        L143:
            G4.a r9 = new G4.a
            r9.<init>()
            r11.add(r9)
            return
    }

    @Override // Z3.r
    public final synchronized Z3.InterfaceC2806n[] createExtractors() {
            r2 = this;
            monitor-enter(r2)
            android.net.Uri r0 = android.net.Uri.EMPTY     // Catch: java.lang.Throwable -> Le
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> Le
            r1.<init>()     // Catch: java.lang.Throwable -> Le
            Z3.n[] r0 = r2.a(r0, r1)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r2)
            return r0
        Le:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r0
    }
}
