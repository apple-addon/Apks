package p773n4;

import com.apple.android.music.playback.player.metadata.MetadataItem;
import de.AbstractC18125f;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p003A3.C0051f;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p127Fi.C1443i;
import p133G3.C1491f;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p686i4.C19090a;
import p987z3.C25700A;
import p987z3.C25747z;

/* JADX INFO: renamed from: n4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20742g extends AbstractC18125f {

    /* JADX INFO: renamed from: c */
    public static final C1491f f67359c = new C1491f();

    /* JADX INFO: renamed from: b */
    public final a f67360b;

    /* JADX INFO: renamed from: n4.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean evaluate(int i10, int i11, int i12, int i13, int i14);
    }

    /* JADX INFO: renamed from: n4.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f67361a;

        /* JADX INFO: renamed from: b */
        public final boolean f67362b;

        /* JADX INFO: renamed from: c */
        public final int f67363c;

        public b(int i10, boolean z10, int i11) {
            this.f67361a = i10;
            this.f67362b = z10;
            this.f67363c = i11;
        }
    }

    public C20742g(a aVar) {
        super(19);
        this.f67360b = aVar;
    }

    /* JADX INFO: renamed from: A1 */
    public static String m27311A1(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    /* JADX INFO: renamed from: B1 */
    public static int m27312B1(byte[] bArr, int i10, int i11) {
        int iM27313C1 = m27313C1(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iM27313C1;
        }
        while (iM27313C1 < bArr.length - 1) {
            if ((iM27313C1 - i10) % 2 == 0 && bArr[iM27313C1 + 1] == 0) {
                return iM27313C1;
            }
            iM27313C1 = m27313C1(bArr, iM27313C1 + 1);
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: C1 */
    public static int m27313C1(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: D1 */
    public static int m27314D1(int i10, C0497K c0497k) {
        byte[] bArr = c0497k.f1631a;
        int i11 = c0497k.f1632b;
        int i12 = i11;
        while (true) {
            int i13 = i12 + 1;
            if (i13 >= i11 + i10) {
                return i10;
            }
            if ((bArr[i12] & 255) == 255 && bArr[i13] == 0) {
                System.arraycopy(bArr, i12 + 2, bArr, i13, (i10 - (i12 - i11)) - 2);
                i10--;
            }
            i12 = i13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007a A[PHI: r3
      0x007a: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0087, B:33:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: E1 */
    public static boolean m27315E1(C0497K c0497k, int i10, int i11, boolean z10) {
        int iM873D;
        long jM873D;
        int iM877H;
        int i12;
        int i13 = c0497k.f1632b;
        while (true) {
            try {
                boolean z11 = true;
                if (c0497k.m885a() < i11) {
                    c0497k.m883N(i13);
                    return true;
                }
                if (i10 >= 3) {
                    iM873D = c0497k.m894m();
                    jM873D = c0497k.m872C();
                    iM877H = c0497k.m877H();
                } else {
                    iM873D = c0497k.m873D();
                    jM873D = c0497k.m873D();
                    iM877H = 0;
                }
                if (iM873D == 0 && jM873D == 0 && iM877H == 0) {
                    c0497k.m883N(i13);
                    return true;
                }
                if (i10 == 4 && !z10) {
                    if ((8421504 & jM873D) != 0) {
                        c0497k.m883N(i13);
                        return false;
                    }
                    jM873D = (((jM873D >> 24) & 255) << 21) | (jM873D & 255) | (((jM873D >> 8) & 255) << 7) | (((jM873D >> 16) & 255) << 14);
                }
                if (i10 == 4) {
                    i12 = (iM877H & 64) != 0 ? 1 : 0;
                    if ((iM877H & 1) == 0) {
                        z11 = false;
                    }
                } else if (i10 == 3) {
                    i12 = (iM877H & 32) != 0 ? 1 : 0;
                    if ((iM877H & 128) == 0) {
                        z11 = false;
                    }
                } else {
                    i12 = 0;
                    z11 = false;
                }
                if (z11) {
                    i12 += 4;
                }
                if (jM873D < i12) {
                    c0497k.m883N(i13);
                    return false;
                }
                if (c0497k.m885a() < jM873D) {
                    c0497k.m883N(i13);
                    return false;
                }
                c0497k.m884O((int) jM873D);
            } catch (Throwable th2) {
                c0497k.m883N(i13);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i1 */
    public static C20736a m27316i1(C0497K c0497k, int i10, int i11) {
        int iM27313C1;
        String strConcat;
        int iM870A = c0497k.m870A();
        Charset charsetM27331z1 = m27331z1(iM870A);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        c0497k.m892k(bArr, 0, i12);
        if (i11 == 2) {
            strConcat = "image/" + C1443i.m2492l(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iM27313C1 = 2;
        } else {
            iM27313C1 = m27313C1(bArr, 0);
            String strM2492l = C1443i.m2492l(new String(bArr, 0, iM27313C1, StandardCharsets.ISO_8859_1));
            strConcat = strM2492l.indexOf(47) == -1 ? "image/".concat(strM2492l) : strM2492l;
        }
        int i13 = bArr[iM27313C1 + 1] & 255;
        int i14 = iM27313C1 + 2;
        int iM27312B1 = m27312B1(bArr, i14, iM870A);
        String str = new String(bArr, i14, iM27312B1 - i14, charsetM27331z1);
        int iM27330y1 = m27330y1(iM870A) + iM27312B1;
        return new C20736a(strConcat, str, i13, i12 <= iM27330y1 ? C0519d0.f1718f : Arrays.copyOfRange(bArr, iM27330y1, i12));
    }

    /* JADX INFO: renamed from: j1 */
    public static C20738c m27317j1(C0497K c0497k, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int i13 = c0497k.f1632b;
        int iM27313C1 = m27313C1(c0497k.f1631a, i13);
        String str = new String(c0497k.f1631a, i13, iM27313C1 - i13, StandardCharsets.ISO_8859_1);
        c0497k.m883N(iM27313C1 + 1);
        int iM894m = c0497k.m894m();
        int iM894m2 = c0497k.m894m();
        long jM872C = c0497k.m872C();
        if (jM872C == 4294967295L) {
            jM872C = -1;
        }
        long jM872C2 = c0497k.m872C();
        long j10 = jM872C2 == 4294967295L ? -1L : jM872C2;
        ArrayList arrayList = new ArrayList();
        int i14 = i13 + i10;
        while (c0497k.f1632b < i14) {
            AbstractC20743h abstractC20743hM27320m1 = m27320m1(i11, c0497k, z10, i12, aVar);
            if (abstractC20743hM27320m1 != null) {
                arrayList.add(abstractC20743hM27320m1);
            }
        }
        return new C20738c(str, iM894m, iM894m2, jM872C, j10, (AbstractC20743h[]) arrayList.toArray(new AbstractC20743h[0]));
    }

    /* JADX INFO: renamed from: k1 */
    public static C20739d m27318k1(C0497K c0497k, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int i13 = c0497k.f1632b;
        int iM27313C1 = m27313C1(c0497k.f1631a, i13);
        String str = new String(c0497k.f1631a, i13, iM27313C1 - i13, StandardCharsets.ISO_8859_1);
        c0497k.m883N(iM27313C1 + 1);
        int iM870A = c0497k.m870A();
        boolean z11 = (iM870A & 2) != 0;
        boolean z12 = (iM870A & 1) != 0;
        int iM870A2 = c0497k.m870A();
        String[] strArr = new String[iM870A2];
        for (int i14 = 0; i14 < iM870A2; i14++) {
            int i15 = c0497k.f1632b;
            int iM27313C2 = m27313C1(c0497k.f1631a, i15);
            strArr[i14] = new String(c0497k.f1631a, i15, iM27313C2 - i15, StandardCharsets.ISO_8859_1);
            c0497k.m883N(iM27313C2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i16 = i13 + i10;
        while (c0497k.f1632b < i16) {
            AbstractC20743h abstractC20743hM27320m1 = m27320m1(i11, c0497k, z10, i12, aVar);
            if (abstractC20743hM27320m1 != null) {
                arrayList.add(abstractC20743hM27320m1);
            }
        }
        return new C20739d(str, z11, z12, strArr, (AbstractC20743h[]) arrayList.toArray(new AbstractC20743h[0]));
    }

    /* JADX INFO: renamed from: l1 */
    public static C20740e m27319l1(int i10, C0497K c0497k) {
        if (i10 < 4) {
            return null;
        }
        int iM870A = c0497k.m870A();
        Charset charsetM27331z1 = m27331z1(iM870A);
        byte[] bArr = new byte[3];
        c0497k.m892k(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        c0497k.m892k(bArr2, 0, i11);
        int iM27312B1 = m27312B1(bArr2, 0, iM870A);
        String str2 = new String(bArr2, 0, iM27312B1, charsetM27331z1);
        int iM27330y1 = m27330y1(iM870A) + iM27312B1;
        return new C20740e(str, str2, m27324r1(bArr2, iM27330y1, m27312B1(bArr2, iM27330y1, iM870A), charsetM27331z1));
    }

    /* JADX WARN: Code duplicated, block: B:184:0x023a  */
    /* JADX WARN: Instruction removed from duplicated block: B:184:0x023a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [n4.h] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [C3.K] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [C3.K] */
    /* JADX WARN: Type inference failed for: r1v7, types: [C3.K] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: m1 */
    public static AbstractC20743h m27320m1(int i10, C0497K c0497k, boolean z10, int i11, a aVar) throws Throwable {
        int iM874E;
        ?? r10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        ?? r11;
        ?? r12;
        int i12;
        ?? r13;
        Throwable th2;
        ?? r14;
        ?? r15;
        ?? r16;
        Object c20737b;
        int i13 = i10;
        int iM870A = c0497k.m870A();
        int iM870A2 = c0497k.m870A();
        int iM870A3 = c0497k.m870A();
        int iM870A4 = i13 >= 3 ? c0497k.m870A() : 0;
        if (i13 == 4) {
            iM874E = c0497k.m874E();
            if (!z10) {
                iM874E = (((iM874E >> 24) & 255) << 21) | (iM874E & 255) | (((iM874E >> 8) & 255) << 7) | (((iM874E >> 16) & 255) << 14);
            }
        } else {
            iM874E = i13 == 3 ? c0497k.m874E() : c0497k.m873D();
        }
        int iM27314D1 = iM874E;
        int iM877H = i13 >= 3 ? c0497k.m877H() : 0;
        if (iM870A == 0 && iM870A2 == 0 && iM870A3 == 0 && iM870A4 == 0 && iM27314D1 == 0 && iM877H == 0) {
            c0497k.m883N(c0497k.f1633c);
            return null;
        }
        int i14 = c0497k.f1632b + iM27314D1;
        if (i14 > c0497k.f1633c) {
            C0550x.m1062g("Frame size exceeds remaining tag data");
            c0497k.m883N(c0497k.f1633c);
            return null;
        }
        if (aVar != null) {
            boolean zEvaluate = aVar.evaluate(i13, iM870A, iM870A2, iM870A3, iM870A4);
            i13 = i13;
            r10 = iM870A2;
            if (!zEvaluate) {
                c0497k.m883N(i14);
                return null;
            }
        } else {
            r10 = iM870A2;
        }
        if (i13 == 3) {
            boolean z16 = (iM877H & 128) != 0;
            boolean z17 = (iM877H & 64) != 0;
            z15 = false;
            z14 = (iM877H & 32) != 0;
            z13 = z16;
            z11 = z16;
            z12 = z17;
        } else if (i13 == 4) {
            boolean z18 = (iM877H & 64) != 0;
            boolean z19 = (iM877H & 8) != 0;
            boolean z20 = (iM877H & 4) != 0;
            boolean z21 = (iM877H & 2) != 0;
            boolean z22 = z20;
            z14 = z18;
            z11 = z19;
            z12 = z22;
            z13 = (iM877H & 1) != 0;
            z15 = z21;
        } else {
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
            z15 = false;
        }
        if (z11 || z12) {
            C0550x.m1062g("Skipping unsupported compressed or encrypted frame");
            c0497k.m883N(i14);
            return null;
        }
        if (z14) {
            iM27314D1--;
            c0497k.m884O(1);
        }
        if (z13) {
            iM27314D1 -= 4;
            c0497k.m884O(4);
        }
        if (z15) {
            iM27314D1 = m27314D1(iM27314D1, c0497k);
        }
        try {
            try {
                if (iM870A == 84 && r10 == 88 && iM870A3 == 88 && (i13 == 2 || iM870A4 == 88)) {
                    c20737b = m27327v1(iM27314D1, c0497k);
                } else if (iM870A == 84) {
                    c20737b = m27325t1(iM27314D1, c0497k, m27311A1(i13, iM870A, r10, iM870A3, iM870A4));
                } else if (iM870A == 87 && r10 == 88 && iM870A3 == 88 && (i13 == 2 || iM870A4 == 88)) {
                    c20737b = m27329x1(iM27314D1, c0497k);
                } else if (iM870A == 87) {
                    c20737b = m27328w1(iM27314D1, c0497k, m27311A1(i13, iM870A, r10, iM870A3, iM870A4));
                } else {
                    if (iM870A != 80 || r10 != 82 || iM870A3 != 73 || iM870A4 != 86) {
                        if (iM870A == 71 && r10 == 69 && iM870A3 == 79 && (iM870A4 == 66 || i13 == 2)) {
                            c20737b = m27321n1(iM27314D1, c0497k);
                        } else {
                            th2 = null;
                            try {
                                if (i13 != 2 ? iM870A == 65 && r10 == 80 && iM870A3 == 73 && iM870A4 == 67 : iM870A == 80 && r10 == 73 && iM870A3 == 67) {
                                    c20737b = m27316i1(c0497k, iM27314D1, i13);
                                } else {
                                    if (iM870A != 67 || r10 != 79 || iM870A3 != 77 || (iM870A4 != 77 && i13 != 2)) {
                                        if (iM870A == 67 && r10 == 72 && iM870A3 == 65 && iM870A4 == 80) {
                                            int i15 = iM27314D1;
                                            iM27314D1 = iM870A3;
                                            iM870A3 = i15;
                                            r16 = r10;
                                            i12 = iM870A4;
                                            try {
                                                c20737b = m27317j1(c0497k, iM870A3, i13, z10, i11, aVar);
                                                i13 = i10;
                                                r10 = c0497k;
                                            } catch (Exception | OutOfMemoryError e10) {
                                                e = e10;
                                                i13 = i10;
                                                r13 = c0497k;
                                                r12 = r16;
                                                r13.m883N(i14);
                                                r14 = th2;
                                                r15 = r12;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r11 = c0497k;
                                                r11.m883N(i14);
                                                throw th;
                                            }
                                        } else {
                                            int i16 = iM27314D1;
                                            iM27314D1 = iM870A3;
                                            iM870A3 = i16;
                                            r16 = r10;
                                            i12 = iM870A4;
                                            try {
                                                if (iM870A == 67 && r16 == 84 && iM27314D1 == 79 && i12 == 67) {
                                                    i13 = i10;
                                                    C0497K c0497k2 = c0497k;
                                                    c20737b = m27318k1(c0497k2, iM870A3, i13, z10, i11, aVar);
                                                    r10 = c0497k2;
                                                } else {
                                                    i13 = i10;
                                                    C0497K c0497k3 = c0497k;
                                                    if (iM870A == 77 && r16 == 76 && iM27314D1 == 76 && i12 == 84) {
                                                        c20737b = m27322o1(iM870A3, c0497k3);
                                                        r10 = c0497k3;
                                                    } else {
                                                        String strM27311A1 = m27311A1(i13, iM870A, r16 == true ? 1 : 0, iM27314D1, i12);
                                                        byte[] bArr = new byte[iM870A3];
                                                        c0497k3.m892k(bArr, 0, iM870A3);
                                                        c20737b = new C20737b(strM27311A1, bArr);
                                                        r10 = c0497k3;
                                                    }
                                                }
                                            } catch (Exception | OutOfMemoryError e11) {
                                                e = e11;
                                                r13 = r10;
                                                r12 = r16;
                                                r13.m883N(i14);
                                                r14 = th2;
                                                r15 = r12;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                r11 = r10;
                                                r11.m883N(i14);
                                                throw th;
                                            }
                                        }
                                        if (r14 == 0) {
                                            C0550x.m1063h("Failed to decode frame: id=" + m27311A1(i13, iM870A, r15, iM27314D1, i12) + ", frameSize=" + iM870A3, e);
                                        }
                                        return r14;
                                    }
                                    c20737b = m27319l1(iM27314D1, c0497k);
                                }
                                int i17 = iM27314D1;
                                iM27314D1 = iM870A3;
                                iM870A3 = i17;
                                r16 = r10;
                                i12 = iM870A4;
                                r10 = c0497k;
                            } catch (Exception | OutOfMemoryError e12) {
                                e = e12;
                                int i18 = iM27314D1;
                                iM27314D1 = iM870A3;
                                iM870A3 = i18;
                                r12 = r10;
                                i12 = iM870A4;
                                r13 = c0497k;
                            }
                        }
                        r10.m883N(i14);
                        r14 = c20737b;
                        e = th2;
                        r15 = r16;
                        if (r14 == 0) {
                            C0550x.m1063h("Failed to decode frame: id=" + m27311A1(i13, iM870A, r15, iM27314D1, i12) + ", frameSize=" + iM870A3, e);
                        }
                        return r14;
                    }
                    c20737b = m27323q1(iM27314D1, c0497k);
                }
                int i19 = iM27314D1;
                iM27314D1 = iM870A3;
                iM870A3 = i19;
                r16 = r10;
                i12 = iM870A4;
                r10 = c0497k;
                th2 = null;
                r10.m883N(i14);
                r14 = c20737b;
                e = th2;
                r15 = r16;
            } catch (Exception | OutOfMemoryError e13) {
                e = e13;
                int i20 = iM27314D1;
                iM27314D1 = iM870A3;
                iM870A3 = i20;
                r12 = r10;
                i12 = iM870A4;
                r13 = c0497k;
                th2 = null;
            }
            if (r14 == 0) {
                C0550x.m1063h("Failed to decode frame: id=" + m27311A1(i13, iM870A, r15, iM27314D1, i12) + ", frameSize=" + iM870A3, e);
            }
            return r14;
        } catch (Throwable th5) {
            th = th5;
            r11 = c0497k;
        }
    }

    /* JADX INFO: renamed from: n1 */
    public static C20741f m27321n1(int i10, C0497K c0497k) {
        int iM870A = c0497k.m870A();
        Charset charsetM27331z1 = m27331z1(iM870A);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c0497k.m892k(bArr, 0, i11);
        int iM27313C1 = m27313C1(bArr, 0);
        String strM32069n = C25700A.m32069n(new String(bArr, 0, iM27313C1, StandardCharsets.ISO_8859_1));
        int i12 = iM27313C1 + 1;
        int iM27312B1 = m27312B1(bArr, i12, iM870A);
        String strM27324r1 = m27324r1(bArr, i12, iM27312B1, charsetM27331z1);
        int iM27330y1 = m27330y1(iM870A) + iM27312B1;
        int iM27312B2 = m27312B1(bArr, iM27330y1, iM870A);
        String strM27324r2 = m27324r1(bArr, iM27330y1, iM27312B2, charsetM27331z1);
        int iM27330y2 = m27330y1(iM870A) + iM27312B2;
        return new C20741f(strM32069n, strM27324r1, strM27324r2, i11 <= iM27330y2 ? C0519d0.f1718f : Arrays.copyOfRange(bArr, iM27330y2, i11));
    }

    /* JADX INFO: renamed from: o1 */
    public static C20746k m27322o1(int i10, C0497K c0497k) {
        int iM877H = c0497k.m877H();
        int iM873D = c0497k.m873D();
        int iM873D2 = c0497k.m873D();
        int iM870A = c0497k.m870A();
        int iM870A2 = c0497k.m870A();
        C0495I c0495i = new C0495I();
        c0495i.m859k(c0497k);
        int i11 = ((i10 - 10) * 8) / (iM870A + iM870A2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iM855g = c0495i.m855g(iM870A);
            int iM855g2 = c0495i.m855g(iM870A2);
            iArr[i12] = iM855g;
            iArr2[i12] = iM855g2;
        }
        return new C20746k(iM877H, iM873D, iM873D2, iArr, iArr2);
    }

    /* JADX INFO: renamed from: q1 */
    public static C20747l m27323q1(int i10, C0497K c0497k) {
        byte[] bArr = new byte[i10];
        c0497k.m892k(bArr, 0, i10);
        int iM27313C1 = m27313C1(bArr, 0);
        String str = new String(bArr, 0, iM27313C1, StandardCharsets.ISO_8859_1);
        int i11 = iM27313C1 + 1;
        return new C20747l(str, i10 <= i11 ? C0519d0.f1718f : Arrays.copyOfRange(bArr, i11, i10));
    }

    /* JADX INFO: renamed from: r1 */
    public static String m27324r1(byte[] bArr, int i10, int i11, Charset charset) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, charset);
    }

    /* JADX INFO: renamed from: t1 */
    public static C20748m m27325t1(int i10, C0497K c0497k, String str) {
        if (i10 < 1) {
            return null;
        }
        int iM870A = c0497k.m870A();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c0497k.m892k(bArr, 0, i11);
        return new C20748m(str, null, m27326u1(bArr, iM870A, 0));
    }

    /* JADX INFO: renamed from: u1 */
    public static C6809l0 m27326u1(byte[] bArr, int i10, int i11) {
        if (i11 >= bArr.length) {
            return AbstractC6765E.m9119E("");
        }
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        int iM27312B1 = m27312B1(bArr, i11, i10);
        while (i11 < iM27312B1) {
            aVar.m9111c(new String(bArr, i11, iM27312B1 - i11, m27331z1(i10)));
            i11 = m27330y1(i10) + iM27312B1;
            iM27312B1 = m27312B1(bArr, i11, i10);
        }
        C6809l0 c6809l0M9128g = aVar.m9128g();
        return c6809l0M9128g.isEmpty() ? AbstractC6765E.m9119E("") : c6809l0M9128g;
    }

    /* JADX INFO: renamed from: v1 */
    public static C20748m m27327v1(int i10, C0497K c0497k) {
        if (i10 < 1) {
            return null;
        }
        int iM870A = c0497k.m870A();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c0497k.m892k(bArr, 0, i11);
        int iM27312B1 = m27312B1(bArr, 0, iM870A);
        return new C20748m(MetadataItem.ID_TYPE_ID3_USER_TEXT, new String(bArr, 0, iM27312B1, m27331z1(iM870A)), m27326u1(bArr, iM870A, m27330y1(iM870A) + iM27312B1));
    }

    /* JADX INFO: renamed from: w1 */
    public static C20749n m27328w1(int i10, C0497K c0497k, String str) {
        byte[] bArr = new byte[i10];
        c0497k.m892k(bArr, 0, i10);
        return new C20749n(str, null, new String(bArr, 0, m27313C1(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    /* JADX INFO: renamed from: x1 */
    public static C20749n m27329x1(int i10, C0497K c0497k) {
        if (i10 < 1) {
            return null;
        }
        int iM870A = c0497k.m870A();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        c0497k.m892k(bArr, 0, i11);
        int iM27312B1 = m27312B1(bArr, 0, iM870A);
        String str = new String(bArr, 0, iM27312B1, m27331z1(iM870A));
        int iM27330y1 = m27330y1(iM870A) + iM27312B1;
        return new C20749n(MetadataItem.ID_TYPE_ID3_USER_URL, str, m27324r1(bArr, iM27330y1, m27313C1(bArr, iM27330y1), StandardCharsets.ISO_8859_1));
    }

    /* JADX INFO: renamed from: y1 */
    public static int m27330y1(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    /* JADX INFO: renamed from: z1 */
    public static Charset m27331z1(int i10) {
        if (i10 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i10 != 2) {
            return i10 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: K0 */
    public final C25747z mo24105K0(C19090a c19090a, ByteBuffer byteBuffer) {
        return m27332h1(byteBuffer.limit(), byteBuffer.array());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5 A[SYNTHETIC] */
    /* JADX INFO: renamed from: h1 */
    public final C25747z m27332h1(int i10, byte[] bArr) throws Throwable {
        boolean z10;
        b bVar;
        int i11;
        int i12;
        boolean z11;
        int iM27314D1;
        AbstractC20743h abstractC20743hM27320m1;
        ArrayList arrayList = new ArrayList();
        C0497K c0497k = new C0497K(bArr, i10);
        boolean z12 = false;
        if (c0497k.m885a() < 10) {
            C0550x.m1062g("Data too short to be an ID3 tag");
        } else {
            int iM873D = c0497k.m873D();
            if (iM873D == 4801587) {
                int iM870A = c0497k.m870A();
                c0497k.m884O(1);
                int iM870A2 = c0497k.m870A();
                int iM907z = c0497k.m907z();
                if (iM870A != 2) {
                    if (iM870A == 3) {
                        if ((iM870A2 & 64) != 0) {
                            int iM894m = c0497k.m894m();
                            c0497k.m884O(iM894m);
                            iM907z -= iM894m + 4;
                        }
                    } else if (iM870A == 4) {
                        if ((iM870A2 & 64) != 0) {
                            int iM907z2 = c0497k.m907z();
                            c0497k.m884O(iM907z2 - 4);
                            iM907z -= iM907z2;
                        }
                        if ((iM870A2 & 16) != 0) {
                            iM907z -= 10;
                        }
                    } else {
                        C0051f.m134f(iM870A, "Skipped ID3 tag with unsupported majorVersion=");
                    }
                    if (iM870A < 4) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    bVar = new b(iM870A, z10, iM907z);
                } else if ((iM870A2 & 64) != 0) {
                    C0550x.m1062g("Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iM870A < 4 || (iM870A2 & 128) == 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    bVar = new b(iM870A, z10, iM907z);
                }
                if (bVar == null) {
                    return null;
                }
                int i13 = c0497k.f1632b;
                i11 = bVar.f67361a;
                i12 = i11 == 2 ? 6 : 10;
                z11 = bVar.f67362b;
                iM27314D1 = bVar.f67363c;
                if (z11) {
                    iM27314D1 = m27314D1(iM27314D1, c0497k);
                }
                c0497k.m882M(i13 + iM27314D1);
                if (!m27315E1(c0497k, i11, i12, false)) {
                    if (i11 == 4 || !m27315E1(c0497k, 4, i12, true)) {
                        C0051f.m134f(i11, "Failed to validate ID3 tag with majorVersion=");
                        return null;
                    }
                    z12 = true;
                }
                while (c0497k.m885a() >= i12) {
                    abstractC20743hM27320m1 = m27320m1(i11, c0497k, z12, i12, this.f67360b);
                    if (abstractC20743hM27320m1 != null) {
                        arrayList.add(abstractC20743hM27320m1);
                    }
                }
                return new C25747z(arrayList);
            }
            C0550x.m1062g("Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iM873D))));
        }
        bVar = null;
        if (bVar == null) {
            return null;
        }
        int i14 = c0497k.f1632b;
        i11 = bVar.f67361a;
        if (i11 == 2) {
        }
        z11 = bVar.f67362b;
        iM27314D1 = bVar.f67363c;
        if (z11) {
            iM27314D1 = m27314D1(iM27314D1, c0497k);
        }
        c0497k.m882M(i14 + iM27314D1);
        if (!m27315E1(c0497k, i11, i12, false)) {
            if (i11 == 4) {
            }
            C0051f.m134f(i11, "Failed to validate ID3 tag with majorVersion=");
            return null;
        }
        while (c0497k.m885a() >= i12) {
            abstractC20743hM27320m1 = m27320m1(i11, c0497k, z12, i12, this.f67360b);
            if (abstractC20743hM27320m1 != null) {
                arrayList.add(abstractC20743hM27320m1);
            }
        }
        return new C25747z(arrayList);
    }
}
