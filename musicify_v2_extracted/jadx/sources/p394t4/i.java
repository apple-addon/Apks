package p394t4;

import A3.f;
import C3.C1005x;
import C3.K;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import java.nio.ByteBuffer;
import java.util.UUID;
import p509z3.C7048k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f76009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f76010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f76011c;

        public a(UUID uuid, int i10, byte[] bArr, UUID[] uuidArr) {
            this.f76009a = uuid;
            this.f76010b = i10;
            this.f76011c = bArr;
        }
    }

    public static byte[] a(UUID uuid, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(Atom.TYPE_pssh);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static byte[] b(byte[] bArr) {
        a aVarC = c(bArr);
        if (aVarC == null || aVarC.f76010b != 0 || !aVarC.f76009a.equals(C7048k.f86768e)) {
            return null;
        }
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, bArr.length - 22, bArr2, 0, 16);
        return bArr2;
    }

    public static a c(byte[] bArr) {
        UUID[] uuidArr;
        K k10 = new K(bArr);
        if (k10.f1640c < 32) {
            return null;
        }
        k10.N(0);
        int iA = k10.a();
        int iM = k10.m();
        if (iM != iA) {
            C1005x.g("Advertised atom size (" + iM + ") does not match buffer size: " + iA);
            return null;
        }
        int iM2 = k10.m();
        if (iM2 != 1886614376) {
            f.f(iM2, "Atom type is not pssh: ");
            return null;
        }
        int iE = b.e(k10.m());
        if (iE > 1) {
            f.f(iE, "Unsupported pssh version: ");
            return null;
        }
        UUID uuid = new UUID(k10.u(), k10.u());
        if (iE == 1) {
            int iE2 = k10.E();
            uuidArr = new UUID[iE2];
            for (int i10 = 0; i10 < iE2; i10++) {
                uuidArr[i10] = new UUID(k10.u(), k10.u());
            }
        } else {
            uuidArr = null;
        }
        int iE3 = k10.E();
        int iA2 = k10.a();
        if (iE3 == iA2) {
            byte[] bArr2 = new byte[iE3];
            k10.k(bArr2, 0, iE3);
            return new a(uuid, iE, bArr2, uuidArr);
        }
        C1005x.g("Atom data size (" + iE3 + ") does not match the bytes left: " + iA2);
        return null;
    }

    public static byte[] d(byte[] bArr, UUID uuid) {
        a aVarC = c(bArr);
        if (aVarC == null) {
            return null;
        }
        UUID uuid2 = aVarC.f76009a;
        if (uuid.equals(uuid2)) {
            return aVarC.f76011c;
        }
        C1005x.g("UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
