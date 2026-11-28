package p717jg;

import bg.InterfaceC10032k;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import p677hg.InterfaceC18959a;

/* JADX INFO: renamed from: jg.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19558q implements InterfaceC10032k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18959a f62830a;

    /* JADX INFO: renamed from: b */
    public final int f62831b;

    public C19558q(InterfaceC18959a interfaceC18959a, int i10) throws GeneralSecurityException {
        this.f62830a = interfaceC18959a;
        this.f62831b = i10;
        if (i10 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        interfaceC18959a.mo25154a(i10, new byte[0]);
    }

    @Override // bg.InterfaceC10032k
    /* JADX INFO: renamed from: a */
    public final void mo14286a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!C19547f.m25922b(mo14287b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // bg.InterfaceC10032k
    /* JADX INFO: renamed from: b */
    public final byte[] mo14287b(byte[] bArr) throws GeneralSecurityException {
        return this.f62830a.mo25154a(this.f62831b, bArr);
    }
}
