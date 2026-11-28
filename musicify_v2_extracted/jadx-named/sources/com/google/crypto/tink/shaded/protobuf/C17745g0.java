package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17745g0 {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f56912a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC17755l0<?, ?> f56913b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC17755l0<?, ?> f56914c;

    /* JADX INFO: renamed from: d */
    public static final C17759n0 f56915d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f56912a = cls;
        f56913b = m22790x(false);
        f56914c = m22790x(true);
        f56915d = new C17759n0();
    }

    /* JADX INFO: renamed from: A */
    public static <UT, UB> UB m22748A(int i10, int i11, UB ub2, AbstractC17755l0<UT, UB> abstractC17755l0) {
        if (ub2 == null) {
            ub2 = (UB) abstractC17755l0.mo22916m();
        }
        abstractC17755l0.mo22908e(i10, i11, ub2);
        return ub2;
    }

    /* JADX INFO: renamed from: B */
    public static void m22749B(int i10, List<Boolean> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.m22883x1(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17752k.f56958c;
            i12++;
        }
        aVar.m22878J1(i12);
        while (i11 < list.size()) {
            aVar.m22882w1(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m22750C(int i10, List<AbstractC17746h> list, InterfaceC17771t0 interfaceC17771t0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17754l c17754l = (C17754l) interfaceC17771t0;
        c17754l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c17754l.f56964a.m22884y1(i10, list.get(i11));
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m22751D(int i10, List<Double> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                double dDoubleValue = list.get(i11).doubleValue();
                aVar.getClass();
                aVar.m22870B1(i10, Double.doubleToRawLongBits(dDoubleValue));
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17752k.f56958c;
            i12 += 8;
        }
        aVar.m22878J1(i12);
        while (i11 < list.size()) {
            aVar.m22871C1(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
            i11++;
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m22752E(int i10, List<Integer> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.m22872D1(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int iM22862m1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM22862m1 += AbstractC17752k.m22862m1(list.get(i12).intValue());
        }
        aVar.m22878J1(iM22862m1);
        while (i11 < list.size()) {
            aVar.m22873E1(list.get(i11).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m22753F(int i10, List<Integer> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.m22885z1(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17752k.f56958c;
            i12 += 4;
        }
        aVar.m22878J1(i12);
        while (i11 < list.size()) {
            aVar.m22869A1(list.get(i11).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m22754G(int i10, List<Long> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.m22870B1(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17752k.f56958c;
            i12 += 8;
        }
        aVar.m22878J1(i12);
        while (i11 < list.size()) {
            aVar.m22871C1(list.get(i11).longValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: H */
    public static void m22755H(int i10, List<Float> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                float fFloatValue = list.get(i11).floatValue();
                aVar.getClass();
                aVar.m22885z1(i10, Float.floatToRawIntBits(fFloatValue));
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17752k.f56958c;
            i12 += 4;
        }
        aVar.m22878J1(i12);
        while (i11 < list.size()) {
            aVar.m22869A1(Float.floatToRawIntBits(list.get(i11).floatValue()));
            i11++;
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m22756I(int i10, List<?> list, InterfaceC17771t0 interfaceC17771t0, InterfaceC17743f0 interfaceC17743f0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17754l c17754l = (C17754l) interfaceC17771t0;
        c17754l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c17754l.m22893h(i10, list.get(i11), interfaceC17743f0);
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m22757J(int i10, List<Integer> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.m22872D1(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int iM22862m1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM22862m1 += AbstractC17752k.m22862m1(list.get(i12).intValue());
        }
        aVar.m22878J1(iM22862m1);
        while (i11 < list.size()) {
            aVar.m22873E1(list.get(i11).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m22758K(int i10, List<Long> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.m22879K1(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int iM22868u1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM22868u1 += AbstractC17752k.m22868u1(list.get(i12).longValue());
        }
        aVar.m22878J1(iM22868u1);
        while (i11 < list.size()) {
            aVar.m22880L1(list.get(i11).longValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: L */
    public static void m22759L(int i10, List<?> list, InterfaceC17771t0 interfaceC17771t0, InterfaceC17743f0 interfaceC17743f0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17754l c17754l = (C17754l) interfaceC17771t0;
        c17754l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c17754l.m22896k(i10, list.get(i11), interfaceC17743f0);
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m22760M(int i10, List<Integer> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.m22885z1(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17752k.f56958c;
            i12 += 4;
        }
        aVar.m22878J1(i12);
        while (i11 < list.size()) {
            aVar.m22869A1(list.get(i11).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m22761N(int i10, List<Long> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.m22870B1(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17752k.f56958c;
            i12 += 8;
        }
        aVar.m22878J1(i12);
        while (i11 < list.size()) {
            aVar.m22871C1(list.get(i11).longValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m22762O(int i10, List<Integer> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                int iIntValue = list.get(i11).intValue();
                aVar.m22877I1(i10, (iIntValue >> 31) ^ (iIntValue << 1));
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int iM22867t1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            int iIntValue2 = list.get(i12).intValue();
            iM22867t1 += AbstractC17752k.m22867t1((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        aVar.m22878J1(iM22867t1);
        while (i11 < list.size()) {
            int iIntValue3 = list.get(i11).intValue();
            aVar.m22878J1((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i11++;
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m22763P(int i10, List<Long> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                long jLongValue = list.get(i11).longValue();
                aVar.m22879K1(i10, (jLongValue >> 63) ^ (jLongValue << 1));
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int iM22868u1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long jLongValue2 = list.get(i12).longValue();
            iM22868u1 += AbstractC17752k.m22868u1((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        aVar.m22878J1(iM22868u1);
        while (i11 < list.size()) {
            long jLongValue3 = list.get(i11).longValue();
            aVar.m22880L1((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i11++;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m22764Q(int i10, List<String> list, InterfaceC17771t0 interfaceC17771t0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17754l c17754l = (C17754l) interfaceC17771t0;
        c17754l.getClass();
        boolean z10 = list instanceof InterfaceC17711E;
        AbstractC17752k.a aVar = c17754l.f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.m22875G1(i10, list.get(i11));
                i11++;
            }
            return;
        }
        InterfaceC17711E interfaceC17711E = (InterfaceC17711E) list;
        while (i11 < list.size()) {
            Object objMo22601C = interfaceC17711E.mo22601C(i11);
            if (objMo22601C instanceof String) {
                aVar.m22875G1(i10, (String) objMo22601C);
            } else {
                aVar.m22884y1(i10, (AbstractC17746h) objMo22601C);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: R */
    public static void m22765R(int i10, List<Integer> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.m22877I1(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int iM22867t1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM22867t1 += AbstractC17752k.m22867t1(list.get(i12).intValue());
        }
        aVar.m22878J1(iM22867t1);
        while (i11 < list.size()) {
            aVar.m22878J1(list.get(i11).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: S */
    public static void m22766S(int i10, List<Long> list, InterfaceC17771t0 interfaceC17771t0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                aVar.m22879K1(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        aVar.m22876H1(i10, 2);
        int iM22868u1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM22868u1 += AbstractC17752k.m22868u1(list.get(i12).longValue());
        }
        aVar.m22878J1(iM22868u1);
        while (i11 < list.size()) {
            aVar.m22880L1(list.get(i11).longValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m22767a(int i10, List<AbstractC17746h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM22865q1 = AbstractC17752k.m22865q1(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM22865q1 += AbstractC17752k.m22858i1(list.get(i11));
        }
        return iM22865q1;
    }

    /* JADX INFO: renamed from: b */
    public static int m22768b(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC17752k.m22865q1(i10) * size) + m22769c(list);
    }

    /* JADX INFO: renamed from: c */
    public static int m22769c(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17775x)) {
            int iM22862m1 = 0;
            while (i10 < size) {
                iM22862m1 += AbstractC17752k.m22862m1(list.get(i10).intValue());
                i10++;
            }
            return iM22862m1;
        }
        C17775x c17775x = (C17775x) list;
        int iM22862m2 = 0;
        while (i10 < size) {
            c17775x.m23011f(i10);
            iM22862m2 += AbstractC17752k.m22862m1(c17775x.f57010b[i10]);
            i10++;
        }
        return iM22862m2;
    }

    /* JADX INFO: renamed from: d */
    public static int m22770d(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC17752k.m22859j1(i10) * size;
    }

    /* JADX INFO: renamed from: e */
    public static int m22771e(List<?> list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: f */
    public static int m22772f(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC17752k.m22860k1(i10) * size;
    }

    /* JADX INFO: renamed from: g */
    public static int m22773g(List<?> list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: h */
    public static int m22774h(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC17752k.m22865q1(i10) * size) + m22775i(list);
    }

    /* JADX INFO: renamed from: i */
    public static int m22775i(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17775x)) {
            int iM22862m1 = 0;
            while (i10 < size) {
                iM22862m1 += AbstractC17752k.m22862m1(list.get(i10).intValue());
                i10++;
            }
            return iM22862m1;
        }
        C17775x c17775x = (C17775x) list;
        int iM22862m2 = 0;
        while (i10 < size) {
            c17775x.m23011f(i10);
            iM22862m2 += AbstractC17752k.m22862m1(c17775x.f57010b[i10]);
            i10++;
        }
        return iM22862m2;
    }

    /* JADX INFO: renamed from: j */
    public static int m22776j(int i10, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (AbstractC17752k.m22865q1(i10) * list.size()) + m22777k(list);
    }

    /* JADX INFO: renamed from: k */
    public static int m22777k(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17713G)) {
            int iM22868u1 = 0;
            while (i10 < size) {
                iM22868u1 += AbstractC17752k.m22868u1(list.get(i10).longValue());
                i10++;
            }
            return iM22868u1;
        }
        C17713G c17713g = (C17713G) list;
        int iM22868u2 = 0;
        while (i10 < size) {
            c17713g.m22611f(i10);
            iM22868u2 += AbstractC17752k.m22868u1(c17713g.f56857b[i10]);
            i10++;
        }
        return iM22868u2;
    }

    /* JADX INFO: renamed from: l */
    public static int m22778l(int i10, Object obj, InterfaceC17743f0 interfaceC17743f0) {
        if (obj instanceof C17709C) {
            return AbstractC17752k.m22863n1((C17709C) obj) + AbstractC17752k.m22865q1(i10);
        }
        int iM22865q1 = AbstractC17752k.m22865q1(i10);
        AbstractC17732a abstractC17732a = (AbstractC17732a) ((InterfaceC17722P) obj);
        int iMo22684d = abstractC17732a.mo22684d();
        if (iMo22684d == -1) {
            iMo22684d = interfaceC17743f0.mo22667i(abstractC17732a);
            abstractC17732a.mo22686g(iMo22684d);
        }
        return AbstractC17752k.m22867t1(iMo22684d) + iMo22684d + iM22865q1;
    }

    /* JADX INFO: renamed from: m */
    public static int m22779m(int i10, List<?> list, InterfaceC17743f0 interfaceC17743f0) {
        int iM22867t1;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM22865q1 = AbstractC17752k.m22865q1(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof C17709C) {
                iM22867t1 = AbstractC17752k.m22863n1((C17709C) obj);
            } else {
                AbstractC17732a abstractC17732a = (AbstractC17732a) ((InterfaceC17722P) obj);
                int iMo22684d = abstractC17732a.mo22684d();
                if (iMo22684d == -1) {
                    iMo22684d = interfaceC17743f0.mo22667i(abstractC17732a);
                    abstractC17732a.mo22686g(iMo22684d);
                }
                iM22867t1 = AbstractC17752k.m22867t1(iMo22684d) + iMo22684d;
            }
            iM22865q1 = iM22867t1 + iM22865q1;
        }
        return iM22865q1;
    }

    /* JADX INFO: renamed from: n */
    public static int m22780n(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC17752k.m22865q1(i10) * size) + m22781o(list);
    }

    /* JADX INFO: renamed from: o */
    public static int m22781o(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17775x)) {
            int iM22867t1 = 0;
            while (i10 < size) {
                int iIntValue = list.get(i10).intValue();
                iM22867t1 += AbstractC17752k.m22867t1((iIntValue >> 31) ^ (iIntValue << 1));
                i10++;
            }
            return iM22867t1;
        }
        C17775x c17775x = (C17775x) list;
        int iM22867t2 = 0;
        while (i10 < size) {
            c17775x.m23011f(i10);
            int i11 = c17775x.f57010b[i10];
            iM22867t2 += AbstractC17752k.m22867t1((i11 >> 31) ^ (i11 << 1));
            i10++;
        }
        return iM22867t2;
    }

    /* JADX INFO: renamed from: p */
    public static int m22782p(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC17752k.m22865q1(i10) * size) + m22783q(list);
    }

    /* JADX INFO: renamed from: q */
    public static int m22783q(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17713G)) {
            int iM22868u1 = 0;
            while (i10 < size) {
                long jLongValue = list.get(i10).longValue();
                iM22868u1 += AbstractC17752k.m22868u1((jLongValue >> 63) ^ (jLongValue << 1));
                i10++;
            }
            return iM22868u1;
        }
        C17713G c17713g = (C17713G) list;
        int iM22868u2 = 0;
        while (i10 < size) {
            c17713g.m22611f(i10);
            long j10 = c17713g.f56857b[i10];
            iM22868u2 += AbstractC17752k.m22868u1((j10 >> 63) ^ (j10 << 1));
            i10++;
        }
        return iM22868u2;
    }

    /* JADX INFO: renamed from: r */
    public static int m22784r(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iM22865q1 = AbstractC17752k.m22865q1(i10) * size;
        if (!(list instanceof InterfaceC17711E)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iM22865q1 = (obj instanceof AbstractC17746h ? AbstractC17752k.m22858i1((AbstractC17746h) obj) : AbstractC17752k.m22864o1((String) obj)) + iM22865q1;
                i11++;
            }
            return iM22865q1;
        }
        InterfaceC17711E interfaceC17711E = (InterfaceC17711E) list;
        while (i11 < size) {
            Object objMo22601C = interfaceC17711E.mo22601C(i11);
            iM22865q1 = (objMo22601C instanceof AbstractC17746h ? AbstractC17752k.m22858i1((AbstractC17746h) objMo22601C) : AbstractC17752k.m22864o1((String) objMo22601C)) + iM22865q1;
            i11++;
        }
        return iM22865q1;
    }

    /* JADX INFO: renamed from: s */
    public static int m22785s(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC17752k.m22865q1(i10) * size) + m22786t(list);
    }

    /* JADX INFO: renamed from: t */
    public static int m22786t(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17775x)) {
            int iM22867t1 = 0;
            while (i10 < size) {
                iM22867t1 += AbstractC17752k.m22867t1(list.get(i10).intValue());
                i10++;
            }
            return iM22867t1;
        }
        C17775x c17775x = (C17775x) list;
        int iM22867t2 = 0;
        while (i10 < size) {
            c17775x.m23011f(i10);
            iM22867t2 += AbstractC17752k.m22867t1(c17775x.f57010b[i10]);
            i10++;
        }
        return iM22867t2;
    }

    /* JADX INFO: renamed from: u */
    public static int m22787u(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC17752k.m22865q1(i10) * size) + m22788v(list);
    }

    /* JADX INFO: renamed from: v */
    public static int m22788v(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17713G)) {
            int iM22868u1 = 0;
            while (i10 < size) {
                iM22868u1 += AbstractC17752k.m22868u1(list.get(i10).longValue());
                i10++;
            }
            return iM22868u1;
        }
        C17713G c17713g = (C17713G) list;
        int iM22868u2 = 0;
        while (i10 < size) {
            c17713g.m22611f(i10);
            iM22868u2 += AbstractC17752k.m22868u1(c17713g.f56857b[i10]);
            i10++;
        }
        return iM22868u2;
    }

    /* JADX INFO: renamed from: w */
    public static <UT, UB> UB m22789w(int i10, List<Integer> list, C17776y.c cVar, UB ub2, AbstractC17755l0<UT, UB> abstractC17755l0) {
        if (cVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!cVar.m23015a()) {
                    ub2 = (UB) m22748A(i10, iIntValue, ub2, abstractC17755l0);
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
            if (cVar.m23015a()) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub2 = (UB) m22748A(i10, iIntValue2, ub2, abstractC17755l0);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub2;
    }

    /* JADX INFO: renamed from: x */
    public static AbstractC17755l0<?, ?> m22790x(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (AbstractC17755l0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static void m22791y(AbstractC17762p abstractC17762p, AbstractC17774w abstractC17774w, AbstractC17774w abstractC17774w2) {
        C17768s c17768sMo22930c = abstractC17762p.mo22930c(abstractC17774w2);
        if (c17768sMo22930c.f56996a.isEmpty()) {
            return;
        }
        C17768s c17768sMo22931d = abstractC17762p.mo22931d(abstractC17774w);
        c17768sMo22931d.getClass();
        C17747h0 c17747h0 = c17768sMo22930c.f56996a;
        if (c17747h0.f56934b.size() > 0) {
            c17768sMo22931d.m22991g(c17747h0.m22843c(0));
            throw null;
        }
        Iterator<Map.Entry<Object, Object>> it = c17747h0.m22844d().iterator();
        if (it.hasNext()) {
            c17768sMo22931d.m22991g(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: z */
    public static boolean m22792z(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
