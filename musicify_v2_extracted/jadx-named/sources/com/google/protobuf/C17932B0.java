package com.google.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17932B0 {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f57091a = AbstractC17945I.class;

    /* JADX INFO: renamed from: b */
    public static final AbstractC17952L0<?, ?> f57092b = m23138y(false);

    /* JADX INFO: renamed from: c */
    public static final AbstractC17952L0<?, ?> f57093c = m23138y(true);

    /* JADX INFO: renamed from: d */
    public static final C17958O0 f57094d = new C17958O0();

    /* JADX INFO: renamed from: A */
    public static boolean m23094A(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: B */
    public static <UT, UB> UB m23095B(Object obj, int i10, int i11, UB ub2, AbstractC17952L0<UT, UB> abstractC17952L0) {
        if (ub2 == null) {
            ub2 = abstractC17952L0.mo23297f(obj);
        }
        abstractC17952L0.mo23296e(i10, i11, ub2);
        return ub2;
    }

    /* JADX INFO: renamed from: C */
    public static void m23096C(int i10, List<Boolean> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17995k abstractC17995k = ((C17997l) interfaceC17969U0).f57388a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.mo23602x(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17995k.f57373b;
            i12++;
        }
        abstractC17995k.mo23597S(i12);
        while (i11 < list.size()) {
            abstractC17995k.mo23601w(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m23097D(int i10, List<AbstractC17989h> list, InterfaceC17969U0 interfaceC17969U0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17997l c17997l = (C17997l) interfaceC17969U0;
        c17997l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c17997l.f57388a.mo23604z(i10, list.get(i11));
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m23098E(int i10, List<Double> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17995k abstractC17995k = ((C17997l) interfaceC17969U0).f57388a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.m23580B(i10, list.get(i11).doubleValue());
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17995k.f57373b;
            i12 += 8;
        }
        abstractC17995k.mo23597S(i12);
        while (i11 < list.size()) {
            abstractC17995k.mo23584F(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
            i11++;
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m23099F(int i10, List<Integer> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17995k abstractC17995k = ((C17997l) interfaceC17969U0).f57388a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.mo23586H(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int iM23569l = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM23569l += AbstractC17995k.m23569l(list.get(i12).intValue());
        }
        abstractC17995k.mo23597S(iM23569l);
        while (i11 < list.size()) {
            abstractC17995k.mo23587I(list.get(i11).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m23100G(int i10, List<Integer> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((C17997l) interfaceC17969U0).m23633f(i10, list, z10);
    }

    /* JADX INFO: renamed from: H */
    public static void m23101H(int i10, List<Long> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((C17997l) interfaceC17969U0).m23635h(i10, list, z10);
    }

    /* JADX INFO: renamed from: I */
    public static void m23102I(int i10, List<Float> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17995k abstractC17995k = ((C17997l) interfaceC17969U0).f57388a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.m23585G(list.get(i11).floatValue(), i10);
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17995k.f57373b;
            i12 += 4;
        }
        abstractC17995k.mo23597S(i12);
        while (i11 < list.size()) {
            abstractC17995k.mo23582D(Float.floatToRawIntBits(list.get(i11).floatValue()));
            i11++;
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m23103J(int i10, List<?> list, InterfaceC17969U0 interfaceC17969U0, InterfaceC17930A0 interfaceC17930A0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17997l c17997l = (C17997l) interfaceC17969U0;
        c17997l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c17997l.m23637j(i10, list.get(i11), interfaceC17930A0);
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m23104K(int i10, List<Integer> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17995k abstractC17995k = ((C17997l) interfaceC17969U0).f57388a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.mo23586H(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int iM23569l = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM23569l += AbstractC17995k.m23569l(list.get(i12).intValue());
        }
        abstractC17995k.mo23597S(iM23569l);
        while (i11 < list.size()) {
            abstractC17995k.mo23587I(list.get(i11).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: L */
    public static void m23105L(int i10, List<Long> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((C17997l) interfaceC17969U0).m23640m(i10, list, z10);
    }

    /* JADX INFO: renamed from: M */
    public static void m23106M(int i10, List<?> list, InterfaceC17969U0 interfaceC17969U0, InterfaceC17930A0 interfaceC17930A0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17997l c17997l = (C17997l) interfaceC17969U0;
        c17997l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c17997l.m23641n(i10, list.get(i11), interfaceC17930A0);
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m23107N(int i10, List<Integer> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17995k abstractC17995k = ((C17997l) interfaceC17969U0).f57388a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.mo23581C(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17995k.f57373b;
            i12 += 4;
        }
        abstractC17995k.mo23597S(i12);
        while (i11 < list.size()) {
            abstractC17995k.mo23582D(list.get(i11).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m23108O(int i10, List<Long> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17995k abstractC17995k = ((C17997l) interfaceC17969U0).f57388a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.mo23583E(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17995k.f57373b;
            i12 += 8;
        }
        abstractC17995k.mo23597S(i12);
        while (i11 < list.size()) {
            abstractC17995k.mo23584F(list.get(i11).longValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m23109P(int i10, List<Integer> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17995k abstractC17995k = ((C17997l) interfaceC17969U0).f57388a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                int iIntValue = list.get(i11).intValue();
                abstractC17995k.mo23596R(i10, (iIntValue >> 31) ^ (iIntValue << 1));
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int iM23576s = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            int iIntValue2 = list.get(i12).intValue();
            iM23576s += AbstractC17995k.m23576s((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        abstractC17995k.mo23597S(iM23576s);
        while (i11 < list.size()) {
            int iIntValue3 = list.get(i11).intValue();
            abstractC17995k.mo23597S((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i11++;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m23110Q(int i10, List<Long> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17995k abstractC17995k = ((C17997l) interfaceC17969U0).f57388a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                long jLongValue = list.get(i11).longValue();
                abstractC17995k.mo23598T(i10, (jLongValue >> 63) ^ (jLongValue << 1));
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int iM23578u = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long jLongValue2 = list.get(i12).longValue();
            iM23578u += AbstractC17995k.m23578u((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        abstractC17995k.mo23597S(iM23578u);
        while (i11 < list.size()) {
            long jLongValue3 = list.get(i11).longValue();
            abstractC17995k.mo23599U((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i11++;
        }
    }

    /* JADX INFO: renamed from: R */
    public static void m23111R(int i10, List<String> list, InterfaceC17969U0 interfaceC17969U0) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17997l c17997l = (C17997l) interfaceC17969U0;
        c17997l.getClass();
        boolean z10 = list instanceof InterfaceC17961Q;
        AbstractC17995k abstractC17995k = c17997l.f57388a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.mo23593O(i10, list.get(i11));
                i11++;
            }
            return;
        }
        InterfaceC17961Q interfaceC17961Q = (InterfaceC17961Q) list;
        while (i11 < list.size()) {
            Object objMo23335C = interfaceC17961Q.mo23335C(i11);
            if (objMo23335C instanceof String) {
                abstractC17995k.mo23593O(i10, (String) objMo23335C);
            } else {
                abstractC17995k.mo23604z(i10, (AbstractC17989h) objMo23335C);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: S */
    public static void m23112S(int i10, List<Integer> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17995k abstractC17995k = ((C17997l) interfaceC17969U0).f57388a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.mo23596R(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int iM23576s = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM23576s += AbstractC17995k.m23576s(list.get(i12).intValue());
        }
        abstractC17995k.mo23597S(iM23576s);
        while (i11 < list.size()) {
            abstractC17995k.mo23597S(list.get(i11).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: T */
    public static void m23113T(int i10, List<Long> list, InterfaceC17969U0 interfaceC17969U0, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC17995k abstractC17995k = ((C17997l) interfaceC17969U0).f57388a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.mo23598T(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int iM23578u = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM23578u += AbstractC17995k.m23578u(list.get(i12).longValue());
        }
        abstractC17995k.mo23597S(iM23578u);
        while (i11 < list.size()) {
            abstractC17995k.mo23599U(list.get(i11).longValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m23114a(int i10, List<AbstractC17989h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM23574q = AbstractC17995k.m23574q(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM23574q += AbstractC17995k.m23561d(list.get(i11));
        }
        return iM23574q;
    }

    /* JADX INFO: renamed from: b */
    public static int m23115b(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC17995k.m23574q(i10) * size) + m23116c(list);
    }

    /* JADX INFO: renamed from: c */
    public static int m23116c(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17947J)) {
            int iM23569l = 0;
            while (i10 < size) {
                iM23569l += AbstractC17995k.m23569l(list.get(i10).intValue());
                i10++;
            }
            return iM23569l;
        }
        C17947J c17947j = (C17947J) list;
        int iM23569l2 = 0;
        while (i10 < size) {
            iM23569l2 += AbstractC17995k.m23569l(c17947j.m23275g(i10));
            i10++;
        }
        return iM23569l2;
    }

    /* JADX INFO: renamed from: d */
    public static int m23117d(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC17995k.m23564g(i10) * size;
    }

    /* JADX INFO: renamed from: e */
    public static int m23118e(List<?> list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: f */
    public static int m23119f(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC17995k.m23565h(i10) * size;
    }

    /* JADX INFO: renamed from: g */
    public static int m23120g(List<?> list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: h */
    public static int m23121h(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC17995k.m23574q(i10) * size) + m23122i(list);
    }

    /* JADX INFO: renamed from: i */
    public static int m23122i(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17947J)) {
            int iM23569l = 0;
            while (i10 < size) {
                iM23569l += AbstractC17995k.m23569l(list.get(i10).intValue());
                i10++;
            }
            return iM23569l;
        }
        C17947J c17947j = (C17947J) list;
        int iM23569l2 = 0;
        while (i10 < size) {
            iM23569l2 += AbstractC17995k.m23569l(c17947j.m23275g(i10));
            i10++;
        }
        return iM23569l2;
    }

    /* JADX INFO: renamed from: j */
    public static int m23123j(int i10, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (AbstractC17995k.m23574q(i10) * list.size()) + m23124k(list);
    }

    /* JADX INFO: renamed from: k */
    public static int m23124k(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17966T)) {
            int iM23578u = 0;
            while (i10 < size) {
                iM23578u += AbstractC17995k.m23578u(list.get(i10).longValue());
                i10++;
            }
            return iM23578u;
        }
        C17966T c17966t = (C17966T) list;
        int iM23578u2 = 0;
        while (i10 < size) {
            iM23578u2 += AbstractC17995k.m23578u(c17966t.m23401g(i10));
            i10++;
        }
        return iM23578u2;
    }

    /* JADX INFO: renamed from: l */
    public static int m23125l(int i10, Object obj, InterfaceC17930A0 interfaceC17930A0) {
        if (obj instanceof C17957O) {
            return AbstractC17995k.m23571n((C17957O) obj) + AbstractC17995k.m23574q(i10);
        }
        int iM23574q = AbstractC17995k.m23574q(i10);
        int serializedSize = ((AbstractC17977b) ((InterfaceC17988g0) obj)).getSerializedSize(interfaceC17930A0);
        return AbstractC17995k.m23576s(serializedSize) + serializedSize + iM23574q;
    }

    /* JADX INFO: renamed from: m */
    public static int m23126m(int i10, List<?> list, InterfaceC17930A0 interfaceC17930A0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM23574q = AbstractC17995k.m23574q(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof C17957O) {
                iM23574q = AbstractC17995k.m23571n((C17957O) obj) + iM23574q;
            } else {
                int serializedSize = ((AbstractC17977b) ((InterfaceC17988g0) obj)).getSerializedSize(interfaceC17930A0);
                iM23574q = AbstractC17995k.m23576s(serializedSize) + serializedSize + iM23574q;
            }
        }
        return iM23574q;
    }

    /* JADX INFO: renamed from: n */
    public static int m23127n(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC17995k.m23574q(i10) * size) + m23128o(list);
    }

    /* JADX INFO: renamed from: o */
    public static int m23128o(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17947J)) {
            int iM23576s = 0;
            while (i10 < size) {
                int iIntValue = list.get(i10).intValue();
                iM23576s += AbstractC17995k.m23576s((iIntValue >> 31) ^ (iIntValue << 1));
                i10++;
            }
            return iM23576s;
        }
        C17947J c17947j = (C17947J) list;
        int iM23576s2 = 0;
        while (i10 < size) {
            int iM23275g = c17947j.m23275g(i10);
            iM23576s2 += AbstractC17995k.m23576s((iM23275g >> 31) ^ (iM23275g << 1));
            i10++;
        }
        return iM23576s2;
    }

    /* JADX INFO: renamed from: p */
    public static int m23129p(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC17995k.m23574q(i10) * size) + m23130q(list);
    }

    /* JADX INFO: renamed from: q */
    public static int m23130q(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17966T)) {
            int iM23578u = 0;
            while (i10 < size) {
                long jLongValue = list.get(i10).longValue();
                iM23578u += AbstractC17995k.m23578u((jLongValue >> 63) ^ (jLongValue << 1));
                i10++;
            }
            return iM23578u;
        }
        C17966T c17966t = (C17966T) list;
        int iM23578u2 = 0;
        while (i10 < size) {
            long jM23401g = c17966t.m23401g(i10);
            iM23578u2 += AbstractC17995k.m23578u((jM23401g >> 63) ^ (jM23401g << 1));
            i10++;
        }
        return iM23578u2;
    }

    /* JADX INFO: renamed from: r */
    public static int m23131r(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iM23574q = AbstractC17995k.m23574q(i10) * size;
        if (!(list instanceof InterfaceC17961Q)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iM23574q = (obj instanceof AbstractC17989h ? AbstractC17995k.m23561d((AbstractC17989h) obj) : AbstractC17995k.m23573p((String) obj)) + iM23574q;
                i11++;
            }
            return iM23574q;
        }
        InterfaceC17961Q interfaceC17961Q = (InterfaceC17961Q) list;
        while (i11 < size) {
            Object objMo23335C = interfaceC17961Q.mo23335C(i11);
            iM23574q = (objMo23335C instanceof AbstractC17989h ? AbstractC17995k.m23561d((AbstractC17989h) objMo23335C) : AbstractC17995k.m23573p((String) objMo23335C)) + iM23574q;
            i11++;
        }
        return iM23574q;
    }

    /* JADX INFO: renamed from: s */
    public static int m23132s(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC17995k.m23574q(i10) * size) + m23133t(list);
    }

    /* JADX INFO: renamed from: t */
    public static int m23133t(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17947J)) {
            int iM23576s = 0;
            while (i10 < size) {
                iM23576s += AbstractC17995k.m23576s(list.get(i10).intValue());
                i10++;
            }
            return iM23576s;
        }
        C17947J c17947j = (C17947J) list;
        int iM23576s2 = 0;
        while (i10 < size) {
            iM23576s2 += AbstractC17995k.m23576s(c17947j.m23275g(i10));
            i10++;
        }
        return iM23576s2;
    }

    /* JADX INFO: renamed from: u */
    public static int m23134u(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC17995k.m23574q(i10) * size) + m23135v(list);
    }

    /* JADX INFO: renamed from: v */
    public static int m23135v(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17966T)) {
            int iM23578u = 0;
            while (i10 < size) {
                iM23578u += AbstractC17995k.m23578u(list.get(i10).longValue());
                i10++;
            }
            return iM23578u;
        }
        C17966T c17966t = (C17966T) list;
        int iM23578u2 = 0;
        while (i10 < size) {
            iM23578u2 += AbstractC17995k.m23578u(c17966t.m23401g(i10));
            i10++;
        }
        return iM23578u2;
    }

    /* JADX INFO: renamed from: w */
    public static <UT, UB> UB m23136w(Object obj, int i10, List<Integer> list, C17949K.e eVar, UB ub2, AbstractC17952L0<UT, UB> abstractC17952L0) {
        if (eVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.mo23279a(iIntValue)) {
                    ub2 = (UB) m23095B(obj, i10, iIntValue, ub2, abstractC17952L0);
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
            if (eVar.mo23279a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub2 = (UB) m23095B(obj, i10, iIntValue2, ub2, abstractC17952L0);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub2;
    }

    /* JADX INFO: renamed from: x */
    public static Object m23137x(Class<?> cls, String str) {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append("$");
            StringBuilder sb3 = new StringBuilder();
            boolean z10 = true;
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if ('a' > cCharAt || cCharAt > 'z') {
                    if ('A' > cCharAt || cCharAt > 'Z') {
                        if ('0' <= cCharAt && cCharAt <= '9') {
                            sb3.append(cCharAt);
                        }
                        z10 = true;
                    } else if (i10 != 0 || z10) {
                        sb3.append(cCharAt);
                    } else {
                        sb3.append((char) (cCharAt + ' '));
                    }
                } else if (z10) {
                    sb3.append((char) (cCharAt - ' '));
                } else {
                    sb3.append(cCharAt);
                }
                z10 = false;
            }
            sb2.append(sb3.toString());
            sb2.append("DefaultEntryHolder");
            Field[] declaredFields = Class.forName(sb2.toString()).getDeclaredFields();
            if (declaredFields.length == 1) {
                return C17963R0.f57286c.mo23363l(declaredFields[0]);
            }
            throw new IllegalStateException("Unable to look up map field default entry holder class for " + str + " in " + cls.getName());
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: y */
    public static AbstractC17952L0<?, ?> m23138y(boolean z10) {
        if (C17960P0.class != 0) {
            try {
                return (AbstractC17952L0) C17960P0.class.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
            } catch (Throwable unused) {
            }
        }
        return null;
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
    /* JADX INFO: renamed from: z */
    public static <T, FT extends C17935D.c<FT>> void m23139z(AbstractC18023y<FT> abstractC18023y, T t9, T t10) {
        C17938E0<T, Object> c17938e0;
        C17935D<T> c17935dMo23077c = abstractC18023y.mo23077c(t10);
        if (c17935dMo23077c.f57114a.isEmpty()) {
            return;
        }
        C17935D<T> c17935dMo23078d = abstractC18023y.mo23078d(t9);
        c17935dMo23078d.getClass();
        int i10 = 0;
        while (true) {
            c17938e0 = c17935dMo23077c.f57114a;
            if (i10 >= c17938e0.f57128b.size()) {
                break;
            }
            c17935dMo23078d.m23176r(c17938e0.m23209c(i10));
            i10++;
        }
        Iterator<T> it = c17938e0.m23210d().iterator();
        while (it.hasNext()) {
            c17935dMo23078d.m23176r((Map.Entry) it.next());
        }
    }
}
