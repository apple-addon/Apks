package Z3;

import C3.C1005x;
import C3.d0;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f28121a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00de A[LOOP:0: B:68:0x00dc->B:69:0x00de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:79:0x0102 A[ADDED_TO_REGION] */
    public static boolean a(C3.K k10, v vVar, int i10, a aVar) {
        int iA;
        byte[] bArr;
        int i11;
        int i12;
        int i13;
        int iJ;
        int i14;
        int i15 = k10.f1639b;
        long jC = k10.C();
        long j10 = jC >>> 16;
        if (j10 == i10) {
            boolean z10 = (j10 & 1) == 1;
            int i16 = (int) ((jC >> 12) & 15);
            int i17 = (int) ((jC >> 8) & 15);
            int i18 = (int) ((jC >> 4) & 15);
            int i19 = (int) ((jC >> 1) & 7);
            boolean z11 = (jC & 1) == 1;
            if (i18 > 7 ? !(i18 > 10 || vVar.f28130g != 2) : i18 == vVar.f28130g - 1) {
                if ((i19 == 0 || i19 == vVar.f28132i) && !z11) {
                    try {
                        long jI = k10.I();
                        if (!z10) {
                            jI *= (long) vVar.f28125b;
                        }
                        long j11 = vVar.f28133j;
                        if (j11 == 0 || jI <= j11) {
                            aVar.f28121a = jI;
                            int iB = b(i16, k10);
                            long j12 = vVar.f28133j;
                            boolean z12 = j12 == 0 || jI + ((long) iB) >= j12;
                            if (iB != -1 && ((z12 || iB >= vVar.f28124a) && iB <= vVar.f28125b)) {
                                if (i17 == 0) {
                                    iA = k10.A();
                                    int i20 = k10.f1639b;
                                    bArr = k10.f1638a;
                                    i11 = i20 - 1;
                                    int i21 = d0.f1720a;
                                    i12 = 0;
                                    for (i13 = i15; i13 < i11; i13++) {
                                        i12 = d0.f1734p[i12 ^ (bArr[i13] & 255)];
                                    }
                                    if (iA == i12) {
                                        if (k10.a() != 0) {
                                            iJ = k10.j();
                                            if ((iJ & 128) == 0) {
                                                i14 = (iJ & 126) >> 1;
                                                if (i14 >= 2) {
                                                    C1005x.f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                    return false;
                                                }
                                                C1005x.f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                return false;
                                            }
                                        }
                                        return true;
                                    }
                                } else if (i17 > 11) {
                                    int i22 = vVar.f28128e;
                                    if (i17 == 12) {
                                        if (k10.A() * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE == i22) {
                                            iA = k10.A();
                                            int i23 = k10.f1639b;
                                            bArr = k10.f1638a;
                                            i11 = i23 - 1;
                                            int i24 = d0.f1720a;
                                            i12 = 0;
                                            while (i13 < i11) {
                                                i12 = d0.f1734p[i12 ^ (bArr[i13] & 255)];
                                            }
                                            if (iA == i12) {
                                                if (k10.a() != 0) {
                                                    iJ = k10.j();
                                                    if ((iJ & 128) == 0) {
                                                        i14 = (iJ & 126) >> 1;
                                                        if (i14 >= 2) {
                                                            C1005x.f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                            return false;
                                                        }
                                                        C1005x.f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                        return false;
                                                    }
                                                }
                                                return true;
                                            }
                                        }
                                    } else if (i17 <= 14) {
                                        int iH = k10.H();
                                        if (i17 == 14) {
                                            iH *= 10;
                                        }
                                        if (iH == i22) {
                                            iA = k10.A();
                                            int i25 = k10.f1639b;
                                            bArr = k10.f1638a;
                                            i11 = i25 - 1;
                                            int i26 = d0.f1720a;
                                            i12 = 0;
                                            while (i13 < i11) {
                                                i12 = d0.f1734p[i12 ^ (bArr[i13] & 255)];
                                            }
                                            if (iA == i12) {
                                                if (k10.a() != 0) {
                                                    iJ = k10.j();
                                                    if ((iJ & 128) == 0) {
                                                        i14 = (iJ & 126) >> 1;
                                                        if (i14 >= 2) {
                                                            C1005x.f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                            return false;
                                                        }
                                                        C1005x.f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                        return false;
                                                    }
                                                }
                                                return true;
                                            }
                                        }
                                    }
                                } else if (i17 == vVar.f28129f) {
                                    iA = k10.A();
                                    int i27 = k10.f1639b;
                                    bArr = k10.f1638a;
                                    i11 = i27 - 1;
                                    int i28 = d0.f1720a;
                                    i12 = 0;
                                    while (i13 < i11) {
                                        i12 = d0.f1734p[i12 ^ (bArr[i13] & 255)];
                                    }
                                    if (iA == i12) {
                                        if (k10.a() != 0) {
                                            iJ = k10.j();
                                            if ((iJ & 128) == 0) {
                                                i14 = (iJ & 126) >> 1;
                                                if ((i14 >= 2 && i14 <= 7) || (i14 >= 13 && i14 <= 31)) {
                                                    C1005x.f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                    return false;
                                                }
                                            }
                                        }
                                        return true;
                                    }
                                }
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return false;
    }

    public static int b(int i10, C3.K k10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return k10.A() + 1;
            case 7:
                return k10.H() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }
}
