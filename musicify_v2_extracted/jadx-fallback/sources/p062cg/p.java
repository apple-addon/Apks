package p062cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements p040bg.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f37296c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p187ig.A f37297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p040bg.a f37298b;

    static {
            r0 = 0
            byte[] r0 = new byte[r0]
            p062cg.p.f37296c = r0
            return
    }

    public p(p187ig.A r1, p040bg.a r2) {
            r0 = this;
            r0.<init>()
            r0.f37297a = r1
            r0.f37298b = r2
            return
    }

    @Override // p040bg.a
    public final byte[] a(byte[] r7, byte[] r8) throws java.security.GeneralSecurityException {
            r6 = this;
            ig.A r0 = r6.f37297a
            java.util.logging.Logger r1 = p040bg.p.f36144a
            java.lang.String r1 = "newKey-operation not permitted for key type "
            java.lang.Class<bg.p> r2 = p040bg.p.class
            monitor-enter(r2)
            java.lang.String r3 = r0.v()     // Catch: java.lang.Throwable -> L8f
            bg.p$a r3 = p040bg.p.b(r3)     // Catch: java.lang.Throwable -> L8f
            bg.d r3 = r3.d()     // Catch: java.lang.Throwable -> L8f
            java.util.concurrent.ConcurrentHashMap r4 = p040bg.p.f36147d     // Catch: java.lang.Throwable -> L8f
            java.lang.String r5 = r0.v()     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Throwable -> L8f
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L8f
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> L8f
            if (r4 == 0) goto L91
            com.google.crypto.tink.shaded.protobuf.h r0 = r0.w()     // Catch: java.lang.Throwable -> L8f
            bg.f<KeyProtoT extends com.google.crypto.tink.shaded.protobuf.P> r1 = r3.f36122a     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L76 java.lang.Throwable -> L8f
            bg.f$a r1 = r1.c()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L76 java.lang.Throwable -> L8f
            com.google.crypto.tink.shaded.protobuf.P r0 = r1.b(r0)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L76 java.lang.Throwable -> L8f
            r1.c(r0)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L76 java.lang.Throwable -> L8f
            java.lang.Object r0 = r1.a(r0)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L76 java.lang.Throwable -> L8f
            com.google.crypto.tink.shaded.protobuf.P r0 = (com.google.crypto.tink.shaded.protobuf.P) r0     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L76 java.lang.Throwable -> L8f
            monitor-exit(r2)
            byte[] r0 = r0.toByteArray()
            bg.a r1 = r6.f37298b
            byte[] r2 = p062cg.p.f37296c
            byte[] r1 = r1.a(r0, r2)
            ig.A r6 = r6.f37297a
            java.lang.String r6 = r6.v()
            java.lang.Object r6 = p040bg.p.c(r6, r0)
            bg.a r6 = (p040bg.a) r6
            byte[] r6 = r6.a(r7, r8)
            int r7 = r1.length
            int r7 = r7 + 4
            int r8 = r6.length
            int r7 = r7 + r8
            java.nio.ByteBuffer r7 = java.nio.ByteBuffer.allocate(r7)
            int r8 = r1.length
            java.nio.ByteBuffer r7 = r7.putInt(r8)
            java.nio.ByteBuffer r7 = r7.put(r1)
            java.nio.ByteBuffer r6 = r7.put(r6)
            byte[] r6 = r6.array()
            return r6
        L76:
            r6 = move-exception
            java.security.GeneralSecurityException r7 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L8f
            bg.f<KeyProtoT extends com.google.crypto.tink.shaded.protobuf.P> r8 = r3.f36122a     // Catch: java.lang.Throwable -> L8f
            bg.f$a r8 = r8.c()     // Catch: java.lang.Throwable -> L8f
            java.lang.Class<KeyFormatProtoT extends com.google.crypto.tink.shaded.protobuf.P> r8 = r8.f36130a     // Catch: java.lang.Throwable -> L8f
            java.lang.String r8 = r8.getName()     // Catch: java.lang.Throwable -> L8f
            java.lang.String r0 = "Failures parsing proto of type "
            java.lang.String r8 = r0.concat(r8)     // Catch: java.lang.Throwable -> L8f
            r7.<init>(r8, r6)     // Catch: java.lang.Throwable -> L8f
            throw r7     // Catch: java.lang.Throwable -> L8f
        L8f:
            r6 = move-exception
            goto La7
        L91:
            java.security.GeneralSecurityException r6 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L8f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8f
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r8 = r0.v()     // Catch: java.lang.Throwable -> L8f
            r7.append(r8)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L8f
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L8f
            throw r6     // Catch: java.lang.Throwable -> L8f
        La7:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8f
            throw r6
    }

    @Override // p040bg.a
    public final byte[] b(byte[] r6, byte[] r7) throws java.security.GeneralSecurityException {
            r5 = this;
            java.lang.String r0 = "invalid ciphertext"
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r6)     // Catch: java.lang.Throwable -> L3d
            int r2 = r1.getInt()     // Catch: java.lang.Throwable -> L3d
            if (r2 <= 0) goto L3f
            int r6 = r6.length     // Catch: java.lang.Throwable -> L3d
            int r6 = r6 + (-4)
            if (r2 > r6) goto L3f
            byte[] r6 = new byte[r2]     // Catch: java.lang.Throwable -> L3d
            r3 = 0
            r1.get(r6, r3, r2)     // Catch: java.lang.Throwable -> L3d
            int r2 = r1.remaining()     // Catch: java.lang.Throwable -> L3d
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L3d
            int r4 = r1.remaining()     // Catch: java.lang.Throwable -> L3d
            r1.get(r2, r3, r4)     // Catch: java.lang.Throwable -> L3d
            bg.a r1 = r5.f37298b     // Catch: java.lang.Throwable -> L3d
            byte[] r3 = p062cg.p.f37296c     // Catch: java.lang.Throwable -> L3d
            byte[] r6 = r1.b(r6, r3)     // Catch: java.lang.Throwable -> L3d
            ig.A r5 = r5.f37297a     // Catch: java.lang.Throwable -> L3d
            java.lang.String r5 = r5.v()     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r5 = p040bg.p.c(r5, r6)     // Catch: java.lang.Throwable -> L3d
            bg.a r5 = (p040bg.a) r5     // Catch: java.lang.Throwable -> L3d
            byte[] r5 = r5.b(r2, r7)     // Catch: java.lang.Throwable -> L3d
            return r5
        L3d:
            r5 = move-exception
            goto L45
        L3f:
            java.security.GeneralSecurityException r5 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L3d
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L3d
            throw r5     // Catch: java.lang.Throwable -> L3d
        L45:
            java.security.GeneralSecurityException r6 = new java.security.GeneralSecurityException
            r6.<init>(r0, r5)
            throw r6
    }
}
