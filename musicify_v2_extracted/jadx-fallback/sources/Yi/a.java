package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Yi.a f26987g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Yi.a.C0298a f26988h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f26989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.List<Yi.a.b> f26992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f26993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26994f;

    /* JADX INFO: renamed from: Yi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0298a extends p109ej.b<Yi.a> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.a r0 = new Yi.a
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p109ej.h implements p109ej.q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Yi.a.b f26995g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Yi.a.b.C0299a f26996h = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p109ej.c f26997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f26998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f26999c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Yi.a.b.c f27000d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f27001e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27002f;

        /* JADX INFO: renamed from: Yi.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0299a extends p109ej.b<Yi.a.b> {
            @Override // p109ej.r
            public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                    r0 = this;
                    Yi.a$b r0 = new Yi.a$b
                    r0.<init>(r1, r2)
                    return r0
            }
        }

        /* JADX INFO: renamed from: Yi.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0300b extends ej.h.b<Yi.a.b, Yi.a.b.C0300b> implements p109ej.q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f27003b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f27004c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public Yi.a.b.c f27005d;

            public C0300b() {
                    r1 = this;
                    r1.<init>()
                    Yi.a$b$c r0 = Yi.a.b.c.f27006M
                    r1.f27005d = r0
                    return
            }

            @Override // p109ej.a.AbstractC0676a
            public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a b(p109ej.d r1, p109ej.f r2) throws java.io.IOException {
                    r0 = this;
                    r0.h(r1, r2)
                    return r0
            }

            @Override // ej.p.a
            public final p109ej.p build() {
                    r1 = this;
                    Yi.a$b r1 = r1.f()
                    boolean r0 = r1.isInitialized()
                    if (r0 == 0) goto Lb
                    return r1
                Lb:
                    ej.v r1 = new ej.v
                    r1.<init>()
                    throw r1
            }

            @Override // ej.h.b
            public final ej.h.b c() {
                    r1 = this;
                    Yi.a$b$b r0 = new Yi.a$b$b
                    r0.<init>()
                    Yi.a$b r1 = r1.f()
                    r0.g(r1)
                    return r0
            }

            @Override // ej.h.b
            public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                    r1 = this;
                    Yi.a$b$b r0 = new Yi.a$b$b
                    r0.<init>()
                    Yi.a$b r1 = r1.f()
                    r0.g(r1)
                    return r0
            }

            @Override // p109ej.a.AbstractC0676a, ej.p.a
            public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d r1, p109ej.f r2) throws java.io.IOException {
                    r0 = this;
                    r0.h(r1, r2)
                    return r0
            }

            @Override // ej.h.b
            public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h r1) {
                    r0 = this;
                    Yi.a$b r1 = (Yi.a.b) r1
                    r0.g(r1)
                    return r0
            }

            public final Yi.a.b f() {
                    r4 = this;
                    Yi.a$b r0 = new Yi.a$b
                    r0.<init>(r4)
                    int r1 = r4.f27003b
                    r2 = r1 & 1
                    r3 = 1
                    if (r2 != r3) goto Ld
                    goto Le
                Ld:
                    r3 = 0
                Le:
                    int r2 = r4.f27004c
                    r0.f26999c = r2
                    r2 = 2
                    r1 = r1 & r2
                    if (r1 != r2) goto L18
                    r3 = r3 | 2
                L18:
                    Yi.a$b$c r4 = r4.f27005d
                    r0.f27000d = r4
                    r0.f26998b = r3
                    return r0
            }

            public final void g(Yi.a.b r5) {
                    r4 = this;
                    Yi.a$b r0 = Yi.a.b.f26995g
                    if (r5 != r0) goto L5
                    return
                L5:
                    int r0 = r5.f26998b
                    r1 = r0 & 1
                    r2 = 1
                    if (r1 != r2) goto L15
                    int r1 = r5.f26999c
                    int r3 = r4.f27003b
                    r2 = r2 | r3
                    r4.f27003b = r2
                    r4.f27004c = r1
                L15:
                    r1 = 2
                    r0 = r0 & r1
                    if (r0 != r1) goto L3f
                    Yi.a$b$c r0 = r5.f27000d
                    int r2 = r4.f27003b
                    r2 = r2 & r1
                    if (r2 != r1) goto L38
                    Yi.a$b$c r2 = r4.f27005d
                    Yi.a$b$c r3 = Yi.a.b.c.f27006M
                    if (r2 == r3) goto L38
                    Yi.a$b$c$b r3 = new Yi.a$b$c$b
                    r3.<init>()
                    r3.g(r2)
                    r3.g(r0)
                    Yi.a$b$c r0 = r3.f()
                    r4.f27005d = r0
                    goto L3a
                L38:
                    r4.f27005d = r0
                L3a:
                    int r0 = r4.f27003b
                    r0 = r0 | r1
                    r4.f27003b = r0
                L3f:
                    ej.c r0 = r4.f57381a
                    ej.c r5 = r5.f26997a
                    ej.c r5 = r0.e(r5)
                    r4.f57381a = r5
                    return
            }

            public final void h(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                    r2 = this;
                    r0 = 0
                    Yi.a$b$a r1 = Yi.a.b.f26996h     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                    r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                    Yi.a$b r1 = new Yi.a$b     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                    r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                    r2.g(r1)
                    return
                Lf:
                    r3 = move-exception
                    goto L19
                L11:
                    r3 = move-exception
                    ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                    Yi.a$b r4 = (Yi.a.b) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L17
                L17:
                    r3 = move-exception
                    r0 = r4
                L19:
                    if (r0 == 0) goto L1e
                    r2.g(r0)
                L1e:
                    throw r3
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends p109ej.h implements p109ej.q {

            /* JADX INFO: renamed from: M, reason: collision with root package name */
            public static final Yi.a.b.c f27006M = null;

            /* JADX INFO: renamed from: Q, reason: collision with root package name */
            public static final Yi.a.b.c.C0301a f27007Q = null;

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            public byte f27008H;

            /* JADX INFO: renamed from: L, reason: collision with root package name */
            public int f27009L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final p109ej.c f27010a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f27011b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Yi.a.b.c.EnumC0303c f27012c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f27013d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float f27014e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public double f27015f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f27016g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f27017h;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int f27018j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public Yi.a f27019k;
            public java.util.List<Yi.a.b.c> l;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public int f27020x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public int f27021y;

            /* JADX INFO: renamed from: Yi.a$b$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static class C0301a extends p109ej.b<Yi.a.b.c> {
                @Override // p109ej.r
                public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                        r0 = this;
                        Yi.a$b$c r0 = new Yi.a$b$c
                        r0.<init>(r1, r2)
                        return r0
                }
            }

            /* JADX INFO: renamed from: Yi.a$b$c$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0302b extends ej.h.b<Yi.a.b.c, Yi.a.b.c.C0302b> implements p109ej.q {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f27022b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public Yi.a.b.c.EnumC0303c f27023c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public long f27024d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public float f27025e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public double f27026f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public int f27027g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public int f27028h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public int f27029j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public Yi.a f27030k;
                public java.util.List<Yi.a.b.c> l;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public int f27031x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                public int f27032y;

                public C0302b() {
                        r1 = this;
                        r1.<init>()
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.BYTE
                        r1.f27023c = r0
                        Yi.a r0 = Yi.a.f26987g
                        r1.f27030k = r0
                        java.util.List r0 = java.util.Collections.EMPTY_LIST
                        r1.l = r0
                        return
                }

                @Override // p109ej.a.AbstractC0676a
                public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a b(p109ej.d r1, p109ej.f r2) throws java.io.IOException {
                        r0 = this;
                        r0.h(r1, r2)
                        return r0
                }

                @Override // ej.p.a
                public final p109ej.p build() {
                        r1 = this;
                        Yi.a$b$c r1 = r1.f()
                        boolean r0 = r1.isInitialized()
                        if (r0 == 0) goto Lb
                        return r1
                    Lb:
                        ej.v r1 = new ej.v
                        r1.<init>()
                        throw r1
                }

                @Override // ej.h.b
                public final ej.h.b c() {
                        r1 = this;
                        Yi.a$b$c$b r0 = new Yi.a$b$c$b
                        r0.<init>()
                        Yi.a$b$c r1 = r1.f()
                        r0.g(r1)
                        return r0
                }

                @Override // ej.h.b
                public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                        r1 = this;
                        Yi.a$b$c$b r0 = new Yi.a$b$c$b
                        r0.<init>()
                        Yi.a$b$c r1 = r1.f()
                        r0.g(r1)
                        return r0
                }

                @Override // p109ej.a.AbstractC0676a, ej.p.a
                public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d r1, p109ej.f r2) throws java.io.IOException {
                        r0 = this;
                        r0.h(r1, r2)
                        return r0
                }

                @Override // ej.h.b
                public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h r1) {
                        r0 = this;
                        Yi.a$b$c r1 = (Yi.a.b.c) r1
                        r0.g(r1)
                        return r0
                }

                public final Yi.a.b.c f() {
                        r6 = this;
                        Yi.a$b$c r0 = new Yi.a$b$c
                        r0.<init>(r6)
                        int r1 = r6.f27022b
                        r2 = r1 & 1
                        r3 = 1
                        if (r2 != r3) goto Ld
                        goto Le
                    Ld:
                        r3 = 0
                    Le:
                        Yi.a$b$c$c r2 = r6.f27023c
                        r0.f27012c = r2
                        r2 = r1 & 2
                        r4 = 2
                        if (r2 != r4) goto L19
                        r3 = r3 | 2
                    L19:
                        long r4 = r6.f27024d
                        r0.f27013d = r4
                        r2 = r1 & 4
                        r4 = 4
                        if (r2 != r4) goto L24
                        r3 = r3 | 4
                    L24:
                        float r2 = r6.f27025e
                        r0.f27014e = r2
                        r2 = r1 & 8
                        r4 = 8
                        if (r2 != r4) goto L30
                        r3 = r3 | 8
                    L30:
                        double r4 = r6.f27026f
                        r0.f27015f = r4
                        r2 = r1 & 16
                        r4 = 16
                        if (r2 != r4) goto L3c
                        r3 = r3 | 16
                    L3c:
                        int r2 = r6.f27027g
                        r0.f27016g = r2
                        r2 = r1 & 32
                        r4 = 32
                        if (r2 != r4) goto L48
                        r3 = r3 | 32
                    L48:
                        int r2 = r6.f27028h
                        r0.f27017h = r2
                        r2 = r1 & 64
                        r4 = 64
                        if (r2 != r4) goto L54
                        r3 = r3 | 64
                    L54:
                        int r2 = r6.f27029j
                        r0.f27018j = r2
                        r2 = r1 & 128(0x80, float:1.8E-43)
                        r4 = 128(0x80, float:1.8E-43)
                        if (r2 != r4) goto L60
                        r3 = r3 | 128(0x80, float:1.8E-43)
                    L60:
                        Yi.a r2 = r6.f27030k
                        r0.f27019k = r2
                        r2 = r1 & 256(0x100, float:3.59E-43)
                        r4 = 256(0x100, float:3.59E-43)
                        if (r2 != r4) goto L78
                        java.util.List<Yi.a$b$c> r2 = r6.l
                        java.util.List r2 = java.util.Collections.unmodifiableList(r2)
                        r6.l = r2
                        int r2 = r6.f27022b
                        r2 = r2 & (-257(0xfffffffffffffeff, float:NaN))
                        r6.f27022b = r2
                    L78:
                        java.util.List<Yi.a$b$c> r2 = r6.l
                        r0.l = r2
                        r2 = r1 & 512(0x200, float:7.17E-43)
                        r4 = 512(0x200, float:7.17E-43)
                        if (r2 != r4) goto L84
                        r3 = r3 | 256(0x100, float:3.59E-43)
                    L84:
                        int r2 = r6.f27031x
                        r0.f27020x = r2
                        r2 = 1024(0x400, float:1.435E-42)
                        r1 = r1 & r2
                        if (r1 != r2) goto L8f
                        r3 = r3 | 512(0x200, float:7.17E-43)
                    L8f:
                        int r6 = r6.f27032y
                        r0.f27021y = r6
                        r0.f27011b = r3
                        return r0
                }

                public final void g(Yi.a.b.c r6) {
                        r5 = this;
                        Yi.a$b$c r0 = Yi.a.b.c.f27006M
                        if (r6 != r0) goto L5
                        return
                    L5:
                        int r0 = r6.f27011b
                        r1 = 1
                        r0 = r0 & r1
                        if (r0 != r1) goto L17
                        Yi.a$b$c$c r0 = r6.f27012c
                        r0.getClass()
                        int r2 = r5.f27022b
                        r1 = r1 | r2
                        r5.f27022b = r1
                        r5.f27023c = r0
                    L17:
                        int r0 = r6.f27011b
                        r1 = r0 & 2
                        r2 = 2
                        if (r1 != r2) goto L27
                        long r3 = r6.f27013d
                        int r1 = r5.f27022b
                        r1 = r1 | r2
                        r5.f27022b = r1
                        r5.f27024d = r3
                    L27:
                        r1 = r0 & 4
                        r2 = 4
                        if (r1 != r2) goto L35
                        float r1 = r6.f27014e
                        int r3 = r5.f27022b
                        r2 = r2 | r3
                        r5.f27022b = r2
                        r5.f27025e = r1
                    L35:
                        r1 = r0 & 8
                        r2 = 8
                        if (r1 != r2) goto L44
                        double r3 = r6.f27015f
                        int r1 = r5.f27022b
                        r1 = r1 | r2
                        r5.f27022b = r1
                        r5.f27026f = r3
                    L44:
                        r1 = r0 & 16
                        r2 = 16
                        if (r1 != r2) goto L53
                        int r1 = r6.f27016g
                        int r3 = r5.f27022b
                        r2 = r2 | r3
                        r5.f27022b = r2
                        r5.f27027g = r1
                    L53:
                        r1 = r0 & 32
                        r2 = 32
                        if (r1 != r2) goto L62
                        int r1 = r6.f27017h
                        int r3 = r5.f27022b
                        r2 = r2 | r3
                        r5.f27022b = r2
                        r5.f27028h = r1
                    L62:
                        r1 = r0 & 64
                        r2 = 64
                        if (r1 != r2) goto L71
                        int r1 = r6.f27018j
                        int r3 = r5.f27022b
                        r2 = r2 | r3
                        r5.f27022b = r2
                        r5.f27029j = r1
                    L71:
                        r1 = 128(0x80, float:1.8E-43)
                        r0 = r0 & r1
                        if (r0 != r1) goto L9c
                        Yi.a r0 = r6.f27019k
                        int r2 = r5.f27022b
                        r2 = r2 & r1
                        if (r2 != r1) goto L95
                        Yi.a r2 = r5.f27030k
                        Yi.a r3 = Yi.a.f26987g
                        if (r2 == r3) goto L95
                        Yi.a$c r3 = new Yi.a$c
                        r3.<init>()
                        r3.g(r2)
                        r3.g(r0)
                        Yi.a r0 = r3.f()
                        r5.f27030k = r0
                        goto L97
                    L95:
                        r5.f27030k = r0
                    L97:
                        int r0 = r5.f27022b
                        r0 = r0 | r1
                        r5.f27022b = r0
                    L9c:
                        java.util.List<Yi.a$b$c> r0 = r6.l
                        boolean r0 = r0.isEmpty()
                        r1 = 256(0x100, float:3.59E-43)
                        if (r0 != 0) goto Ld3
                        java.util.List<Yi.a$b$c> r0 = r5.l
                        boolean r0 = r0.isEmpty()
                        if (r0 == 0) goto Lb9
                        java.util.List<Yi.a$b$c> r0 = r6.l
                        r5.l = r0
                        int r0 = r5.f27022b
                        r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                        r5.f27022b = r0
                        goto Ld3
                    Lb9:
                        int r0 = r5.f27022b
                        r0 = r0 & r1
                        if (r0 == r1) goto Lcc
                        java.util.ArrayList r0 = new java.util.ArrayList
                        java.util.List<Yi.a$b$c> r2 = r5.l
                        r0.<init>(r2)
                        r5.l = r0
                        int r0 = r5.f27022b
                        r0 = r0 | r1
                        r5.f27022b = r0
                    Lcc:
                        java.util.List<Yi.a$b$c> r0 = r5.l
                        java.util.List<Yi.a$b$c> r2 = r6.l
                        r0.addAll(r2)
                    Ld3:
                        int r0 = r6.f27011b
                        r2 = r0 & 256(0x100, float:3.59E-43)
                        r3 = 512(0x200, float:7.17E-43)
                        if (r2 != r1) goto Le4
                        int r1 = r6.f27020x
                        int r2 = r5.f27022b
                        r2 = r2 | r3
                        r5.f27022b = r2
                        r5.f27031x = r1
                    Le4:
                        r0 = r0 & r3
                        if (r0 != r3) goto Lf1
                        int r0 = r6.f27021y
                        int r1 = r5.f27022b
                        r1 = r1 | 1024(0x400, float:1.435E-42)
                        r5.f27022b = r1
                        r5.f27032y = r0
                    Lf1:
                        ej.c r0 = r5.f57381a
                        ej.c r6 = r6.f27010a
                        ej.c r6 = r0.e(r6)
                        r5.f57381a = r6
                        return
                }

                public final void h(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                        r2 = this;
                        r0 = 0
                        Yi.a$b$c$a r1 = Yi.a.b.c.f27007Q     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                        r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                        Yi.a$b$c r1 = new Yi.a$b$c     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                        r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                        r2.g(r1)
                        return
                    Lf:
                        r3 = move-exception
                        goto L19
                    L11:
                        r3 = move-exception
                        ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                        Yi.a$b$c r4 = (Yi.a.b.c) r4     // Catch: java.lang.Throwable -> Lf
                        throw r3     // Catch: java.lang.Throwable -> L17
                    L17:
                        r3 = move-exception
                        r0 = r4
                    L19:
                        if (r0 == 0) goto L1e
                        r2.g(r0)
                    L1e:
                        throw r3
                }
            }

            /* JADX INFO: renamed from: Yi.a$b$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final enum EnumC0303c extends java.lang.Enum<Yi.a.b.c.EnumC0303c> implements ej.i.a {
                private static final /* synthetic */ Yi.a.b.c.EnumC0303c[] $VALUES = null;
                public static final Yi.a.b.c.EnumC0303c ANNOTATION = null;
                public static final Yi.a.b.c.EnumC0303c ARRAY = null;
                public static final Yi.a.b.c.EnumC0303c BOOLEAN = null;
                public static final Yi.a.b.c.EnumC0303c BYTE = null;
                public static final Yi.a.b.c.EnumC0303c CHAR = null;
                public static final Yi.a.b.c.EnumC0303c CLASS = null;
                public static final Yi.a.b.c.EnumC0303c DOUBLE = null;
                public static final Yi.a.b.c.EnumC0303c ENUM = null;
                public static final Yi.a.b.c.EnumC0303c FLOAT = null;
                public static final Yi.a.b.c.EnumC0303c INT = null;
                public static final Yi.a.b.c.EnumC0303c LONG = null;
                public static final Yi.a.b.c.EnumC0303c SHORT = null;
                public static final Yi.a.b.c.EnumC0303c STRING = null;
                private static ej.i.b<Yi.a.b.c.EnumC0303c> internalValueMap;
                private final int value;

                /* JADX INFO: renamed from: Yi.a$b$c$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                public static class C0304a implements ej.i.b<Yi.a.b.c.EnumC0303c> {
                }

                static {
                        Yi.a$b$c$c r0 = new Yi.a$b$c$c
                        java.lang.String r1 = "BYTE"
                        r2 = 0
                        r0.<init>(r1, r2, r2)
                        Yi.a.b.c.EnumC0303c.BYTE = r0
                        Yi.a$b$c$c r1 = new Yi.a$b$c$c
                        java.lang.String r2 = "CHAR"
                        r3 = 1
                        r1.<init>(r2, r3, r3)
                        Yi.a.b.c.EnumC0303c.CHAR = r1
                        Yi.a$b$c$c r2 = new Yi.a$b$c$c
                        java.lang.String r3 = "SHORT"
                        r4 = 2
                        r2.<init>(r3, r4, r4)
                        Yi.a.b.c.EnumC0303c.SHORT = r2
                        Yi.a$b$c$c r3 = new Yi.a$b$c$c
                        java.lang.String r4 = "INT"
                        r5 = 3
                        r3.<init>(r4, r5, r5)
                        Yi.a.b.c.EnumC0303c.INT = r3
                        Yi.a$b$c$c r4 = new Yi.a$b$c$c
                        java.lang.String r5 = "LONG"
                        r6 = 4
                        r4.<init>(r5, r6, r6)
                        Yi.a.b.c.EnumC0303c.LONG = r4
                        Yi.a$b$c$c r5 = new Yi.a$b$c$c
                        java.lang.String r6 = "FLOAT"
                        r7 = 5
                        r5.<init>(r6, r7, r7)
                        Yi.a.b.c.EnumC0303c.FLOAT = r5
                        Yi.a$b$c$c r6 = new Yi.a$b$c$c
                        java.lang.String r7 = "DOUBLE"
                        r8 = 6
                        r6.<init>(r7, r8, r8)
                        Yi.a.b.c.EnumC0303c.DOUBLE = r6
                        Yi.a$b$c$c r7 = new Yi.a$b$c$c
                        java.lang.String r8 = "BOOLEAN"
                        r9 = 7
                        r7.<init>(r8, r9, r9)
                        Yi.a.b.c.EnumC0303c.BOOLEAN = r7
                        Yi.a$b$c$c r8 = new Yi.a$b$c$c
                        java.lang.String r9 = "STRING"
                        r10 = 8
                        r8.<init>(r9, r10, r10)
                        Yi.a.b.c.EnumC0303c.STRING = r8
                        Yi.a$b$c$c r9 = new Yi.a$b$c$c
                        java.lang.String r10 = "CLASS"
                        r11 = 9
                        r9.<init>(r10, r11, r11)
                        Yi.a.b.c.EnumC0303c.CLASS = r9
                        Yi.a$b$c$c r10 = new Yi.a$b$c$c
                        java.lang.String r11 = "ENUM"
                        r12 = 10
                        r10.<init>(r11, r12, r12)
                        Yi.a.b.c.EnumC0303c.ENUM = r10
                        Yi.a$b$c$c r11 = new Yi.a$b$c$c
                        java.lang.String r12 = "ANNOTATION"
                        r13 = 11
                        r11.<init>(r12, r13, r13)
                        Yi.a.b.c.EnumC0303c.ANNOTATION = r11
                        Yi.a$b$c$c r12 = new Yi.a$b$c$c
                        java.lang.String r13 = "ARRAY"
                        r14 = 12
                        r12.<init>(r13, r14, r14)
                        Yi.a.b.c.EnumC0303c.ARRAY = r12
                        Yi.a$b$c$c[] r0 = new Yi.a.b.c.EnumC0303c[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
                        Yi.a.b.c.EnumC0303c.$VALUES = r0
                        Yi.a$b$c$c$a r0 = new Yi.a$b$c$c$a
                        r0.<init>()
                        Yi.a.b.c.EnumC0303c.internalValueMap = r0
                        return
                }

                public EnumC0303c(java.lang.String r1, int r2, int r3) {
                        r0 = this;
                        r0.<init>(r1, r2)
                        r0.value = r3
                        return
                }

                public static Yi.a.b.c.EnumC0303c a(int r0) {
                        switch(r0) {
                            case 0: goto L29;
                            case 1: goto L26;
                            case 2: goto L23;
                            case 3: goto L20;
                            case 4: goto L1d;
                            case 5: goto L1a;
                            case 6: goto L17;
                            case 7: goto L14;
                            case 8: goto L11;
                            case 9: goto Le;
                            case 10: goto Lb;
                            case 11: goto L8;
                            case 12: goto L5;
                            default: goto L3;
                        }
                    L3:
                        r0 = 0
                        return r0
                    L5:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.ARRAY
                        return r0
                    L8:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.ANNOTATION
                        return r0
                    Lb:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.ENUM
                        return r0
                    Le:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.CLASS
                        return r0
                    L11:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.STRING
                        return r0
                    L14:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.BOOLEAN
                        return r0
                    L17:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.DOUBLE
                        return r0
                    L1a:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.FLOAT
                        return r0
                    L1d:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.LONG
                        return r0
                    L20:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.INT
                        return r0
                    L23:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.SHORT
                        return r0
                    L26:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.CHAR
                        return r0
                    L29:
                        Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.BYTE
                        return r0
                }

                public static Yi.a.b.c.EnumC0303c valueOf(java.lang.String r1) {
                        java.lang.Class<Yi.a$b$c$c> r0 = Yi.a.b.c.EnumC0303c.class
                        java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                        Yi.a$b$c$c r1 = (Yi.a.b.c.EnumC0303c) r1
                        return r1
                }

                public static Yi.a.b.c.EnumC0303c[] values() {
                        Yi.a$b$c$c[] r0 = Yi.a.b.c.EnumC0303c.$VALUES
                        java.lang.Object r0 = r0.clone()
                        Yi.a$b$c$c[] r0 = (Yi.a.b.c.EnumC0303c[]) r0
                        return r0
                }

                @Override // ej.i.a
                public final int getNumber() {
                        r0 = this;
                        int r0 = r0.value
                        return r0
                }
            }

            static {
                    Yi.a$b$c$a r0 = new Yi.a$b$c$a
                    r0.<init>()
                    Yi.a.b.c.f27007Q = r0
                    Yi.a$b$c r0 = new Yi.a$b$c
                    r0.<init>()
                    Yi.a.b.c.f27006M = r0
                    r0.d()
                    return
            }

            public c() {
                    r1 = this;
                    r1.<init>()
                    r0 = -1
                    r1.f27008H = r0
                    r1.f27009L = r0
                    ej.o r0 = p109ej.c.f57350a
                    r1.f27010a = r0
                    return
            }

            public c(Yi.a.b.c.C0302b r2) {
                    r1 = this;
                    r1.<init>()
                    r0 = -1
                    r1.f27008H = r0
                    r1.f27009L = r0
                    ej.c r2 = r2.f57381a
                    r1.f27010a = r2
                    return
            }

            public c(p109ej.d r13, p109ej.f r14) throws p109ej.j {
                    r12 = this;
                    r12.<init>()
                    r0 = -1
                    r12.f27008H = r0
                    r12.f27009L = r0
                    r12.d()
                    ej.c$b r0 = new ej.c$b
                    r0.<init>()
                    r1 = 1
                    ej.e r2 = p109ej.e.j(r0, r1)
                    r3 = 0
                    r4 = r3
                L17:
                    r5 = 256(0x100, float:3.59E-43)
                    if (r3 != 0) goto L141
                    int r6 = r13.n()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    switch(r6) {
                        case 0: goto L28;
                        case 8: goto Lf8;
                        case 16: goto Le3;
                        case 29: goto Ld1;
                        case 33: goto Lbf;
                        case 40: goto Lb1;
                        case 48: goto La3;
                        case 56: goto L95;
                        case 66: goto L64;
                        case 74: goto L4c;
                        case 80: goto L3f;
                        case 88: goto L2a;
                        default: goto L22;
                    }     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                L22:
                    boolean r5 = r13.q(r6, r2)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    if (r5 != 0) goto L17
                L28:
                    r3 = r1
                    goto L17
                L2a:
                    int r6 = r12.f27011b     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6 = r6 | r5
                    r12.f27011b = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    int r6 = r13.k()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r12.f27020x = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L17
                L36:
                    r13 = move-exception
                    goto L122
                L39:
                    r13 = move-exception
                    goto L113
                L3c:
                    r13 = move-exception
                    goto L11f
                L3f:
                    int r6 = r12.f27011b     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6 = r6 | 512(0x200, float:7.17E-43)
                    r12.f27011b = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    int r6 = r13.k()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r12.f27021y = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L17
                L4c:
                    r6 = r4 & 256(0x100, float:3.59E-43)
                    if (r6 == r5) goto L58
                    java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6.<init>()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r12.l = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r4 = r5
                L58:
                    java.util.List<Yi.a$b$c> r6 = r12.l     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    Yi.a$b$c$a r7 = Yi.a.b.c.f27007Q     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    ej.p r7 = r13.g(r7, r14)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6.add(r7)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L17
                L64:
                    int r6 = r12.f27011b     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r7 = 128(0x80, float:1.8E-43)
                    r6 = r6 & r7
                    if (r6 != r7) goto L79
                    Yi.a r6 = r12.f27019k     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6.getClass()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    Yi.a$c r8 = new Yi.a$c     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r8.<init>()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r8.g(r6)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L7a
                L79:
                    r8 = 0
                L7a:
                    Yi.a$a r6 = Yi.a.f26988h     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    ej.p r6 = r13.g(r6, r14)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    Yi.a r6 = (Yi.a) r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r12.f27019k = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    if (r8 == 0) goto L8f
                    r8.g(r6)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    Yi.a r6 = r8.f()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r12.f27019k = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                L8f:
                    int r6 = r12.f27011b     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6 = r6 | r7
                    r12.f27011b = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L17
                L95:
                    int r6 = r12.f27011b     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6 = r6 | 64
                    r12.f27011b = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    int r6 = r13.k()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r12.f27018j = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L17
                La3:
                    int r6 = r12.f27011b     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6 = r6 | 32
                    r12.f27011b = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    int r6 = r13.k()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r12.f27017h = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L17
                Lb1:
                    int r6 = r12.f27011b     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6 = r6 | 16
                    r12.f27011b = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    int r6 = r13.k()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r12.f27016g = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L17
                Lbf:
                    int r6 = r12.f27011b     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6 = r6 | 8
                    r12.f27011b = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    long r6 = r13.j()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    double r6 = java.lang.Double.longBitsToDouble(r6)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r12.f27015f = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L17
                Ld1:
                    int r6 = r12.f27011b     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6 = r6 | 4
                    r12.f27011b = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    int r6 = r13.i()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    float r6 = java.lang.Float.intBitsToFloat(r6)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r12.f27014e = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L17
                Le3:
                    int r6 = r12.f27011b     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6 = r6 | 2
                    r12.f27011b = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    long r6 = r13.l()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    long r8 = r6 >>> r1
                    r10 = 1
                    long r6 = r6 & r10
                    long r6 = -r6
                    long r6 = r6 ^ r8
                    r12.f27013d = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L17
                Lf8:
                    int r7 = r13.k()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    Yi.a$b$c$c r8 = Yi.a.b.c.EnumC0303c.a(r7)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    if (r8 != 0) goto L10a
                    r2.v(r6)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r2.v(r7)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L17
                L10a:
                    int r6 = r12.f27011b     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r6 = r6 | r1
                    r12.f27011b = r6     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    r12.f27012c = r8     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39 p109ej.j -> L3c
                    goto L17
                L113:
                    ej.j r14 = new ej.j     // Catch: java.lang.Throwable -> L36
                    java.lang.String r13 = r13.getMessage()     // Catch: java.lang.Throwable -> L36
                    r14.<init>(r13)     // Catch: java.lang.Throwable -> L36
                    r14.f57396a = r12     // Catch: java.lang.Throwable -> L36
                    throw r14     // Catch: java.lang.Throwable -> L36
                L11f:
                    r13.f57396a = r12     // Catch: java.lang.Throwable -> L36
                    throw r13     // Catch: java.lang.Throwable -> L36
                L122:
                    r14 = r4 & 256(0x100, float:3.59E-43)
                    if (r14 != r5) goto L12e
                    java.util.List<Yi.a$b$c> r14 = r12.l
                    java.util.List r14 = java.util.Collections.unmodifiableList(r14)
                    r12.l = r14
                L12e:
                    r2.i()     // Catch: java.io.IOException -> L131 java.lang.Throwable -> L138
                L131:
                    ej.c r14 = r0.c()
                    r12.f27010a = r14
                    goto L140
                L138:
                    r13 = move-exception
                    ej.c r14 = r0.c()
                    r12.f27010a = r14
                    throw r13
                L140:
                    throw r13
                L141:
                    r13 = r4 & 256(0x100, float:3.59E-43)
                    if (r13 != r5) goto L14d
                    java.util.List<Yi.a$b$c> r13 = r12.l
                    java.util.List r13 = java.util.Collections.unmodifiableList(r13)
                    r12.l = r13
                L14d:
                    r2.i()     // Catch: java.lang.Throwable -> L157 java.io.IOException -> L15f
                    ej.c r13 = r0.c()
                    r12.f27010a = r13
                    return
                L157:
                    r13 = move-exception
                    ej.c r14 = r0.c()
                    r12.f27010a = r14
                    throw r13
                L15f:
                    ej.c r13 = r0.c()
                    r12.f27010a = r13
                    return
            }

            @Override // p109ej.p
            public final void a(p109ej.e r9) throws java.io.IOException {
                    r8 = this;
                    r8.getSerializedSize()
                    int r0 = r8.f27011b
                    r1 = 1
                    r0 = r0 & r1
                    if (r0 != r1) goto L12
                    Yi.a$b$c$c r0 = r8.f27012c
                    int r0 = r0.getNumber()
                    r9.l(r1, r0)
                L12:
                    int r0 = r8.f27011b
                    r2 = 2
                    r0 = r0 & r2
                    r3 = 0
                    if (r0 != r2) goto L27
                    long r4 = r8.f27013d
                    r9.x(r2, r3)
                    long r6 = r4 << r1
                    r0 = 63
                    long r4 = r4 >> r0
                    long r4 = r4 ^ r6
                    r9.w(r4)
                L27:
                    int r0 = r8.f27011b
                    r2 = 4
                    r0 = r0 & r2
                    r4 = 5
                    if (r0 != r2) goto L3b
                    float r0 = r8.f27014e
                    r5 = 3
                    r9.x(r5, r4)
                    int r0 = java.lang.Float.floatToRawIntBits(r0)
                    r9.t(r0)
                L3b:
                    int r0 = r8.f27011b
                    r5 = 8
                    r0 = r0 & r5
                    if (r0 != r5) goto L4e
                    double r6 = r8.f27015f
                    r9.x(r2, r1)
                    long r0 = java.lang.Double.doubleToRawLongBits(r6)
                    r9.u(r0)
                L4e:
                    int r0 = r8.f27011b
                    r1 = 16
                    r0 = r0 & r1
                    if (r0 != r1) goto L5a
                    int r0 = r8.f27016g
                    r9.m(r4, r0)
                L5a:
                    int r0 = r8.f27011b
                    r1 = 32
                    r0 = r0 & r1
                    if (r0 != r1) goto L67
                    r0 = 6
                    int r1 = r8.f27017h
                    r9.m(r0, r1)
                L67:
                    int r0 = r8.f27011b
                    r1 = 64
                    r0 = r0 & r1
                    if (r0 != r1) goto L74
                    r0 = 7
                    int r1 = r8.f27018j
                    r9.m(r0, r1)
                L74:
                    int r0 = r8.f27011b
                    r1 = 128(0x80, float:1.8E-43)
                    r0 = r0 & r1
                    if (r0 != r1) goto L80
                    Yi.a r0 = r8.f27019k
                    r9.o(r5, r0)
                L80:
                    java.util.List<Yi.a$b$c> r0 = r8.l
                    int r0 = r0.size()
                    if (r3 >= r0) goto L98
                    java.util.List<Yi.a$b$c> r0 = r8.l
                    java.lang.Object r0 = r0.get(r3)
                    ej.p r0 = (p109ej.p) r0
                    r1 = 9
                    r9.o(r1, r0)
                    int r3 = r3 + 1
                    goto L80
                L98:
                    int r0 = r8.f27011b
                    r1 = 512(0x200, float:7.17E-43)
                    r0 = r0 & r1
                    if (r0 != r1) goto La6
                    r0 = 10
                    int r1 = r8.f27021y
                    r9.m(r0, r1)
                La6:
                    int r0 = r8.f27011b
                    r1 = 256(0x100, float:3.59E-43)
                    r0 = r0 & r1
                    if (r0 != r1) goto Lb4
                    r0 = 11
                    int r1 = r8.f27020x
                    r9.m(r0, r1)
                Lb4:
                    ej.c r8 = r8.f27010a
                    r9.r(r8)
                    return
            }

            public final void d() {
                    r2 = this;
                    Yi.a$b$c$c r0 = Yi.a.b.c.EnumC0303c.BYTE
                    r2.f27012c = r0
                    r0 = 0
                    r2.f27013d = r0
                    r0 = 0
                    r2.f27014e = r0
                    r0 = 0
                    r2.f27015f = r0
                    r0 = 0
                    r2.f27016g = r0
                    r2.f27017h = r0
                    r2.f27018j = r0
                    Yi.a r1 = Yi.a.f26987g
                    r2.f27019k = r1
                    java.util.List r1 = java.util.Collections.EMPTY_LIST
                    r2.l = r1
                    r2.f27020x = r0
                    r2.f27021y = r0
                    return
            }

            @Override // p109ej.p
            public final int getSerializedSize() {
                    r9 = this;
                    int r0 = r9.f27009L
                    r1 = -1
                    if (r0 == r1) goto L6
                    return r0
                L6:
                    int r0 = r9.f27011b
                    r1 = 1
                    r0 = r0 & r1
                    r2 = 0
                    if (r0 != r1) goto L18
                    Yi.a$b$c$c r0 = r9.f27012c
                    int r0 = r0.getNumber()
                    int r0 = p109ej.e.a(r1, r0)
                    goto L19
                L18:
                    r0 = r2
                L19:
                    int r3 = r9.f27011b
                    r4 = 2
                    r3 = r3 & r4
                    if (r3 != r4) goto L32
                    long r5 = r9.f27013d
                    int r3 = p109ej.e.h(r4)
                    long r7 = r5 << r1
                    r1 = 63
                    long r4 = r5 >> r1
                    long r4 = r4 ^ r7
                    int r1 = p109ej.e.g(r4)
                    int r1 = r1 + r3
                    int r0 = r0 + r1
                L32:
                    int r1 = r9.f27011b
                    r3 = 4
                    r1 = r1 & r3
                    if (r1 != r3) goto L3f
                    r1 = 3
                    int r1 = p109ej.e.h(r1)
                    int r1 = r1 + r3
                    int r0 = r0 + r1
                L3f:
                    int r1 = r9.f27011b
                    r4 = 8
                    r1 = r1 & r4
                    if (r1 != r4) goto L4c
                    int r1 = p109ej.e.h(r3)
                    int r1 = r1 + r4
                    int r0 = r0 + r1
                L4c:
                    int r1 = r9.f27011b
                    r3 = 16
                    r1 = r1 & r3
                    if (r1 != r3) goto L5b
                    r1 = 5
                    int r3 = r9.f27016g
                    int r1 = p109ej.e.b(r1, r3)
                    int r0 = r0 + r1
                L5b:
                    int r1 = r9.f27011b
                    r3 = 32
                    r1 = r1 & r3
                    if (r1 != r3) goto L6a
                    r1 = 6
                    int r3 = r9.f27017h
                    int r1 = p109ej.e.b(r1, r3)
                    int r0 = r0 + r1
                L6a:
                    int r1 = r9.f27011b
                    r3 = 64
                    r1 = r1 & r3
                    if (r1 != r3) goto L79
                    r1 = 7
                    int r3 = r9.f27018j
                    int r1 = p109ej.e.b(r1, r3)
                    int r0 = r0 + r1
                L79:
                    int r1 = r9.f27011b
                    r3 = 128(0x80, float:1.8E-43)
                    r1 = r1 & r3
                    if (r1 != r3) goto L87
                    Yi.a r1 = r9.f27019k
                    int r1 = p109ej.e.d(r4, r1)
                    int r0 = r0 + r1
                L87:
                    java.util.List<Yi.a$b$c> r1 = r9.l
                    int r1 = r1.size()
                    if (r2 >= r1) goto La1
                    java.util.List<Yi.a$b$c> r1 = r9.l
                    java.lang.Object r1 = r1.get(r2)
                    ej.p r1 = (p109ej.p) r1
                    r3 = 9
                    int r1 = p109ej.e.d(r3, r1)
                    int r0 = r0 + r1
                    int r2 = r2 + 1
                    goto L87
                La1:
                    int r1 = r9.f27011b
                    r2 = 512(0x200, float:7.17E-43)
                    r1 = r1 & r2
                    if (r1 != r2) goto Lb1
                    r1 = 10
                    int r2 = r9.f27021y
                    int r1 = p109ej.e.b(r1, r2)
                    int r0 = r0 + r1
                Lb1:
                    int r1 = r9.f27011b
                    r2 = 256(0x100, float:3.59E-43)
                    r1 = r1 & r2
                    if (r1 != r2) goto Lc1
                    r1 = 11
                    int r2 = r9.f27020x
                    int r1 = p109ej.e.b(r1, r2)
                    int r0 = r0 + r1
                Lc1:
                    ej.c r1 = r9.f27010a
                    int r1 = r1.size()
                    int r1 = r1 + r0
                    r9.f27009L = r1
                    return r1
            }

            @Override // p109ej.q
            public final boolean isInitialized() {
                    r4 = this;
                    byte r0 = r4.f27008H
                    r1 = 1
                    if (r0 != r1) goto L6
                    return r1
                L6:
                    r2 = 0
                    if (r0 != 0) goto La
                    return r2
                La:
                    int r0 = r4.f27011b
                    r3 = 128(0x80, float:1.8E-43)
                    r0 = r0 & r3
                    if (r0 != r3) goto L1c
                    Yi.a r0 = r4.f27019k
                    boolean r0 = r0.isInitialized()
                    if (r0 != 0) goto L1c
                    r4.f27008H = r2
                    return r2
                L1c:
                    r0 = r2
                L1d:
                    java.util.List<Yi.a$b$c> r3 = r4.l
                    int r3 = r3.size()
                    if (r0 >= r3) goto L39
                    java.util.List<Yi.a$b$c> r3 = r4.l
                    java.lang.Object r3 = r3.get(r0)
                    Yi.a$b$c r3 = (Yi.a.b.c) r3
                    boolean r3 = r3.isInitialized()
                    if (r3 != 0) goto L36
                    r4.f27008H = r2
                    return r2
                L36:
                    int r0 = r0 + 1
                    goto L1d
                L39:
                    r4.f27008H = r1
                    return r1
            }

            @Override // p109ej.p
            public final ej.p.a newBuilderForType() {
                    r0 = this;
                    Yi.a$b$c$b r0 = new Yi.a$b$c$b
                    r0.<init>()
                    return r0
            }

            @Override // p109ej.p
            public final ej.p.a toBuilder() {
                    r1 = this;
                    Yi.a$b$c$b r0 = new Yi.a$b$c$b
                    r0.<init>()
                    r0.g(r1)
                    return r0
            }
        }

        static {
                Yi.a$b$a r0 = new Yi.a$b$a
                r0.<init>()
                Yi.a.b.f26996h = r0
                Yi.a$b r0 = new Yi.a$b
                r0.<init>()
                Yi.a.b.f26995g = r0
                r1 = 0
                r0.f26999c = r1
                Yi.a$b$c r1 = Yi.a.b.c.f27006M
                r0.f27000d = r1
                return
        }

        public b() {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f27001e = r0
                r1.f27002f = r0
                ej.o r0 = p109ej.c.f57350a
                r1.f26997a = r0
                return
        }

        public b(Yi.a.b.C0300b r2) {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f27001e = r0
                r1.f27002f = r0
                ej.c r2 = r2.f57381a
                r1.f26997a = r2
                return
        }

        public b(p109ej.d r8, p109ej.f r9) throws p109ej.j {
                r7 = this;
                r7.<init>()
                r0 = -1
                r7.f27001e = r0
                r7.f27002f = r0
                r0 = 0
                r7.f26999c = r0
                Yi.a$b$c r1 = Yi.a.b.c.f27006M
                r7.f27000d = r1
                ej.c$b r1 = new ej.c$b
                r1.<init>()
                r2 = 1
                ej.e r3 = p109ej.e.j(r1, r2)
            L19:
                if (r0 != 0) goto L95
                int r4 = r8.n()     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                if (r4 == 0) goto L2f
                r5 = 8
                if (r4 == r5) goto L67
                r5 = 18
                if (r4 == r5) goto L31
                boolean r4 = r8.q(r4, r3)     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                if (r4 != 0) goto L19
            L2f:
                r0 = r2
                goto L19
            L31:
                int r4 = r7.f26998b     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                r5 = 2
                r4 = r4 & r5
                if (r4 != r5) goto L4b
                Yi.a$b$c r4 = r7.f27000d     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                r4.getClass()     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                Yi.a$b$c$b r6 = new Yi.a$b$c$b     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                r6.<init>()     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                r6.g(r4)     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                goto L4c
            L45:
                r8 = move-exception
                goto L82
            L47:
                r8 = move-exception
                goto L73
            L49:
                r8 = move-exception
                goto L7f
            L4b:
                r6 = 0
            L4c:
                Yi.a$b$c$a r4 = Yi.a.b.c.f27007Q     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                ej.p r4 = r8.g(r4, r9)     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                Yi.a$b$c r4 = (Yi.a.b.c) r4     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                r7.f27000d = r4     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                if (r6 == 0) goto L61
                r6.g(r4)     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                Yi.a$b$c r4 = r6.f()     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                r7.f27000d = r4     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
            L61:
                int r4 = r7.f26998b     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                r4 = r4 | r5
                r7.f26998b = r4     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                goto L19
            L67:
                int r4 = r7.f26998b     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                r4 = r4 | r2
                r7.f26998b = r4     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                int r4 = r8.k()     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                r7.f26999c = r4     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47 p109ej.j -> L49
                goto L19
            L73:
                ej.j r9 = new ej.j     // Catch: java.lang.Throwable -> L45
                java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L45
                r9.<init>(r8)     // Catch: java.lang.Throwable -> L45
                r9.f57396a = r7     // Catch: java.lang.Throwable -> L45
                throw r9     // Catch: java.lang.Throwable -> L45
            L7f:
                r8.f57396a = r7     // Catch: java.lang.Throwable -> L45
                throw r8     // Catch: java.lang.Throwable -> L45
            L82:
                r3.i()     // Catch: java.io.IOException -> L85 java.lang.Throwable -> L8c
            L85:
                ej.c r9 = r1.c()
                r7.f26997a = r9
                goto L94
            L8c:
                r8 = move-exception
                ej.c r9 = r1.c()
                r7.f26997a = r9
                throw r8
            L94:
                throw r8
            L95:
                r3.i()     // Catch: java.lang.Throwable -> L9f java.io.IOException -> La7
                ej.c r8 = r1.c()
                r7.f26997a = r8
                return
            L9f:
                r8 = move-exception
                ej.c r9 = r1.c()
                r7.f26997a = r9
                throw r8
            La7:
                ej.c r8 = r1.c()
                r7.f26997a = r8
                return
        }

        @Override // p109ej.p
        public final void a(p109ej.e r3) throws java.io.IOException {
                r2 = this;
                r2.getSerializedSize()
                int r0 = r2.f26998b
                r1 = 1
                r0 = r0 & r1
                if (r0 != r1) goto Le
                int r0 = r2.f26999c
                r3.m(r1, r0)
            Le:
                int r0 = r2.f26998b
                r1 = 2
                r0 = r0 & r1
                if (r0 != r1) goto L19
                Yi.a$b$c r0 = r2.f27000d
                r3.o(r1, r0)
            L19:
                ej.c r2 = r2.f26997a
                r3.r(r2)
                return
        }

        @Override // p109ej.p
        public final int getSerializedSize() {
                r3 = this;
                int r0 = r3.f27002f
                r1 = -1
                if (r0 == r1) goto L6
                return r0
            L6:
                int r0 = r3.f26998b
                r1 = 1
                r0 = r0 & r1
                if (r0 != r1) goto L13
                int r0 = r3.f26999c
                int r0 = p109ej.e.b(r1, r0)
                goto L14
            L13:
                r0 = 0
            L14:
                int r1 = r3.f26998b
                r2 = 2
                r1 = r1 & r2
                if (r1 != r2) goto L21
                Yi.a$b$c r1 = r3.f27000d
                int r1 = p109ej.e.d(r2, r1)
                int r0 = r0 + r1
            L21:
                ej.c r1 = r3.f26997a
                int r1 = r1.size()
                int r1 = r1 + r0
                r3.f27002f = r1
                return r1
        }

        @Override // p109ej.q
        public final boolean isInitialized() {
                r4 = this;
                byte r0 = r4.f27001e
                r1 = 1
                if (r0 != r1) goto L6
                return r1
            L6:
                r2 = 0
                if (r0 != 0) goto La
                return r2
            La:
                int r0 = r4.f26998b
                r3 = r0 & 1
                if (r3 != r1) goto L25
                r3 = 2
                r0 = r0 & r3
                if (r0 != r3) goto L22
                Yi.a$b$c r0 = r4.f27000d
                boolean r0 = r0.isInitialized()
                if (r0 != 0) goto L1f
                r4.f27001e = r2
                return r2
            L1f:
                r4.f27001e = r1
                return r1
            L22:
                r4.f27001e = r2
                return r2
            L25:
                r4.f27001e = r2
                return r2
        }

        @Override // p109ej.p
        public final ej.p.a newBuilderForType() {
                r0 = this;
                Yi.a$b$b r0 = new Yi.a$b$b
                r0.<init>()
                return r0
        }

        @Override // p109ej.p
        public final ej.p.a toBuilder() {
                r1 = this;
                Yi.a$b$b r0 = new Yi.a$b$b
                r0.<init>()
                r0.g(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends ej.h.b<Yi.a, Yi.a.c> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27034c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.util.List<Yi.a.b> f27035d;

        public c() {
                r1 = this;
                r1.<init>()
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.f27035d = r0
                return
        }

        @Override // p109ej.a.AbstractC0676a
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a b(p109ej.d r1, p109ej.f r2) throws java.io.IOException {
                r0 = this;
                r0.h(r1, r2)
                return r0
        }

        @Override // ej.p.a
        public final p109ej.p build() {
                r1 = this;
                Yi.a r1 = r1.f()
                boolean r0 = r1.isInitialized()
                if (r0 == 0) goto Lb
                return r1
            Lb:
                ej.v r1 = new ej.v
                r1.<init>()
                throw r1
        }

        @Override // ej.h.b
        public final ej.h.b c() {
                r1 = this;
                Yi.a$c r0 = new Yi.a$c
                r0.<init>()
                Yi.a r1 = r1.f()
                r0.g(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.a$c r0 = new Yi.a$c
                r0.<init>()
                Yi.a r1 = r1.f()
                r0.g(r1)
                return r0
        }

        @Override // p109ej.a.AbstractC0676a, ej.p.a
        public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d r1, p109ej.f r2) throws java.io.IOException {
                r0 = this;
                r0.h(r1, r2)
                return r0
        }

        @Override // ej.h.b
        public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h r1) {
                r0 = this;
                Yi.a r1 = (Yi.a) r1
                r0.g(r1)
                return r0
        }

        public final Yi.a f() {
                r4 = this;
                Yi.a r0 = new Yi.a
                r0.<init>(r4)
                int r1 = r4.f27033b
                r2 = r1 & 1
                r3 = 1
                if (r2 != r3) goto Ld
                goto Le
            Ld:
                r3 = 0
            Le:
                int r2 = r4.f27034c
                r0.f26991c = r2
                r2 = 2
                r1 = r1 & r2
                if (r1 != r2) goto L24
                java.util.List<Yi.a$b> r1 = r4.f27035d
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r4.f27035d = r1
                int r1 = r4.f27033b
                r1 = r1 & (-3)
                r4.f27033b = r1
            L24:
                java.util.List<Yi.a$b> r4 = r4.f27035d
                r0.f26992d = r4
                r0.f26990b = r3
                return r0
        }

        public final void g(Yi.a r4) {
                r3 = this;
                Yi.a r0 = Yi.a.f26987g
                if (r4 != r0) goto L5
                return
            L5:
                int r0 = r4.f26990b
                r1 = 1
                r0 = r0 & r1
                if (r0 != r1) goto L14
                int r0 = r4.f26991c
                int r2 = r3.f27033b
                r1 = r1 | r2
                r3.f27033b = r1
                r3.f27034c = r0
            L14:
                java.util.List<Yi.a$b> r0 = r4.f26992d
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L4a
                java.util.List<Yi.a$b> r0 = r3.f27035d
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L2f
                java.util.List<Yi.a$b> r0 = r4.f26992d
                r3.f27035d = r0
                int r0 = r3.f27033b
                r0 = r0 & (-3)
                r3.f27033b = r0
                goto L4a
            L2f:
                int r0 = r3.f27033b
                r1 = 2
                r0 = r0 & r1
                if (r0 == r1) goto L43
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.a$b> r2 = r3.f27035d
                r0.<init>(r2)
                r3.f27035d = r0
                int r0 = r3.f27033b
                r0 = r0 | r1
                r3.f27033b = r0
            L43:
                java.util.List<Yi.a$b> r0 = r3.f27035d
                java.util.List<Yi.a$b> r1 = r4.f26992d
                r0.addAll(r1)
            L4a:
                ej.c r0 = r3.f57381a
                ej.c r4 = r4.f26989a
                ej.c r4 = r0.e(r4)
                r3.f57381a = r4
                return
        }

        public final void h(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.a$a r1 = Yi.a.f26988h     // Catch: java.lang.Throwable -> Ld p109ej.j -> Lf
                java.lang.Object r3 = r1.a(r3, r4)     // Catch: java.lang.Throwable -> Ld p109ej.j -> Lf
                Yi.a r3 = (Yi.a) r3     // Catch: java.lang.Throwable -> Ld p109ej.j -> Lf
                r2.g(r3)
                return
            Ld:
                r3 = move-exception
                goto L17
            Lf:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Ld
                Yi.a r4 = (Yi.a) r4     // Catch: java.lang.Throwable -> Ld
                throw r3     // Catch: java.lang.Throwable -> L15
            L15:
                r3 = move-exception
                r0 = r4
            L17:
                if (r0 == 0) goto L1c
                r2.g(r0)
            L1c:
                throw r3
        }
    }

    static {
            Yi.a$a r0 = new Yi.a$a
            r0.<init>()
            Yi.a.f26988h = r0
            Yi.a r0 = new Yi.a
            r0.<init>()
            Yi.a.f26987g = r0
            r1 = 0
            r0.f26991c = r1
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.f26992d = r1
            return
    }

    public a() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f26993e = r0
            r1.f26994f = r0
            ej.o r0 = p109ej.c.f57350a
            r1.f26989a = r0
            return
    }

    public a(Yi.a.c r2) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f26993e = r0
            r1.f26994f = r0
            ej.c r2 = r2.f57381a
            r1.f26989a = r2
            return
    }

    public a(p109ej.d r9, p109ej.f r10) throws p109ej.j {
            r8 = this;
            r8.<init>()
            r0 = -1
            r8.f26993e = r0
            r8.f26994f = r0
            r0 = 0
            r8.f26991c = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r8.f26992d = r1
            ej.c$b r1 = new ej.c$b
            r1.<init>()
            r2 = 1
            ej.e r3 = p109ej.e.j(r1, r2)
            r4 = r0
        L1a:
            r5 = 2
            if (r0 != 0) goto L8c
            int r6 = r9.n()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            if (r6 == 0) goto L31
            r7 = 8
            if (r6 == r7) goto L52
            r7 = 18
            if (r6 == r7) goto L33
            boolean r5 = r9.q(r6, r3)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            if (r5 != 0) goto L1a
        L31:
            r0 = r2
            goto L1a
        L33:
            r6 = r4 & 2
            if (r6 == r5) goto L46
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            r6.<init>()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            r8.f26992d = r6     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            r4 = r5
            goto L46
        L40:
            r9 = move-exception
            goto L6d
        L42:
            r9 = move-exception
            goto L5e
        L44:
            r9 = move-exception
            goto L6a
        L46:
            java.util.List<Yi.a$b> r6 = r8.f26992d     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            Yi.a$b$a r7 = Yi.a.b.f26996h     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            ej.p r7 = r9.g(r7, r10)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            r6.add(r7)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            goto L1a
        L52:
            int r6 = r8.f26990b     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            r6 = r6 | r2
            r8.f26990b = r6     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            int r6 = r9.k()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            r8.f26991c = r6     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42 p109ej.j -> L44
            goto L1a
        L5e:
            ej.j r10 = new ej.j     // Catch: java.lang.Throwable -> L40
            java.lang.String r9 = r9.getMessage()     // Catch: java.lang.Throwable -> L40
            r10.<init>(r9)     // Catch: java.lang.Throwable -> L40
            r10.f57396a = r8     // Catch: java.lang.Throwable -> L40
            throw r10     // Catch: java.lang.Throwable -> L40
        L6a:
            r9.f57396a = r8     // Catch: java.lang.Throwable -> L40
            throw r9     // Catch: java.lang.Throwable -> L40
        L6d:
            r10 = r4 & 2
            if (r10 != r5) goto L79
            java.util.List<Yi.a$b> r10 = r8.f26992d
            java.util.List r10 = java.util.Collections.unmodifiableList(r10)
            r8.f26992d = r10
        L79:
            r3.i()     // Catch: java.io.IOException -> L7c java.lang.Throwable -> L83
        L7c:
            ej.c r10 = r1.c()
            r8.f26989a = r10
            goto L8b
        L83:
            r9 = move-exception
            ej.c r10 = r1.c()
            r8.f26989a = r10
            throw r9
        L8b:
            throw r9
        L8c:
            r9 = r4 & 2
            if (r9 != r5) goto L98
            java.util.List<Yi.a$b> r9 = r8.f26992d
            java.util.List r9 = java.util.Collections.unmodifiableList(r9)
            r8.f26992d = r9
        L98:
            r3.i()     // Catch: java.lang.Throwable -> La2 java.io.IOException -> Laa
            ej.c r9 = r1.c()
            r8.f26989a = r9
            return
        La2:
            r9 = move-exception
            ej.c r10 = r1.c()
            r8.f26989a = r10
            throw r9
        Laa:
            ej.c r9 = r1.c()
            r8.f26989a = r9
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r4) throws java.io.IOException {
            r3 = this;
            r3.getSerializedSize()
            int r0 = r3.f26990b
            r1 = 1
            r0 = r0 & r1
            if (r0 != r1) goto Le
            int r0 = r3.f26991c
            r4.m(r1, r0)
        Le:
            r0 = 0
        Lf:
            java.util.List<Yi.a$b> r1 = r3.f26992d
            int r1 = r1.size()
            if (r0 >= r1) goto L26
            java.util.List<Yi.a$b> r1 = r3.f26992d
            java.lang.Object r1 = r1.get(r0)
            ej.p r1 = (p109ej.p) r1
            r2 = 2
            r4.o(r2, r1)
            int r0 = r0 + 1
            goto Lf
        L26:
            ej.c r3 = r3.f26989a
            r4.r(r3)
            return
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r4 = this;
            int r0 = r4.f26994f
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r4.f26990b
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 != r1) goto L14
            int r0 = r4.f26991c
            int r0 = p109ej.e.b(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            java.util.List<Yi.a$b> r1 = r4.f26992d
            int r1 = r1.size()
            if (r2 >= r1) goto L2e
            java.util.List<Yi.a$b> r1 = r4.f26992d
            java.lang.Object r1 = r1.get(r2)
            ej.p r1 = (p109ej.p) r1
            r3 = 2
            int r1 = p109ej.e.d(r3, r1)
            int r0 = r0 + r1
            int r2 = r2 + 1
            goto L15
        L2e:
            ej.c r1 = r4.f26989a
            int r1 = r1.size()
            int r1 = r1 + r0
            r4.f26994f = r1
            return r1
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r4 = this;
            byte r0 = r4.f26993e
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            int r0 = r4.f26990b
            r0 = r0 & r1
            if (r0 != r1) goto L2f
            r0 = r2
        L10:
            java.util.List<Yi.a$b> r3 = r4.f26992d
            int r3 = r3.size()
            if (r0 >= r3) goto L2c
            java.util.List<Yi.a$b> r3 = r4.f26992d
            java.lang.Object r3 = r3.get(r0)
            Yi.a$b r3 = (Yi.a.b) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L29
            r4.f26993e = r2
            return r2
        L29:
            int r0 = r0 + 1
            goto L10
        L2c:
            r4.f26993e = r1
            return r1
        L2f:
            r4.f26993e = r2
            return r2
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.a$c r0 = new Yi.a$c
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.a$c r0 = new Yi.a$c
            r0.<init>()
            r0.g(r1)
            return r0
    }
}
