package p358r8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p358r8.h f74871a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<r8.h.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ r8.h.b[] $VALUES = null;
        public static final r8.h.b STRONGBOX = null;
        public static final r8.h.b TEE = null;

        static {
                r8.h$b r0 = new r8.h$b
                java.lang.String r1 = "STRONGBOX"
                r2 = 0
                r0.<init>(r1, r2)
                r8.h.b.STRONGBOX = r0
                r8.h$b r1 = new r8.h$b
                java.lang.String r2 = "TEE"
                r3 = 1
                r1.<init>(r2, r3)
                r8.h.b.TEE = r1
                r8.h$b[] r0 = new r8.h.b[]{r0, r1}
                r8.h.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                r8.h.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static r8.h.b valueOf(java.lang.String r1) {
                java.lang.Class<r8.h$b> r0 = r8.h.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                r8.h$b r1 = (r8.h.b) r1
                return r1
        }

        public static r8.h.b[] values() {
                r8.h$b[] r0 = r8.h.b.$VALUES
                java.lang.Object r0 = r0.clone()
                r8.h$b[] r0 = (r8.h.b[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends java.lang.Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends java.lang.Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends java.lang.Exception {
    }

    static {
            r8.h r0 = new r8.h
            r0.<init>()
            p358r8.h.f74871a = r0
            return
    }

    public h() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.Object a(byte[] r10, r8.h.b r11) {
            java.lang.String r0 = "backing"
            r1 = 1
            java.lang.String r2 = "AndroidKeyStore"
            java.lang.String r3 = "ka_probe_"
            java.util.UUID r4 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L118
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L118
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L118
            r5.append(r4)     // Catch: java.lang.Throwable -> L118
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L118
            java.security.KeyStore r4 = java.security.KeyStore.getInstance(r2)     // Catch: java.lang.Throwable -> L118
            r5 = 0
            r4.load(r5)     // Catch: java.lang.Throwable -> L118
            android.security.keystore.KeyGenParameterSpec$Builder r6 = new android.security.keystore.KeyGenParameterSpec$Builder     // Catch: java.lang.Throwable -> L78
            r7 = 4
            r6.<init>(r3, r7)     // Catch: java.lang.Throwable -> L78
            android.security.keystore.KeyGenParameterSpec$Builder r10 = r6.setAttestationChallenge(r10)     // Catch: java.lang.Throwable -> L78
            java.lang.String r6 = "SHA-256"
            java.lang.String[] r6 = new java.lang.String[]{r6}     // Catch: java.lang.Throwable -> L78
            android.security.keystore.KeyGenParameterSpec$Builder r10 = r10.setDigests(r6)     // Catch: java.lang.Throwable -> L78
            java.security.spec.ECGenParameterSpec r6 = new java.security.spec.ECGenParameterSpec     // Catch: java.lang.Throwable -> L78
            java.lang.String r7 = "secp256r1"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L78
            android.security.keystore.KeyGenParameterSpec$Builder r10 = r10.setAlgorithmParameterSpec(r6)     // Catch: java.lang.Throwable -> L78
            r8.h$b r6 = r8.h.b.STRONGBOX     // Catch: java.lang.Throwable -> L78
            r7 = 0
            if (r11 != r6) goto L45
            r6 = r1
            goto L46
        L45:
            r6 = r7
        L46:
            android.security.keystore.KeyGenParameterSpec$Builder r10 = r10.setIsStrongBoxBacked(r6)     // Catch: java.lang.Throwable -> L78
            android.security.keystore.KeyGenParameterSpec r10 = r10.build()     // Catch: java.lang.Throwable -> L78
            java.lang.String r6 = "build(...)"
            kotlin.jvm.internal.l.f(r10, r6)     // Catch: java.lang.Throwable -> L78
            java.lang.String r6 = "EC"
            java.security.KeyPairGenerator r2 = java.security.KeyPairGenerator.getInstance(r6, r2)     // Catch: java.lang.Throwable -> L78
            r2.initialize(r10)     // Catch: java.lang.Throwable -> L78
            r2.generateKeyPair()     // Catch: java.lang.Throwable -> L78
            java.security.cert.Certificate[] r10 = r4.getCertificateChain(r3)     // Catch: java.lang.Throwable -> L78
            if (r10 == 0) goto L7d
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L78
            r5.<init>()     // Catch: java.lang.Throwable -> L78
            int r2 = r10.length     // Catch: java.lang.Throwable -> L78
            r6 = r7
        L6c:
            if (r6 >= r2) goto L7d
            r8 = r10[r6]     // Catch: java.lang.Throwable -> L78
            boolean r9 = r8 instanceof java.security.cert.X509Certificate     // Catch: java.lang.Throwable -> L78
            if (r9 == 0) goto L7b
            r5.add(r8)     // Catch: java.lang.Throwable -> L78
            goto L7b
        L78:
            r10 = move-exception
            goto L10d
        L7b:
            int r6 = r6 + r1
            goto L6c
        L7d:
            if (r5 != 0) goto L81
            bi.x r5 = p042bi.x.f36258a     // Catch: java.lang.Throwable -> L78
        L81:
            boolean r10 = r5.isEmpty()     // Catch: java.lang.Throwable -> L78
            if (r10 != 0) goto Lf3
            java.lang.Object r10 = r5.get(r7)     // Catch: java.lang.Throwable -> L78
            java.security.cert.X509Certificate r10 = (java.security.cert.X509Certificate) r10     // Catch: java.lang.Throwable -> L78
            java.lang.String r1 = "1.3.6.1.4.1.11129.2.1.17"
            byte[] r10 = r10.getExtensionValue(r1)     // Catch: java.lang.Throwable -> L78
            if (r10 == 0) goto Lcd
            java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: java.lang.Throwable -> L78
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L78
            r1 = 10
            int r1 = p042bi.p.A(r5, r1)     // Catch: java.lang.Throwable -> L78
            r10.<init>(r1)     // Catch: java.lang.Throwable -> L78
            java.util.Iterator r1 = r5.iterator()     // Catch: java.lang.Throwable -> L78
        La6:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L78
            if (r2 == 0) goto Lba
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L78
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2     // Catch: java.lang.Throwable -> L78
            byte[] r2 = r2.getEncoded()     // Catch: java.lang.Throwable -> L78
            r10.add(r2)     // Catch: java.lang.Throwable -> L78
            goto La6
        Lba:
            r8.h$a r10 = new r8.h$a     // Catch: java.lang.Throwable -> L78
            kotlin.jvm.internal.l.g(r11, r0)     // Catch: java.lang.Throwable -> L78
            r10.<init>()     // Catch: java.lang.Throwable -> L78
            r4.deleteEntry(r3)     // Catch: java.lang.Throwable -> Lc8
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc8
            goto L11d
        Lc8:
            r11 = move-exception
            p020ai.r.a(r11)     // Catch: java.lang.Throwable -> L118
            goto L11d
        Lcd:
            r8.h$e r10 = new r8.h$e     // Catch: java.lang.Throwable -> L78
            int r1 = r5.size()     // Catch: java.lang.Throwable -> L78
            kotlin.jvm.internal.l.g(r11, r0)     // Catch: java.lang.Throwable -> L78
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L78
            r0.<init>()     // Catch: java.lang.Throwable -> L78
            r0.append(r11)     // Catch: java.lang.Throwable -> L78
            java.lang.String r11 = " leaf has no attestation extension ("
            r0.append(r11)     // Catch: java.lang.Throwable -> L78
            r0.append(r1)     // Catch: java.lang.Throwable -> L78
            java.lang.String r11 = "-cert chain)"
            r0.append(r11)     // Catch: java.lang.Throwable -> L78
            java.lang.String r11 = r0.toString()     // Catch: java.lang.Throwable -> L78
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L78
            throw r10     // Catch: java.lang.Throwable -> L78
        Lf3:
            r8.h$d r10 = new r8.h$d     // Catch: java.lang.Throwable -> L78
            kotlin.jvm.internal.l.g(r11, r0)     // Catch: java.lang.Throwable -> L78
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L78
            r0.<init>()     // Catch: java.lang.Throwable -> L78
            r0.append(r11)     // Catch: java.lang.Throwable -> L78
            java.lang.String r11 = " keystore returned no chain for the probe key"
            r0.append(r11)     // Catch: java.lang.Throwable -> L78
            java.lang.String r11 = r0.toString()     // Catch: java.lang.Throwable -> L78
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L78
            throw r10     // Catch: java.lang.Throwable -> L78
        L10d:
            r4.deleteEntry(r3)     // Catch: java.lang.Throwable -> L113
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L113
            goto L117
        L113:
            r11 = move-exception
            p020ai.r.a(r11)     // Catch: java.lang.Throwable -> L118
        L117:
            throw r10     // Catch: java.lang.Throwable -> L118
        L118:
            r10 = move-exception
            ai.q$a r10 = p020ai.r.a(r10)
        L11d:
            return r10
    }

    public static java.util.List b() {
            r0 = 32
            byte[] r0 = new byte[r0]
            java.security.SecureRandom r1 = new java.security.SecureRandom
            r1.<init>()
            r1.nextBytes(r0)
            r8.h$b r1 = r8.h.b.STRONGBOX
            java.lang.Object r1 = a(r0, r1)
            boolean r2 = r1 instanceof ai.q.a
            bi.x r3 = p042bi.x.f36258a
            if (r2 != 0) goto L19
            goto L23
        L19:
            r8.h$b r2 = r8.h.b.TEE
            java.lang.Object r0 = a(r0, r2)
            boolean r2 = r0 instanceof ai.q.a
            if (r2 != 0) goto L24
        L23:
            return r3
        L24:
            java.lang.Throwable r1 = p020ai.q.a(r1)
            java.lang.Throwable r0 = p020ai.q.a(r0)
            java.lang.Throwable[] r0 = new java.lang.Throwable[]{r1, r0}
            java.util.List r0 = p042bi.n.P(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L43:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L8d
            java.lang.Object r2 = r0.next()
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r8.h$c r3 = new r8.h$c
            java.lang.String r4 = "cause"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = r2.toString()
            r3.<init>(r4, r2)
            java.lang.StackTraceElement r4 = new java.lang.StackTraceElement
            java.lang.Class<r8.h> r5 = p358r8.h.class
            java.lang.String r5 = r5.getName()
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r6 = "KeyAttestation.kt"
            r7 = 0
            r4.<init>(r5, r2, r6, r7)
            java.lang.StackTraceElement[] r2 = new java.lang.StackTraceElement[]{r4}
            java.lang.StackTraceElement[] r4 = r3.getStackTrace()
            java.lang.String r5 = "getStackTrace(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            java.lang.Object[] r2 = p242la.C5335f0.F(r2, r4)
            java.lang.StackTraceElement[] r2 = (java.lang.StackTraceElement[]) r2
            r3.setStackTrace(r2)
            r1.add(r3)
            goto L43
        L8d:
            return r1
    }
}
