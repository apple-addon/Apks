package p717jg;

import bg.InterfaceC10022a;
import bg.InterfaceC10032k;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: renamed from: jg.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19552k implements InterfaceC10022a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19555n f62813a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10032k f62814b;

    /* JADX INFO: renamed from: c */
    public final int f62815c;

    public C19552k(InterfaceC19555n interfaceC19555n, InterfaceC10032k interfaceC10032k, int i10) {
        this.f62813a = interfaceC19555n;
        this.f62814b = interfaceC10032k;
        this.f62815c = i10;
    }

    @Override // bg.InterfaceC10022a
    /* JADX INFO: renamed from: a */
    public final byte[] mo14261a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrMo25911a = this.f62813a.mo25911a(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return C19547f.m25921a(bArrMo25911a, this.f62814b.mo14287b(C19547f.m25921a(bArr2, bArrMo25911a, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }

    @Override // bg.InterfaceC10022a
    /* JADX INFO: renamed from: b */
    public final byte[] mo14262b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f62815c;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i10);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - i10, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f62814b.mo14286a(bArrCopyOfRange2, C19547f.m25921a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        return this.f62813a.mo25912b(bArrCopyOfRange);
    }
}
