package cg;

import bg.AbstractC10027f;
import bg.C10025d;
import bg.C10037p;
import bg.InterfaceC10022a;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.logging.Logger;
import p696ig.C19175A;

/* JADX INFO: renamed from: cg.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10352p implements InterfaceC10022a {

    /* JADX INFO: renamed from: c */
    public static final byte[] f37878c = new byte[0];

    /* JADX INFO: renamed from: a */
    public final C19175A f37879a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10022a f37880b;

    public C10352p(C19175A c19175a, InterfaceC10022a interfaceC10022a) {
        this.f37879a = c19175a;
        this.f37880b = interfaceC10022a;
    }

    @Override // bg.InterfaceC10022a
    /* JADX INFO: renamed from: a */
    public final byte[] mo14261a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        InterfaceC17722P interfaceC17722P;
        C19175A c19175a = this.f37879a;
        Logger logger = C10037p.f36705a;
        synchronized (C10037p.class) {
            try {
                C10025d c10025dMo14296d = C10037p.m14298b(c19175a.m25402v()).mo14296d();
                if (!((Boolean) C10037p.f36708d.get(c19175a.m25402v())).booleanValue()) {
                    throw new GeneralSecurityException("newKey-operation not permitted for key type " + c19175a.m25402v());
                }
                AbstractC17746h abstractC17746hM25403w = c19175a.m25403w();
                try {
                    AbstractC10027f.a aVarMo14269c = c10025dMo14296d.f36683a.mo14269c();
                    InterfaceC17722P interfaceC17722PMo14274b = aVarMo14269c.mo14274b(abstractC17746hM25403w);
                    aVarMo14269c.mo14275c(interfaceC17722PMo14274b);
                    interfaceC17722P = (InterfaceC17722P) aVarMo14269c.mo14273a(interfaceC17722PMo14274b);
                } catch (C17777z e10) {
                    throw new GeneralSecurityException("Failures parsing proto of type ".concat(c10025dMo14296d.f36683a.mo14269c().f36691a.getName()), e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        byte[] byteArray = interfaceC17722P.toByteArray();
        byte[] bArrMo14261a = this.f37880b.mo14261a(byteArray, f37878c);
        byte[] bArrMo14261a2 = ((InterfaceC10022a) C10037p.m14299c(this.f37879a.m25402v(), byteArray)).mo14261a(bArr, bArr2);
        return ByteBuffer.allocate(bArrMo14261a.length + 4 + bArrMo14261a2.length).putInt(bArrMo14261a.length).put(bArrMo14261a).put(bArrMo14261a2).array();
    }

    @Override // bg.InterfaceC10022a
    /* JADX INFO: renamed from: b */
    public final byte[] mo14262b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i10 = byteBufferWrap.getInt();
            if (i10 <= 0 || i10 > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i10];
            byteBufferWrap.get(bArr3, 0, i10);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((InterfaceC10022a) C10037p.m14299c(this.f37879a.m25402v(), this.f37880b.mo14262b(bArr3, f37878c))).mo14262b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e10) {
            throw new GeneralSecurityException("invalid ciphertext", e10);
        }
    }
}
