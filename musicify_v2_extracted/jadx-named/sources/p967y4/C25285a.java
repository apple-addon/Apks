package p967y4;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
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

/* JADX INFO: renamed from: y4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25285a implements InterfaceC24308n {

    /* JADX INFO: renamed from: h */
    public static final byte[] f86710h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i */
    public static final byte[] f86711i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j */
    public static final byte[] f86712j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a */
    public final Paint f86713a;

    /* JADX INFO: renamed from: b */
    public final Paint f86714b;

    /* JADX INFO: renamed from: c */
    public final Canvas f86715c;

    /* JADX INFO: renamed from: d */
    public final b f86716d;

    /* JADX INFO: renamed from: e */
    public final a f86717e;

    /* JADX INFO: renamed from: f */
    public final h f86718f;

    /* JADX INFO: renamed from: g */
    public Bitmap f86719g;

    /* JADX INFO: renamed from: y4.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f86720a;

        /* JADX INFO: renamed from: b */
        public final int[] f86721b;

        /* JADX INFO: renamed from: c */
        public final int[] f86722c;

        /* JADX INFO: renamed from: d */
        public final int[] f86723d;

        public a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f86720a = i10;
            this.f86721b = iArr;
            this.f86722c = iArr2;
            this.f86723d = iArr3;
        }
    }

    /* JADX INFO: renamed from: y4.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f86724a;

        /* JADX INFO: renamed from: b */
        public final int f86725b;

        /* JADX INFO: renamed from: c */
        public final int f86726c;

        /* JADX INFO: renamed from: d */
        public final int f86727d;

        /* JADX INFO: renamed from: e */
        public final int f86728e;

        /* JADX INFO: renamed from: f */
        public final int f86729f;

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f86724a = i10;
            this.f86725b = i11;
            this.f86726c = i12;
            this.f86727d = i13;
            this.f86728e = i14;
            this.f86729f = i15;
        }
    }

    /* JADX INFO: renamed from: y4.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f86730a;

        /* JADX INFO: renamed from: b */
        public final boolean f86731b;

        /* JADX INFO: renamed from: c */
        public final byte[] f86732c;

        /* JADX INFO: renamed from: d */
        public final byte[] f86733d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f86730a = i10;
            this.f86731b = z10;
            this.f86732c = bArr;
            this.f86733d = bArr2;
        }
    }

    /* JADX INFO: renamed from: y4.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final int f86734a;

        /* JADX INFO: renamed from: b */
        public final int f86735b;

        /* JADX INFO: renamed from: c */
        public final SparseArray<e> f86736c;

        public d(int i10, int i11, SparseArray sparseArray) {
            this.f86734a = i10;
            this.f86735b = i11;
            this.f86736c = sparseArray;
        }
    }

    /* JADX INFO: renamed from: y4.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final int f86737a;

        /* JADX INFO: renamed from: b */
        public final int f86738b;

        public e(int i10, int i11) {
            this.f86737a = i10;
            this.f86738b = i11;
        }
    }

    /* JADX INFO: renamed from: y4.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final int f86739a;

        /* JADX INFO: renamed from: b */
        public final boolean f86740b;

        /* JADX INFO: renamed from: c */
        public final int f86741c;

        /* JADX INFO: renamed from: d */
        public final int f86742d;

        /* JADX INFO: renamed from: e */
        public final int f86743e;

        /* JADX INFO: renamed from: f */
        public final int f86744f;

        /* JADX INFO: renamed from: g */
        public final int f86745g;

        /* JADX INFO: renamed from: h */
        public final int f86746h;

        /* JADX INFO: renamed from: i */
        public final int f86747i;

        /* JADX INFO: renamed from: j */
        public final SparseArray<g> f86748j;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, SparseArray sparseArray) {
            this.f86739a = i10;
            this.f86740b = z10;
            this.f86741c = i11;
            this.f86742d = i12;
            this.f86743e = i13;
            this.f86744f = i14;
            this.f86745g = i15;
            this.f86746h = i16;
            this.f86747i = i17;
            this.f86748j = sparseArray;
        }
    }

    /* JADX INFO: renamed from: y4.a$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final int f86749a;

        /* JADX INFO: renamed from: b */
        public final int f86750b;

        public g(int i10, int i11) {
            this.f86749a = i10;
            this.f86750b = i11;
        }
    }

    /* JADX INFO: renamed from: y4.a$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final int f86751a;

        /* JADX INFO: renamed from: b */
        public final int f86752b;

        /* JADX INFO: renamed from: c */
        public final SparseArray<f> f86753c = new SparseArray<>();

        /* JADX INFO: renamed from: d */
        public final SparseArray<a> f86754d = new SparseArray<>();

        /* JADX INFO: renamed from: e */
        public final SparseArray<c> f86755e = new SparseArray<>();

        /* JADX INFO: renamed from: f */
        public final SparseArray<a> f86756f = new SparseArray<>();

        /* JADX INFO: renamed from: g */
        public final SparseArray<c> f86757g = new SparseArray<>();

        /* JADX INFO: renamed from: h */
        public b f86758h;

        /* JADX INFO: renamed from: i */
        public d f86759i;

        public h(int i10, int i11) {
            this.f86751a = i10;
            this.f86752b = i11;
        }
    }

    public C25285a(List<byte[]> list) {
        C0497K c0497k = new C0497K(list.get(0));
        int iM877H = c0497k.m877H();
        int iM877H2 = c0497k.m877H();
        Paint paint = new Paint();
        this.f86713a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f86714b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f86715c = new Canvas();
        this.f86716d = new b(719, 575, 0, 719, 0, 575);
        this.f86717e = new a(0, new int[]{0, -1, -16777216, -8421505}, m31358d(), m31359e());
        this.f86718f = new h(iM877H, iM877H2);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m31357c(int i10, int i11, C0495I c0495i) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) c0495i.m855g(i11);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: d */
    public static int[] m31358d() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = m31360f(255, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i10] = m31360f(255, (i10 & 1) != 0 ? 127 : 0, (i10 & 2) != 0 ? 127 : 0, (i10 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: e */
    public static int[] m31359e() {
        int i10;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            if (i11 < 8) {
                iArr[i11] = m31360f(63, (i11 & 1) != 0 ? 255 : 0, (i11 & 2) != 0 ? 255 : 0, (i11 & 4) == 0 ? 0 : 255);
            } else {
                int i12 = i11 & C13449BR.explanation;
                int i13 = C13449BR.hideEllipse;
                if (i12 == 0) {
                    int i14 = ((i11 & 1) != 0 ? 85 : 0) + ((i11 & 16) != 0 ? 170 : 0);
                    int i15 = ((i11 & 2) != 0 ? 85 : 0) + ((i11 & 32) != 0 ? 170 : 0);
                    i10 = (i11 & 4) == 0 ? 0 : 85;
                    if ((i11 & 64) == 0) {
                        i13 = 0;
                    }
                    iArr[i11] = m31360f(255, i14, i15, i10 + i13);
                } else if (i12 == 8) {
                    int i16 = ((i11 & 1) != 0 ? 85 : 0) + ((i11 & 16) != 0 ? 170 : 0);
                    int i17 = ((i11 & 2) != 0 ? 85 : 0) + ((i11 & 32) != 0 ? 170 : 0);
                    i10 = (i11 & 4) == 0 ? 0 : 85;
                    if ((i11 & 64) == 0) {
                        i13 = 0;
                    }
                    iArr[i11] = m31360f(127, i16, i17, i10 + i13);
                } else if (i12 == 128) {
                    iArr[i11] = m31360f(255, ((i11 & 1) != 0 ? 43 : 0) + 127 + ((i11 & 16) != 0 ? 85 : 0), ((i11 & 2) != 0 ? 43 : 0) + 127 + ((i11 & 32) != 0 ? 85 : 0), ((i11 & 4) == 0 ? 0 : 43) + 127 + ((i11 & 64) == 0 ? 0 : 85));
                } else if (i12 == 136) {
                    iArr[i11] = m31360f(255, ((i11 & 1) != 0 ? 43 : 0) + ((i11 & 16) != 0 ? 85 : 0), ((i11 & 2) != 0 ? 43 : 0) + ((i11 & 32) != 0 ? 85 : 0), ((i11 & 4) == 0 ? 0 : 43) + ((i11 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: f */
    public static int m31360f(int i10, int i11, int i12, int i13) {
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
    /* JADX INFO: renamed from: g */
    public static void m31361g(byte[] bArr, int[] iArr, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        boolean z10;
        int iM855g;
        int iM855g2;
        char c10;
        int iM855g3;
        int iM855g4;
        int iM855g5;
        int i13;
        int iM855g6;
        int iM855g7;
        int i14;
        boolean z11;
        int iM855g8;
        C0495I c0495i = new C0495I(bArr, bArr.length);
        int i15 = i11;
        int i16 = i12;
        byte[] bArrM31357c = null;
        byte[] bArrM31357c2 = null;
        byte[] bArrM31357c3 = null;
        while (c0495i.m850b() != 0) {
            int iM855g9 = c0495i.m855g(8);
            if (iM855g9 != 240) {
                int i17 = 3;
                int i18 = 4;
                switch (iM855g9) {
                    case 16:
                        if (i10 == 3) {
                            bArr3 = bArrM31357c == null ? f86711i : bArrM31357c;
                        } else {
                            if (i10 == 2) {
                                bArr3 = bArrM31357c3 == null ? f86710h : bArrM31357c3;
                            } else {
                                bArr2 = null;
                            }
                            z10 = false;
                            while (true) {
                                iM855g = c0495i.m855g(2);
                                if (iM855g != 0) {
                                    iM855g3 = iM855g;
                                    iM855g4 = 1;
                                } else {
                                    if (c0495i.m854f()) {
                                        iM855g5 = c0495i.m855g(3) + 3;
                                        iM855g3 = c0495i.m855g(2);
                                    } else if (c0495i.m854f()) {
                                        iM855g4 = 1;
                                        iM855g3 = 0;
                                    } else {
                                        iM855g2 = c0495i.m855g(2);
                                        if (iM855g2 != 0) {
                                            c10 = 4;
                                            z10 = true;
                                            iM855g3 = 0;
                                            iM855g4 = 0;
                                        } else if (iM855g2 != 1) {
                                            c10 = 4;
                                            z10 = z10;
                                            iM855g4 = 2;
                                            iM855g3 = 0;
                                        } else if (iM855g2 != 2) {
                                            c10 = 4;
                                            z10 = z10;
                                            iM855g4 = c0495i.m855g(4) + 12;
                                            iM855g3 = c0495i.m855g(2);
                                        } else if (iM855g2 != 3) {
                                            iM855g3 = 0;
                                            iM855g4 = 0;
                                        } else {
                                            iM855g5 = c0495i.m855g(8) + 29;
                                            iM855g3 = c0495i.m855g(2);
                                        }
                                        if (iM855g4 == 0 && paint != null) {
                                            if (bArr2 != 0) {
                                                iM855g3 = bArr2[iM855g3];
                                            }
                                            paint.setColor(iArr[iM855g3]);
                                            canvas.drawRect(i15, i16, i15 + iM855g4, i16 + 1, paint);
                                        }
                                        i15 += iM855g4;
                                        if (z10) {
                                            c0495i.m851c();
                                        } else {
                                            paint = paint;
                                            z10 = z10;
                                        }
                                    }
                                    iM855g4 = iM855g5;
                                }
                                c10 = 4;
                                if (iM855g4 == 0) {
                                }
                                i15 += iM855g4;
                                if (z10) {
                                    c0495i.m851c();
                                } else {
                                    paint = paint;
                                    z10 = z10;
                                }
                            }
                        }
                        bArr2 = bArr3;
                        z10 = false;
                        while (true) {
                            iM855g = c0495i.m855g(2);
                            if (iM855g != 0) {
                                iM855g3 = iM855g;
                                iM855g4 = 1;
                            } else {
                                if (c0495i.m854f()) {
                                    iM855g5 = c0495i.m855g(3) + 3;
                                    iM855g3 = c0495i.m855g(2);
                                } else if (c0495i.m854f()) {
                                    iM855g4 = 1;
                                    iM855g3 = 0;
                                } else {
                                    iM855g2 = c0495i.m855g(2);
                                    if (iM855g2 != 0) {
                                        c10 = 4;
                                        z10 = true;
                                        iM855g3 = 0;
                                        iM855g4 = 0;
                                    } else if (iM855g2 != 1) {
                                        c10 = 4;
                                        z10 = z10;
                                        iM855g4 = 2;
                                        iM855g3 = 0;
                                    } else if (iM855g2 != 2) {
                                        c10 = 4;
                                        z10 = z10;
                                        iM855g4 = c0495i.m855g(4) + 12;
                                        iM855g3 = c0495i.m855g(2);
                                    } else if (iM855g2 != 3) {
                                        iM855g3 = 0;
                                        iM855g4 = 0;
                                    } else {
                                        iM855g5 = c0495i.m855g(8) + 29;
                                        iM855g3 = c0495i.m855g(2);
                                    }
                                    if (iM855g4 == 0) {
                                    }
                                    i15 += iM855g4;
                                    if (z10) {
                                        c0495i.m851c();
                                    } else {
                                        paint = paint;
                                        z10 = z10;
                                    }
                                }
                                iM855g4 = iM855g5;
                            }
                            c10 = 4;
                            if (iM855g4 == 0) {
                            }
                            i15 += iM855g4;
                            if (z10) {
                                c0495i.m851c();
                            } else {
                                paint = paint;
                                z10 = z10;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr4 = i10 == 3 ? bArrM31357c2 == null ? f86712j : bArrM31357c2 : null;
                        boolean z12 = false;
                        while (true) {
                            int iM855g10 = c0495i.m855g(i18);
                            if (iM855g10 != 0) {
                                z12 = z12;
                                i13 = 1;
                            } else if (c0495i.m854f()) {
                                if (c0495i.m854f()) {
                                    int iM855g11 = c0495i.m855g(2);
                                    if (iM855g11 == 0) {
                                        i13 = 1;
                                    } else if (iM855g11 == 1) {
                                        i13 = 2;
                                    } else if (iM855g11 == 2) {
                                        iM855g6 = c0495i.m855g(i18) + 9;
                                        iM855g7 = c0495i.m855g(i18);
                                    } else if (iM855g11 != i17) {
                                        z12 = z12;
                                        iM855g10 = 0;
                                        i13 = 0;
                                    } else {
                                        iM855g6 = c0495i.m855g(8) + 25;
                                        iM855g7 = c0495i.m855g(i18);
                                    }
                                    iM855g10 = 0;
                                } else {
                                    iM855g6 = c0495i.m855g(2) + i18;
                                    iM855g7 = c0495i.m855g(i18);
                                }
                                i13 = iM855g6;
                                iM855g10 = iM855g7;
                                z12 = z12;
                            } else {
                                int iM855g12 = c0495i.m855g(i17);
                                if (iM855g12 != 0) {
                                    i13 = iM855g12 + 2;
                                    iM855g10 = 0;
                                } else {
                                    z12 = true;
                                    iM855g10 = 0;
                                    i13 = 0;
                                }
                            }
                            if (i13 == 0 || paint == 0) {
                                i14 = i17;
                            } else {
                                if (bArr4 != 0) {
                                    iM855g10 = bArr4[iM855g10];
                                }
                                paint.setColor(iArr[iM855g10]);
                                i14 = i17;
                                canvas.drawRect(i15, i16, i15 + i13, i16 + 1, paint);
                            }
                            i15 += i13;
                            if (z12) {
                                c0495i.m851c();
                            } else {
                                i17 = i14;
                                z12 = z12;
                                i18 = 4;
                            }
                            break;
                        }
                        break;
                    case 18:
                        int i19 = i15;
                        boolean z13 = false;
                        while (true) {
                            int iM855g13 = c0495i.m855g(8);
                            if (iM855g13 != 0) {
                                z11 = z13;
                                iM855g8 = 1;
                            } else if (c0495i.m854f()) {
                                z11 = z13;
                                iM855g8 = c0495i.m855g(7);
                                iM855g13 = c0495i.m855g(8);
                            } else {
                                int iM855g14 = c0495i.m855g(7);
                                if (iM855g14 != 0) {
                                    z11 = z13;
                                    iM855g8 = iM855g14;
                                    iM855g13 = 0;
                                } else {
                                    z11 = true;
                                    iM855g13 = 0;
                                    iM855g8 = 0;
                                }
                            }
                            if (iM855g8 != 0 && paint != 0) {
                                paint.setColor(iArr[iM855g13]);
                                canvas.drawRect(i19, i16, i19 + iM855g8, i16 + 1, paint);
                            }
                            i19 += iM855g8;
                            if (z11) {
                                i15 = i19;
                            } else {
                                z13 = z11;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iM855g9) {
                            case 32:
                                bArrM31357c3 = m31357c(4, 4, c0495i);
                                break;
                            case 33:
                                bArrM31357c = m31357c(4, 8, c0495i);
                                break;
                            case 34:
                                bArrM31357c2 = m31357c(16, 8, c0495i);
                                break;
                        }
                        break;
                }
            } else {
                i16 += 2;
                i15 = i11;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static a m31362h(C0495I c0495i, int i10) {
        int[] iArr;
        int iM855g;
        int i11;
        int iM855g2;
        int iM855g3;
        int iM855g4;
        int i12 = 8;
        int iM855g5 = c0495i.m855g(8);
        c0495i.m863o(8);
        int i13 = 2;
        int i14 = i10 - 2;
        int i15 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrM31358d = m31358d();
        int[] iArrM31359e = m31359e();
        while (i14 > 0) {
            int iM855g6 = c0495i.m855g(i12);
            int iM855g7 = c0495i.m855g(i12);
            if ((iM855g7 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (iM855g7 & 64) != 0 ? iArrM31358d : iArrM31359e;
            }
            if ((iM855g7 & 1) != 0) {
                iM855g3 = c0495i.m855g(i12);
                iM855g4 = c0495i.m855g(i12);
                iM855g = c0495i.m855g(i12);
                iM855g2 = c0495i.m855g(i12);
                i11 = i14 - 6;
            } else {
                int iM855g8 = c0495i.m855g(6) << i13;
                int iM855g9 = c0495i.m855g(4) << 4;
                iM855g = c0495i.m855g(4) << 4;
                i11 = i14 - 4;
                iM855g2 = c0495i.m855g(i13) << 6;
                iM855g3 = iM855g8;
                iM855g4 = iM855g9;
            }
            if (iM855g3 == 0) {
                iM855g4 = i15;
                iM855g = iM855g4;
                iM855g2 = 255;
            }
            double d10 = iM855g3;
            double d11 = iM855g4 - 128;
            double d12 = iM855g - 128;
            iArr[iM855g6] = m31360f((byte) (255 - (iM855g2 & 255)), C0519d0.m996j((int) ((1.402d * d11) + d10), 0, 255), C0519d0.m996j((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255), C0519d0.m996j((int) ((d12 * 1.772d) + d10), 0, 255));
            i14 = i11;
            i15 = 0;
            iM855g5 = iM855g5;
            iArrM31359e = iArrM31359e;
            i12 = 8;
            i13 = 2;
        }
        return new a(iM855g5, iArr2, iArrM31358d, iArrM31359e);
    }

    /* JADX INFO: renamed from: i */
    public static c m31363i(C0495I c0495i) {
        byte[] bArr;
        int iM855g = c0495i.m855g(16);
        c0495i.m863o(4);
        int iM855g2 = c0495i.m855g(2);
        boolean zM854f = c0495i.m854f();
        c0495i.m863o(1);
        byte[] bArr2 = C0519d0.f1718f;
        if (iM855g2 != 1) {
            if (iM855g2 == 0) {
                int iM855g3 = c0495i.m855g(16);
                int iM855g4 = c0495i.m855g(16);
                if (iM855g3 > 0) {
                    bArr2 = new byte[iM855g3];
                    c0495i.m858j(iM855g3, bArr2);
                }
                if (iM855g4 > 0) {
                    bArr = new byte[iM855g4];
                    c0495i.m858j(iM855g4, bArr);
                }
            }
            return new c(iM855g, zM854f, bArr2, bArr);
        }
        c0495i.m863o(c0495i.m855g(8) * 16);
        bArr = bArr2;
        return new c(iM855g, zM854f, bArr2, bArr);
    }

    @Override // p924w4.InterfaceC24308n
    /* JADX INFO: renamed from: b */
    public final void mo182b(byte[] bArr, int i10, int i11, InterfaceC24308n.b bVar, InterfaceC0540o<C24297c> interfaceC0540o) {
        h hVar;
        C24297c c24297c;
        char c10;
        char c11;
        char c12;
        int i12;
        Canvas canvas;
        int i13;
        f fVar;
        int i14;
        int iM855g;
        int i15;
        int i16;
        int i17 = 8;
        boolean z10 = true;
        C0495I c0495i = new C0495I(bArr, i10 + i11);
        c0495i.m861m(i10);
        while (true) {
            int iM850b = c0495i.m850b();
            hVar = this.f86718f;
            if (iM850b >= 48 && c0495i.m855g(i17) == 15) {
                int iM855g2 = c0495i.m855g(i17);
                int iM855g3 = c0495i.m855g(16);
                int iM855g4 = c0495i.m855g(16);
                int iM852d = c0495i.m852d() + iM855g4;
                if (iM855g4 * 8 > c0495i.m850b()) {
                    C0550x.m1062g("Data field length exceeds limit");
                    c0495i.m863o(c0495i.m850b());
                } else {
                    switch (iM855g2) {
                        case 16:
                            if (iM855g3 == hVar.f86751a) {
                                d dVar = hVar.f86759i;
                                c0495i.m855g(i17);
                                int iM855g5 = c0495i.m855g(4);
                                int iM855g6 = c0495i.m855g(2);
                                c0495i.m863o(2);
                                int i18 = iM855g4 - 2;
                                SparseArray sparseArray = new SparseArray();
                                while (i18 > 0) {
                                    int iM855g7 = c0495i.m855g(i17);
                                    c0495i.m863o(i17);
                                    i18 -= 6;
                                    sparseArray.put(iM855g7, new e(c0495i.m855g(16), c0495i.m855g(16)));
                                    i17 = 8;
                                }
                                d dVar2 = new d(iM855g5, iM855g6, sparseArray);
                                if (iM855g6 != 0) {
                                    hVar.f86759i = dVar2;
                                    hVar.f86753c.clear();
                                    hVar.f86754d.clear();
                                    hVar.f86755e.clear();
                                } else if (dVar != null && dVar.f86734a != iM855g5) {
                                    hVar.f86759i = dVar2;
                                }
                            }
                            break;
                        case 17:
                            d dVar3 = hVar.f86759i;
                            if (iM855g3 == hVar.f86751a && dVar3 != null) {
                                int iM855g8 = c0495i.m855g(i17);
                                c0495i.m863o(4);
                                boolean zM854f = c0495i.m854f();
                                c0495i.m863o(3);
                                int iM855g9 = c0495i.m855g(16);
                                int iM855g10 = c0495i.m855g(16);
                                c0495i.m855g(3);
                                int iM855g11 = c0495i.m855g(3);
                                c0495i.m863o(2);
                                int iM855g12 = c0495i.m855g(i17);
                                int iM855g13 = c0495i.m855g(i17);
                                int iM855g14 = c0495i.m855g(4);
                                int iM855g15 = c0495i.m855g(2);
                                c0495i.m863o(2);
                                int i19 = iM855g4 - 10;
                                SparseArray sparseArray2 = new SparseArray();
                                while (i19 > 0) {
                                    int iM855g16 = c0495i.m855g(16);
                                    int iM855g17 = c0495i.m855g(2);
                                    c0495i.m855g(2);
                                    int iM855g18 = c0495i.m855g(12);
                                    c0495i.m863o(4);
                                    int iM855g19 = c0495i.m855g(12);
                                    int i20 = i19 - 6;
                                    if (iM855g17 == 1 || iM855g17 == 2) {
                                        c0495i.m855g(i17);
                                        c0495i.m855g(i17);
                                        i19 -= 8;
                                    } else {
                                        i19 = i20;
                                    }
                                    sparseArray2.put(iM855g16, new g(iM855g18, iM855g19));
                                }
                                f fVar2 = new f(iM855g8, zM854f, iM855g9, iM855g10, iM855g11, iM855g12, iM855g13, iM855g14, iM855g15, sparseArray2);
                                SparseArray<f> sparseArray3 = hVar.f86753c;
                                if (dVar3.f86735b == 0 && (fVar = sparseArray3.get(iM855g8)) != null) {
                                    int i21 = 0;
                                    while (true) {
                                        SparseArray<g> sparseArray4 = fVar.f86748j;
                                        if (i21 < sparseArray4.size()) {
                                            fVar2.f86748j.put(sparseArray4.keyAt(i21), sparseArray4.valueAt(i21));
                                            i21++;
                                        }
                                    }
                                }
                                sparseArray3.put(fVar2.f86739a, fVar2);
                            }
                            break;
                        case 18:
                            if (iM855g3 == hVar.f86751a) {
                                a aVarM31362h = m31362h(c0495i, iM855g4);
                                hVar.f86754d.put(aVarM31362h.f86720a, aVarM31362h);
                            } else if (iM855g3 == hVar.f86752b) {
                                a aVarM31362h2 = m31362h(c0495i, iM855g4);
                                hVar.f86756f.put(aVarM31362h2.f86720a, aVarM31362h2);
                            }
                            break;
                        case 19:
                            if (iM855g3 == hVar.f86751a) {
                                c cVarM31363i = m31363i(c0495i);
                                hVar.f86755e.put(cVarM31363i.f86730a, cVarM31363i);
                            } else if (iM855g3 == hVar.f86752b) {
                                c cVarM31363i2 = m31363i(c0495i);
                                hVar.f86757g.put(cVarM31363i2.f86730a, cVarM31363i2);
                            }
                            break;
                        case 20:
                            if (iM855g3 == hVar.f86751a) {
                                c0495i.m863o(4);
                                boolean zM854f2 = c0495i.m854f();
                                c0495i.m863o(3);
                                int iM855g20 = c0495i.m855g(16);
                                int iM855g21 = c0495i.m855g(16);
                                if (zM854f2) {
                                    int iM855g22 = c0495i.m855g(16);
                                    int iM855g23 = c0495i.m855g(16);
                                    int iM855g24 = c0495i.m855g(16);
                                    i14 = iM855g23;
                                    iM855g = c0495i.m855g(16);
                                    i16 = iM855g24;
                                    i15 = iM855g22;
                                } else {
                                    i14 = iM855g20;
                                    iM855g = iM855g21;
                                    i15 = 0;
                                    i16 = 0;
                                }
                                hVar.f86758h = new b(iM855g20, iM855g21, i15, i14, i16, iM855g);
                            }
                            break;
                    }
                    c0495i.m864p(iM852d - c0495i.m852d());
                }
                i17 = 8;
            }
        }
        d dVar4 = hVar.f86759i;
        if (dVar4 == null) {
            AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
            c24297c = new C24297c(C6809l0.f23112e, C16311C.TIME_UNSET, C16311C.TIME_UNSET);
        } else {
            b bVar3 = hVar.f86758h;
            if (bVar3 == null) {
                bVar3 = this.f86716d;
            }
            Bitmap bitmap = this.f86719g;
            Canvas canvas2 = this.f86715c;
            if (bitmap == null || bVar3.f86724a + 1 != bitmap.getWidth() || bVar3.f86725b + 1 != this.f86719g.getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar3.f86724a + 1, bVar3.f86725b + 1, Bitmap.Config.ARGB_8888);
                this.f86719g = bitmapCreateBitmap;
                canvas2.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList = new ArrayList();
            int i22 = 0;
            while (true) {
                SparseArray<e> sparseArray5 = dVar4.f86736c;
                if (i22 < sparseArray5.size()) {
                    canvas2.save();
                    e eVarValueAt = sparseArray5.valueAt(i22);
                    f fVar3 = hVar.f86753c.get(sparseArray5.keyAt(i22));
                    int i23 = eVarValueAt.f86737a + bVar3.f86726c;
                    int i24 = eVarValueAt.f86738b + bVar3.f86728e;
                    int iMin = Math.min(fVar3.f86741c + i23, bVar3.f86727d);
                    int i25 = fVar3.f86742d;
                    int i26 = i24 + i25;
                    boolean z11 = z10;
                    canvas2.clipRect(i23, i24, iMin, Math.min(i26, bVar3.f86729f));
                    SparseArray<a> sparseArray6 = hVar.f86754d;
                    int i27 = fVar3.f86744f;
                    a aVar = sparseArray6.get(i27);
                    if (aVar == null && (aVar = hVar.f86756f.get(i27)) == null) {
                        aVar = this.f86717e;
                    }
                    int i28 = 0;
                    while (true) {
                        SparseArray<g> sparseArray7 = fVar3.f86748j;
                        d dVar5 = dVar4;
                        if (i28 < sparseArray7.size()) {
                            int iKeyAt = sparseArray7.keyAt(i28);
                            g gVarValueAt = sparseArray7.valueAt(i28);
                            c cVar = hVar.f86755e.get(iKeyAt);
                            if (cVar == null) {
                                cVar = hVar.f86757g.get(iKeyAt);
                            }
                            if (cVar != null) {
                                Paint paint = cVar.f86731b ? null : this.f86713a;
                                int i29 = gVarValueAt.f86749a + i23;
                                int i30 = gVarValueAt.f86750b + i24;
                                int i31 = i23;
                                int i32 = fVar3.f86743e;
                                canvas = canvas2;
                                int[] iArr = i32 == 3 ? aVar.f86723d : i32 == 2 ? aVar.f86722c : aVar.f86721b;
                                i13 = i31;
                                Paint paint2 = paint;
                                m31361g(cVar.f86732c, iArr, i32, i29, i30, paint2, canvas);
                                m31361g(cVar.f86733d, iArr, i32, i29, i30 + 1, paint2, canvas);
                            } else {
                                canvas = canvas2;
                                i13 = i23;
                            }
                            i28++;
                            i23 = i13;
                            i24 = i24;
                            i25 = i25;
                            i26 = i26;
                            canvas2 = canvas;
                            dVar4 = dVar5;
                            i22 = i22;
                            hVar = hVar;
                        } else {
                            int i33 = i22;
                            h hVar2 = hVar;
                            Canvas canvas3 = canvas2;
                            int i34 = i24;
                            int i35 = i23;
                            int i36 = i25;
                            int i37 = i26;
                            boolean z12 = fVar3.f86740b;
                            int i38 = fVar3.f86741c;
                            if (z12) {
                                int i39 = fVar3.f86743e;
                                if (i39 == 3) {
                                    i12 = aVar.f86723d[fVar3.f86745g];
                                    c12 = 2;
                                } else {
                                    c12 = 2;
                                    i12 = i39 == 2 ? aVar.f86722c[fVar3.f86746h] : aVar.f86721b[fVar3.f86747i];
                                }
                                Paint paint3 = this.f86714b;
                                paint3.setColor(i12);
                                c10 = 3;
                                c11 = c12;
                                canvas2 = canvas3;
                                canvas2.drawRect(i35, i34, i35 + i38, i37, paint3);
                            } else {
                                canvas2 = canvas3;
                                c10 = 3;
                                c11 = 2;
                            }
                            C0229a.a aVar2 = new C0229a.a();
                            aVar2.f832b = Bitmap.createBitmap(this.f86719g, i35, i34, i38, i36);
                            aVar2.f831a = null;
                            float f10 = bVar3.f86724a;
                            aVar2.f838h = i35 / f10;
                            aVar2.f839i = 0;
                            float f11 = bVar3.f86725b;
                            aVar2.f835e = i34 / f11;
                            aVar2.f836f = 0;
                            aVar2.f837g = 0;
                            aVar2.f842l = i38 / f10;
                            aVar2.f843m = i36 / f11;
                            arrayList.add(aVar2.m477a());
                            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                            canvas2.restore();
                            i22 = i33 + 1;
                            z10 = z11;
                            dVar4 = dVar5;
                            hVar = hVar2;
                        }
                    }
                } else {
                    c24297c = new C24297c(arrayList, C16311C.TIME_UNSET, C16311C.TIME_UNSET);
                }
            }
        }
        interfaceC0540o.accept(c24297c);
    }

    @Override // p924w4.InterfaceC24308n
    public final void reset() {
        h hVar = this.f86718f;
        hVar.f86753c.clear();
        hVar.f86754d.clear();
        hVar.f86755e.clear();
        hVar.f86756f.clear();
        hVar.f86757g.clear();
        hVar.f86758h = null;
        hVar.f86759i = null;
    }
}
