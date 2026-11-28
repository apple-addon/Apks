package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements p040bg.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p167hg.a f61241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61242b;

    public q(p167hg.a r1, int r2) throws java.security.GeneralSecurityException {
            r0 = this;
            r0.<init>()
            r0.f61241a = r1
            r0.f61242b = r2
            r0 = 10
            if (r2 < r0) goto L12
            r0 = 0
            byte[] r0 = new byte[r0]
            r1.a(r2, r0)
            return
        L12:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r1 = "tag size too small, need at least 10 bytes"
            r0.<init>(r1)
            throw r0
    }

    @Override // p040bg.k
    public final void a(byte[] r1, byte[] r2) throws java.security.GeneralSecurityException {
            r0 = this;
            byte[] r0 = r0.b(r2)
            boolean r0 = p208jg.f.b(r0, r1)
            if (r0 == 0) goto Lb
            return
        Lb:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException
            java.lang.String r1 = "invalid MAC"
            r0.<init>(r1)
            throw r0
    }

    @Override // p040bg.k
    public final byte[] b(byte[] r2) throws java.security.GeneralSecurityException {
            r1 = this;
            hg.a r0 = r1.f61241a
            int r1 = r1.f61242b
            byte[] r1 = r0.a(r1, r2)
            return r1
    }
}
