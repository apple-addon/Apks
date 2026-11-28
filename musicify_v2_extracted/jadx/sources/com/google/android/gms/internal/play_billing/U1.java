package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Gj.r f54041a;

    static {
        int i10 = M0.f53976a;
        f54041a = new Gj.r(7);
    }

    public static void a(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C4806q1;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    w10.r(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int iV = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iV += W0.v((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            w10.s(iV);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                w10.s((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        C4806q1 c4806q1 = (C4806q1) list;
        if (!z10) {
            while (i11 < c4806q1.f54161c) {
                int iD = c4806q1.d(i11);
                w10.r(i10, (iD >> 31) ^ (iD + iD));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int iV2 = 0;
        for (int i13 = 0; i13 < c4806q1.f54161c; i13++) {
            int iD2 = c4806q1.d(i13);
            iV2 += W0.v((iD2 >> 31) ^ (iD2 + iD2));
        }
        w10.s(iV2);
        while (i11 < c4806q1.f54161c) {
            int iD3 = c4806q1.d(i11);
            w10.s((iD3 >> 31) ^ (iD3 + iD3));
            i11++;
        }
    }

    public static void b(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof G1;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    w10.t(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int iW = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iW += W0.w((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            w10.s(iW);
            while (i11 < list.size()) {
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                w10.u((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        G1 g10 = (G1) list;
        if (!z10) {
            while (i11 < g10.f53956c) {
                long jD = g10.d(i11);
                w10.t(i10, (jD >> 63) ^ (jD + jD));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int iW2 = 0;
        for (int i13 = 0; i13 < g10.f53956c; i13++) {
            long jD2 = g10.d(i13);
            iW2 += W0.w((jD2 >> 63) ^ (jD2 + jD2));
        }
        w10.s(iW2);
        while (i11 < g10.f53956c) {
            long jD3 = g10.d(i11);
            w10.u((jD3 >> 63) ^ (jD3 + jD3));
            i11++;
        }
    }

    public static void c(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C4806q1;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    w10.r(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int iV = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iV += W0.v(((Integer) list.get(i12)).intValue());
            }
            w10.s(iV);
            while (i11 < list.size()) {
                w10.s(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C4806q1 c4806q1 = (C4806q1) list;
        if (!z10) {
            while (i11 < c4806q1.f54161c) {
                w10.r(i10, c4806q1.d(i11));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int iV2 = 0;
        for (int i13 = 0; i13 < c4806q1.f54161c; i13++) {
            iV2 += W0.v(c4806q1.d(i13));
        }
        w10.s(iV2);
        while (i11 < c4806q1.f54161c) {
            w10.s(c4806q1.d(i11));
            i11++;
        }
    }

    public static void d(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof G1;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    w10.t(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int iW = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iW += W0.w(((Long) list.get(i12)).longValue());
            }
            w10.s(iW);
            while (i11 < list.size()) {
                w10.u(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        G1 g10 = (G1) list;
        if (!z10) {
            while (i11 < g10.f53956c) {
                w10.t(i10, g10.d(i11));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int iW2 = 0;
        for (int i13 = 0; i13 < g10.f53956c; i13++) {
            iW2 += W0.w(g10.d(i13));
        }
        w10.s(iW2);
        while (i11 < g10.f53956c) {
            w10.u(g10.d(i11));
            i11++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4806q1)) {
            int iW = 0;
            while (i10 < size) {
                iW += W0.w(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iW;
        }
        C4806q1 c4806q1 = (C4806q1) list;
        int iW2 = 0;
        while (i10 < size) {
            iW2 += W0.w(c4806q1.d(i10));
            i10++;
        }
        return iW2;
    }

    public static int g(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (W0.v(i10 << 3) + 4) * size;
    }

    public static int h(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (W0.v(i10 << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4806q1)) {
            int iW = 0;
            while (i10 < size) {
                iW += W0.w(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iW;
        }
        C4806q1 c4806q1 = (C4806q1) list;
        int iW2 = 0;
        while (i10 < size) {
            iW2 += W0.w(c4806q1.d(i10));
            i10++;
        }
        return iW2;
    }

    public static int j(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G1)) {
            int iW = 0;
            while (i10 < size) {
                iW += W0.w(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iW;
        }
        G1 g10 = (G1) list;
        int iW2 = 0;
        while (i10 < size) {
            iW2 += W0.w(g10.d(i10));
            i10++;
        }
        return iW2;
    }

    public static int k(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4806q1)) {
            int iV = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iV += W0.v((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iV;
        }
        C4806q1 c4806q1 = (C4806q1) list;
        int iV2 = 0;
        while (i10 < size) {
            int iD = c4806q1.d(i10);
            iV2 += W0.v((iD >> 31) ^ (iD + iD));
            i10++;
        }
        return iV2;
    }

    public static int l(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G1)) {
            int iW = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iW += W0.w((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return iW;
        }
        G1 g10 = (G1) list;
        int iW2 = 0;
        while (i10 < size) {
            long jD = g10.d(i10);
            iW2 += W0.w((jD >> 63) ^ (jD + jD));
            i10++;
        }
        return iW2;
    }

    public static int m(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4806q1)) {
            int iV = 0;
            while (i10 < size) {
                iV += W0.v(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iV;
        }
        C4806q1 c4806q1 = (C4806q1) list;
        int iV2 = 0;
        while (i10 < size) {
            iV2 += W0.v(c4806q1.d(i10));
            i10++;
        }
        return iV2;
    }

    public static int n(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G1)) {
            int iW = 0;
            while (i10 < size) {
                iW += W0.w(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iW;
        }
        G1 g10 = (G1) list;
        int iW2 = 0;
        while (i10 < size) {
            iW2 += W0.w(g10.d(i10));
            i10++;
        }
        return iW2;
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
    public static void o(Object obj, Object obj2) {
        AbstractC4802p1 abstractC4802p1 = (AbstractC4802p1) obj;
        C4763f2 c4763f2 = abstractC4802p1.zzc;
        C4763f2 c4763f3 = ((AbstractC4802p1) obj2).zzc;
        C4763f2 c4763f4 = C4763f2.f54101f;
        if (!c4763f4.equals(c4763f3)) {
            if (c4763f4.equals(c4763f2)) {
                int i10 = c4763f2.f54102a + c4763f3.f54102a;
                int[] iArrCopyOf = Arrays.copyOf(c4763f2.f54103b, i10);
                System.arraycopy(c4763f3.f54103b, 0, iArrCopyOf, c4763f2.f54102a, c4763f3.f54102a);
                Object[] objArrCopyOf = Arrays.copyOf(c4763f2.f54104c, i10);
                System.arraycopy(c4763f3.f54104c, 0, objArrCopyOf, c4763f2.f54102a, c4763f3.f54102a);
                c4763f2 = new C4763f2(i10, iArrCopyOf, objArrCopyOf, true);
            } else {
                c4763f2.getClass();
                if (!c4763f3.equals(c4763f4)) {
                    if (!c4763f2.f54106e) {
                        throw new UnsupportedOperationException();
                    }
                    int i11 = c4763f2.f54102a + c4763f3.f54102a;
                    c4763f2.e(i11);
                    System.arraycopy(c4763f3.f54103b, 0, c4763f2.f54103b, c4763f2.f54102a, c4763f3.f54102a);
                    System.arraycopy(c4763f3.f54104c, 0, c4763f2.f54104c, c4763f2.f54102a, c4763f3.f54102a);
                    c4763f2.f54102a = i11;
                }
            }
        }
        abstractC4802p1.zzc = c4763f2;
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
    public static void p(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof P0;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    w10.e(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            w10.s(i12);
            while (i11 < list.size()) {
                w10.c(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        P0 p8 = (P0) list;
        if (!z10) {
            while (i11 < p8.f54010c) {
                p8.e(i11);
                w10.e(i10, p8.f54009b[i11]);
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < p8.f54010c; i15++) {
            p8.e(i15);
            boolean z12 = p8.f54009b[i15];
            i14++;
        }
        w10.s(i14);
        while (i11 < p8.f54010c) {
            p8.e(i11);
            w10.c(p8.f54009b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public static void q(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof Z0;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    w10.j(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            w10.s(i12);
            while (i11 < list.size()) {
                w10.k(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        Z0 z12 = (Z0) list;
        if (!z10) {
            while (i11 < z12.f54063c) {
                z12.e(i11);
                w10.j(i10, Double.doubleToRawLongBits(z12.f54062b[i11]));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < z12.f54063c; i15++) {
            z12.e(i15);
            double d10 = z12.f54062b[i15];
            i14 += 8;
        }
        w10.s(i14);
        while (i11 < z12.f54063c) {
            z12.e(i11);
            w10.k(Double.doubleToRawLongBits(z12.f54062b[i11]));
            i11++;
        }
    }

    public static void r(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C4806q1;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    w10.l(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int iW = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iW += W0.w(((Integer) list.get(i12)).intValue());
            }
            w10.s(iW);
            while (i11 < list.size()) {
                w10.m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C4806q1 c4806q1 = (C4806q1) list;
        if (!z10) {
            while (i11 < c4806q1.f54161c) {
                w10.l(i10, c4806q1.d(i11));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int iW2 = 0;
        for (int i13 = 0; i13 < c4806q1.f54161c; i13++) {
            iW2 += W0.w(c4806q1.d(i13));
        }
        w10.s(iW2);
        while (i11 < c4806q1.f54161c) {
            w10.m(c4806q1.d(i11));
            i11++;
        }
    }

    public static void s(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C4806q1;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    w10.h(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            w10.s(i12);
            while (i11 < list.size()) {
                w10.i(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C4806q1 c4806q1 = (C4806q1) list;
        if (!z10) {
            while (i11 < c4806q1.f54161c) {
                w10.h(i10, c4806q1.d(i11));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c4806q1.f54161c; i15++) {
            c4806q1.d(i15);
            i14 += 4;
        }
        w10.s(i14);
        while (i11 < c4806q1.f54161c) {
            w10.i(c4806q1.d(i11));
            i11++;
        }
    }

    public static void t(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof G1;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    w10.j(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            w10.s(i12);
            while (i11 < list.size()) {
                w10.k(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        G1 g10 = (G1) list;
        if (!z10) {
            while (i11 < g10.f53956c) {
                w10.j(i10, g10.d(i11));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < g10.f53956c; i15++) {
            g10.d(i15);
            i14 += 8;
        }
        w10.s(i14);
        while (i11 < g10.f53956c) {
            w10.k(g10.d(i11));
            i11++;
        }
    }

    public static void u(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C4778j1;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    w10.h(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            w10.s(i12);
            while (i11 < list.size()) {
                w10.i(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        C4778j1 c4778j1 = (C4778j1) list;
        if (!z10) {
            while (i11 < c4778j1.f54117c) {
                c4778j1.e(i11);
                w10.h(i10, Float.floatToRawIntBits(c4778j1.f54116b[i11]));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c4778j1.f54117c; i15++) {
            c4778j1.e(i15);
            float f10 = c4778j1.f54116b[i15];
            i14 += 4;
        }
        w10.s(i14);
        while (i11 < c4778j1.f54117c) {
            c4778j1.e(i11);
            w10.i(Float.floatToRawIntBits(c4778j1.f54116b[i11]));
            i11++;
        }
    }

    public static void v(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C4806q1;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    w10.l(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int iW = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iW += W0.w(((Integer) list.get(i12)).intValue());
            }
            w10.s(iW);
            while (i11 < list.size()) {
                w10.m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C4806q1 c4806q1 = (C4806q1) list;
        if (!z10) {
            while (i11 < c4806q1.f54161c) {
                w10.l(i10, c4806q1.d(i11));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int iW2 = 0;
        for (int i13 = 0; i13 < c4806q1.f54161c; i13++) {
            iW2 += W0.w(c4806q1.d(i13));
        }
        w10.s(iW2);
        while (i11 < c4806q1.f54161c) {
            w10.m(c4806q1.d(i11));
            i11++;
        }
    }

    public static void w(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof G1;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    w10.t(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int iW = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iW += W0.w(((Long) list.get(i12)).longValue());
            }
            w10.s(iW);
            while (i11 < list.size()) {
                w10.u(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        G1 g10 = (G1) list;
        if (!z10) {
            while (i11 < g10.f53956c) {
                w10.t(i10, g10.d(i11));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int iW2 = 0;
        for (int i13 = 0; i13 < g10.f53956c; i13++) {
            iW2 += W0.w(g10.d(i13));
        }
        w10.s(iW2);
        while (i11 < g10.f53956c) {
            w10.u(g10.d(i11));
            i11++;
        }
    }

    public static void x(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof C4806q1;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    w10.h(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            w10.s(i12);
            while (i11 < list.size()) {
                w10.i(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C4806q1 c4806q1 = (C4806q1) list;
        if (!z10) {
            while (i11 < c4806q1.f54161c) {
                w10.h(i10, c4806q1.d(i11));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c4806q1.f54161c; i15++) {
            c4806q1.d(i15);
            i14 += 4;
        }
        w10.s(i14);
        while (i11 < c4806q1.f54161c) {
            w10.i(c4806q1.d(i11));
            i11++;
        }
    }

    public static void y(int i10, List list, Y0 y10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z11 = list instanceof G1;
        W0 w10 = y10.f54059a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    w10.j(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            w10.q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            w10.s(i12);
            while (i11 < list.size()) {
                w10.k(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        G1 g10 = (G1) list;
        if (!z10) {
            while (i11 < g10.f53956c) {
                w10.j(i10, g10.d(i11));
                i11++;
            }
            return;
        }
        w10.q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < g10.f53956c; i15++) {
            g10.d(i15);
            i14 += 8;
        }
        w10.s(i14);
        while (i11 < g10.f53956c) {
            w10.k(g10.d(i11));
            i11++;
        }
    }
}
