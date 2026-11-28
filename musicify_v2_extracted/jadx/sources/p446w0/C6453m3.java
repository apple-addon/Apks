package p446w0;

import K.o1;
import O1.b;
import O1.n;
import O1.q;
import S.T0;
import U0.f;
import com.apple.android.music.ui.modal.C4092d;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.Unit;
import p020ai.h;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5472u;
import p252m1.InterfaceC5474v;
import p252m1.y0;
import p308oi.l;
import p308oi.p;
import p347qi.a;
import p466x0.G0;

/* JADX INFO: renamed from: w0.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6453m3 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<f, Unit> f79395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f79396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J5.b f79397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G0.b f79398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T0 f79399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f79400f;

    public C6453m3() {
        throw null;
    }

    public C6453m3(l lVar, boolean z10, J5.b bVar, G0.b bVar2, T0 t9, float f10) {
        this.f79395a = lVar;
        this.f79396b = z10;
        this.f79397c = bVar;
        this.f79398d = bVar2;
        this.f79399e = t9;
        this.f79400f = f10;
    }

    public static final int e(int i10, C6453m3 c6453m3, int i11, int i12, y0 y0Var, y0 y0Var2) {
        if (c6453m3.f79396b) {
            i12 = Math.round((1 + 0.0f) * ((i11 - y0Var2.f65020b) / 2.0f));
        }
        int i13 = i10 + i12;
        J5.b bVar = c6453m3.f79397c;
        return Math.max(i13, (y0Var != null ? y0Var.f65020b : 0) / 2);
    }

    public final int a(InterfaceC5474v interfaceC5474v, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j10, boolean z10, float f10) {
        int[] iArr = {i16, i12, i13, z10 ? 0 : q.n(f10, i15, 0)};
        for (int i18 = 0; i18 < 4; i18++) {
            i14 = Math.max(i14, iArr[i18]);
        }
        T0 t9 = this.f79399e;
        float fA1 = interfaceC5474v.A1(t9.f18671c);
        if (!z10) {
            fA1 = q.m(fA1, Math.max(fA1, i15 / 2.0f), f10);
        }
        float fA2 = fA1 + i14 + interfaceC5474v.A1(t9.f18673e);
        if (!z10) {
            i15 = 0;
        }
        return b.f(Math.max(i10, Math.max(i11, a.b(fA2))) + i15 + i17, j10);
    }

    public final int b(InterfaceC5474v interfaceC5474v, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, float f10) {
        int i17 = i12 + i13;
        int iMax = Math.max(i14 + i17, Math.max(i16 + i17, q.n(f10, i15, 0))) + i10 + i11;
        n nVar = n.Ltr;
        T0 t9 = this.f79399e;
        return b.g(Math.max(iMax, a.b((i15 + interfaceC5474v.A1(t9.b(nVar) + t9.c(nVar))) * f10)), j10);
    }

    public final int c(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10, p<? super InterfaceC5472u, ? super Integer, Integer> pVar) {
        InterfaceC5472u interfaceC5472u;
        int iO;
        int iIntValue;
        InterfaceC5472u interfaceC5472u2;
        int iIntValue2;
        InterfaceC5472u interfaceC5472u3;
        InterfaceC5472u interfaceC5472u4;
        int iIntValue3;
        InterfaceC5472u interfaceC5472u5;
        int iIntValue4;
        int i11;
        InterfaceC5472u interfaceC5472u6;
        InterfaceC5472u interfaceC5472u7;
        C6453m3 c6453m3 = this;
        float fInvoke = c6453m3.f79398d.invoke();
        List<? extends InterfaceC5472u> list2 = list;
        int size = list2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                interfaceC5472u = null;
                break;
            }
            interfaceC5472u = list.get(i12);
            if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u), "Leading")) {
                break;
            }
            i12++;
        }
        InterfaceC5472u interfaceC5472u8 = interfaceC5472u;
        if (interfaceC5472u8 != null) {
            iO = com.apple.android.music.library3.librarypin.q.o(i10, interfaceC5472u8.x(Log.LOG_LEVEL_OFF));
            iIntValue = pVar.invoke(interfaceC5472u8, Integer.valueOf(i10)).intValue();
        } else {
            iO = i10;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size2) {
                interfaceC5472u2 = null;
                break;
            }
            interfaceC5472u2 = list.get(i13);
            if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u2), "Trailing")) {
                break;
            }
            i13++;
        }
        InterfaceC5472u interfaceC5472u9 = interfaceC5472u2;
        if (interfaceC5472u9 != null) {
            iO = com.apple.android.music.library3.librarypin.q.o(iO, interfaceC5472u9.x(Log.LOG_LEVEL_OFF));
            iIntValue2 = pVar.invoke(interfaceC5472u9, Integer.valueOf(i10)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size3) {
                interfaceC5472u3 = null;
                break;
            }
            interfaceC5472u3 = list.get(i14);
            if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u3), "Label")) {
                break;
            }
            i14++;
        }
        InterfaceC5472u interfaceC5472u10 = interfaceC5472u3;
        int iIntValue5 = interfaceC5472u10 != null ? pVar.invoke(interfaceC5472u10, Integer.valueOf(q.n(fInvoke, iO, i10))).intValue() : 0;
        int size4 = list2.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size4) {
                interfaceC5472u4 = null;
                break;
            }
            interfaceC5472u4 = list.get(i15);
            if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u4), "Prefix")) {
                break;
            }
            i15++;
        }
        InterfaceC5472u interfaceC5472u11 = interfaceC5472u4;
        if (interfaceC5472u11 != null) {
            iIntValue3 = pVar.invoke(interfaceC5472u11, Integer.valueOf(iO)).intValue();
            iO = com.apple.android.music.library3.librarypin.q.o(iO, interfaceC5472u11.x(Log.LOG_LEVEL_OFF));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size5) {
                interfaceC5472u5 = null;
                break;
            }
            interfaceC5472u5 = list.get(i16);
            if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u5), "Suffix")) {
                break;
            }
            i16++;
        }
        InterfaceC5472u interfaceC5472u12 = interfaceC5472u5;
        if (interfaceC5472u12 != null) {
            iIntValue4 = pVar.invoke(interfaceC5472u12, Integer.valueOf(iO)).intValue();
            iO = com.apple.android.music.library3.librarypin.q.o(iO, interfaceC5472u12.x(Log.LOG_LEVEL_OFF));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list2.size();
        int i17 = 0;
        while (i17 < size6) {
            InterfaceC5472u interfaceC5472u13 = list.get(i17);
            if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u13), "TextField")) {
                int iIntValue6 = pVar.invoke(interfaceC5472u13, Integer.valueOf(iO)).intValue();
                int size7 = list2.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size7) {
                        i11 = iIntValue6;
                        interfaceC5472u6 = null;
                        break;
                    }
                    interfaceC5472u6 = list.get(i18);
                    i11 = iIntValue6;
                    if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u6), "Hint")) {
                        break;
                    }
                    i18++;
                    iIntValue6 = i11;
                }
                InterfaceC5472u interfaceC5472u14 = interfaceC5472u6;
                int iIntValue7 = interfaceC5472u14 != null ? pVar.invoke(interfaceC5472u14, Integer.valueOf(iO)).intValue() : 0;
                int size8 = list2.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size8) {
                        interfaceC5472u7 = null;
                        break;
                    }
                    interfaceC5472u7 = list.get(i19);
                    if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u7), "Supporting")) {
                        break;
                    }
                    i19++;
                }
                InterfaceC5472u interfaceC5472u15 = interfaceC5472u7;
                return c6453m3.a(interfaceC5474v, iIntValue, iIntValue2, iIntValue3, iIntValue4, i11, iIntValue5, iIntValue7, interfaceC5472u15 != null ? pVar.invoke(interfaceC5472u15, Integer.valueOf(i10)).intValue() : 0, b.b(0, 0, 15), false, fInvoke);
            }
            i17++;
            iIntValue3 = iIntValue3;
            c6453m3 = this;
        }
        Q1.a.c("Collection contains no element matching the predicate.");
        throw new h();
    }

    public final int d(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10, p<? super InterfaceC5472u, ? super Integer, Integer> pVar) {
        InterfaceC5472u interfaceC5472u;
        InterfaceC5472u interfaceC5472u2;
        InterfaceC5472u interfaceC5472u3;
        InterfaceC5472u interfaceC5472u4;
        InterfaceC5472u interfaceC5472u5;
        InterfaceC5472u interfaceC5472u6;
        List<? extends InterfaceC5472u> list2 = list;
        int size = list2.size();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC5472u interfaceC5472u7 = list.get(i11);
            if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u7), "TextField")) {
                int iIntValue = pVar.invoke(interfaceC5472u7, Integer.valueOf(i10)).intValue();
                int size2 = list2.size();
                int i12 = 0;
                while (true) {
                    interfaceC5472u = null;
                    if (i12 >= size2) {
                        interfaceC5472u2 = null;
                        break;
                    }
                    interfaceC5472u2 = list.get(i12);
                    if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u2), "Label")) {
                        break;
                    }
                    i12++;
                }
                InterfaceC5472u interfaceC5472u8 = interfaceC5472u2;
                int iIntValue2 = interfaceC5472u8 != null ? pVar.invoke(interfaceC5472u8, Integer.valueOf(i10)).intValue() : 0;
                int size3 = list2.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        interfaceC5472u3 = null;
                        break;
                    }
                    interfaceC5472u3 = list.get(i13);
                    if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u3), "Trailing")) {
                        break;
                    }
                    i13++;
                }
                InterfaceC5472u interfaceC5472u9 = interfaceC5472u3;
                int iIntValue3 = interfaceC5472u9 != null ? pVar.invoke(interfaceC5472u9, Integer.valueOf(i10)).intValue() : 0;
                int size4 = list2.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size4) {
                        interfaceC5472u4 = null;
                        break;
                    }
                    interfaceC5472u4 = list.get(i14);
                    if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u4), "Leading")) {
                        break;
                    }
                    i14++;
                }
                InterfaceC5472u interfaceC5472u10 = interfaceC5472u4;
                int iIntValue4 = interfaceC5472u10 != null ? pVar.invoke(interfaceC5472u10, Integer.valueOf(i10)).intValue() : 0;
                int size5 = list2.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size5) {
                        interfaceC5472u5 = null;
                        break;
                    }
                    interfaceC5472u5 = list.get(i15);
                    if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u5), "Prefix")) {
                        break;
                    }
                    i15++;
                }
                InterfaceC5472u interfaceC5472u11 = interfaceC5472u5;
                int iIntValue5 = interfaceC5472u11 != null ? pVar.invoke(interfaceC5472u11, Integer.valueOf(i10)).intValue() : 0;
                int size6 = list2.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size6) {
                        interfaceC5472u6 = null;
                        break;
                    }
                    interfaceC5472u6 = list.get(i16);
                    if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u6), "Suffix")) {
                        break;
                    }
                    i16++;
                }
                InterfaceC5472u interfaceC5472u12 = interfaceC5472u6;
                int iIntValue6 = interfaceC5472u12 != null ? pVar.invoke(interfaceC5472u12, Integer.valueOf(i10)).intValue() : 0;
                int size7 = list2.size();
                for (int i17 = 0; i17 < size7; i17++) {
                    InterfaceC5472u interfaceC5472u13 = list.get(i17);
                    if (kotlin.jvm.internal.l.c(com.apple.android.music.library3.librarypin.q.k(interfaceC5472u13), "Hint")) {
                        interfaceC5472u = interfaceC5472u13;
                        break;
                    }
                }
                InterfaceC5472u interfaceC5472u14 = interfaceC5472u;
                return b(interfaceC5474v, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, interfaceC5472u14 != null ? pVar.invoke(interfaceC5472u14, Integer.valueOf(i10)).intValue() : 0, b.b(0, 0, 15), this.f79398d.invoke());
            }
        }
        Q1.a.c("Collection contains no element matching the predicate.");
        throw new h();
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        return d(interfaceC5474v, list, i10, new C6446l3());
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
    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r52, java.util.List<? extends p252m1.Z> r53, long r54) {
        /*
            Method dump skipped, instruction units count: 1176
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p446w0.C6453m3.h(m1.d0, java.util.List, long):m1.b0");
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        return c(interfaceC5474v, list, i10, new o1(2));
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        return c(interfaceC5474v, list, i10, new L0.h(1));
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        return d(interfaceC5474v, list, i10, new C4092d(2));
    }
}
