package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f30664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0<?, ?> f30665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n0 f30666c;

    static {
        Class<?> cls;
        Class<?> cls2;
        c0 c0Var = c0.f30647c;
        l0<?, ?> l0Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f30664a = cls;
        try {
            c0 c0Var2 = c0.f30647c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                l0Var = (l0) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            }
        } catch (Throwable unused3) {
        }
        f30665b = l0Var;
        f30666c = new n0();
    }

    public static void A(int i10, List<Integer> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof C2850x;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = list.get(i11).intValue();
                    abstractC2838k.D(i10, (iIntValue >> 31) ^ (iIntValue << 1));
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int iE = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iE += AbstractC2838k.e(list.get(i12).intValue());
            }
            abstractC2838k.E(iE);
            while (i11 < list.size()) {
                int iIntValue2 = list.get(i11).intValue();
                abstractC2838k.E((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                i11++;
            }
            return;
        }
        C2850x c2850x = (C2850x) list;
        if (!z10) {
            while (i11 < c2850x.f30767c) {
                int iG = c2850x.g(i11);
                abstractC2838k.D(i10, (iG >> 31) ^ (iG << 1));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int iE2 = 0;
        for (int i13 = 0; i13 < c2850x.f30767c; i13++) {
            iE2 += AbstractC2838k.e(c2850x.g(i13));
        }
        abstractC2838k.E(iE2);
        while (i11 < c2850x.f30767c) {
            int iG2 = c2850x.g(i11);
            abstractC2838k.E((iG2 >> 31) ^ (iG2 << 1));
            i11++;
        }
    }

    public static void B(int i10, List<Long> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof H;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = list.get(i11).longValue();
                    abstractC2838k.F(i10, (jLongValue >> 63) ^ (jLongValue << 1));
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int iF = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iF += AbstractC2838k.f(list.get(i12).longValue());
            }
            abstractC2838k.E(iF);
            while (i11 < list.size()) {
                long jLongValue2 = list.get(i11).longValue();
                abstractC2838k.G((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                i11++;
            }
            return;
        }
        H h3 = (H) list;
        if (!z10) {
            while (i11 < h3.f30610c) {
                long jG = h3.g(i11);
                abstractC2838k.F(i10, (jG >> 63) ^ (jG << 1));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int iF2 = 0;
        for (int i13 = 0; i13 < h3.f30610c; i13++) {
            iF2 += AbstractC2838k.f(h3.g(i13));
        }
        abstractC2838k.E(iF2);
        while (i11 < h3.f30610c) {
            long jG2 = h3.g(i11);
            abstractC2838k.G((jG2 >> 63) ^ (jG2 << 1));
            i11++;
        }
    }

    public static void C(int i10, List<String> list, s0 s0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z10 = list instanceof D;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC2838k.A(i10, list.get(i11));
                i11++;
            }
            return;
        }
        D d10 = (D) list;
        while (i11 < list.size()) {
            Object objW = d10.w();
            if (objW instanceof String) {
                abstractC2838k.A(i10, (String) objW);
            } else {
                abstractC2838k.o(i10, (AbstractC2835h) objW);
            }
            i11++;
        }
    }

    public static void D(int i10, List<Integer> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof C2850x;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2838k.D(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += AbstractC2838k.i(list.get(i13).intValue());
            }
            abstractC2838k.E(i12);
            while (i11 < list.size()) {
                abstractC2838k.E(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2850x c2850x = (C2850x) list;
        if (!z10) {
            while (i11 < c2850x.f30767c) {
                abstractC2838k.D(i10, c2850x.g(i11));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2850x.f30767c; i15++) {
            i14 += AbstractC2838k.i(c2850x.g(i15));
        }
        abstractC2838k.E(i14);
        while (i11 < c2850x.f30767c) {
            abstractC2838k.E(c2850x.g(i11));
            i11++;
        }
    }

    public static void E(int i10, List<Long> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof H;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2838k.F(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int iJ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iJ += AbstractC2838k.j(list.get(i12).longValue());
            }
            abstractC2838k.E(iJ);
            while (i11 < list.size()) {
                abstractC2838k.G(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        H h3 = (H) list;
        if (!z10) {
            while (i11 < h3.f30610c) {
                abstractC2838k.F(i10, h3.g(i11));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int iJ2 = 0;
        for (int i13 = 0; i13 < h3.f30610c; i13++) {
            iJ2 += AbstractC2838k.j(h3.g(i13));
        }
        abstractC2838k.E(iJ2);
        while (i11 < h3.f30610c) {
            abstractC2838k.G(h3.g(i11));
            i11++;
        }
    }

    public static int a(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2850x)) {
            int iJ = 0;
            while (i10 < size) {
                iJ += AbstractC2838k.j(list.get(i10).intValue());
                i10++;
            }
            return iJ;
        }
        C2850x c2850x = (C2850x) list;
        int iJ2 = 0;
        while (i10 < size) {
            iJ2 += AbstractC2838k.j(c2850x.g(i10));
            i10++;
        }
        return iJ2;
    }

    public static int b(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2838k.h(i10) + 4) * size;
    }

    public static int c(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2838k.h(i10) + 8) * size;
    }

    public static int d(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2850x)) {
            int iJ = 0;
            while (i10 < size) {
                iJ += AbstractC2838k.j(list.get(i10).intValue());
                i10++;
            }
            return iJ;
        }
        C2850x c2850x = (C2850x) list;
        int iJ2 = 0;
        while (i10 < size) {
            iJ2 += AbstractC2838k.j(c2850x.g(i10));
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
        if (!(list instanceof H)) {
            int iJ = 0;
            while (i10 < size) {
                iJ += AbstractC2838k.j(list.get(i10).longValue());
                i10++;
            }
            return iJ;
        }
        H h3 = (H) list;
        int iJ2 = 0;
        while (i10 < size) {
            iJ2 += AbstractC2838k.j(h3.g(i10));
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
        if (!(list instanceof C2850x)) {
            int iE = 0;
            while (i10 < size) {
                iE += AbstractC2838k.e(list.get(i10).intValue());
                i10++;
            }
            return iE;
        }
        C2850x c2850x = (C2850x) list;
        int iE2 = 0;
        while (i10 < size) {
            iE2 += AbstractC2838k.e(c2850x.g(i10));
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
        if (!(list instanceof H)) {
            int iF = 0;
            while (i10 < size) {
                iF += AbstractC2838k.f(list.get(i10).longValue());
                i10++;
            }
            return iF;
        }
        H h3 = (H) list;
        int iF2 = 0;
        while (i10 < size) {
            iF2 += AbstractC2838k.f(h3.g(i10));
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
        if (!(list instanceof C2850x)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += AbstractC2838k.i(list.get(i10).intValue());
                i10++;
            }
            return i11;
        }
        C2850x c2850x = (C2850x) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += AbstractC2838k.i(c2850x.g(i10));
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
        if (!(list instanceof H)) {
            int iJ = 0;
            while (i10 < size) {
                iJ += AbstractC2838k.j(list.get(i10).longValue());
                i10++;
            }
            return iJ;
        }
        H h3 = (H) list;
        int iJ2 = 0;
        while (i10 < size) {
            iJ2 += AbstractC2838k.j(h3.g(i10));
            i10++;
        }
        return iJ2;
    }

    public static <UT, UB> UB j(Object obj, int i10, List<Integer> list, C2851y.b bVar, UB ub2, l0<UT, UB> l0Var) {
        if (bVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!bVar.a()) {
                    ub2 = (UB) m(obj, i10, iIntValue, ub2, l0Var);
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
            if (bVar.a()) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub2 = (UB) m(obj, i10, iIntValue2, ub2, l0Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub2;
    }

    public static <T, FT extends C2845s.b<FT>> void k(AbstractC2843p<FT> abstractC2843p, T t9, T t10) {
        C2845s<T> c2845sC = abstractC2843p.c(t10);
        if (c2845sC.f30753a.isEmpty()) {
            return;
        }
        C2845s<T> c2845sD = abstractC2843p.d(t9);
        c2845sD.getClass();
        h0 h0Var = c2845sC.f30753a;
        if (h0Var.f30692a.size() > 0) {
            c2845sD.i(h0Var.c(0));
            throw null;
        }
        Iterator<T> it = h0Var.d().iterator();
        if (it.hasNext()) {
            c2845sD.i((Map.Entry) it.next());
            throw null;
        }
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static <UT, UB> UB m(Object obj, int i10, int i11, UB ub2, l0<UT, UB> l0Var) {
        if (ub2 == null) {
            ub2 = (UB) l0Var.f(obj);
        }
        l0Var.e(i10, i11, ub2);
        return ub2;
    }

    public static void n(int i10, List<Boolean> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof C2832e;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2838k.m(i10, list.get(i11).booleanValue());
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2838k.f30715b;
                i12++;
            }
            abstractC2838k.E(i12);
            while (i11 < list.size()) {
                abstractC2838k.l(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C2832e c2832e = (C2832e) list;
        if (!z10) {
            while (i11 < c2832e.f30656c) {
                c2832e.f(i11);
                abstractC2838k.m(i10, c2832e.f30655b[i11]);
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2832e.f30656c; i15++) {
            c2832e.f(i15);
            boolean z12 = c2832e.f30655b[i15];
            Logger logger2 = AbstractC2838k.f30715b;
            i14++;
        }
        abstractC2838k.E(i14);
        while (i11 < c2832e.f30656c) {
            c2832e.f(i11);
            abstractC2838k.l(c2832e.f30655b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public static void o(int i10, List<AbstractC2835h> list, s0 s0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c2839l.f30725a.o(i10, list.get(i11));
        }
    }

    public static void p(int i10, List<Double> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof C2840m;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    double dDoubleValue = list.get(i11).doubleValue();
                    abstractC2838k.getClass();
                    abstractC2838k.s(i10, Double.doubleToRawLongBits(dDoubleValue));
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2838k.f30715b;
                i12 += 8;
            }
            abstractC2838k.E(i12);
            while (i11 < list.size()) {
                abstractC2838k.t(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
                i11++;
            }
            return;
        }
        C2840m c2840m = (C2840m) list;
        if (!z10) {
            while (i11 < c2840m.f30727c) {
                c2840m.f(i11);
                double d10 = c2840m.f30726b[i11];
                abstractC2838k.getClass();
                abstractC2838k.s(i10, Double.doubleToRawLongBits(d10));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2840m.f30727c; i15++) {
            c2840m.f(i15);
            double d11 = c2840m.f30726b[i15];
            Logger logger2 = AbstractC2838k.f30715b;
            i14 += 8;
        }
        abstractC2838k.E(i14);
        while (i11 < c2840m.f30727c) {
            c2840m.f(i11);
            abstractC2838k.t(Double.doubleToRawLongBits(c2840m.f30726b[i11]));
            i11++;
        }
    }

    public static void q(int i10, List<Integer> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof C2850x;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2838k.u(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int iJ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iJ += AbstractC2838k.j(list.get(i12).intValue());
            }
            abstractC2838k.E(iJ);
            while (i11 < list.size()) {
                abstractC2838k.v(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2850x c2850x = (C2850x) list;
        if (!z10) {
            while (i11 < c2850x.f30767c) {
                abstractC2838k.u(i10, c2850x.g(i11));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int iJ2 = 0;
        for (int i13 = 0; i13 < c2850x.f30767c; i13++) {
            iJ2 += AbstractC2838k.j(c2850x.g(i13));
        }
        abstractC2838k.E(iJ2);
        while (i11 < c2850x.f30767c) {
            abstractC2838k.v(c2850x.g(i11));
            i11++;
        }
    }

    public static void r(int i10, List<Integer> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof C2850x;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2838k.q(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2838k.f30715b;
                i12 += 4;
            }
            abstractC2838k.E(i12);
            while (i11 < list.size()) {
                abstractC2838k.r(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2850x c2850x = (C2850x) list;
        if (!z10) {
            while (i11 < c2850x.f30767c) {
                abstractC2838k.q(i10, c2850x.g(i11));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2850x.f30767c; i15++) {
            c2850x.g(i15);
            Logger logger2 = AbstractC2838k.f30715b;
            i14 += 4;
        }
        abstractC2838k.E(i14);
        while (i11 < c2850x.f30767c) {
            abstractC2838k.r(c2850x.g(i11));
            i11++;
        }
    }

    public static void s(int i10, List<Long> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof H;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2838k.s(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2838k.f30715b;
                i12 += 8;
            }
            abstractC2838k.E(i12);
            while (i11 < list.size()) {
                abstractC2838k.t(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        H h3 = (H) list;
        if (!z10) {
            while (i11 < h3.f30610c) {
                abstractC2838k.s(i10, h3.g(i11));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < h3.f30610c; i15++) {
            h3.g(i15);
            Logger logger2 = AbstractC2838k.f30715b;
            i14 += 8;
        }
        abstractC2838k.E(i14);
        while (i11 < h3.f30610c) {
            abstractC2838k.t(h3.g(i11));
            i11++;
        }
    }

    public static void t(int i10, List<Float> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof C2847u;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    float fFloatValue = list.get(i11).floatValue();
                    abstractC2838k.getClass();
                    abstractC2838k.q(i10, Float.floatToRawIntBits(fFloatValue));
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2838k.f30715b;
                i12 += 4;
            }
            abstractC2838k.E(i12);
            while (i11 < list.size()) {
                abstractC2838k.r(Float.floatToRawIntBits(list.get(i11).floatValue()));
                i11++;
            }
            return;
        }
        C2847u c2847u = (C2847u) list;
        if (!z10) {
            while (i11 < c2847u.f30762c) {
                c2847u.f(i11);
                float f10 = c2847u.f30761b[i11];
                abstractC2838k.getClass();
                abstractC2838k.q(i10, Float.floatToRawIntBits(f10));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2847u.f30762c; i15++) {
            c2847u.f(i15);
            float f11 = c2847u.f30761b[i15];
            Logger logger2 = AbstractC2838k.f30715b;
            i14 += 4;
        }
        abstractC2838k.E(i14);
        while (i11 < c2847u.f30762c) {
            c2847u.f(i11);
            abstractC2838k.r(Float.floatToRawIntBits(c2847u.f30761b[i11]));
            i11++;
        }
    }

    public static void u(int i10, List<?> list, s0 s0Var, f0 f0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c2839l.b(i10, list.get(i11), f0Var);
        }
    }

    public static void v(int i10, List<Integer> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof C2850x;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2838k.u(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int iJ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iJ += AbstractC2838k.j(list.get(i12).intValue());
            }
            abstractC2838k.E(iJ);
            while (i11 < list.size()) {
                abstractC2838k.v(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2850x c2850x = (C2850x) list;
        if (!z10) {
            while (i11 < c2850x.f30767c) {
                abstractC2838k.u(i10, c2850x.g(i11));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int iJ2 = 0;
        for (int i13 = 0; i13 < c2850x.f30767c; i13++) {
            iJ2 += AbstractC2838k.j(c2850x.g(i13));
        }
        abstractC2838k.E(iJ2);
        while (i11 < c2850x.f30767c) {
            abstractC2838k.v(c2850x.g(i11));
            i11++;
        }
    }

    public static void w(int i10, List<Long> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof H;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2838k.F(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int iJ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iJ += AbstractC2838k.j(list.get(i12).longValue());
            }
            abstractC2838k.E(iJ);
            while (i11 < list.size()) {
                abstractC2838k.G(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        H h3 = (H) list;
        if (!z10) {
            while (i11 < h3.f30610c) {
                abstractC2838k.F(i10, h3.g(i11));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int iJ2 = 0;
        for (int i13 = 0; i13 < h3.f30610c; i13++) {
            iJ2 += AbstractC2838k.j(h3.g(i13));
        }
        abstractC2838k.E(iJ2);
        while (i11 < h3.f30610c) {
            abstractC2838k.G(h3.g(i11));
            i11++;
        }
    }

    public static void x(int i10, List<?> list, s0 s0Var, f0 f0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c2839l.f30725a.w(i10, (Q) list.get(i11), f0Var);
        }
    }

    public static void y(int i10, List<Integer> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof C2850x;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2838k.q(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2838k.f30715b;
                i12 += 4;
            }
            abstractC2838k.E(i12);
            while (i11 < list.size()) {
                abstractC2838k.r(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2850x c2850x = (C2850x) list;
        if (!z10) {
            while (i11 < c2850x.f30767c) {
                abstractC2838k.q(i10, c2850x.g(i11));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2850x.f30767c; i15++) {
            c2850x.g(i15);
            Logger logger2 = AbstractC2838k.f30715b;
            i14 += 4;
        }
        abstractC2838k.E(i14);
        while (i11 < c2850x.f30767c) {
            abstractC2838k.r(c2850x.g(i11));
            i11++;
        }
    }

    public static void z(int i10, List<Long> list, s0 s0Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        boolean z11 = list instanceof H;
        AbstractC2838k abstractC2838k = c2839l.f30725a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2838k.s(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC2838k.C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2838k.f30715b;
                i12 += 8;
            }
            abstractC2838k.E(i12);
            while (i11 < list.size()) {
                abstractC2838k.t(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        H h3 = (H) list;
        if (!z10) {
            while (i11 < h3.f30610c) {
                abstractC2838k.s(i10, h3.g(i11));
                i11++;
            }
            return;
        }
        abstractC2838k.C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < h3.f30610c; i15++) {
            h3.g(i15);
            Logger logger2 = AbstractC2838k.f30715b;
            i14 += 8;
        }
        abstractC2838k.E(i14);
        while (i11 < h3.f30610c) {
            abstractC2838k.t(h3.g(i11));
            i11++;
        }
    }
}
