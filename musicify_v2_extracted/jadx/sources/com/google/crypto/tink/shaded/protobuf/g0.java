package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f55438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0<?, ?> f55439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l0<?, ?> f55440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n0 f55441d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f55438a = cls;
        f55439b = x(false);
        f55440c = x(true);
        f55441d = new n0();
    }

    public static <UT, UB> UB A(int i10, int i11, UB ub2, l0<UT, UB> l0Var) {
        if (ub2 == null) {
            ub2 = (UB) l0Var.m();
        }
        l0Var.e(i10, i11, ub2);
        return ub2;
    }

    public static void B(int i10, List<Boolean> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.x1(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4860k.f55484c;
            i12++;
        }
        aVar.J1(i12);
        while (i11 < list.size()) {
            aVar.w1(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public static void C(int i10, List<AbstractC4857h> list, t0 t0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4861l c4861l = (C4861l) t0Var;
        c4861l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c4861l.f55490a.y1(i10, list.get(i11));
        }
    }

    public static void D(int i10, List<Double> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                double dDoubleValue = list.get(i11).doubleValue();
                aVar.getClass();
                aVar.B1(i10, Double.doubleToRawLongBits(dDoubleValue));
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4860k.f55484c;
            i12 += 8;
        }
        aVar.J1(i12);
        while (i11 < list.size()) {
            aVar.C1(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
            i11++;
        }
    }

    public static void E(int i10, List<Integer> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.D1(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int iM1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM1 += AbstractC4860k.m1(list.get(i12).intValue());
        }
        aVar.J1(iM1);
        while (i11 < list.size()) {
            aVar.E1(list.get(i11).intValue());
            i11++;
        }
    }

    public static void F(int i10, List<Integer> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.z1(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4860k.f55484c;
            i12 += 4;
        }
        aVar.J1(i12);
        while (i11 < list.size()) {
            aVar.A1(list.get(i11).intValue());
            i11++;
        }
    }

    public static void G(int i10, List<Long> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.B1(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4860k.f55484c;
            i12 += 8;
        }
        aVar.J1(i12);
        while (i11 < list.size()) {
            aVar.C1(list.get(i11).longValue());
            i11++;
        }
    }

    public static void H(int i10, List<Float> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                float fFloatValue = list.get(i11).floatValue();
                aVar.getClass();
                aVar.z1(i10, Float.floatToRawIntBits(fFloatValue));
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4860k.f55484c;
            i12 += 4;
        }
        aVar.J1(i12);
        while (i11 < list.size()) {
            aVar.A1(Float.floatToRawIntBits(list.get(i11).floatValue()));
            i11++;
        }
    }

    public static void I(int i10, List<?> list, t0 t0Var, f0 f0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4861l c4861l = (C4861l) t0Var;
        c4861l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c4861l.h(i10, list.get(i11), f0Var);
        }
    }

    public static void J(int i10, List<Integer> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.D1(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int iM1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM1 += AbstractC4860k.m1(list.get(i12).intValue());
        }
        aVar.J1(iM1);
        while (i11 < list.size()) {
            aVar.E1(list.get(i11).intValue());
            i11++;
        }
    }

    public static void K(int i10, List<Long> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.K1(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int iU1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iU1 += AbstractC4860k.u1(list.get(i12).longValue());
        }
        aVar.J1(iU1);
        while (i11 < list.size()) {
            aVar.L1(list.get(i11).longValue());
            i11++;
        }
    }

    public static void L(int i10, List<?> list, t0 t0Var, f0 f0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4861l c4861l = (C4861l) t0Var;
        c4861l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c4861l.k(i10, list.get(i11), f0Var);
        }
    }

    public static void M(int i10, List<Integer> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.z1(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4860k.f55484c;
            i12 += 4;
        }
        aVar.J1(i12);
        while (i11 < list.size()) {
            aVar.A1(list.get(i11).intValue());
            i11++;
        }
    }

    public static void N(int i10, List<Long> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.B1(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4860k.f55484c;
            i12 += 8;
        }
        aVar.J1(i12);
        while (i11 < list.size()) {
            aVar.C1(list.get(i11).longValue());
            i11++;
        }
    }

    public static void O(int i10, List<Integer> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                int iIntValue = list.get(i11).intValue();
                aVar.I1(i10, (iIntValue >> 31) ^ (iIntValue << 1));
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int iT1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            int iIntValue2 = list.get(i12).intValue();
            iT1 += AbstractC4860k.t1((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        aVar.J1(iT1);
        while (i11 < list.size()) {
            int iIntValue3 = list.get(i11).intValue();
            aVar.J1((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i11++;
        }
    }

    public static void P(int i10, List<Long> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                long jLongValue = list.get(i11).longValue();
                aVar.K1(i10, (jLongValue >> 63) ^ (jLongValue << 1));
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int iU1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long jLongValue2 = list.get(i12).longValue();
            iU1 += AbstractC4860k.u1((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        aVar.J1(iU1);
        while (i11 < list.size()) {
            long jLongValue3 = list.get(i11).longValue();
            aVar.L1((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i11++;
        }
    }

    public static void Q(int i10, List<String> list, t0 t0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4861l c4861l = (C4861l) t0Var;
        c4861l.getClass();
        boolean z10 = list instanceof E;
        AbstractC4860k.a aVar = c4861l.f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.G1(i10, list.get(i11));
                i11++;
            }
            return;
        }
        E e10 = (E) list;
        while (i11 < list.size()) {
            Object objC = e10.C(i11);
            if (objC instanceof String) {
                aVar.G1(i10, (String) objC);
            } else {
                aVar.y1(i10, (AbstractC4857h) objC);
            }
            i11++;
        }
    }

    public static void R(int i10, List<Integer> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.I1(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int iT1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iT1 += AbstractC4860k.t1(list.get(i12).intValue());
        }
        aVar.J1(iT1);
        while (i11 < list.size()) {
            aVar.J1(list.get(i11).intValue());
            i11++;
        }
    }

    public static void S(int i10, List<Long> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.K1(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        aVar.H1(i10, 2);
        int iU1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iU1 += AbstractC4860k.u1(list.get(i12).longValue());
        }
        aVar.J1(iU1);
        while (i11 < list.size()) {
            aVar.L1(list.get(i11).longValue());
            i11++;
        }
    }

    public static int a(int i10, List<AbstractC4857h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ1 = AbstractC4860k.q1(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iQ1 += AbstractC4860k.i1(list.get(i11));
        }
        return iQ1;
    }

    public static int b(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4860k.q1(i10) * size) + c(list);
    }

    public static int c(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4872x)) {
            int iM1 = 0;
            while (i10 < size) {
                iM1 += AbstractC4860k.m1(list.get(i10).intValue());
                i10++;
            }
            return iM1;
        }
        C4872x c4872x = (C4872x) list;
        int iM2 = 0;
        while (i10 < size) {
            c4872x.f(i10);
            iM2 += AbstractC4860k.m1(c4872x.f55536b[i10]);
            i10++;
        }
        return iM2;
    }

    public static int d(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC4860k.j1(i10) * size;
    }

    public static int e(List<?> list) {
        return list.size() * 4;
    }

    public static int f(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC4860k.k1(i10) * size;
    }

    public static int g(List<?> list) {
        return list.size() * 8;
    }

    public static int h(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4860k.q1(i10) * size) + i(list);
    }

    public static int i(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4872x)) {
            int iM1 = 0;
            while (i10 < size) {
                iM1 += AbstractC4860k.m1(list.get(i10).intValue());
                i10++;
            }
            return iM1;
        }
        C4872x c4872x = (C4872x) list;
        int iM2 = 0;
        while (i10 < size) {
            c4872x.f(i10);
            iM2 += AbstractC4860k.m1(c4872x.f55536b[i10]);
            i10++;
        }
        return iM2;
    }

    public static int j(int i10, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (AbstractC4860k.q1(i10) * list.size()) + k(list);
    }

    public static int k(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G)) {
            int iU1 = 0;
            while (i10 < size) {
                iU1 += AbstractC4860k.u1(list.get(i10).longValue());
                i10++;
            }
            return iU1;
        }
        G g10 = (G) list;
        int iU2 = 0;
        while (i10 < size) {
            g10.f(i10);
            iU2 += AbstractC4860k.u1(g10.f55384b[i10]);
            i10++;
        }
        return iU2;
    }

    public static int l(int i10, Object obj, f0 f0Var) {
        if (obj instanceof C) {
            return AbstractC4860k.n1((C) obj) + AbstractC4860k.q1(i10);
        }
        int iQ1 = AbstractC4860k.q1(i10);
        AbstractC4850a abstractC4850a = (AbstractC4850a) ((P) obj);
        int iD = abstractC4850a.d();
        if (iD == -1) {
            iD = f0Var.i(abstractC4850a);
            abstractC4850a.g(iD);
        }
        return AbstractC4860k.t1(iD) + iD + iQ1;
    }

    public static int m(int i10, List<?> list, f0 f0Var) {
        int iT1;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ1 = AbstractC4860k.q1(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof C) {
                iT1 = AbstractC4860k.n1((C) obj);
            } else {
                AbstractC4850a abstractC4850a = (AbstractC4850a) ((P) obj);
                int iD = abstractC4850a.d();
                if (iD == -1) {
                    iD = f0Var.i(abstractC4850a);
                    abstractC4850a.g(iD);
                }
                iT1 = AbstractC4860k.t1(iD) + iD;
            }
            iQ1 = iT1 + iQ1;
        }
        return iQ1;
    }

    public static int n(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4860k.q1(i10) * size) + o(list);
    }

    public static int o(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4872x)) {
            int iT1 = 0;
            while (i10 < size) {
                int iIntValue = list.get(i10).intValue();
                iT1 += AbstractC4860k.t1((iIntValue >> 31) ^ (iIntValue << 1));
                i10++;
            }
            return iT1;
        }
        C4872x c4872x = (C4872x) list;
        int iT2 = 0;
        while (i10 < size) {
            c4872x.f(i10);
            int i11 = c4872x.f55536b[i10];
            iT2 += AbstractC4860k.t1((i11 >> 31) ^ (i11 << 1));
            i10++;
        }
        return iT2;
    }

    public static int p(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4860k.q1(i10) * size) + q(list);
    }

    public static int q(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G)) {
            int iU1 = 0;
            while (i10 < size) {
                long jLongValue = list.get(i10).longValue();
                iU1 += AbstractC4860k.u1((jLongValue >> 63) ^ (jLongValue << 1));
                i10++;
            }
            return iU1;
        }
        G g10 = (G) list;
        int iU2 = 0;
        while (i10 < size) {
            g10.f(i10);
            long j10 = g10.f55384b[i10];
            iU2 += AbstractC4860k.u1((j10 >> 63) ^ (j10 << 1));
            i10++;
        }
        return iU2;
    }

    public static int r(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iQ1 = AbstractC4860k.q1(i10) * size;
        if (!(list instanceof E)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iQ1 = (obj instanceof AbstractC4857h ? AbstractC4860k.i1((AbstractC4857h) obj) : AbstractC4860k.o1((String) obj)) + iQ1;
                i11++;
            }
            return iQ1;
        }
        E e10 = (E) list;
        while (i11 < size) {
            Object objC = e10.C(i11);
            iQ1 = (objC instanceof AbstractC4857h ? AbstractC4860k.i1((AbstractC4857h) objC) : AbstractC4860k.o1((String) objC)) + iQ1;
            i11++;
        }
        return iQ1;
    }

    public static int s(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4860k.q1(i10) * size) + t(list);
    }

    public static int t(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4872x)) {
            int iT1 = 0;
            while (i10 < size) {
                iT1 += AbstractC4860k.t1(list.get(i10).intValue());
                i10++;
            }
            return iT1;
        }
        C4872x c4872x = (C4872x) list;
        int iT2 = 0;
        while (i10 < size) {
            c4872x.f(i10);
            iT2 += AbstractC4860k.t1(c4872x.f55536b[i10]);
            i10++;
        }
        return iT2;
    }

    public static int u(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4860k.q1(i10) * size) + v(list);
    }

    public static int v(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G)) {
            int iU1 = 0;
            while (i10 < size) {
                iU1 += AbstractC4860k.u1(list.get(i10).longValue());
                i10++;
            }
            return iU1;
        }
        G g10 = (G) list;
        int iU2 = 0;
        while (i10 < size) {
            g10.f(i10);
            iU2 += AbstractC4860k.u1(g10.f55384b[i10]);
            i10++;
        }
        return iU2;
    }

    public static <UT, UB> UB w(int i10, List<Integer> list, C4873y.c cVar, UB ub2, l0<UT, UB> l0Var) {
        if (cVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!cVar.a()) {
                    ub2 = (UB) A(i10, iIntValue, ub2, l0Var);
                    it.remove();
                }
            }
            return ub2;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = list.get(i12);
            int iIntValue2 = num.intValue();
            if (cVar.a()) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub2 = (UB) A(i10, iIntValue2, ub2, l0Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub2;
    }

    public static l0<?, ?> x(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (l0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void y(AbstractC4865p abstractC4865p, AbstractC4871w abstractC4871w, AbstractC4871w abstractC4871w2) {
        C4867s c4867sC = abstractC4865p.c(abstractC4871w2);
        if (c4867sC.f55522a.isEmpty()) {
            return;
        }
        C4867s c4867sD = abstractC4865p.d(abstractC4871w);
        c4867sD.getClass();
        h0 h0Var = c4867sC.f55522a;
        if (h0Var.f55460b.size() > 0) {
            c4867sD.g(h0Var.c(0));
            throw null;
        }
        Iterator<Map.Entry<Object, Object>> it = h0Var.d().iterator();
        if (it.hasNext()) {
            c4867sD.g(it.next());
            throw null;
        }
    }

    public static boolean z(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
