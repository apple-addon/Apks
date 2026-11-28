package p446w0;

import O1.b;
import Q1.a;
import S.T0;
import com.apple.android.music.library3.librarypin.q;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.h;
import p057cb.U;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5472u;
import p252m1.InterfaceC5474v;
import p252m1.y0;
import p308oi.p;
import p466x0.G0;
import p486y0.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O5 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f78449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J5.b f78450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G0.b f78451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T0 f78452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78453e;

    public O5(boolean z10, J5.b bVar, G0.b bVar2, T0 t9, float f10) {
        this.f78449a = z10;
        this.f78450b = bVar;
        this.f78451c = bVar2;
        this.f78452d = t9;
        this.f78453e = f10;
    }

    public static int c(int i10, List list, p pVar) {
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
            if (l.c(q.k((InterfaceC5472u) obj7), "TextField")) {
                int iIntValue = ((Number) pVar.invoke(obj7, Integer.valueOf(i10))).intValue();
                int size2 = list2.size();
                int i12 = 0;
                while (true) {
                    obj = null;
                    if (i12 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i12);
                    if (l.c(q.k((InterfaceC5472u) obj2), "Label")) {
                        break;
                    }
                    i12++;
                }
                InterfaceC5472u interfaceC5472u = (InterfaceC5472u) obj2;
                int iIntValue2 = interfaceC5472u != null ? ((Number) pVar.invoke(interfaceC5472u, Integer.valueOf(i10))).intValue() : 0;
                int size3 = list2.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i13);
                    if (l.c(q.k((InterfaceC5472u) obj3), "Trailing")) {
                        break;
                    }
                    i13++;
                }
                InterfaceC5472u interfaceC5472u2 = (InterfaceC5472u) obj3;
                int iIntValue3 = interfaceC5472u2 != null ? ((Number) pVar.invoke(interfaceC5472u2, Integer.valueOf(i10))).intValue() : 0;
                int size4 = list2.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i14);
                    if (l.c(q.k((InterfaceC5472u) obj4), "Prefix")) {
                        break;
                    }
                    i14++;
                }
                InterfaceC5472u interfaceC5472u3 = (InterfaceC5472u) obj4;
                int iIntValue4 = interfaceC5472u3 != null ? ((Number) pVar.invoke(interfaceC5472u3, Integer.valueOf(i10))).intValue() : 0;
                int size5 = list2.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i15);
                    if (l.c(q.k((InterfaceC5472u) obj5), "Suffix")) {
                        break;
                    }
                    i15++;
                }
                InterfaceC5472u interfaceC5472u4 = (InterfaceC5472u) obj5;
                int iIntValue5 = interfaceC5472u4 != null ? ((Number) pVar.invoke(interfaceC5472u4, Integer.valueOf(i10))).intValue() : 0;
                int size6 = list2.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i16);
                    if (l.c(q.k((InterfaceC5472u) obj6), "Leading")) {
                        break;
                    }
                    i16++;
                }
                InterfaceC5472u interfaceC5472u5 = (InterfaceC5472u) obj6;
                int iIntValue6 = interfaceC5472u5 != null ? ((Number) pVar.invoke(interfaceC5472u5, Integer.valueOf(i10))).intValue() : 0;
                int size7 = list2.size();
                for (int i17 = 0; i17 < size7; i17++) {
                    Object obj8 = list.get(i17);
                    if (l.c(q.k((InterfaceC5472u) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                InterfaceC5472u interfaceC5472u6 = (InterfaceC5472u) obj;
                int i18 = iIntValue4 + iIntValue5;
                return b.g(Math.max(iIntValue + i18, Math.max((interfaceC5472u6 != null ? ((Number) pVar.invoke(interfaceC5472u6, Integer.valueOf(i10))).intValue() : 0) + i18, iIntValue2)) + iIntValue6 + iIntValue3, b.b(0, 0, 15));
            }
        }
        a.c("Collection contains no element matching the predicate.");
        throw new h();
    }

    public static final int d(O5 o10, int i10, int i11, y0 y0Var) {
        if (!o10.f78449a) {
            return i11;
        }
        return Math.round((1 + 0.0f) * ((i10 - y0Var.f65020b) / 2.0f));
    }

    public final int a(InterfaceC5474v interfaceC5474v, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j10, boolean z10, float f10) {
        T0 t9 = this.f78452d;
        int iX0 = interfaceC5474v.x0(t9.f18673e + t9.f18671c);
        int[] iArr = {i16, i14, i15, z10 ? 0 : O1.q.n(f10, i11, 0)};
        for (int i18 = 0; i18 < 4; i18++) {
            i10 = Math.max(i10, iArr[i18]);
        }
        int iMax = iX0 + ((i11 <= 0 || z10) ? 0 : Math.max(interfaceC5474v.x0(this.f78453e * 2), O1.q.n(B.f84180a.a(f10), 0, i11))) + i10;
        if (!z10) {
            i11 = 0;
        }
        return b.f(Math.max(i12, Math.max(i13, iMax)) + i11 + i17, j10);
    }

    public final int b(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10, p<? super InterfaceC5472u, ? super Integer, Integer> pVar) {
        InterfaceC5472u interfaceC5472u;
        int i11;
        int iO;
        int iIntValue;
        InterfaceC5472u interfaceC5472u2;
        int iIntValue2;
        InterfaceC5472u interfaceC5472u3;
        InterfaceC5472u interfaceC5472u4;
        int i12;
        InterfaceC5472u interfaceC5472u5;
        int i13;
        InterfaceC5472u interfaceC5472u6;
        InterfaceC5472u interfaceC5472u7;
        List<? extends InterfaceC5472u> list2 = list;
        int size = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                interfaceC5472u = null;
                break;
            }
            interfaceC5472u = list.get(i14);
            if (l.c(q.k(interfaceC5472u), "Leading")) {
                break;
            }
            i14++;
        }
        InterfaceC5472u interfaceC5472u8 = interfaceC5472u;
        if (interfaceC5472u8 != null) {
            i11 = i10;
            iO = q.o(i11, interfaceC5472u8.x(Log.LOG_LEVEL_OFF));
            iIntValue = pVar.invoke(interfaceC5472u8, Integer.valueOf(i11)).intValue();
        } else {
            i11 = i10;
            iO = i11;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size2) {
                interfaceC5472u2 = null;
                break;
            }
            interfaceC5472u2 = list.get(i15);
            if (l.c(q.k(interfaceC5472u2), "Trailing")) {
                break;
            }
            i15++;
        }
        InterfaceC5472u interfaceC5472u9 = interfaceC5472u2;
        if (interfaceC5472u9 != null) {
            iO = q.o(iO, interfaceC5472u9.x(Log.LOG_LEVEL_OFF));
            iIntValue2 = pVar.invoke(interfaceC5472u9, Integer.valueOf(i11)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size3) {
                interfaceC5472u3 = null;
                break;
            }
            interfaceC5472u3 = list.get(i16);
            if (l.c(q.k(interfaceC5472u3), "Label")) {
                break;
            }
            i16++;
        }
        InterfaceC5472u interfaceC5472u10 = interfaceC5472u3;
        int iIntValue3 = interfaceC5472u10 != null ? pVar.invoke(interfaceC5472u10, Integer.valueOf(iO)).intValue() : 0;
        int size4 = list2.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size4) {
                interfaceC5472u4 = null;
                break;
            }
            interfaceC5472u4 = list.get(i17);
            if (l.c(q.k(interfaceC5472u4), "Prefix")) {
                break;
            }
            i17++;
        }
        InterfaceC5472u interfaceC5472u11 = interfaceC5472u4;
        if (interfaceC5472u11 != null) {
            int iIntValue4 = pVar.invoke(interfaceC5472u11, Integer.valueOf(iO)).intValue();
            iO = q.o(iO, interfaceC5472u11.x(Log.LOG_LEVEL_OFF));
            i12 = iIntValue4;
        } else {
            i12 = 0;
        }
        int size5 = list2.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size5) {
                interfaceC5472u5 = null;
                break;
            }
            interfaceC5472u5 = list.get(i18);
            if (l.c(q.k(interfaceC5472u5), "Suffix")) {
                break;
            }
            i18++;
        }
        InterfaceC5472u interfaceC5472u12 = interfaceC5472u5;
        if (interfaceC5472u12 != null) {
            int iIntValue5 = pVar.invoke(interfaceC5472u12, Integer.valueOf(iO)).intValue();
            iO = q.o(iO, interfaceC5472u12.x(Log.LOG_LEVEL_OFF));
            i13 = iIntValue5;
        } else {
            i13 = 0;
        }
        int size6 = list2.size();
        for (int i19 = 0; i19 < size6; i19++) {
            InterfaceC5472u interfaceC5472u13 = list.get(i19);
            if (l.c(q.k(interfaceC5472u13), "TextField")) {
                int iIntValue6 = pVar.invoke(interfaceC5472u13, Integer.valueOf(iO)).intValue();
                int size7 = list2.size();
                int i20 = 0;
                while (true) {
                    if (i20 >= size7) {
                        interfaceC5472u6 = null;
                        break;
                    }
                    interfaceC5472u6 = list.get(i20);
                    if (l.c(q.k(interfaceC5472u6), "Hint")) {
                        break;
                    }
                    i20++;
                }
                InterfaceC5472u interfaceC5472u14 = interfaceC5472u6;
                int iIntValue7 = interfaceC5472u14 != null ? pVar.invoke(interfaceC5472u14, Integer.valueOf(iO)).intValue() : 0;
                int size8 = list2.size();
                int i21 = 0;
                while (true) {
                    if (i21 >= size8) {
                        interfaceC5472u7 = null;
                        break;
                    }
                    InterfaceC5472u interfaceC5472u15 = list.get(i21);
                    if (l.c(q.k(interfaceC5472u15), "Supporting")) {
                        interfaceC5472u7 = interfaceC5472u15;
                        break;
                    }
                    i21++;
                }
                InterfaceC5472u interfaceC5472u16 = interfaceC5472u7;
                return a(interfaceC5474v, iIntValue6, iIntValue3, iIntValue, iIntValue2, i12, i13, iIntValue7, interfaceC5472u16 != null ? pVar.invoke(interfaceC5472u16, Integer.valueOf(i11)).intValue() : 0, b.b(0, 0, 15), false, this.f78451c.invoke());
            }
        }
        a.c("Collection contains no element matching the predicate.");
        throw new h();
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        return c(i10, list, new L5());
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
    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(final p252m1.InterfaceC5440d0 r40, java.util.List<? extends p252m1.Z> r41, long r42) {
        /*
            Method dump skipped, instruction units count: 1025
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p446w0.O5.h(m1.d0, java.util.List, long):m1.b0");
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        return b(interfaceC5474v, list, i10, new N5());
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        return b(interfaceC5474v, list, i10, new U(1));
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        return c(i10, list, new p195j3.l(1));
    }
}
