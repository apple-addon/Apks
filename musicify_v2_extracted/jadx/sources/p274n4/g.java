package p274n4;

import C3.C1005x;
import C3.I;
import C3.K;
import C3.d0;
import Fi.i;
import G3.f;
import Uf.E;
import Uf.l0;
import com.apple.android.music.playback.player.metadata.MetadataItem;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p082de.AbstractC4927f;
import p509z3.A;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC4927f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f65703c = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f65704b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean evaluate(int i10, int i11, int i12, int i13, int i14);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f65705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f65706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f65707c;

        public b(int i10, boolean z10, int i11) {
            this.f65705a = i10;
            this.f65706b = z10;
            this.f65707c = i11;
        }
    }

    public g(a aVar) {
        super(19);
        this.f65704b = aVar;
    }

    public static String A1(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    public static int B1(byte[] bArr, int i10, int i11) {
        int iC1 = C1(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iC1;
        }
        while (iC1 < bArr.length - 1) {
            if ((iC1 - i10) % 2 == 0 && bArr[iC1 + 1] == 0) {
                return iC1;
            }
            iC1 = C1(bArr, iC1 + 1);
        }
        return bArr.length;
    }

    public static int C1(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    public static int D1(int i10, K k10) {
        byte[] bArr = k10.f1638a;
        int i11 = k10.f1639b;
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
    public static boolean E1(K k10, int i10, int i11, boolean z10) {
        int iD;
        long jD;
        int iH;
        int i12;
        int i13 = k10.f1639b;
        while (true) {
            try {
                boolean z11 = true;
                if (k10.a() < i11) {
                    k10.N(i13);
                    return true;
                }
                if (i10 >= 3) {
                    iD = k10.m();
                    jD = k10.C();
                    iH = k10.H();
                } else {
                    iD = k10.D();
                    jD = k10.D();
                    iH = 0;
                }
                if (iD == 0 && jD == 0 && iH == 0) {
                    k10.N(i13);
                    return true;
                }
                if (i10 == 4 && !z10) {
                    if ((8421504 & jD) != 0) {
                        k10.N(i13);
                        return false;
                    }
                    jD = (((jD >> 24) & 255) << 21) | (jD & 255) | (((jD >> 8) & 255) << 7) | (((jD >> 16) & 255) << 14);
                }
                if (i10 == 4) {
                    i12 = (iH & 64) != 0 ? 1 : 0;
                    if ((iH & 1) == 0) {
                        z11 = false;
                    }
                } else if (i10 == 3) {
                    i12 = (iH & 32) != 0 ? 1 : 0;
                    if ((iH & 128) == 0) {
                        z11 = false;
                    }
                } else {
                    i12 = 0;
                    z11 = false;
                }
                if (z11) {
                    i12 += 4;
                }
                if (jD < i12) {
                    k10.N(i13);
                    return false;
                }
                if (k10.a() < jD) {
                    k10.N(i13);
                    return false;
                }
                k10.O((int) jD);
            } catch (Throwable th2) {
                k10.N(i13);
                throw th2;
            }
        }
    }

    public static p274n4.a i1(K k10, int i10, int i11) {
        int iC1;
        String strConcat;
        int iA = k10.A();
        Charset charsetZ1 = z1(iA);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        k10.k(bArr, 0, i12);
        if (i11 == 2) {
            strConcat = "image/" + i.l(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iC1 = 2;
        } else {
            iC1 = C1(bArr, 0);
            String strL = i.l(new String(bArr, 0, iC1, StandardCharsets.ISO_8859_1));
            strConcat = strL.indexOf(47) == -1 ? "image/".concat(strL) : strL;
        }
        int i13 = bArr[iC1 + 1] & 255;
        int i14 = iC1 + 2;
        int iB1 = B1(bArr, i14, iA);
        String str = new String(bArr, i14, iB1 - i14, charsetZ1);
        int iY1 = y1(iA) + iB1;
        return new p274n4.a(strConcat, str, i13, i12 <= iY1 ? d0.f1725f : Arrays.copyOfRange(bArr, iY1, i12));
    }

    public static c j1(K k10, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int i13 = k10.f1639b;
        int iC1 = C1(k10.f1638a, i13);
        String str = new String(k10.f1638a, i13, iC1 - i13, StandardCharsets.ISO_8859_1);
        k10.N(iC1 + 1);
        int iM = k10.m();
        int iM2 = k10.m();
        long jC = k10.C();
        if (jC == 4294967295L) {
            jC = -1;
        }
        long jC2 = k10.C();
        long j10 = jC2 == 4294967295L ? -1L : jC2;
        ArrayList arrayList = new ArrayList();
        int i14 = i13 + i10;
        while (k10.f1639b < i14) {
            h hVarM1 = m1(i11, k10, z10, i12, aVar);
            if (hVarM1 != null) {
                arrayList.add(hVarM1);
            }
        }
        return new c(str, iM, iM2, jC, j10, (h[]) arrayList.toArray(new h[0]));
    }

    public static d k1(K k10, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int i13 = k10.f1639b;
        int iC1 = C1(k10.f1638a, i13);
        String str = new String(k10.f1638a, i13, iC1 - i13, StandardCharsets.ISO_8859_1);
        k10.N(iC1 + 1);
        int iA = k10.A();
        boolean z11 = (iA & 2) != 0;
        boolean z12 = (iA & 1) != 0;
        int iA2 = k10.A();
        String[] strArr = new String[iA2];
        for (int i14 = 0; i14 < iA2; i14++) {
            int i15 = k10.f1639b;
            int iC2 = C1(k10.f1638a, i15);
            strArr[i14] = new String(k10.f1638a, i15, iC2 - i15, StandardCharsets.ISO_8859_1);
            k10.N(iC2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i16 = i13 + i10;
        while (k10.f1639b < i16) {
            h hVarM1 = m1(i11, k10, z10, i12, aVar);
            if (hVarM1 != null) {
                arrayList.add(hVarM1);
            }
        }
        return new d(str, z11, z12, strArr, (h[]) arrayList.toArray(new h[0]));
    }

    public static e l1(int i10, K k10) {
        if (i10 < 4) {
            return null;
        }
        int iA = k10.A();
        Charset charsetZ1 = z1(iA);
        byte[] bArr = new byte[3];
        k10.k(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        k10.k(bArr2, 0, i11);
        int iB1 = B1(bArr2, 0, iA);
        String str2 = new String(bArr2, 0, iB1, charsetZ1);
        int iY1 = y1(iA) + iB1;
        return new e(str, str2, r1(bArr2, iY1, B1(bArr2, iY1, iA), charsetZ1));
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
    public static h m1(int i10, K k10, boolean z10, int i11, a aVar) throws Throwable {
        int iE;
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
        Object bVar;
        int i13 = i10;
        int iA = k10.A();
        int iA2 = k10.A();
        int iA3 = k10.A();
        int iA4 = i13 >= 3 ? k10.A() : 0;
        if (i13 == 4) {
            iE = k10.E();
            if (!z10) {
                iE = (((iE >> 24) & 255) << 21) | (iE & 255) | (((iE >> 8) & 255) << 7) | (((iE >> 16) & 255) << 14);
            }
        } else {
            iE = i13 == 3 ? k10.E() : k10.D();
        }
        int iD1 = iE;
        int iH = i13 >= 3 ? k10.H() : 0;
        if (iA == 0 && iA2 == 0 && iA3 == 0 && iA4 == 0 && iD1 == 0 && iH == 0) {
            k10.N(k10.f1640c);
            return null;
        }
        int i14 = k10.f1639b + iD1;
        if (i14 > k10.f1640c) {
            C1005x.g("Frame size exceeds remaining tag data");
            k10.N(k10.f1640c);
            return null;
        }
        if (aVar != null) {
            boolean zEvaluate = aVar.evaluate(i13, iA, iA2, iA3, iA4);
            i13 = i13;
            r10 = iA2;
            if (!zEvaluate) {
                k10.N(i14);
                return null;
            }
        } else {
            r10 = iA2;
        }
        if (i13 == 3) {
            boolean z16 = (iH & 128) != 0;
            boolean z17 = (iH & 64) != 0;
            z15 = false;
            z14 = (iH & 32) != 0;
            z13 = z16;
            z11 = z16;
            z12 = z17;
        } else if (i13 == 4) {
            boolean z18 = (iH & 64) != 0;
            boolean z19 = (iH & 8) != 0;
            boolean z20 = (iH & 4) != 0;
            boolean z21 = (iH & 2) != 0;
            boolean z22 = z20;
            z14 = z18;
            z11 = z19;
            z12 = z22;
            z13 = (iH & 1) != 0;
            z15 = z21;
        } else {
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
            z15 = false;
        }
        if (z11 || z12) {
            C1005x.g("Skipping unsupported compressed or encrypted frame");
            k10.N(i14);
            return null;
        }
        if (z14) {
            iD1--;
            k10.O(1);
        }
        if (z13) {
            iD1 -= 4;
            k10.O(4);
        }
        if (z15) {
            iD1 = D1(iD1, k10);
        }
        try {
            try {
                if (iA == 84 && r10 == 88 && iA3 == 88 && (i13 == 2 || iA4 == 88)) {
                    bVar = v1(iD1, k10);
                } else if (iA == 84) {
                    bVar = t1(iD1, k10, A1(i13, iA, r10, iA3, iA4));
                } else if (iA == 87 && r10 == 88 && iA3 == 88 && (i13 == 2 || iA4 == 88)) {
                    bVar = x1(iD1, k10);
                } else if (iA == 87) {
                    bVar = w1(iD1, k10, A1(i13, iA, r10, iA3, iA4));
                } else {
                    if (iA != 80 || r10 != 82 || iA3 != 73 || iA4 != 86) {
                        if (iA == 71 && r10 == 69 && iA3 == 79 && (iA4 == 66 || i13 == 2)) {
                            bVar = n1(iD1, k10);
                        } else {
                            th2 = null;
                            try {
                                if (i13 != 2 ? iA == 65 && r10 == 80 && iA3 == 73 && iA4 == 67 : iA == 80 && r10 == 73 && iA3 == 67) {
                                    bVar = i1(k10, iD1, i13);
                                } else {
                                    if (iA != 67 || r10 != 79 || iA3 != 77 || (iA4 != 77 && i13 != 2)) {
                                        if (iA == 67 && r10 == 72 && iA3 == 65 && iA4 == 80) {
                                            int i15 = iD1;
                                            iD1 = iA3;
                                            iA3 = i15;
                                            r16 = r10;
                                            i12 = iA4;
                                            try {
                                                bVar = j1(k10, iA3, i13, z10, i11, aVar);
                                                i13 = i10;
                                                r10 = k10;
                                            } catch (Exception | OutOfMemoryError e10) {
                                                e = e10;
                                                i13 = i10;
                                                r13 = k10;
                                                r12 = r16;
                                                r13.N(i14);
                                                r14 = th2;
                                                r15 = r12;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r11 = k10;
                                                r11.N(i14);
                                                throw th;
                                            }
                                        } else {
                                            int i16 = iD1;
                                            iD1 = iA3;
                                            iA3 = i16;
                                            r16 = r10;
                                            i12 = iA4;
                                            try {
                                                if (iA == 67 && r16 == 84 && iD1 == 79 && i12 == 67) {
                                                    i13 = i10;
                                                    K k11 = k10;
                                                    bVar = k1(k11, iA3, i13, z10, i11, aVar);
                                                    r10 = k11;
                                                } else {
                                                    i13 = i10;
                                                    K k12 = k10;
                                                    if (iA == 77 && r16 == 76 && iD1 == 76 && i12 == 84) {
                                                        bVar = o1(iA3, k12);
                                                        r10 = k12;
                                                    } else {
                                                        String strA1 = A1(i13, iA, r16 == true ? 1 : 0, iD1, i12);
                                                        byte[] bArr = new byte[iA3];
                                                        k12.k(bArr, 0, iA3);
                                                        bVar = new p274n4.b(strA1, bArr);
                                                        r10 = k12;
                                                    }
                                                }
                                            } catch (Exception | OutOfMemoryError e11) {
                                                e = e11;
                                                r13 = r10;
                                                r12 = r16;
                                                r13.N(i14);
                                                r14 = th2;
                                                r15 = r12;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                r11 = r10;
                                                r11.N(i14);
                                                throw th;
                                            }
                                        }
                                        if (r14 == 0) {
                                            C1005x.h("Failed to decode frame: id=" + A1(i13, iA, r15, iD1, i12) + ", frameSize=" + iA3, e);
                                        }
                                        return r14;
                                    }
                                    bVar = l1(iD1, k10);
                                }
                                int i17 = iD1;
                                iD1 = iA3;
                                iA3 = i17;
                                r16 = r10;
                                i12 = iA4;
                                r10 = k10;
                            } catch (Exception | OutOfMemoryError e12) {
                                e = e12;
                                int i18 = iD1;
                                iD1 = iA3;
                                iA3 = i18;
                                r12 = r10;
                                i12 = iA4;
                                r13 = k10;
                            }
                        }
                        r10.N(i14);
                        r14 = bVar;
                        e = th2;
                        r15 = r16;
                        if (r14 == 0) {
                            C1005x.h("Failed to decode frame: id=" + A1(i13, iA, r15, iD1, i12) + ", frameSize=" + iA3, e);
                        }
                        return r14;
                    }
                    bVar = q1(iD1, k10);
                }
                int i19 = iD1;
                iD1 = iA3;
                iA3 = i19;
                r16 = r10;
                i12 = iA4;
                r10 = k10;
                th2 = null;
                r10.N(i14);
                r14 = bVar;
                e = th2;
                r15 = r16;
            } catch (Exception | OutOfMemoryError e13) {
                e = e13;
                int i20 = iD1;
                iD1 = iA3;
                iA3 = i20;
                r12 = r10;
                i12 = iA4;
                r13 = k10;
                th2 = null;
            }
            if (r14 == 0) {
                C1005x.h("Failed to decode frame: id=" + A1(i13, iA, r15, iD1, i12) + ", frameSize=" + iA3, e);
            }
            return r14;
        } catch (Throwable th5) {
            th = th5;
            r11 = k10;
        }
    }

    public static f n1(int i10, K k10) {
        int iA = k10.A();
        Charset charsetZ1 = z1(iA);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        k10.k(bArr, 0, i11);
        int iC1 = C1(bArr, 0);
        String strN = A.n(new String(bArr, 0, iC1, StandardCharsets.ISO_8859_1));
        int i12 = iC1 + 1;
        int iB1 = B1(bArr, i12, iA);
        String strR1 = r1(bArr, i12, iB1, charsetZ1);
        int iY1 = y1(iA) + iB1;
        int iB2 = B1(bArr, iY1, iA);
        String strR2 = r1(bArr, iY1, iB2, charsetZ1);
        int iY2 = y1(iA) + iB2;
        return new f(strN, strR1, strR2, i11 <= iY2 ? d0.f1725f : Arrays.copyOfRange(bArr, iY2, i11));
    }

    public static k o1(int i10, K k10) {
        int iH = k10.H();
        int iD = k10.D();
        int iD2 = k10.D();
        int iA = k10.A();
        int iA2 = k10.A();
        I i11 = new I();
        i11.k(k10);
        int i12 = ((i10 - 10) * 8) / (iA + iA2);
        int[] iArr = new int[i12];
        int[] iArr2 = new int[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            int iG = i11.g(iA);
            int iG2 = i11.g(iA2);
            iArr[i13] = iG;
            iArr2[i13] = iG2;
        }
        return new k(iH, iD, iD2, iArr, iArr2);
    }

    public static l q1(int i10, K k10) {
        byte[] bArr = new byte[i10];
        k10.k(bArr, 0, i10);
        int iC1 = C1(bArr, 0);
        String str = new String(bArr, 0, iC1, StandardCharsets.ISO_8859_1);
        int i11 = iC1 + 1;
        return new l(str, i10 <= i11 ? d0.f1725f : Arrays.copyOfRange(bArr, i11, i10));
    }

    public static String r1(byte[] bArr, int i10, int i11, Charset charset) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, charset);
    }

    public static m t1(int i10, K k10, String str) {
        if (i10 < 1) {
            return null;
        }
        int iA = k10.A();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        k10.k(bArr, 0, i11);
        return new m(str, null, u1(bArr, iA, 0));
    }

    public static l0 u1(byte[] bArr, int i10, int i11) {
        if (i11 >= bArr.length) {
            return E.E("");
        }
        E.b bVar = E.f22670b;
        E.a aVar = new E.a();
        int iB1 = B1(bArr, i11, i10);
        while (i11 < iB1) {
            aVar.c(new String(bArr, i11, iB1 - i11, z1(i10)));
            i11 = y1(i10) + iB1;
            iB1 = B1(bArr, i11, i10);
        }
        l0 l0VarG = aVar.g();
        return l0VarG.isEmpty() ? E.E("") : l0VarG;
    }

    public static m v1(int i10, K k10) {
        if (i10 < 1) {
            return null;
        }
        int iA = k10.A();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        k10.k(bArr, 0, i11);
        int iB1 = B1(bArr, 0, iA);
        return new m(MetadataItem.ID_TYPE_ID3_USER_TEXT, new String(bArr, 0, iB1, z1(iA)), u1(bArr, iA, y1(iA) + iB1));
    }

    public static n w1(int i10, K k10, String str) {
        byte[] bArr = new byte[i10];
        k10.k(bArr, 0, i10);
        return new n(str, null, new String(bArr, 0, C1(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    public static n x1(int i10, K k10) {
        if (i10 < 1) {
            return null;
        }
        int iA = k10.A();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        k10.k(bArr, 0, i11);
        int iB1 = B1(bArr, 0, iA);
        String str = new String(bArr, 0, iB1, z1(iA));
        int iY1 = y1(iA) + iB1;
        return new n(MetadataItem.ID_TYPE_ID3_USER_URL, str, r1(bArr, iY1, C1(bArr, iY1), StandardCharsets.ISO_8859_1));
    }

    public static int y1(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    public static Charset z1(int i10) {
        if (i10 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i10 != 2) {
            return i10 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    @Override // p082de.AbstractC4927f
    public final z K0(p176i4.a aVar, ByteBuffer byteBuffer) {
        return h1(byteBuffer.limit(), byteBuffer.array());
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
    public final z h1(int i10, byte[] bArr) throws Throwable {
        boolean z10;
        b bVar;
        int i11;
        int i12;
        boolean z11;
        int iD1;
        h hVarM1;
        ArrayList arrayList = new ArrayList();
        K k10 = new K(bArr, i10);
        boolean z12 = false;
        if (k10.a() < 10) {
            C1005x.g("Data too short to be an ID3 tag");
        } else {
            int iD = k10.D();
            if (iD == 4801587) {
                int iA = k10.A();
                k10.O(1);
                int iA2 = k10.A();
                int iZ = k10.z();
                if (iA != 2) {
                    if (iA == 3) {
                        if ((iA2 & 64) != 0) {
                            int iM = k10.m();
                            k10.O(iM);
                            iZ -= iM + 4;
                        }
                    } else if (iA == 4) {
                        if ((iA2 & 64) != 0) {
                            int iZ2 = k10.z();
                            k10.O(iZ2 - 4);
                            iZ -= iZ2;
                        }
                        if ((iA2 & 16) != 0) {
                            iZ -= 10;
                        }
                    } else {
                        A3.f.f(iA, "Skipped ID3 tag with unsupported majorVersion=");
                    }
                    if (iA < 4) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    bVar = new b(iA, z10, iZ);
                } else if ((iA2 & 64) != 0) {
                    C1005x.g("Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iA < 4 || (iA2 & 128) == 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    bVar = new b(iA, z10, iZ);
                }
                if (bVar == null) {
                    return null;
                }
                int i13 = k10.f1639b;
                i11 = bVar.f65705a;
                i12 = i11 == 2 ? 6 : 10;
                z11 = bVar.f65706b;
                iD1 = bVar.f65707c;
                if (z11) {
                    iD1 = D1(iD1, k10);
                }
                k10.M(i13 + iD1);
                if (!E1(k10, i11, i12, false)) {
                    if (i11 == 4 || !E1(k10, 4, i12, true)) {
                        A3.f.f(i11, "Failed to validate ID3 tag with majorVersion=");
                        return null;
                    }
                    z12 = true;
                }
                while (k10.a() >= i12) {
                    hVarM1 = m1(i11, k10, z12, i12, this.f65704b);
                    if (hVarM1 != null) {
                        arrayList.add(hVarM1);
                    }
                }
                return new z(arrayList);
            }
            C1005x.g("Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iD))));
        }
        bVar = null;
        if (bVar == null) {
            return null;
        }
        int i14 = k10.f1639b;
        i11 = bVar.f65705a;
        if (i11 == 2) {
        }
        z11 = bVar.f65706b;
        iD1 = bVar.f65707c;
        if (z11) {
            iD1 = D1(iD1, k10);
        }
        k10.M(i14 + iD1);
        if (!E1(k10, i11, i12, false)) {
            if (i11 == 4) {
            }
            A3.f.f(i11, "Failed to validate ID3 tag with majorVersion=");
            return null;
        }
        while (k10.a() >= i12) {
            hVarM1 = m1(i11, k10, z12, i12, this.f65704b);
            if (hVarM1 != null) {
                arrayList.add(hVarM1);
            }
        }
        return new z(arrayList);
    }
}
