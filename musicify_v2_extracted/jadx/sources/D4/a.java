package D4;

import C3.C1005x;
import C3.InterfaceC0997o;
import C3.K;
import C3.d0;
import F3.m;
import J3.C1334e;
import Uf.E;
import Uf.l0;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import p450w4.c;
import p450w4.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f2653a = new K();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2659g;

    public a(List<byte[]> list) {
        int size = list.size();
        String str = C.SANS_SERIF_NAME;
        if (size != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f2655c = 0;
            this.f2656d = -1;
            this.f2657e = C.SANS_SERIF_NAME;
            this.f2654b = false;
            this.f2658f = 0.85f;
            this.f2659g = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f2655c = bArr[24];
        this.f2656d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        int length = bArr.length - 43;
        int i10 = d0.f1720a;
        this.f2657e = "Serif".equals(new String(bArr, 43, length, StandardCharsets.UTF_8)) ? C.SERIF_NAME : str;
        int i11 = bArr[25] * 20;
        this.f2659g = i11;
        boolean z10 = (bArr[0] & 32) != 0;
        this.f2654b = z10;
        if (z10) {
            this.f2658f = d0.i(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i11, 0.0f, 0.95f);
        } else {
            this.f2658f = 0.85f;
        }
    }

    public static void c(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    public static void d(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            int i15 = i14 | 33;
            boolean z10 = (i10 & 1) != 0;
            boolean z11 = (i10 & 2) != 0;
            if (z10) {
                if (z11) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                }
            } else if (z11) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
            }
            boolean z12 = (i10 & 4) != 0;
            if (z12) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            }
            if (z12 || z10 || z11) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p450w4.n
    public final void b(byte[] bArr, int i10, int i11, n.b bVar, InterfaceC0997o<c> interfaceC0997o) {
        String strY;
        int i12;
        int i13 = 1;
        K k10 = this.f2653a;
        k10.L(bArr, i10 + i11);
        k10.N(i10);
        int i14 = 0;
        m.n(k10.a() >= 2);
        int iH = k10.H();
        if (iH == 0) {
            strY = "";
        } else {
            int i15 = k10.f1639b;
            Charset charsetJ = k10.J();
            int i16 = iH - (k10.f1639b - i15);
            if (charsetJ == null) {
                charsetJ = StandardCharsets.UTF_8;
            }
            strY = k10.y(i16, charsetJ);
        }
        if (strY.isEmpty()) {
            E.b bVar2 = E.f22670b;
            interfaceC0997o.accept(new c(l0.f22820e, C.TIME_UNSET, C.TIME_UNSET));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strY);
        d(spannableStringBuilder, this.f2655c, 0, 0, spannableStringBuilder.length(), 16711680);
        c(spannableStringBuilder, this.f2656d, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.f2657e;
        if (str != C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fI = this.f2658f;
        while (k10.a() >= 8) {
            int i17 = k10.f1639b;
            int iM = k10.m();
            int iM2 = k10.m();
            if (iM2 == 1937013100) {
                m.n(k10.a() >= 2 ? i13 : i14);
                int iH2 = k10.H();
                int i18 = i14;
                while (i18 < iH2) {
                    m.n(k10.a() >= 12 ? i13 : i14);
                    int iH3 = k10.H();
                    int iH4 = k10.H();
                    k10.O(2);
                    int i19 = i18;
                    int iA = k10.A();
                    k10.O(i13);
                    int iM3 = k10.m();
                    int i20 = i13;
                    if (iH4 > spannableStringBuilder.length()) {
                        StringBuilder sbC = C1334e.c(iH4, "Truncating styl end (", ") to cueText.length() (");
                        sbC.append(spannableStringBuilder.length());
                        sbC.append(").");
                        C1005x.g(sbC.toString());
                        iH4 = spannableStringBuilder.length();
                    }
                    if (iH3 >= iH4) {
                        C1005x.g("Ignoring styl with start (" + iH3 + ") >= end (" + iH4 + ").");
                    } else {
                        int i21 = iH4;
                        d(spannableStringBuilder, iA, this.f2655c, iH3, i21, 0);
                        c(spannableStringBuilder, iM3, this.f2656d, iH3, i21, 0);
                    }
                    i18 = i19 + 1;
                    i13 = i20;
                    i14 = 0;
                }
                i12 = i13;
            } else {
                i12 = i13;
                if (iM2 == 1952608120 && this.f2654b) {
                    m.n(k10.a() >= 2 ? i12 : 0);
                    fI = d0.i(k10.H() / this.f2659g, 0.0f, 0.95f);
                }
            }
            k10.N(i17 + iM);
            i13 = i12;
            i14 = 0;
        }
        B3.a.C0012a c0012a = new B3.a.C0012a();
        c0012a.f851a = spannableStringBuilder;
        c0012a.f852b = null;
        c0012a.f855e = fI;
        c0012a.f856f = 0;
        c0012a.f857g = 0;
        interfaceC0997o.accept(new c(E.E(c0012a.a()), C.TIME_UNSET, C.TIME_UNSET));
    }
}
