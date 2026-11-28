package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8929g0 {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f31119a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC8939l0<?, ?> f31120b;

    /* JADX INFO: renamed from: c */
    public static final C8943n0 f31121c;

    static {
        Class<?> cls;
        Class<?> cls2;
        C8921c0 c8921c0 = C8921c0.f31102c;
        AbstractC8939l0<?, ?> abstractC8939l0 = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f31119a = cls;
        try {
            C8921c0 c8921c1 = C8921c0.f31102c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                abstractC8939l0 = (AbstractC8939l0) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            }
        } catch (Throwable unused3) {
        }
        f31120b = abstractC8939l0;
        f31121c = new C8943n0();
    }

    /* JADX INFO: renamed from: A */
    public static void m11814A(int i10, List<Integer> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8958x;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = list.get(i11).intValue();
                    abstractC8936k.mo11947D(i10, (iIntValue >> 31) ^ (iIntValue << 1));
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int iM11938e = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11938e += AbstractC8936k.m11938e(list.get(i12).intValue());
            }
            abstractC8936k.mo11948E(iM11938e);
            while (i11 < list.size()) {
                int iIntValue2 = list.get(i11).intValue();
                abstractC8936k.mo11948E((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                i11++;
            }
            return;
        }
        C8958x c8958x = (C8958x) list;
        if (!z10) {
            while (i11 < c8958x.f31223c) {
                int iM12081g = c8958x.m12081g(i11);
                abstractC8936k.mo11947D(i10, (iM12081g >> 31) ^ (iM12081g << 1));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int iM11938e2 = 0;
        for (int i13 = 0; i13 < c8958x.f31223c; i13++) {
            iM11938e2 += AbstractC8936k.m11938e(c8958x.m12081g(i13));
        }
        abstractC8936k.mo11948E(iM11938e2);
        while (i11 < c8958x.f31223c) {
            int iM12081g2 = c8958x.m12081g(i11);
            abstractC8936k.mo11948E((iM12081g2 >> 31) ^ (iM12081g2 << 1));
            i11++;
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m11815B(int i10, List<Long> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8898H;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = list.get(i11).longValue();
                    abstractC8936k.mo11949F(i10, (jLongValue >> 63) ^ (jLongValue << 1));
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int iM11939f = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11939f += AbstractC8936k.m11939f(list.get(i12).longValue());
            }
            abstractC8936k.mo11948E(iM11939f);
            while (i11 < list.size()) {
                long jLongValue2 = list.get(i11).longValue();
                abstractC8936k.mo11950G((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                i11++;
            }
            return;
        }
        C8898H c8898h = (C8898H) list;
        if (!z10) {
            while (i11 < c8898h.f31064c) {
                long jM11732g = c8898h.m11732g(i11);
                abstractC8936k.mo11949F(i10, (jM11732g >> 63) ^ (jM11732g << 1));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int iM11939f2 = 0;
        for (int i13 = 0; i13 < c8898h.f31064c; i13++) {
            iM11939f2 += AbstractC8936k.m11939f(c8898h.m11732g(i13));
        }
        abstractC8936k.mo11948E(iM11939f2);
        while (i11 < c8898h.f31064c) {
            long jM11732g2 = c8898h.m11732g(i11);
            abstractC8936k.mo11950G((jM11732g2 >> 63) ^ (jM11732g2 << 1));
            i11++;
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m11816C(int i10, List<String> list, InterfaceC8953s0 interfaceC8953s0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z10 = list instanceof InterfaceC8894D;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC8936k.mo11944A(i10, list.get(i11));
                i11++;
            }
            return;
        }
        InterfaceC8894D interfaceC8894D = (InterfaceC8894D) list;
        while (i11 < list.size()) {
            Object objM11725w = interfaceC8894D.m11725w();
            if (objM11725w instanceof String) {
                abstractC8936k.mo11944A(i10, (String) objM11725w);
            } else {
                abstractC8936k.mo11955o(i10, (AbstractC8930h) objM11725w);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m11817D(int i10, List<Integer> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8958x;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC8936k.mo11947D(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int iM11942i = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11942i += AbstractC8936k.m11942i(list.get(i12).intValue());
            }
            abstractC8936k.mo11948E(iM11942i);
            while (i11 < list.size()) {
                abstractC8936k.mo11948E(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C8958x c8958x = (C8958x) list;
        if (!z10) {
            while (i11 < c8958x.f31223c) {
                abstractC8936k.mo11947D(i10, c8958x.m12081g(i11));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int iM11942i2 = 0;
        for (int i13 = 0; i13 < c8958x.f31223c; i13++) {
            iM11942i2 += AbstractC8936k.m11942i(c8958x.m12081g(i13));
        }
        abstractC8936k.mo11948E(iM11942i2);
        while (i11 < c8958x.f31223c) {
            abstractC8936k.mo11948E(c8958x.m12081g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m11818E(int i10, List<Long> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8898H;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC8936k.mo11949F(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int iM11943j = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11943j += AbstractC8936k.m11943j(list.get(i12).longValue());
            }
            abstractC8936k.mo11948E(iM11943j);
            while (i11 < list.size()) {
                abstractC8936k.mo11950G(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        C8898H c8898h = (C8898H) list;
        if (!z10) {
            while (i11 < c8898h.f31064c) {
                abstractC8936k.mo11949F(i10, c8898h.m11732g(i11));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int iM11943j2 = 0;
        for (int i13 = 0; i13 < c8898h.f31064c; i13++) {
            iM11943j2 += AbstractC8936k.m11943j(c8898h.m11732g(i13));
        }
        abstractC8936k.mo11948E(iM11943j2);
        while (i11 < c8898h.f31064c) {
            abstractC8936k.mo11950G(c8898h.m11732g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m11819a(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C8958x)) {
            int iM11943j = 0;
            while (i10 < size) {
                iM11943j += AbstractC8936k.m11943j(list.get(i10).intValue());
                i10++;
            }
            return iM11943j;
        }
        C8958x c8958x = (C8958x) list;
        int iM11943j2 = 0;
        while (i10 < size) {
            iM11943j2 += AbstractC8936k.m11943j(c8958x.m12081g(i10));
            i10++;
        }
        return iM11943j2;
    }

    /* JADX INFO: renamed from: b */
    public static int m11820b(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC8936k.m11941h(i10) + 4) * size;
    }

    /* JADX INFO: renamed from: c */
    public static int m11821c(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC8936k.m11941h(i10) + 8) * size;
    }

    /* JADX INFO: renamed from: d */
    public static int m11822d(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C8958x)) {
            int iM11943j = 0;
            while (i10 < size) {
                iM11943j += AbstractC8936k.m11943j(list.get(i10).intValue());
                i10++;
            }
            return iM11943j;
        }
        C8958x c8958x = (C8958x) list;
        int iM11943j2 = 0;
        while (i10 < size) {
            iM11943j2 += AbstractC8936k.m11943j(c8958x.m12081g(i10));
            i10++;
        }
        return iM11943j2;
    }

    /* JADX INFO: renamed from: e */
    public static int m11823e(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C8898H)) {
            int iM11943j = 0;
            while (i10 < size) {
                iM11943j += AbstractC8936k.m11943j(list.get(i10).longValue());
                i10++;
            }
            return iM11943j;
        }
        C8898H c8898h = (C8898H) list;
        int iM11943j2 = 0;
        while (i10 < size) {
            iM11943j2 += AbstractC8936k.m11943j(c8898h.m11732g(i10));
            i10++;
        }
        return iM11943j2;
    }

    /* JADX INFO: renamed from: f */
    public static int m11824f(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C8958x)) {
            int iM11938e = 0;
            while (i10 < size) {
                iM11938e += AbstractC8936k.m11938e(list.get(i10).intValue());
                i10++;
            }
            return iM11938e;
        }
        C8958x c8958x = (C8958x) list;
        int iM11938e2 = 0;
        while (i10 < size) {
            iM11938e2 += AbstractC8936k.m11938e(c8958x.m12081g(i10));
            i10++;
        }
        return iM11938e2;
    }

    /* JADX INFO: renamed from: g */
    public static int m11825g(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C8898H)) {
            int iM11939f = 0;
            while (i10 < size) {
                iM11939f += AbstractC8936k.m11939f(list.get(i10).longValue());
                i10++;
            }
            return iM11939f;
        }
        C8898H c8898h = (C8898H) list;
        int iM11939f2 = 0;
        while (i10 < size) {
            iM11939f2 += AbstractC8936k.m11939f(c8898h.m11732g(i10));
            i10++;
        }
        return iM11939f2;
    }

    /* JADX INFO: renamed from: h */
    public static int m11826h(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C8958x)) {
            int iM11942i = 0;
            while (i10 < size) {
                iM11942i += AbstractC8936k.m11942i(list.get(i10).intValue());
                i10++;
            }
            return iM11942i;
        }
        C8958x c8958x = (C8958x) list;
        int iM11942i2 = 0;
        while (i10 < size) {
            iM11942i2 += AbstractC8936k.m11942i(c8958x.m12081g(i10));
            i10++;
        }
        return iM11942i2;
    }

    /* JADX INFO: renamed from: i */
    public static int m11827i(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C8898H)) {
            int iM11943j = 0;
            while (i10 < size) {
                iM11943j += AbstractC8936k.m11943j(list.get(i10).longValue());
                i10++;
            }
            return iM11943j;
        }
        C8898H c8898h = (C8898H) list;
        int iM11943j2 = 0;
        while (i10 < size) {
            iM11943j2 += AbstractC8936k.m11943j(c8898h.m11732g(i10));
            i10++;
        }
        return iM11943j2;
    }

    /* JADX INFO: renamed from: j */
    public static <UT, UB> UB m11828j(Object obj, int i10, List<Integer> list, C8959y.b bVar, UB ub2, AbstractC8939l0<UT, UB> abstractC8939l0) {
        if (bVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!bVar.m12084a()) {
                    ub2 = (UB) m11831m(obj, i10, iIntValue, ub2, abstractC8939l0);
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
            if (bVar.m12084a()) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub2 = (UB) m11831m(obj, i10, iIntValue2, ub2, abstractC8939l0);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub2;
    }

    /* JADX INFO: renamed from: k */
    public static <T, FT extends C8952s.b<FT>> void m11829k(AbstractC8946p<FT> abstractC8946p, T t9, T t10) {
        C8952s<T> c8952sMo12040c = abstractC8946p.mo12040c(t10);
        if (c8952sMo12040c.f31209a.isEmpty()) {
            return;
        }
        C8952s<T> c8952sMo12041d = abstractC8946p.mo12041d(t9);
        c8952sMo12041d.getClass();
        C8931h0 c8931h0 = c8952sMo12040c.f31209a;
        if (c8931h0.f31148a.size() > 0) {
            c8952sMo12041d.m12063i(c8931h0.m11902c(0));
            throw null;
        }
        Iterator<T> it = c8931h0.m11903d().iterator();
        if (it.hasNext()) {
            c8952sMo12041d.m12063i((Map.Entry) it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m11830l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static <UT, UB> UB m11831m(Object obj, int i10, int i11, UB ub2, AbstractC8939l0<UT, UB> abstractC8939l0) {
        if (ub2 == null) {
            ub2 = (UB) abstractC8939l0.mo11984f(obj);
        }
        abstractC8939l0.mo11983e(i10, i11, ub2);
        return ub2;
    }

    /* JADX INFO: renamed from: n */
    public static void m11832n(int i10, List<Boolean> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8924e;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC8936k.mo11953m(i10, list.get(i11).booleanValue());
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC8936k.f31171b;
                i12++;
            }
            abstractC8936k.mo11948E(i12);
            while (i11 < list.size()) {
                abstractC8936k.mo11952l(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C8924e c8924e = (C8924e) list;
        if (!z10) {
            while (i11 < c8924e.f31111c) {
                c8924e.m11812f(i11);
                abstractC8936k.mo11953m(i10, c8924e.f31110b[i11]);
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c8924e.f31111c; i15++) {
            c8924e.m11812f(i15);
            boolean z12 = c8924e.f31110b[i15];
            Logger logger2 = AbstractC8936k.f31171b;
            i14++;
        }
        abstractC8936k.mo11948E(i14);
        while (i11 < c8924e.f31111c) {
            c8924e.m11812f(i11);
            abstractC8936k.mo11952l(c8924e.f31110b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m11833o(int i10, List<AbstractC8930h> list, InterfaceC8953s0 interfaceC8953s0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c8938l.f31181a.mo11955o(i10, list.get(i11));
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m11834p(int i10, List<Double> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8940m;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    double dDoubleValue = list.get(i11).doubleValue();
                    abstractC8936k.getClass();
                    abstractC8936k.mo11959s(i10, Double.doubleToRawLongBits(dDoubleValue));
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC8936k.f31171b;
                i12 += 8;
            }
            abstractC8936k.mo11948E(i12);
            while (i11 < list.size()) {
                abstractC8936k.mo11960t(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
                i11++;
            }
            return;
        }
        C8940m c8940m = (C8940m) list;
        if (!z10) {
            while (i11 < c8940m.f31183c) {
                c8940m.m11998f(i11);
                double d10 = c8940m.f31182b[i11];
                abstractC8936k.getClass();
                abstractC8936k.mo11959s(i10, Double.doubleToRawLongBits(d10));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c8940m.f31183c; i15++) {
            c8940m.m11998f(i15);
            double d11 = c8940m.f31182b[i15];
            Logger logger2 = AbstractC8936k.f31171b;
            i14 += 8;
        }
        abstractC8936k.mo11948E(i14);
        while (i11 < c8940m.f31183c) {
            c8940m.m11998f(i11);
            abstractC8936k.mo11960t(Double.doubleToRawLongBits(c8940m.f31182b[i11]));
            i11++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m11835q(int i10, List<Integer> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8958x;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC8936k.mo11961u(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int iM11943j = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11943j += AbstractC8936k.m11943j(list.get(i12).intValue());
            }
            abstractC8936k.mo11948E(iM11943j);
            while (i11 < list.size()) {
                abstractC8936k.mo11962v(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C8958x c8958x = (C8958x) list;
        if (!z10) {
            while (i11 < c8958x.f31223c) {
                abstractC8936k.mo11961u(i10, c8958x.m12081g(i11));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int iM11943j2 = 0;
        for (int i13 = 0; i13 < c8958x.f31223c; i13++) {
            iM11943j2 += AbstractC8936k.m11943j(c8958x.m12081g(i13));
        }
        abstractC8936k.mo11948E(iM11943j2);
        while (i11 < c8958x.f31223c) {
            abstractC8936k.mo11962v(c8958x.m12081g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m11836r(int i10, List<Integer> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8958x;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC8936k.mo11957q(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC8936k.f31171b;
                i12 += 4;
            }
            abstractC8936k.mo11948E(i12);
            while (i11 < list.size()) {
                abstractC8936k.mo11958r(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C8958x c8958x = (C8958x) list;
        if (!z10) {
            while (i11 < c8958x.f31223c) {
                abstractC8936k.mo11957q(i10, c8958x.m12081g(i11));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c8958x.f31223c; i15++) {
            c8958x.m12081g(i15);
            Logger logger2 = AbstractC8936k.f31171b;
            i14 += 4;
        }
        abstractC8936k.mo11948E(i14);
        while (i11 < c8958x.f31223c) {
            abstractC8936k.mo11958r(c8958x.m12081g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m11837s(int i10, List<Long> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8898H;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC8936k.mo11959s(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC8936k.f31171b;
                i12 += 8;
            }
            abstractC8936k.mo11948E(i12);
            while (i11 < list.size()) {
                abstractC8936k.mo11960t(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        C8898H c8898h = (C8898H) list;
        if (!z10) {
            while (i11 < c8898h.f31064c) {
                abstractC8936k.mo11959s(i10, c8898h.m11732g(i11));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c8898h.f31064c; i15++) {
            c8898h.m11732g(i15);
            Logger logger2 = AbstractC8936k.f31171b;
            i14 += 8;
        }
        abstractC8936k.mo11948E(i14);
        while (i11 < c8898h.f31064c) {
            abstractC8936k.mo11960t(c8898h.m11732g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m11838t(int i10, List<Float> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8955u;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    float fFloatValue = list.get(i11).floatValue();
                    abstractC8936k.getClass();
                    abstractC8936k.mo11957q(i10, Float.floatToRawIntBits(fFloatValue));
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC8936k.f31171b;
                i12 += 4;
            }
            abstractC8936k.mo11948E(i12);
            while (i11 < list.size()) {
                abstractC8936k.mo11958r(Float.floatToRawIntBits(list.get(i11).floatValue()));
                i11++;
            }
            return;
        }
        C8955u c8955u = (C8955u) list;
        if (!z10) {
            while (i11 < c8955u.f31218c) {
                c8955u.m12068f(i11);
                float f10 = c8955u.f31217b[i11];
                abstractC8936k.getClass();
                abstractC8936k.mo11957q(i10, Float.floatToRawIntBits(f10));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c8955u.f31218c; i15++) {
            c8955u.m12068f(i15);
            float f11 = c8955u.f31217b[i15];
            Logger logger2 = AbstractC8936k.f31171b;
            i14 += 4;
        }
        abstractC8936k.mo11948E(i14);
        while (i11 < c8955u.f31218c) {
            c8955u.m12068f(i11);
            abstractC8936k.mo11958r(Float.floatToRawIntBits(c8955u.f31217b[i11]));
            i11++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m11839u(int i10, List<?> list, InterfaceC8953s0 interfaceC8953s0, InterfaceC8927f0 interfaceC8927f0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c8938l.m11977b(i10, list.get(i11), interfaceC8927f0);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m11840v(int i10, List<Integer> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8958x;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC8936k.mo11961u(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int iM11943j = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11943j += AbstractC8936k.m11943j(list.get(i12).intValue());
            }
            abstractC8936k.mo11948E(iM11943j);
            while (i11 < list.size()) {
                abstractC8936k.mo11962v(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C8958x c8958x = (C8958x) list;
        if (!z10) {
            while (i11 < c8958x.f31223c) {
                abstractC8936k.mo11961u(i10, c8958x.m12081g(i11));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int iM11943j2 = 0;
        for (int i13 = 0; i13 < c8958x.f31223c; i13++) {
            iM11943j2 += AbstractC8936k.m11943j(c8958x.m12081g(i13));
        }
        abstractC8936k.mo11948E(iM11943j2);
        while (i11 < c8958x.f31223c) {
            abstractC8936k.mo11962v(c8958x.m12081g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m11841w(int i10, List<Long> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8898H;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC8936k.mo11949F(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int iM11943j = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM11943j += AbstractC8936k.m11943j(list.get(i12).longValue());
            }
            abstractC8936k.mo11948E(iM11943j);
            while (i11 < list.size()) {
                abstractC8936k.mo11950G(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        C8898H c8898h = (C8898H) list;
        if (!z10) {
            while (i11 < c8898h.f31064c) {
                abstractC8936k.mo11949F(i10, c8898h.m11732g(i11));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int iM11943j2 = 0;
        for (int i13 = 0; i13 < c8898h.f31064c; i13++) {
            iM11943j2 += AbstractC8936k.m11943j(c8898h.m11732g(i13));
        }
        abstractC8936k.mo11948E(iM11943j2);
        while (i11 < c8898h.f31064c) {
            abstractC8936k.mo11950G(c8898h.m11732g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m11842x(int i10, List<?> list, InterfaceC8953s0 interfaceC8953s0, InterfaceC8927f0 interfaceC8927f0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c8938l.f31181a.mo11963w(i10, (InterfaceC8907Q) list.get(i11), interfaceC8927f0);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m11843y(int i10, List<Integer> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8958x;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC8936k.mo11957q(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC8936k.f31171b;
                i12 += 4;
            }
            abstractC8936k.mo11948E(i12);
            while (i11 < list.size()) {
                abstractC8936k.mo11958r(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C8958x c8958x = (C8958x) list;
        if (!z10) {
            while (i11 < c8958x.f31223c) {
                abstractC8936k.mo11957q(i10, c8958x.m12081g(i11));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c8958x.f31223c; i15++) {
            c8958x.m12081g(i15);
            Logger logger2 = AbstractC8936k.f31171b;
            i14 += 4;
        }
        abstractC8936k.mo11948E(i14);
        while (i11 < c8958x.f31223c) {
            abstractC8936k.mo11958r(c8958x.m12081g(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m11844z(int i10, List<Long> list, InterfaceC8953s0 interfaceC8953s0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        boolean z11 = list instanceof C8898H;
        AbstractC8936k abstractC8936k = c8938l.f31181a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC8936k.mo11959s(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC8936k.mo11946C(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC8936k.f31171b;
                i12 += 8;
            }
            abstractC8936k.mo11948E(i12);
            while (i11 < list.size()) {
                abstractC8936k.mo11960t(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        C8898H c8898h = (C8898H) list;
        if (!z10) {
            while (i11 < c8898h.f31064c) {
                abstractC8936k.mo11959s(i10, c8898h.m11732g(i11));
                i11++;
            }
            return;
        }
        abstractC8936k.mo11946C(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c8898h.f31064c; i15++) {
            c8898h.m11732g(i15);
            Logger logger2 = AbstractC8936k.f31171b;
            i14 += 8;
        }
        abstractC8936k.mo11948E(i14);
        while (i11 < c8898h.f31064c) {
            abstractC8936k.mo11960t(c8898h.m11732g(i11));
            i11++;
        }
    }
}
