package p920w0;

import ai.C8531h;
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.p586ui.modal.C15421d;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C3036o1;
import p234L0.C3415h;
import p295O1.C4288b;
import p295O1.C4303q;
import p295O1.EnumC4300n;
import p337Q1.C4719a;
import p377S.C5559T0;
import p419U0.C6546f;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20547u;
import p757m1.InterfaceC20549v;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;
import p941x0.C24777G0;

/* JADX INFO: renamed from: w0.m3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24145m3 implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<C6546f, Unit> f81199a;

    /* JADX INFO: renamed from: b */
    public final boolean f81200b;

    /* JADX INFO: renamed from: c */
    public final AbstractC23933J5.b f81201c;

    /* JADX INFO: renamed from: d */
    public final C24777G0.b f81202d;

    /* JADX INFO: renamed from: e */
    public final C5559T0 f81203e;

    /* JADX INFO: renamed from: f */
    public final float f81204f;

    public C24145m3() {
        throw null;
    }

    public C24145m3(InterfaceC21233l interfaceC21233l, boolean z10, AbstractC23933J5.b bVar, C24777G0.b bVar2, C5559T0 c5559t0, float f10) {
        this.f81199a = interfaceC21233l;
        this.f81200b = z10;
        this.f81201c = bVar;
        this.f81202d = bVar2;
        this.f81203e = c5559t0;
        this.f81204f = f10;
    }

    /* JADX INFO: renamed from: e */
    public static final int m30396e(int i10, C24145m3 c24145m3, int i11, int i12, AbstractC20556y0 abstractC20556y0, AbstractC20556y0 abstractC20556y1) {
        if (c24145m3.f81200b) {
            i12 = Math.round((1 + 0.0f) * ((i11 - abstractC20556y1.f66671b) / 2.0f));
        }
        int i13 = i10 + i12;
        AbstractC23933J5.b bVar = c24145m3.f81201c;
        return Math.max(i13, (abstractC20556y0 != null ? abstractC20556y0.f66671b : 0) / 2);
    }

    /* JADX INFO: renamed from: a */
    public final int m30397a(InterfaceC20549v interfaceC20549v, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j10, boolean z10, float f10) {
        int[] iArr = {i16, i12, i13, z10 ? 0 : C4303q.m6515n(f10, i15, 0)};
        for (int i18 = 0; i18 < 4; i18++) {
            i14 = Math.max(i14, iArr[i18]);
        }
        C5559T0 c5559t0 = this.f81203e;
        float fMo6312A1 = interfaceC20549v.mo6312A1(c5559t0.f18912c);
        if (!z10) {
            fMo6312A1 = C4303q.m6514m(fMo6312A1, Math.max(fMo6312A1, i15 / 2.0f), f10);
        }
        float fMo6312A2 = fMo6312A1 + i14 + interfaceC20549v.mo6312A1(c5559t0.f18914e);
        if (!z10) {
            i15 = 0;
        }
        return C4288b.m6464f(Math.max(i10, Math.max(i11, C22829a.m29134b(fMo6312A2))) + i15 + i17, j10);
    }

    /* JADX INFO: renamed from: b */
    public final int m30398b(InterfaceC20549v interfaceC20549v, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, float f10) {
        int i17 = i12 + i13;
        int iMax = Math.max(i14 + i17, Math.max(i16 + i17, C4303q.m6515n(f10, i15, 0))) + i10 + i11;
        EnumC4300n enumC4300n = EnumC4300n.Ltr;
        C5559T0 c5559t0 = this.f81203e;
        return C4288b.m6465g(Math.max(iMax, C22829a.m29134b((i15 + interfaceC20549v.mo6312A1(c5559t0.mo8154b(enumC4300n) + c5559t0.mo8155c(enumC4300n))) * f10)), j10);
    }

    /* JADX INFO: renamed from: c */
    public final int m30399c(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10, InterfaceC21237p<? super InterfaceC20547u, ? super Integer, Integer> interfaceC21237p) {
        InterfaceC20547u interfaceC20547u;
        int iM16767o;
        int iIntValue;
        InterfaceC20547u interfaceC20547u2;
        int iIntValue2;
        InterfaceC20547u interfaceC20547u3;
        InterfaceC20547u interfaceC20547u4;
        int iIntValue3;
        InterfaceC20547u interfaceC20547u5;
        int iIntValue4;
        int i11;
        InterfaceC20547u interfaceC20547u6;
        InterfaceC20547u interfaceC20547u7;
        C24145m3 c24145m3 = this;
        float fInvoke = c24145m3.f81202d.invoke();
        List<? extends InterfaceC20547u> list2 = list;
        int size = list2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                interfaceC20547u = null;
                break;
            }
            interfaceC20547u = list.get(i12);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u), "Leading")) {
                break;
            }
            i12++;
        }
        InterfaceC20547u interfaceC20547u8 = interfaceC20547u;
        if (interfaceC20547u8 != null) {
            iM16767o = C13019q.m16767o(i10, interfaceC20547u8.mo27069x(Log.LOG_LEVEL_OFF));
            iIntValue = interfaceC21237p.invoke(interfaceC20547u8, Integer.valueOf(i10)).intValue();
        } else {
            iM16767o = i10;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size2) {
                interfaceC20547u2 = null;
                break;
            }
            interfaceC20547u2 = list.get(i13);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u2), "Trailing")) {
                break;
            }
            i13++;
        }
        InterfaceC20547u interfaceC20547u9 = interfaceC20547u2;
        if (interfaceC20547u9 != null) {
            iM16767o = C13019q.m16767o(iM16767o, interfaceC20547u9.mo27069x(Log.LOG_LEVEL_OFF));
            iIntValue2 = interfaceC21237p.invoke(interfaceC20547u9, Integer.valueOf(i10)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size3) {
                interfaceC20547u3 = null;
                break;
            }
            interfaceC20547u3 = list.get(i14);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u3), "Label")) {
                break;
            }
            i14++;
        }
        InterfaceC20547u interfaceC20547u10 = interfaceC20547u3;
        int iIntValue5 = interfaceC20547u10 != null ? interfaceC21237p.invoke(interfaceC20547u10, Integer.valueOf(C4303q.m6515n(fInvoke, iM16767o, i10))).intValue() : 0;
        int size4 = list2.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size4) {
                interfaceC20547u4 = null;
                break;
            }
            interfaceC20547u4 = list.get(i15);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u4), "Prefix")) {
                break;
            }
            i15++;
        }
        InterfaceC20547u interfaceC20547u11 = interfaceC20547u4;
        if (interfaceC20547u11 != null) {
            iIntValue3 = interfaceC21237p.invoke(interfaceC20547u11, Integer.valueOf(iM16767o)).intValue();
            iM16767o = C13019q.m16767o(iM16767o, interfaceC20547u11.mo27069x(Log.LOG_LEVEL_OFF));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size5) {
                interfaceC20547u5 = null;
                break;
            }
            interfaceC20547u5 = list.get(i16);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u5), "Suffix")) {
                break;
            }
            i16++;
        }
        InterfaceC20547u interfaceC20547u12 = interfaceC20547u5;
        if (interfaceC20547u12 != null) {
            iIntValue4 = interfaceC21237p.invoke(interfaceC20547u12, Integer.valueOf(iM16767o)).intValue();
            iM16767o = C13019q.m16767o(iM16767o, interfaceC20547u12.mo27069x(Log.LOG_LEVEL_OFF));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list2.size();
        int i17 = 0;
        while (i17 < size6) {
            InterfaceC20547u interfaceC20547u13 = list.get(i17);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u13), "TextField")) {
                int iIntValue6 = interfaceC21237p.invoke(interfaceC20547u13, Integer.valueOf(iM16767o)).intValue();
                int size7 = list2.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size7) {
                        i11 = iIntValue6;
                        interfaceC20547u6 = null;
                        break;
                    }
                    interfaceC20547u6 = list.get(i18);
                    i11 = iIntValue6;
                    if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u6), "Hint")) {
                        break;
                    }
                    i18++;
                    iIntValue6 = i11;
                }
                InterfaceC20547u interfaceC20547u14 = interfaceC20547u6;
                int iIntValue7 = interfaceC20547u14 != null ? interfaceC21237p.invoke(interfaceC20547u14, Integer.valueOf(iM16767o)).intValue() : 0;
                int size8 = list2.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size8) {
                        interfaceC20547u7 = null;
                        break;
                    }
                    interfaceC20547u7 = list.get(i19);
                    if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u7), "Supporting")) {
                        break;
                    }
                    i19++;
                }
                InterfaceC20547u interfaceC20547u15 = interfaceC20547u7;
                return c24145m3.m30397a(interfaceC20549v, iIntValue, iIntValue2, iIntValue3, iIntValue4, i11, iIntValue5, iIntValue7, interfaceC20547u15 != null ? interfaceC21237p.invoke(interfaceC20547u15, Integer.valueOf(i10)).intValue() : 0, C4288b.m6460b(0, 0, 15), false, fInvoke);
            }
            i17++;
            iIntValue3 = iIntValue3;
            c24145m3 = this;
        }
        C4719a.m7009c("Collection contains no element matching the predicate.");
        throw new C8531h();
    }

    /* JADX INFO: renamed from: d */
    public final int m30400d(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10, InterfaceC21237p<? super InterfaceC20547u, ? super Integer, Integer> interfaceC21237p) {
        InterfaceC20547u interfaceC20547u;
        InterfaceC20547u interfaceC20547u2;
        InterfaceC20547u interfaceC20547u3;
        InterfaceC20547u interfaceC20547u4;
        InterfaceC20547u interfaceC20547u5;
        InterfaceC20547u interfaceC20547u6;
        List<? extends InterfaceC20547u> list2 = list;
        int size = list2.size();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC20547u interfaceC20547u7 = list.get(i11);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u7), "TextField")) {
                int iIntValue = interfaceC21237p.invoke(interfaceC20547u7, Integer.valueOf(i10)).intValue();
                int size2 = list2.size();
                int i12 = 0;
                while (true) {
                    interfaceC20547u = null;
                    if (i12 >= size2) {
                        interfaceC20547u2 = null;
                        break;
                    }
                    interfaceC20547u2 = list.get(i12);
                    if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u2), "Label")) {
                        break;
                    }
                    i12++;
                }
                InterfaceC20547u interfaceC20547u8 = interfaceC20547u2;
                int iIntValue2 = interfaceC20547u8 != null ? interfaceC21237p.invoke(interfaceC20547u8, Integer.valueOf(i10)).intValue() : 0;
                int size3 = list2.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        interfaceC20547u3 = null;
                        break;
                    }
                    interfaceC20547u3 = list.get(i13);
                    if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u3), "Trailing")) {
                        break;
                    }
                    i13++;
                }
                InterfaceC20547u interfaceC20547u9 = interfaceC20547u3;
                int iIntValue3 = interfaceC20547u9 != null ? interfaceC21237p.invoke(interfaceC20547u9, Integer.valueOf(i10)).intValue() : 0;
                int size4 = list2.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size4) {
                        interfaceC20547u4 = null;
                        break;
                    }
                    interfaceC20547u4 = list.get(i14);
                    if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u4), "Leading")) {
                        break;
                    }
                    i14++;
                }
                InterfaceC20547u interfaceC20547u10 = interfaceC20547u4;
                int iIntValue4 = interfaceC20547u10 != null ? interfaceC21237p.invoke(interfaceC20547u10, Integer.valueOf(i10)).intValue() : 0;
                int size5 = list2.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size5) {
                        interfaceC20547u5 = null;
                        break;
                    }
                    interfaceC20547u5 = list.get(i15);
                    if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u5), "Prefix")) {
                        break;
                    }
                    i15++;
                }
                InterfaceC20547u interfaceC20547u11 = interfaceC20547u5;
                int iIntValue5 = interfaceC20547u11 != null ? interfaceC21237p.invoke(interfaceC20547u11, Integer.valueOf(i10)).intValue() : 0;
                int size6 = list2.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size6) {
                        interfaceC20547u6 = null;
                        break;
                    }
                    interfaceC20547u6 = list.get(i16);
                    if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u6), "Suffix")) {
                        break;
                    }
                    i16++;
                }
                InterfaceC20547u interfaceC20547u12 = interfaceC20547u6;
                int iIntValue6 = interfaceC20547u12 != null ? interfaceC21237p.invoke(interfaceC20547u12, Integer.valueOf(i10)).intValue() : 0;
                int size7 = list2.size();
                for (int i17 = 0; i17 < size7; i17++) {
                    InterfaceC20547u interfaceC20547u13 = list.get(i17);
                    if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u13), "Hint")) {
                        interfaceC20547u = interfaceC20547u13;
                        break;
                    }
                }
                InterfaceC20547u interfaceC20547u14 = interfaceC20547u;
                return m30398b(interfaceC20549v, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, interfaceC20547u14 != null ? interfaceC21237p.invoke(interfaceC20547u14, Integer.valueOf(i10)).intValue() : 0, C4288b.m6460b(0, 0, 15), this.f81202d.invoke());
            }
        }
        C4719a.m7009c("Collection contains no element matching the predicate.");
        throw new C8531h();
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: g */
    public final int mo2982g(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        return m30400d(interfaceC20549v, list, i10, new C24137l3());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, m1.y0] */
    /* JADX WARN: Type inference failed for: r0v54 */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v21 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final p757m1.InterfaceC20510b0 mo2983h(p757m1.InterfaceC20514d0 r52, java.util.List<? extends p757m1.InterfaceC20506Z> r53, long r54) {
        /*
            Method dump skipped, instruction units count: 1176
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p920w0.C24145m3.mo2983h(m1.d0, java.util.List, long):m1.b0");
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: j */
    public final int mo2984j(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        return m30399c(interfaceC20549v, list, i10, new C3036o1(2));
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: k */
    public final int mo2985k(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        return m30399c(interfaceC20549v, list, i10, new C3415h(1));
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: l */
    public final int mo2986l(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        return m30400d(interfaceC20549v, list, i10, new C15421d(2));
    }
}
