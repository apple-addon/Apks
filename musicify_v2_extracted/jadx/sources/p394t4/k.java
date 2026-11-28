package p394t4;

import C3.K;
import Z3.InterfaceC2807o;
import Z3.J;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f76019a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean a(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z10) {
            return true;
        }
        int[] iArr = f76019a;
        for (int i11 = 0; i11 < 29; i11++) {
            if (iArr[i11] == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0165  */
    /* JADX WARN: Code duplicated, block: B:103:0x0168  */
    /* JADX WARN: Code duplicated, block: B:105:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x016e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0171  */
    /* JADX WARN: Code duplicated, block: B:110:0x0174 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Multi-variable type inference failed */
    public static J b(InterfaceC2807o interfaceC2807o, boolean z10, boolean z11) throws IOException {
        J j10;
        int i10;
        int i11;
        int i12;
        long j11;
        int i13;
        int[] iArr;
        long length = interfaceC2807o.getLength();
        long j12 = -1;
        int i14 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j13 = 4096;
        if (i14 != 0 && length <= 4096) {
            j13 = length;
        }
        int i15 = (int) j13;
        K k10 = new K(64);
        int i16 = 0;
        int i17 = 0;
        boolean z12 = false;
        while (true) {
            if (i17 < i15) {
                k10.K(8);
                if (interfaceC2807o.peekFully(k10.f1638a, i16, 8, true)) {
                    long jC = k10.C();
                    int iM = k10.m();
                    if (jC == 1) {
                        j12 = j12;
                        interfaceC2807o.peekFully(k10.f1638a, 8, 8);
                        i11 = 16;
                        k10.M(16);
                        jC = k10.u();
                        i17 = i17;
                    } else {
                        j12 = j12;
                        if (jC == 0) {
                            long length2 = interfaceC2807o.getLength();
                            if (length2 != j12) {
                                jC = (length2 - interfaceC2807o.getPeekPosition()) + ((long) 8);
                            }
                        }
                        i11 = 8;
                    }
                    long j14 = jC;
                    j10 = null;
                    long j15 = i11;
                    if (j14 < j15) {
                        if (iM != 1718773093 || i11 != 8) {
                            return new a(iM, j14, i11);
                        }
                        j14 = j15;
                    }
                    int i18 = i17 + i11;
                    if (iM == 1836019574 || iM == 1970628964) {
                        i15 += (int) j14;
                        i12 = i14;
                        if (i14 != 0 && i15 > length) {
                            i15 = (int) length;
                        }
                        if (iM == 1836019574) {
                            i17 = i18;
                            i14 = i12;
                            i16 = 0;
                        }
                    } else {
                        i12 = i14;
                    }
                    if (iM == 1953653099 || iM == 1835297121 || iM == 1835626086) {
                        j11 = length;
                        i13 = 0;
                        i17 = i18;
                    } else if (iM == 1836019558 || iM == 1836475768) {
                        i10 = 1;
                    } else {
                        if (iM == 1835295092) {
                            z12 = true;
                        }
                        if (iM != 1937007212 || j14 <= 1000000) {
                            j11 = length;
                            if ((((long) i18) + j14) - j15 < i15) {
                                int i19 = (int) (j14 - j15);
                                i17 = i18 + i19;
                                if (iM != 1718909296) {
                                    i13 = 0;
                                    if (i19 != 0) {
                                        interfaceC2807o.advancePeekPosition(i19);
                                    }
                                } else {
                                    if (i19 < 8) {
                                        return new a(iM, i19, 8);
                                    }
                                    k10.K(i19);
                                    i13 = 0;
                                    interfaceC2807o.peekFully(k10.f1638a, 0, i19);
                                    int iM2 = k10.m();
                                    if (a(iM2, z11)) {
                                        z12 = true;
                                    }
                                    k10.O(4);
                                    int iA = k10.a() / 4;
                                    if (z12 || iA <= 0) {
                                        iArr = j10;
                                    } else {
                                        iArr = new int[iA];
                                        for (int i20 = 0; i20 < iA; i20++) {
                                            int iM3 = k10.m();
                                            iArr[i20] = iM3;
                                            if (a(iM3, z11)) {
                                                z12 = true;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z12) {
                                        return new p(iM2, iArr);
                                    }
                                }
                            }
                        }
                        i10 = 0;
                    }
                    i16 = i13;
                    i14 = i12;
                    length = j11;
                }
                if (!z12) {
                    return h.f76008a;
                }
                if (z10 != i10) {
                    return i10 != 0 ? e.f75966b : e.f75967c;
                }
                return j10;
            }
            j10 = null;
            i10 = i16;
            if (!z12) {
                return h.f76008a;
            }
            if (z10 != i10) {
                if (i10 != 0) {
                }
            }
            return j10;
        }
    }
}
