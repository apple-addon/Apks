package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements p167hg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jg.p.a f61236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f61237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final javax.crypto.spec.SecretKeySpec f61238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61239d;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends java.lang.ThreadLocal<javax.crypto.Mac> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p208jg.p f61240a;

        public a(p208jg.p r1) {
                r0 = this;
                r0.f61240a = r1
                r0.<init>()
                return
        }

        @Override // java.lang.ThreadLocal
        public final javax.crypto.Mac initialValue() {
                r2 = this;
                jg.p r2 = r2.f61240a
                jg.l<jg.m$b, javax.crypto.Mac> r0 = p208jg.l.f61230f     // Catch: java.security.GeneralSecurityException -> L12
                java.lang.String r1 = r2.f61237b     // Catch: java.security.GeneralSecurityException -> L12
                java.lang.Object r0 = r0.a(r1)     // Catch: java.security.GeneralSecurityException -> L12
                javax.crypto.Mac r0 = (javax.crypto.Mac) r0     // Catch: java.security.GeneralSecurityException -> L12
                javax.crypto.spec.SecretKeySpec r2 = r2.f61238c     // Catch: java.security.GeneralSecurityException -> L12
                r0.init(r2)     // Catch: java.security.GeneralSecurityException -> L12
                return r0
            L12:
                r2 = move-exception
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>(r2)
                throw r0
        }
    }

    public p(java.lang.String r3, javax.crypto.spec.SecretKeySpec r4) throws java.security.GeneralSecurityException {
            r2 = this;
            r2.<init>()
            jg.p$a r0 = new jg.p$a
            r0.<init>(r2)
            r2.f61236a = r0
            r2.f61237b = r3
            r2.f61238c = r4
            byte[] r4 = r4.getEncoded()
            int r4 = r4.length
            r1 = 16
            if (r4 < r1) goto L71
            r4 = -1
            int r1 = r3.hashCode()
            switch(r1) {
                case -1823053428: goto L41;
                case 392315118: goto L36;
                case 392316170: goto L2b;
                case 392317873: goto L20;
                default: goto L1f;
            }
        L1f:
            goto L4b
        L20:
            java.lang.String r1 = "HMACSHA512"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L29
            goto L4b
        L29:
            r4 = 3
            goto L4b
        L2b:
            java.lang.String r1 = "HMACSHA384"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L34
            goto L4b
        L34:
            r4 = 2
            goto L4b
        L36:
            java.lang.String r1 = "HMACSHA256"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L3f
            goto L4b
        L3f:
            r4 = 1
            goto L4b
        L41:
            java.lang.String r1 = "HMACSHA1"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L4a
            goto L4b
        L4a:
            r4 = 0
        L4b:
            switch(r4) {
                case 0: goto L69;
                case 1: goto L64;
                case 2: goto L5f;
                case 3: goto L5a;
                default: goto L4e;
            }
        L4e:
            java.security.NoSuchAlgorithmException r2 = new java.security.NoSuchAlgorithmException
            java.lang.String r4 = "unknown Hmac algorithm: "
            java.lang.String r3 = r4.concat(r3)
            r2.<init>(r3)
            throw r2
        L5a:
            r3 = 64
            r2.f61239d = r3
            goto L6d
        L5f:
            r3 = 48
            r2.f61239d = r3
            goto L6d
        L64:
            r3 = 32
            r2.f61239d = r3
            goto L6d
        L69:
            r3 = 20
            r2.f61239d = r3
        L6d:
            r0.get()
            return
        L71:
            java.security.InvalidAlgorithmParameterException r2 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r3 = "key size too small, need at least 16 bytes"
            r2.<init>(r3)
            throw r2
    }

    @Override // p167hg.a
    public final byte[] a(int r2, byte[] r3) throws java.security.GeneralSecurityException {
            r1 = this;
            int r0 = r1.f61239d
            if (r2 > r0) goto L1e
            jg.p$a r1 = r1.f61236a
            java.lang.Object r0 = r1.get()
            javax.crypto.Mac r0 = (javax.crypto.Mac) r0
            r0.update(r3)
            java.lang.Object r1 = r1.get()
            javax.crypto.Mac r1 = (javax.crypto.Mac) r1
            byte[] r1 = r1.doFinal()
            byte[] r1 = java.util.Arrays.copyOf(r1, r2)
            return r1
        L1e:
            java.security.InvalidAlgorithmParameterException r1 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r2 = "tag size too big"
            r1.<init>(r2)
            throw r1
    }
}
