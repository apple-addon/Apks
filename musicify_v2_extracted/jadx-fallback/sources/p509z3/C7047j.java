package p509z3;

/* JADX INFO: renamed from: z3.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7047j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f86753e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String f86754f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f86755g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f86756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p509z3.C7047j.a f86757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p509z3.C7047j.b f86758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p509z3.C7047j.c f86759d;

    /* JADX INFO: renamed from: z3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends android.os.Binder {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p509z3.C7047j f86760f;

        public a(p509z3.C7047j r1) {
                r0 = this;
                r0.f86760f = r1
                r0.<init>()
                return
        }
    }

    /* JADX INFO: renamed from: z3.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.SharedMemory f86761a;

        public b(android.os.SharedMemory r1) {
                r0 = this;
                r0.<init>()
                r0.f86761a = r1
                return
        }
    }

    /* JADX INFO: renamed from: z3.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f86762b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.BinderC7046i f86763a;

        static {
                int r0 = p509z3.C7048k.f86764a
                p509z3.C7047j.c.f86762b = r0
                return
        }

        public c(byte[] r9) {
                r8 = this;
                r8.<init>()
                Uf.E$b r0 = Uf.E.f22670b
                Uf.E$a r0 = new Uf.E$a
                r0.<init>()
                int r1 = r9.length
                int r2 = p509z3.C7047j.c.f86762b
                int r1 = C3.d0.g(r1, r2)
                r3 = 0
            L12:
                if (r3 >= r1) goto L31
                android.os.Bundle r4 = new android.os.Bundle
                r4.<init>()
                int r5 = r3 * r2
                int r6 = r5 + r2
                int r7 = r9.length
                int r6 = java.lang.Math.min(r6, r7)
                java.lang.String r7 = "bytes"
                byte[] r5 = java.util.Arrays.copyOfRange(r9, r5, r6)
                r4.putByteArray(r7, r5)
                r0.c(r4)
                int r3 = r3 + 1
                goto L12
            L31:
                z3.i r9 = new z3.i
                Uf.l0 r0 = r0.g()
                r9.<init>(r0)
                r8.f86763a = r9
                return
        }

        public static byte[] a(android.os.Bundle r8) {
                java.lang.String r0 = p509z3.C7047j.f86755g
                android.os.IBinder r8 = r8.getBinder(r0)
                if (r8 != 0) goto L9
                goto L5a
            L9:
                Uf.E r8 = p509z3.BinderC7046i.a(r8)     // Catch: java.lang.RuntimeException -> L54
                boolean r0 = r8.isEmpty()
                if (r0 == 0) goto L16
                byte[] r8 = C3.d0.f1725f
                return r8
            L16:
                java.lang.Object r0 = Re.M.d(r8)
                android.os.Bundle r0 = (android.os.Bundle) r0
                java.lang.String r1 = "bytes"
                byte[] r0 = r0.getByteArray(r1)
                if (r0 != 0) goto L25
                goto L5a
            L25:
                int r2 = r8.size()
                int r2 = r2 + (-1)
                int r3 = p509z3.C7047j.c.f86762b
                int r4 = r2 * r3
                int r5 = r0.length
                int r5 = r5 + r4
                byte[] r5 = new byte[r5]
                int r6 = r0.length
                r7 = 0
                java.lang.System.arraycopy(r0, r7, r5, r4, r6)
                r0 = r7
            L39:
                if (r0 >= r2) goto L53
                java.lang.Object r4 = r8.get(r0)
                android.os.Bundle r4 = (android.os.Bundle) r4
                byte[] r4 = r4.getByteArray(r1)
                if (r4 == 0) goto L5a
                int r6 = r4.length
                if (r6 == r3) goto L4b
                goto L5a
            L4b:
                int r6 = r0 * r3
                java.lang.System.arraycopy(r4, r7, r5, r6, r3)
                int r0 = r0 + 1
                goto L39
            L53:
                return r5
            L54:
                r8 = move-exception
                java.lang.String r0 = "Failed to read byte array from bundle list retriever"
                C3.C1005x.h(r0, r8)
            L5a:
                r8 = 0
                return r8
        }
    }

    static {
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7047j.f86753e = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7047j.f86754f = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7047j.f86755g = r0
            return
    }

    public C7047j(byte[] r1) {
            r0 = this;
            r0.<init>()
            r0.f86756a = r1
            z3.j$a r1 = new z3.j$a
            r1.<init>(r0)
            r0.f86757b = r1
            return
    }
}
