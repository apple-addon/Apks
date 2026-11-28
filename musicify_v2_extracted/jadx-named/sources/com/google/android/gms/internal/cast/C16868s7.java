package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import p195J3.C2525t;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.s7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16868s7 {

    /* JADX INFO: renamed from: a */
    public static final C16501B1 f54728a;

    static {
        int i10 = C16813m6.f54648a;
        f54728a = new C16501B1();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m20660a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public static void m20661b(Object obj, Object obj2) {
        AbstractC16578K6 abstractC16578K6 = (AbstractC16578K6) obj;
        C16725d c16725d = abstractC16578K6.zzc;
        C16725d c16725d2 = ((AbstractC16578K6) obj2).zzc;
        C16725d c16725d3 = C16725d.f54534e;
        if (!c16725d3.equals(c16725d2)) {
            if (c16725d3.equals(c16725d)) {
                c16725d.getClass();
                c16725d2.getClass();
                int[] iArrCopyOf = Arrays.copyOf(c16725d.f54535a, 0);
                System.arraycopy(c16725d2.f54535a, 0, iArrCopyOf, 0, 0);
                Object[] objArrCopyOf = Arrays.copyOf(c16725d.f54536b, 0);
                System.arraycopy(c16725d2.f54536b, 0, objArrCopyOf, 0, 0);
                c16725d = new C16725d(iArrCopyOf, objArrCopyOf, true);
            } else {
                c16725d.getClass();
                if (!c16725d2.equals(c16725d3)) {
                    if (!c16725d.f54538d) {
                        throw new UnsupportedOperationException();
                    }
                    int[] iArr = c16725d.f54535a;
                    int length = iArr.length;
                    System.arraycopy(c16725d2.f54535a, 0, iArr, 0, 0);
                    System.arraycopy(c16725d2.f54536b, 0, c16725d.f54536b, 0, 0);
                }
            }
        }
        abstractC16578K6.zzc = c16725d;
    }

    /* JADX INFO: renamed from: c */
    public static void m20662c(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16912x6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c16876t6.m20694j(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            c16876t6.m20700p(i12);
            while (i11 < list.size()) {
                c16876t6.m20703s(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        C16912x6 c16912x6 = (C16912x6) list;
        if (!z10) {
            while (i11 < c16912x6.f54808c) {
                c16912x6.m20720e(i11);
                c16876t6.m20694j(i10, Double.doubleToRawLongBits(c16912x6.f54807b[i11]));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c16912x6.f54808c; i15++) {
            c16912x6.m20720e(i15);
            double d10 = c16912x6.f54807b[i15];
            i14 += 8;
        }
        c16876t6.m20700p(i14);
        while (i11 < c16912x6.f54808c) {
            c16912x6.m20720e(i11);
            c16876t6.m20703s(Double.doubleToRawLongBits(c16912x6.f54807b[i11]));
            i11++;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m20663d(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16530E6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c16876t6.m20692h(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            c16876t6.m20700p(i12);
            while (i11 < list.size()) {
                c16876t6.m20701q(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        C16530E6 c16530e6 = (C16530E6) list;
        if (!z10) {
            while (i11 < c16530e6.f54331c) {
                c16530e6.m20383e(i11);
                c16876t6.m20692h(i10, Float.floatToRawIntBits(c16530e6.f54330b[i11]));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c16530e6.f54331c; i15++) {
            c16530e6.m20383e(i15);
            float f10 = c16530e6.f54330b[i15];
            i14 += 4;
        }
        c16876t6.m20700p(i14);
        while (i11 < c16530e6.f54331c) {
            c16530e6.m20383e(i11);
            c16876t6.m20701q(Float.floatToRawIntBits(c16530e6.f54330b[i11]));
            i11++;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m20664e(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16697Z6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c16876t6.m20693i(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int iM20713c = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM20713c += AbstractC16894v6.m20713c(((Long) list.get(i12)).longValue());
            }
            c16876t6.m20700p(iM20713c);
            while (i11 < list.size()) {
                c16876t6.m20702r(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C16697Z6 c16697z6 = (C16697Z6) list;
        if (!z10) {
            while (i11 < c16697z6.f54490c) {
                c16876t6.m20693i(i10, c16697z6.m20482e(i11));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int iM20713c2 = 0;
        for (int i13 = 0; i13 < c16697z6.f54490c; i13++) {
            iM20713c2 += AbstractC16894v6.m20713c(c16697z6.m20482e(i13));
        }
        c16876t6.m20700p(iM20713c2);
        while (i11 < c16697z6.f54490c) {
            c16876t6.m20702r(c16697z6.m20482e(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m20665f(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16697Z6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c16876t6.m20693i(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int iM20713c = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM20713c += AbstractC16894v6.m20713c(((Long) list.get(i12)).longValue());
            }
            c16876t6.m20700p(iM20713c);
            while (i11 < list.size()) {
                c16876t6.m20702r(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C16697Z6 c16697z6 = (C16697Z6) list;
        if (!z10) {
            while (i11 < c16697z6.f54490c) {
                c16876t6.m20693i(i10, c16697z6.m20482e(i11));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int iM20713c2 = 0;
        for (int i13 = 0; i13 < c16697z6.f54490c; i13++) {
            iM20713c2 += AbstractC16894v6.m20713c(c16697z6.m20482e(i13));
        }
        c16876t6.m20700p(iM20713c2);
        while (i11 < c16697z6.f54490c) {
            c16876t6.m20702r(c16697z6.m20482e(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m20666g(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16697Z6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    c16876t6.m20693i(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int iM20713c = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iM20713c += AbstractC16894v6.m20713c((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            c16876t6.m20700p(iM20713c);
            while (i11 < list.size()) {
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                c16876t6.m20702r((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        C16697Z6 c16697z6 = (C16697Z6) list;
        if (!z10) {
            while (i11 < c16697z6.f54490c) {
                long jM20482e = c16697z6.m20482e(i11);
                c16876t6.m20693i(i10, (jM20482e >> 63) ^ (jM20482e + jM20482e));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int iM20713c2 = 0;
        for (int i13 = 0; i13 < c16697z6.f54490c; i13++) {
            long jM20482e2 = c16697z6.m20482e(i13);
            iM20713c2 += AbstractC16894v6.m20713c((jM20482e2 >> 63) ^ (jM20482e2 + jM20482e2));
        }
        c16876t6.m20700p(iM20713c2);
        while (i11 < c16697z6.f54490c) {
            long jM20482e3 = c16697z6.m20482e(i11);
            c16876t6.m20702r((jM20482e3 >> 63) ^ (jM20482e3 + jM20482e3));
            i11++;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m20667h(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16697Z6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c16876t6.m20694j(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            c16876t6.m20700p(i12);
            while (i11 < list.size()) {
                c16876t6.m20703s(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C16697Z6 c16697z6 = (C16697Z6) list;
        if (!z10) {
            while (i11 < c16697z6.f54490c) {
                c16876t6.m20694j(i10, c16697z6.m20482e(i11));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c16697z6.f54490c; i15++) {
            c16697z6.m20482e(i15);
            i14 += 8;
        }
        c16876t6.m20700p(i14);
        while (i11 < c16697z6.f54490c) {
            c16876t6.m20703s(c16697z6.m20482e(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m20668i(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16697Z6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c16876t6.m20694j(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            c16876t6.m20700p(i12);
            while (i11 < list.size()) {
                c16876t6.m20703s(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C16697Z6 c16697z6 = (C16697Z6) list;
        if (!z10) {
            while (i11 < c16697z6.f54490c) {
                c16876t6.m20694j(i10, c16697z6.m20482e(i11));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c16697z6.f54490c; i15++) {
            c16697z6.m20482e(i15);
            i14 += 8;
        }
        c16876t6.m20700p(i14);
        while (i11 < c16697z6.f54490c) {
            c16876t6.m20703s(c16697z6.m20482e(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m20669j(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16586L6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c16876t6.m20690f(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int iM20713c = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM20713c += AbstractC16894v6.m20713c(((Integer) list.get(i12)).intValue());
            }
            c16876t6.m20700p(iM20713c);
            while (i11 < list.size()) {
                c16876t6.m20699o(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C16586L6 c16586l6 = (C16586L6) list;
        if (!z10) {
            while (i11 < c16586l6.f54386c) {
                c16876t6.m20690f(i10, c16586l6.m20434f(i11));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int iM20713c2 = 0;
        for (int i13 = 0; i13 < c16586l6.f54386c; i13++) {
            iM20713c2 += AbstractC16894v6.m20713c(c16586l6.m20434f(i13));
        }
        c16876t6.m20700p(iM20713c2);
        while (i11 < c16586l6.f54386c) {
            c16876t6.m20699o(c16586l6.m20434f(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m20670k(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16586L6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c16876t6.m20691g(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int iM20712b = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM20712b += AbstractC16894v6.m20712b(((Integer) list.get(i12)).intValue());
            }
            c16876t6.m20700p(iM20712b);
            while (i11 < list.size()) {
                c16876t6.m20700p(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C16586L6 c16586l6 = (C16586L6) list;
        if (!z10) {
            while (i11 < c16586l6.f54386c) {
                c16876t6.m20691g(i10, c16586l6.m20434f(i11));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int iM20712b2 = 0;
        for (int i13 = 0; i13 < c16586l6.f54386c; i13++) {
            iM20712b2 += AbstractC16894v6.m20712b(c16586l6.m20434f(i13));
        }
        c16876t6.m20700p(iM20712b2);
        while (i11 < c16586l6.f54386c) {
            c16876t6.m20700p(c16586l6.m20434f(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m20671l(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16586L6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    c16876t6.m20691g(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int iM20712b = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iM20712b += AbstractC16894v6.m20712b((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            c16876t6.m20700p(iM20712b);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                c16876t6.m20700p((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        C16586L6 c16586l6 = (C16586L6) list;
        if (!z10) {
            while (i11 < c16586l6.f54386c) {
                int iM20434f = c16586l6.m20434f(i11);
                c16876t6.m20691g(i10, (iM20434f >> 31) ^ (iM20434f + iM20434f));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int iM20712b2 = 0;
        for (int i13 = 0; i13 < c16586l6.f54386c; i13++) {
            int iM20434f2 = c16586l6.m20434f(i13);
            iM20712b2 += AbstractC16894v6.m20712b((iM20434f2 >> 31) ^ (iM20434f2 + iM20434f2));
        }
        c16876t6.m20700p(iM20712b2);
        while (i11 < c16586l6.f54386c) {
            int iM20434f3 = c16586l6.m20434f(i11);
            c16876t6.m20700p((iM20434f3 >> 31) ^ (iM20434f3 + iM20434f3));
            i11++;
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m20672m(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16586L6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c16876t6.m20692h(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            c16876t6.m20700p(i12);
            while (i11 < list.size()) {
                c16876t6.m20701q(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C16586L6 c16586l6 = (C16586L6) list;
        if (!z10) {
            while (i11 < c16586l6.f54386c) {
                c16876t6.m20692h(i10, c16586l6.m20434f(i11));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c16586l6.f54386c; i15++) {
            c16586l6.m20434f(i15);
            i14 += 4;
        }
        c16876t6.m20700p(i14);
        while (i11 < c16586l6.f54386c) {
            c16876t6.m20701q(c16586l6.m20434f(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m20673n(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16586L6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c16876t6.m20692h(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            c16876t6.m20700p(i12);
            while (i11 < list.size()) {
                c16876t6.m20701q(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C16586L6 c16586l6 = (C16586L6) list;
        if (!z10) {
            while (i11 < c16586l6.f54386c) {
                c16876t6.m20692h(i10, c16586l6.m20434f(i11));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c16586l6.f54386c; i15++) {
            c16586l6.m20434f(i15);
            i14 += 4;
        }
        c16876t6.m20700p(i14);
        while (i11 < c16586l6.f54386c) {
            c16876t6.m20701q(c16586l6.m20434f(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m20674o(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16586L6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c16876t6.m20690f(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int iM20713c = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM20713c += AbstractC16894v6.m20713c(((Integer) list.get(i12)).intValue());
            }
            c16876t6.m20700p(iM20713c);
            while (i11 < list.size()) {
                c16876t6.m20699o(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C16586L6 c16586l6 = (C16586L6) list;
        if (!z10) {
            while (i11 < c16586l6.f54386c) {
                c16876t6.m20690f(i10, c16586l6.m20434f(i11));
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int iM20713c2 = 0;
        for (int i13 = 0; i13 < c16586l6.f54386c; i13++) {
            iM20713c2 += AbstractC16894v6.m20713c(c16586l6.m20434f(i13));
        }
        c16876t6.m20700p(iM20713c2);
        while (i11 < c16586l6.f54386c) {
            c16876t6.m20699o(c16586l6.m20434f(i11));
            i11++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: p */
    public static void m20675p(int i10, List list, C16903w6 c16903w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C16822n6;
        C16876t6 c16876t6 = c16903w6.f54798a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c16876t6.m20695k(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            c16876t6.m20689e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            c16876t6.m20700p(i12);
            while (i11 < list.size()) {
                c16876t6.m20698n(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C16822n6 c16822n6 = (C16822n6) list;
        if (!z10) {
            while (i11 < c16822n6.f54657c) {
                c16822n6.m20627e(i11);
                c16876t6.m20695k(i10, c16822n6.f54656b[i11]);
                i11++;
            }
            return;
        }
        c16876t6.m20689e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c16822n6.f54657c; i15++) {
            c16822n6.m20627e(i15);
            boolean z12 = c16822n6.f54656b[i15];
            i14++;
        }
        c16876t6.m20700p(i14);
        while (i11 < c16822n6.f54657c) {
            c16822n6.m20627e(i11);
            c16876t6.m20698n(c16822n6.f54656b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static int m20676q(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C16697Z6)) {
            int iM20713c = 0;
            while (i10 < size) {
                iM20713c += AbstractC16894v6.m20713c(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iM20713c;
        }
        C16697Z6 c16697z6 = (C16697Z6) list;
        int iM20713c2 = 0;
        while (i10 < size) {
            iM20713c2 += AbstractC16894v6.m20713c(c16697z6.m20482e(i10));
            i10++;
        }
        return iM20713c2;
    }

    /* JADX INFO: renamed from: r */
    public static int m20677r(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C16697Z6)) {
            int iM20713c = 0;
            while (i10 < size) {
                iM20713c += AbstractC16894v6.m20713c(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iM20713c;
        }
        C16697Z6 c16697z6 = (C16697Z6) list;
        int iM20713c2 = 0;
        while (i10 < size) {
            iM20713c2 += AbstractC16894v6.m20713c(c16697z6.m20482e(i10));
            i10++;
        }
        return iM20713c2;
    }

    /* JADX INFO: renamed from: s */
    public static int m20678s(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C16697Z6)) {
            int iM20713c = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iM20713c += AbstractC16894v6.m20713c((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return iM20713c;
        }
        C16697Z6 c16697z6 = (C16697Z6) list;
        int iM20713c2 = 0;
        while (i10 < size) {
            long jM20482e = c16697z6.m20482e(i10);
            iM20713c2 += AbstractC16894v6.m20713c((jM20482e >> 63) ^ (jM20482e + jM20482e));
            i10++;
        }
        return iM20713c2;
    }

    /* JADX INFO: renamed from: t */
    public static int m20679t(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C16586L6)) {
            int iM20713c = 0;
            while (i10 < size) {
                iM20713c += AbstractC16894v6.m20713c(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM20713c;
        }
        C16586L6 c16586l6 = (C16586L6) list;
        int iM20713c2 = 0;
        while (i10 < size) {
            iM20713c2 += AbstractC16894v6.m20713c(c16586l6.m20434f(i10));
            i10++;
        }
        return iM20713c2;
    }

    /* JADX INFO: renamed from: u */
    public static int m20680u(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C16586L6)) {
            int iM20713c = 0;
            while (i10 < size) {
                iM20713c += AbstractC16894v6.m20713c(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM20713c;
        }
        C16586L6 c16586l6 = (C16586L6) list;
        int iM20713c2 = 0;
        while (i10 < size) {
            iM20713c2 += AbstractC16894v6.m20713c(c16586l6.m20434f(i10));
            i10++;
        }
        return iM20713c2;
    }

    /* JADX INFO: renamed from: v */
    public static int m20681v(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C16586L6)) {
            int iM20712b = 0;
            while (i10 < size) {
                iM20712b += AbstractC16894v6.m20712b(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM20712b;
        }
        C16586L6 c16586l6 = (C16586L6) list;
        int iM20712b2 = 0;
        while (i10 < size) {
            iM20712b2 += AbstractC16894v6.m20712b(c16586l6.m20434f(i10));
            i10++;
        }
        return iM20712b2;
    }

    /* JADX INFO: renamed from: w */
    public static int m20682w(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C16586L6)) {
            int iM20712b = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iM20712b += AbstractC16894v6.m20712b((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iM20712b;
        }
        C16586L6 c16586l6 = (C16586L6) list;
        int iM20712b2 = 0;
        while (i10 < size) {
            int iM20434f = c16586l6.m20434f(i10);
            iM20712b2 += AbstractC16894v6.m20712b((iM20434f >> 31) ^ (iM20434f + iM20434f));
            i10++;
        }
        return iM20712b2;
    }

    /* JADX INFO: renamed from: x */
    public static int m20683x(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC16894v6.m20712b(i10 << 3) + 4) * size;
    }

    /* JADX INFO: renamed from: y */
    public static int m20684y(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC16894v6.m20712b(i10 << 3) + 8) * size;
    }

    /* JADX INFO: renamed from: z */
    public static int m20685z(int i10, Object obj, InterfaceC16859r7 interfaceC16859r7) {
        int i11 = i10 << 3;
        if (obj instanceof C16673W6) {
            int iM20712b = AbstractC16894v6.m20712b(i11);
            int iM20467a = ((C16673W6) obj).m20467a();
            return C2525t.m4032c(iM20467a, iM20467a, iM20712b);
        }
        int iM20712b2 = AbstractC16894v6.m20712b(i11);
        int iMo20419d = ((AbstractC16786j6) obj).mo20419d(interfaceC16859r7);
        return C2525t.m4032c(iMo20419d, iMo20419d, iM20712b2);
    }
}
