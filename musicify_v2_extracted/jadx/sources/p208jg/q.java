package p208jg;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import p040bg.k;
import p167hg.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f61241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61242b;

    public q(a aVar, int i10) throws GeneralSecurityException {
        this.f61241a = aVar;
        this.f61242b = i10;
        if (i10 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        aVar.a(i10, new byte[0]);
    }

    @Override // p040bg.k
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!f.b(b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // p040bg.k
    public final byte[] b(byte[] bArr) throws GeneralSecurityException {
        return this.f61241a.a(this.f61242b, bArr);
    }
}
