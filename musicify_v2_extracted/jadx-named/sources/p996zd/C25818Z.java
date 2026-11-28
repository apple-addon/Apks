package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.C16298b;
import java.io.IOException;
import java.util.UUID;
import p035Bd.C0370s;
import p798od.AbstractC21205w;

/* JADX INFO: renamed from: zd.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25818Z extends AbstractC25812T<UUID> {

    /* JADX INFO: renamed from: c */
    public static final char[] f89337c = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: o */
    public static final void m32214o(byte[] bArr, int i10, int i11) {
        bArr[i11] = (byte) (i10 >> 24);
        bArr[i11 + 1] = (byte) (i10 >> 16);
        bArr[i11 + 2] = (byte) (i10 >> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    /* JADX INFO: renamed from: p */
    public static void m32215p(char[] cArr, int i10, int i11) {
        char[] cArr2 = f89337c;
        cArr[i11] = cArr2[(i10 >> 12) & 15];
        cArr[i11 + 1] = cArr2[(i10 >> 8) & 15];
        cArr[i11 + 2] = cArr2[(i10 >> 4) & 15];
        cArr[i11 + 3] = cArr2[i10 & 15];
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        UUID uuid = (UUID) obj;
        return uuid.getLeastSignificantBits() == 0 && uuid.getMostSignificantBits() == 0;
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        UUID uuid = (UUID) obj;
        abstractC16302f.getClass();
        boolean z10 = abstractC16302f instanceof C0370s;
        if (z10 && !z10) {
            byte[] bArr = new byte[16];
            long mostSignificantBits = uuid.getMostSignificantBits();
            long leastSignificantBits = uuid.getLeastSignificantBits();
            m32214o(bArr, (int) (mostSignificantBits >> 32), 0);
            m32214o(bArr, (int) mostSignificantBits, 4);
            m32214o(bArr, (int) (leastSignificantBits >> 32), 8);
            m32214o(bArr, (int) leastSignificantBits, 12);
            abstractC16302f.mo630j(C16298b.f53876b, bArr, 0, 16);
            return;
        }
        char[] cArr = new char[36];
        long mostSignificantBits2 = uuid.getMostSignificantBits();
        int i10 = (int) (mostSignificantBits2 >> 32);
        m32215p(cArr, i10 >> 16, 0);
        m32215p(cArr, i10, 4);
        cArr[8] = '-';
        int i11 = (int) mostSignificantBits2;
        m32215p(cArr, i11 >>> 16, 9);
        cArr[13] = '-';
        m32215p(cArr, i11, 14);
        cArr[18] = '-';
        long leastSignificantBits2 = uuid.getLeastSignificantBits();
        m32215p(cArr, (int) (leastSignificantBits2 >>> 48), 19);
        cArr[23] = '-';
        m32215p(cArr, (int) (leastSignificantBits2 >>> 32), 24);
        int i12 = (int) leastSignificantBits2;
        m32215p(cArr, i12 >> 16, 28);
        m32215p(cArr, i12, 32);
        abstractC16302f.mo647z0(cArr, 0, 36);
    }
}
