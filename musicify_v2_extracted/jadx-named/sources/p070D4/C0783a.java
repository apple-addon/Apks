package p070D4;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.C16311C;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import p025B3.C0229a;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p112F3.C1255m;
import p195J3.C2495e;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p924w4.C24297c;
import p924w4.InterfaceC24308n;

/* JADX INFO: renamed from: D4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0783a implements InterfaceC24308n {

    /* JADX INFO: renamed from: a */
    public final C0497K f2655a = new C0497K();

    /* JADX INFO: renamed from: b */
    public final boolean f2656b;

    /* JADX INFO: renamed from: c */
    public final int f2657c;

    /* JADX INFO: renamed from: d */
    public final int f2658d;

    /* JADX INFO: renamed from: e */
    public final String f2659e;

    /* JADX INFO: renamed from: f */
    public final float f2660f;

    /* JADX INFO: renamed from: g */
    public final int f2661g;

    public C0783a(List<byte[]> list) {
        int size = list.size();
        String str = C16311C.SANS_SERIF_NAME;
        if (size != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f2657c = 0;
            this.f2658d = -1;
            this.f2659e = C16311C.SANS_SERIF_NAME;
            this.f2656b = false;
            this.f2660f = 0.85f;
            this.f2661g = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f2657c = bArr[24];
        this.f2658d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        int length = bArr.length - 43;
        int i10 = C0519d0.f1713a;
        this.f2659e = "Serif".equals(new String(bArr, 43, length, StandardCharsets.UTF_8)) ? C16311C.SERIF_NAME : str;
        int i11 = bArr[25] * 20;
        this.f2661g = i11;
        boolean z10 = (bArr[0] & 32) != 0;
        this.f2656b = z10;
        if (z10) {
            this.f2660f = C0519d0.m995i(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i11, 0.0f, 0.95f);
        } else {
            this.f2660f = 0.85f;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m1437c(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1438d(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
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
    @Override // p924w4.InterfaceC24308n
    /* JADX INFO: renamed from: b */
    public final void mo182b(byte[] bArr, int i10, int i11, InterfaceC24308n.b bVar, InterfaceC0540o<C24297c> interfaceC0540o) {
        String strM906y;
        int i12;
        int i13 = 1;
        C0497K c0497k = this.f2655a;
        c0497k.m881L(bArr, i10 + i11);
        c0497k.m883N(i10);
        int i14 = 0;
        C1255m.m2200n(c0497k.m885a() >= 2);
        int iM877H = c0497k.m877H();
        if (iM877H == 0) {
            strM906y = "";
        } else {
            int i15 = c0497k.f1632b;
            Charset charsetM879J = c0497k.m879J();
            int i16 = iM877H - (c0497k.f1632b - i15);
            if (charsetM879J == null) {
                charsetM879J = StandardCharsets.UTF_8;
            }
            strM906y = c0497k.m906y(i16, charsetM879J);
        }
        if (strM906y.isEmpty()) {
            AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
            interfaceC0540o.accept(new C24297c(C6809l0.f23112e, C16311C.TIME_UNSET, C16311C.TIME_UNSET));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM906y);
        m1438d(spannableStringBuilder, this.f2657c, 0, 0, spannableStringBuilder.length(), 16711680);
        m1437c(spannableStringBuilder, this.f2658d, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.f2659e;
        if (str != C16311C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fM995i = this.f2660f;
        while (c0497k.m885a() >= 8) {
            int i17 = c0497k.f1632b;
            int iM894m = c0497k.m894m();
            int iM894m2 = c0497k.m894m();
            if (iM894m2 == 1937013100) {
                C1255m.m2200n(c0497k.m885a() >= 2 ? i13 : i14);
                int iM877H2 = c0497k.m877H();
                int i18 = i14;
                while (i18 < iM877H2) {
                    C1255m.m2200n(c0497k.m885a() >= 12 ? i13 : i14);
                    int iM877H3 = c0497k.m877H();
                    int iM877H4 = c0497k.m877H();
                    c0497k.m884O(2);
                    int i19 = i18;
                    int iM870A = c0497k.m870A();
                    c0497k.m884O(i13);
                    int iM894m3 = c0497k.m894m();
                    int i20 = i13;
                    if (iM877H4 > spannableStringBuilder.length()) {
                        StringBuilder sbM3981c = C2495e.m3981c(iM877H4, "Truncating styl end (", ") to cueText.length() (");
                        sbM3981c.append(spannableStringBuilder.length());
                        sbM3981c.append(").");
                        C0550x.m1062g(sbM3981c.toString());
                        iM877H4 = spannableStringBuilder.length();
                    }
                    if (iM877H3 >= iM877H4) {
                        C0550x.m1062g("Ignoring styl with start (" + iM877H3 + ") >= end (" + iM877H4 + ").");
                    } else {
                        int i21 = iM877H4;
                        m1438d(spannableStringBuilder, iM870A, this.f2657c, iM877H3, i21, 0);
                        m1437c(spannableStringBuilder, iM894m3, this.f2658d, iM877H3, i21, 0);
                    }
                    i18 = i19 + 1;
                    i13 = i20;
                    i14 = 0;
                }
                i12 = i13;
            } else {
                i12 = i13;
                if (iM894m2 == 1952608120 && this.f2656b) {
                    C1255m.m2200n(c0497k.m885a() >= 2 ? i12 : 0);
                    fM995i = C0519d0.m995i(c0497k.m877H() / this.f2661g, 0.0f, 0.95f);
                }
            }
            c0497k.m883N(i17 + iM894m);
            i13 = i12;
            i14 = 0;
        }
        C0229a.a aVar = new C0229a.a();
        aVar.f831a = spannableStringBuilder;
        aVar.f832b = null;
        aVar.f835e = fM995i;
        aVar.f836f = 0;
        aVar.f837g = 0;
        interfaceC0540o.accept(new C24297c(AbstractC6765E.m9119E(aVar.m477a()), C16311C.TIME_UNSET, C16311C.TIME_UNSET));
    }
}
