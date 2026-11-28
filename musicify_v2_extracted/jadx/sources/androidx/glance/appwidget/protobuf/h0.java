package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f31285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m0<?, ?> f31286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o0 f31287c;

    static {
        Class<?> cls;
        Class<?> cls2;
        d0 d0Var = d0.f31265c;
        m0<?, ?> m0Var = null;
        try {
            cls = Class.forName("androidx.glance.appwidget.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f31285a = cls;
        try {
            d0 d0Var2 = d0.f31265c;
            try {
                cls2 = Class.forName("androidx.glance.appwidget.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                m0Var = (m0) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            }
        } catch (Throwable unused3) {
        }
        f31286b = m0Var;
        f31287c = new o0();
    }

    public static void A(int i10, List<Integer> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof C2901y;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = list.get(i11).intValue();
                    abstractC2889l.z(i10, (iIntValue >> 31) ^ (iIntValue << 1));
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int iE = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iE += AbstractC2889l.e(list.get(i12).intValue());
            }
            abstractC2889l.A(iE);
            while (i11 < list.size()) {
                int iIntValue2 = list.get(i11).intValue();
                abstractC2889l.A((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                i11++;
            }
            return;
        }
        C2901y c2901y = (C2901y) list;
        if (!z10) {
            while (i11 < c2901y.f31388c) {
                int iG = c2901y.g(i11);
                abstractC2889l.z(i10, (iG >> 31) ^ (iG << 1));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int iE2 = 0;
        for (int i13 = 0; i13 < c2901y.f31388c; i13++) {
            iE2 += AbstractC2889l.e(c2901y.g(i13));
        }
        abstractC2889l.A(iE2);
        while (i11 < c2901y.f31388c) {
            int iG2 = c2901y.g(i11);
            abstractC2889l.A((iG2 >> 31) ^ (iG2 << 1));
            i11++;
        }
    }

    public static void B(int i10, List<Long> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof I;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = list.get(i11).longValue();
                    abstractC2889l.B(i10, (jLongValue >> 63) ^ (jLongValue << 1));
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int iF = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iF += AbstractC2889l.f(list.get(i12).longValue());
            }
            abstractC2889l.A(iF);
            while (i11 < list.size()) {
                long jLongValue2 = list.get(i11).longValue();
                abstractC2889l.C((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                i11++;
            }
            return;
        }
        I i13 = (I) list;
        if (!z10) {
            while (i11 < i13.f31230c) {
                long jG = i13.g(i11);
                abstractC2889l.B(i10, (jG >> 63) ^ (jG << 1));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int iF2 = 0;
        for (int i14 = 0; i14 < i13.f31230c; i14++) {
            iF2 += AbstractC2889l.f(i13.g(i14));
        }
        abstractC2889l.A(iF2);
        while (i11 < i13.f31230c) {
            long jG2 = i13.g(i11);
            abstractC2889l.C((jG2 >> 63) ^ (jG2 << 1));
            i11++;
        }
    }

    public static void C(int i10, List<String> list, t0 t0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z10 = list instanceof E;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC2889l.x(i10, list.get(i11));
                i11++;
            }
            return;
        }
        E e10 = (E) list;
        while (i11 < list.size()) {
            Object objW = e10.w();
            if (objW instanceof String) {
                abstractC2889l.x(i10, (String) objW);
            } else {
                abstractC2889l.n(i10, (AbstractC2886i) objW);
            }
            i11++;
        }
    }

    public static void D(int i10, List<Integer> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof C2901y;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2889l.z(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += AbstractC2889l.i(list.get(i13).intValue());
            }
            abstractC2889l.A(i12);
            while (i11 < list.size()) {
                abstractC2889l.A(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2901y c2901y = (C2901y) list;
        if (!z10) {
            while (i11 < c2901y.f31388c) {
                abstractC2889l.z(i10, c2901y.g(i11));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2901y.f31388c; i15++) {
            i14 += AbstractC2889l.i(c2901y.g(i15));
        }
        abstractC2889l.A(i14);
        while (i11 < c2901y.f31388c) {
            abstractC2889l.A(c2901y.g(i11));
            i11++;
        }
    }

    public static void E(int i10, List<Long> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof I;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2889l.B(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int iJ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iJ += AbstractC2889l.j(list.get(i12).longValue());
            }
            abstractC2889l.A(iJ);
            while (i11 < list.size()) {
                abstractC2889l.C(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        I i13 = (I) list;
        if (!z10) {
            while (i11 < i13.f31230c) {
                abstractC2889l.B(i10, i13.g(i11));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int iJ2 = 0;
        for (int i14 = 0; i14 < i13.f31230c; i14++) {
            iJ2 += AbstractC2889l.j(i13.g(i14));
        }
        abstractC2889l.A(iJ2);
        while (i11 < i13.f31230c) {
            abstractC2889l.C(i13.g(i11));
            i11++;
        }
    }

    public static int a(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2901y)) {
            int iJ = 0;
            while (i10 < size) {
                iJ += AbstractC2889l.j(list.get(i10).intValue());
                i10++;
            }
            return iJ;
        }
        C2901y c2901y = (C2901y) list;
        int iJ2 = 0;
        while (i10 < size) {
            iJ2 += AbstractC2889l.j(c2901y.g(i10));
            i10++;
        }
        return iJ2;
    }

    public static int b(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2889l.h(i10) + 4) * size;
    }

    public static int c(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2889l.h(i10) + 8) * size;
    }

    public static int d(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2901y)) {
            int iJ = 0;
            while (i10 < size) {
                iJ += AbstractC2889l.j(list.get(i10).intValue());
                i10++;
            }
            return iJ;
        }
        C2901y c2901y = (C2901y) list;
        int iJ2 = 0;
        while (i10 < size) {
            iJ2 += AbstractC2889l.j(c2901y.g(i10));
            i10++;
        }
        return iJ2;
    }

    public static int e(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof I)) {
            int iJ = 0;
            while (i10 < size) {
                iJ += AbstractC2889l.j(list.get(i10).longValue());
                i10++;
            }
            return iJ;
        }
        I i11 = (I) list;
        int iJ2 = 0;
        while (i10 < size) {
            iJ2 += AbstractC2889l.j(i11.g(i10));
            i10++;
        }
        return iJ2;
    }

    public static int f(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2901y)) {
            int iE = 0;
            while (i10 < size) {
                iE += AbstractC2889l.e(list.get(i10).intValue());
                i10++;
            }
            return iE;
        }
        C2901y c2901y = (C2901y) list;
        int iE2 = 0;
        while (i10 < size) {
            iE2 += AbstractC2889l.e(c2901y.g(i10));
            i10++;
        }
        return iE2;
    }

    public static int g(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof I)) {
            int iF = 0;
            while (i10 < size) {
                iF += AbstractC2889l.f(list.get(i10).longValue());
                i10++;
            }
            return iF;
        }
        I i11 = (I) list;
        int iF2 = 0;
        while (i10 < size) {
            iF2 += AbstractC2889l.f(i11.g(i10));
            i10++;
        }
        return iF2;
    }

    public static int h(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2901y)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2889l.i(list.get(i10).intValue());
                i10++;
            }
            return i11;
        }
        C2901y c2901y = (C2901y) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2889l.i(c2901y.g(i10));
            i10++;
        }
        return i12;
    }

    public static int i(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof I)) {
            int iJ = 0;
            while (i10 < size) {
                iJ += AbstractC2889l.j(list.get(i10).longValue());
                i10++;
            }
            return iJ;
        }
        I i11 = (I) list;
        int iJ2 = 0;
        while (i10 < size) {
            iJ2 += AbstractC2889l.j(i11.g(i10));
            i10++;
        }
        return iJ2;
    }

    public static <UT, UB> UB j(Object obj, int i10, List<Integer> list, C2902z.c cVar, UB ub2, m0<UT, UB> m0Var) {
        if (cVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!cVar.a()) {
                    ub2 = (UB) m(obj, i10, iIntValue, ub2, m0Var);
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
                ub2 = (UB) m(obj, i10, iIntValue2, ub2, m0Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub2;
    }

    public static <T, FT extends C2896t.b<FT>> void k(AbstractC2894q<FT> abstractC2894q, T t9, T t10) {
        C2896t<T> c2896tC = abstractC2894q.c(t10);
        if (c2896tC.f31373a.isEmpty()) {
            return;
        }
        C2896t<T> c2896tD = abstractC2894q.d(t9);
        c2896tD.getClass();
        i0 i0Var = c2896tC.f31373a;
        if (i0Var.f31313a.size() > 0) {
            c2896tD.h(i0Var.c(0));
            throw null;
        }
        Iterator<T> it = i0Var.d().iterator();
        if (it.hasNext()) {
            c2896tD.h((Map.Entry) it.next());
            throw null;
        }
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static <UT, UB> UB m(Object obj, int i10, int i11, UB ub2, m0<UT, UB> m0Var) {
        if (ub2 == null) {
            ub2 = (UB) m0Var.f(obj);
        }
        m0Var.e(i10, i11, ub2);
        return ub2;
    }

    public static void n(int i10, List<Boolean> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof C2883f;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2889l.m(i10, list.get(i11).booleanValue());
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2889l.f31335b;
                i12++;
            }
            abstractC2889l.A(i12);
            while (i11 < list.size()) {
                abstractC2889l.l(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C2883f c2883f = (C2883f) list;
        if (!z10) {
            while (i11 < c2883f.f31277c) {
                c2883f.f(i11);
                abstractC2889l.m(i10, c2883f.f31276b[i11]);
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2883f.f31277c; i15++) {
            c2883f.f(i15);
            boolean z12 = c2883f.f31276b[i15];
            Logger logger2 = AbstractC2889l.f31335b;
            i14++;
        }
        abstractC2889l.A(i14);
        while (i11 < c2883f.f31277c) {
            c2883f.f(i11);
            abstractC2889l.l(c2883f.f31276b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public static void o(int i10, List<AbstractC2886i> list, t0 t0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c2890m.f31345a.n(i10, list.get(i11));
        }
    }

    public static void p(int i10, List<Double> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof C2891n;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    double dDoubleValue = list.get(i11).doubleValue();
                    abstractC2889l.getClass();
                    abstractC2889l.q(i10, Double.doubleToRawLongBits(dDoubleValue));
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2889l.f31335b;
                i12 += 8;
            }
            abstractC2889l.A(i12);
            while (i11 < list.size()) {
                abstractC2889l.r(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
                i11++;
            }
            return;
        }
        C2891n c2891n = (C2891n) list;
        if (!z10) {
            while (i11 < c2891n.f31347c) {
                c2891n.f(i11);
                double d10 = c2891n.f31346b[i11];
                abstractC2889l.getClass();
                abstractC2889l.q(i10, Double.doubleToRawLongBits(d10));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2891n.f31347c; i15++) {
            c2891n.f(i15);
            double d11 = c2891n.f31346b[i15];
            Logger logger2 = AbstractC2889l.f31335b;
            i14 += 8;
        }
        abstractC2889l.A(i14);
        while (i11 < c2891n.f31347c) {
            c2891n.f(i11);
            abstractC2889l.r(Double.doubleToRawLongBits(c2891n.f31346b[i11]));
            i11++;
        }
    }

    public static void q(int i10, List<Integer> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof C2901y;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2889l.s(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int iJ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iJ += AbstractC2889l.j(list.get(i12).intValue());
            }
            abstractC2889l.A(iJ);
            while (i11 < list.size()) {
                abstractC2889l.t(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2901y c2901y = (C2901y) list;
        if (!z10) {
            while (i11 < c2901y.f31388c) {
                abstractC2889l.s(i10, c2901y.g(i11));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int iJ2 = 0;
        for (int i13 = 0; i13 < c2901y.f31388c; i13++) {
            iJ2 += AbstractC2889l.j(c2901y.g(i13));
        }
        abstractC2889l.A(iJ2);
        while (i11 < c2901y.f31388c) {
            abstractC2889l.t(c2901y.g(i11));
            i11++;
        }
    }

    public static void r(int i10, List<Integer> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof C2901y;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2889l.o(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2889l.f31335b;
                i12 += 4;
            }
            abstractC2889l.A(i12);
            while (i11 < list.size()) {
                abstractC2889l.p(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2901y c2901y = (C2901y) list;
        if (!z10) {
            while (i11 < c2901y.f31388c) {
                abstractC2889l.o(i10, c2901y.g(i11));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2901y.f31388c; i15++) {
            c2901y.g(i15);
            Logger logger2 = AbstractC2889l.f31335b;
            i14 += 4;
        }
        abstractC2889l.A(i14);
        while (i11 < c2901y.f31388c) {
            abstractC2889l.p(c2901y.g(i11));
            i11++;
        }
    }

    public static void s(int i10, List<Long> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof I;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2889l.q(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2889l.f31335b;
                i12 += 8;
            }
            abstractC2889l.A(i12);
            while (i11 < list.size()) {
                abstractC2889l.r(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        I i14 = (I) list;
        if (!z10) {
            while (i11 < i14.f31230c) {
                abstractC2889l.q(i10, i14.g(i11));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < i14.f31230c; i16++) {
            i14.g(i16);
            Logger logger2 = AbstractC2889l.f31335b;
            i15 += 8;
        }
        abstractC2889l.A(i15);
        while (i11 < i14.f31230c) {
            abstractC2889l.r(i14.g(i11));
            i11++;
        }
    }

    public static void t(int i10, List<Float> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof C2898v;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    float fFloatValue = list.get(i11).floatValue();
                    abstractC2889l.getClass();
                    abstractC2889l.o(i10, Float.floatToRawIntBits(fFloatValue));
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2889l.f31335b;
                i12 += 4;
            }
            abstractC2889l.A(i12);
            while (i11 < list.size()) {
                abstractC2889l.p(Float.floatToRawIntBits(list.get(i11).floatValue()));
                i11++;
            }
            return;
        }
        C2898v c2898v = (C2898v) list;
        if (!z10) {
            while (i11 < c2898v.f31382c) {
                c2898v.f(i11);
                float f10 = c2898v.f31381b[i11];
                abstractC2889l.getClass();
                abstractC2889l.o(i10, Float.floatToRawIntBits(f10));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2898v.f31382c; i15++) {
            c2898v.f(i15);
            float f11 = c2898v.f31381b[i15];
            Logger logger2 = AbstractC2889l.f31335b;
            i14 += 4;
        }
        abstractC2889l.A(i14);
        while (i11 < c2898v.f31382c) {
            c2898v.f(i11);
            abstractC2889l.p(Float.floatToRawIntBits(c2898v.f31381b[i11]));
            i11++;
        }
    }

    public static void u(int i10, List<?> list, t0 t0Var, g0 g0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c2890m.b(i10, list.get(i11), g0Var);
        }
    }

    public static void v(int i10, List<Integer> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof C2901y;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2889l.s(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int iJ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iJ += AbstractC2889l.j(list.get(i12).intValue());
            }
            abstractC2889l.A(iJ);
            while (i11 < list.size()) {
                abstractC2889l.t(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2901y c2901y = (C2901y) list;
        if (!z10) {
            while (i11 < c2901y.f31388c) {
                abstractC2889l.s(i10, c2901y.g(i11));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int iJ2 = 0;
        for (int i13 = 0; i13 < c2901y.f31388c; i13++) {
            iJ2 += AbstractC2889l.j(c2901y.g(i13));
        }
        abstractC2889l.A(iJ2);
        while (i11 < c2901y.f31388c) {
            abstractC2889l.t(c2901y.g(i11));
            i11++;
        }
    }

    public static void w(int i10, List<Long> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof I;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2889l.B(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int iJ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iJ += AbstractC2889l.j(list.get(i12).longValue());
            }
            abstractC2889l.A(iJ);
            while (i11 < list.size()) {
                abstractC2889l.C(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        I i13 = (I) list;
        if (!z10) {
            while (i11 < i13.f31230c) {
                abstractC2889l.B(i10, i13.g(i11));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int iJ2 = 0;
        for (int i14 = 0; i14 < i13.f31230c; i14++) {
            iJ2 += AbstractC2889l.j(i13.g(i14));
        }
        abstractC2889l.A(iJ2);
        while (i11 < i13.f31230c) {
            abstractC2889l.C(i13.g(i11));
            i11++;
        }
    }

    public static void x(int i10, List<?> list, t0 t0Var, g0 g0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c2890m.f31345a.u(i10, (S) list.get(i11), g0Var);
        }
    }

    public static void y(int i10, List<Integer> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof C2901y;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2889l.o(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2889l.f31335b;
                i12 += 4;
            }
            abstractC2889l.A(i12);
            while (i11 < list.size()) {
                abstractC2889l.p(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2901y c2901y = (C2901y) list;
        if (!z10) {
            while (i11 < c2901y.f31388c) {
                abstractC2889l.o(i10, c2901y.g(i11));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2901y.f31388c; i15++) {
            c2901y.g(i15);
            Logger logger2 = AbstractC2889l.f31335b;
            i14 += 4;
        }
        abstractC2889l.A(i14);
        while (i11 < c2901y.f31388c) {
            abstractC2889l.p(c2901y.g(i11));
            i11++;
        }
    }

    public static void z(int i10, List<Long> list, t0 t0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        boolean z11 = list instanceof I;
        AbstractC2889l abstractC2889l = c2890m.f31345a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2889l.q(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC2889l.y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2889l.f31335b;
                i12 += 8;
            }
            abstractC2889l.A(i12);
            while (i11 < list.size()) {
                abstractC2889l.r(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        I i14 = (I) list;
        if (!z10) {
            while (i11 < i14.f31230c) {
                abstractC2889l.q(i10, i14.g(i11));
                i11++;
            }
            return;
        }
        abstractC2889l.y(i10, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < i14.f31230c; i16++) {
            i14.g(i16);
            Logger logger2 = AbstractC2889l.f31335b;
            i15 += 8;
        }
        abstractC2889l.A(i15);
        while (i11 < i14.f31230c) {
            abstractC2889l.r(i14.g(i11));
            i11++;
        }
    }
}
