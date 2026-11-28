package Vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Vf.a.b f24227a = null;

    /* JADX INFO: renamed from: Vf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0252a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f24228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final char[] f24229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f24230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f24231d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f24232e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f24233f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f24234g;

        public C0252a(java.lang.String r8, char[] r9) {
                r7 = this;
                r7.<init>()
                r8.getClass()
                r7.f24228a = r8
                r9.getClass()
                r7.f24229b = r9
                int r8 = r9.length     // Catch: java.lang.ArithmeticException -> Lb0
                java.math.RoundingMode r0 = java.math.RoundingMode.UNNECESSARY     // Catch: java.lang.ArithmeticException -> Lb0
                int r8 = Wf.b.c(r8)     // Catch: java.lang.ArithmeticException -> Lb0
                r7.f24231d = r8     // Catch: java.lang.ArithmeticException -> Lb0
                int r0 = java.lang.Integer.lowestOneBit(r8)
                r1 = 8
                int r0 = java.lang.Math.min(r1, r0)
                int r1 = r1 / r0
                r7.f24232e = r1     // Catch: java.lang.ArithmeticException -> L92
                int r8 = r8 / r0
                r7.f24233f = r8     // Catch: java.lang.ArithmeticException -> L92
                int r8 = r9.length
                r0 = 1
                int r8 = r8 - r0
                r7.f24230c = r8
                r8 = 128(0x80, float:1.8E-43)
                byte[] r1 = new byte[r8]
                r2 = -1
                java.util.Arrays.fill(r1, r2)
                r3 = 0
                r4 = r3
            L35:
                int r5 = r9.length
                if (r4 >= r5) goto L78
                char r5 = r9[r4]
                if (r5 >= r8) goto L3e
                r6 = r0
                goto L3f
            L3e:
                r6 = r3
            L3f:
                if (r6 == 0) goto L64
                r6 = r1[r5]
                if (r6 != r2) goto L47
                r6 = r0
                goto L48
            L47:
                r6 = r3
            L48:
                if (r6 == 0) goto L50
                byte r6 = (byte) r4
                r1[r5] = r6
                int r4 = r4 + 1
                goto L35
            L50:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                java.lang.Character r8 = java.lang.Character.valueOf(r5)
                java.lang.Object[] r8 = new java.lang.Object[]{r8}
                java.lang.String r9 = "Duplicate character: %s"
                java.lang.String r8 = Bd.c.k(r9, r8)
                r7.<init>(r8)
                throw r7
            L64:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                java.lang.Character r8 = java.lang.Character.valueOf(r5)
                java.lang.Object[] r8 = new java.lang.Object[]{r8}
                java.lang.String r9 = "Non-ASCII character: %s"
                java.lang.String r8 = Bd.c.k(r9, r8)
                r7.<init>(r8)
                throw r7
            L78:
                r7.f24234g = r1
                int r8 = r7.f24232e
                boolean[] r8 = new boolean[r8]
            L7e:
                int r9 = r7.f24233f
                if (r3 >= r9) goto L91
                int r9 = r3 * 8
                int r1 = r7.f24231d
                java.math.RoundingMode r2 = java.math.RoundingMode.CEILING
                int r9 = Wf.b.b(r9, r1)
                r8[r9] = r0
                int r3 = r3 + 1
                goto L7e
            L91:
                return
            L92:
                r7 = move-exception
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                java.lang.String r0 = new java.lang.String
                r0.<init>(r9)
                int r9 = r0.length()
                java.lang.String r1 = "Illegal alphabet "
                if (r9 == 0) goto La7
                java.lang.String r9 = r1.concat(r0)
                goto Lac
            La7:
                java.lang.String r9 = new java.lang.String
                r9.<init>(r1)
            Lac:
                r8.<init>(r9, r7)
                throw r8
            Lb0:
                r7 = move-exception
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                int r9 = r9.length
                r0 = 35
                java.lang.String r1 = "Illegal alphabet length "
                java.lang.String r9 = J3.C1358q.b(r0, r9, r1)
                r8.<init>(r9, r7)
                throw r8
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof Vf.a.C0252a
                if (r0 == 0) goto Lf
                Vf.a$a r2 = (Vf.a.C0252a) r2
                char[] r1 = r1.f24229b
                char[] r2 = r2.f24229b
                boolean r1 = java.util.Arrays.equals(r1, r2)
                return r1
            Lf:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                char[] r0 = r0.f24229b
                int r0 = java.util.Arrays.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.f24228a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Vf.a.d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final char[] f24235e;

        public b(Vf.a.C0252a r5) {
                r4 = this;
                r0 = 0
                r4.<init>(r5, r0)
                r0 = 512(0x200, float:7.17E-43)
                char[] r0 = new char[r0]
                r4.f24235e = r0
                char[] r5 = r5.f24229b
                int r0 = r5.length
                r1 = 16
                r2 = 0
                if (r0 != r1) goto L14
                r0 = 1
                goto L15
            L14:
                r0 = r2
            L15:
                F3.m.n(r0)
            L18:
                r0 = 256(0x100, float:3.59E-43)
                if (r2 >= r0) goto L2f
                char[] r0 = r4.f24235e
                int r1 = r2 >>> 4
                char r1 = r5[r1]
                r0[r2] = r1
                r1 = r2 | 256(0x100, float:3.59E-43)
                r3 = r2 & 15
                char r3 = r5[r3]
                r0[r1] = r3
                int r2 = r2 + 1
                goto L18
            L2f:
                return
        }

        @Override // Vf.a.d, Vf.a
        public final void a(java.lang.StringBuilder r5, byte[] r6, int r7) throws java.io.IOException {
                r4 = this;
                int r0 = r6.length
                r1 = 0
                F3.m.w(r1, r7, r0)
            L5:
                if (r1 >= r7) goto L1c
                r0 = r6[r1]
                r0 = r0 & 255(0xff, float:3.57E-43)
                char[] r2 = r4.f24235e
                char r3 = r2[r0]
                r5.append(r3)
                r0 = r0 | 256(0x100, float:3.59E-43)
                char r0 = r2[r0]
                r5.append(r0)
                int r1 = r1 + 1
                goto L5
            L1c:
                return
        }

        @Override // Vf.a.d
        public final Vf.a c(Vf.a.C0252a r1, java.lang.Character r2) {
                r0 = this;
                Vf.a$b r0 = new Vf.a$b
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Vf.a.d {
        public c(Vf.a.C0252a r1, java.lang.Character r2) {
                r0 = this;
                r0.<init>(r1, r2)
                char[] r0 = r1.f24229b
                int r0 = r0.length
                r1 = 64
                if (r0 != r1) goto Lc
                r0 = 1
                goto Ld
            Lc:
                r0 = 0
            Ld:
                F3.m.n(r0)
                return
        }

        public c(java.lang.String r3, java.lang.String r4) {
                r2 = this;
                r0 = 61
                java.lang.Character r0 = java.lang.Character.valueOf(r0)
                Vf.a$a r1 = new Vf.a$a
                char[] r4 = r4.toCharArray()
                r1.<init>(r3, r4)
                r2.<init>(r1, r0)
                return
        }

        @Override // Vf.a.d, Vf.a
        public final void a(java.lang.StringBuilder r7, byte[] r8, int r9) throws java.io.IOException {
                r6 = this;
                int r0 = r8.length
                r1 = 0
                F3.m.w(r1, r9, r0)
                r0 = r9
            L6:
                r2 = 3
                if (r0 < r2) goto L4a
                int r2 = r1 + 1
                r3 = r8[r1]
                r3 = r3 & 255(0xff, float:3.57E-43)
                int r3 = r3 << 16
                int r4 = r1 + 2
                r2 = r8[r2]
                r2 = r2 & 255(0xff, float:3.57E-43)
                int r2 = r2 << 8
                r2 = r2 | r3
                int r1 = r1 + 3
                r3 = r8[r4]
                r3 = r3 & 255(0xff, float:3.57E-43)
                r2 = r2 | r3
                int r3 = r2 >>> 18
                Vf.a$a r4 = r6.f24236b
                char[] r5 = r4.f24229b
                char r3 = r5[r3]
                r7.append(r3)
                int r3 = r2 >>> 12
                r3 = r3 & 63
                char[] r4 = r4.f24229b
                char r3 = r4[r3]
                r7.append(r3)
                int r3 = r2 >>> 6
                r3 = r3 & 63
                char r3 = r4[r3]
                r7.append(r3)
                r2 = r2 & 63
                char r2 = r4[r2]
                r7.append(r2)
                int r0 = r0 + (-3)
                goto L6
            L4a:
                if (r1 >= r9) goto L50
                int r9 = r9 - r1
                r6.b(r7, r8, r1, r9)
            L50:
                return
        }

        @Override // Vf.a.d
        public final Vf.a c(Vf.a.C0252a r1, java.lang.Character r2) {
                r0 = this;
                Vf.a$c r0 = new Vf.a$c
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends Vf.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Vf.a.C0252a f24236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.Character f24237c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public transient Vf.a f24238d;

        public d(Vf.a.C0252a r3, java.lang.Character r4) {
                r2 = this;
                r2.<init>()
                r2.f24236b = r3
                if (r4 == 0) goto L17
                char r0 = r4.charValue()
                byte[] r3 = r3.f24234g
                int r1 = r3.length
                if (r0 >= r1) goto L17
                r3 = r3[r0]
                r0 = -1
                if (r3 == r0) goto L17
                r3 = 0
                goto L18
            L17:
                r3 = 1
            L18:
                java.lang.String r0 = "Padding character %s was already in alphabet"
                F3.m.q(r3, r0, r4)
                r2.f24237c = r4
                return
        }

        public d(java.lang.String r3, java.lang.String r4) {
                r2 = this;
                r0 = 61
                java.lang.Character r0 = java.lang.Character.valueOf(r0)
                Vf.a$a r1 = new Vf.a$a
                char[] r4 = r4.toCharArray()
                r1.<init>(r3, r4)
                r2.<init>(r1, r0)
                return
        }

        @Override // Vf.a
        public void a(java.lang.StringBuilder r5, byte[] r6, int r7) throws java.io.IOException {
                r4 = this;
                int r0 = r6.length
                r1 = 0
                F3.m.w(r1, r7, r0)
            L5:
                if (r1 >= r7) goto L18
                Vf.a$a r0 = r4.f24236b
                int r2 = r0.f24233f
                int r3 = r7 - r1
                int r2 = java.lang.Math.min(r2, r3)
                r4.b(r5, r6, r1, r2)
                int r0 = r0.f24233f
                int r1 = r1 + r0
                goto L5
            L18:
                return
        }

        public final void b(java.lang.StringBuilder r9, byte[] r10, int r11, int r12) throws java.io.IOException {
                r8 = this;
                int r0 = r11 + r12
                int r1 = r10.length
                F3.m.w(r11, r0, r1)
                Vf.a$a r0 = r8.f24236b
                int r1 = r0.f24233f
                r2 = 0
                if (r12 > r1) goto Lf
                r1 = 1
                goto L10
            Lf:
                r1 = r2
            L10:
                F3.m.n(r1)
                r3 = 0
                r1 = r2
            L16:
                r5 = 8
                if (r1 >= r12) goto L26
                int r6 = r11 + r1
                r6 = r10[r6]
                r6 = r6 & 255(0xff, float:3.57E-43)
                long r6 = (long) r6
                long r3 = r3 | r6
                long r3 = r3 << r5
                int r1 = r1 + 1
                goto L16
            L26:
                int r10 = r12 + 1
                int r10 = r10 * r5
                int r11 = r0.f24231d
                int r10 = r10 - r11
            L2c:
                int r1 = r12 * 8
                if (r2 >= r1) goto L41
                int r1 = r10 - r2
                long r6 = r3 >>> r1
                int r1 = (int) r6
                int r6 = r0.f24230c
                r1 = r1 & r6
                char[] r6 = r0.f24229b
                char r1 = r6[r1]
                r9.append(r1)
                int r2 = r2 + r11
                goto L2c
            L41:
                java.lang.Character r8 = r8.f24237c
                if (r8 == 0) goto L53
            L45:
                int r10 = r0.f24233f
                int r10 = r10 * r5
                if (r2 >= r10) goto L53
                char r10 = r8.charValue()
                r9.append(r10)
                int r2 = r2 + r11
                goto L45
            L53:
                return
        }

        public Vf.a c(Vf.a.C0252a r1, java.lang.Character r2) {
                r0 = this;
                Vf.a$d r0 = new Vf.a$d
                r0.<init>(r1, r2)
                return r0
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = r4 instanceof Vf.a.d
                r1 = 0
                if (r0 == 0) goto L1d
                Vf.a$d r4 = (Vf.a.d) r4
                Vf.a$a r0 = r4.f24236b
                Vf.a$a r2 = r3.f24236b
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L1d
                java.lang.Character r3 = r3.f24237c
                java.lang.Character r4 = r4.f24237c
                boolean r3 = p242la.C5335f0.r(r3, r4)
                if (r3 == 0) goto L1d
                r3 = 1
                return r3
            L1d:
                return r1
        }

        public final int hashCode() {
                r1 = this;
                Vf.a$a r0 = r1.f24236b
                char[] r0 = r0.f24229b
                int r0 = java.util.Arrays.hashCode(r0)
                java.lang.Character r1 = r1.f24237c
                java.lang.Object[] r1 = new java.lang.Object[]{r1}
                int r1 = java.util.Arrays.hashCode(r1)
                r1 = r1 ^ r0
                return r1
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "BaseEncoding."
                r0.<init>(r1)
                Vf.a$a r1 = r3.f24236b
                java.lang.String r2 = r1.f24228a
                r0.append(r2)
                r2 = 8
                int r1 = r1.f24231d
                int r2 = r2 % r1
                if (r2 == 0) goto L2c
                java.lang.Character r3 = r3.f24237c
                if (r3 != 0) goto L1f
                java.lang.String r3 = ".omitPadding()"
                r0.append(r3)
                goto L2c
            L1f:
                java.lang.String r1 = ".withPadChar('"
                r0.append(r1)
                r0.append(r3)
                java.lang.String r3 = "')"
                r0.append(r3)
            L2c:
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    static {
            Vf.a$c r0 = new Vf.a$c
            java.lang.String r1 = "base64()"
            java.lang.String r2 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"
            r0.<init>(r1, r2)
            Vf.a$c r0 = new Vf.a$c
            java.lang.String r1 = "base64Url()"
            java.lang.String r2 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_"
            r0.<init>(r1, r2)
            Vf.a$d r0 = new Vf.a$d
            java.lang.String r1 = "base32()"
            java.lang.String r2 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567"
            r0.<init>(r1, r2)
            Vf.a$d r0 = new Vf.a$d
            java.lang.String r1 = "base32Hex()"
            java.lang.String r2 = "0123456789ABCDEFGHIJKLMNOPQRSTUV"
            r0.<init>(r1, r2)
            Vf.a$b r0 = new Vf.a$b
            Vf.a$a r1 = new Vf.a$a
            java.lang.String r2 = "0123456789ABCDEF"
            char[] r2 = r2.toCharArray()
            java.lang.String r3 = "base16()"
            r1.<init>(r3, r2)
            r0.<init>(r1)
            Vf.a.f24227a = r0
            return
    }

    public abstract void a(java.lang.StringBuilder r1, byte[] r2, int r3) throws java.io.IOException;
}
