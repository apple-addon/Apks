package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V3.b f16591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f16593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public R3.H.a f16594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public R3.H.a f16595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public R3.H.a f16596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f16597g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f16598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f16599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public V3.a f16600c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public R3.H.a f16601d;

        public a(long r3, int r5) {
                r2 = this;
                r2.<init>()
                V3.a r0 = r2.f16600c
                if (r0 != 0) goto L9
                r0 = 1
                goto La
            L9:
                r0 = 0
            La:
                F3.m.y(r0)
                r2.f16598a = r3
                long r0 = (long) r5
                long r3 = r3 + r0
                r2.f16599b = r3
                return
        }
    }

    public H(V3.b r4) {
            r3 = this;
            r3.<init>()
            r3.f16591a = r4
            int r4 = r4.getIndividualAllocationLength()
            r3.f16592b = r4
            C3.K r0 = new C3.K
            r1 = 32
            r0.<init>(r1)
            r3.f16593c = r0
            R3.H$a r0 = new R3.H$a
            r1 = 0
            r0.<init>(r1, r4)
            r3.f16594d = r0
            r3.f16595e = r0
            r3.f16596f = r0
            return
    }

    public static R3.H.a c(R3.H.a r5, long r6, java.nio.ByteBuffer r8, int r9) {
        L0:
            long r0 = r5.f16599b
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 < 0) goto L9
            R3.H$a r5 = r5.f16601d
            goto L0
        L9:
            if (r9 <= 0) goto L2e
            long r0 = r5.f16599b
            long r0 = r0 - r6
            int r0 = (int) r0
            int r0 = java.lang.Math.min(r9, r0)
            V3.a r1 = r5.f16600c
            byte[] r2 = r1.f23370a
            long r3 = r5.f16598a
            long r3 = r6 - r3
            int r3 = (int) r3
            int r1 = r1.f23371b
            int r3 = r3 + r1
            r8.put(r2, r3, r0)
            int r9 = r9 - r0
            long r0 = (long) r0
            long r6 = r6 + r0
            long r0 = r5.f16599b
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L9
            R3.H$a r5 = r5.f16601d
            goto L9
        L2e:
            return r5
    }

    public static R3.H.a d(R3.H.a r6, long r7, byte[] r9, int r10) {
        L0:
            long r0 = r6.f16599b
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 < 0) goto L9
            R3.H$a r6 = r6.f16601d
            goto L0
        L9:
            r0 = r10
        La:
            if (r0 <= 0) goto L31
            long r1 = r6.f16599b
            long r1 = r1 - r7
            int r1 = (int) r1
            int r1 = java.lang.Math.min(r0, r1)
            V3.a r2 = r6.f16600c
            byte[] r3 = r2.f23370a
            long r4 = r6.f16598a
            long r4 = r7 - r4
            int r4 = (int) r4
            int r2 = r2.f23371b
            int r4 = r4 + r2
            int r2 = r10 - r0
            java.lang.System.arraycopy(r3, r4, r9, r2, r1)
            int r0 = r0 - r1
            long r1 = (long) r1
            long r7 = r7 + r1
            long r1 = r6.f16599b
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto La
            R3.H$a r6 = r6.f16601d
            goto La
        L31:
            return r6
    }

    public static R3.H.a e(R3.H.a r12, H3.f r13, R3.I.a r14, C3.K r15) {
            r0 = 1
            r1 = 1073741824(0x40000000, float:2.0)
            boolean r1 = r13.e(r1)
            if (r1 == 0) goto Lda
            long r1 = r14.f16636b
            r15.K(r0)
            byte[] r3 = r15.f1638a
            R3.H$a r12 = d(r12, r1, r3, r0)
            r3 = 1
            long r1 = r1 + r3
            byte[] r3 = r15.f1638a
            r4 = 0
            r3 = r3[r4]
            r5 = r3 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L22
            r5 = r0
            goto L23
        L22:
            r5 = r4
        L23:
            r3 = r3 & 127(0x7f, float:1.78E-43)
            H3.c r6 = r13.f6067c
            byte[] r7 = r6.f6054a
            if (r7 != 0) goto L32
            r7 = 16
            byte[] r7 = new byte[r7]
            r6.f6054a = r7
            goto L35
        L32:
            java.util.Arrays.fill(r7, r4)
        L35:
            byte[] r7 = r6.f6054a
            R3.H$a r12 = d(r12, r1, r7, r3)
            long r7 = (long) r3
            long r1 = r1 + r7
            if (r5 == 0) goto L51
            r3 = 2
            r15.K(r3)
            byte[] r7 = r15.f1638a
            R3.H$a r12 = d(r12, r1, r7, r3)
            r7 = 2
            long r1 = r1 + r7
            int r3 = r15.H()
            goto L52
        L51:
            r3 = r0
        L52:
            int[] r7 = r6.f6057d
            if (r7 == 0) goto L59
            int r8 = r7.length
            if (r8 >= r3) goto L5b
        L59:
            int[] r7 = new int[r3]
        L5b:
            int[] r8 = r6.f6058e
            if (r8 == 0) goto L62
            int r9 = r8.length
            if (r9 >= r3) goto L64
        L62:
            int[] r8 = new int[r3]
        L64:
            if (r5 == 0) goto L86
            int r5 = r3 * 6
            r15.K(r5)
            byte[] r9 = r15.f1638a
            R3.H$a r12 = d(r12, r1, r9, r5)
            long r9 = (long) r5
            long r1 = r1 + r9
            r15.N(r4)
        L76:
            if (r4 >= r3) goto L92
            int r5 = r15.H()
            r7[r4] = r5
            int r5 = r15.E()
            r8[r4] = r5
            int r4 = r4 + r0
            goto L76
        L86:
            r7[r4] = r4
            int r0 = r14.f16635a
            long r9 = r14.f16636b
            long r9 = r1 - r9
            int r5 = (int) r9
            int r0 = r0 - r5
            r8[r4] = r0
        L92:
            Z3.M$a r0 = r14.f16637c
            int r4 = C3.d0.f1720a
            byte[] r4 = r0.f27996b
            byte[] r5 = r6.f6054a
            r6.f6059f = r3
            r6.f6057d = r7
            r6.f6058e = r8
            r6.f6055b = r4
            r6.f6054a = r5
            int r9 = r0.f27995a
            r6.f6056c = r9
            int r10 = r0.f27997c
            r6.f6060g = r10
            int r0 = r0.f27998d
            r6.f6061h = r0
            android.media.MediaCodec$CryptoInfo r11 = r6.f6062i
            r11.numSubSamples = r3
            r11.numBytesOfClearData = r7
            r11.numBytesOfEncryptedData = r8
            r11.key = r4
            r11.iv = r5
            r11.mode = r9
            H3.c$a r3 = r6.f6063j
            r3.getClass()
            android.media.MediaCodec$CryptoInfo$Pattern r4 = r3.f6065b
            r4.set(r10, r0)
            android.media.MediaCodec$CryptoInfo r0 = r3.f6064a
            r0.setPattern(r4)
            long r3 = r14.f16636b
            long r1 = r1 - r3
            int r0 = (int) r1
            long r1 = (long) r0
            long r3 = r3 + r1
            r14.f16636b = r3
            int r1 = r14.f16635a
            int r1 = r1 - r0
            r14.f16635a = r1
        Lda:
            r0 = 268435456(0x10000000, float:2.524355E-29)
            boolean r0 = r13.e(r0)
            if (r0 == 0) goto L136
            r0 = 4
            r15.K(r0)
            long r1 = r14.f16636b
            byte[] r3 = r15.f1638a
            R3.H$a r12 = d(r12, r1, r3, r0)
            int r15 = r15.E()
            long r1 = r14.f16636b
            r3 = 4
            long r1 = r1 + r3
            r14.f16636b = r1
            int r1 = r14.f16635a
            int r1 = r1 - r0
            r14.f16635a = r1
            r13.o(r15)
            long r0 = r14.f16636b
            java.nio.ByteBuffer r2 = r13.f6068d
            R3.H$a r12 = c(r12, r0, r2, r15)
            long r0 = r14.f16636b
            long r2 = (long) r15
            long r0 = r0 + r2
            r14.f16636b = r0
            int r0 = r14.f16635a
            int r0 = r0 - r15
            r14.f16635a = r0
            java.nio.ByteBuffer r15 = r13.f6071g
            if (r15 == 0) goto L125
            int r15 = r15.capacity()
            if (r15 >= r0) goto L11f
            goto L125
        L11f:
            java.nio.ByteBuffer r15 = r13.f6071g
            r15.clear()
            goto L12b
        L125:
            java.nio.ByteBuffer r15 = java.nio.ByteBuffer.allocate(r0)
            r13.f6071g = r15
        L12b:
            long r0 = r14.f16636b
            java.nio.ByteBuffer r13 = r13.f6071g
            int r14 = r14.f16635a
            R3.H$a r12 = c(r12, r0, r13, r14)
            return r12
        L136:
            int r15 = r14.f16635a
            r13.o(r15)
            long r0 = r14.f16636b
            java.nio.ByteBuffer r13 = r13.f6068d
            int r14 = r14.f16635a
            R3.H$a r12 = c(r12, r0, r13, r14)
            return r12
    }

    public final void a(long r4) {
            r3 = this;
            r0 = -1
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L7
            goto L2e
        L7:
            R3.H$a r0 = r3.f16594d
            long r1 = r0.f16599b
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 < 0) goto L22
            V3.b r1 = r3.f16591a
            V3.a r0 = r0.f16600c
            r1.a(r0)
            R3.H$a r0 = r3.f16594d
            r1 = 0
            r0.f16600c = r1
            R3.H$a r2 = r0.f16601d
            r0.f16601d = r1
            r3.f16594d = r2
            goto L7
        L22:
            R3.H$a r4 = r3.f16595e
            long r4 = r4.f16598a
            long r1 = r0.f16598a
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 >= 0) goto L2e
            r3.f16595e = r0
        L2e:
            return
    }

    public final int b(int r7) {
            r6 = this;
            R3.H$a r0 = r6.f16596f
            V3.a r1 = r0.f16600c
            if (r1 != 0) goto L1b
            V3.b r1 = r6.f16591a
            V3.a r1 = r1.allocate()
            R3.H$a r2 = new R3.H$a
            R3.H$a r3 = r6.f16596f
            long r3 = r3.f16599b
            int r5 = r6.f16592b
            r2.<init>(r3, r5)
            r0.f16600c = r1
            r0.f16601d = r2
        L1b:
            R3.H$a r0 = r6.f16596f
            long r0 = r0.f16599b
            long r2 = r6.f16597g
            long r0 = r0 - r2
            int r6 = (int) r0
            int r6 = java.lang.Math.min(r7, r6)
            return r6
    }
}
