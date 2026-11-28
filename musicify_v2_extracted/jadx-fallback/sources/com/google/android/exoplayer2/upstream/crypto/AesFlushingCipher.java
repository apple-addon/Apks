package com.google.android.exoplayer2.upstream.crypto;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AesFlushingCipher {
    private final int blockSize;
    private final javax.crypto.Cipher cipher;
    private final byte[] flushedBlock;
    private int pendingXorBytes;
    private final byte[] zerosBlock;

    public AesFlushingCipher(int r7, byte[] r8, long r9, long r11) {
            r6 = this;
            r6.<init>()
            java.lang.String r0 = "AES/CTR/NoPadding"
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)     // Catch: java.lang.Throwable -> L45
            r6.cipher = r0     // Catch: java.lang.Throwable -> L45
            int r1 = r0.getBlockSize()     // Catch: java.lang.Throwable -> L45
            r6.blockSize = r1     // Catch: java.lang.Throwable -> L45
            byte[] r2 = new byte[r1]     // Catch: java.lang.Throwable -> L45
            r6.zerosBlock = r2     // Catch: java.lang.Throwable -> L45
            byte[] r2 = new byte[r1]     // Catch: java.lang.Throwable -> L45
            r6.flushedBlock = r2     // Catch: java.lang.Throwable -> L45
            long r2 = (long) r1     // Catch: java.lang.Throwable -> L45
            long r2 = r11 / r2
            long r4 = (long) r1     // Catch: java.lang.Throwable -> L45
            long r11 = r11 % r4
            int r11 = (int) r11     // Catch: java.lang.Throwable -> L45
            javax.crypto.spec.SecretKeySpec r12 = new javax.crypto.spec.SecretKeySpec     // Catch: java.lang.Throwable -> L45
            java.lang.String r1 = r0.getAlgorithm()     // Catch: java.lang.Throwable -> L45
            java.lang.String r4 = "/"
            java.lang.String[] r1 = com.google.android.exoplayer2.util.Util.splitAtFirst(r1, r4)     // Catch: java.lang.Throwable -> L45
            r4 = 0
            r1 = r1[r4]     // Catch: java.lang.Throwable -> L45
            r12.<init>(r8, r1)     // Catch: java.lang.Throwable -> L45
            javax.crypto.spec.IvParameterSpec r8 = new javax.crypto.spec.IvParameterSpec     // Catch: java.lang.Throwable -> L45
            byte[] r9 = r6.getInitializationVector(r9, r2)     // Catch: java.lang.Throwable -> L45
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L45
            r0.init(r7, r12, r8)     // Catch: java.lang.Throwable -> L45
            if (r11 == 0) goto L44
            byte[] r7 = new byte[r11]     // Catch: java.lang.Throwable -> L45
            r6.updateInPlace(r7, r4, r11)     // Catch: java.lang.Throwable -> L45
        L44:
            return
        L45:
            r6 = move-exception
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            r7.<init>(r6)
            throw r7
    }

    private byte[] getInitializationVector(long r1, long r3) {
            r0 = this;
            r0 = 16
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            java.nio.ByteBuffer r0 = r0.putLong(r1)
            java.nio.ByteBuffer r0 = r0.putLong(r3)
            byte[] r0 = r0.array()
            return r0
    }

    private int nonFlushingUpdate(byte[] r2, int r3, int r4, byte[] r5, int r6) {
            r1 = this;
            javax.crypto.Cipher r1 = r1.cipher     // Catch: javax.crypto.ShortBufferException -> L7
            int r1 = r1.update(r2, r3, r4, r5, r6)     // Catch: javax.crypto.ShortBufferException -> L7
            return r1
        L7:
            r0 = move-exception
            r1 = r0
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r1)
            throw r2
    }

    public void update(byte[] r9, int r10, int r11, byte[] r12, int r13) {
            r8 = this;
        L0:
            int r0 = r8.pendingXorBytes
            if (r0 <= 0) goto L1e
            r1 = r9[r10]
            byte[] r2 = r8.flushedBlock
            int r3 = r8.blockSize
            int r3 = r3 - r0
            r2 = r2[r3]
            r1 = r1 ^ r2
            byte r1 = (byte) r1
            r12[r13] = r1
            int r13 = r13 + 1
            int r10 = r10 + 1
            int r0 = r0 + (-1)
            r8.pendingXorBytes = r0
            int r11 = r11 + (-1)
            if (r11 != 0) goto L0
            goto L5b
        L1e:
            int r9 = r8.nonFlushingUpdate(r9, r10, r11, r12, r13)
            if (r11 != r9) goto L25
            goto L5b
        L25:
            int r11 = r11 - r9
            int r10 = r8.blockSize
            r6 = 0
            r7 = 1
            if (r11 >= r10) goto L2e
            r10 = r7
            goto L2f
        L2e:
            r10 = r6
        L2f:
            com.google.android.exoplayer2.util.Assertions.checkState(r10)
            int r13 = r13 + r9
            int r9 = r8.blockSize
            int r3 = r9 - r11
            r8.pendingXorBytes = r3
            byte[] r1 = r8.zerosBlock
            byte[] r4 = r8.flushedBlock
            r5 = 0
            r2 = 0
            r0 = r8
            int r8 = r0.nonFlushingUpdate(r1, r2, r3, r4, r5)
            int r9 = r0.blockSize
            if (r8 != r9) goto L49
            goto L4a
        L49:
            r7 = r6
        L4a:
            com.google.android.exoplayer2.util.Assertions.checkState(r7)
        L4d:
            if (r6 >= r11) goto L5b
            int r8 = r13 + 1
            byte[] r9 = r0.flushedBlock
            r9 = r9[r6]
            r12[r13] = r9
            int r6 = r6 + 1
            r13 = r8
            goto L4d
        L5b:
            return
    }

    public void updateInPlace(byte[] r7, int r8, int r9) {
            r6 = this;
            r4 = r7
            r5 = r8
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.update(r1, r2, r3, r4, r5)
            return
    }
}
