package Vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends java.io.OutputStream {
        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "ByteStreams.nullOutputStream()"
                return r0
        }

        @Override // java.io.OutputStream
        public final void write(int r1) {
                r0 = this;
                return
        }

        @Override // java.io.OutputStream
        public final void write(byte[] r1) {
                r0 = this;
                r1.getClass()
                return
        }

        @Override // java.io.OutputStream
        public final void write(byte[] r1, int r2, int r3) {
                r0 = this;
                r1.getClass()
                int r3 = r3 + r2
                int r0 = r1.length
                F3.m.w(r2, r3, r0)
                return
        }
    }

    static {
            Vf.b$a r0 = new Vf.b$a
            r0.<init>()
            return
    }

    public static byte[] a(java.util.ArrayDeque r6, int r7) {
            boolean r0 = r6.isEmpty()
            r1 = 0
            if (r0 == 0) goto La
            byte[] r6 = new byte[r1]
            return r6
        La:
            java.lang.Object r0 = r6.remove()
            byte[] r0 = (byte[]) r0
            int r2 = r0.length
            if (r2 != r7) goto L14
            return r0
        L14:
            int r2 = r0.length
            int r2 = r7 - r2
            byte[] r0 = java.util.Arrays.copyOf(r0, r7)
        L1b:
            if (r2 <= 0) goto L2f
            java.lang.Object r3 = r6.remove()
            byte[] r3 = (byte[]) r3
            int r4 = r3.length
            int r4 = java.lang.Math.min(r2, r4)
            int r5 = r7 - r2
            java.lang.System.arraycopy(r3, r1, r0, r5, r4)
            int r2 = r2 - r4
            goto L1b
        L2f:
            return r0
    }

    public static byte[] b(java.io.InputStream r10) throws java.io.IOException {
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r1 = 20
            r0.<init>(r1)
            r1 = 0
            int r2 = java.lang.Integer.highestOneBit(r1)
            r3 = 2
            int r2 = r2 * r3
            r4 = 128(0x80, float:1.8E-43)
            int r2 = java.lang.Math.max(r4, r2)
            r4 = 8192(0x2000, float:1.148E-41)
            int r2 = java.lang.Math.min(r4, r2)
            r4 = r1
        L1b:
            r5 = -1
            r6 = 2147483639(0x7ffffff7, float:NaN)
            if (r4 >= r6) goto L4d
            int r6 = r6 - r4
            int r6 = java.lang.Math.min(r2, r6)
            byte[] r7 = new byte[r6]
            r0.add(r7)
            r8 = r1
        L2c:
            if (r8 >= r6) goto L3e
            int r9 = r6 - r8
            int r9 = r10.read(r7, r8, r9)
            if (r9 != r5) goto L3b
            byte[] r10 = a(r0, r4)
            return r10
        L3b:
            int r8 = r8 + r9
            int r4 = r4 + r9
            goto L2c
        L3e:
            r5 = 4096(0x1000, float:5.74E-42)
            if (r2 >= r5) goto L44
            r5 = 4
            goto L45
        L44:
            r5 = r3
        L45:
            long r6 = (long) r2
            long r8 = (long) r5
            long r6 = r6 * r8
            int r2 = Yf.b.m1(r6)
            goto L1b
        L4d:
            int r10 = r10.read()
            if (r10 != r5) goto L58
            byte[] r10 = a(r0, r6)
            return r10
        L58:
            java.lang.OutOfMemoryError r10 = new java.lang.OutOfMemoryError
            java.lang.String r0 = "input is too large to fit in a byte array"
            r10.<init>(r0)
            throw r10
    }
}
