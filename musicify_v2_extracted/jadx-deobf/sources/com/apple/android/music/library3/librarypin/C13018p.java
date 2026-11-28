package com.apple.android.music.library3.librarypin;

import android.text.Spanned;
import android.view.View;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.paging.AbstractC9335o0;
import bi.C10085x;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.library3.librarypin.C13018p;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17054R5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17048Q5;
import dj.C18163b;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p035Bd.C0354c;
import p084Di.C0880c;
import p106Ei.InterfaceC1138e;
import p151H0.C1852h;
import p151H0.C1853i;
import p214K1.EnumC3075g;
import p306Oc.C4446c;
import p371Re.InterfaceC5193Q;
import p377S.C5632u;
import p402T4.EnumC6285D;
import p419U0.C6543c;
import p476Wi.C7485C;
import p476Wi.C7508v;
import p488Xb.C7791o;
import p683i1.C19062e;
import p683i1.C19081x;
import p703j1.C19258a;
import p703j1.C19259b;
import p703j1.C19261d;
import p725k2.C19660t;
import p738kj.C19955d;
import p741l1.C20115a;
import p754lj.C20408b;
import p763m7.AbstractC20590i;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p902ui.C23530a;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25658P;
import p985z1.C25659Q;
import p985z1.C25665X;
import p985z1.C25688s;

/* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13018p implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45956a;

    public /* synthetic */ C13018p(int i10) {
        this.f45956a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final void m16739b(String text, C25665X style, int i10, InterfaceC21233l computeDisplayText, C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        String str;
        C25665X c25665x;
        int i13;
        InterfaceC21233l interfaceC21233l;
        C1852h c1852h2;
        C25613q c25613q;
        C19981l.m26525g(text, "text");
        C19981l.m26525g(style, "style");
        C19981l.m26525g(computeDisplayText, "computeDisplayText");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1001612013);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(text) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(style) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31815e(2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(computeDisplayText) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i12 & 74899) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str = text;
            c25665x = style;
            i13 = i10;
            interfaceC21233l = computeDisplayText;
            c1852h2 = c1852h;
            c25613q = c25613qMo31819i;
        } else {
            str = text;
            c25665x = style;
            i13 = i10;
            interfaceC21233l = computeDisplayText;
            c1852h2 = c1852h;
            c25613q = c25613qMo31819i;
            C5632u.m8234a(null, null, C1853i.m3073c(183373693, true, new C7791o(str, c25665x, i13, interfaceC21233l, c1852h2), c25613qMo31819i), c25613q, 3072, 7);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            final C1852h c1852h3 = c1852h2;
            final InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
            final int i14 = i13;
            final C25665X c25665x2 = c25665x;
            final String str2 = str;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Xb.n
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C1852h c1852h4 = c1852h3;
                    C13018p.m16739b(str2, c25665x2, i14, interfaceC21233l2, c1852h4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m16740c(C7508v c7508v, C19081x c19081x, long j10) {
        C19261d c19261d;
        C19259b c19259b = (C19259b) c7508v.f25487c;
        c19259b.getClass();
        boolean zM6767e = C4446c.m6767e(c19081x);
        C19261d c19261d2 = c19259b.f61553b;
        C19261d c19261d3 = c19259b.f61552a;
        if (zM6767e) {
            C19258a[] c19258aArr = c19261d3.f61560d;
            C20236f0.m26740v(c19258aArr, null, 0, c19258aArr.length);
            c19261d3.f61561e = 0;
            C19258a[] c19258aArr2 = c19261d2.f61560d;
            C20236f0.m26740v(c19258aArr2, null, 0, c19258aArr2.length);
            c19261d2.f61561e = 0;
            c19259b.f61554c = 0L;
        }
        boolean zM6769g = C4446c.m6769g(c19081x);
        long j11 = c19081x.f61094b;
        if (zM6769g) {
            c19261d = c19261d2;
        } else {
            List list = c19081x.f61103k;
            if (list == null) {
                list = C10085x.f36819a;
            }
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                C19062e c19062e = (C19062e) list.get(i10);
                c19259b.m25612a(c19062e.f61041a, C6543c.m8816f(c19062e.f61043c, j10));
                i10++;
                c19261d2 = c19261d2;
            }
            c19261d = c19261d2;
            c19259b.m25612a(j11, C6543c.m8816f(c19081x.f61104l, j10));
        }
        if (C4446c.m6769g(c19081x) && j11 - c19259b.f61554c > 40) {
            C19258a[] c19258aArr3 = c19261d3.f61560d;
            C20236f0.m26740v(c19258aArr3, null, 0, c19258aArr3.length);
            c19261d3.f61561e = 0;
            C19261d c19261d4 = c19261d;
            C19258a[] c19258aArr4 = c19261d4.f61560d;
            C20236f0.m26740v(c19258aArr4, null, 0, c19258aArr4.length);
            c19261d4.f61561e = 0;
            c19259b.f61554c = 0L;
        }
        c19259b.f61554c = j11;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m16741d(C19660t c19660t, C19660t c19660t2) {
        if (c19660t == null && c19660t2 == null) {
            return true;
        }
        if (c19660t == null || c19660t2 == null) {
            return false;
        }
        String str = c19660t.f63437d;
        String str2 = c19660t2.f63437d;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(c19660t.f63434a), Objects.toString(c19660t2.f63434a)) && Objects.equals(c19660t.f63436c, c19660t2.f63436c) && Boolean.valueOf(c19660t.f63438e).equals(Boolean.valueOf(c19660t2.f63438e)) && Boolean.valueOf(c19660t.f63439f).equals(Boolean.valueOf(c19660t2.f63439f));
        }
        return Objects.equals(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m16742e(Reader reader, Writer writer) throws IOException {
        char[] cArr = new char[C16311C.ROLE_FLAG_EASY_TO_READ];
        int i10 = reader.read(cArr);
        while (i10 >= 0) {
            writer.write(cArr, 0, i10);
            i10 = reader.read(cArr);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final float m16743f(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < length; i10++) {
            f10 += fArr[i10] * fArr2[i10];
        }
        return f10;
    }

    /* JADX INFO: renamed from: g */
    public static final ComponentCallbacksC9028o m16744g(View view) {
        C19981l.m26525g(view, "<this>");
        ComponentCallbacksC9028o componentCallbacksC9028oM12150F = AbstractC8989G.m12150F(view);
        if (componentCallbacksC9028oM12150F != null) {
            return componentCallbacksC9028oM12150F;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    /* JADX INFO: renamed from: h */
    public static int m16745h(C19660t c19660t) {
        if (c19660t == null) {
            return 0;
        }
        String str = c19660t.f63437d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(c19660t.f63434a, c19660t.f63436c, Boolean.valueOf(c19660t.f63438e), Boolean.valueOf(c19660t.f63439f));
    }

    /* JADX INFO: renamed from: i */
    public static final EnumC3075g m16746i(C25659Q c25659q, int i10) {
        C25658P c25658p = c25659q.f88231a;
        if (c25658p.f88221a.f88265b.length() != 0) {
            C25688s c25688s = c25659q.f88232b;
            int iM32039d = c25688s.m32039d(i10);
            if ((i10 != 0 && iM32039d == c25688s.m32039d(i10 - 1)) || (i10 != c25658p.f88221a.f88265b.length() && iM32039d == c25688s.m32039d(i10 + 1))) {
                return c25659q.m31970a(i10);
            }
        }
        return c25659q.m31978i(i10);
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m16747j(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m16748k(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
    }

    /* JADX INFO: renamed from: l */
    public static float m16749l(float f10, C23530a c23530a, AbstractC20590i curve, boolean z10) {
        C19981l.m26525g(curve, "curve");
        if (0.0f > f10 || f10 > 1.0f) {
            throw new IllegalArgumentException(("CurveMap.map() - Luminance value must be in range 0.0-1.0, got " + f10).toString());
        }
        if (z10) {
            f10 = f10 <= 0.5f ? f10 * 2.0f : 2.0f - (f10 * 2.0f);
        }
        float fMo27138a = curve.mo27138a(f10);
        float fFloatValue = Float.valueOf(c23530a.f78731b).floatValue();
        float f11 = c23530a.f78730a;
        return (fMo27138a * (fFloatValue - Float.valueOf(f11).floatValue())) + Float.valueOf(f11).floatValue();
    }

    /* JADX INFO: renamed from: m */
    public static final void m16750m(float[] fArr, float[] fArr2, int i10, float[] fArr3) {
        if (i10 == 0) {
            C20115a.m26656a("At least one point must be provided");
        }
        int i11 = 2 >= i10 ? i10 - 1 : 2;
        int i12 = i11 + 1;
        float[][] fArr4 = new float[i12][];
        for (int i13 = 0; i13 < i12; i13++) {
            fArr4[i13] = new float[i10];
        }
        for (int i14 = 0; i14 < i10; i14++) {
            fArr4[0][i14] = 1.0f;
            for (int i15 = 1; i15 < i12; i15++) {
                fArr4[i15][i14] = fArr4[i15 - 1][i14] * fArr[i14];
            }
        }
        float[][] fArr5 = new float[i12][];
        for (int i16 = 0; i16 < i12; i16++) {
            fArr5[i16] = new float[i10];
        }
        float[][] fArr6 = new float[i12][];
        for (int i17 = 0; i17 < i12; i17++) {
            fArr6[i17] = new float[i12];
        }
        int i18 = 0;
        while (i18 < i12) {
            float[] destination = fArr5[i18];
            float[] fArr7 = fArr4[i18];
            C19981l.m26525g(fArr7, "<this>");
            C19981l.m26525g(destination, "destination");
            System.arraycopy(fArr7, 0, destination, 0, i10);
            for (int i19 = 0; i19 < i18; i19++) {
                float[] fArr8 = fArr5[i19];
                float fM16743f = m16743f(destination, fArr8);
                for (int i20 = 0; i20 < i10; i20++) {
                    destination[i20] = destination[i20] - (fArr8[i20] * fM16743f);
                }
            }
            float fSqrt = (float) Math.sqrt(m16743f(destination, destination));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f10 = 1.0f / fSqrt;
            for (int i21 = 0; i21 < i10; i21++) {
                destination[i21] = destination[i21] * f10;
            }
            float[] fArr9 = fArr6[i18];
            int i22 = 0;
            while (i22 < i12) {
                fArr9[i22] = i22 < i18 ? 0.0f : m16743f(destination, fArr4[i22]);
                i22++;
            }
            i18++;
        }
        for (int i23 = i11; -1 < i23; i23--) {
            float fM16743f2 = m16743f(fArr5[i23], fArr2);
            float[] fArr10 = fArr6[i23];
            int i24 = i23 + 1;
            if (i24 <= i11) {
                int i25 = i11;
                while (true) {
                    fM16743f2 -= fArr10[i25] * fArr3[i25];
                    if (i25 != i24) {
                        i25--;
                    }
                }
            }
            fArr3[i23] = fM16743f2 / fArr10[i23];
        }
    }

    /* JADX INFO: renamed from: n */
    public static final String m16751n(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        m16742e(reader, stringWriter);
        String string = stringWriter.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m16752o(AbstractC9335o0 abstractC9335o0, AbstractC9335o0 abstractC9335o1, EnumC6285D loadType) {
        C19981l.m26525g(abstractC9335o0, "<this>");
        C19981l.m26525g(loadType, "loadType");
        if (abstractC9335o1 == null) {
            return true;
        }
        if ((abstractC9335o1 instanceof AbstractC9335o0.b) && (abstractC9335o0 instanceof AbstractC9335o0.a)) {
            return true;
        }
        if ((abstractC9335o0 instanceof AbstractC9335o0.b) && (abstractC9335o1 instanceof AbstractC9335o0.a)) {
            return false;
        }
        return (abstractC9335o0.f33333c == abstractC9335o1.f33333c && abstractC9335o0.f33334d == abstractC9335o1.f33334d && abstractC9335o1.m13217a(loadType) <= abstractC9335o0.m13217a(loadType)) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    public static final String m16753p(InterfaceC1138e classDescriptor, String jvmDescriptor) {
        C19981l.m26525g(classDescriptor, "classDescriptor");
        C19981l.m26525g(jvmDescriptor, "jvmDescriptor");
        String str = C0880c.f2903a;
        C18163b c18163bM1541f = C0880c.m1541f(C19955d.m26453g(classDescriptor).f58406a);
        String internalName = c18163bM1541f != null ? C20408b.m26899e(c18163bM1541f) : C0354c.m564h(classDescriptor, C7485C.f25406a);
        C19981l.m26525g(internalName, "internalName");
        return internalName + '.' + jvmDescriptor;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f45956a) {
            case 2:
                return Boolean.valueOf(((InterfaceC17048Q5) C17054R5.f55034b.get()).mo21254a());
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20929i());
        }
    }
}
