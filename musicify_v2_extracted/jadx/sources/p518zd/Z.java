package p518zd;

import Bd.s;
import com.fasterxml.jackson.core.b;
import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.util.UUID;
import p303od.w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends T<UUID> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f87390c = "0123456789abcdef".toCharArray();

    public static final void o(byte[] bArr, int i10, int i11) {
        bArr[i11] = (byte) (i10 >> 24);
        bArr[i11 + 1] = (byte) (i10 >> 16);
        bArr[i11 + 2] = (byte) (i10 >> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    public static void p(char[] cArr, int i10, int i11) {
        char[] cArr2 = f87390c;
        cArr[i11] = cArr2[(i10 >> 12) & 15];
        cArr[i11 + 1] = cArr2[(i10 >> 8) & 15];
        cArr[i11 + 2] = cArr2[(i10 >> 4) & 15];
        cArr[i11 + 3] = cArr2[i10 & 15];
    }

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        UUID uuid = (UUID) obj;
        return uuid.getLeastSignificantBits() == 0 && uuid.getMostSignificantBits() == 0;
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        UUID uuid = (UUID) obj;
        fVar.getClass();
        boolean z10 = fVar instanceof s;
        if (z10 && !z10) {
            byte[] bArr = new byte[16];
            long mostSignificantBits = uuid.getMostSignificantBits();
            long leastSignificantBits = uuid.getLeastSignificantBits();
            o(bArr, (int) (mostSignificantBits >> 32), 0);
            o(bArr, (int) mostSignificantBits, 4);
            o(bArr, (int) (leastSignificantBits >> 32), 8);
            o(bArr, (int) leastSignificantBits, 12);
            fVar.j(b.f52460b, bArr, 0, 16);
            return;
        }
        char[] cArr = new char[36];
        long mostSignificantBits2 = uuid.getMostSignificantBits();
        int i10 = (int) (mostSignificantBits2 >> 32);
        p(cArr, i10 >> 16, 0);
        p(cArr, i10, 4);
        cArr[8] = '-';
        int i11 = (int) mostSignificantBits2;
        p(cArr, i11 >>> 16, 9);
        cArr[13] = '-';
        p(cArr, i11, 14);
        cArr[18] = '-';
        long leastSignificantBits2 = uuid.getLeastSignificantBits();
        p(cArr, (int) (leastSignificantBits2 >>> 48), 19);
        cArr[23] = '-';
        p(cArr, (int) (leastSignificantBits2 >>> 32), 24);
        int i12 = (int) leastSignificantBits2;
        p(cArr, i12 >> 16, 28);
        p(cArr, i12, 32);
        fVar.z0(cArr, 0, 36);
    }
}
