package p490y4;

import C3.C1005x;
import C3.I;
import C3.InterfaceC0997o;
import C3.K;
import C3.d0;
import Uf.E;
import Uf.l0;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import p450w4.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f84824h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f84825i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f84826j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f84827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f84828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Canvas f84829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f84830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0891a f84831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f84832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f84833g;

    /* JADX INFO: renamed from: y4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0891a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f84834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f84835b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f84836c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f84837d;

        public C0891a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f84834a = i10;
            this.f84835b = iArr;
            this.f84836c = iArr2;
            this.f84837d = iArr3;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f84838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f84839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f84840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f84841d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f84842e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f84843f;

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f84838a = i10;
            this.f84839b = i11;
            this.f84840c = i12;
            this.f84841d = i13;
            this.f84842e = i14;
            this.f84843f = i15;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f84844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f84845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f84846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f84847d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f84844a = i10;
            this.f84845b = z10;
            this.f84846c = bArr;
            this.f84847d = bArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f84848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f84849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray<e> f84850c;

        public d(int i10, int i11, SparseArray sparseArray) {
            this.f84848a = i10;
            this.f84849b = i11;
            this.f84850c = sparseArray;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f84851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f84852b;

        public e(int i10, int i11) {
            this.f84851a = i10;
            this.f84852b = i11;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f84853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f84854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f84855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f84856d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f84857e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f84858f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f84859g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f84860h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f84861i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final SparseArray<g> f84862j;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, SparseArray sparseArray) {
            this.f84853a = i10;
            this.f84854b = z10;
            this.f84855c = i11;
            this.f84856d = i12;
            this.f84857e = i13;
            this.f84858f = i14;
            this.f84859g = i15;
            this.f84860h = i16;
            this.f84861i = i17;
            this.f84862j = sparseArray;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f84863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f84864b;

        public g(int i10, int i11) {
            this.f84863a = i10;
            this.f84864b = i11;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f84865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f84866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray<f> f84867c = new SparseArray<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<C0891a> f84868d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray<c> f84869e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray<C0891a> f84870f = new SparseArray<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray<c> f84871g = new SparseArray<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b f84872h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f84873i;

        public h(int i10, int i11) {
            this.f84865a = i10;
            this.f84866b = i11;
        }
    }

    public a(List<byte[]> list) {
        K k10 = new K(list.get(0));
        int iH = k10.H();
        int iH2 = k10.H();
        Paint paint = new Paint();
        this.f84827a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f84828b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f84829c = new Canvas();
        this.f84830d = new b(719, 575, 0, 719, 0, 575);
        this.f84831e = new C0891a(0, new int[]{0, -1, -16777216, -8421505}, d(), e());
        this.f84832f = new h(iH, iH2);
    }

    public static byte[] c(int i10, int i11, I i12) {
        byte[] bArr = new byte[i10];
        for (int i13 = 0; i13 < i10; i13++) {
            bArr[i13] = (byte) i12.g(i11);
        }
        return bArr;
    }

    public static int[] d() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = f(255, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i10] = f(255, (i10 & 1) != 0 ? 127 : 0, (i10 & 2) != 0 ? 127 : 0, (i10 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] e() {
        int i10;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            if (i11 < 8) {
                iArr[i11] = f(63, (i11 & 1) != 0 ? 255 : 0, (i11 & 2) != 0 ? 255 : 0, (i11 & 4) == 0 ? 0 : 255);
            } else {
                int i12 = i11 & BR.explanation;
                int i13 = BR.hideEllipse;
                if (i12 == 0) {
                    int i14 = ((i11 & 1) != 0 ? 85 : 0) + ((i11 & 16) != 0 ? 170 : 0);
                    int i15 = ((i11 & 2) != 0 ? 85 : 0) + ((i11 & 32) != 0 ? 170 : 0);
                    i10 = (i11 & 4) == 0 ? 0 : 85;
                    if ((i11 & 64) == 0) {
                        i13 = 0;
                    }
                    iArr[i11] = f(255, i14, i15, i10 + i13);
                } else if (i12 == 8) {
                    int i16 = ((i11 & 1) != 0 ? 85 : 0) + ((i11 & 16) != 0 ? 170 : 0);
                    int i17 = ((i11 & 2) != 0 ? 85 : 0) + ((i11 & 32) != 0 ? 170 : 0);
                    i10 = (i11 & 4) == 0 ? 0 : 85;
                    if ((i11 & 64) == 0) {
                        i13 = 0;
                    }
                    iArr[i11] = f(127, i16, i17, i10 + i13);
                } else if (i12 == 128) {
                    iArr[i11] = f(255, ((i11 & 1) != 0 ? 43 : 0) + 127 + ((i11 & 16) != 0 ? 85 : 0), ((i11 & 2) != 0 ? 43 : 0) + 127 + ((i11 & 32) != 0 ? 85 : 0), ((i11 & 4) == 0 ? 0 : 43) + 127 + ((i11 & 64) == 0 ? 0 : 85));
                } else if (i12 == 136) {
                    iArr[i11] = f(255, ((i11 & 1) != 0 ? 43 : 0) + ((i11 & 16) != 0 ? 85 : 0), ((i11 & 2) != 0 ? 43 : 0) + ((i11 & 32) != 0 ? 85 : 0), ((i11 & 4) == 0 ? 0 : 43) + ((i11 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int f(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:103:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:106:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01fe A[LOOP:3: B:86:0x0166->B:116:0x01fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x016c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0174  */
    /* JADX WARN: Code duplicated, block: B:92:0x017a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0188  */
    /* JADX WARN: Code duplicated, block: B:96:0x018e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0195  */
    /* JADX WARN: Code duplicated, block: B:99:0x019b A[DONT_INVERT] */
    public static void g(byte[] bArr, int[] iArr, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        boolean z10;
        int iG;
        int iG2;
        char c10;
        int iG3;
        int iG4;
        int iG5;
        int i13;
        int iG6;
        int iG7;
        int i14;
        boolean z11;
        int iG8;
        I i15 = new I(bArr, bArr.length);
        int i16 = i11;
        int i17 = i12;
        byte[] bArrC = null;
        byte[] bArrC2 = null;
        byte[] bArrC3 = null;
        while (i15.b() != 0) {
            int iG9 = i15.g(8);
            if (iG9 != 240) {
                int i18 = 3;
                int i19 = 4;
                switch (iG9) {
                    case 16:
                        if (i10 == 3) {
                            bArr3 = bArrC == null ? f84825i : bArrC;
                        } else {
                            if (i10 == 2) {
                                bArr3 = bArrC3 == null ? f84824h : bArrC3;
                            } else {
                                bArr2 = null;
                            }
                            z10 = false;
                            while (true) {
                                iG = i15.g(2);
                                if (iG != 0) {
                                    iG3 = iG;
                                    iG4 = 1;
                                } else {
                                    if (i15.f()) {
                                        iG5 = i15.g(3) + 3;
                                        iG3 = i15.g(2);
                                    } else if (i15.f()) {
                                        iG4 = 1;
                                        iG3 = 0;
                                    } else {
                                        iG2 = i15.g(2);
                                        if (iG2 != 0) {
                                            c10 = 4;
                                            z10 = true;
                                            iG3 = 0;
                                            iG4 = 0;
                                        } else if (iG2 != 1) {
                                            c10 = 4;
                                            z10 = z10;
                                            iG4 = 2;
                                            iG3 = 0;
                                        } else if (iG2 != 2) {
                                            c10 = 4;
                                            z10 = z10;
                                            iG4 = i15.g(4) + 12;
                                            iG3 = i15.g(2);
                                        } else if (iG2 != 3) {
                                            iG3 = 0;
                                            iG4 = 0;
                                        } else {
                                            iG5 = i15.g(8) + 29;
                                            iG3 = i15.g(2);
                                        }
                                        if (iG4 == 0 && paint != null) {
                                            if (bArr2 != 0) {
                                                iG3 = bArr2[iG3];
                                            }
                                            paint.setColor(iArr[iG3]);
                                            canvas.drawRect(i16, i17, i16 + iG4, i17 + 1, paint);
                                        }
                                        i16 += iG4;
                                        if (z10) {
                                            i15.c();
                                        } else {
                                            paint = paint;
                                            z10 = z10;
                                        }
                                    }
                                    iG4 = iG5;
                                }
                                c10 = 4;
                                if (iG4 == 0) {
                                }
                                i16 += iG4;
                                if (z10) {
                                    i15.c();
                                } else {
                                    paint = paint;
                                    z10 = z10;
                                }
                            }
                        }
                        bArr2 = bArr3;
                        z10 = false;
                        while (true) {
                            iG = i15.g(2);
                            if (iG != 0) {
                                iG3 = iG;
                                iG4 = 1;
                            } else {
                                if (i15.f()) {
                                    iG5 = i15.g(3) + 3;
                                    iG3 = i15.g(2);
                                } else if (i15.f()) {
                                    iG4 = 1;
                                    iG3 = 0;
                                } else {
                                    iG2 = i15.g(2);
                                    if (iG2 != 0) {
                                        c10 = 4;
                                        z10 = true;
                                        iG3 = 0;
                                        iG4 = 0;
                                    } else if (iG2 != 1) {
                                        c10 = 4;
                                        z10 = z10;
                                        iG4 = 2;
                                        iG3 = 0;
                                    } else if (iG2 != 2) {
                                        c10 = 4;
                                        z10 = z10;
                                        iG4 = i15.g(4) + 12;
                                        iG3 = i15.g(2);
                                    } else if (iG2 != 3) {
                                        iG3 = 0;
                                        iG4 = 0;
                                    } else {
                                        iG5 = i15.g(8) + 29;
                                        iG3 = i15.g(2);
                                    }
                                    if (iG4 == 0) {
                                    }
                                    i16 += iG4;
                                    if (z10) {
                                        i15.c();
                                    } else {
                                        paint = paint;
                                        z10 = z10;
                                    }
                                }
                                iG4 = iG5;
                            }
                            c10 = 4;
                            if (iG4 == 0) {
                            }
                            i16 += iG4;
                            if (z10) {
                                i15.c();
                            } else {
                                paint = paint;
                                z10 = z10;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr4 = i10 == 3 ? bArrC2 == null ? f84826j : bArrC2 : null;
                        boolean z12 = false;
                        while (true) {
                            int iG10 = i15.g(i19);
                            if (iG10 != 0) {
                                z12 = z12;
                                i13 = 1;
                            } else if (i15.f()) {
                                if (i15.f()) {
                                    int iG11 = i15.g(2);
                                    if (iG11 == 0) {
                                        i13 = 1;
                                    } else if (iG11 == 1) {
                                        i13 = 2;
                                    } else if (iG11 == 2) {
                                        iG6 = i15.g(i19) + 9;
                                        iG7 = i15.g(i19);
                                    } else if (iG11 != i18) {
                                        z12 = z12;
                                        iG10 = 0;
                                        i13 = 0;
                                    } else {
                                        iG6 = i15.g(8) + 25;
                                        iG7 = i15.g(i19);
                                    }
                                    iG10 = 0;
                                } else {
                                    iG6 = i15.g(2) + i19;
                                    iG7 = i15.g(i19);
                                }
                                i13 = iG6;
                                iG10 = iG7;
                                z12 = z12;
                            } else {
                                int iG12 = i15.g(i18);
                                if (iG12 != 0) {
                                    i13 = iG12 + 2;
                                    iG10 = 0;
                                } else {
                                    z12 = true;
                                    iG10 = 0;
                                    i13 = 0;
                                }
                            }
                            if (i13 == 0 || paint == 0) {
                                i14 = i18;
                            } else {
                                if (bArr4 != 0) {
                                    iG10 = bArr4[iG10];
                                }
                                paint.setColor(iArr[iG10]);
                                i14 = i18;
                                canvas.drawRect(i16, i17, i16 + i13, i17 + 1, paint);
                            }
                            i16 += i13;
                            if (z12) {
                                i15.c();
                            } else {
                                i18 = i14;
                                z12 = z12;
                                i19 = 4;
                            }
                            break;
                        }
                        break;
                    case 18:
                        int i20 = i16;
                        boolean z13 = false;
                        while (true) {
                            int iG13 = i15.g(8);
                            if (iG13 != 0) {
                                z11 = z13;
                                iG8 = 1;
                            } else if (i15.f()) {
                                z11 = z13;
                                iG8 = i15.g(7);
                                iG13 = i15.g(8);
                            } else {
                                int iG14 = i15.g(7);
                                if (iG14 != 0) {
                                    z11 = z13;
                                    iG8 = iG14;
                                    iG13 = 0;
                                } else {
                                    z11 = true;
                                    iG13 = 0;
                                    iG8 = 0;
                                }
                            }
                            if (iG8 != 0 && paint != 0) {
                                paint.setColor(iArr[iG13]);
                                canvas.drawRect(i20, i17, i20 + iG8, i17 + 1, paint);
                            }
                            i20 += iG8;
                            if (z11) {
                                i16 = i20;
                            } else {
                                z13 = z11;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iG9) {
                            case 32:
                                bArrC3 = c(4, 4, i15);
                                break;
                            case 33:
                                bArrC = c(4, 8, i15);
                                break;
                            case 34:
                                bArrC2 = c(16, 8, i15);
                                break;
                        }
                        break;
                }
            } else {
                i17 += 2;
                i16 = i11;
            }
        }
    }

    public static C0891a h(I i10, int i11) {
        int[] iArr;
        int iG;
        int i12;
        int iG2;
        int iG3;
        int iG4;
        int i13 = 8;
        int iG5 = i10.g(8);
        i10.o(8);
        int i14 = 2;
        int i15 = i11 - 2;
        int i16 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrD = d();
        int[] iArrE = e();
        while (i15 > 0) {
            int iG6 = i10.g(i13);
            int iG7 = i10.g(i13);
            if ((iG7 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (iG7 & 64) != 0 ? iArrD : iArrE;
            }
            if ((iG7 & 1) != 0) {
                iG3 = i10.g(i13);
                iG4 = i10.g(i13);
                iG = i10.g(i13);
                iG2 = i10.g(i13);
                i12 = i15 - 6;
            } else {
                int iG8 = i10.g(6) << i14;
                int iG9 = i10.g(4) << 4;
                iG = i10.g(4) << 4;
                i12 = i15 - 4;
                iG2 = i10.g(i14) << 6;
                iG3 = iG8;
                iG4 = iG9;
            }
            if (iG3 == 0) {
                iG4 = i16;
                iG = iG4;
                iG2 = 255;
            }
            double d10 = iG3;
            double d11 = iG4 - 128;
            double d12 = iG - 128;
            iArr[iG6] = f((byte) (255 - (iG2 & 255)), d0.j((int) ((1.402d * d11) + d10), 0, 255), d0.j((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255), d0.j((int) ((d12 * 1.772d) + d10), 0, 255));
            i15 = i12;
            i16 = 0;
            iG5 = iG5;
            iArrE = iArrE;
            i13 = 8;
            i14 = 2;
        }
        return new C0891a(iG5, iArr2, iArrD, iArrE);
    }

    public static c i(I i10) {
        byte[] bArr;
        int iG = i10.g(16);
        i10.o(4);
        int iG2 = i10.g(2);
        boolean zF = i10.f();
        i10.o(1);
        byte[] bArr2 = d0.f1725f;
        if (iG2 != 1) {
            if (iG2 == 0) {
                int iG3 = i10.g(16);
                int iG4 = i10.g(16);
                if (iG3 > 0) {
                    bArr2 = new byte[iG3];
                    i10.j(iG3, bArr2);
                }
                if (iG4 > 0) {
                    bArr = new byte[iG4];
                    i10.j(iG4, bArr);
                }
            }
            return new c(iG, zF, bArr2, bArr);
        }
        i10.o(i10.g(8) * 16);
        bArr = bArr2;
        return new c(iG, zF, bArr2, bArr);
    }

    @Override // p450w4.n
    public final void b(byte[] bArr, int i10, int i11, n.b bVar, InterfaceC0997o<p450w4.c> interfaceC0997o) {
        h hVar;
        p450w4.c cVar;
        char c10;
        char c11;
        char c12;
        int i12;
        Canvas canvas;
        int i13;
        f fVar;
        int i14;
        int iG;
        int i15;
        int i16;
        int i17 = 8;
        boolean z10 = true;
        I i18 = new I(bArr, i10 + i11);
        i18.m(i10);
        while (true) {
            int iB = i18.b();
            hVar = this.f84832f;
            if (iB >= 48 && i18.g(i17) == 15) {
                int iG2 = i18.g(i17);
                int iG3 = i18.g(16);
                int iG4 = i18.g(16);
                int iD = i18.d() + iG4;
                if (iG4 * 8 > i18.b()) {
                    C1005x.g("Data field length exceeds limit");
                    i18.o(i18.b());
                } else {
                    switch (iG2) {
                        case 16:
                            if (iG3 == hVar.f84865a) {
                                d dVar = hVar.f84873i;
                                i18.g(i17);
                                int iG5 = i18.g(4);
                                int iG6 = i18.g(2);
                                i18.o(2);
                                int i19 = iG4 - 2;
                                SparseArray sparseArray = new SparseArray();
                                while (i19 > 0) {
                                    int iG7 = i18.g(i17);
                                    i18.o(i17);
                                    i19 -= 6;
                                    sparseArray.put(iG7, new e(i18.g(16), i18.g(16)));
                                    i17 = 8;
                                }
                                d dVar2 = new d(iG5, iG6, sparseArray);
                                if (iG6 != 0) {
                                    hVar.f84873i = dVar2;
                                    hVar.f84867c.clear();
                                    hVar.f84868d.clear();
                                    hVar.f84869e.clear();
                                } else if (dVar != null && dVar.f84848a != iG5) {
                                    hVar.f84873i = dVar2;
                                }
                            }
                            break;
                        case 17:
                            d dVar3 = hVar.f84873i;
                            if (iG3 == hVar.f84865a && dVar3 != null) {
                                int iG8 = i18.g(i17);
                                i18.o(4);
                                boolean zF = i18.f();
                                i18.o(3);
                                int iG9 = i18.g(16);
                                int iG10 = i18.g(16);
                                i18.g(3);
                                int iG11 = i18.g(3);
                                i18.o(2);
                                int iG12 = i18.g(i17);
                                int iG13 = i18.g(i17);
                                int iG14 = i18.g(4);
                                int iG15 = i18.g(2);
                                i18.o(2);
                                int i20 = iG4 - 10;
                                SparseArray sparseArray2 = new SparseArray();
                                while (i20 > 0) {
                                    int iG16 = i18.g(16);
                                    int iG17 = i18.g(2);
                                    i18.g(2);
                                    int iG18 = i18.g(12);
                                    i18.o(4);
                                    int iG19 = i18.g(12);
                                    int i21 = i20 - 6;
                                    if (iG17 == 1 || iG17 == 2) {
                                        i18.g(i17);
                                        i18.g(i17);
                                        i20 -= 8;
                                    } else {
                                        i20 = i21;
                                    }
                                    sparseArray2.put(iG16, new g(iG18, iG19));
                                }
                                f fVar2 = new f(iG8, zF, iG9, iG10, iG11, iG12, iG13, iG14, iG15, sparseArray2);
                                SparseArray<f> sparseArray3 = hVar.f84867c;
                                if (dVar3.f84849b == 0 && (fVar = sparseArray3.get(iG8)) != null) {
                                    int i22 = 0;
                                    while (true) {
                                        SparseArray<g> sparseArray4 = fVar.f84862j;
                                        if (i22 < sparseArray4.size()) {
                                            fVar2.f84862j.put(sparseArray4.keyAt(i22), sparseArray4.valueAt(i22));
                                            i22++;
                                        }
                                    }
                                }
                                sparseArray3.put(fVar2.f84853a, fVar2);
                            }
                            break;
                        case 18:
                            if (iG3 == hVar.f84865a) {
                                C0891a c0891aH = h(i18, iG4);
                                hVar.f84868d.put(c0891aH.f84834a, c0891aH);
                            } else if (iG3 == hVar.f84866b) {
                                C0891a c0891aH2 = h(i18, iG4);
                                hVar.f84870f.put(c0891aH2.f84834a, c0891aH2);
                            }
                            break;
                        case 19:
                            if (iG3 == hVar.f84865a) {
                                c cVarI = i(i18);
                                hVar.f84869e.put(cVarI.f84844a, cVarI);
                            } else if (iG3 == hVar.f84866b) {
                                c cVarI2 = i(i18);
                                hVar.f84871g.put(cVarI2.f84844a, cVarI2);
                            }
                            break;
                        case 20:
                            if (iG3 == hVar.f84865a) {
                                i18.o(4);
                                boolean zF2 = i18.f();
                                i18.o(3);
                                int iG20 = i18.g(16);
                                int iG21 = i18.g(16);
                                if (zF2) {
                                    int iG22 = i18.g(16);
                                    int iG23 = i18.g(16);
                                    int iG24 = i18.g(16);
                                    i14 = iG23;
                                    iG = i18.g(16);
                                    i16 = iG24;
                                    i15 = iG22;
                                } else {
                                    i14 = iG20;
                                    iG = iG21;
                                    i15 = 0;
                                    i16 = 0;
                                }
                                hVar.f84872h = new b(iG20, iG21, i15, i14, i16, iG);
                            }
                            break;
                    }
                    i18.p(iD - i18.d());
                }
                i17 = 8;
            }
        }
        d dVar4 = hVar.f84873i;
        if (dVar4 == null) {
            E.b bVar2 = E.f22670b;
            cVar = new p450w4.c(l0.f22820e, C.TIME_UNSET, C.TIME_UNSET);
        } else {
            b bVar3 = hVar.f84872h;
            if (bVar3 == null) {
                bVar3 = this.f84830d;
            }
            Bitmap bitmap = this.f84833g;
            Canvas canvas2 = this.f84829c;
            if (bitmap == null || bVar3.f84838a + 1 != bitmap.getWidth() || bVar3.f84839b + 1 != this.f84833g.getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar3.f84838a + 1, bVar3.f84839b + 1, Bitmap.Config.ARGB_8888);
                this.f84833g = bitmapCreateBitmap;
                canvas2.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList = new ArrayList();
            int i23 = 0;
            while (true) {
                SparseArray<e> sparseArray5 = dVar4.f84850c;
                if (i23 < sparseArray5.size()) {
                    canvas2.save();
                    e eVarValueAt = sparseArray5.valueAt(i23);
                    f fVar3 = hVar.f84867c.get(sparseArray5.keyAt(i23));
                    int i24 = eVarValueAt.f84851a + bVar3.f84840c;
                    int i25 = eVarValueAt.f84852b + bVar3.f84842e;
                    int iMin = Math.min(fVar3.f84855c + i24, bVar3.f84841d);
                    int i26 = fVar3.f84856d;
                    int i27 = i25 + i26;
                    boolean z11 = z10;
                    canvas2.clipRect(i24, i25, iMin, Math.min(i27, bVar3.f84843f));
                    SparseArray<C0891a> sparseArray6 = hVar.f84868d;
                    int i28 = fVar3.f84858f;
                    C0891a c0891a = sparseArray6.get(i28);
                    if (c0891a == null && (c0891a = hVar.f84870f.get(i28)) == null) {
                        c0891a = this.f84831e;
                    }
                    int i29 = 0;
                    while (true) {
                        SparseArray<g> sparseArray7 = fVar3.f84862j;
                        d dVar5 = dVar4;
                        if (i29 < sparseArray7.size()) {
                            int iKeyAt = sparseArray7.keyAt(i29);
                            g gVarValueAt = sparseArray7.valueAt(i29);
                            c cVar2 = hVar.f84869e.get(iKeyAt);
                            if (cVar2 == null) {
                                cVar2 = hVar.f84871g.get(iKeyAt);
                            }
                            if (cVar2 != null) {
                                Paint paint = cVar2.f84845b ? null : this.f84827a;
                                int i30 = gVarValueAt.f84863a + i24;
                                int i31 = gVarValueAt.f84864b + i25;
                                int i32 = i24;
                                int i33 = fVar3.f84857e;
                                canvas = canvas2;
                                int[] iArr = i33 == 3 ? c0891a.f84837d : i33 == 2 ? c0891a.f84836c : c0891a.f84835b;
                                i13 = i32;
                                Paint paint2 = paint;
                                g(cVar2.f84846c, iArr, i33, i30, i31, paint2, canvas);
                                g(cVar2.f84847d, iArr, i33, i30, i31 + 1, paint2, canvas);
                            } else {
                                canvas = canvas2;
                                i13 = i24;
                            }
                            i29++;
                            i24 = i13;
                            i25 = i25;
                            i26 = i26;
                            i27 = i27;
                            canvas2 = canvas;
                            dVar4 = dVar5;
                            i23 = i23;
                            hVar = hVar;
                        } else {
                            int i34 = i23;
                            h hVar2 = hVar;
                            Canvas canvas3 = canvas2;
                            int i35 = i25;
                            int i36 = i24;
                            int i37 = i26;
                            int i38 = i27;
                            boolean z12 = fVar3.f84854b;
                            int i39 = fVar3.f84855c;
                            if (z12) {
                                int i40 = fVar3.f84857e;
                                if (i40 == 3) {
                                    i12 = c0891a.f84837d[fVar3.f84859g];
                                    c12 = 2;
                                } else {
                                    c12 = 2;
                                    i12 = i40 == 2 ? c0891a.f84836c[fVar3.f84860h] : c0891a.f84835b[fVar3.f84861i];
                                }
                                Paint paint3 = this.f84828b;
                                paint3.setColor(i12);
                                c10 = 3;
                                c11 = c12;
                                canvas2 = canvas3;
                                canvas2.drawRect(i36, i35, i36 + i39, i38, paint3);
                            } else {
                                canvas2 = canvas3;
                                c10 = 3;
                                c11 = 2;
                            }
                            B3.a.C0012a c0012a = new B3.a.C0012a();
                            c0012a.f852b = Bitmap.createBitmap(this.f84833g, i36, i35, i39, i37);
                            c0012a.f851a = null;
                            float f10 = bVar3.f84838a;
                            c0012a.f858h = i36 / f10;
                            c0012a.f859i = 0;
                            float f11 = bVar3.f84839b;
                            c0012a.f855e = i35 / f11;
                            c0012a.f856f = 0;
                            c0012a.f857g = 0;
                            c0012a.l = i39 / f10;
                            c0012a.f862m = i37 / f11;
                            arrayList.add(c0012a.a());
                            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                            canvas2.restore();
                            i23 = i34 + 1;
                            z10 = z11;
                            dVar4 = dVar5;
                            hVar = hVar2;
                        }
                    }
                } else {
                    cVar = new p450w4.c(arrayList, C.TIME_UNSET, C.TIME_UNSET);
                }
            }
        }
        interfaceC0997o.accept(cVar);
    }

    @Override // p450w4.n
    public final void reset() {
        h hVar = this.f84832f;
        hVar.f84867c.clear();
        hVar.f84868d.clear();
        hVar.f84869e.clear();
        hVar.f84870f.clear();
        hVar.f84871g.clear();
        hVar.f84872h = null;
        hVar.f84873i = null;
    }
}
