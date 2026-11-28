package p877t4;

import com.google.android.exoplayer2.extractor.mp4.Atom;
import java.io.IOException;
import p047C3.C0497K;
import p521Z3.InterfaceC8180J;
import p521Z3.InterfaceC8201o;

/* JADX INFO: renamed from: t4.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23276k {

    /* JADX INFO: renamed from: a */
    public static final int[] f77761a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* JADX INFO: renamed from: a */
    public static boolean m29591a(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z10) {
            return true;
        }
        int[] iArr = f77761a;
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
    /* JADX INFO: renamed from: b */
    public static InterfaceC8180J m29592b(InterfaceC8201o interfaceC8201o, boolean z10, boolean z11) throws IOException {
        InterfaceC8180J interfaceC8180J;
        int i10;
        int i11;
        int i12;
        long j10;
        int i13;
        int[] iArr;
        long length = interfaceC8201o.getLength();
        long j11 = -1;
        int i14 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j12 = 4096;
        if (i14 != 0 && length <= 4096) {
            j12 = length;
        }
        int i15 = (int) j12;
        C0497K c0497k = new C0497K(64);
        int i16 = 0;
        int i17 = 0;
        boolean z12 = false;
        while (true) {
            if (i17 < i15) {
                c0497k.m880K(8);
                if (interfaceC8201o.peekFully(c0497k.f1631a, i16, 8, true)) {
                    long jM872C = c0497k.m872C();
                    int iM894m = c0497k.m894m();
                    if (jM872C == 1) {
                        j11 = j11;
                        interfaceC8201o.peekFully(c0497k.f1631a, 8, 8);
                        i11 = 16;
                        c0497k.m882M(16);
                        jM872C = c0497k.m902u();
                        i17 = i17;
                    } else {
                        j11 = j11;
                        if (jM872C == 0) {
                            long length2 = interfaceC8201o.getLength();
                            if (length2 != j11) {
                                jM872C = (length2 - interfaceC8201o.getPeekPosition()) + ((long) 8);
                            }
                        }
                        i11 = 8;
                    }
                    long j13 = jM872C;
                    interfaceC8180J = null;
                    long j14 = i11;
                    if (j13 < j14) {
                        if (iM894m != 1718773093 || i11 != 8) {
                            return new C23266a(iM894m, j13, i11);
                        }
                        j13 = j14;
                    }
                    int i18 = i17 + i11;
                    if (iM894m == 1836019574 || iM894m == 1970628964) {
                        i15 += (int) j13;
                        i12 = i14;
                        if (i14 != 0 && i15 > length) {
                            i15 = (int) length;
                        }
                        if (iM894m == 1836019574) {
                            i17 = i18;
                            i14 = i12;
                            i16 = 0;
                        }
                    } else {
                        i12 = i14;
                    }
                    if (iM894m == 1953653099 || iM894m == 1835297121 || iM894m == 1835626086) {
                        j10 = length;
                        i13 = 0;
                        i17 = i18;
                    } else if (iM894m == 1836019558 || iM894m == 1836475768) {
                        i10 = 1;
                    } else {
                        if (iM894m == 1835295092) {
                            z12 = true;
                        }
                        if (iM894m != 1937007212 || j13 <= 1000000) {
                            j10 = length;
                            if ((((long) i18) + j13) - j14 < i15) {
                                int i19 = (int) (j13 - j14);
                                i17 = i18 + i19;
                                if (iM894m != 1718909296) {
                                    i13 = 0;
                                    if (i19 != 0) {
                                        interfaceC8201o.advancePeekPosition(i19);
                                    }
                                } else {
                                    if (i19 < 8) {
                                        return new C23266a(iM894m, i19, 8);
                                    }
                                    c0497k.m880K(i19);
                                    i13 = 0;
                                    interfaceC8201o.peekFully(c0497k.f1631a, 0, i19);
                                    int iM894m2 = c0497k.m894m();
                                    if (m29591a(iM894m2, z11)) {
                                        z12 = true;
                                    }
                                    c0497k.m884O(4);
                                    int iM885a = c0497k.m885a() / 4;
                                    if (z12 || iM885a <= 0) {
                                        iArr = interfaceC8180J;
                                    } else {
                                        iArr = new int[iM885a];
                                        for (int i20 = 0; i20 < iM885a; i20++) {
                                            int iM894m3 = c0497k.m894m();
                                            iArr[i20] = iM894m3;
                                            if (m29591a(iM894m3, z11)) {
                                                z12 = true;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z12) {
                                        return new C23281p(iM894m2, iArr);
                                    }
                                }
                            }
                        }
                        i10 = 0;
                    }
                    i16 = i13;
                    i14 = i12;
                    length = j10;
                }
                if (!z12) {
                    return C23273h.f77750a;
                }
                if (z10 != i10) {
                    return i10 != 0 ? C23270e.f77706b : C23270e.f77707c;
                }
                return interfaceC8180J;
            }
            interfaceC8180J = null;
            i10 = i16;
            if (!z12) {
                return C23273h.f77750a;
            }
            if (z10 != i10) {
                if (i10 != 0) {
                }
            }
            return interfaceC8180J;
        }
    }
}
