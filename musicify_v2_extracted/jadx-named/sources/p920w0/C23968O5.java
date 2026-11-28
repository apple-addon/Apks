package p920w0;

import ai.C8531h;
import com.apple.android.music.library3.librarypin.C13019q;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p295O1.C4288b;
import p295O1.C4303q;
import p337Q1.C4719a;
import p377S.C5559T0;
import p581cb.C10206U;
import p705j3.C19285l;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20547u;
import p757m1.InterfaceC20549v;
import p803oi.InterfaceC21237p;
import p941x0.C24777G0;
import p963y0.C25223B;

/* JADX INFO: renamed from: w0.O5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23968O5 implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final boolean f80228a;

    /* JADX INFO: renamed from: b */
    public final AbstractC23933J5.b f80229b;

    /* JADX INFO: renamed from: c */
    public final C24777G0.b f80230c;

    /* JADX INFO: renamed from: d */
    public final C5559T0 f80231d;

    /* JADX INFO: renamed from: e */
    public final float f80232e;

    public C23968O5(boolean z10, AbstractC23933J5.b bVar, C24777G0.b bVar2, C5559T0 c5559t0, float f10) {
        this.f80228a = z10;
        this.f80229b = bVar;
        this.f80230c = bVar2;
        this.f80231d = c5559t0;
        this.f80232e = f10;
    }

    /* JADX INFO: renamed from: c */
    public static int m30314c(int i10, List list, InterfaceC21237p interfaceC21237p) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        List list2 = list;
        int size = list2.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj7 = list.get(i11);
            if (C19981l.m26521c(C13019q.m16763k((InterfaceC20547u) obj7), "TextField")) {
                int iIntValue = ((Number) interfaceC21237p.invoke(obj7, Integer.valueOf(i10))).intValue();
                int size2 = list2.size();
                int i12 = 0;
                while (true) {
                    obj = null;
                    if (i12 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i12);
                    if (C19981l.m26521c(C13019q.m16763k((InterfaceC20547u) obj2), "Label")) {
                        break;
                    }
                    i12++;
                }
                InterfaceC20547u interfaceC20547u = (InterfaceC20547u) obj2;
                int iIntValue2 = interfaceC20547u != null ? ((Number) interfaceC21237p.invoke(interfaceC20547u, Integer.valueOf(i10))).intValue() : 0;
                int size3 = list2.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i13);
                    if (C19981l.m26521c(C13019q.m16763k((InterfaceC20547u) obj3), "Trailing")) {
                        break;
                    }
                    i13++;
                }
                InterfaceC20547u interfaceC20547u2 = (InterfaceC20547u) obj3;
                int iIntValue3 = interfaceC20547u2 != null ? ((Number) interfaceC21237p.invoke(interfaceC20547u2, Integer.valueOf(i10))).intValue() : 0;
                int size4 = list2.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i14);
                    if (C19981l.m26521c(C13019q.m16763k((InterfaceC20547u) obj4), "Prefix")) {
                        break;
                    }
                    i14++;
                }
                InterfaceC20547u interfaceC20547u3 = (InterfaceC20547u) obj4;
                int iIntValue4 = interfaceC20547u3 != null ? ((Number) interfaceC21237p.invoke(interfaceC20547u3, Integer.valueOf(i10))).intValue() : 0;
                int size5 = list2.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i15);
                    if (C19981l.m26521c(C13019q.m16763k((InterfaceC20547u) obj5), "Suffix")) {
                        break;
                    }
                    i15++;
                }
                InterfaceC20547u interfaceC20547u4 = (InterfaceC20547u) obj5;
                int iIntValue5 = interfaceC20547u4 != null ? ((Number) interfaceC21237p.invoke(interfaceC20547u4, Integer.valueOf(i10))).intValue() : 0;
                int size6 = list2.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i16);
                    if (C19981l.m26521c(C13019q.m16763k((InterfaceC20547u) obj6), "Leading")) {
                        break;
                    }
                    i16++;
                }
                InterfaceC20547u interfaceC20547u5 = (InterfaceC20547u) obj6;
                int iIntValue6 = interfaceC20547u5 != null ? ((Number) interfaceC21237p.invoke(interfaceC20547u5, Integer.valueOf(i10))).intValue() : 0;
                int size7 = list2.size();
                for (int i17 = 0; i17 < size7; i17++) {
                    Object obj8 = list.get(i17);
                    if (C19981l.m26521c(C13019q.m16763k((InterfaceC20547u) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                InterfaceC20547u interfaceC20547u6 = (InterfaceC20547u) obj;
                int i18 = iIntValue4 + iIntValue5;
                return C4288b.m6465g(Math.max(iIntValue + i18, Math.max((interfaceC20547u6 != null ? ((Number) interfaceC21237p.invoke(interfaceC20547u6, Integer.valueOf(i10))).intValue() : 0) + i18, iIntValue2)) + iIntValue6 + iIntValue3, C4288b.m6460b(0, 0, 15));
            }
        }
        C4719a.m7009c("Collection contains no element matching the predicate.");
        throw new C8531h();
    }

    /* JADX INFO: renamed from: d */
    public static final int m30315d(C23968O5 c23968o5, int i10, int i11, AbstractC20556y0 abstractC20556y0) {
        if (!c23968o5.f80228a) {
            return i11;
        }
        return Math.round((1 + 0.0f) * ((i10 - abstractC20556y0.f66671b) / 2.0f));
    }

    /* JADX INFO: renamed from: a */
    public final int m30316a(InterfaceC20549v interfaceC20549v, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j10, boolean z10, float f10) {
        C5559T0 c5559t0 = this.f80231d;
        int iMo6324x0 = interfaceC20549v.mo6324x0(c5559t0.f18914e + c5559t0.f18912c);
        int[] iArr = {i16, i14, i15, z10 ? 0 : C4303q.m6515n(f10, i11, 0)};
        for (int i18 = 0; i18 < 4; i18++) {
            i10 = Math.max(i10, iArr[i18]);
        }
        int iMax = iMo6324x0 + ((i11 <= 0 || z10) ? 0 : Math.max(interfaceC20549v.mo6324x0(this.f80232e * 2), C4303q.m6515n(C25223B.f86042a.mo3390a(f10), 0, i11))) + i10;
        if (!z10) {
            i11 = 0;
        }
        return C4288b.m6464f(Math.max(i12, Math.max(i13, iMax)) + i11 + i17, j10);
    }

    /* JADX INFO: renamed from: b */
    public final int m30317b(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10, InterfaceC21237p<? super InterfaceC20547u, ? super Integer, Integer> interfaceC21237p) {
        InterfaceC20547u interfaceC20547u;
        int i11;
        int iM16767o;
        int iIntValue;
        InterfaceC20547u interfaceC20547u2;
        int iIntValue2;
        InterfaceC20547u interfaceC20547u3;
        InterfaceC20547u interfaceC20547u4;
        int i12;
        InterfaceC20547u interfaceC20547u5;
        int i13;
        InterfaceC20547u interfaceC20547u6;
        InterfaceC20547u interfaceC20547u7;
        List<? extends InterfaceC20547u> list2 = list;
        int size = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                interfaceC20547u = null;
                break;
            }
            interfaceC20547u = list.get(i14);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u), "Leading")) {
                break;
            }
            i14++;
        }
        InterfaceC20547u interfaceC20547u8 = interfaceC20547u;
        if (interfaceC20547u8 != null) {
            i11 = i10;
            iM16767o = C13019q.m16767o(i11, interfaceC20547u8.mo27069x(Log.LOG_LEVEL_OFF));
            iIntValue = interfaceC21237p.invoke(interfaceC20547u8, Integer.valueOf(i11)).intValue();
        } else {
            i11 = i10;
            iM16767o = i11;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size2) {
                interfaceC20547u2 = null;
                break;
            }
            interfaceC20547u2 = list.get(i15);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u2), "Trailing")) {
                break;
            }
            i15++;
        }
        InterfaceC20547u interfaceC20547u9 = interfaceC20547u2;
        if (interfaceC20547u9 != null) {
            iM16767o = C13019q.m16767o(iM16767o, interfaceC20547u9.mo27069x(Log.LOG_LEVEL_OFF));
            iIntValue2 = interfaceC21237p.invoke(interfaceC20547u9, Integer.valueOf(i11)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size3) {
                interfaceC20547u3 = null;
                break;
            }
            interfaceC20547u3 = list.get(i16);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u3), "Label")) {
                break;
            }
            i16++;
        }
        InterfaceC20547u interfaceC20547u10 = interfaceC20547u3;
        int iIntValue3 = interfaceC20547u10 != null ? interfaceC21237p.invoke(interfaceC20547u10, Integer.valueOf(iM16767o)).intValue() : 0;
        int size4 = list2.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size4) {
                interfaceC20547u4 = null;
                break;
            }
            interfaceC20547u4 = list.get(i17);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u4), "Prefix")) {
                break;
            }
            i17++;
        }
        InterfaceC20547u interfaceC20547u11 = interfaceC20547u4;
        if (interfaceC20547u11 != null) {
            int iIntValue4 = interfaceC21237p.invoke(interfaceC20547u11, Integer.valueOf(iM16767o)).intValue();
            iM16767o = C13019q.m16767o(iM16767o, interfaceC20547u11.mo27069x(Log.LOG_LEVEL_OFF));
            i12 = iIntValue4;
        } else {
            i12 = 0;
        }
        int size5 = list2.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size5) {
                interfaceC20547u5 = null;
                break;
            }
            interfaceC20547u5 = list.get(i18);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u5), "Suffix")) {
                break;
            }
            i18++;
        }
        InterfaceC20547u interfaceC20547u12 = interfaceC20547u5;
        if (interfaceC20547u12 != null) {
            int iIntValue5 = interfaceC21237p.invoke(interfaceC20547u12, Integer.valueOf(iM16767o)).intValue();
            iM16767o = C13019q.m16767o(iM16767o, interfaceC20547u12.mo27069x(Log.LOG_LEVEL_OFF));
            i13 = iIntValue5;
        } else {
            i13 = 0;
        }
        int size6 = list2.size();
        for (int i19 = 0; i19 < size6; i19++) {
            InterfaceC20547u interfaceC20547u13 = list.get(i19);
            if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u13), "TextField")) {
                int iIntValue6 = interfaceC21237p.invoke(interfaceC20547u13, Integer.valueOf(iM16767o)).intValue();
                int size7 = list2.size();
                int i20 = 0;
                while (true) {
                    if (i20 >= size7) {
                        interfaceC20547u6 = null;
                        break;
                    }
                    interfaceC20547u6 = list.get(i20);
                    if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u6), "Hint")) {
                        break;
                    }
                    i20++;
                }
                InterfaceC20547u interfaceC20547u14 = interfaceC20547u6;
                int iIntValue7 = interfaceC20547u14 != null ? interfaceC21237p.invoke(interfaceC20547u14, Integer.valueOf(iM16767o)).intValue() : 0;
                int size8 = list2.size();
                int i21 = 0;
                while (true) {
                    if (i21 >= size8) {
                        interfaceC20547u7 = null;
                        break;
                    }
                    InterfaceC20547u interfaceC20547u15 = list.get(i21);
                    if (C19981l.m26521c(C13019q.m16763k(interfaceC20547u15), "Supporting")) {
                        interfaceC20547u7 = interfaceC20547u15;
                        break;
                    }
                    i21++;
                }
                InterfaceC20547u interfaceC20547u16 = interfaceC20547u7;
                return m30316a(interfaceC20549v, iIntValue6, iIntValue3, iIntValue, iIntValue2, i12, i13, iIntValue7, interfaceC20547u16 != null ? interfaceC21237p.invoke(interfaceC20547u16, Integer.valueOf(i11)).intValue() : 0, C4288b.m6460b(0, 0, 15), false, this.f80230c.invoke());
            }
        }
        C4719a.m7009c("Collection contains no element matching the predicate.");
        throw new C8531h();
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: g */
    public final int mo2982g(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        return m30314c(i10, list, new C23947L5());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v3 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final p757m1.InterfaceC20510b0 mo2983h(final p757m1.InterfaceC20514d0 r40, java.util.List<? extends p757m1.InterfaceC20506Z> r41, long r42) {
        /*
            Method dump skipped, instruction units count: 1025
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p920w0.C23968O5.mo2983h(m1.d0, java.util.List, long):m1.b0");
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: j */
    public final int mo2984j(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        return m30317b(interfaceC20549v, list, i10, new C23961N5());
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: k */
    public final int mo2985k(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        return m30317b(interfaceC20549v, list, i10, new C10206U(1));
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: l */
    public final int mo2986l(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        return m30314c(i10, list, new C19285l(1));
    }
}
