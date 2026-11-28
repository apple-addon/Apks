package Za;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f28252a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28253a = null;

        static {
                Za.b$b[] r0 = Za.b.EnumC0319b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Za.b.a.f28253a = r0
                Za.b$b r1 = Za.b.EnumC0319b.AES_128     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = Za.b.a.f28253a     // Catch: java.lang.NoSuchFieldError -> L1d
                Za.b$b r1 = Za.b.EnumC0319b.AES_256     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                return
        }
    }

    /* JADX INFO: renamed from: Za.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0319b extends java.lang.Enum<Za.b.EnumC0319b> {
        private static final /* synthetic */ Za.b.EnumC0319b[] $VALUES = null;
        public static final Za.b.EnumC0319b AES_128 = null;
        public static final Za.b.EnumC0319b AES_256 = null;

        static {
                Za.b$b r0 = new Za.b$b
                java.lang.String r1 = "AES_128"
                r2 = 0
                r0.<init>(r1, r2)
                Za.b.EnumC0319b.AES_128 = r0
                Za.b$b r1 = new Za.b$b
                java.lang.String r2 = "AES_256"
                r3 = 1
                r1.<init>(r2, r3)
                Za.b.EnumC0319b.AES_256 = r1
                Za.b$b[] r0 = new Za.b.EnumC0319b[]{r0, r1}
                Za.b.EnumC0319b.$VALUES = r0
                return
        }

        public EnumC0319b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Za.b.EnumC0319b valueOf(java.lang.String r1) {
                java.lang.Class<Za.b$b> r0 = Za.b.EnumC0319b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Za.b$b r1 = (Za.b.EnumC0319b) r1
                return r1
        }

        public static Za.b.EnumC0319b[] values() {
                Za.b$b[] r0 = Za.b.EnumC0319b.$VALUES
                java.lang.Object r0 = r0.clone()
                Za.b$b[] r0 = (Za.b.EnumC0319b[]) r0
                return r0
        }
    }

    static {
            java.lang.String r0 = "0123456789ABCDEF"
            char[] r0 = r0.toCharArray()
            Za.b.f28252a = r0
            return
    }

    public static byte[] a(java.lang.String r6) {
            int r0 = r6.length()
            int r1 = r0 % 2
            if (r1 != 0) goto L3e
            int r1 = r0 / 2
            byte[] r1 = new byte[r1]
            r2 = 0
        Ld:
            if (r2 >= r0) goto L3d
            char r3 = r6.charAt(r2)
            int r3 = c(r3)
            int r4 = r2 + 1
            char r4 = r6.charAt(r4)
            int r4 = c(r4)
            r5 = -1
            if (r3 == r5) goto L31
            if (r4 == r5) goto L31
            int r5 = r2 / 2
            int r3 = r3 * 16
            int r3 = r3 + r4
            byte r3 = (byte) r3
            r1[r5] = r3
            int r2 = r2 + 2
            goto Ld
        L31:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "contains illegal character for hexBinary: "
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6)
            throw r0
        L3d:
            return r1
        L3e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "hexBinary needs to be even-length: "
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6)
            throw r0
    }

    public static java.lang.String b(java.lang.String r7, java.lang.String r8, Za.b.EnumC0319b r9) throws Za.a {
            byte[] r7 = a(r7)
            int r0 = r7.length
            r1 = 16
            byte[] r0 = java.util.Arrays.copyOfRange(r7, r1, r0)
            r2 = 0
            byte[] r7 = java.util.Arrays.copyOfRange(r7, r2, r1)
            java.lang.String r3 = "AES/CBC/PKCS5Padding"
            javax.crypto.Cipher r3 = javax.crypto.Cipher.getInstance(r3)     // Catch: java.lang.Exception -> L4f
            javax.crypto.spec.SecretKeySpec r4 = new javax.crypto.spec.SecretKeySpec     // Catch: java.lang.Exception -> L4f
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> L4f
            int[] r5 = Za.b.a.f28253a     // Catch: java.lang.Exception -> L4f
            int r9 = r9.ordinal()     // Catch: java.lang.Exception -> L4f
            r9 = r5[r9]     // Catch: java.lang.Exception -> L4f
            r5 = 1
            r6 = 2
            if (r9 == r5) goto L2e
            if (r9 == r6) goto L29
            goto L36
        L29:
            byte[] r2 = a(r8)     // Catch: java.lang.Exception -> L4f
            goto L36
        L2e:
            byte[] r8 = a(r8)     // Catch: java.lang.Exception -> L4f
            byte[] r2 = java.util.Arrays.copyOf(r8, r1)     // Catch: java.lang.Exception -> L4f
        L36:
            java.lang.String r8 = "AES"
            r4.<init>(r2, r8)     // Catch: java.lang.Exception -> L4f
            javax.crypto.spec.IvParameterSpec r8 = new javax.crypto.spec.IvParameterSpec     // Catch: java.lang.Exception -> L4f
            r8.<init>(r7)     // Catch: java.lang.Exception -> L4f
            r3.init(r6, r4, r8)     // Catch: java.lang.Exception -> L4f
            byte[] r7 = r3.doFinal(r0)     // Catch: java.lang.Exception -> L4f
            java.lang.String r8 = new java.lang.String     // Catch: java.lang.Exception -> L4f
            java.lang.String r9 = "UTF-8"
            r8.<init>(r7, r9)     // Catch: java.lang.Exception -> L4f
            return r8
        L4f:
            r7 = move-exception
            Za.a r8 = new Za.a
            java.lang.String r9 = r7.getMessage()
            java.lang.Throwable r7 = r7.getCause()
            r8.<init>(r9, r7)
            throw r8
    }

    public static int c(char r2) {
            r0 = 48
            if (r0 > r2) goto La
            r1 = 57
            if (r2 > r1) goto La
            int r2 = r2 - r0
            return r2
        La:
            r0 = 65
            if (r0 > r2) goto L15
            r0 = 70
            if (r2 > r0) goto L15
            int r2 = r2 + (-55)
            return r2
        L15:
            r0 = 97
            if (r0 > r2) goto L20
            r0 = 102(0x66, float:1.43E-43)
            if (r2 > r0) goto L20
            int r2 = r2 + (-87)
            return r2
        L20:
            r2 = -1
            return r2
    }

    public static java.lang.String d(byte[] r6) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r6.length
            int r1 = r1 * 2
            r0.<init>(r1)
            int r1 = r6.length
            r2 = 0
        La:
            if (r2 >= r1) goto L23
            r3 = r6[r2]
            int r4 = r3 >> 4
            r4 = r4 & 15
            char[] r5 = Za.b.f28252a
            char r4 = r5[r4]
            r0.append(r4)
            r3 = r3 & 15
            char r3 = r5[r3]
            r0.append(r3)
            int r2 = r2 + 1
            goto La
        L23:
            java.lang.String r6 = r0.toString()
            return r6
    }
}
