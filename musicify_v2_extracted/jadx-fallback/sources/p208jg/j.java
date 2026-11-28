package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j implements p040bg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p208jg.h f61222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p208jg.h f61223b;

    public j(byte[] r2) throws java.security.InvalidKeyException {
            r1 = this;
            r1.<init>()
            r0 = 1
            jg.h r0 = r1.d(r0, r2)
            r1.f61222a = r0
            r0 = 0
            jg.h r2 = r1.d(r0, r2)
            r1.f61223b = r2
            return
    }

    public static byte[] c(java.nio.ByteBuffer r5, byte[] r6) {
            int r0 = r6.length
            int r0 = r0 % 16
            if (r0 != 0) goto L7
            int r0 = r6.length
            goto Le
        L7:
            int r0 = r6.length
            int r0 = r0 + 16
            int r1 = r6.length
            int r1 = r1 % 16
            int r0 = r0 - r1
        Le:
            int r1 = r5.remaining()
            int r2 = r1 % 16
            if (r2 != 0) goto L18
            r3 = r1
            goto L1b
        L18:
            int r3 = r1 + 16
            int r3 = r3 - r2
        L1b:
            int r3 = r3 + r0
            int r2 = r3 + 16
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r2)
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r2 = r2.order(r4)
            r2.put(r6)
            r2.position(r0)
            r2.put(r5)
            r2.position(r3)
            int r5 = r6.length
            long r5 = (long) r5
            r2.putLong(r5)
            long r5 = (long) r1
            r2.putLong(r5)
            byte[] r5 = r2.array()
            return r5
    }

    @Override // p040bg.a
    public final byte[] a(byte[] r6, byte[] r7) throws java.security.GeneralSecurityException {
            r5 = this;
            int r0 = r6.length
            jg.h r1 = r5.f61222a
            int r2 = r1.g()
            r3 = 2147483631(0x7fffffef, float:NaN)
            int r3 = r3 - r2
            if (r0 > r3) goto L76
            int r0 = r6.length
            int r2 = r1.g()
            int r2 = r2 + r0
            int r2 = r2 + 16
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r2)
            int r2 = r0.remaining()
            int r3 = r6.length
            int r4 = r1.g()
            int r4 = r4 + r3
            int r4 = r4 + 16
            if (r2 < r4) goto L6e
            int r2 = r0.position()
            r1.f(r0, r6)
            r0.position(r2)
            int r6 = r1.g()
            byte[] r6 = new byte[r6]
            r0.get(r6)
            int r1 = r0.limit()
            int r1 = r1 + (-16)
            r0.limit(r1)
            r1 = 0
            if (r7 != 0) goto L48
            byte[] r7 = new byte[r1]
        L48:
            jg.h r5 = r5.f61223b
            java.nio.ByteBuffer r5 = r5.c(r1, r6)
            r6 = 32
            byte[] r6 = new byte[r6]
            r5.get(r6)
            byte[] r5 = c(r0, r7)
            byte[] r5 = com.google.android.gms.internal.measurement.C4625j2.d(r6, r5)
            int r6 = r0.limit()
            int r6 = r6 + 16
            r0.limit(r6)
            r0.put(r5)
            byte[] r5 = r0.array()
            return r5
        L6e:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Given ByteBuffer output is too small"
            r5.<init>(r6)
            throw r5
        L76:
            java.security.GeneralSecurityException r5 = new java.security.GeneralSecurityException
            java.lang.String r6 = "plaintext too long"
            r5.<init>(r6)
            throw r5
    }

    @Override // p040bg.a
    public final byte[] b(byte[] r6, byte[] r7) throws java.security.GeneralSecurityException {
            r5 = this;
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.wrap(r6)
            int r0 = r6.remaining()
            jg.h r1 = r5.f61222a
            int r2 = r1.g()
            r3 = 16
            int r2 = r2 + r3
            if (r0 < r2) goto L73
            int r0 = r6.position()
            byte[] r2 = new byte[r3]
            int r4 = r6.limit()
            int r4 = r4 - r3
            r6.position(r4)
            r6.get(r2)
            r6.position(r0)
            int r4 = r6.limit()
            int r4 = r4 - r3
            r6.limit(r4)
            int r3 = r1.g()
            byte[] r3 = new byte[r3]
            r6.get(r3)
            r4 = 0
            if (r7 != 0) goto L3d
            byte[] r7 = new byte[r4]
        L3d:
            jg.h r5 = r5.f61223b     // Catch: java.security.GeneralSecurityException -> L68
            java.nio.ByteBuffer r5 = r5.c(r4, r3)     // Catch: java.security.GeneralSecurityException -> L68
            r3 = 32
            byte[] r3 = new byte[r3]     // Catch: java.security.GeneralSecurityException -> L68
            r5.get(r3)     // Catch: java.security.GeneralSecurityException -> L68
            byte[] r5 = c(r6, r7)     // Catch: java.security.GeneralSecurityException -> L68
            byte[] r5 = com.google.android.gms.internal.measurement.C4625j2.d(r3, r5)     // Catch: java.security.GeneralSecurityException -> L68
            boolean r5 = p208jg.f.b(r5, r2)     // Catch: java.security.GeneralSecurityException -> L68
            if (r5 == 0) goto L60
            r6.position(r0)
            byte[] r5 = r1.e(r6)
            return r5
        L60:
            java.security.GeneralSecurityException r5 = new java.security.GeneralSecurityException     // Catch: java.security.GeneralSecurityException -> L68
            java.lang.String r6 = "invalid MAC"
            r5.<init>(r6)     // Catch: java.security.GeneralSecurityException -> L68
            throw r5     // Catch: java.security.GeneralSecurityException -> L68
        L68:
            r5 = move-exception
            javax.crypto.AEADBadTagException r6 = new javax.crypto.AEADBadTagException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L73:
            java.security.GeneralSecurityException r5 = new java.security.GeneralSecurityException
            java.lang.String r6 = "ciphertext too short"
            r5.<init>(r6)
            throw r5
    }

    public abstract p208jg.h d(int r1, byte[] r2) throws java.security.InvalidKeyException;
}
