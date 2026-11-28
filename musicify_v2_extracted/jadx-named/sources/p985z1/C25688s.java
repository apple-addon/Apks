package p985z1;

import ai.C8537n;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextUtils;
import bi.C10076o;
import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.library3.C12947Q0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19962D;
import p002A1.C0016C;
import p002A1.C0017D;
import p002A1.C0019F;
import p002A1.C0032m;
import p002A1.C0034o;
import p110F1.C1235a;
import p152H1.C1865a;
import p152H1.C1868d;
import p195J3.C2495e;
import p214K1.C3077i;
import p292Nj.C4130u0;
import p295O1.C4287a;
import p295O1.C4288b;
import p419U0.C6544d;
import p438V0.AbstractC6987d0;
import p438V0.AbstractC7014v;
import p438V0.C6989e0;
import p438V0.C6997i0;
import p438V0.C7015w;
import p438V0.InterfaceC7016x;
import p478X0.AbstractC7569f;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z1.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25688s {

    /* JADX INFO: renamed from: a */
    public final C25689t f88315a;

    /* JADX INFO: renamed from: b */
    public final int f88316b;

    /* JADX INFO: renamed from: c */
    public final boolean f88317c;

    /* JADX INFO: renamed from: d */
    public final float f88318d;

    /* JADX INFO: renamed from: e */
    public final float f88319e;

    /* JADX INFO: renamed from: f */
    public final int f88320f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f88321g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f88322h;

    public C25688s(C25689t c25689t, long j10, int i10, int i11) {
        boolean z10;
        int i12;
        int iM6452g;
        int i13;
        this.f88315a = c25689t;
        this.f88316b = i10;
        if (C4287a.m6455j(j10) != 0 || C4287a.m6454i(j10) != 0) {
            C1235a.m2146a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = c25689t.f88327e;
        int size = arrayList2.size();
        float f10 = 0.0f;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i14 >= size) {
                z10 = false;
                break;
            }
            C25691v c25691v = (C25691v) arrayList2.get(i14);
            C1868d c1868d = c25691v.f88335a;
            int iM6453h = C4287a.m6453h(j10);
            if (C4287a.m6448c(j10)) {
                i12 = i14;
                iM6452g = C4287a.m6452g(j10) - ((int) Math.ceil(f10));
                if (iM6452g < 0) {
                    iM6452g = 0;
                }
            } else {
                i12 = i14;
                iM6452g = C4287a.m6452g(j10);
            }
            C25670b c25670b = new C25670b(c1868d, this.f88316b - i15, i11, C4288b.m6460b(iM6453h, iM6452g, 5));
            float fM32003d = c25670b.m32003d() + f10;
            C0017D c0017d = c25670b.f88258d;
            int i16 = i15 + c0017d.f85g;
            arrayList.add(new C25690u(c25670b, c25691v.f88336b, c25691v.f88337c, i15, i16, f10, fM32003d));
            if (!c0017d.f82d) {
                if (i16 == this.f88316b) {
                    i13 = i12;
                    if (i13 != C10076o.m14389s(this.f88315a.f88327e)) {
                    }
                } else {
                    i13 = i12;
                }
                i14 = i13 + 1;
                i15 = i16;
                f10 = fM32003d;
            }
            z10 = true;
            i15 = i16;
            f10 = fM32003d;
            break;
        }
        this.f88319e = f10;
        this.f88320f = i15;
        this.f88317c = z10;
        this.f88322h = arrayList;
        this.f88318d = C4287a.m6453h(j10);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i17 = 0; i17 < size2; i17++) {
            C25690u c25690u = (C25690u) arrayList.get(i17);
            List<C6544d> listM32006g = c25690u.f88328a.m32006g();
            ArrayList arrayList4 = new ArrayList(listM32006g.size());
            int size3 = listM32006g.size();
            for (int i18 = 0; i18 < size3; i18++) {
                C6544d c6544d = listM32006g.get(i18);
                arrayList4.add(c6544d != null ? c25690u.m32047a(c6544d) : null);
            }
            C10080s.m14400D(arrayList4, arrayList3);
        }
        if (arrayList3.size() < this.f88315a.f88324b.size()) {
            int size4 = this.f88315a.f88324b.size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i19 = 0; i19 < size4; i19++) {
                arrayList5.add(null);
            }
            arrayList3 = C10083v.m14465u0(arrayList5, arrayList3);
        }
        this.f88321g = arrayList3;
    }

    /* JADX INFO: renamed from: i */
    public static void m32034i(C25688s c25688s, InterfaceC7016x interfaceC7016x, long j10, C6989e0 c6989e0, C3077i c3077i, AbstractC7569f abstractC7569f) {
        interfaceC7016x.save();
        ArrayList arrayList = c25688s.f88322h;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C25690u c25690u = (C25690u) arrayList.get(i10);
            c25690u.f88328a.m32010k(interfaceC7016x, j10, c6989e0, c3077i, abstractC7569f);
            interfaceC7016x.mo9406a(0.0f, c25690u.f88328a.m32003d());
        }
        interfaceC7016x.mo9412g();
    }

    /* JADX INFO: renamed from: j */
    public static void m32035j(C25688s c25688s, InterfaceC7016x interfaceC7016x, AbstractC7014v abstractC7014v, float f10, C6989e0 c6989e0, C3077i c3077i, AbstractC7569f abstractC7569f) {
        interfaceC7016x.save();
        ArrayList arrayList = c25688s.f88322h;
        if (arrayList.size() <= 1 || (abstractC7014v instanceof C6997i0)) {
            C1865a.m3093i(c25688s, interfaceC7016x, abstractC7014v, f10, c6989e0, c3077i, abstractC7569f);
        } else {
            if (!(abstractC7014v instanceof AbstractC6987d0)) {
                throw new C8537n();
            }
            int size = arrayList.size();
            float fMax = 0.0f;
            float fM32003d = 0.0f;
            for (int i10 = 0; i10 < size; i10++) {
                C25690u c25690u = (C25690u) arrayList.get(i10);
                fM32003d += c25690u.f88328a.m32003d();
                fMax = Math.max(fMax, c25690u.f88328a.m32008i());
            }
            Shader shaderMo8653b = ((AbstractC6987d0) abstractC7014v).mo8653b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fM32003d)) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderMo8653b.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                C25690u c25690u2 = (C25690u) arrayList.get(i11);
                c25690u2.f88328a.m32011l(interfaceC7016x, new C7015w(shaderMo8653b), f10, c6989e0, c3077i, abstractC7569f);
                C25670b c25670b = c25690u2.f88328a;
                interfaceC7016x.mo9406a(0.0f, c25670b.m32003d());
                matrix.setTranslate(0.0f, -c25670b.m32003d());
                shaderMo8653b.setLocalMatrix(matrix);
            }
        }
        interfaceC7016x.mo9412g();
    }

    /* JADX INFO: renamed from: a */
    public final void m32036a(final long j10, final float[] fArr) {
        m32044k(C25664W.m31991g(j10));
        m32045l(C25664W.m31990f(j10));
        final C19962D c19962d = new C19962D();
        c19962d.f64585a = 0;
        final C19961C c19961c = new C19961C();
        C12947Q0.m16691u(this.f88322h, j10, new InterfaceC21233l() { // from class: z1.q
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                C25670b c25670b;
                long j11;
                boolean z10;
                float fM109a;
                float fM109a2;
                C25690u c25690u = (C25690u) obj;
                int i10 = c25690u.f88329b;
                long j12 = j10;
                int iM31991g = i10 > C25664W.m31991g(j12) ? c25690u.f88329b : C25664W.m31991g(j12);
                int iM31990f = C25664W.m31990f(j12);
                int iM31990f2 = c25690u.f88330c;
                if (iM31990f2 >= iM31990f) {
                    iM31990f2 = C25664W.m31990f(j12);
                }
                long jM6260d = C4130u0.m6260d(c25690u.m32050d(iM31991g), c25690u.m32050d(iM31990f2));
                C19962D c19962d2 = c19962d;
                int i11 = c19962d2.f64585a;
                C25670b c25670b2 = c25690u.f88328a;
                float[] fArr2 = fArr;
                int iM31991g2 = C25664W.m31991g(jM6260d);
                int iM31990f3 = C25664W.m31990f(jM6260d);
                C0017D c0017d = c25670b2.f88258d;
                Layout layout = c0017d.f84f;
                int length = layout.getText().length();
                if (iM31991g2 < 0) {
                    C1235a.m2146a("startOffset must be > 0");
                }
                if (iM31991g2 >= length) {
                    C1235a.m2146a("startOffset must be less than text length");
                }
                if (iM31990f3 <= iM31991g2) {
                    C1235a.m2146a("endOffset must be greater than startOffset");
                }
                if (iM31990f3 > length) {
                    C1235a.m2146a("endOffset must be smaller or equal to text length");
                }
                if (fArr2.length - i11 < (iM31990f3 - iM31991g2) * 4) {
                    C1235a.m2146a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout.getLineForOffset(iM31991g2);
                int lineForOffset2 = layout.getLineForOffset(iM31990f3 - 1);
                C0032m c0032m = new C0032m(c0017d);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int iM63f = c0017d.m63f(lineForOffset);
                        int iMax = Math.max(iM31991g2, lineStart);
                        int iMin = Math.min(iM31990f3, iM63f);
                        float fM64g = c0017d.m64g(lineForOffset);
                        float fM62e = c0017d.m62e(lineForOffset);
                        c25670b = c25670b2;
                        j11 = jM6260d;
                        boolean z11 = false;
                        boolean z12 = layout.getParagraphDirection(lineForOffset) == 1;
                        while (iMax < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(iMax);
                            if (!z12 || zIsRtlCharAt) {
                                if (z12 && zIsRtlCharAt) {
                                    z11 = false;
                                    float fM109a3 = c0032m.m109a(false, false, false, iMax);
                                    z10 = z12;
                                    fM109a = c0032m.m109a(true, true, false, iMax + 1);
                                    fM109a2 = fM109a3;
                                } else {
                                    z10 = z12;
                                    z11 = false;
                                    if (z10 || !zIsRtlCharAt) {
                                        fM109a = c0032m.m109a(false, false, false, iMax);
                                        fM109a2 = c0032m.m109a(true, true, false, iMax + 1);
                                    } else {
                                        fM109a2 = c0032m.m109a(false, false, true, iMax);
                                        fM109a = c0032m.m109a(true, true, true, iMax + 1);
                                    }
                                }
                                fArr2[i11] = fM109a;
                                fArr2[i11 + 1] = fM64g;
                                fArr2[i11 + 2] = fM109a2;
                                fArr2[i11 + 3] = fM62e;
                                i11 += 4;
                                iMax++;
                                z12 = z10;
                            } else {
                                fM109a = c0032m.m109a(z11, z11, true, iMax);
                                z10 = z12;
                                fM109a2 = c0032m.m109a(true, true, true, iMax + 1);
                            }
                            z11 = false;
                            fArr2[i11] = fM109a;
                            fArr2[i11 + 1] = fM64g;
                            fArr2[i11 + 2] = fM109a2;
                            fArr2[i11 + 3] = fM62e;
                            i11 += 4;
                            iMax++;
                            z12 = z10;
                        }
                        if (lineForOffset == lineForOffset2) {
                            break;
                        }
                        lineForOffset++;
                        c25670b2 = c25670b;
                        jM6260d = j11;
                    }
                } else {
                    c25670b = c25670b2;
                    j11 = jM6260d;
                }
                int iM31989e = (C25664W.m31989e(j11) * 4) + c19962d2.f64585a;
                int i12 = c19962d2.f64585a;
                while (true) {
                    C19961C c19961c2 = c19961c;
                    if (i12 >= iM31989e) {
                        c19962d2.f64585a = iM31989e;
                        c19961c2.f64584a = c25670b.m32003d() + c19961c2.f64584a;
                        return Unit.f64582a;
                    }
                    int i13 = i12 + 1;
                    float f10 = fArr2[i13];
                    float f11 = c19961c2.f64584a;
                    fArr2[i13] = f10 + f11;
                    int i14 = i12 + 3;
                    fArr2[i14] = fArr2[i14] + f11;
                    i12 += 4;
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final float m32037b(int i10) {
        m32046m(i10);
        ArrayList arrayList = this.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(C12947Q0.m16689s(i10, arrayList));
        C25670b c25670b = c25690u.f88328a;
        return c25670b.f88258d.m62e(i10 - c25690u.f88331d) + c25690u.f88333f;
    }

    /* JADX INFO: renamed from: c */
    public final int m32038c(int i10, boolean z10) {
        int iM63f;
        m32046m(i10);
        ArrayList arrayList = this.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(C12947Q0.m16689s(i10, arrayList));
        C25670b c25670b = c25690u.f88328a;
        int i11 = i10 - c25690u.f88331d;
        C0017D c0017d = c25670b.f88258d;
        if (z10) {
            Layout layout = c0017d.f84f;
            ThreadLocal<C0016C> threadLocal = C0019F.f96a;
            if (layout.getEllipsisCount(i11) <= 0 || c0017d.f80b != TextUtils.TruncateAt.END) {
                C0034o c0034oM60c = c0017d.m60c();
                Layout layout2 = c0034oM60c.f106a;
                iM63f = c0034oM60c.m116f(layout2.getLineEnd(i11), layout2.getLineStart(i11));
            } else {
                iM63f = layout.getEllipsisStart(i11) + layout.getLineStart(i11);
            }
        } else {
            iM63f = c0017d.m63f(i11);
        }
        return iM63f + c25690u.f88329b;
    }

    /* JADX INFO: renamed from: d */
    public final int m32039d(int i10) {
        int iM16688r;
        int length = this.f88315a.f88323a.f88265b.length();
        ArrayList arrayList = this.f88322h;
        if (i10 >= length) {
            iM16688r = C10076o.m14389s(arrayList);
        } else {
            iM16688r = i10 < 0 ? 0 : C12947Q0.m16688r(i10, arrayList);
        }
        C25690u c25690u = (C25690u) arrayList.get(iM16688r);
        return c25690u.f88328a.f88258d.f84f.getLineForOffset(c25690u.m32050d(i10)) + c25690u.f88331d;
    }

    /* JADX INFO: renamed from: e */
    public final int m32040e(float f10) {
        ArrayList arrayList = this.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(C12947Q0.m16690t(arrayList, f10));
        int i10 = c25690u.f88330c - c25690u.f88329b;
        int i11 = c25690u.f88331d;
        if (i10 == 0) {
            return i11;
        }
        float f11 = f10 - c25690u.f88333f;
        C0017D c0017d = c25690u.f88328a.f88258d;
        return c0017d.f84f.getLineForVertical(((int) f11) - c0017d.f86h) + i11;
    }

    /* JADX INFO: renamed from: f */
    public final float m32041f(int i10) {
        m32046m(i10);
        ArrayList arrayList = this.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(C12947Q0.m16689s(i10, arrayList));
        C25670b c25670b = c25690u.f88328a;
        return c25670b.f88258d.m64g(i10 - c25690u.f88331d) + c25690u.f88333f;
    }

    /* JADX INFO: renamed from: g */
    public final int m32042g(long j10) {
        ArrayList arrayList = this.f88322h;
        int i10 = (int) (j10 & 4294967295L);
        C25690u c25690u = (C25690u) arrayList.get(C12947Q0.m16690t(arrayList, Float.intBitsToFloat(i10)));
        int i11 = c25690u.f88330c;
        int i12 = c25690u.f88329b;
        if (i11 - i12 == 0) {
            return i12;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i10) - c25690u.f88333f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        C25670b c25670b = c25690u.f88328a;
        int iIntBitsToFloat = (int) Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits));
        C0017D c0017d = c25670b.f88258d;
        int i13 = iIntBitsToFloat - c0017d.f86h;
        Layout layout = c0017d.f84f;
        int lineForVertical = layout.getLineForVertical(i13);
        return layout.getOffsetForHorizontal(lineForVertical, (c0017d.m59b(lineForVertical) * (-1)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))) + i12;
    }

    /* JADX INFO: renamed from: h */
    public final long m32043h(C6544d c6544d, int i10, InterfaceC25657O interfaceC25657O) {
        long jM32048b;
        long j10;
        ArrayList arrayList = this.f88322h;
        int iM16690t = C12947Q0.m16690t(arrayList, c6544d.f22022b);
        float f10 = ((C25690u) arrayList.get(iM16690t)).f88334g;
        float f11 = c6544d.f22024d;
        if (f10 >= f11 || iM16690t == C10076o.m14389s(arrayList)) {
            C25690u c25690u = (C25690u) arrayList.get(iM16690t);
            return c25690u.m32048b(c25690u.f88328a.m32007h(c25690u.m32049c(c6544d), i10, interfaceC25657O), true);
        }
        int iM16690t2 = C12947Q0.m16690t(arrayList, f11);
        long jM32048b2 = C25664W.f88245b;
        while (true) {
            jM32048b = C25664W.f88245b;
            if (!C25664W.m31987c(jM32048b2, jM32048b) || iM16690t > iM16690t2) {
                break;
            }
            C25690u c25690u2 = (C25690u) arrayList.get(iM16690t);
            jM32048b2 = c25690u2.m32048b(c25690u2.f88328a.m32007h(c25690u2.m32049c(c6544d), i10, interfaceC25657O), true);
            iM16690t++;
        }
        if (C25664W.m31987c(jM32048b2, jM32048b)) {
            return jM32048b;
        }
        while (true) {
            j10 = C25664W.f88245b;
            if (!C25664W.m31987c(jM32048b, j10) || iM16690t > iM16690t2) {
                break;
            }
            C25690u c25690u3 = (C25690u) arrayList.get(iM16690t2);
            jM32048b = c25690u3.m32048b(c25690u3.f88328a.m32007h(c25690u3.m32049c(c6544d), i10, interfaceC25657O), true);
            iM16690t2--;
        }
        return C25664W.m31987c(jM32048b, j10) ? jM32048b2 : C4130u0.m6260d((int) (jM32048b2 >> 32), (int) (4294967295L & jM32048b));
    }

    /* JADX INFO: renamed from: k */
    public final void m32044k(int i10) {
        boolean z10 = false;
        C25689t c25689t = this.f88315a;
        if (i10 >= 0 && i10 < c25689t.f88323a.f88265b.length()) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "offset(", ") is out of bounds [0, ");
        sbM3981c.append(c25689t.f88323a.f88265b.length());
        sbM3981c.append(')');
        C1235a.m2146a(sbM3981c.toString());
    }

    /* JADX INFO: renamed from: l */
    public final void m32045l(int i10) {
        boolean z10 = false;
        C25689t c25689t = this.f88315a;
        if (i10 >= 0 && i10 <= c25689t.f88323a.f88265b.length()) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "offset(", ") is out of bounds [0, ");
        sbM3981c.append(c25689t.f88323a.f88265b.length());
        sbM3981c.append(']');
        C1235a.m2146a(sbM3981c.toString());
    }

    /* JADX INFO: renamed from: m */
    public final void m32046m(int i10) {
        boolean z10 = false;
        int i11 = this.f88320f;
        if (i10 >= 0 && i10 < i11) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        C1235a.m2146a("lineIndex(" + i10 + ") is out of bounds [0, " + i11 + ')');
    }
}
