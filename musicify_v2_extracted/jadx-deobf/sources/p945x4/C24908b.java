package p945x4;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.apple.android.music.playback.C13449BR;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p003A3.C0051f;
import p025B3.C0229a;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0534l;
import p047C3.C0550x;
import p082Dg.C0865i;
import p112F3.C1255m;
import p422U3.C6596m;

/* JADX INFO: renamed from: x4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24908b extends AbstractC24909c {

    /* JADX INFO: renamed from: h */
    public final C0497K f84786h = new C0497K();

    /* JADX INFO: renamed from: i */
    public final C0495I f84787i = new C0495I();

    /* JADX INFO: renamed from: j */
    public int f84788j = -1;

    /* JADX INFO: renamed from: k */
    public final int f84789k;

    /* JADX INFO: renamed from: l */
    public final b[] f84790l;

    /* JADX INFO: renamed from: m */
    public b f84791m;

    /* JADX INFO: renamed from: n */
    public List<C0229a> f84792n;

    /* JADX INFO: renamed from: o */
    public List<C0229a> f84793o;

    /* JADX INFO: renamed from: p */
    public c f84794p;

    /* JADX INFO: renamed from: q */
    public int f84795q;

    /* JADX INFO: renamed from: x4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: c */
        public static final C6596m f84796c = new C6596m(1);

        /* JADX INFO: renamed from: a */
        public final C0229a f84797a;

        /* JADX INFO: renamed from: b */
        public final int f84798b;

        public a(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f10, int i10, float f11, int i11, boolean z10, int i12, int i13) {
            C0229a.a aVar = new C0229a.a();
            aVar.f831a = spannableStringBuilder;
            aVar.f832b = null;
            aVar.f833c = alignment;
            aVar.f835e = f10;
            aVar.f836f = 0;
            aVar.f837g = i10;
            aVar.f838h = f11;
            aVar.f839i = i11;
            aVar.f842l = -3.4028235E38f;
            if (z10) {
                aVar.f845o = i12;
                aVar.f844n = true;
            }
            this.f84797a = aVar.m477a();
            this.f84798b = i13;
        }
    }

    /* JADX INFO: renamed from: x4.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: A */
        public static final boolean[] f84799A;

        /* JADX INFO: renamed from: B */
        public static final int[] f84800B;

        /* JADX INFO: renamed from: C */
        public static final int[] f84801C;

        /* JADX INFO: renamed from: D */
        public static final int[] f84802D;

        /* JADX INFO: renamed from: E */
        public static final int[] f84803E;

        /* JADX INFO: renamed from: v */
        public static final int f84804v = m31073c(2, 2, 2, 0);

        /* JADX INFO: renamed from: w */
        public static final int f84805w;

        /* JADX INFO: renamed from: x */
        public static final int[] f84806x;

        /* JADX INFO: renamed from: y */
        public static final int[] f84807y;

        /* JADX INFO: renamed from: z */
        public static final int[] f84808z;

        /* JADX INFO: renamed from: a */
        public final ArrayList f84809a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final SpannableStringBuilder f84810b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c */
        public boolean f84811c;

        /* JADX INFO: renamed from: d */
        public boolean f84812d;

        /* JADX INFO: renamed from: e */
        public int f84813e;

        /* JADX INFO: renamed from: f */
        public boolean f84814f;

        /* JADX INFO: renamed from: g */
        public int f84815g;

        /* JADX INFO: renamed from: h */
        public int f84816h;

        /* JADX INFO: renamed from: i */
        public int f84817i;

        /* JADX INFO: renamed from: j */
        public int f84818j;

        /* JADX INFO: renamed from: k */
        public int f84819k;

        /* JADX INFO: renamed from: l */
        public int f84820l;

        /* JADX INFO: renamed from: m */
        public int f84821m;

        /* JADX INFO: renamed from: n */
        public int f84822n;

        /* JADX INFO: renamed from: o */
        public int f84823o;

        /* JADX INFO: renamed from: p */
        public int f84824p;

        /* JADX INFO: renamed from: q */
        public int f84825q;

        /* JADX INFO: renamed from: r */
        public int f84826r;

        /* JADX INFO: renamed from: s */
        public int f84827s;

        /* JADX INFO: renamed from: t */
        public int f84828t;

        /* JADX INFO: renamed from: u */
        public int f84829u;

        static {
            int iM31073c = m31073c(0, 0, 0, 0);
            f84805w = iM31073c;
            int iM31073c2 = m31073c(0, 0, 0, 3);
            f84806x = new int[]{0, 0, 0, 0, 0, 2, 0};
            f84807y = new int[]{0, 0, 0, 0, 0, 0, 2};
            f84808z = new int[]{3, 3, 3, 3, 3, 3, 1};
            f84799A = new boolean[]{false, false, false, true, true, true, false};
            f84800B = new int[]{iM31073c, iM31073c2, iM31073c, iM31073c, iM31073c2, iM31073c, iM31073c};
            f84801C = new int[]{0, 1, 2, 3, 4, 3, 4};
            f84802D = new int[]{0, 0, 0, 0, 0, 3, 3};
            f84803E = new int[]{iM31073c, iM31073c, iM31073c, iM31073c, iM31073c, iM31073c2, iM31073c2};
        }

        public b() {
            m31076d();
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        /* JADX INFO: renamed from: c */
        public static int m31073c(int i10, int i11, int i12, int i13) {
            int i14;
            C1255m.m2205s(i10, 4);
            C1255m.m2205s(i11, 4);
            C1255m.m2205s(i12, 4);
            C1255m.m2205s(i13, 4);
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

        /* JADX INFO: renamed from: a */
        public final void m31074a(char c10) {
            SpannableStringBuilder spannableStringBuilder = this.f84810b;
            if (c10 != '\n') {
                spannableStringBuilder.append(c10);
                return;
            }
            ArrayList arrayList = this.f84809a;
            arrayList.add(m31075b());
            spannableStringBuilder.clear();
            if (this.f84823o != -1) {
                this.f84823o = 0;
            }
            if (this.f84824p != -1) {
                this.f84824p = 0;
            }
            if (this.f84825q != -1) {
                this.f84825q = 0;
            }
            if (this.f84827s != -1) {
                this.f84827s = 0;
            }
            while (true) {
                if (arrayList.size() < this.f84818j && arrayList.size() < 15) {
                    this.f84829u = arrayList.size();
                    return;
                }
                arrayList.remove(0);
            }
        }

        /* JADX INFO: renamed from: b */
        public final SpannableString m31075b() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f84810b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f84823o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f84823o, length, 33);
                }
                if (this.f84824p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f84824p, length, 33);
                }
                if (this.f84825q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f84826r), this.f84825q, length, 33);
                }
                if (this.f84827s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f84828t), this.f84827s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: d */
        public final void m31076d() {
            this.f84809a.clear();
            this.f84810b.clear();
            this.f84823o = -1;
            this.f84824p = -1;
            this.f84825q = -1;
            this.f84827s = -1;
            this.f84829u = 0;
            this.f84811c = false;
            this.f84812d = false;
            this.f84813e = 4;
            this.f84814f = false;
            this.f84815g = 0;
            this.f84816h = 0;
            this.f84817i = 0;
            this.f84818j = 15;
            this.f84819k = 0;
            this.f84820l = 0;
            this.f84821m = 0;
            int i10 = f84805w;
            this.f84822n = i10;
            this.f84826r = f84804v;
            this.f84828t = i10;
        }

        /* JADX INFO: renamed from: e */
        public final void m31077e(boolean z10, boolean z11) {
            int i10 = this.f84823o;
            SpannableStringBuilder spannableStringBuilder = this.f84810b;
            if (i10 != -1) {
                if (!z10) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f84823o, spannableStringBuilder.length(), 33);
                    this.f84823o = -1;
                }
            } else if (z10) {
                this.f84823o = spannableStringBuilder.length();
            }
            if (this.f84824p == -1) {
                if (z11) {
                    this.f84824p = spannableStringBuilder.length();
                }
            } else {
                if (z11) {
                    return;
                }
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f84824p, spannableStringBuilder.length(), 33);
                this.f84824p = -1;
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m31078f(int i10, int i11) {
            int i12 = this.f84825q;
            SpannableStringBuilder spannableStringBuilder = this.f84810b;
            if (i12 != -1 && this.f84826r != i10) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f84826r), this.f84825q, spannableStringBuilder.length(), 33);
            }
            if (i10 != f84804v) {
                this.f84825q = spannableStringBuilder.length();
                this.f84826r = i10;
            }
            if (this.f84827s != -1 && this.f84828t != i11) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f84828t), this.f84827s, spannableStringBuilder.length(), 33);
            }
            if (i11 != f84805w) {
                this.f84827s = spannableStringBuilder.length();
                this.f84828t = i11;
            }
        }
    }

    /* JADX INFO: renamed from: x4.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f84830a;

        /* JADX INFO: renamed from: b */
        public final int f84831b;

        /* JADX INFO: renamed from: c */
        public final byte[] f84832c;

        /* JADX INFO: renamed from: d */
        public int f84833d = 0;

        public c(int i10, int i11) {
            this.f84830a = i10;
            this.f84831b = i11;
            this.f84832c = new byte[(i11 * 2) - 1];
        }
    }

    public C24908b(int i10, List<byte[]> list) {
        this.f84789k = i10 == -1 ? 1 : i10;
        if (list != null) {
            byte[] bArr = C0534l.f1769a;
            if (list.size() == 1 && list.get(0).length == 1) {
                byte b10 = list.get(0)[0];
            }
        }
        this.f84790l = new b[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f84790l[i11] = new b();
        }
        this.f84791m = this.f84790l[0];
    }

    @Override // p945x4.AbstractC24909c
    /* JADX INFO: renamed from: c */
    public final C0865i mo31058c() {
        List<C0229a> list = this.f84792n;
        this.f84793o = list;
        list.getClass();
        return new C0865i(list);
    }

    @Override // p945x4.AbstractC24909c
    /* JADX INFO: renamed from: d */
    public final void mo31059d(AbstractC24909c.a aVar) {
        ByteBuffer byteBuffer = aVar.f6118d;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        C0497K c0497k = this.f84786h;
        c0497k.m881L(bArrArray, iLimit);
        while (c0497k.m885a() >= 3) {
            int iM870A = c0497k.m870A();
            int i10 = iM870A & 3;
            boolean z10 = (iM870A & 4) == 4;
            byte bM870A = (byte) c0497k.m870A();
            byte bM870A2 = (byte) c0497k.m870A();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        m31070g();
                        int i11 = (bM870A & 192) >> 6;
                        int i12 = this.f84788j;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            m31072i();
                            C0550x.m1062g("Sequence number discontinuity. previous=" + this.f84788j + " current=" + i11);
                        }
                        this.f84788j = i11;
                        int i13 = bM870A & 63;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        c cVar = new c(i11, i13);
                        this.f84794p = cVar;
                        cVar.f84833d = 1;
                        cVar.f84832c[0] = bM870A2;
                    } else {
                        C1255m.m2200n(i10 == 2);
                        c cVar2 = this.f84794p;
                        if (cVar2 == null) {
                            C0550x.m1059d("Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr = cVar2.f84832c;
                            int i14 = cVar2.f84833d;
                            int i15 = i14 + 1;
                            cVar2.f84833d = i15;
                            bArr[i14] = bM870A;
                            cVar2.f84833d = i14 + 2;
                            bArr[i15] = bM870A2;
                        }
                    }
                    c cVar3 = this.f84794p;
                    if (cVar3.f84833d == (cVar3.f84831b * 2) - 1) {
                        m31070g();
                    }
                }
            }
        }
    }

    @Override // p945x4.AbstractC24909c
    /* JADX INFO: renamed from: f */
    public final boolean mo31061f() {
        return this.f84792n != this.f84793o;
    }

    @Override // p945x4.AbstractC24909c, p154H3.InterfaceC1888d
    public final void flush() {
        super.flush();
        this.f84792n = null;
        this.f84793o = null;
        this.f84795q = 0;
        this.f84791m = this.f84790l[0];
        m31072i();
        this.f84794p = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:229:0x0539  */
    /* JADX INFO: renamed from: g */
    public final void m31070g() {
        boolean z10;
        char c10;
        c cVar = this.f84794p;
        if (cVar == null) {
            return;
        }
        int i10 = 2;
        boolean z11 = true;
        if (cVar.f84833d != (cVar.f84831b * 2) - 1) {
            C0550x.m1057b("DtvCcPacket ended prematurely; size is " + ((this.f84794p.f84831b * 2) - 1) + ", but current index is " + this.f84794p.f84833d + " (sequence number " + this.f84794p.f84830a + ");");
        }
        c cVar2 = this.f84794p;
        byte[] bArr = cVar2.f84832c;
        int i11 = cVar2.f84833d;
        C0495I c0495i = this.f84787i;
        c0495i.m860l(bArr, i11);
        boolean z12 = false;
        while (c0495i.m850b() > 0) {
            int i12 = 3;
            int iM855g = c0495i.m855g(3);
            int iM855g2 = c0495i.m855g(5);
            int i13 = 7;
            if (iM855g == 7) {
                c0495i.m863o(i10);
                iM855g = c0495i.m855g(6);
                if (iM855g < 7) {
                    C0051f.m134f(iM855g, "Invalid extended service number: ");
                }
            }
            if (iM855g2 == 0) {
                if (iM855g != 0) {
                    C0550x.m1062g("serviceNumber is non-zero (" + iM855g + ") when blockSize is 0");
                }
                if (z12) {
                    this.f84792n = m31071h();
                }
                this.f84794p = null;
            }
            if (iM855g != this.f84789k) {
                c0495i.m864p(iM855g2);
            } else {
                int iM853e = (iM855g2 * 8) + c0495i.m853e();
                while (c0495i.m853e() < iM853e) {
                    int iM855g3 = c0495i.m855g(8);
                    if (iM855g3 != 16) {
                        if (iM855g3 <= 31) {
                            if (iM855g3 != 0) {
                                if (iM855g3 == i12) {
                                    this.f84792n = m31071h();
                                } else if (iM855g3 != 8) {
                                    switch (iM855g3) {
                                        case 12:
                                            m31072i();
                                            break;
                                        case 13:
                                            this.f84791m.m31074a('\n');
                                            break;
                                        case 14:
                                            break;
                                        default:
                                            if (iM855g3 >= 17 && iM855g3 <= 23) {
                                                C0550x.m1062g("Currently unsupported COMMAND_EXT1 Command: " + iM855g3);
                                                c0495i.m863o(8);
                                            } else if (iM855g3 < 24 || iM855g3 > 31) {
                                                C0051f.m134f(iM855g3, "Invalid C0 command: ");
                                            } else {
                                                C0550x.m1062g("Currently unsupported COMMAND_P16 Command: " + iM855g3);
                                                c0495i.m863o(16);
                                            }
                                            break;
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.f84791m.f84810b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                        } else if (iM855g3 <= 127) {
                            if (iM855g3 == 127) {
                                this.f84791m.m31074a((char) 9835);
                            } else {
                                this.f84791m.m31074a((char) (iM855g3 & 255));
                            }
                            z12 = true;
                        } else {
                            if (iM855g3 <= 159) {
                                b[] bVarArr = this.f84790l;
                                switch (iM855g3) {
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case C13449BR.errorMode /* 133 */:
                                    case 134:
                                    case 135:
                                        i12 = i12;
                                        z10 = true;
                                        int i14 = iM855g3 - 128;
                                        if (this.f84795q != i14) {
                                            this.f84795q = i14;
                                            this.f84791m = bVarArr[i14];
                                        }
                                        break;
                                    case C13449BR.explanation /* 136 */:
                                        i12 = i12;
                                        z10 = true;
                                        for (int i15 = 1; i15 <= 8; i15++) {
                                            if (c0495i.m854f()) {
                                                b bVar = bVarArr[8 - i15];
                                                bVar.f84809a.clear();
                                                bVar.f84810b.clear();
                                                bVar.f84823o = -1;
                                                bVar.f84824p = -1;
                                                bVar.f84825q = -1;
                                                bVar.f84827s = -1;
                                                bVar.f84829u = 0;
                                            }
                                        }
                                        break;
                                    case C13449BR.explicit /* 137 */:
                                        i12 = i12;
                                        for (int i16 = 1; i16 <= 8; i16++) {
                                            if (c0495i.m854f()) {
                                                bVarArr[8 - i16].f84812d = true;
                                            }
                                        }
                                        z10 = true;
                                        break;
                                    case 138:
                                        i12 = i12;
                                        for (int i17 = 1; i17 <= 8; i17++) {
                                            if (c0495i.m854f()) {
                                                bVarArr[8 - i17].f84812d = false;
                                            }
                                        }
                                        z10 = true;
                                        break;
                                    case C13449BR.extendGradientColor /* 139 */:
                                        i12 = i12;
                                        for (int i18 = 1; i18 <= 8; i18++) {
                                            if (c0495i.m854f()) {
                                                b bVar2 = bVarArr[8 - i18];
                                                bVar2.f84812d = !bVar2.f84812d;
                                            }
                                        }
                                        z10 = true;
                                        break;
                                    case 140:
                                        i12 = i12;
                                        for (int i19 = 1; i19 <= 8; i19++) {
                                            if (c0495i.m854f()) {
                                                bVarArr[8 - i19].m31076d();
                                            }
                                        }
                                        z10 = true;
                                        break;
                                    case 141:
                                        i12 = i12;
                                        c0495i.m863o(8);
                                        z10 = true;
                                        break;
                                    case 142:
                                        i12 = i12;
                                        z10 = true;
                                        break;
                                    case 143:
                                        i12 = i12;
                                        m31072i();
                                        z10 = true;
                                        break;
                                    case 144:
                                        if (this.f84791m.f84811c) {
                                            c0495i.m855g(4);
                                            c0495i.m855g(2);
                                            c0495i.m855g(2);
                                            boolean zM854f = c0495i.m854f();
                                            boolean zM854f2 = c0495i.m854f();
                                            i12 = 3;
                                            c0495i.m855g(3);
                                            c0495i.m855g(3);
                                            this.f84791m.m31077e(zM854f, zM854f2);
                                        } else {
                                            c0495i.m863o(16);
                                            i12 = 3;
                                        }
                                        z10 = true;
                                        break;
                                    case C13449BR.footerAction /* 145 */:
                                        if (this.f84791m.f84811c) {
                                            int iM31073c = b.m31073c(c0495i.m855g(2), c0495i.m855g(2), c0495i.m855g(2), c0495i.m855g(2));
                                            int iM31073c2 = b.m31073c(c0495i.m855g(2), c0495i.m855g(2), c0495i.m855g(2), c0495i.m855g(2));
                                            c0495i.m863o(2);
                                            b.m31073c(c0495i.m855g(2), c0495i.m855g(2), c0495i.m855g(2), 0);
                                            this.f84791m.m31078f(iM31073c, iM31073c2);
                                        } else {
                                            c0495i.m863o(24);
                                        }
                                        i12 = 3;
                                        z10 = true;
                                        break;
                                    case C13449BR.footnote /* 146 */:
                                        if (this.f84791m.f84811c) {
                                            c0495i.m863o(4);
                                            int iM855g4 = c0495i.m855g(4);
                                            c0495i.m863o(2);
                                            c0495i.m855g(6);
                                            b bVar3 = this.f84791m;
                                            if (bVar3.f84829u != iM855g4) {
                                                bVar3.m31074a('\n');
                                            }
                                            bVar3.f84829u = iM855g4;
                                        } else {
                                            c0495i.m863o(16);
                                        }
                                        i12 = 3;
                                        z10 = true;
                                        break;
                                    case C13449BR.forceLyricsButtonEnabled /* 147 */:
                                    case C13449BR.foregroundDrawable /* 148 */:
                                    case C13449BR.frequencyTxt /* 149 */:
                                    case C13449BR.friendsSetting /* 150 */:
                                    default:
                                        C0051f.m134f(iM855g3, "Invalid C1 command: ");
                                        i12 = i12;
                                        z10 = true;
                                        break;
                                    case C13449BR.fullName /* 151 */:
                                        if (this.f84791m.f84811c) {
                                            int iM31073c3 = b.m31073c(c0495i.m855g(2), c0495i.m855g(2), c0495i.m855g(2), c0495i.m855g(2));
                                            c0495i.m855g(2);
                                            b.m31073c(c0495i.m855g(2), c0495i.m855g(2), c0495i.m855g(2), 0);
                                            c0495i.m854f();
                                            c0495i.m854f();
                                            c0495i.m855g(2);
                                            c0495i.m855g(2);
                                            int iM855g5 = c0495i.m855g(2);
                                            c0495i.m863o(8);
                                            b bVar4 = this.f84791m;
                                            bVar4.f84822n = iM31073c3;
                                            bVar4.f84819k = iM855g5;
                                        } else {
                                            c0495i.m863o(32);
                                        }
                                        i12 = 3;
                                        z10 = true;
                                        break;
                                    case C13449BR.genre /* 152 */:
                                    case C13449BR.gradientColorOverride /* 153 */:
                                    case C13449BR.hasArtistLink /* 154 */:
                                    case C13449BR.hasCollab /* 155 */:
                                    case C13449BR.hasNext /* 156 */:
                                    case C13449BR.hasOwnerRequestedToFollow /* 157 */:
                                    case C13449BR.hasPrevious /* 158 */:
                                    case C13449BR.hasProfile /* 159 */:
                                        int i20 = iM855g3 - 152;
                                        b bVar5 = bVarArr[i20];
                                        c0495i.m863o(i10);
                                        boolean zM854f3 = c0495i.m854f();
                                        c0495i.m863o(i10);
                                        int iM855g6 = c0495i.m855g(i12);
                                        boolean zM854f4 = c0495i.m854f();
                                        int iM855g7 = c0495i.m855g(i13);
                                        int iM855g8 = c0495i.m855g(8);
                                        int iM855g9 = c0495i.m855g(4);
                                        int iM855g10 = c0495i.m855g(4);
                                        c0495i.m863o(i10);
                                        c0495i.m863o(6);
                                        c0495i.m863o(i10);
                                        int iM855g11 = c0495i.m855g(i12);
                                        int iM855g12 = c0495i.m855g(i12);
                                        bVar5.f84811c = true;
                                        bVar5.f84812d = zM854f3;
                                        bVar5.f84813e = iM855g6;
                                        bVar5.f84814f = zM854f4;
                                        bVar5.f84815g = iM855g7;
                                        bVar5.f84816h = iM855g8;
                                        bVar5.f84817i = iM855g9;
                                        int i21 = iM855g10 + 1;
                                        if (bVar5.f84818j != i21) {
                                            bVar5.f84818j = i21;
                                            while (true) {
                                                ArrayList arrayList = bVar5.f84809a;
                                                if (arrayList.size() >= bVar5.f84818j || arrayList.size() >= 15) {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (iM855g11 != 0 && bVar5.f84820l != iM855g11) {
                                            bVar5.f84820l = iM855g11;
                                            int i22 = iM855g11 - 1;
                                            int i23 = b.f84800B[i22];
                                            boolean z13 = b.f84799A[i22];
                                            int i24 = b.f84807y[i22];
                                            int i25 = b.f84808z[i22];
                                            int i26 = b.f84806x[i22];
                                            bVar5.f84822n = i23;
                                            bVar5.f84819k = i26;
                                        }
                                        if (iM855g12 != 0 && bVar5.f84821m != iM855g12) {
                                            bVar5.f84821m = iM855g12;
                                            int i27 = iM855g12 - 1;
                                            int i28 = b.f84802D[i27];
                                            int i29 = b.f84801C[i27];
                                            bVar5.m31077e(false, false);
                                            bVar5.m31078f(b.f84804v, b.f84803E[i27]);
                                        }
                                        if (this.f84795q != i20) {
                                            this.f84795q = i20;
                                            this.f84791m = bVarArr[i20];
                                        }
                                        i12 = 3;
                                        z10 = true;
                                        break;
                                }
                            } else {
                                i12 = i12;
                                z10 = true;
                                if (iM855g3 <= 255) {
                                    this.f84791m.m31074a((char) (iM855g3 & 255));
                                } else {
                                    C0051f.m134f(iM855g3, "Invalid base command: ");
                                }
                                i10 = 2;
                                i13 = 7;
                            }
                            z12 = z10;
                            i10 = 2;
                            i13 = 7;
                        }
                        z10 = true;
                    } else {
                        i12 = i12;
                        z10 = true;
                        int iM855g13 = c0495i.m855g(8);
                        if (iM855g13 <= 31) {
                            i13 = 7;
                            if (iM855g13 > 7) {
                                if (iM855g13 <= 15) {
                                    c0495i.m863o(8);
                                } else if (iM855g13 <= 23) {
                                    c0495i.m863o(16);
                                } else if (iM855g13 <= 31) {
                                    c0495i.m863o(24);
                                }
                            }
                        } else {
                            i13 = 7;
                            if (iM855g13 <= 127) {
                                if (iM855g13 == 32) {
                                    this.f84791m.m31074a(' ');
                                } else if (iM855g13 == 33) {
                                    this.f84791m.m31074a((char) 160);
                                } else if (iM855g13 == 37) {
                                    this.f84791m.m31074a((char) 8230);
                                } else if (iM855g13 == 42) {
                                    this.f84791m.m31074a((char) 352);
                                } else if (iM855g13 == 44) {
                                    this.f84791m.m31074a((char) 338);
                                } else if (iM855g13 == 63) {
                                    this.f84791m.m31074a((char) 376);
                                } else if (iM855g13 == 57) {
                                    this.f84791m.m31074a((char) 8482);
                                } else if (iM855g13 == 58) {
                                    this.f84791m.m31074a((char) 353);
                                } else if (iM855g13 == 60) {
                                    this.f84791m.m31074a((char) 339);
                                } else if (iM855g13 != 61) {
                                    switch (iM855g13) {
                                        case 48:
                                            this.f84791m.m31074a((char) 9608);
                                            break;
                                        case 49:
                                            this.f84791m.m31074a((char) 8216);
                                            break;
                                        case 50:
                                            this.f84791m.m31074a((char) 8217);
                                            break;
                                        case 51:
                                            this.f84791m.m31074a((char) 8220);
                                            break;
                                        case 52:
                                            this.f84791m.m31074a((char) 8221);
                                            break;
                                        case 53:
                                            this.f84791m.m31074a((char) 8226);
                                            break;
                                        default:
                                            switch (iM855g13) {
                                                case C13449BR.drawableResId /* 118 */:
                                                    this.f84791m.m31074a((char) 8539);
                                                    break;
                                                case C13449BR.duration /* 119 */:
                                                    this.f84791m.m31074a((char) 8540);
                                                    break;
                                                case 120:
                                                    this.f84791m.m31074a((char) 8541);
                                                    break;
                                                case 121:
                                                    this.f84791m.m31074a((char) 8542);
                                                    break;
                                                case 122:
                                                    this.f84791m.m31074a((char) 9474);
                                                    break;
                                                case C13449BR.elapsedTimeFormatted /* 123 */:
                                                    this.f84791m.m31074a((char) 9488);
                                                    break;
                                                case 124:
                                                    this.f84791m.m31074a((char) 9492);
                                                    break;
                                                case 125:
                                                    this.f84791m.m31074a((char) 9472);
                                                    break;
                                                case 126:
                                                    this.f84791m.m31074a((char) 9496);
                                                    break;
                                                case 127:
                                                    this.f84791m.m31074a((char) 9484);
                                                    break;
                                                default:
                                                    C0051f.m134f(iM855g13, "Invalid G2 character: ");
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    this.f84791m.m31074a((char) 8480);
                                }
                                z12 = true;
                            } else {
                                if (iM855g13 > 159) {
                                    i10 = 2;
                                    c10 = 6;
                                    if (iM855g13 <= 255) {
                                        if (iM855g13 == 160) {
                                            this.f84791m.m31074a((char) 13252);
                                        } else {
                                            C0051f.m134f(iM855g13, "Invalid G3 character: ");
                                            this.f84791m.m31074a('_');
                                        }
                                        z12 = true;
                                    } else {
                                        C0051f.m134f(iM855g13, "Invalid extended command: ");
                                    }
                                } else if (iM855g13 <= 135) {
                                    c0495i.m863o(32);
                                } else if (iM855g13 <= 143) {
                                    c0495i.m863o(40);
                                } else if (iM855g13 <= 159) {
                                    i10 = 2;
                                    c0495i.m863o(2);
                                    c10 = 6;
                                    c0495i.m863o(c0495i.m855g(6) * 8);
                                }
                                i12 = i12;
                                i10 = i10;
                                z11 = z10;
                                i13 = i13;
                            }
                        }
                        i10 = 2;
                    }
                    c10 = 6;
                    i12 = i12;
                    i10 = i10;
                    z11 = z10;
                    i13 = i13;
                }
            }
        }
        if (z12) {
            this.f84792n = m31071h();
        }
        this.f84794p = null;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    /* JADX INFO: renamed from: h */
    public final List<C0229a> m31071h() {
        a aVar;
        Layout.Alignment alignment;
        float f10;
        float f11;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            b[] bVarArr = this.f84790l;
            b bVar = bVarArr[i10];
            if (bVar.f84811c && (!bVar.f84809a.isEmpty() || bVar.f84810b.length() != 0)) {
                b bVar2 = bVarArr[i10];
                if (bVar2.f84812d) {
                    if (bVar2.f84811c) {
                        ArrayList arrayList2 = bVar2.f84809a;
                        if (arrayList2.isEmpty() && bVar2.f84810b.length() == 0) {
                            aVar = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                                spannableStringBuilder.append((CharSequence) arrayList2.get(i11));
                                spannableStringBuilder.append('\n');
                            }
                            spannableStringBuilder.append((CharSequence) bVar2.m31075b());
                            int i12 = bVar2.f84819k;
                            if (i12 == 0) {
                                alignment = Layout.Alignment.ALIGN_NORMAL;
                            } else if (i12 == 1) {
                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            } else if (i12 != 2) {
                                if (i12 != 3) {
                                    throw new IllegalArgumentException("Unexpected justification value: " + bVar2.f84819k);
                                }
                                alignment = Layout.Alignment.ALIGN_NORMAL;
                            } else {
                                alignment = Layout.Alignment.ALIGN_CENTER;
                            }
                            Layout.Alignment alignment2 = alignment;
                            if (bVar2.f84814f) {
                                f10 = bVar2.f84816h / 99.0f;
                                f11 = bVar2.f84815g / 99.0f;
                            } else {
                                f10 = bVar2.f84816h / 209.0f;
                                f11 = bVar2.f84815g / 74.0f;
                            }
                            float f12 = (f10 * 0.9f) + 0.05f;
                            float f13 = (f11 * 0.9f) + 0.05f;
                            int i13 = bVar2.f84817i;
                            int i14 = i13 / 3;
                            int i15 = i14 == 0 ? 0 : i14 == 1 ? 1 : 2;
                            int i16 = i13 % 3;
                            int i17 = i16 == 0 ? 0 : i16 == 1 ? 1 : 2;
                            int i18 = bVar2.f84822n;
                            aVar = new a(spannableStringBuilder, alignment2, f13, i15, f12, i17, i18 != b.f84805w, i18, bVar2.f84813e);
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
        Collections.sort(arrayList, a.f84796c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            arrayList3.add(((a) arrayList.get(i19)).f84797a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    /* JADX INFO: renamed from: i */
    public final void m31072i() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f84790l[i10].m31076d();
        }
    }
}
