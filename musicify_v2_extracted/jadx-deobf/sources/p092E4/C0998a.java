package p092E4;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.android.exoplayer2.C16311C;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.zip.Inflater;
import p003A3.C0051f;
import p025B3.C0229a;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p924w4.C24297c;
import p924w4.InterfaceC24308n;

/* JADX INFO: renamed from: E4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0998a implements InterfaceC24308n {

    /* JADX INFO: renamed from: e */
    public static final C24297c f3181e;

    /* JADX INFO: renamed from: a */
    public final C0497K f3182a = new C0497K();

    /* JADX INFO: renamed from: b */
    public final C0497K f3183b = new C0497K();

    /* JADX INFO: renamed from: c */
    public final a f3184c;

    /* JADX INFO: renamed from: d */
    public Inflater f3185d;

    /* JADX INFO: renamed from: E4.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: d */
        public boolean f3189d;

        /* JADX INFO: renamed from: e */
        public boolean f3190e;

        /* JADX INFO: renamed from: f */
        public int[] f3191f;

        /* JADX INFO: renamed from: g */
        public int f3192g;

        /* JADX INFO: renamed from: h */
        public int f3193h;

        /* JADX INFO: renamed from: i */
        public Rect f3194i;

        /* JADX INFO: renamed from: b */
        public long f3187b = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: c */
        public long f3188c = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: a */
        public final int[] f3186a = new int[4];

        /* JADX INFO: renamed from: j */
        public int f3195j = -1;

        /* JADX INFO: renamed from: k */
        public int f3196k = -1;

        /* JADX INFO: renamed from: a */
        public static int m1717a(int i10, int[] iArr) {
            return (i10 < 0 || i10 >= iArr.length) ? iArr[0] : iArr[i10];
        }

        /* JADX INFO: renamed from: c */
        public static int m1718c(int i10, int i11) {
            return (i10 & 16777215) | ((i11 * 17) << 24);
        }

        /* JADX INFO: renamed from: b */
        public final void m1719b(C0495I c0495i, boolean z10, Rect rect, int[] iArr) {
            int i10;
            int i11;
            int iWidth = rect.width();
            int iHeight = rect.height();
            int i12 = !z10 ? 1 : 0;
            int i13 = i12 * iWidth;
            while (true) {
                int i14 = 0;
                do {
                    int i15 = 1;
                    int iM855g = 0;
                    while (true) {
                        if (iM855g >= i15 || i15 > 64) {
                            i10 = iM855g & 3;
                            if (iM855g >= 4) {
                                i11 = iM855g >> 2;
                                break;
                            } else {
                                i11 = iWidth;
                                break;
                            }
                        }
                        if (c0495i.m850b() < 4) {
                            i10 = -1;
                            i11 = 0;
                            break;
                        } else {
                            iM855g = (iM855g << 4) | c0495i.m855g(4);
                            i15 <<= 2;
                        }
                    }
                    int iMin = Math.min(i11, iWidth - i14);
                    if (iMin > 0) {
                        int i16 = i13 + iMin;
                        Arrays.fill(iArr, i13, i16, this.f3186a[i10]);
                        i14 += iMin;
                        i13 = i16;
                    }
                } while (i14 < iWidth);
                i12 += 2;
                if (i12 >= iHeight) {
                    return;
                }
                i13 = i12 * iWidth;
                c0495i.m851c();
            }
        }
    }

    static {
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        f3181e = new C24297c(C6809l0.f23112e, C16311C.TIME_UNSET, C16311C.TIME_UNSET);
    }

    public C0998a(List<byte[]> list) {
        int i10;
        a aVar = new a();
        this.f3184c = aVar;
        String strTrim = new String(list.get(0), StandardCharsets.UTF_8).trim();
        int i11 = C0519d0.f1713a;
        for (String str : strTrim.split("\\r?\\n", -1)) {
            if (str.startsWith("palette: ")) {
                String[] strArrSplit = str.substring(9).split(",", -1);
                aVar.f3191f = new int[strArrSplit.length];
                for (int i12 = 0; i12 < strArrSplit.length; i12++) {
                    int[] iArr = aVar.f3191f;
                    try {
                        i10 = Integer.parseInt(strArrSplit[i12].trim(), 16);
                    } catch (RuntimeException e10) {
                        C0550x.m1063h("Parsing color failed", e10);
                        i10 = 0;
                    }
                    iArr[i12] = i10;
                }
            } else if (str.startsWith("size: ")) {
                String[] strArrSplit2 = str.substring(6).trim().split("x", -1);
                if (strArrSplit2.length != 2) {
                    C0550x.m1062g("Ignoring malformed IDX size line: '" + str + "'");
                } else {
                    try {
                        aVar.f3192g = Integer.parseInt(strArrSplit2[0]);
                        aVar.f3193h = Integer.parseInt(strArrSplit2[1]);
                        aVar.f3189d = true;
                    } catch (RuntimeException e11) {
                        C0550x.m1063h("Parsing IDX failed", e11);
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
    @Override // p924w4.InterfaceC24308n
    /* JADX INFO: renamed from: b */
    public final void mo182b(byte[] bArr, int i10, int i11, InterfaceC24308n.b bVar, InterfaceC0540o<C24297c> interfaceC0540o) {
        C24297c c24297c;
        boolean z10;
        long j10;
        int i12;
        int i13;
        C0229a c0229aM477a;
        long j11;
        long j12;
        C6809l0 c6809l0M9119E;
        long j13;
        Rect rect;
        int i14 = 4;
        C0497K c0497k = this.f3182a;
        c0497k.m881L(bArr, i10 + i11);
        c0497k.m883N(i10);
        if (this.f3185d == null) {
            this.f3185d = new Inflater();
        }
        Inflater inflater = this.f3185d;
        int i15 = C0519d0.f1713a;
        if (c0497k.m885a() > 0 && c0497k.m891j() == 120) {
            C0497K c0497k2 = this.f3183b;
            if (C0519d0.m962G(c0497k, c0497k2, inflater)) {
                c0497k.m881L(c0497k2.f1631a, c0497k2.f1633c);
            }
        }
        a aVar = this.f3184c;
        long j14 = C16311C.TIME_UNSET;
        aVar.f3187b = C16311C.TIME_UNSET;
        aVar.f3188c = C16311C.TIME_UNSET;
        aVar.f3190e = false;
        aVar.f3194i = null;
        aVar.f3195j = -1;
        aVar.f3196k = -1;
        int iM885a = c0497k.m885a();
        if (iM885a < 2 || c0497k.m877H() != iM885a) {
            c24297c = f3181e;
        } else {
            if (aVar.f3191f == null) {
                C0550x.m1062g("Skipping SPU (no palette)");
            } else {
                if (aVar.f3189d) {
                    int i16 = c0497k.f1632b - 2;
                    c0497k.m883N(c0497k.m877H() + i16);
                    while (true) {
                        if (c0497k.m885a() < i14) {
                            z10 = false;
                            i12 = i14;
                            j10 = j14;
                        } else {
                            int i17 = c0497k.f1632b;
                            int iM877H = c0497k.m877H() * 10000;
                            int iM877H2 = c0497k.m877H() + i16;
                            z10 = iM877H2 != i17 && iM877H2 < c0497k.f1633c;
                            int i18 = z10 ? iM877H2 : c0497k.f1633c;
                            j10 = j14;
                            boolean z11 = true;
                            while (c0497k.f1632b < i18 && z11) {
                                long j15 = iM877H;
                                int iM870A = c0497k.m870A();
                                if (iM870A != 255) {
                                    int[] iArr = aVar.f3186a;
                                    switch (iM870A) {
                                        case 0:
                                            i13 = i14;
                                            z11 = true;
                                            break;
                                        case 1:
                                            i13 = i14;
                                            aVar.f3187b = j15;
                                            z11 = true;
                                            break;
                                        case 2:
                                            i13 = i14;
                                            aVar.f3188c = j15;
                                            z11 = true;
                                            break;
                                        case 3:
                                            i13 = i14;
                                            if (c0497k.m885a() >= 2) {
                                                int iM870A2 = c0497k.m870A();
                                                int iM870A3 = c0497k.m870A();
                                                iArr[3] = a.m1717a(iM870A2 >> 4, aVar.f3191f);
                                                iArr[2] = a.m1717a(iM870A2 & 15, aVar.f3191f);
                                                iArr[1] = a.m1717a(iM870A3 >> 4, aVar.f3191f);
                                                iArr[0] = a.m1717a(iM870A3 & 15, aVar.f3191f);
                                                aVar.f3190e = true;
                                                z11 = true;
                                            } else {
                                                C0550x.m1062g("Incomplete color command");
                                            }
                                            break;
                                        case 4:
                                            i13 = i14;
                                            if (c0497k.m885a() < 2) {
                                                C0550x.m1062g("Incomplete alpha command");
                                            } else if (!aVar.f3190e) {
                                                C0550x.m1062g("Ignoring alpha command before color command");
                                            } else {
                                                int iM870A4 = c0497k.m870A();
                                                int iM870A5 = c0497k.m870A();
                                                iArr[3] = a.m1718c(iArr[3], iM870A4 >> 4);
                                                iArr[2] = a.m1718c(iArr[2], iM870A4 & 15);
                                                iArr[1] = a.m1718c(iArr[1], iM870A5 >> 4);
                                                iArr[0] = a.m1718c(iArr[0], iM870A5 & 15);
                                                z11 = true;
                                            }
                                            break;
                                        case 5:
                                            if (c0497k.m885a() >= 6) {
                                                int iM870A6 = c0497k.m870A();
                                                int iM870A7 = c0497k.m870A();
                                                int i19 = (iM870A6 << i14) | (iM870A7 >> 4);
                                                int iM870A8 = ((iM870A7 & 15) << 8) | c0497k.m870A();
                                                int iM870A9 = c0497k.m870A();
                                                int iM870A10 = c0497k.m870A();
                                                i13 = i14;
                                                aVar.f3194i = new Rect(i19, (iM870A9 << i14) | (iM870A10 >> 4), iM870A8 + 1, (((iM870A10 & 15) << 8) | c0497k.m870A()) + 1);
                                                z11 = true;
                                            } else {
                                                C0550x.m1062g("Incomplete area command");
                                                z11 = false;
                                                i13 = i14;
                                            }
                                            break;
                                        case 6:
                                            if (c0497k.m885a() >= i14) {
                                                aVar.f3195j = c0497k.m877H();
                                                aVar.f3196k = c0497k.m877H();
                                                i13 = i14;
                                                z11 = true;
                                            } else {
                                                C0550x.m1062g("Incomplete offsets command");
                                                z11 = false;
                                                i13 = i14;
                                            }
                                            break;
                                        default:
                                            C0051f.m134f(iM870A, "Unrecognized command: ");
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
                                c0497k.m883N(iM877H2);
                            }
                        }
                        if (z10) {
                            j14 = j10;
                            i14 = i12;
                        }
                    }
                } else {
                    C0550x.m1062g("Skipping SPU (no plane)");
                }
                if (aVar.f3191f != null || !aVar.f3189d || !aVar.f3190e || (rect = aVar.f3194i) == null || aVar.f3195j == -1 || aVar.f3196k == -1 || rect.width() < 2 || aVar.f3194i.height() < 2) {
                    c0229aM477a = null;
                } else {
                    Rect rect2 = aVar.f3194i;
                    int[] iArr2 = new int[rect2.height() * rect2.width()];
                    C0495I c0495i = new C0495I();
                    c0497k.m883N(aVar.f3195j);
                    c0495i.m859k(c0497k);
                    aVar.m1719b(c0495i, true, rect2, iArr2);
                    c0497k.m883N(aVar.f3196k);
                    c0495i.m859k(c0497k);
                    aVar.m1719b(c0495i, false, rect2, iArr2);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
                    C0229a.a aVar2 = new C0229a.a();
                    aVar2.f832b = bitmapCreateBitmap;
                    aVar2.f831a = null;
                    aVar2.f838h = rect2.left / aVar.f3192g;
                    aVar2.f839i = 0;
                    aVar2.f835e = rect2.top / aVar.f3193h;
                    aVar2.f836f = 0;
                    aVar2.f837g = 0;
                    aVar2.f842l = rect2.width() / aVar.f3192g;
                    aVar2.f843m = rect2.height() / aVar.f3193h;
                    c0229aM477a = aVar2.m477a();
                }
                j11 = aVar.f3188c;
                if (j11 != j10) {
                    j13 = aVar.f3187b;
                    if (j13 != j10 || j11 <= j13) {
                        j12 = j11;
                    } else {
                        j12 = j11 - j13;
                    }
                } else {
                    j12 = j10;
                }
                if (c0229aM477a != null) {
                    c6809l0M9119E = AbstractC6765E.m9119E(c0229aM477a);
                } else {
                    c6809l0M9119E = C6809l0.f23112e;
                }
                c24297c = new C24297c(c6809l0M9119E, aVar.f3187b, j12);
            }
            j10 = -9223372036854775807L;
            if (aVar.f3191f != null) {
                c0229aM477a = null;
            } else {
                c0229aM477a = null;
            }
            j11 = aVar.f3188c;
            if (j11 != j10) {
                j13 = aVar.f3187b;
                if (j13 != j10) {
                    j12 = j11;
                } else {
                    j12 = j11;
                }
            } else {
                j12 = j10;
            }
            if (c0229aM477a != null) {
                c6809l0M9119E = AbstractC6765E.m9119E(c0229aM477a);
            } else {
                c6809l0M9119E = C6809l0.f23112e;
            }
            c24297c = new C24297c(c6809l0M9119E, aVar.f3187b, j12);
        }
        interfaceC0540o.accept(c24297c);
    }
}
