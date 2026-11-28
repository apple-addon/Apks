package E4;

import A3.f;
import C3.C1005x;
import C3.I;
import C3.InterfaceC0997o;
import C3.K;
import C3.d0;
import Uf.E;
import Uf.l0;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.zip.Inflater;
import p450w4.c;
import p450w4.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f3176e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f3177a = new K();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f3178b = new K();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0034a f3179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Inflater f3180d;

    /* JADX INFO: renamed from: E4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0034a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f3184d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3185e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f3186f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3187g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3188h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Rect f3189i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3182b = C.TIME_UNSET;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f3183c = C.TIME_UNSET;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f3181a = new int[4];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3190j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3191k = -1;

        public static int a(int i10, int[] iArr) {
            return (i10 < 0 || i10 >= iArr.length) ? iArr[0] : iArr[i10];
        }

        public static int c(int i10, int i11) {
            return (i10 & 16777215) | ((i11 * 17) << 24);
        }

        public final void b(I i10, boolean z10, Rect rect, int[] iArr) {
            int i11;
            int i12;
            int iWidth = rect.width();
            int iHeight = rect.height();
            int i13 = !z10 ? 1 : 0;
            int i14 = i13 * iWidth;
            while (true) {
                int i15 = 0;
                do {
                    int i16 = 1;
                    int iG = 0;
                    while (true) {
                        if (iG >= i16 || i16 > 64) {
                            i11 = iG & 3;
                            if (iG >= 4) {
                                i12 = iG >> 2;
                                break;
                            } else {
                                i12 = iWidth;
                                break;
                            }
                        }
                        if (i10.b() < 4) {
                            i11 = -1;
                            i12 = 0;
                            break;
                        } else {
                            iG = (iG << 4) | i10.g(4);
                            i16 <<= 2;
                        }
                    }
                    int iMin = Math.min(i12, iWidth - i15);
                    if (iMin > 0) {
                        int i17 = i14 + iMin;
                        Arrays.fill(iArr, i14, i17, this.f3181a[i11]);
                        i15 += iMin;
                        i14 = i17;
                    }
                } while (i15 < iWidth);
                i13 += 2;
                if (i13 >= iHeight) {
                    return;
                }
                i14 = i13 * iWidth;
                i10.c();
            }
        }
    }

    static {
        E.b bVar = E.f22670b;
        f3176e = new c(l0.f22820e, C.TIME_UNSET, C.TIME_UNSET);
    }

    public a(List<byte[]> list) {
        int i10;
        C0034a c0034a = new C0034a();
        this.f3179c = c0034a;
        String strTrim = new String(list.get(0), StandardCharsets.UTF_8).trim();
        int i11 = d0.f1720a;
        for (String str : strTrim.split("\\r?\\n", -1)) {
            if (str.startsWith("palette: ")) {
                String[] strArrSplit = str.substring(9).split(",", -1);
                c0034a.f3186f = new int[strArrSplit.length];
                for (int i12 = 0; i12 < strArrSplit.length; i12++) {
                    int[] iArr = c0034a.f3186f;
                    try {
                        i10 = Integer.parseInt(strArrSplit[i12].trim(), 16);
                    } catch (RuntimeException e10) {
                        C1005x.h("Parsing color failed", e10);
                        i10 = 0;
                    }
                    iArr[i12] = i10;
                }
            } else if (str.startsWith("size: ")) {
                String[] strArrSplit2 = str.substring(6).trim().split("x", -1);
                if (strArrSplit2.length != 2) {
                    C1005x.g("Ignoring malformed IDX size line: '" + str + "'");
                } else {
                    try {
                        c0034a.f3187g = Integer.parseInt(strArrSplit2[0]);
                        c0034a.f3188h = Integer.parseInt(strArrSplit2[1]);
                        c0034a.f3184d = true;
                    } catch (RuntimeException e11) {
                        C1005x.h("Parsing IDX failed", e11);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x028d  */
    /* JADX WARN: Code duplicated, block: B:103:0x028f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0295  */
    /* JADX WARN: Code duplicated, block: B:108:0x029b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0205  */
    /* JADX WARN: Code duplicated, block: B:97:0x027f  */
    /* JADX WARN: Failed to find 'out' block for switch in B:44:0x00c4. Please report as an issue. */
    @Override // p450w4.n
    public final void b(byte[] bArr, int i10, int i11, n.b bVar, InterfaceC0997o<c> interfaceC0997o) {
        c cVar;
        boolean z10;
        long j10;
        int i12;
        int i13;
        B3.a aVarA;
        long j11;
        long j12;
        l0 l0VarE;
        long j13;
        Rect rect;
        int i14 = 4;
        K k10 = this.f3177a;
        k10.L(bArr, i10 + i11);
        k10.N(i10);
        if (this.f3180d == null) {
            this.f3180d = new Inflater();
        }
        Inflater inflater = this.f3180d;
        int i15 = d0.f1720a;
        if (k10.a() > 0 && k10.j() == 120) {
            K k11 = this.f3178b;
            if (d0.G(k10, k11, inflater)) {
                k10.L(k11.f1638a, k11.f1640c);
            }
        }
        C0034a c0034a = this.f3179c;
        long j14 = C.TIME_UNSET;
        c0034a.f3182b = C.TIME_UNSET;
        c0034a.f3183c = C.TIME_UNSET;
        c0034a.f3185e = false;
        c0034a.f3189i = null;
        c0034a.f3190j = -1;
        c0034a.f3191k = -1;
        int iA = k10.a();
        if (iA < 2 || k10.H() != iA) {
            cVar = f3176e;
        } else {
            if (c0034a.f3186f == null) {
                C1005x.g("Skipping SPU (no palette)");
            } else {
                if (c0034a.f3184d) {
                    int i16 = k10.f1639b - 2;
                    k10.N(k10.H() + i16);
                    while (true) {
                        if (k10.a() < i14) {
                            z10 = false;
                            i12 = i14;
                            j10 = j14;
                        } else {
                            int i17 = k10.f1639b;
                            int iH = k10.H() * 10000;
                            int iH2 = k10.H() + i16;
                            z10 = iH2 != i17 && iH2 < k10.f1640c;
                            int i18 = z10 ? iH2 : k10.f1640c;
                            j10 = j14;
                            boolean z11 = true;
                            while (k10.f1639b < i18 && z11) {
                                long j15 = iH;
                                int iA2 = k10.A();
                                if (iA2 != 255) {
                                    int[] iArr = c0034a.f3181a;
                                    switch (iA2) {
                                        case 0:
                                            i13 = i14;
                                            z11 = true;
                                            break;
                                        case 1:
                                            i13 = i14;
                                            c0034a.f3182b = j15;
                                            z11 = true;
                                            break;
                                        case 2:
                                            i13 = i14;
                                            c0034a.f3183c = j15;
                                            z11 = true;
                                            break;
                                        case 3:
                                            i13 = i14;
                                            if (k10.a() >= 2) {
                                                int iA3 = k10.A();
                                                int iA4 = k10.A();
                                                iArr[3] = C0034a.a(iA3 >> 4, c0034a.f3186f);
                                                iArr[2] = C0034a.a(iA3 & 15, c0034a.f3186f);
                                                iArr[1] = C0034a.a(iA4 >> 4, c0034a.f3186f);
                                                iArr[0] = C0034a.a(iA4 & 15, c0034a.f3186f);
                                                c0034a.f3185e = true;
                                                z11 = true;
                                            } else {
                                                C1005x.g("Incomplete color command");
                                            }
                                            break;
                                        case 4:
                                            i13 = i14;
                                            if (k10.a() < 2) {
                                                C1005x.g("Incomplete alpha command");
                                            } else if (!c0034a.f3185e) {
                                                C1005x.g("Ignoring alpha command before color command");
                                            } else {
                                                int iA5 = k10.A();
                                                int iA6 = k10.A();
                                                iArr[3] = C0034a.c(iArr[3], iA5 >> 4);
                                                iArr[2] = C0034a.c(iArr[2], iA5 & 15);
                                                iArr[1] = C0034a.c(iArr[1], iA6 >> 4);
                                                iArr[0] = C0034a.c(iArr[0], iA6 & 15);
                                                z11 = true;
                                            }
                                            break;
                                        case 5:
                                            if (k10.a() >= 6) {
                                                int iA7 = k10.A();
                                                int iA8 = k10.A();
                                                int i19 = (iA7 << i14) | (iA8 >> 4);
                                                int iA9 = ((iA8 & 15) << 8) | k10.A();
                                                int iA10 = k10.A();
                                                int iA11 = k10.A();
                                                i13 = i14;
                                                c0034a.f3189i = new Rect(i19, (iA10 << i14) | (iA11 >> 4), iA9 + 1, (((iA11 & 15) << 8) | k10.A()) + 1);
                                                z11 = true;
                                            } else {
                                                C1005x.g("Incomplete area command");
                                                z11 = false;
                                                i13 = i14;
                                            }
                                            break;
                                        case 6:
                                            if (k10.a() >= i14) {
                                                c0034a.f3190j = k10.H();
                                                c0034a.f3191k = k10.H();
                                                i13 = i14;
                                                z11 = true;
                                            } else {
                                                C1005x.g("Incomplete offsets command");
                                                z11 = false;
                                                i13 = i14;
                                            }
                                            break;
                                        default:
                                            f.f(iA2, "Unrecognized command: ");
                                            z11 = false;
                                            i13 = i14;
                                            break;
                                    }
                                    i14 = i13;
                                } else {
                                    i13 = i14;
                                }
                                z11 = false;
                                i14 = i13;
                            }
                            i12 = i14;
                            if (z10) {
                                k10.N(iH2);
                            }
                        }
                        if (z10) {
                            j14 = j10;
                            i14 = i12;
                        }
                    }
                } else {
                    C1005x.g("Skipping SPU (no plane)");
                }
                if (c0034a.f3186f != null || !c0034a.f3184d || !c0034a.f3185e || (rect = c0034a.f3189i) == null || c0034a.f3190j == -1 || c0034a.f3191k == -1 || rect.width() < 2 || c0034a.f3189i.height() < 2) {
                    aVarA = null;
                } else {
                    Rect rect2 = c0034a.f3189i;
                    int[] iArr2 = new int[rect2.height() * rect2.width()];
                    I i20 = new I();
                    k10.N(c0034a.f3190j);
                    i20.k(k10);
                    c0034a.b(i20, true, rect2, iArr2);
                    k10.N(c0034a.f3191k);
                    i20.k(k10);
                    c0034a.b(i20, false, rect2, iArr2);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
                    B3.a.C0012a c0012a = new B3.a.C0012a();
                    c0012a.f852b = bitmapCreateBitmap;
                    c0012a.f851a = null;
                    c0012a.f858h = rect2.left / c0034a.f3187g;
                    c0012a.f859i = 0;
                    c0012a.f855e = rect2.top / c0034a.f3188h;
                    c0012a.f856f = 0;
                    c0012a.f857g = 0;
                    c0012a.l = rect2.width() / c0034a.f3187g;
                    c0012a.f862m = rect2.height() / c0034a.f3188h;
                    aVarA = c0012a.a();
                }
                j11 = c0034a.f3183c;
                if (j11 != j10) {
                    j13 = c0034a.f3182b;
                    if (j13 != j10 || j11 <= j13) {
                        j12 = j11;
                    } else {
                        j12 = j11 - j13;
                    }
                } else {
                    j12 = j10;
                }
                if (aVarA != null) {
                    l0VarE = E.E(aVarA);
                } else {
                    l0VarE = l0.f22820e;
                }
                cVar = new c(l0VarE, c0034a.f3182b, j12);
            }
            j10 = -9223372036854775807L;
            if (c0034a.f3186f != null) {
                aVarA = null;
            } else {
                aVarA = null;
            }
            j11 = c0034a.f3183c;
            if (j11 != j10) {
                j13 = c0034a.f3182b;
                if (j13 != j10) {
                    j12 = j11;
                } else {
                    j12 = j11;
                }
            } else {
                j12 = j10;
            }
            if (aVarA != null) {
                l0VarE = E.E(aVarA);
            } else {
                l0VarE = l0.f22820e;
            }
            cVar = new c(l0VarE, c0034a.f3182b, j12);
        }
        interfaceC0997o.accept(cVar);
    }
}
