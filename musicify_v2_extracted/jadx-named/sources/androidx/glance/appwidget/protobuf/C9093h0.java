package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9093h0 {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f31749a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC9103m0<?, ?> f31750b;

    /* JADX INFO: renamed from: c */
    public static final C9107o0 f31751c;

    static {
        Class<?> cls;
        Class<?> cls2;
        C9085d0 c9085d0 = C9085d0.f31729c;
        AbstractC9103m0<?, ?> abstractC9103m0 = null;
        try {
            cls = Class.forName("androidx.glance.appwidget.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f31749a = cls;
        try {
            C9085d0 c9085d1 = C9085d0.f31729c;
            try {
                cls2 = Class.forName("androidx.glance.appwidget.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                abstractC9103m0 = (AbstractC9103m0) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            }
        } catch (Throwable unused3) {
        }
        f31750b = abstractC9103m0;
        f31751c = new C9107o0();
    }

    /* JADX INFO: renamed from: A */
    public static void m12493A(int i10, List<Integer> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9122y;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = list.get(i11).intValue();
                    abstractC9100l.mo12642z(i10, (iIntValue >> 31) ^ (iIntValue << 1));
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int iM12618e = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM12618e += AbstractC9100l.m12618e(list.get(i12).intValue());
            }
            abstractC9100l.mo12624A(iM12618e);
            while (i11 < list.size()) {
                int iIntValue2 = list.get(i11).intValue();
                abstractC9100l.mo12624A((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                i11++;
            }
            return;
        }
        C9122y c9122y = (C9122y) list;
        if (!z10) {
            while (i11 < c9122y.f31853c) {
                int iM12763g = c9122y.m12763g(i11);
                abstractC9100l.mo12642z(i10, (iM12763g >> 31) ^ (iM12763g << 1));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int iM12618e2 = 0;
        for (int i13 = 0; i13 < c9122y.f31853c; i13++) {
            iM12618e2 += AbstractC9100l.m12618e(c9122y.m12763g(i13));
        }
        abstractC9100l.mo12624A(iM12618e2);
        while (i11 < c9122y.f31853c) {
            int iM12763g2 = c9122y.m12763g(i11);
            abstractC9100l.mo12624A((iM12763g2 >> 31) ^ (iM12763g2 << 1));
            i11++;
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m12494B(int i10, List<Long> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9061I;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = list.get(i11).longValue();
                    abstractC9100l.mo12625B(i10, (jLongValue >> 63) ^ (jLongValue << 1));
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int iM12619f = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM12619f += AbstractC9100l.m12619f(list.get(i12).longValue());
            }
            abstractC9100l.mo12624A(iM12619f);
            while (i11 < list.size()) {
                long jLongValue2 = list.get(i11).longValue();
                abstractC9100l.mo12626C((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                i11++;
            }
            return;
        }
        C9061I c9061i = (C9061I) list;
        if (!z10) {
            while (i11 < c9061i.f31693c) {
                long jM12393g = c9061i.m12393g(i11);
                abstractC9100l.mo12625B(i10, (jM12393g >> 63) ^ (jM12393g << 1));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int iM12619f2 = 0;
        for (int i13 = 0; i13 < c9061i.f31693c; i13++) {
            iM12619f2 += AbstractC9100l.m12619f(c9061i.m12393g(i13));
        }
        abstractC9100l.mo12624A(iM12619f2);
        while (i11 < c9061i.f31693c) {
            long jM12393g2 = c9061i.m12393g(i11);
            abstractC9100l.mo12626C((jM12393g2 >> 63) ^ (jM12393g2 << 1));
            i11++;
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m12495C(int i10, List<String> list, InterfaceC9117t0 interfaceC9117t0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z10 = list instanceof InterfaceC9057E;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC9100l.mo12640x(i10, list.get(i11));
                i11++;
            }
            return;
        }
        InterfaceC9057E interfaceC9057E = (InterfaceC9057E) list;
        while (i11 < list.size()) {
            Object objM12386w = interfaceC9057E.m12386w();
            if (objM12386w instanceof String) {
                abstractC9100l.mo12640x(i10, (String) objM12386w);
            } else {
                abstractC9100l.mo12630n(i10, (AbstractC9094i) objM12386w);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m12496D(int i10, List<Integer> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9122y;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC9100l.mo12642z(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int iM12622i = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM12622i += AbstractC9100l.m12622i(list.get(i12).intValue());
            }
            abstractC9100l.mo12624A(iM12622i);
            while (i11 < list.size()) {
                abstractC9100l.mo12624A(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C9122y c9122y = (C9122y) list;
        if (!z10) {
            while (i11 < c9122y.f31853c) {
                abstractC9100l.mo12642z(i10, c9122y.m12763g(i11));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int iM12622i2 = 0;
        for (int i13 = 0; i13 < c9122y.f31853c; i13++) {
            iM12622i2 += AbstractC9100l.m12622i(c9122y.m12763g(i13));
        }
        abstractC9100l.mo12624A(iM12622i2);
        while (i11 < c9122y.f31853c) {
            abstractC9100l.mo12624A(c9122y.m12763g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m12497E(int i10, List<Long> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9061I;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC9100l.mo12625B(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int iM12623j = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM12623j += AbstractC9100l.m12623j(list.get(i12).longValue());
            }
            abstractC9100l.mo12624A(iM12623j);
            while (i11 < list.size()) {
                abstractC9100l.mo12626C(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        C9061I c9061i = (C9061I) list;
        if (!z10) {
            while (i11 < c9061i.f31693c) {
                abstractC9100l.mo12625B(i10, c9061i.m12393g(i11));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int iM12623j2 = 0;
        for (int i13 = 0; i13 < c9061i.f31693c; i13++) {
            iM12623j2 += AbstractC9100l.m12623j(c9061i.m12393g(i13));
        }
        abstractC9100l.mo12624A(iM12623j2);
        while (i11 < c9061i.f31693c) {
            abstractC9100l.mo12626C(c9061i.m12393g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m12498a(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9122y)) {
            int iM12623j = 0;
            while (i10 < size) {
                iM12623j += AbstractC9100l.m12623j(list.get(i10).intValue());
                i10++;
            }
            return iM12623j;
        }
        C9122y c9122y = (C9122y) list;
        int iM12623j2 = 0;
        while (i10 < size) {
            iM12623j2 += AbstractC9100l.m12623j(c9122y.m12763g(i10));
            i10++;
        }
        return iM12623j2;
    }

    /* JADX INFO: renamed from: b */
    public static int m12499b(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC9100l.m12621h(i10) + 4) * size;
    }

    /* JADX INFO: renamed from: c */
    public static int m12500c(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC9100l.m12621h(i10) + 8) * size;
    }

    /* JADX INFO: renamed from: d */
    public static int m12501d(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9122y)) {
            int iM12623j = 0;
            while (i10 < size) {
                iM12623j += AbstractC9100l.m12623j(list.get(i10).intValue());
                i10++;
            }
            return iM12623j;
        }
        C9122y c9122y = (C9122y) list;
        int iM12623j2 = 0;
        while (i10 < size) {
            iM12623j2 += AbstractC9100l.m12623j(c9122y.m12763g(i10));
            i10++;
        }
        return iM12623j2;
    }

    /* JADX INFO: renamed from: e */
    public static int m12502e(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9061I)) {
            int iM12623j = 0;
            while (i10 < size) {
                iM12623j += AbstractC9100l.m12623j(list.get(i10).longValue());
                i10++;
            }
            return iM12623j;
        }
        C9061I c9061i = (C9061I) list;
        int iM12623j2 = 0;
        while (i10 < size) {
            iM12623j2 += AbstractC9100l.m12623j(c9061i.m12393g(i10));
            i10++;
        }
        return iM12623j2;
    }

    /* JADX INFO: renamed from: f */
    public static int m12503f(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9122y)) {
            int iM12618e = 0;
            while (i10 < size) {
                iM12618e += AbstractC9100l.m12618e(list.get(i10).intValue());
                i10++;
            }
            return iM12618e;
        }
        C9122y c9122y = (C9122y) list;
        int iM12618e2 = 0;
        while (i10 < size) {
            iM12618e2 += AbstractC9100l.m12618e(c9122y.m12763g(i10));
            i10++;
        }
        return iM12618e2;
    }

    /* JADX INFO: renamed from: g */
    public static int m12504g(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9061I)) {
            int iM12619f = 0;
            while (i10 < size) {
                iM12619f += AbstractC9100l.m12619f(list.get(i10).longValue());
                i10++;
            }
            return iM12619f;
        }
        C9061I c9061i = (C9061I) list;
        int iM12619f2 = 0;
        while (i10 < size) {
            iM12619f2 += AbstractC9100l.m12619f(c9061i.m12393g(i10));
            i10++;
        }
        return iM12619f2;
    }

    /* JADX INFO: renamed from: h */
    public static int m12505h(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9122y)) {
            int iM12622i = 0;
            while (i10 < size) {
                iM12622i += AbstractC9100l.m12622i(list.get(i10).intValue());
                i10++;
            }
            return iM12622i;
        }
        C9122y c9122y = (C9122y) list;
        int iM12622i2 = 0;
        while (i10 < size) {
            iM12622i2 += AbstractC9100l.m12622i(c9122y.m12763g(i10));
            i10++;
        }
        return iM12622i2;
    }

    /* JADX INFO: renamed from: i */
    public static int m12506i(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C9061I)) {
            int iM12623j = 0;
            while (i10 < size) {
                iM12623j += AbstractC9100l.m12623j(list.get(i10).longValue());
                i10++;
            }
            return iM12623j;
        }
        C9061I c9061i = (C9061I) list;
        int iM12623j2 = 0;
        while (i10 < size) {
            iM12623j2 += AbstractC9100l.m12623j(c9061i.m12393g(i10));
            i10++;
        }
        return iM12623j2;
    }

    /* JADX INFO: renamed from: j */
    public static <UT, UB> UB m12507j(Object obj, int i10, List<Integer> list, C9123z.c cVar, UB ub2, AbstractC9103m0<UT, UB> abstractC9103m0) {
        if (cVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!cVar.m12766a()) {
                    ub2 = (UB) m12510m(obj, i10, iIntValue, ub2, abstractC9103m0);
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
            if (cVar.m12766a()) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub2 = (UB) m12510m(obj, i10, iIntValue2, ub2, abstractC9103m0);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub2;
    }

    /* JADX INFO: renamed from: k */
    public static <T, FT extends C9116t.b<FT>> void m12508k(AbstractC9110q<FT> abstractC9110q, T t9, T t10) {
        C9116t<T> c9116tMo12718c = abstractC9110q.mo12718c(t10);
        if (c9116tMo12718c.f31838a.isEmpty()) {
            return;
        }
        C9116t<T> c9116tMo12719d = abstractC9110q.mo12719d(t9);
        c9116tMo12719d.getClass();
        C9095i0 c9095i0 = c9116tMo12718c.f31838a;
        if (c9095i0.f31778a.size() > 0) {
            c9116tMo12719d.m12742h(c9095i0.m12583c(0));
            throw null;
        }
        Iterator<T> it = c9095i0.m12584d().iterator();
        if (it.hasNext()) {
            c9116tMo12719d.m12742h((Map.Entry) it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m12509l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static <UT, UB> UB m12510m(Object obj, int i10, int i11, UB ub2, AbstractC9103m0<UT, UB> abstractC9103m0) {
        if (ub2 == null) {
            ub2 = (UB) abstractC9103m0.mo12660f(obj);
        }
        abstractC9103m0.mo12659e(i10, i11, ub2);
        return ub2;
    }

    /* JADX INFO: renamed from: n */
    public static void m12511n(int i10, List<Boolean> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9088f;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC9100l.mo12629m(i10, list.get(i11).booleanValue());
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC9100l.f31800b;
                i12++;
            }
            abstractC9100l.mo12624A(i12);
            while (i11 < list.size()) {
                abstractC9100l.mo12628l(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C9088f c9088f = (C9088f) list;
        if (!z10) {
            while (i11 < c9088f.f31741c) {
                c9088f.m12491f(i11);
                abstractC9100l.mo12629m(i10, c9088f.f31740b[i11]);
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c9088f.f31741c; i15++) {
            c9088f.m12491f(i15);
            boolean z12 = c9088f.f31740b[i15];
            Logger logger2 = AbstractC9100l.f31800b;
            i14++;
        }
        abstractC9100l.mo12624A(i14);
        while (i11 < c9088f.f31741c) {
            c9088f.m12491f(i11);
            abstractC9100l.mo12628l(c9088f.f31740b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m12512o(int i10, List<AbstractC9094i> list, InterfaceC9117t0 interfaceC9117t0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c9102m.f31810a.mo12630n(i10, list.get(i11));
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m12513p(int i10, List<Double> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9104n;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    double dDoubleValue = list.get(i11).doubleValue();
                    abstractC9100l.getClass();
                    abstractC9100l.mo12633q(i10, Double.doubleToRawLongBits(dDoubleValue));
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC9100l.f31800b;
                i12 += 8;
            }
            abstractC9100l.mo12624A(i12);
            while (i11 < list.size()) {
                abstractC9100l.mo12634r(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
                i11++;
            }
            return;
        }
        C9104n c9104n = (C9104n) list;
        if (!z10) {
            while (i11 < c9104n.f31812c) {
                c9104n.m12674f(i11);
                double d10 = c9104n.f31811b[i11];
                abstractC9100l.getClass();
                abstractC9100l.mo12633q(i10, Double.doubleToRawLongBits(d10));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c9104n.f31812c; i15++) {
            c9104n.m12674f(i15);
            double d11 = c9104n.f31811b[i15];
            Logger logger2 = AbstractC9100l.f31800b;
            i14 += 8;
        }
        abstractC9100l.mo12624A(i14);
        while (i11 < c9104n.f31812c) {
            c9104n.m12674f(i11);
            abstractC9100l.mo12634r(Double.doubleToRawLongBits(c9104n.f31811b[i11]));
            i11++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m12514q(int i10, List<Integer> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9122y;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC9100l.mo12635s(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int iM12623j = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM12623j += AbstractC9100l.m12623j(list.get(i12).intValue());
            }
            abstractC9100l.mo12624A(iM12623j);
            while (i11 < list.size()) {
                abstractC9100l.mo12636t(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C9122y c9122y = (C9122y) list;
        if (!z10) {
            while (i11 < c9122y.f31853c) {
                abstractC9100l.mo12635s(i10, c9122y.m12763g(i11));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int iM12623j2 = 0;
        for (int i13 = 0; i13 < c9122y.f31853c; i13++) {
            iM12623j2 += AbstractC9100l.m12623j(c9122y.m12763g(i13));
        }
        abstractC9100l.mo12624A(iM12623j2);
        while (i11 < c9122y.f31853c) {
            abstractC9100l.mo12636t(c9122y.m12763g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m12515r(int i10, List<Integer> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9122y;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC9100l.mo12631o(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC9100l.f31800b;
                i12 += 4;
            }
            abstractC9100l.mo12624A(i12);
            while (i11 < list.size()) {
                abstractC9100l.mo12632p(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C9122y c9122y = (C9122y) list;
        if (!z10) {
            while (i11 < c9122y.f31853c) {
                abstractC9100l.mo12631o(i10, c9122y.m12763g(i11));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c9122y.f31853c; i15++) {
            c9122y.m12763g(i15);
            Logger logger2 = AbstractC9100l.f31800b;
            i14 += 4;
        }
        abstractC9100l.mo12624A(i14);
        while (i11 < c9122y.f31853c) {
            abstractC9100l.mo12632p(c9122y.m12763g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m12516s(int i10, List<Long> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9061I;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC9100l.mo12633q(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC9100l.f31800b;
                i12 += 8;
            }
            abstractC9100l.mo12624A(i12);
            while (i11 < list.size()) {
                abstractC9100l.mo12634r(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        C9061I c9061i = (C9061I) list;
        if (!z10) {
            while (i11 < c9061i.f31693c) {
                abstractC9100l.mo12633q(i10, c9061i.m12393g(i11));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c9061i.f31693c; i15++) {
            c9061i.m12393g(i15);
            Logger logger2 = AbstractC9100l.f31800b;
            i14 += 8;
        }
        abstractC9100l.mo12624A(i14);
        while (i11 < c9061i.f31693c) {
            abstractC9100l.mo12634r(c9061i.m12393g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m12517t(int i10, List<Float> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9119v;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    float fFloatValue = list.get(i11).floatValue();
                    abstractC9100l.getClass();
                    abstractC9100l.mo12631o(i10, Float.floatToRawIntBits(fFloatValue));
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC9100l.f31800b;
                i12 += 4;
            }
            abstractC9100l.mo12624A(i12);
            while (i11 < list.size()) {
                abstractC9100l.mo12632p(Float.floatToRawIntBits(list.get(i11).floatValue()));
                i11++;
            }
            return;
        }
        C9119v c9119v = (C9119v) list;
        if (!z10) {
            while (i11 < c9119v.f31847c) {
                c9119v.m12747f(i11);
                float f10 = c9119v.f31846b[i11];
                abstractC9100l.getClass();
                abstractC9100l.mo12631o(i10, Float.floatToRawIntBits(f10));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c9119v.f31847c; i15++) {
            c9119v.m12747f(i15);
            float f11 = c9119v.f31846b[i15];
            Logger logger2 = AbstractC9100l.f31800b;
            i14 += 4;
        }
        abstractC9100l.mo12624A(i14);
        while (i11 < c9119v.f31847c) {
            c9119v.m12747f(i11);
            abstractC9100l.mo12632p(Float.floatToRawIntBits(c9119v.f31846b[i11]));
            i11++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m12518u(int i10, List<?> list, InterfaceC9117t0 interfaceC9117t0, InterfaceC9091g0 interfaceC9091g0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c9102m.m12653b(i10, list.get(i11), interfaceC9091g0);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m12519v(int i10, List<Integer> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9122y;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC9100l.mo12635s(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int iM12623j = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM12623j += AbstractC9100l.m12623j(list.get(i12).intValue());
            }
            abstractC9100l.mo12624A(iM12623j);
            while (i11 < list.size()) {
                abstractC9100l.mo12636t(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C9122y c9122y = (C9122y) list;
        if (!z10) {
            while (i11 < c9122y.f31853c) {
                abstractC9100l.mo12635s(i10, c9122y.m12763g(i11));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int iM12623j2 = 0;
        for (int i13 = 0; i13 < c9122y.f31853c; i13++) {
            iM12623j2 += AbstractC9100l.m12623j(c9122y.m12763g(i13));
        }
        abstractC9100l.mo12624A(iM12623j2);
        while (i11 < c9122y.f31853c) {
            abstractC9100l.mo12636t(c9122y.m12763g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m12520w(int i10, List<Long> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9061I;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC9100l.mo12625B(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int iM12623j = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM12623j += AbstractC9100l.m12623j(list.get(i12).longValue());
            }
            abstractC9100l.mo12624A(iM12623j);
            while (i11 < list.size()) {
                abstractC9100l.mo12626C(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        C9061I c9061i = (C9061I) list;
        if (!z10) {
            while (i11 < c9061i.f31693c) {
                abstractC9100l.mo12625B(i10, c9061i.m12393g(i11));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int iM12623j2 = 0;
        for (int i13 = 0; i13 < c9061i.f31693c; i13++) {
            iM12623j2 += AbstractC9100l.m12623j(c9061i.m12393g(i13));
        }
        abstractC9100l.mo12624A(iM12623j2);
        while (i11 < c9061i.f31693c) {
            abstractC9100l.mo12626C(c9061i.m12393g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m12521x(int i10, List<?> list, InterfaceC9117t0 interfaceC9117t0, InterfaceC9091g0 interfaceC9091g0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c9102m.f31810a.mo12637u(i10, (InterfaceC9070S) list.get(i11), interfaceC9091g0);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m12522y(int i10, List<Integer> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9122y;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC9100l.mo12631o(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC9100l.f31800b;
                i12 += 4;
            }
            abstractC9100l.mo12624A(i12);
            while (i11 < list.size()) {
                abstractC9100l.mo12632p(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C9122y c9122y = (C9122y) list;
        if (!z10) {
            while (i11 < c9122y.f31853c) {
                abstractC9100l.mo12631o(i10, c9122y.m12763g(i11));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c9122y.f31853c; i15++) {
            c9122y.m12763g(i15);
            Logger logger2 = AbstractC9100l.f31800b;
            i14 += 4;
        }
        abstractC9100l.mo12624A(i14);
        while (i11 < c9122y.f31853c) {
            abstractC9100l.mo12632p(c9122y.m12763g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m12523z(int i10, List<Long> list, InterfaceC9117t0 interfaceC9117t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        boolean z11 = list instanceof C9061I;
        AbstractC9100l abstractC9100l = c9102m.f31810a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC9100l.mo12633q(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC9100l.mo12641y(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC9100l.f31800b;
                i12 += 8;
            }
            abstractC9100l.mo12624A(i12);
            while (i11 < list.size()) {
                abstractC9100l.mo12634r(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        C9061I c9061i = (C9061I) list;
        if (!z10) {
            while (i11 < c9061i.f31693c) {
                abstractC9100l.mo12633q(i10, c9061i.m12393g(i11));
                i11++;
            }
            return;
        }
        abstractC9100l.mo12641y(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c9061i.f31693c; i15++) {
            c9061i.m12393g(i15);
            Logger logger2 = AbstractC9100l.f31800b;
            i14 += 8;
        }
        abstractC9100l.mo12624A(i14);
        while (i11 < c9061i.f31693c) {
            abstractC9100l.mo12634r(c9061i.m12393g(i11));
            i11++;
        }
    }
}
