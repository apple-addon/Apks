package p717jg;

import bg.InterfaceC10022a;
import com.google.android.gms.internal.measurement.C17183j2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.AEADBadTagException;

/* JADX INFO: renamed from: jg.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19551j implements InterfaceC10022a {

    /* JADX INFO: renamed from: a */
    public final AbstractC19549h f62811a;

    /* JADX INFO: renamed from: b */
    public final AbstractC19549h f62812b;

    public AbstractC19551j(byte[] bArr) throws InvalidKeyException {
        this.f62811a = mo25935d(1, bArr);
        this.f62812b = mo25935d(0, bArr);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m25936c(ByteBuffer byteBuffer, byte[] bArr) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i10 = iRemaining % 16;
        int i11 = (i10 == 0 ? iRemaining : (iRemaining + 16) - i10) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i11 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i11);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    @Override // bg.InterfaceC10022a
    /* JADX INFO: renamed from: a */
    public final byte[] mo14261a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        AbstractC19549h abstractC19549h = this.f62811a;
        if (length > 2147483631 - abstractC19549h.mo25927g()) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(abstractC19549h.mo25927g() + bArr.length + 16);
        if (byteBufferAllocate.remaining() < abstractC19549h.mo25927g() + bArr.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBufferAllocate.position();
        abstractC19549h.m25933f(byteBufferAllocate, bArr);
        byteBufferAllocate.position(iPosition);
        byte[] bArr3 = new byte[abstractC19549h.mo25927g()];
        byteBufferAllocate.get(bArr3);
        byteBufferAllocate.limit(byteBufferAllocate.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        ByteBuffer byteBufferM25931c = this.f62812b.m25931c(0, bArr3);
        byte[] bArr4 = new byte[32];
        byteBufferM25931c.get(bArr4);
        byte[] bArrM21553d = C17183j2.m21553d(bArr4, m25936c(byteBufferAllocate, bArr2));
        byteBufferAllocate.limit(byteBufferAllocate.limit() + 16);
        byteBufferAllocate.put(bArrM21553d);
        return byteBufferAllocate.array();
    }

    @Override // bg.InterfaceC10022a
    /* JADX INFO: renamed from: b */
    public final byte[] mo14262b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        int iRemaining = byteBufferWrap.remaining();
        AbstractC19549h abstractC19549h = this.f62811a;
        if (iRemaining < abstractC19549h.mo25927g() + 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int iPosition = byteBufferWrap.position();
        byte[] bArr3 = new byte[16];
        byteBufferWrap.position(byteBufferWrap.limit() - 16);
        byteBufferWrap.get(bArr3);
        byteBufferWrap.position(iPosition);
        byteBufferWrap.limit(byteBufferWrap.limit() - 16);
        byte[] bArr4 = new byte[abstractC19549h.mo25927g()];
        byteBufferWrap.get(bArr4);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            ByteBuffer byteBufferM25931c = this.f62812b.m25931c(0, bArr4);
            byte[] bArr5 = new byte[32];
            byteBufferM25931c.get(bArr5);
            if (!C19547f.m25922b(C17183j2.m21553d(bArr5, m25936c(byteBufferWrap, bArr2)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBufferWrap.position(iPosition);
            return abstractC19549h.m25932e(byteBufferWrap);
        } catch (GeneralSecurityException e10) {
            throw new AEADBadTagException(e10.toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC19549h mo25935d(int i10, byte[] bArr) throws InvalidKeyException;
}
