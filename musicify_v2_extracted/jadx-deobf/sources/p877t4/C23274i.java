package p877t4;

import com.google.android.exoplayer2.extractor.mp4.Atom;
import java.nio.ByteBuffer;
import java.util.UUID;
import p003A3.C0051f;
import p047C3.C0497K;
import p047C3.C0550x;
import p987z3.C25732k;

/* JADX INFO: renamed from: t4.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23274i {

    /* JADX INFO: renamed from: t4.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final UUID f77751a;

        /* JADX INFO: renamed from: b */
        public final int f77752b;

        /* JADX INFO: renamed from: c */
        public final byte[] f77753c;

        public a(UUID uuid, int i10, byte[] bArr, UUID[] uuidArr) {
            this.f77751a = uuid;
            this.f77752b = i10;
            this.f77753c = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m29587a(UUID uuid, byte[] bArr) {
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

    /* JADX INFO: renamed from: b */
    public static byte[] m29588b(byte[] bArr) {
        a aVarM29589c = m29589c(bArr);
        if (aVarM29589c == null || aVarM29589c.f77752b != 0 || !aVarM29589c.f77751a.equals(C25732k.f88697e)) {
            return null;
        }
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, bArr.length - 22, bArr2, 0, 16);
        return bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static a m29589c(byte[] bArr) {
        UUID[] uuidArr;
        C0497K c0497k = new C0497K(bArr);
        if (c0497k.f1633c < 32) {
            return null;
        }
        c0497k.m883N(0);
        int iM885a = c0497k.m885a();
        int iM894m = c0497k.m894m();
        if (iM894m != iM885a) {
            C0550x.m1062g("Advertised atom size (" + iM894m + ") does not match buffer size: " + iM885a);
            return null;
        }
        int iM894m2 = c0497k.m894m();
        if (iM894m2 != 1886614376) {
            C0051f.m134f(iM894m2, "Atom type is not pssh: ");
            return null;
        }
        int iM29561e = C23267b.m29561e(c0497k.m894m());
        if (iM29561e > 1) {
            C0051f.m134f(iM29561e, "Unsupported pssh version: ");
            return null;
        }
        UUID uuid = new UUID(c0497k.m902u(), c0497k.m902u());
        if (iM29561e == 1) {
            int iM874E = c0497k.m874E();
            uuidArr = new UUID[iM874E];
            for (int i10 = 0; i10 < iM874E; i10++) {
                uuidArr[i10] = new UUID(c0497k.m902u(), c0497k.m902u());
            }
        } else {
            uuidArr = null;
        }
        int iM874E2 = c0497k.m874E();
        int iM885a2 = c0497k.m885a();
        if (iM874E2 == iM885a2) {
            byte[] bArr2 = new byte[iM874E2];
            c0497k.m892k(bArr2, 0, iM874E2);
            return new a(uuid, iM29561e, bArr2, uuidArr);
        }
        C0550x.m1062g("Atom data size (" + iM874E2 + ") does not match the bytes left: " + iM885a2);
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m29590d(byte[] bArr, UUID uuid) {
        a aVarM29589c = m29589c(bArr);
        if (aVarM29589c == null) {
            return null;
        }
        UUID uuid2 = aVarM29589c.f77751a;
        if (uuid.equals(uuid2)) {
            return aVarM29589c.f77753c;
        }
        C0550x.m1062g("UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
