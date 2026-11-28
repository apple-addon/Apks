package p470x4;

import A3.f;
import C3.C0994l;
import C3.C1005x;
import C3.I;
import C3.K;
import Dg.i;
import U3.m;
import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.apple.android.music.playback.BR;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p470x4.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K f82935h = new K();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final I f82936i = new I();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f82937j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f82938k;
    public final C0886b[] l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0886b f82939m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List<B3.a> f82940n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List<B3.a> f82941o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f82942p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f82943q;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final m f82944c = new m(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final B3.a f82945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f82946b;

        public a(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f10, int i10, float f11, int i11, boolean z10, int i12, int i13) {
            B3.a.C0012a c0012a = new B3.a.C0012a();
            c0012a.f851a = spannableStringBuilder;
            c0012a.f852b = null;
            c0012a.f853c = alignment;
            c0012a.f855e = f10;
            c0012a.f856f = 0;
            c0012a.f857g = i10;
            c0012a.f858h = f11;
            c0012a.f859i = i11;
            c0012a.l = -3.4028235E38f;
            if (z10) {
                c0012a.f864o = i12;
                c0012a.f863n = true;
            }
            this.f82945a = c0012a.a();
            this.f82946b = i13;
        }
    }

    /* JADX INFO: renamed from: x4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0886b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final boolean[] f82947A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static final int[] f82948B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static final int[] f82949C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final int[] f82950D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final int[] f82951E;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f82952v = c(2, 2, 2, 0);
        public static final int w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int[] f82953x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final int[] f82954y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final int[] f82955z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f82956a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SpannableStringBuilder f82957b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f82958c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f82959d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f82960e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f82961f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f82962g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f82963h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f82964i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f82965j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f82966k;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f82967m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f82968n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f82969o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f82970p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f82971q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f82972r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f82973s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f82974t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f82975u;

        static {
            int iC = c(0, 0, 0, 0);
            w = iC;
            int iC2 = c(0, 0, 0, 3);
            f82953x = new int[]{0, 0, 0, 0, 0, 2, 0};
            f82954y = new int[]{0, 0, 0, 0, 0, 0, 2};
            f82955z = new int[]{3, 3, 3, 3, 3, 3, 1};
            f82947A = new boolean[]{false, false, false, true, true, true, false};
            f82948B = new int[]{iC, iC2, iC, iC, iC2, iC, iC};
            f82949C = new int[]{0, 1, 2, 3, 4, 3, 4};
            f82950D = new int[]{0, 0, 0, 0, 0, 3, 3};
            f82951E = new int[]{iC, iC, iC, iC, iC, iC2, iC2};
        }

        public C0886b() {
            d();
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        public static int c(int i10, int i11, int i12, int i13) {
            int i14;
            F3.m.s(i10, 4);
            F3.m.s(i11, 4);
            F3.m.s(i12, 4);
            F3.m.s(i13, 4);
            if (i13 == 0 || i13 == 1) {
                i14 = 255;
            } else if (i13 == 2) {
                i14 = 127;
            } else if (i13 != 3) {
                i14 = 255;
            } else {
                i14 = 0;
            }
            return Color.argb(i14, i10 > 1 ? 255 : 0, i11 > 1 ? 255 : 0, i12 > 1 ? 255 : 0);
        }

        public final void a(char c10) {
            SpannableStringBuilder spannableStringBuilder = this.f82957b;
            if (c10 != '\n') {
                spannableStringBuilder.append(c10);
                return;
            }
            ArrayList arrayList = this.f82956a;
            arrayList.add(b());
            spannableStringBuilder.clear();
            if (this.f82969o != -1) {
                this.f82969o = 0;
            }
            if (this.f82970p != -1) {
                this.f82970p = 0;
            }
            if (this.f82971q != -1) {
                this.f82971q = 0;
            }
            if (this.f82973s != -1) {
                this.f82973s = 0;
            }
            while (true) {
                if (arrayList.size() < this.f82965j && arrayList.size() < 15) {
                    this.f82975u = arrayList.size();
                    return;
                }
                arrayList.remove(0);
            }
        }

        public final SpannableString b() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f82957b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f82969o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f82969o, length, 33);
                }
                if (this.f82970p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f82970p, length, 33);
                }
                if (this.f82971q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f82972r), this.f82971q, length, 33);
                }
                if (this.f82973s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f82974t), this.f82973s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public final void d() {
            this.f82956a.clear();
            this.f82957b.clear();
            this.f82969o = -1;
            this.f82970p = -1;
            this.f82971q = -1;
            this.f82973s = -1;
            this.f82975u = 0;
            this.f82958c = false;
            this.f82959d = false;
            this.f82960e = 4;
            this.f82961f = false;
            this.f82962g = 0;
            this.f82963h = 0;
            this.f82964i = 0;
            this.f82965j = 15;
            this.f82966k = 0;
            this.l = 0;
            this.f82967m = 0;
            int i10 = w;
            this.f82968n = i10;
            this.f82972r = f82952v;
            this.f82974t = i10;
        }

        public final void e(boolean z10, boolean z11) {
            int i10 = this.f82969o;
            SpannableStringBuilder spannableStringBuilder = this.f82957b;
            if (i10 != -1) {
                if (!z10) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f82969o, spannableStringBuilder.length(), 33);
                    this.f82969o = -1;
                }
            } else if (z10) {
                this.f82969o = spannableStringBuilder.length();
            }
            if (this.f82970p == -1) {
                if (z11) {
                    this.f82970p = spannableStringBuilder.length();
                }
            } else {
                if (z11) {
                    return;
                }
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f82970p, spannableStringBuilder.length(), 33);
                this.f82970p = -1;
            }
        }

        public final void f(int i10, int i11) {
            int i12 = this.f82971q;
            SpannableStringBuilder spannableStringBuilder = this.f82957b;
            if (i12 != -1 && this.f82972r != i10) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f82972r), this.f82971q, spannableStringBuilder.length(), 33);
            }
            if (i10 != f82952v) {
                this.f82971q = spannableStringBuilder.length();
                this.f82972r = i10;
            }
            if (this.f82973s != -1 && this.f82974t != i11) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f82974t), this.f82973s, spannableStringBuilder.length(), 33);
            }
            if (i11 != w) {
                this.f82973s = spannableStringBuilder.length();
                this.f82974t = i11;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f82976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f82977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f82978c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f82979d = 0;

        public c(int i10, int i11) {
            this.f82976a = i10;
            this.f82977b = i11;
            this.f82978c = new byte[(i11 * 2) - 1];
        }
    }

    public b(int i10, List<byte[]> list) {
        this.f82938k = i10 == -1 ? 1 : i10;
        if (list != null) {
            byte[] bArr = C0994l.f1775a;
            if (list.size() == 1 && list.get(0).length == 1) {
                byte b10 = list.get(0)[0];
            }
        }
        this.l = new C0886b[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.l[i11] = new C0886b();
        }
        this.f82939m = this.l[0];
    }

    @Override // p470x4.c
    public final i c() {
        List<B3.a> list = this.f82940n;
        this.f82941o = list;
        list.getClass();
        return new i(list);
    }

    @Override // p470x4.c
    public final void d(x4.c.a aVar) {
        ByteBuffer byteBuffer = aVar.f6068d;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        K k10 = this.f82935h;
        k10.L(bArrArray, iLimit);
        while (k10.a() >= 3) {
            int iA = k10.A();
            int i10 = iA & 3;
            boolean z10 = (iA & 4) == 4;
            byte bA = (byte) k10.A();
            byte bA2 = (byte) k10.A();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        g();
                        int i11 = (bA & 192) >> 6;
                        int i12 = this.f82937j;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            i();
                            C1005x.g("Sequence number discontinuity. previous=" + this.f82937j + " current=" + i11);
                        }
                        this.f82937j = i11;
                        int i13 = bA & 63;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        c cVar = new c(i11, i13);
                        this.f82942p = cVar;
                        cVar.f82979d = 1;
                        cVar.f82978c[0] = bA2;
                    } else {
                        F3.m.n(i10 == 2);
                        c cVar2 = this.f82942p;
                        if (cVar2 == null) {
                            C1005x.d("Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr = cVar2.f82978c;
                            int i14 = cVar2.f82979d;
                            int i15 = i14 + 1;
                            cVar2.f82979d = i15;
                            bArr[i14] = bA;
                            cVar2.f82979d = i14 + 2;
                            bArr[i15] = bA2;
                        }
                    }
                    c cVar3 = this.f82942p;
                    if (cVar3.f82979d == (cVar3.f82977b * 2) - 1) {
                        g();
                    }
                }
            }
        }
    }

    @Override // p470x4.c
    public final boolean f() {
        return this.f82940n != this.f82941o;
    }

    @Override // p470x4.c, H3.d
    public final void flush() {
        super.flush();
        this.f82940n = null;
        this.f82941o = null;
        this.f82943q = 0;
        this.f82939m = this.l[0];
        i();
        this.f82942p = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:229:0x0539  */
    public final void g() {
        boolean z10;
        char c10;
        c cVar = this.f82942p;
        if (cVar == null) {
            return;
        }
        int i10 = 2;
        boolean z11 = true;
        if (cVar.f82979d != (cVar.f82977b * 2) - 1) {
            C1005x.b("DtvCcPacket ended prematurely; size is " + ((this.f82942p.f82977b * 2) - 1) + ", but current index is " + this.f82942p.f82979d + " (sequence number " + this.f82942p.f82976a + ");");
        }
        c cVar2 = this.f82942p;
        byte[] bArr = cVar2.f82978c;
        int i11 = cVar2.f82979d;
        I i12 = this.f82936i;
        i12.l(bArr, i11);
        boolean z12 = false;
        while (i12.b() > 0) {
            int i13 = 3;
            int iG = i12.g(3);
            int iG2 = i12.g(5);
            int i14 = 7;
            if (iG == 7) {
                i12.o(i10);
                iG = i12.g(6);
                if (iG < 7) {
                    f.f(iG, "Invalid extended service number: ");
                }
            }
            if (iG2 == 0) {
                if (iG != 0) {
                    C1005x.g("serviceNumber is non-zero (" + iG + ") when blockSize is 0");
                }
                if (z12) {
                    this.f82940n = h();
                }
                this.f82942p = null;
            }
            if (iG != this.f82938k) {
                i12.p(iG2);
            } else {
                int iE = (iG2 * 8) + i12.e();
                while (i12.e() < iE) {
                    int iG3 = i12.g(8);
                    if (iG3 != 16) {
                        if (iG3 <= 31) {
                            if (iG3 != 0) {
                                if (iG3 == i13) {
                                    this.f82940n = h();
                                } else if (iG3 != 8) {
                                    switch (iG3) {
                                        case 12:
                                            i();
                                            break;
                                        case 13:
                                            this.f82939m.a('\n');
                                            break;
                                        case 14:
                                            break;
                                        default:
                                            if (iG3 >= 17 && iG3 <= 23) {
                                                C1005x.g("Currently unsupported COMMAND_EXT1 Command: " + iG3);
                                                i12.o(8);
                                            } else if (iG3 < 24 || iG3 > 31) {
                                                f.f(iG3, "Invalid C0 command: ");
                                            } else {
                                                C1005x.g("Currently unsupported COMMAND_P16 Command: " + iG3);
                                                i12.o(16);
                                            }
                                            break;
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.f82939m.f82957b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                        } else if (iG3 <= 127) {
                            if (iG3 == 127) {
                                this.f82939m.a((char) 9835);
                            } else {
                                this.f82939m.a((char) (iG3 & 255));
                            }
                            z12 = true;
                        } else {
                            if (iG3 <= 159) {
                                C0886b[] c0886bArr = this.l;
                                switch (iG3) {
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case BR.errorMode /* 133 */:
                                    case 134:
                                    case 135:
                                        i13 = i13;
                                        z10 = true;
                                        int i15 = iG3 - 128;
                                        if (this.f82943q != i15) {
                                            this.f82943q = i15;
                                            this.f82939m = c0886bArr[i15];
                                        }
                                        break;
                                    case BR.explanation /* 136 */:
                                        i13 = i13;
                                        z10 = true;
                                        for (int i16 = 1; i16 <= 8; i16++) {
                                            if (i12.f()) {
                                                C0886b c0886b = c0886bArr[8 - i16];
                                                c0886b.f82956a.clear();
                                                c0886b.f82957b.clear();
                                                c0886b.f82969o = -1;
                                                c0886b.f82970p = -1;
                                                c0886b.f82971q = -1;
                                                c0886b.f82973s = -1;
                                                c0886b.f82975u = 0;
                                            }
                                        }
                                        break;
                                    case BR.explicit /* 137 */:
                                        i13 = i13;
                                        for (int i17 = 1; i17 <= 8; i17++) {
                                            if (i12.f()) {
                                                c0886bArr[8 - i17].f82959d = true;
                                            }
                                        }
                                        z10 = true;
                                        break;
                                    case 138:
                                        i13 = i13;
                                        for (int i18 = 1; i18 <= 8; i18++) {
                                            if (i12.f()) {
                                                c0886bArr[8 - i18].f82959d = false;
                                            }
                                        }
                                        z10 = true;
                                        break;
                                    case BR.extendGradientColor /* 139 */:
                                        i13 = i13;
                                        for (int i19 = 1; i19 <= 8; i19++) {
                                            if (i12.f()) {
                                                C0886b c0886b2 = c0886bArr[8 - i19];
                                                c0886b2.f82959d = !c0886b2.f82959d;
                                            }
                                        }
                                        z10 = true;
                                        break;
                                    case 140:
                                        i13 = i13;
                                        for (int i20 = 1; i20 <= 8; i20++) {
                                            if (i12.f()) {
                                                c0886bArr[8 - i20].d();
                                            }
                                        }
                                        z10 = true;
                                        break;
                                    case 141:
                                        i13 = i13;
                                        i12.o(8);
                                        z10 = true;
                                        break;
                                    case 142:
                                        i13 = i13;
                                        z10 = true;
                                        break;
                                    case 143:
                                        i13 = i13;
                                        i();
                                        z10 = true;
                                        break;
                                    case 144:
                                        if (this.f82939m.f82958c) {
                                            i12.g(4);
                                            i12.g(2);
                                            i12.g(2);
                                            boolean zF = i12.f();
                                            boolean zF2 = i12.f();
                                            i13 = 3;
                                            i12.g(3);
                                            i12.g(3);
                                            this.f82939m.e(zF, zF2);
                                        } else {
                                            i12.o(16);
                                            i13 = 3;
                                        }
                                        z10 = true;
                                        break;
                                    case BR.footerAction /* 145 */:
                                        if (this.f82939m.f82958c) {
                                            int iC = C0886b.c(i12.g(2), i12.g(2), i12.g(2), i12.g(2));
                                            int iC2 = C0886b.c(i12.g(2), i12.g(2), i12.g(2), i12.g(2));
                                            i12.o(2);
                                            C0886b.c(i12.g(2), i12.g(2), i12.g(2), 0);
                                            this.f82939m.f(iC, iC2);
                                        } else {
                                            i12.o(24);
                                        }
                                        i13 = 3;
                                        z10 = true;
                                        break;
                                    case BR.footnote /* 146 */:
                                        if (this.f82939m.f82958c) {
                                            i12.o(4);
                                            int iG4 = i12.g(4);
                                            i12.o(2);
                                            i12.g(6);
                                            C0886b c0886b3 = this.f82939m;
                                            if (c0886b3.f82975u != iG4) {
                                                c0886b3.a('\n');
                                            }
                                            c0886b3.f82975u = iG4;
                                        } else {
                                            i12.o(16);
                                        }
                                        i13 = 3;
                                        z10 = true;
                                        break;
                                    case BR.forceLyricsButtonEnabled /* 147 */:
                                    case BR.foregroundDrawable /* 148 */:
                                    case BR.frequencyTxt /* 149 */:
                                    case BR.friendsSetting /* 150 */:
                                    default:
                                        f.f(iG3, "Invalid C1 command: ");
                                        i13 = i13;
                                        z10 = true;
                                        break;
                                    case BR.fullName /* 151 */:
                                        if (this.f82939m.f82958c) {
                                            int iC3 = C0886b.c(i12.g(2), i12.g(2), i12.g(2), i12.g(2));
                                            i12.g(2);
                                            C0886b.c(i12.g(2), i12.g(2), i12.g(2), 0);
                                            i12.f();
                                            i12.f();
                                            i12.g(2);
                                            i12.g(2);
                                            int iG5 = i12.g(2);
                                            i12.o(8);
                                            C0886b c0886b4 = this.f82939m;
                                            c0886b4.f82968n = iC3;
                                            c0886b4.f82966k = iG5;
                                        } else {
                                            i12.o(32);
                                        }
                                        i13 = 3;
                                        z10 = true;
                                        break;
                                    case BR.genre /* 152 */:
                                    case BR.gradientColorOverride /* 153 */:
                                    case BR.hasArtistLink /* 154 */:
                                    case BR.hasCollab /* 155 */:
                                    case BR.hasNext /* 156 */:
                                    case BR.hasOwnerRequestedToFollow /* 157 */:
                                    case BR.hasPrevious /* 158 */:
                                    case BR.hasProfile /* 159 */:
                                        int i21 = iG3 - 152;
                                        C0886b c0886b5 = c0886bArr[i21];
                                        i12.o(i10);
                                        boolean zF3 = i12.f();
                                        i12.o(i10);
                                        int iG6 = i12.g(i13);
                                        boolean zF4 = i12.f();
                                        int iG7 = i12.g(i14);
                                        int iG8 = i12.g(8);
                                        int iG9 = i12.g(4);
                                        int iG10 = i12.g(4);
                                        i12.o(i10);
                                        i12.o(6);
                                        i12.o(i10);
                                        int iG11 = i12.g(i13);
                                        int iG12 = i12.g(i13);
                                        c0886b5.f82958c = true;
                                        c0886b5.f82959d = zF3;
                                        c0886b5.f82960e = iG6;
                                        c0886b5.f82961f = zF4;
                                        c0886b5.f82962g = iG7;
                                        c0886b5.f82963h = iG8;
                                        c0886b5.f82964i = iG9;
                                        int i22 = iG10 + 1;
                                        if (c0886b5.f82965j != i22) {
                                            c0886b5.f82965j = i22;
                                            while (true) {
                                                ArrayList arrayList = c0886b5.f82956a;
                                                if (arrayList.size() >= c0886b5.f82965j || arrayList.size() >= 15) {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (iG11 != 0 && c0886b5.l != iG11) {
                                            c0886b5.l = iG11;
                                            int i23 = iG11 - 1;
                                            int i24 = C0886b.f82948B[i23];
                                            boolean z13 = C0886b.f82947A[i23];
                                            int i25 = C0886b.f82954y[i23];
                                            int i26 = C0886b.f82955z[i23];
                                            int i27 = C0886b.f82953x[i23];
                                            c0886b5.f82968n = i24;
                                            c0886b5.f82966k = i27;
                                        }
                                        if (iG12 != 0 && c0886b5.f82967m != iG12) {
                                            c0886b5.f82967m = iG12;
                                            int i28 = iG12 - 1;
                                            int i29 = C0886b.f82950D[i28];
                                            int i30 = C0886b.f82949C[i28];
                                            c0886b5.e(false, false);
                                            c0886b5.f(C0886b.f82952v, C0886b.f82951E[i28]);
                                        }
                                        if (this.f82943q != i21) {
                                            this.f82943q = i21;
                                            this.f82939m = c0886bArr[i21];
                                        }
                                        i13 = 3;
                                        z10 = true;
                                        break;
                                }
                            } else {
                                i13 = i13;
                                z10 = true;
                                if (iG3 <= 255) {
                                    this.f82939m.a((char) (iG3 & 255));
                                } else {
                                    f.f(iG3, "Invalid base command: ");
                                }
                                i10 = 2;
                                i14 = 7;
                            }
                            z12 = z10;
                            i10 = 2;
                            i14 = 7;
                        }
                        z10 = true;
                    } else {
                        i13 = i13;
                        z10 = true;
                        int iG13 = i12.g(8);
                        if (iG13 <= 31) {
                            i14 = 7;
                            if (iG13 > 7) {
                                if (iG13 <= 15) {
                                    i12.o(8);
                                } else if (iG13 <= 23) {
                                    i12.o(16);
                                } else if (iG13 <= 31) {
                                    i12.o(24);
                                }
                            }
                        } else {
                            i14 = 7;
                            if (iG13 <= 127) {
                                if (iG13 == 32) {
                                    this.f82939m.a(' ');
                                } else if (iG13 == 33) {
                                    this.f82939m.a((char) 160);
                                } else if (iG13 == 37) {
                                    this.f82939m.a((char) 8230);
                                } else if (iG13 == 42) {
                                    this.f82939m.a((char) 352);
                                } else if (iG13 == 44) {
                                    this.f82939m.a((char) 338);
                                } else if (iG13 == 63) {
                                    this.f82939m.a((char) 376);
                                } else if (iG13 == 57) {
                                    this.f82939m.a((char) 8482);
                                } else if (iG13 == 58) {
                                    this.f82939m.a((char) 353);
                                } else if (iG13 == 60) {
                                    this.f82939m.a((char) 339);
                                } else if (iG13 != 61) {
                                    switch (iG13) {
                                        case 48:
                                            this.f82939m.a((char) 9608);
                                            break;
                                        case 49:
                                            this.f82939m.a((char) 8216);
                                            break;
                                        case 50:
                                            this.f82939m.a((char) 8217);
                                            break;
                                        case 51:
                                            this.f82939m.a((char) 8220);
                                            break;
                                        case 52:
                                            this.f82939m.a((char) 8221);
                                            break;
                                        case 53:
                                            this.f82939m.a((char) 8226);
                                            break;
                                        default:
                                            switch (iG13) {
                                                case BR.drawableResId /* 118 */:
                                                    this.f82939m.a((char) 8539);
                                                    break;
                                                case BR.duration /* 119 */:
                                                    this.f82939m.a((char) 8540);
                                                    break;
                                                case 120:
                                                    this.f82939m.a((char) 8541);
                                                    break;
                                                case 121:
                                                    this.f82939m.a((char) 8542);
                                                    break;
                                                case 122:
                                                    this.f82939m.a((char) 9474);
                                                    break;
                                                case BR.elapsedTimeFormatted /* 123 */:
                                                    this.f82939m.a((char) 9488);
                                                    break;
                                                case 124:
                                                    this.f82939m.a((char) 9492);
                                                    break;
                                                case 125:
                                                    this.f82939m.a((char) 9472);
                                                    break;
                                                case 126:
                                                    this.f82939m.a((char) 9496);
                                                    break;
                                                case 127:
                                                    this.f82939m.a((char) 9484);
                                                    break;
                                                default:
                                                    f.f(iG13, "Invalid G2 character: ");
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    this.f82939m.a((char) 8480);
                                }
                                z12 = true;
                            } else {
                                if (iG13 > 159) {
                                    i10 = 2;
                                    c10 = 6;
                                    if (iG13 <= 255) {
                                        if (iG13 == 160) {
                                            this.f82939m.a((char) 13252);
                                        } else {
                                            f.f(iG13, "Invalid G3 character: ");
                                            this.f82939m.a('_');
                                        }
                                        z12 = true;
                                    } else {
                                        f.f(iG13, "Invalid extended command: ");
                                    }
                                } else if (iG13 <= 135) {
                                    i12.o(32);
                                } else if (iG13 <= 143) {
                                    i12.o(40);
                                } else if (iG13 <= 159) {
                                    i10 = 2;
                                    i12.o(2);
                                    c10 = 6;
                                    i12.o(i12.g(6) * 8);
                                }
                                i13 = i13;
                                i10 = i10;
                                z11 = z10;
                                i14 = i14;
                            }
                        }
                        i10 = 2;
                    }
                    c10 = 6;
                    i13 = i13;
                    i10 = i10;
                    z11 = z10;
                    i14 = i14;
                }
            }
        }
        if (z12) {
            this.f82940n = h();
        }
        this.f82942p = null;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    public final List<B3.a> h() {
        a aVar;
        Layout.Alignment alignment;
        float f10;
        float f11;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            C0886b[] c0886bArr = this.l;
            C0886b c0886b = c0886bArr[i10];
            if (c0886b.f82958c && (!c0886b.f82956a.isEmpty() || c0886b.f82957b.length() != 0)) {
                C0886b c0886b2 = c0886bArr[i10];
                if (c0886b2.f82959d) {
                    if (c0886b2.f82958c) {
                        ArrayList arrayList2 = c0886b2.f82956a;
                        if (arrayList2.isEmpty() && c0886b2.f82957b.length() == 0) {
                            aVar = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                                spannableStringBuilder.append((CharSequence) arrayList2.get(i11));
                                spannableStringBuilder.append('\n');
                            }
                            spannableStringBuilder.append((CharSequence) c0886b2.b());
                            int i12 = c0886b2.f82966k;
                            if (i12 == 0) {
                                alignment = Layout.Alignment.ALIGN_NORMAL;
                            } else if (i12 == 1) {
                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            } else if (i12 != 2) {
                                if (i12 != 3) {
                                    throw new IllegalArgumentException("Unexpected justification value: " + c0886b2.f82966k);
                                }
                                alignment = Layout.Alignment.ALIGN_NORMAL;
                            } else {
                                alignment = Layout.Alignment.ALIGN_CENTER;
                            }
                            Layout.Alignment alignment2 = alignment;
                            if (c0886b2.f82961f) {
                                f10 = c0886b2.f82963h / 99.0f;
                                f11 = c0886b2.f82962g / 99.0f;
                            } else {
                                f10 = c0886b2.f82963h / 209.0f;
                                f11 = c0886b2.f82962g / 74.0f;
                            }
                            float f12 = (f10 * 0.9f) + 0.05f;
                            float f13 = (f11 * 0.9f) + 0.05f;
                            int i13 = c0886b2.f82964i;
                            int i14 = i13 / 3;
                            int i15 = i14 == 0 ? 0 : i14 == 1 ? 1 : 2;
                            int i16 = i13 % 3;
                            int i17 = i16 == 0 ? 0 : i16 == 1 ? 1 : 2;
                            int i18 = c0886b2.f82968n;
                            aVar = new a(spannableStringBuilder, alignment2, f13, i15, f12, i17, i18 != C0886b.w, i18, c0886b2.f82960e);
                        }
                    } else {
                        aVar = null;
                    }
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, a.f82944c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            arrayList3.add(((a) arrayList.get(i19)).f82945a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void i() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.l[i10].d();
        }
    }
}
