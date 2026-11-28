package p521Z3;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;

/* JADX INFO: renamed from: Z3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8205s {

    /* JADX INFO: renamed from: Z3.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f28518a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00de A[LOOP:0: B:68:0x00dc->B:69:0x00de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:79:0x0102 A[ADDED_TO_REGION] */
    /* JADX INFO: renamed from: a */
    public static boolean m10743a(C0497K c0497k, C8208v c8208v, int i10, a aVar) {
        int iM870A;
        byte[] bArr;
        int i11;
        int i12;
        int i13;
        int iM891j;
        int i14;
        int i15 = c0497k.f1632b;
        long jM872C = c0497k.m872C();
        long j10 = jM872C >>> 16;
        if (j10 == i10) {
            boolean z10 = (j10 & 1) == 1;
            int i16 = (int) ((jM872C >> 12) & 15);
            int i17 = (int) ((jM872C >> 8) & 15);
            int i18 = (int) ((jM872C >> 4) & 15);
            int i19 = (int) ((jM872C >> 1) & 7);
            boolean z11 = (jM872C & 1) == 1;
            if (i18 > 7 ? !(i18 > 10 || c8208v.f28527g != 2) : i18 == c8208v.f28527g - 1) {
                if ((i19 == 0 || i19 == c8208v.f28529i) && !z11) {
                    try {
                        long jM878I = c0497k.m878I();
                        if (!z10) {
                            jM878I *= (long) c8208v.f28522b;
                        }
                        long j11 = c8208v.f28530j;
                        if (j11 == 0 || jM878I <= j11) {
                            aVar.f28518a = jM878I;
                            int iM10744b = m10744b(i16, c0497k);
                            long j12 = c8208v.f28530j;
                            boolean z12 = j12 == 0 || jM878I + ((long) iM10744b) >= j12;
                            if (iM10744b != -1 && ((z12 || iM10744b >= c8208v.f28521a) && iM10744b <= c8208v.f28522b)) {
                                if (i17 == 0) {
                                    iM870A = c0497k.m870A();
                                    int i20 = c0497k.f1632b;
                                    bArr = c0497k.f1631a;
                                    i11 = i20 - 1;
                                    int i21 = C0519d0.f1713a;
                                    i12 = 0;
                                    for (i13 = i15; i13 < i11; i13++) {
                                        i12 = C0519d0.f1728p[i12 ^ (bArr[i13] & 255)];
                                    }
                                    if (iM870A == i12) {
                                        if (c0497k.m885a() != 0) {
                                            iM891j = c0497k.m891j();
                                            if ((iM891j & 128) == 0) {
                                                i14 = (iM891j & 126) >> 1;
                                                if (i14 >= 2) {
                                                    C0550x.m1061f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                    return false;
                                                }
                                                C0550x.m1061f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                return false;
                                            }
                                        }
                                        return true;
                                    }
                                } else if (i17 > 11) {
                                    int i22 = c8208v.f28525e;
                                    if (i17 == 12) {
                                        if (c0497k.m870A() * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE == i22) {
                                            iM870A = c0497k.m870A();
                                            int i23 = c0497k.f1632b;
                                            bArr = c0497k.f1631a;
                                            i11 = i23 - 1;
                                            int i24 = C0519d0.f1713a;
                                            i12 = 0;
                                            while (i13 < i11) {
                                                i12 = C0519d0.f1728p[i12 ^ (bArr[i13] & 255)];
                                            }
                                            if (iM870A == i12) {
                                                if (c0497k.m885a() != 0) {
                                                    iM891j = c0497k.m891j();
                                                    if ((iM891j & 128) == 0) {
                                                        i14 = (iM891j & 126) >> 1;
                                                        if (i14 >= 2) {
                                                            C0550x.m1061f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                            return false;
                                                        }
                                                        C0550x.m1061f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                        return false;
                                                    }
                                                }
                                                return true;
                                            }
                                        }
                                    } else if (i17 <= 14) {
                                        int iM877H = c0497k.m877H();
                                        if (i17 == 14) {
                                            iM877H *= 10;
                                        }
                                        if (iM877H == i22) {
                                            iM870A = c0497k.m870A();
                                            int i25 = c0497k.f1632b;
                                            bArr = c0497k.f1631a;
                                            i11 = i25 - 1;
                                            int i26 = C0519d0.f1713a;
                                            i12 = 0;
                                            while (i13 < i11) {
                                                i12 = C0519d0.f1728p[i12 ^ (bArr[i13] & 255)];
                                            }
                                            if (iM870A == i12) {
                                                if (c0497k.m885a() != 0) {
                                                    iM891j = c0497k.m891j();
                                                    if ((iM891j & 128) == 0) {
                                                        i14 = (iM891j & 126) >> 1;
                                                        if (i14 >= 2) {
                                                            C0550x.m1061f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                            return false;
                                                        }
                                                        C0550x.m1061f("Ignoring frame where first subframe has a reserved type: " + i14);
                                                        return false;
                                                    }
                                                }
                                                return true;
                                            }
                                        }
                                    }
                                } else if (i17 == c8208v.f28526f) {
                                    iM870A = c0497k.m870A();
                                    int i27 = c0497k.f1632b;
                                    bArr = c0497k.f1631a;
                                    i11 = i27 - 1;
                                    int i28 = C0519d0.f1713a;
                                    i12 = 0;
                                    while (i13 < i11) {
                                        i12 = C0519d0.f1728p[i12 ^ (bArr[i13] & 255)];
                                    }
                                    if (iM870A == i12) {
                                        if (c0497k.m885a() != 0) {
                                            iM891j = c0497k.m891j();
                                            if ((iM891j & 128) == 0) {
                                                i14 = (iM891j & 126) >> 1;
                                                if ((i14 >= 2 && i14 <= 7) || (i14 >= 13 && i14 <= 31)) {
                                                    C0550x.m1061f("Ignoring frame where first subframe has a reserved type: " + i14);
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

    /* JADX INFO: renamed from: b */
    public static int m10744b(int i10, C0497K c0497k) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return c0497k.m870A() + 1;
            case 7:
                return c0497k.m877H() + 1;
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
