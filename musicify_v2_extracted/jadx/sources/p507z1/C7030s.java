package p507z1;

import A1.D;
import A1.F;
import A1.m;
import H1.d;
import J3.C1334e;
import K1.i;
import Nj.C1727u0;
import O1.a;
import O1.b;
import V0.AbstractC2555v;
import V0.C2556w;
import V0.InterfaceC2557x;
import V0.d0;
import V0.e0;
import V0.i0;
import X0.f;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextUtils;
import com.apple.android.music.library3.Q0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C;
import p020ai.n;
import p042bi.o;
import p042bi.s;
import p042bi.v;
import p308oi.l;

/* JADX INFO: renamed from: z1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7030s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7031t f86397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f86400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f86401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f86402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f86403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f86404h;

    public C7030s(C7031t c7031t, long j10, int i10, int i11) {
        boolean z10;
        int i12;
        int iG;
        int i13;
        this.f86397a = c7031t;
        this.f86398b = i10;
        if (a.j(j10) != 0 || a.i(j10) != 0) {
            F1.a.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = c7031t.f86409e;
        int size = arrayList2.size();
        float f10 = 0.0f;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i14 >= size) {
                z10 = false;
                break;
            }
            C7033v c7033v = (C7033v) arrayList2.get(i14);
            d dVar = c7033v.f86417a;
            int iH = a.h(j10);
            if (a.c(j10)) {
                i12 = i14;
                iG = a.g(j10) - ((int) Math.ceil(f10));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                i12 = i14;
                iG = a.g(j10);
            }
            C7014b c7014b = new C7014b(dVar, this.f86398b - i15, i11, b.b(iH, iG, 5));
            float fD = c7014b.d() + f10;
            D d10 = c7014b.f86340d;
            int i16 = i15 + d10.f125g;
            arrayList.add(new C7032u(c7014b, c7033v.f86418b, c7033v.f86419c, i15, i16, f10, fD));
            if (!d10.f122d) {
                if (i16 == this.f86398b) {
                    i13 = i12;
                    if (i13 != o.s(this.f86397a.f86409e)) {
                    }
                } else {
                    i13 = i12;
                }
                i14 = i13 + 1;
                i15 = i16;
                f10 = fD;
            }
            z10 = true;
            i15 = i16;
            f10 = fD;
            break;
        }
        this.f86401e = f10;
        this.f86402f = i15;
        this.f86399c = z10;
        this.f86404h = arrayList;
        this.f86400d = a.h(j10);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i17 = 0; i17 < size2; i17++) {
            C7032u c7032u = (C7032u) arrayList.get(i17);
            List<U0.d> listG = c7032u.f86410a.g();
            ArrayList arrayList4 = new ArrayList(listG.size());
            int size3 = listG.size();
            for (int i18 = 0; i18 < size3; i18++) {
                U0.d dVar2 = listG.get(i18);
                arrayList4.add(dVar2 != null ? c7032u.a(dVar2) : null);
            }
            s.D(arrayList4, arrayList3);
        }
        if (arrayList3.size() < this.f86397a.f86406b.size()) {
            int size4 = this.f86397a.f86406b.size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i19 = 0; i19 < size4; i19++) {
                arrayList5.add(null);
            }
            arrayList3 = v.u0(arrayList5, arrayList3);
        }
        this.f86403g = arrayList3;
    }

    public static void i(C7030s c7030s, InterfaceC2557x interfaceC2557x, long j10, e0 e0Var, i iVar, f fVar) {
        interfaceC2557x.save();
        ArrayList arrayList = c7030s.f86404h;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C7032u c7032u = (C7032u) arrayList.get(i10);
            c7032u.f86410a.k(interfaceC2557x, j10, e0Var, iVar, fVar);
            interfaceC2557x.a(0.0f, c7032u.f86410a.d());
        }
        interfaceC2557x.g();
    }

    public static void j(C7030s c7030s, InterfaceC2557x interfaceC2557x, AbstractC2555v abstractC2555v, float f10, e0 e0Var, i iVar, f fVar) {
        interfaceC2557x.save();
        ArrayList arrayList = c7030s.f86404h;
        if (arrayList.size() <= 1 || (abstractC2555v instanceof i0)) {
            H1.a.i(c7030s, interfaceC2557x, abstractC2555v, f10, e0Var, iVar, fVar);
        } else {
            if (!(abstractC2555v instanceof d0)) {
                throw new n();
            }
            int size = arrayList.size();
            float fMax = 0.0f;
            float fD = 0.0f;
            for (int i10 = 0; i10 < size; i10++) {
                C7032u c7032u = (C7032u) arrayList.get(i10);
                fD += c7032u.f86410a.d();
                fMax = Math.max(fMax, c7032u.f86410a.i());
            }
            Shader shaderB = ((d0) abstractC2555v).b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fD)) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                C7032u c7032u2 = (C7032u) arrayList.get(i11);
                c7032u2.f86410a.l(interfaceC2557x, new C2556w(shaderB), f10, e0Var, iVar, fVar);
                C7014b c7014b = c7032u2.f86410a;
                interfaceC2557x.a(0.0f, c7014b.d());
                matrix.setTranslate(0.0f, -c7014b.d());
                shaderB.setLocalMatrix(matrix);
            }
        }
        interfaceC2557x.g();
    }

    public final void a(final long j10, final float[] fArr) {
        k(W.g(j10));
        l(W.f(j10));
        final kotlin.jvm.internal.D d10 = new kotlin.jvm.internal.D();
        d10.f62967a = 0;
        final C c10 = new C();
        Q0.u(this.f86404h, j10, new l() { // from class: z1.q
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                C7014b c7014b;
                long j11;
                boolean z10;
                float fA;
                float fA2;
                C7032u c7032u = (C7032u) obj;
                int i10 = c7032u.f86411b;
                long j12 = j10;
                int iG = i10 > W.g(j12) ? c7032u.f86411b : W.g(j12);
                int iF = W.f(j12);
                int iF2 = c7032u.f86412c;
                if (iF2 >= iF) {
                    iF2 = W.f(j12);
                }
                long jD = C1727u0.d(c7032u.d(iG), c7032u.d(iF2));
                kotlin.jvm.internal.D d11 = d10;
                int i11 = d11.f62967a;
                C7014b c7014b2 = c7032u.f86410a;
                float[] fArr2 = fArr;
                int iG2 = W.g(jD);
                int iF3 = W.f(jD);
                D d12 = c7014b2.f86340d;
                Layout layout = d12.f124f;
                int length = layout.getText().length();
                if (iG2 < 0) {
                    F1.a.a("startOffset must be > 0");
                }
                if (iG2 >= length) {
                    F1.a.a("startOffset must be less than text length");
                }
                if (iF3 <= iG2) {
                    F1.a.a("endOffset must be greater than startOffset");
                }
                if (iF3 > length) {
                    F1.a.a("endOffset must be smaller or equal to text length");
                }
                if (fArr2.length - i11 < (iF3 - iG2) * 4) {
                    F1.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout.getLineForOffset(iG2);
                int lineForOffset2 = layout.getLineForOffset(iF3 - 1);
                m mVar = new m(d12);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int iF4 = d12.f(lineForOffset);
                        int iMax = Math.max(iG2, lineStart);
                        int iMin = Math.min(iF3, iF4);
                        float fG = d12.g(lineForOffset);
                        float fE = d12.e(lineForOffset);
                        c7014b = c7014b2;
                        j11 = jD;
                        boolean z11 = false;
                        boolean z12 = layout.getParagraphDirection(lineForOffset) == 1;
                        while (iMax < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(iMax);
                            if (!z12 || zIsRtlCharAt) {
                                if (z12 && zIsRtlCharAt) {
                                    z11 = false;
                                    float fA3 = mVar.a(false, false, false, iMax);
                                    z10 = z12;
                                    fA = mVar.a(true, true, false, iMax + 1);
                                    fA2 = fA3;
                                } else {
                                    z10 = z12;
                                    z11 = false;
                                    if (z10 || !zIsRtlCharAt) {
                                        fA = mVar.a(false, false, false, iMax);
                                        fA2 = mVar.a(true, true, false, iMax + 1);
                                    } else {
                                        fA2 = mVar.a(false, false, true, iMax);
                                        fA = mVar.a(true, true, true, iMax + 1);
                                    }
                                }
                                fArr2[i11] = fA;
                                fArr2[i11 + 1] = fG;
                                fArr2[i11 + 2] = fA2;
                                fArr2[i11 + 3] = fE;
                                i11 += 4;
                                iMax++;
                                z12 = z10;
                            } else {
                                fA = mVar.a(z11, z11, true, iMax);
                                z10 = z12;
                                fA2 = mVar.a(true, true, true, iMax + 1);
                            }
                            z11 = false;
                            fArr2[i11] = fA;
                            fArr2[i11 + 1] = fG;
                            fArr2[i11 + 2] = fA2;
                            fArr2[i11 + 3] = fE;
                            i11 += 4;
                            iMax++;
                            z12 = z10;
                        }
                        if (lineForOffset == lineForOffset2) {
                            break;
                        }
                        lineForOffset++;
                        c7014b2 = c7014b;
                        jD = j11;
                    }
                } else {
                    c7014b = c7014b2;
                    j11 = jD;
                }
                int iE = (W.e(j11) * 4) + d11.f62967a;
                int i12 = d11.f62967a;
                while (true) {
                    C c11 = c10;
                    if (i12 >= iE) {
                        d11.f62967a = iE;
                        c11.f62966a = c7014b.d() + c11.f62966a;
                        return Unit.f62964a;
                    }
                    int i13 = i12 + 1;
                    float f10 = fArr2[i13];
                    float f11 = c11.f62966a;
                    fArr2[i13] = f10 + f11;
                    int i14 = i12 + 3;
                    fArr2[i14] = fArr2[i14] + f11;
                    i12 += 4;
                }
            }
        });
    }

    public final float b(int i10) {
        m(i10);
        ArrayList arrayList = this.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(Q0.s(i10, arrayList));
        C7014b c7014b = c7032u.f86410a;
        return c7014b.f86340d.e(i10 - c7032u.f86413d) + c7032u.f86415f;
    }

    public final int c(int i10, boolean z10) {
        int iF;
        m(i10);
        ArrayList arrayList = this.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(Q0.s(i10, arrayList));
        C7014b c7014b = c7032u.f86410a;
        int i11 = i10 - c7032u.f86413d;
        D d10 = c7014b.f86340d;
        if (z10) {
            Layout layout = d10.f124f;
            ThreadLocal<A1.C> threadLocal = F.f135a;
            if (layout.getEllipsisCount(i11) <= 0 || d10.f120b != TextUtils.TruncateAt.END) {
                A1.o oVarC = d10.c();
                Layout layout2 = oVarC.f145a;
                iF = oVarC.f(layout2.getLineEnd(i11), layout2.getLineStart(i11));
            } else {
                iF = layout.getEllipsisStart(i11) + layout.getLineStart(i11);
            }
        } else {
            iF = d10.f(i11);
        }
        return iF + c7032u.f86411b;
    }

    public final int d(int i10) {
        int iR;
        int length = this.f86397a.f86405a.f86347b.length();
        ArrayList arrayList = this.f86404h;
        if (i10 >= length) {
            iR = o.s(arrayList);
        } else {
            iR = i10 < 0 ? 0 : Q0.r(i10, arrayList);
        }
        C7032u c7032u = (C7032u) arrayList.get(iR);
        return c7032u.f86410a.f86340d.f124f.getLineForOffset(c7032u.d(i10)) + c7032u.f86413d;
    }

    public final int e(float f10) {
        ArrayList arrayList = this.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(Q0.t(arrayList, f10));
        int i10 = c7032u.f86412c - c7032u.f86411b;
        int i11 = c7032u.f86413d;
        if (i10 == 0) {
            return i11;
        }
        float f11 = f10 - c7032u.f86415f;
        D d10 = c7032u.f86410a.f86340d;
        return d10.f124f.getLineForVertical(((int) f11) - d10.f126h) + i11;
    }

    public final float f(int i10) {
        m(i10);
        ArrayList arrayList = this.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(Q0.s(i10, arrayList));
        C7014b c7014b = c7032u.f86410a;
        return c7014b.f86340d.g(i10 - c7032u.f86413d) + c7032u.f86415f;
    }

    public final int g(long j10) {
        ArrayList arrayList = this.f86404h;
        int i10 = (int) (j10 & 4294967295L);
        C7032u c7032u = (C7032u) arrayList.get(Q0.t(arrayList, Float.intBitsToFloat(i10)));
        int i11 = c7032u.f86412c;
        int i12 = c7032u.f86411b;
        if (i11 - i12 == 0) {
            return i12;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i10) - c7032u.f86415f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        C7014b c7014b = c7032u.f86410a;
        int iIntBitsToFloat = (int) Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits));
        D d10 = c7014b.f86340d;
        int i13 = iIntBitsToFloat - d10.f126h;
        Layout layout = d10.f124f;
        int lineForVertical = layout.getLineForVertical(i13);
        return layout.getOffsetForHorizontal(lineForVertical, (d10.b(lineForVertical) * (-1)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))) + i12;
    }

    public final long h(U0.d dVar, int i10, O o10) {
        long jB;
        long j10;
        ArrayList arrayList = this.f86404h;
        int iT = Q0.t(arrayList, dVar.f21746b);
        float f10 = ((C7032u) arrayList.get(iT)).f86416g;
        float f11 = dVar.f21748d;
        if (f10 >= f11 || iT == o.s(arrayList)) {
            C7032u c7032u = (C7032u) arrayList.get(iT);
            return c7032u.b(c7032u.f86410a.h(c7032u.c(dVar), i10, o10), true);
        }
        int iT2 = Q0.t(arrayList, f11);
        long jB2 = W.f86327b;
        while (true) {
            jB = W.f86327b;
            if (!W.c(jB2, jB) || iT > iT2) {
                break;
            }
            C7032u c7032u2 = (C7032u) arrayList.get(iT);
            jB2 = c7032u2.b(c7032u2.f86410a.h(c7032u2.c(dVar), i10, o10), true);
            iT++;
        }
        if (W.c(jB2, jB)) {
            return jB;
        }
        while (true) {
            j10 = W.f86327b;
            if (!W.c(jB, j10) || iT > iT2) {
                break;
            }
            C7032u c7032u3 = (C7032u) arrayList.get(iT2);
            jB = c7032u3.b(c7032u3.f86410a.h(c7032u3.c(dVar), i10, o10), true);
            iT2--;
        }
        return W.c(jB, j10) ? jB2 : C1727u0.d((int) (jB2 >> 32), (int) (4294967295L & jB));
    }

    public final void k(int i10) {
        boolean z10 = false;
        C7031t c7031t = this.f86397a;
        if (i10 >= 0 && i10 < c7031t.f86405a.f86347b.length()) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbC = C1334e.c(i10, "offset(", ") is out of bounds [0, ");
        sbC.append(c7031t.f86405a.f86347b.length());
        sbC.append(')');
        F1.a.a(sbC.toString());
    }

    public final void l(int i10) {
        boolean z10 = false;
        C7031t c7031t = this.f86397a;
        if (i10 >= 0 && i10 <= c7031t.f86405a.f86347b.length()) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbC = C1334e.c(i10, "offset(", ") is out of bounds [0, ");
        sbC.append(c7031t.f86405a.f86347b.length());
        sbC.append(']');
        F1.a.a(sbC.toString());
    }

    public final void m(int i10) {
        boolean z10 = false;
        int i11 = this.f86402f;
        if (i10 >= 0 && i10 < i11) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        F1.a.a("lineIndex(" + i10 + ") is out of bounds [0, " + i11 + ')');
    }
}
