package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface K {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f4701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f4702b;

        public a(java.lang.String r1, byte[] r2) {
                r0 = this;
                r0.<init>()
                r0.f4701a = r1
                r0.f4702b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f4703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.List<G4.K.a> f4705c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f4706d;

        public b(int r1, java.lang.String r2, int r3, java.util.ArrayList r4, byte[] r5) {
                r0 = this;
                r0.<init>()
                r0.f4703a = r2
                r0.f4704b = r3
                if (r4 != 0) goto Lc
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                goto L10
            Lc:
                java.util.List r1 = java.util.Collections.unmodifiableList(r4)
            L10:
                r0.f4705c = r1
                r0.f4706d = r5
                return
        }

        public final int a() {
                r1 = this;
                r0 = 2
                int r1 = r1.f4704b
                if (r1 == r0) goto Ld
                r0 = 3
                if (r1 == r0) goto La
                r1 = 0
                return r1
            La:
                r1 = 512(0x200, float:7.17E-43)
                return r1
            Ld:
                r1 = 2048(0x800, float:2.87E-42)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f4707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4710d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.String f4711e;

        public c(int r2, int r3) {
                r1 = this;
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r1.<init>(r0, r2, r3)
                return
        }

        public c(int r4, int r5, int r6) {
                r3 = this;
                r3.<init>()
                java.lang.String r0 = ""
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r4 == r1) goto L1b
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r4)
                java.lang.String r4 = "/"
                r2.append(r4)
                java.lang.String r4 = r2.toString()
                goto L1c
            L1b:
                r4 = r0
            L1c:
                r3.f4707a = r4
                r3.f4708b = r5
                r3.f4709c = r6
                r3.f4710d = r1
                r3.f4711e = r0
                return
        }

        public final void a() {
                r2 = this;
                int r0 = r2.f4710d
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r0 != r1) goto L9
                int r0 = r2.f4708b
                goto Lc
            L9:
                int r1 = r2.f4709c
                int r0 = r0 + r1
            Lc:
                r2.f4710d = r0
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r2.f4707a
                r0.append(r1)
                int r1 = r2.f4710d
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r2.f4711e = r0
                return
        }

        public final void b() {
                r1 = this;
                int r1 = r1.f4710d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r1 == r0) goto L7
                return
            L7:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "generateNewId() must be called before retrieving ids."
                r1.<init>(r0)
                throw r1
        }
    }

    void a(C3.U r1, Z3.InterfaceC2808p r2, G4.K.c r3);

    void b(int r1, C3.K r2) throws p509z3.B;

    void seek();
}
