package com.google.android.gms.internal.cast;

import J3.C1362t;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B1 f53288a;

    static {
        int i10 = C4455m6.f53209a;
        f53288a = new B1();
    }

    public static boolean a(Object obj, Object obj2) {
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
    public static void b(Object obj, Object obj2) {
        K6 k10 = (K6) obj;
        C4376d c4376d = k10.zzc;
        C4376d c4376d2 = ((K6) obj2).zzc;
        C4376d c4376d3 = C4376d.f53095e;
        if (!c4376d3.equals(c4376d2)) {
            if (c4376d3.equals(c4376d)) {
                c4376d.getClass();
                c4376d2.getClass();
                int[] iArrCopyOf = Arrays.copyOf(c4376d.f53096a, 0);
                System.arraycopy(c4376d2.f53096a, 0, iArrCopyOf, 0, 0);
                Object[] objArrCopyOf = Arrays.copyOf(c4376d.f53097b, 0);
                System.arraycopy(c4376d2.f53097b, 0, objArrCopyOf, 0, 0);
                c4376d = new C4376d(iArrCopyOf, objArrCopyOf, true);
            } else {
                c4376d.getClass();
                if (!c4376d2.equals(c4376d3)) {
                    if (!c4376d.f53099d) {
                        throw new UnsupportedOperationException();
                    }
                    int[] iArr = c4376d.f53096a;
                    int length = iArr.length;
                    System.arraycopy(c4376d2.f53096a, 0, iArr, 0, 0);
                    System.arraycopy(c4376d2.f53097b, 0, c4376d.f53097b, 0, 0);
                }
            }
        }
        k10.zzc = c4376d;
    }

    public static void c(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C4542x6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c4510t6.j(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            c4510t6.p(i12);
            while (i11 < list.size()) {
                c4510t6.s(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        C4542x6 c4542x6 = (C4542x6) list;
        if (!z10) {
            while (i11 < c4542x6.f53367c) {
                c4542x6.e(i11);
                c4510t6.j(i10, Double.doubleToRawLongBits(c4542x6.f53366b[i11]));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c4542x6.f53367c; i15++) {
            c4542x6.e(i15);
            double d10 = c4542x6.f53366b[i15];
            i14 += 8;
        }
        c4510t6.p(i14);
        while (i11 < c4542x6.f53367c) {
            c4542x6.e(i11);
            c4510t6.s(Double.doubleToRawLongBits(c4542x6.f53366b[i11]));
            i11++;
        }
    }

    public static void d(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof E6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c4510t6.h(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            c4510t6.p(i12);
            while (i11 < list.size()) {
                c4510t6.q(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        E6 e10 = (E6) list;
        if (!z10) {
            while (i11 < e10.f52895c) {
                e10.e(i11);
                c4510t6.h(i10, Float.floatToRawIntBits(e10.f52894b[i11]));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < e10.f52895c; i15++) {
            e10.e(i15);
            float f10 = e10.f52894b[i15];
            i14 += 4;
        }
        c4510t6.p(i14);
        while (i11 < e10.f52895c) {
            e10.e(i11);
            c4510t6.q(Float.floatToRawIntBits(e10.f52894b[i11]));
            i11++;
        }
    }

    public static void e(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof Z6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c4510t6.i(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int iC = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iC += AbstractC4526v6.c(((Long) list.get(i12)).longValue());
            }
            c4510t6.p(iC);
            while (i11 < list.size()) {
                c4510t6.r(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        Z6 z12 = (Z6) list;
        if (!z10) {
            while (i11 < z12.f53053c) {
                c4510t6.i(i10, z12.e(i11));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int iC2 = 0;
        for (int i13 = 0; i13 < z12.f53053c; i13++) {
            iC2 += AbstractC4526v6.c(z12.e(i13));
        }
        c4510t6.p(iC2);
        while (i11 < z12.f53053c) {
            c4510t6.r(z12.e(i11));
            i11++;
        }
    }

    public static void f(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof Z6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c4510t6.i(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int iC = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iC += AbstractC4526v6.c(((Long) list.get(i12)).longValue());
            }
            c4510t6.p(iC);
            while (i11 < list.size()) {
                c4510t6.r(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        Z6 z12 = (Z6) list;
        if (!z10) {
            while (i11 < z12.f53053c) {
                c4510t6.i(i10, z12.e(i11));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int iC2 = 0;
        for (int i13 = 0; i13 < z12.f53053c; i13++) {
            iC2 += AbstractC4526v6.c(z12.e(i13));
        }
        c4510t6.p(iC2);
        while (i11 < z12.f53053c) {
            c4510t6.r(z12.e(i11));
            i11++;
        }
    }

    public static void g(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof Z6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    c4510t6.i(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int iC = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iC += AbstractC4526v6.c((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            c4510t6.p(iC);
            while (i11 < list.size()) {
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                c4510t6.r((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        Z6 z12 = (Z6) list;
        if (!z10) {
            while (i11 < z12.f53053c) {
                long jE = z12.e(i11);
                c4510t6.i(i10, (jE >> 63) ^ (jE + jE));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int iC2 = 0;
        for (int i13 = 0; i13 < z12.f53053c; i13++) {
            long jE2 = z12.e(i13);
            iC2 += AbstractC4526v6.c((jE2 >> 63) ^ (jE2 + jE2));
        }
        c4510t6.p(iC2);
        while (i11 < z12.f53053c) {
            long jE3 = z12.e(i11);
            c4510t6.r((jE3 >> 63) ^ (jE3 + jE3));
            i11++;
        }
    }

    public static void h(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof Z6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c4510t6.j(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            c4510t6.p(i12);
            while (i11 < list.size()) {
                c4510t6.s(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        Z6 z12 = (Z6) list;
        if (!z10) {
            while (i11 < z12.f53053c) {
                c4510t6.j(i10, z12.e(i11));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < z12.f53053c; i15++) {
            z12.e(i15);
            i14 += 8;
        }
        c4510t6.p(i14);
        while (i11 < z12.f53053c) {
            c4510t6.s(z12.e(i11));
            i11++;
        }
    }

    public static void i(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof Z6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c4510t6.j(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            c4510t6.p(i12);
            while (i11 < list.size()) {
                c4510t6.s(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        Z6 z12 = (Z6) list;
        if (!z10) {
            while (i11 < z12.f53053c) {
                c4510t6.j(i10, z12.e(i11));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < z12.f53053c; i15++) {
            z12.e(i15);
            i14 += 8;
        }
        c4510t6.p(i14);
        while (i11 < z12.f53053c) {
            c4510t6.s(z12.e(i11));
            i11++;
        }
    }

    public static void j(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof L6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c4510t6.f(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int iC = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iC += AbstractC4526v6.c(((Integer) list.get(i12)).intValue());
            }
            c4510t6.p(iC);
            while (i11 < list.size()) {
                c4510t6.o(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        L6 l10 = (L6) list;
        if (!z10) {
            while (i11 < l10.f52950c) {
                c4510t6.f(i10, l10.f(i11));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int iC2 = 0;
        for (int i13 = 0; i13 < l10.f52950c; i13++) {
            iC2 += AbstractC4526v6.c(l10.f(i13));
        }
        c4510t6.p(iC2);
        while (i11 < l10.f52950c) {
            c4510t6.o(l10.f(i11));
            i11++;
        }
    }

    public static void k(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof L6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c4510t6.g(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int iB = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iB += AbstractC4526v6.b(((Integer) list.get(i12)).intValue());
            }
            c4510t6.p(iB);
            while (i11 < list.size()) {
                c4510t6.p(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        L6 l10 = (L6) list;
        if (!z10) {
            while (i11 < l10.f52950c) {
                c4510t6.g(i10, l10.f(i11));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int iB2 = 0;
        for (int i13 = 0; i13 < l10.f52950c; i13++) {
            iB2 += AbstractC4526v6.b(l10.f(i13));
        }
        c4510t6.p(iB2);
        while (i11 < l10.f52950c) {
            c4510t6.p(l10.f(i11));
            i11++;
        }
    }

    public static void l(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof L6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    c4510t6.g(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int iB = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iB += AbstractC4526v6.b((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            c4510t6.p(iB);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                c4510t6.p((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        L6 l10 = (L6) list;
        if (!z10) {
            while (i11 < l10.f52950c) {
                int iF = l10.f(i11);
                c4510t6.g(i10, (iF >> 31) ^ (iF + iF));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int iB2 = 0;
        for (int i13 = 0; i13 < l10.f52950c; i13++) {
            int iF2 = l10.f(i13);
            iB2 += AbstractC4526v6.b((iF2 >> 31) ^ (iF2 + iF2));
        }
        c4510t6.p(iB2);
        while (i11 < l10.f52950c) {
            int iF3 = l10.f(i11);
            c4510t6.p((iF3 >> 31) ^ (iF3 + iF3));
            i11++;
        }
    }

    public static void m(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof L6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c4510t6.h(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            c4510t6.p(i12);
            while (i11 < list.size()) {
                c4510t6.q(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        L6 l10 = (L6) list;
        if (!z10) {
            while (i11 < l10.f52950c) {
                c4510t6.h(i10, l10.f(i11));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < l10.f52950c; i15++) {
            l10.f(i15);
            i14 += 4;
        }
        c4510t6.p(i14);
        while (i11 < l10.f52950c) {
            c4510t6.q(l10.f(i11));
            i11++;
        }
    }

    public static void n(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof L6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c4510t6.h(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            c4510t6.p(i12);
            while (i11 < list.size()) {
                c4510t6.q(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        L6 l10 = (L6) list;
        if (!z10) {
            while (i11 < l10.f52950c) {
                c4510t6.h(i10, l10.f(i11));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < l10.f52950c; i15++) {
            l10.f(i15);
            i14 += 4;
        }
        c4510t6.p(i14);
        while (i11 < l10.f52950c) {
            c4510t6.q(l10.f(i11));
            i11++;
        }
    }

    public static void o(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof L6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c4510t6.f(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int iC = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iC += AbstractC4526v6.c(((Integer) list.get(i12)).intValue());
            }
            c4510t6.p(iC);
            while (i11 < list.size()) {
                c4510t6.o(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        L6 l10 = (L6) list;
        if (!z10) {
            while (i11 < l10.f52950c) {
                c4510t6.f(i10, l10.f(i11));
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int iC2 = 0;
        for (int i13 = 0; i13 < l10.f52950c; i13++) {
            iC2 += AbstractC4526v6.c(l10.f(i13));
        }
        c4510t6.p(iC2);
        while (i11 < l10.f52950c) {
            c4510t6.o(l10.f(i11));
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
    public static void p(int i10, List list, C4534w6 c4534w6, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C4463n6;
        C4510t6 c4510t6 = c4534w6.f53357a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c4510t6.k(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            c4510t6.e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            c4510t6.p(i12);
            while (i11 < list.size()) {
                c4510t6.n(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C4463n6 c4463n6 = (C4463n6) list;
        if (!z10) {
            while (i11 < c4463n6.f53218c) {
                c4463n6.e(i11);
                c4510t6.k(i10, c4463n6.f53217b[i11]);
                i11++;
            }
            return;
        }
        c4510t6.e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c4463n6.f53218c; i15++) {
            c4463n6.e(i15);
            boolean z12 = c4463n6.f53217b[i15];
            i14++;
        }
        c4510t6.p(i14);
        while (i11 < c4463n6.f53218c) {
            c4463n6.e(i11);
            c4510t6.n(c4463n6.f53217b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public static int q(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof Z6)) {
            int iC = 0;
            while (i10 < size) {
                iC += AbstractC4526v6.c(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iC;
        }
        Z6 z10 = (Z6) list;
        int iC2 = 0;
        while (i10 < size) {
            iC2 += AbstractC4526v6.c(z10.e(i10));
            i10++;
        }
        return iC2;
    }

    public static int r(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof Z6)) {
            int iC = 0;
            while (i10 < size) {
                iC += AbstractC4526v6.c(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iC;
        }
        Z6 z10 = (Z6) list;
        int iC2 = 0;
        while (i10 < size) {
            iC2 += AbstractC4526v6.c(z10.e(i10));
            i10++;
        }
        return iC2;
    }

    public static int s(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof Z6)) {
            int iC = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iC += AbstractC4526v6.c((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return iC;
        }
        Z6 z10 = (Z6) list;
        int iC2 = 0;
        while (i10 < size) {
            long jE = z10.e(i10);
            iC2 += AbstractC4526v6.c((jE >> 63) ^ (jE + jE));
            i10++;
        }
        return iC2;
    }

    public static int t(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof L6)) {
            int iC = 0;
            while (i10 < size) {
                iC += AbstractC4526v6.c(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iC;
        }
        L6 l10 = (L6) list;
        int iC2 = 0;
        while (i10 < size) {
            iC2 += AbstractC4526v6.c(l10.f(i10));
            i10++;
        }
        return iC2;
    }

    public static int u(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof L6)) {
            int iC = 0;
            while (i10 < size) {
                iC += AbstractC4526v6.c(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iC;
        }
        L6 l10 = (L6) list;
        int iC2 = 0;
        while (i10 < size) {
            iC2 += AbstractC4526v6.c(l10.f(i10));
            i10++;
        }
        return iC2;
    }

    public static int v(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof L6)) {
            int iB = 0;
            while (i10 < size) {
                iB += AbstractC4526v6.b(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iB;
        }
        L6 l10 = (L6) list;
        int iB2 = 0;
        while (i10 < size) {
            iB2 += AbstractC4526v6.b(l10.f(i10));
            i10++;
        }
        return iB2;
    }

    public static int w(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof L6)) {
            int iB = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iB += AbstractC4526v6.b((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iB;
        }
        L6 l10 = (L6) list;
        int iB2 = 0;
        while (i10 < size) {
            int iF = l10.f(i10);
            iB2 += AbstractC4526v6.b((iF >> 31) ^ (iF + iF));
            i10++;
        }
        return iB2;
    }

    public static int x(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4526v6.b(i10 << 3) + 4) * size;
    }

    public static int y(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4526v6.b(i10 << 3) + 8) * size;
    }

    public static int z(int i10, Object obj, r7 r7Var) {
        int i11 = i10 << 3;
        if (obj instanceof W6) {
            int iB = AbstractC4526v6.b(i11);
            int iA = ((W6) obj).a();
            return C1362t.c(iA, iA, iB);
        }
        int iB2 = AbstractC4526v6.b(i11);
        int iD = ((AbstractC4431j6) obj).d(r7Var);
        return C1362t.c(iD, iD, iB2);
    }
}
