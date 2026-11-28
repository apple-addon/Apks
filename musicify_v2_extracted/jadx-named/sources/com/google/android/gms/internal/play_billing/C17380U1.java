package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import p149Gj.C1727r;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.U1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17380U1 {

    /* JADX INFO: renamed from: a */
    public static final C1727r f55486a;

    static {
        int i10 = C17348M0.f55421a;
        f55486a = new C1727r(7);
    }

    /* JADX INFO: renamed from: a */
    public static void m21935a(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17484q1;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    c17387w0.m21984r(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int iM21965v = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iM21965v += C17387W0.m21965v((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            c17387w0.m21985s(iM21965v);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                c17387w0.m21985s((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        C17484q1 c17484q1 = (C17484q1) list;
        if (!z10) {
            while (i11 < c17484q1.f55606c) {
                int iM22139d = c17484q1.m22139d(i11);
                c17387w0.m21984r(i10, (iM22139d >> 31) ^ (iM22139d + iM22139d));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int iM21965v2 = 0;
        for (int i13 = 0; i13 < c17484q1.f55606c; i13++) {
            int iM22139d2 = c17484q1.m22139d(i13);
            iM21965v2 += C17387W0.m21965v((iM22139d2 >> 31) ^ (iM22139d2 + iM22139d2));
        }
        c17387w0.m21985s(iM21965v2);
        while (i11 < c17484q1.f55606c) {
            int iM22139d3 = c17484q1.m22139d(i11);
            c17387w0.m21985s((iM22139d3 >> 31) ^ (iM22139d3 + iM22139d3));
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21936b(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17325G1;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    c17387w0.m21986t(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int iM21966w = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iM21966w += C17387W0.m21966w((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            c17387w0.m21985s(iM21966w);
            while (i11 < list.size()) {
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                c17387w0.m21987u((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        C17325G1 c17325g1 = (C17325G1) list;
        if (!z10) {
            while (i11 < c17325g1.f55401c) {
                long jM21816d = c17325g1.m21816d(i11);
                c17387w0.m21986t(i10, (jM21816d >> 63) ^ (jM21816d + jM21816d));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int iM21966w2 = 0;
        for (int i13 = 0; i13 < c17325g1.f55401c; i13++) {
            long jM21816d2 = c17325g1.m21816d(i13);
            iM21966w2 += C17387W0.m21966w((jM21816d2 >> 63) ^ (jM21816d2 + jM21816d2));
        }
        c17387w0.m21985s(iM21966w2);
        while (i11 < c17325g1.f55401c) {
            long jM21816d3 = c17325g1.m21816d(i11);
            c17387w0.m21987u((jM21816d3 >> 63) ^ (jM21816d3 + jM21816d3));
            i11++;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21937c(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17484q1;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c17387w0.m21984r(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int iM21965v = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM21965v += C17387W0.m21965v(((Integer) list.get(i12)).intValue());
            }
            c17387w0.m21985s(iM21965v);
            while (i11 < list.size()) {
                c17387w0.m21985s(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C17484q1 c17484q1 = (C17484q1) list;
        if (!z10) {
            while (i11 < c17484q1.f55606c) {
                c17387w0.m21984r(i10, c17484q1.m22139d(i11));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int iM21965v2 = 0;
        for (int i13 = 0; i13 < c17484q1.f55606c; i13++) {
            iM21965v2 += C17387W0.m21965v(c17484q1.m22139d(i13));
        }
        c17387w0.m21985s(iM21965v2);
        while (i11 < c17484q1.f55606c) {
            c17387w0.m21985s(c17484q1.m22139d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m21938d(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17325G1;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c17387w0.m21986t(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int iM21966w = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM21966w += C17387W0.m21966w(((Long) list.get(i12)).longValue());
            }
            c17387w0.m21985s(iM21966w);
            while (i11 < list.size()) {
                c17387w0.m21987u(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C17325G1 c17325g1 = (C17325G1) list;
        if (!z10) {
            while (i11 < c17325g1.f55401c) {
                c17387w0.m21986t(i10, c17325g1.m21816d(i11));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int iM21966w2 = 0;
        for (int i13 = 0; i13 < c17325g1.f55401c; i13++) {
            iM21966w2 += C17387W0.m21966w(c17325g1.m21816d(i13));
        }
        c17387w0.m21985s(iM21966w2);
        while (i11 < c17325g1.f55401c) {
            c17387w0.m21987u(c17325g1.m21816d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m21939e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static int m21940f(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17484q1)) {
            int iM21966w = 0;
            while (i10 < size) {
                iM21966w += C17387W0.m21966w(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM21966w;
        }
        C17484q1 c17484q1 = (C17484q1) list;
        int iM21966w2 = 0;
        while (i10 < size) {
            iM21966w2 += C17387W0.m21966w(c17484q1.m22139d(i10));
            i10++;
        }
        return iM21966w2;
    }

    /* JADX INFO: renamed from: g */
    public static int m21941g(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C17387W0.m21965v(i10 << 3) + 4) * size;
    }

    /* JADX INFO: renamed from: h */
    public static int m21942h(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C17387W0.m21965v(i10 << 3) + 8) * size;
    }

    /* JADX INFO: renamed from: i */
    public static int m21943i(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17484q1)) {
            int iM21966w = 0;
            while (i10 < size) {
                iM21966w += C17387W0.m21966w(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM21966w;
        }
        C17484q1 c17484q1 = (C17484q1) list;
        int iM21966w2 = 0;
        while (i10 < size) {
            iM21966w2 += C17387W0.m21966w(c17484q1.m22139d(i10));
            i10++;
        }
        return iM21966w2;
    }

    /* JADX INFO: renamed from: j */
    public static int m21944j(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17325G1)) {
            int iM21966w = 0;
            while (i10 < size) {
                iM21966w += C17387W0.m21966w(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iM21966w;
        }
        C17325G1 c17325g1 = (C17325G1) list;
        int iM21966w2 = 0;
        while (i10 < size) {
            iM21966w2 += C17387W0.m21966w(c17325g1.m21816d(i10));
            i10++;
        }
        return iM21966w2;
    }

    /* JADX INFO: renamed from: k */
    public static int m21945k(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17484q1)) {
            int iM21965v = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iM21965v += C17387W0.m21965v((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iM21965v;
        }
        C17484q1 c17484q1 = (C17484q1) list;
        int iM21965v2 = 0;
        while (i10 < size) {
            int iM22139d = c17484q1.m22139d(i10);
            iM21965v2 += C17387W0.m21965v((iM22139d >> 31) ^ (iM22139d + iM22139d));
            i10++;
        }
        return iM21965v2;
    }

    /* JADX INFO: renamed from: l */
    public static int m21946l(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17325G1)) {
            int iM21966w = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iM21966w += C17387W0.m21966w((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return iM21966w;
        }
        C17325G1 c17325g1 = (C17325G1) list;
        int iM21966w2 = 0;
        while (i10 < size) {
            long jM21816d = c17325g1.m21816d(i10);
            iM21966w2 += C17387W0.m21966w((jM21816d >> 63) ^ (jM21816d + jM21816d));
            i10++;
        }
        return iM21966w2;
    }

    /* JADX INFO: renamed from: m */
    public static int m21947m(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17484q1)) {
            int iM21965v = 0;
            while (i10 < size) {
                iM21965v += C17387W0.m21965v(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM21965v;
        }
        C17484q1 c17484q1 = (C17484q1) list;
        int iM21965v2 = 0;
        while (i10 < size) {
            iM21965v2 += C17387W0.m21965v(c17484q1.m22139d(i10));
            i10++;
        }
        return iM21965v2;
    }

    /* JADX INFO: renamed from: n */
    public static int m21948n(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17325G1)) {
            int iM21966w = 0;
            while (i10 < size) {
                iM21966w += C17387W0.m21966w(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iM21966w;
        }
        C17325G1 c17325g1 = (C17325G1) list;
        int iM21966w2 = 0;
        while (i10 < size) {
            iM21966w2 += C17387W0.m21966w(c17325g1.m21816d(i10));
            i10++;
        }
        return iM21966w2;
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
    /* JADX INFO: renamed from: o */
    public static void m21949o(Object obj, Object obj2) {
        AbstractC17479p1 abstractC17479p1 = (AbstractC17479p1) obj;
        C17430f2 c17430f2 = abstractC17479p1.zzc;
        C17430f2 c17430f3 = ((AbstractC17479p1) obj2).zzc;
        C17430f2 c17430f4 = C17430f2.f55546f;
        if (!c17430f4.equals(c17430f3)) {
            if (c17430f4.equals(c17430f2)) {
                int i10 = c17430f2.f55547a + c17430f3.f55547a;
                int[] iArrCopyOf = Arrays.copyOf(c17430f2.f55548b, i10);
                System.arraycopy(c17430f3.f55548b, 0, iArrCopyOf, c17430f2.f55547a, c17430f3.f55547a);
                Object[] objArrCopyOf = Arrays.copyOf(c17430f2.f55549c, i10);
                System.arraycopy(c17430f3.f55549c, 0, objArrCopyOf, c17430f2.f55547a, c17430f3.f55547a);
                c17430f2 = new C17430f2(i10, iArrCopyOf, objArrCopyOf, true);
            } else {
                c17430f2.getClass();
                if (!c17430f3.equals(c17430f4)) {
                    if (!c17430f2.f55551e) {
                        throw new UnsupportedOperationException();
                    }
                    int i11 = c17430f2.f55547a + c17430f3.f55547a;
                    c17430f2.m22055e(i11);
                    System.arraycopy(c17430f3.f55548b, 0, c17430f2.f55548b, c17430f2.f55547a, c17430f3.f55547a);
                    System.arraycopy(c17430f3.f55549c, 0, c17430f2.f55549c, c17430f2.f55547a, c17430f3.f55547a);
                    c17430f2.f55547a = i11;
                }
            }
        }
        abstractC17479p1.zzc = c17430f2;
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
    public static void m21950p(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17360P0;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c17387w0.m21971e(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            c17387w0.m21985s(i12);
            while (i11 < list.size()) {
                c17387w0.m21969c(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C17360P0 c17360p0 = (C17360P0) list;
        if (!z10) {
            while (i11 < c17360p0.f55455c) {
                c17360p0.m21920e(i11);
                c17387w0.m21971e(i10, c17360p0.f55454b[i11]);
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17360p0.f55455c; i15++) {
            c17360p0.m21920e(i15);
            boolean z12 = c17360p0.f55454b[i15];
            i14++;
        }
        c17387w0.m21985s(i14);
        while (i11 < c17360p0.f55455c) {
            c17360p0.m21920e(i11);
            c17387w0.m21969c(c17360p0.f55454b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m21951q(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17399Z0;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c17387w0.m21976j(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            c17387w0.m21985s(i12);
            while (i11 < list.size()) {
                c17387w0.m21977k(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        C17399Z0 c17399z0 = (C17399Z0) list;
        if (!z10) {
            while (i11 < c17399z0.f55508c) {
                c17399z0.m22018e(i11);
                c17387w0.m21976j(i10, Double.doubleToRawLongBits(c17399z0.f55507b[i11]));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17399z0.f55508c; i15++) {
            c17399z0.m22018e(i15);
            double d10 = c17399z0.f55507b[i15];
            i14 += 8;
        }
        c17387w0.m21985s(i14);
        while (i11 < c17399z0.f55508c) {
            c17399z0.m22018e(i11);
            c17387w0.m21977k(Double.doubleToRawLongBits(c17399z0.f55507b[i11]));
            i11++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m21952r(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17484q1;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c17387w0.m21978l(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int iM21966w = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM21966w += C17387W0.m21966w(((Integer) list.get(i12)).intValue());
            }
            c17387w0.m21985s(iM21966w);
            while (i11 < list.size()) {
                c17387w0.m21979m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C17484q1 c17484q1 = (C17484q1) list;
        if (!z10) {
            while (i11 < c17484q1.f55606c) {
                c17387w0.m21978l(i10, c17484q1.m22139d(i11));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int iM21966w2 = 0;
        for (int i13 = 0; i13 < c17484q1.f55606c; i13++) {
            iM21966w2 += C17387W0.m21966w(c17484q1.m22139d(i13));
        }
        c17387w0.m21985s(iM21966w2);
        while (i11 < c17484q1.f55606c) {
            c17387w0.m21979m(c17484q1.m22139d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m21953s(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17484q1;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c17387w0.m21974h(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            c17387w0.m21985s(i12);
            while (i11 < list.size()) {
                c17387w0.m21975i(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C17484q1 c17484q1 = (C17484q1) list;
        if (!z10) {
            while (i11 < c17484q1.f55606c) {
                c17387w0.m21974h(i10, c17484q1.m22139d(i11));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17484q1.f55606c; i15++) {
            c17484q1.m22139d(i15);
            i14 += 4;
        }
        c17387w0.m21985s(i14);
        while (i11 < c17484q1.f55606c) {
            c17387w0.m21975i(c17484q1.m22139d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m21954t(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17325G1;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c17387w0.m21976j(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            c17387w0.m21985s(i12);
            while (i11 < list.size()) {
                c17387w0.m21977k(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C17325G1 c17325g1 = (C17325G1) list;
        if (!z10) {
            while (i11 < c17325g1.f55401c) {
                c17387w0.m21976j(i10, c17325g1.m21816d(i11));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17325g1.f55401c; i15++) {
            c17325g1.m21816d(i15);
            i14 += 8;
        }
        c17387w0.m21985s(i14);
        while (i11 < c17325g1.f55401c) {
            c17387w0.m21977k(c17325g1.m21816d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m21955u(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17449j1;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c17387w0.m21974h(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            c17387w0.m21985s(i12);
            while (i11 < list.size()) {
                c17387w0.m21975i(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        C17449j1 c17449j1 = (C17449j1) list;
        if (!z10) {
            while (i11 < c17449j1.f55562c) {
                c17449j1.m22085e(i11);
                c17387w0.m21974h(i10, Float.floatToRawIntBits(c17449j1.f55561b[i11]));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17449j1.f55562c; i15++) {
            c17449j1.m22085e(i15);
            float f10 = c17449j1.f55561b[i15];
            i14 += 4;
        }
        c17387w0.m21985s(i14);
        while (i11 < c17449j1.f55562c) {
            c17449j1.m22085e(i11);
            c17387w0.m21975i(Float.floatToRawIntBits(c17449j1.f55561b[i11]));
            i11++;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m21956v(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17484q1;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c17387w0.m21978l(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int iM21966w = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM21966w += C17387W0.m21966w(((Integer) list.get(i12)).intValue());
            }
            c17387w0.m21985s(iM21966w);
            while (i11 < list.size()) {
                c17387w0.m21979m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C17484q1 c17484q1 = (C17484q1) list;
        if (!z10) {
            while (i11 < c17484q1.f55606c) {
                c17387w0.m21978l(i10, c17484q1.m22139d(i11));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int iM21966w2 = 0;
        for (int i13 = 0; i13 < c17484q1.f55606c; i13++) {
            iM21966w2 += C17387W0.m21966w(c17484q1.m22139d(i13));
        }
        c17387w0.m21985s(iM21966w2);
        while (i11 < c17484q1.f55606c) {
            c17387w0.m21979m(c17484q1.m22139d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m21957w(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17325G1;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c17387w0.m21986t(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int iM21966w = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM21966w += C17387W0.m21966w(((Long) list.get(i12)).longValue());
            }
            c17387w0.m21985s(iM21966w);
            while (i11 < list.size()) {
                c17387w0.m21987u(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C17325G1 c17325g1 = (C17325G1) list;
        if (!z10) {
            while (i11 < c17325g1.f55401c) {
                c17387w0.m21986t(i10, c17325g1.m21816d(i11));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int iM21966w2 = 0;
        for (int i13 = 0; i13 < c17325g1.f55401c; i13++) {
            iM21966w2 += C17387W0.m21966w(c17325g1.m21816d(i13));
        }
        c17387w0.m21985s(iM21966w2);
        while (i11 < c17325g1.f55401c) {
            c17387w0.m21987u(c17325g1.m21816d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m21958x(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17484q1;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c17387w0.m21974h(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            c17387w0.m21985s(i12);
            while (i11 < list.size()) {
                c17387w0.m21975i(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C17484q1 c17484q1 = (C17484q1) list;
        if (!z10) {
            while (i11 < c17484q1.f55606c) {
                c17387w0.m21974h(i10, c17484q1.m22139d(i11));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17484q1.f55606c; i15++) {
            c17484q1.m22139d(i15);
            i14 += 4;
        }
        c17387w0.m21985s(i14);
        while (i11 < c17484q1.f55606c) {
            c17387w0.m21975i(c17484q1.m22139d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m21959y(int i10, List list, C17395Y0 c17395y0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C17325G1;
        C17387W0 c17387w0 = c17395y0.f55504a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    c17387w0.m21976j(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c17387w0.m21983q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            c17387w0.m21985s(i12);
            while (i11 < list.size()) {
                c17387w0.m21977k(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C17325G1 c17325g1 = (C17325G1) list;
        if (!z10) {
            while (i11 < c17325g1.f55401c) {
                c17387w0.m21976j(i10, c17325g1.m21816d(i11));
                i11++;
            }
            return;
        }
        c17387w0.m21983q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17325g1.f55401c; i15++) {
            c17325g1.m21816d(i15);
            i14 += 8;
        }
        c17387w0.m21985s(i14);
        while (i11 < c17325g1.f55401c) {
            c17387w0.m21977k(c17325g1.m21816d(i11));
            i11++;
        }
    }
}
