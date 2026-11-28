package com.google.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f55615a = I.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final L0<?, ?> f55616b = y(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final L0<?, ?> f55617c = y(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O0 f55618d = new O0();

    public static boolean A(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static <UT, UB> UB B(Object obj, int i10, int i11, UB ub2, L0<UT, UB> l10) {
        if (ub2 == null) {
            ub2 = l10.f(obj);
        }
        l10.e(i10, i11, ub2);
        return ub2;
    }

    public static void C(int i10, List<Boolean> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4896k abstractC4896k = ((C4898l) u9).f55908a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.x(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4896k.f55893b;
            i12++;
        }
        abstractC4896k.S(i12);
        while (i11 < list.size()) {
            abstractC4896k.w(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public static void D(int i10, List<AbstractC4890h> list, U0 u9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4898l c4898l = (C4898l) u9;
        c4898l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c4898l.f55908a.z(i10, list.get(i11));
        }
    }

    public static void E(int i10, List<Double> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4896k abstractC4896k = ((C4898l) u9).f55908a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.B(i10, list.get(i11).doubleValue());
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4896k.f55893b;
            i12 += 8;
        }
        abstractC4896k.S(i12);
        while (i11 < list.size()) {
            abstractC4896k.F(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
            i11++;
        }
    }

    public static void F(int i10, List<Integer> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4896k abstractC4896k = ((C4898l) u9).f55908a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.H(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int iL = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iL += AbstractC4896k.l(list.get(i12).intValue());
        }
        abstractC4896k.S(iL);
        while (i11 < list.size()) {
            abstractC4896k.I(list.get(i11).intValue());
            i11++;
        }
    }

    public static void G(int i10, List<Integer> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((C4898l) u9).f(i10, list, z10);
    }

    public static void H(int i10, List<Long> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((C4898l) u9).h(i10, list, z10);
    }

    public static void I(int i10, List<Float> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4896k abstractC4896k = ((C4898l) u9).f55908a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.G(list.get(i11).floatValue(), i10);
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4896k.f55893b;
            i12 += 4;
        }
        abstractC4896k.S(i12);
        while (i11 < list.size()) {
            abstractC4896k.D(Float.floatToRawIntBits(list.get(i11).floatValue()));
            i11++;
        }
    }

    public static void J(int i10, List<?> list, U0 u9, A0 a10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4898l c4898l = (C4898l) u9;
        c4898l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c4898l.j(i10, list.get(i11), a10);
        }
    }

    public static void K(int i10, List<Integer> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4896k abstractC4896k = ((C4898l) u9).f55908a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.H(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int iL = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iL += AbstractC4896k.l(list.get(i12).intValue());
        }
        abstractC4896k.S(iL);
        while (i11 < list.size()) {
            abstractC4896k.I(list.get(i11).intValue());
            i11++;
        }
    }

    public static void L(int i10, List<Long> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((C4898l) u9).m(i10, list, z10);
    }

    public static void M(int i10, List<?> list, U0 u9, A0 a10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4898l c4898l = (C4898l) u9;
        c4898l.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c4898l.n(i10, list.get(i11), a10);
        }
    }

    public static void N(int i10, List<Integer> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4896k abstractC4896k = ((C4898l) u9).f55908a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.C(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4896k.f55893b;
            i12 += 4;
        }
        abstractC4896k.S(i12);
        while (i11 < list.size()) {
            abstractC4896k.D(list.get(i11).intValue());
            i11++;
        }
    }

    public static void O(int i10, List<Long> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4896k abstractC4896k = ((C4898l) u9).f55908a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.E(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4896k.f55893b;
            i12 += 8;
        }
        abstractC4896k.S(i12);
        while (i11 < list.size()) {
            abstractC4896k.F(list.get(i11).longValue());
            i11++;
        }
    }

    public static void P(int i10, List<Integer> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4896k abstractC4896k = ((C4898l) u9).f55908a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                int iIntValue = list.get(i11).intValue();
                abstractC4896k.R(i10, (iIntValue >> 31) ^ (iIntValue << 1));
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int iS = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            int iIntValue2 = list.get(i12).intValue();
            iS += AbstractC4896k.s((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        abstractC4896k.S(iS);
        while (i11 < list.size()) {
            int iIntValue3 = list.get(i11).intValue();
            abstractC4896k.S((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i11++;
        }
    }

    public static void Q(int i10, List<Long> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4896k abstractC4896k = ((C4898l) u9).f55908a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                long jLongValue = list.get(i11).longValue();
                abstractC4896k.T(i10, (jLongValue >> 63) ^ (jLongValue << 1));
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int iU = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long jLongValue2 = list.get(i12).longValue();
            iU += AbstractC4896k.u((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        abstractC4896k.S(iU);
        while (i11 < list.size()) {
            long jLongValue3 = list.get(i11).longValue();
            abstractC4896k.U((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i11++;
        }
    }

    public static void R(int i10, List<String> list, U0 u9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4898l c4898l = (C4898l) u9;
        c4898l.getClass();
        boolean z10 = list instanceof Q;
        AbstractC4896k abstractC4896k = c4898l.f55908a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.O(i10, list.get(i11));
                i11++;
            }
            return;
        }
        Q q2 = (Q) list;
        while (i11 < list.size()) {
            Object objC = q2.C(i11);
            if (objC instanceof String) {
                abstractC4896k.O(i10, (String) objC);
            } else {
                abstractC4896k.z(i10, (AbstractC4890h) objC);
            }
            i11++;
        }
    }

    public static void S(int i10, List<Integer> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4896k abstractC4896k = ((C4898l) u9).f55908a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.R(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int iS = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iS += AbstractC4896k.s(list.get(i12).intValue());
        }
        abstractC4896k.S(iS);
        while (i11 < list.size()) {
            abstractC4896k.S(list.get(i11).intValue());
            i11++;
        }
    }

    public static void T(int i10, List<Long> list, U0 u9, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC4896k abstractC4896k = ((C4898l) u9).f55908a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.T(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int iU = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iU += AbstractC4896k.u(list.get(i12).longValue());
        }
        abstractC4896k.S(iU);
        while (i11 < list.size()) {
            abstractC4896k.U(list.get(i11).longValue());
            i11++;
        }
    }

    public static int a(int i10, List<AbstractC4890h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ = AbstractC4896k.q(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iQ += AbstractC4896k.d(list.get(i11));
        }
        return iQ;
    }

    public static int b(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4896k.q(i10) * size) + c(list);
    }

    public static int c(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof J)) {
            int iL = 0;
            while (i10 < size) {
                iL += AbstractC4896k.l(list.get(i10).intValue());
                i10++;
            }
            return iL;
        }
        J j10 = (J) list;
        int iL2 = 0;
        while (i10 < size) {
            iL2 += AbstractC4896k.l(j10.g(i10));
            i10++;
        }
        return iL2;
    }

    public static int d(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC4896k.g(i10) * size;
    }

    public static int e(List<?> list) {
        return list.size() * 4;
    }

    public static int f(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC4896k.h(i10) * size;
    }

    public static int g(List<?> list) {
        return list.size() * 8;
    }

    public static int h(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4896k.q(i10) * size) + i(list);
    }

    public static int i(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof J)) {
            int iL = 0;
            while (i10 < size) {
                iL += AbstractC4896k.l(list.get(i10).intValue());
                i10++;
            }
            return iL;
        }
        J j10 = (J) list;
        int iL2 = 0;
        while (i10 < size) {
            iL2 += AbstractC4896k.l(j10.g(i10));
            i10++;
        }
        return iL2;
    }

    public static int j(int i10, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (AbstractC4896k.q(i10) * list.size()) + k(list);
    }

    public static int k(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof T)) {
            int iU = 0;
            while (i10 < size) {
                iU += AbstractC4896k.u(list.get(i10).longValue());
                i10++;
            }
            return iU;
        }
        T t9 = (T) list;
        int iU2 = 0;
        while (i10 < size) {
            iU2 += AbstractC4896k.u(t9.g(i10));
            i10++;
        }
        return iU2;
    }

    public static int l(int i10, Object obj, A0 a10) {
        if (obj instanceof O) {
            return AbstractC4896k.n((O) obj) + AbstractC4896k.q(i10);
        }
        int iQ = AbstractC4896k.q(i10);
        int serializedSize = ((AbstractC4878b) ((InterfaceC4889g0) obj)).getSerializedSize(a10);
        return AbstractC4896k.s(serializedSize) + serializedSize + iQ;
    }

    public static int m(int i10, List<?> list, A0 a10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ = AbstractC4896k.q(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof O) {
                iQ = AbstractC4896k.n((O) obj) + iQ;
            } else {
                int serializedSize = ((AbstractC4878b) ((InterfaceC4889g0) obj)).getSerializedSize(a10);
                iQ = AbstractC4896k.s(serializedSize) + serializedSize + iQ;
            }
        }
        return iQ;
    }

    public static int n(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4896k.q(i10) * size) + o(list);
    }

    public static int o(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof J)) {
            int iS = 0;
            while (i10 < size) {
                int iIntValue = list.get(i10).intValue();
                iS += AbstractC4896k.s((iIntValue >> 31) ^ (iIntValue << 1));
                i10++;
            }
            return iS;
        }
        J j10 = (J) list;
        int iS2 = 0;
        while (i10 < size) {
            int iG = j10.g(i10);
            iS2 += AbstractC4896k.s((iG >> 31) ^ (iG << 1));
            i10++;
        }
        return iS2;
    }

    public static int p(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4896k.q(i10) * size) + q(list);
    }

    public static int q(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof T)) {
            int iU = 0;
            while (i10 < size) {
                long jLongValue = list.get(i10).longValue();
                iU += AbstractC4896k.u((jLongValue >> 63) ^ (jLongValue << 1));
                i10++;
            }
            return iU;
        }
        T t9 = (T) list;
        int iU2 = 0;
        while (i10 < size) {
            long jG = t9.g(i10);
            iU2 += AbstractC4896k.u((jG >> 63) ^ (jG << 1));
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
        int iQ = AbstractC4896k.q(i10) * size;
        if (!(list instanceof Q)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iQ = (obj instanceof AbstractC4890h ? AbstractC4896k.d((AbstractC4890h) obj) : AbstractC4896k.p((String) obj)) + iQ;
                i11++;
            }
            return iQ;
        }
        Q q2 = (Q) list;
        while (i11 < size) {
            Object objC = q2.C(i11);
            iQ = (objC instanceof AbstractC4890h ? AbstractC4896k.d((AbstractC4890h) objC) : AbstractC4896k.p((String) objC)) + iQ;
            i11++;
        }
        return iQ;
    }

    public static int s(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4896k.q(i10) * size) + t(list);
    }

    public static int t(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof J)) {
            int iS = 0;
            while (i10 < size) {
                iS += AbstractC4896k.s(list.get(i10).intValue());
                i10++;
            }
            return iS;
        }
        J j10 = (J) list;
        int iS2 = 0;
        while (i10 < size) {
            iS2 += AbstractC4896k.s(j10.g(i10));
            i10++;
        }
        return iS2;
    }

    public static int u(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC4896k.q(i10) * size) + v(list);
    }

    public static int v(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof T)) {
            int iU = 0;
            while (i10 < size) {
                iU += AbstractC4896k.u(list.get(i10).longValue());
                i10++;
            }
            return iU;
        }
        T t9 = (T) list;
        int iU2 = 0;
        while (i10 < size) {
            iU2 += AbstractC4896k.u(t9.g(i10));
            i10++;
        }
        return iU2;
    }

    public static <UT, UB> UB w(Object obj, int i10, List<Integer> list, K.e eVar, UB ub2, L0<UT, UB> l10) {
        if (eVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.a(iIntValue)) {
                    ub2 = (UB) B(obj, i10, iIntValue, ub2, l10);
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
            if (eVar.a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub2 = (UB) B(obj, i10, iIntValue2, ub2, l10);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub2;
    }

    public static Object x(Class<?> cls, String str) {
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
                return R0.f55808c.l(declaredFields[0]);
            }
            throw new IllegalStateException("Unable to look up map field default entry holder class for " + str + " in " + cls.getName());
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static L0<?, ?> y(boolean z10) {
        if (P0.class != 0) {
            try {
                return (L0) P0.class.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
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
    public static <T, FT extends D.c<FT>> void z(AbstractC4920y<FT> abstractC4920y, T t9, T t10) {
        E0<T, Object> e10;
        D<T> dC = abstractC4920y.c(t10);
        if (dC.f55637a.isEmpty()) {
            return;
        }
        D<T> d10 = abstractC4920y.d(t9);
        d10.getClass();
        int i10 = 0;
        while (true) {
            e10 = dC.f55637a;
            if (i10 >= e10.f55651b.size()) {
                break;
            }
            d10.r(e10.c(i10));
            i10++;
        }
        Iterator<T> it = e10.d().iterator();
        while (it.hasNext()) {
            d10.r((Map.Entry) it.next());
        }
    }
}
