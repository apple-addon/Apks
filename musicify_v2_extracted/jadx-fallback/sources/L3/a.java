package L3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements F3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.f f11380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f11381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f11382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public javax.crypto.CipherInputStream f11383d;

    public a(F3.f r1, byte[] r2, byte[] r3) {
            r0 = this;
            r0.<init>()
            r0.f11380a = r1
            r0.f11381b = r2
            r0.f11382c = r3
            return
    }

    @Override // F3.f
    public final void a(F3.C r1) {
            r0 = this;
            r1.getClass()
            F3.f r0 = r0.f11380a
            r0.a(r1)
            return
    }

    @Override // F3.f
    public final long b(F3.n r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "AES/CBC/PKCS7Padding"
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)     // Catch: java.lang.Throwable -> L35
            javax.crypto.spec.SecretKeySpec r1 = new javax.crypto.spec.SecretKeySpec
            byte[] r2 = r4.f11381b
            java.lang.String r3 = "AES"
            r1.<init>(r2, r3)
            javax.crypto.spec.IvParameterSpec r2 = new javax.crypto.spec.IvParameterSpec
            byte[] r3 = r4.f11382c
            r2.<init>(r3)
            r3 = 2
            r0.init(r3, r1, r2)     // Catch: java.lang.Throwable -> L2e
            F3.l r1 = new F3.l
            F3.f r2 = r4.f11380a
            r1.<init>(r2, r5)
            javax.crypto.CipherInputStream r5 = new javax.crypto.CipherInputStream
            r5.<init>(r1, r0)
            r4.f11383d = r5
            r1.a()
            r4 = -1
            return r4
        L2e:
            r4 = move-exception
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            r5.<init>(r4)
            throw r5
        L35:
            r4 = move-exception
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            r5.<init>(r4)
            throw r5
    }

    @Override // F3.f
    public final void close() throws java.io.IOException {
            r1 = this;
            javax.crypto.CipherInputStream r0 = r1.f11383d
            if (r0 == 0) goto Lc
            r0 = 0
            r1.f11383d = r0
            F3.f r1 = r1.f11380a
            r1.close()
        Lc:
            return
    }

    @Override // F3.f
    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            F3.f r0 = r0.f11380a
            java.util.Map r0 = r0.getResponseHeaders()
            return r0
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r0 = this;
            F3.f r0 = r0.f11380a
            android.net.Uri r0 = r0.getUri()
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            javax.crypto.CipherInputStream r0 = r1.f11383d
            r0.getClass()
            javax.crypto.CipherInputStream r1 = r1.f11383d
            int r1 = r1.read(r2, r3, r4)
            if (r1 >= 0) goto Le
            r1 = -1
        Le:
            return r1
    }
}
