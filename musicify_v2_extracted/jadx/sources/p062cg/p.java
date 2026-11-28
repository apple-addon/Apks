package p062cg;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.logging.Logger;
import p040bg.a;
import p040bg.d;
import p040bg.f;
import p187ig.A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f37296c = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f37297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f37298b;

    public p(A a10, a aVar) {
        this.f37297a = a10;
        this.f37298b = aVar;
    }

    @Override // p040bg.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        P p8;
        A a10 = this.f37297a;
        Logger logger = p040bg.p.f36144a;
        synchronized (p040bg.p.class) {
            try {
                d dVarD = p040bg.p.b(a10.v()).d();
                if (!((Boolean) p040bg.p.f36147d.get(a10.v())).booleanValue()) {
                    throw new GeneralSecurityException("newKey-operation not permitted for key type " + a10.v());
                }
                AbstractC4857h abstractC4857hW = a10.w();
                try {
                    f.a aVarC = dVarD.f36122a.c();
                    P pB = aVarC.b(abstractC4857hW);
                    aVarC.c(pB);
                    p8 = (P) aVarC.a(pB);
                } catch (C4874z e10) {
                    throw new GeneralSecurityException("Failures parsing proto of type ".concat(dVarD.f36122a.c().f36130a.getName()), e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        byte[] byteArray = p8.toByteArray();
        byte[] bArrA = this.f37298b.a(byteArray, f37296c);
        byte[] bArrA2 = ((a) p040bg.p.c(this.f37297a.v(), byteArray)).a(bArr, bArr2);
        return ByteBuffer.allocate(bArrA.length + 4 + bArrA2.length).putInt(bArrA.length).put(bArrA).put(bArrA2).array();
    }

    @Override // p040bg.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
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
            return ((a) p040bg.p.c(this.f37297a.v(), this.f37298b.b(bArr3, f37296c))).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e10) {
            throw new GeneralSecurityException("invalid ciphertext", e10);
        }
    }
}
