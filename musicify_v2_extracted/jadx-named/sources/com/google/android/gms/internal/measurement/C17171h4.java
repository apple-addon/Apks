package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17171h4 {
    /* JADX INFO: renamed from: a */
    public static void m21499a(int i10, List<Boolean> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17079V2;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.m21441x1(i10, list.get(i11).booleanValue());
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC17147e3.f55166c;
                i12++;
            }
            aVar.m21431E1(i12);
            while (i11 < list.size()) {
                aVar.m21435q1(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C17079V2 c17079v2 = (C17079V2) list;
        if (!z10) {
            while (i11 < c17079v2.f55066c) {
                c17079v2.m21339e(i11);
                aVar.m21441x1(i10, c17079v2.f55065b[i11]);
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17079v2.f55066c; i15++) {
            c17079v2.m21339e(i15);
            boolean z12 = c17079v2.f55065b[i15];
            Logger logger2 = AbstractC17147e3.f55166c;
            i14++;
        }
        aVar.m21431E1(i14);
        while (i11 < c17079v2.f55066c) {
            c17079v2.m21339e(i11);
            aVar.m21435q1(c17079v2.f55065b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21500b(C17191k3 c17191k3, Object obj, Object obj2) {
        c17191k3.getClass();
        C17205m3<AbstractC17254t3.c> c17205m3 = ((AbstractC17254t3.d) obj2).zzc;
        if (c17205m3.f55265a.isEmpty()) {
            return;
        }
        C17205m3<AbstractC17254t3.c> c17205m3M21729t = ((AbstractC17254t3.d) obj).m21729t();
        c17205m3M21729t.getClass();
        C17178i4 c17178i4 = c17205m3.f55265a;
        if (c17178i4.f55201b > 0) {
            c17205m3M21729t.m21608b(c17178i4.m21467b(0));
            throw null;
        }
        Iterator it = c17178i4.m21470f().iterator();
        if (it.hasNext()) {
            c17205m3M21729t.m21608b((Map.Entry) it.next());
            throw null;
        }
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
    /* JADX INFO: renamed from: c */
    public static void m21501c(Object obj, Object obj2) {
        AbstractC17254t3 abstractC17254t3 = (AbstractC17254t3) obj;
        C17220o4 c17220o4 = abstractC17254t3.zzb;
        C17220o4 c17220o5 = ((AbstractC17254t3) obj2).zzb;
        C17220o4 c17220o6 = C17220o4.f55276f;
        if (!c17220o6.equals(c17220o5)) {
            if (c17220o6.equals(c17220o4)) {
                int i10 = c17220o4.f55277a + c17220o5.f55277a;
                int[] iArrCopyOf = Arrays.copyOf(c17220o4.f55278b, i10);
                System.arraycopy(c17220o5.f55278b, 0, iArrCopyOf, c17220o4.f55277a, c17220o5.f55277a);
                Object[] objArrCopyOf = Arrays.copyOf(c17220o4.f55279c, i10);
                System.arraycopy(c17220o5.f55279c, 0, objArrCopyOf, c17220o4.f55277a, c17220o5.f55277a);
                c17220o4 = new C17220o4(i10, iArrCopyOf, objArrCopyOf, true);
            } else {
                c17220o4.getClass();
                if (!c17220o5.equals(c17220o6)) {
                    if (!c17220o4.f55281e) {
                        throw new UnsupportedOperationException();
                    }
                    int i11 = c17220o4.f55277a + c17220o5.f55277a;
                    c17220o4.m21626b(i11);
                    System.arraycopy(c17220o5.f55278b, 0, c17220o4.f55278b, c17220o4.f55277a, c17220o5.f55277a);
                    System.arraycopy(c17220o5.f55279c, 0, c17220o4.f55279c, c17220o4.f55277a, c17220o5.f55277a);
                    c17220o4.f55277a = i11;
                }
            }
        }
        abstractC17254t3.zzb = c17220o4;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m21502d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static int m21503e(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17275w3)) {
            int iM21423k1 = 0;
            while (i10 < size) {
                iM21423k1 += AbstractC17147e3.m21423k1(list.get(i10).intValue());
                i10++;
            }
            return iM21423k1;
        }
        C17275w3 c17275w3 = (C17275w3) list;
        int iM21423k2 = 0;
        while (i10 < size) {
            iM21423k2 += AbstractC17147e3.m21423k1(c17275w3.m21743d(i10));
            i10++;
        }
        return iM21423k2;
    }

    /* JADX INFO: renamed from: f */
    public static void m21504f(int i10, List<Double> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17155f3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    double dDoubleValue = list.get(i11).doubleValue();
                    aVar.getClass();
                    aVar.m21438u1(i10, Double.doubleToRawLongBits(dDoubleValue));
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC17147e3.f55166c;
                i12 += 8;
            }
            aVar.m21431E1(i12);
            while (i11 < list.size()) {
                aVar.m21442y1(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
                i11++;
            }
            return;
        }
        C17155f3 c17155f3 = (C17155f3) list;
        if (!z10) {
            while (i11 < c17155f3.f55186c) {
                c17155f3.m21446e(i11);
                double d10 = c17155f3.f55185b[i11];
                aVar.getClass();
                aVar.m21438u1(i10, Double.doubleToRawLongBits(d10));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17155f3.f55186c; i15++) {
            c17155f3.m21446e(i15);
            double d11 = c17155f3.f55185b[i15];
            Logger logger2 = AbstractC17147e3.f55166c;
            i14 += 8;
        }
        aVar.m21431E1(i14);
        while (i11 < c17155f3.f55186c) {
            c17155f3.m21446e(i11);
            aVar.m21442y1(Double.doubleToRawLongBits(c17155f3.f55185b[i11]));
            i11++;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m21505g(int i10, List<Integer> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17275w3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.m21428B1(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int iM21423k1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM21423k1 += AbstractC17147e3.m21423k1(list.get(i12).intValue());
            }
            aVar.m21431E1(iM21423k1);
            while (i11 < list.size()) {
                aVar.m21427A1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C17275w3 c17275w3 = (C17275w3) list;
        if (!z10) {
            while (i11 < c17275w3.f55361c) {
                aVar.m21428B1(i10, c17275w3.m21743d(i11));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int iM21423k2 = 0;
        for (int i13 = 0; i13 < c17275w3.f55361c; i13++) {
            iM21423k2 += AbstractC17147e3.m21423k1(c17275w3.m21743d(i13));
        }
        aVar.m21431E1(iM21423k2);
        while (i11 < c17275w3.f55361c) {
            aVar.m21427A1(c17275w3.m21743d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m21506h(int i10, List<Integer> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17275w3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.m21437t1(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC17147e3.f55166c;
                i12 += 4;
            }
            aVar.m21431E1(i12);
            while (i11 < list.size()) {
                aVar.m21436r1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C17275w3 c17275w3 = (C17275w3) list;
        if (!z10) {
            while (i11 < c17275w3.f55361c) {
                aVar.m21437t1(i10, c17275w3.m21743d(i11));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17275w3.f55361c; i15++) {
            c17275w3.m21743d(i15);
            Logger logger2 = AbstractC17147e3.f55166c;
            i14 += 4;
        }
        aVar.m21431E1(i14);
        while (i11 < c17275w3.f55361c) {
            aVar.m21436r1(c17275w3.m21743d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m21507i(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17275w3)) {
            int iM21423k1 = 0;
            while (i10 < size) {
                iM21423k1 += AbstractC17147e3.m21423k1(list.get(i10).intValue());
                i10++;
            }
            return iM21423k1;
        }
        C17275w3 c17275w3 = (C17275w3) list;
        int iM21423k2 = 0;
        while (i10 < size) {
            iM21423k2 += AbstractC17147e3.m21423k1(c17275w3.m21743d(i10));
            i10++;
        }
        return iM21423k2;
    }

    /* JADX INFO: renamed from: j */
    public static void m21508j(int i10, List<Long> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17011L3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.m21438u1(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC17147e3.f55166c;
                i12 += 8;
            }
            aVar.m21431E1(i12);
            while (i11 < list.size()) {
                aVar.m21442y1(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        C17011L3 c17011l3 = (C17011L3) list;
        if (!z10) {
            while (i11 < c17011l3.f54993c) {
                aVar.m21438u1(i10, c17011l3.m20986e(i11));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17011l3.f54993c; i15++) {
            c17011l3.m20986e(i15);
            Logger logger2 = AbstractC17147e3.f55166c;
            i14 += 8;
        }
        aVar.m21431E1(i14);
        while (i11 < c17011l3.f54993c) {
            aVar.m21442y1(c17011l3.m20986e(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m21509k(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17011L3)) {
            int iM21423k1 = 0;
            while (i10 < size) {
                iM21423k1 += AbstractC17147e3.m21423k1(list.get(i10).longValue());
                i10++;
            }
            return iM21423k1;
        }
        C17011L3 c17011l3 = (C17011L3) list;
        int iM21423k2 = 0;
        while (i10 < size) {
            iM21423k2 += AbstractC17147e3.m21423k1(c17011l3.m20986e(i10));
            i10++;
        }
        return iM21423k2;
    }

    /* JADX INFO: renamed from: l */
    public static void m21510l(int i10, List<Float> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17247s3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    float fFloatValue = list.get(i11).floatValue();
                    aVar.getClass();
                    aVar.m21437t1(i10, Float.floatToRawIntBits(fFloatValue));
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC17147e3.f55166c;
                i12 += 4;
            }
            aVar.m21431E1(i12);
            while (i11 < list.size()) {
                aVar.m21436r1(Float.floatToRawIntBits(list.get(i11).floatValue()));
                i11++;
            }
            return;
        }
        C17247s3 c17247s3 = (C17247s3) list;
        if (!z10) {
            while (i11 < c17247s3.f55322c) {
                c17247s3.m21687e(i11);
                float f10 = c17247s3.f55321b[i11];
                aVar.getClass();
                aVar.m21437t1(i10, Float.floatToRawIntBits(f10));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17247s3.f55322c; i15++) {
            c17247s3.m21687e(i15);
            float f11 = c17247s3.f55321b[i15];
            Logger logger2 = AbstractC17147e3.f55166c;
            i14 += 4;
        }
        aVar.m21431E1(i14);
        while (i11 < c17247s3.f55322c) {
            c17247s3.m21687e(i11);
            aVar.m21436r1(Float.floatToRawIntBits(c17247s3.f55321b[i11]));
            i11++;
        }
    }

    /* JADX INFO: renamed from: m */
    public static int m21511m(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17275w3)) {
            int iM21425m1 = 0;
            while (i10 < size) {
                int iIntValue = list.get(i10).intValue();
                iM21425m1 += AbstractC17147e3.m21425m1((iIntValue >> 31) ^ (iIntValue << 1));
                i10++;
            }
            return iM21425m1;
        }
        C17275w3 c17275w3 = (C17275w3) list;
        int iM21425m2 = 0;
        while (i10 < size) {
            int iM21743d = c17275w3.m21743d(i10);
            iM21425m2 += AbstractC17147e3.m21425m1((iM21743d >> 31) ^ (iM21743d << 1));
            i10++;
        }
        return iM21425m2;
    }

    /* JADX INFO: renamed from: n */
    public static void m21512n(int i10, List<Integer> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17275w3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.m21428B1(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int iM21423k1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM21423k1 += AbstractC17147e3.m21423k1(list.get(i12).intValue());
            }
            aVar.m21431E1(iM21423k1);
            while (i11 < list.size()) {
                aVar.m21427A1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C17275w3 c17275w3 = (C17275w3) list;
        if (!z10) {
            while (i11 < c17275w3.f55361c) {
                aVar.m21428B1(i10, c17275w3.m21743d(i11));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int iM21423k2 = 0;
        for (int i13 = 0; i13 < c17275w3.f55361c; i13++) {
            iM21423k2 += AbstractC17147e3.m21423k1(c17275w3.m21743d(i13));
        }
        aVar.m21431E1(iM21423k2);
        while (i11 < c17275w3.f55361c) {
            aVar.m21427A1(c17275w3.m21743d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: o */
    public static int m21513o(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17011L3)) {
            int iM21423k1 = 0;
            while (i10 < size) {
                long jLongValue = list.get(i10).longValue();
                iM21423k1 += AbstractC17147e3.m21423k1((jLongValue >> 63) ^ (jLongValue << 1));
                i10++;
            }
            return iM21423k1;
        }
        C17011L3 c17011l3 = (C17011L3) list;
        int iM21423k2 = 0;
        while (i10 < size) {
            long jM20986e = c17011l3.m20986e(i10);
            iM21423k2 += AbstractC17147e3.m21423k1((jM20986e >> 63) ^ (jM20986e << 1));
            i10++;
        }
        return iM21423k2;
    }

    /* JADX INFO: renamed from: p */
    public static void m21514p(int i10, List<Long> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17011L3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.m21429C1(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int iM21423k1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM21423k1 += AbstractC17147e3.m21423k1(list.get(i12).longValue());
            }
            aVar.m21431E1(iM21423k1);
            while (i11 < list.size()) {
                aVar.m21430D1(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        C17011L3 c17011l3 = (C17011L3) list;
        if (!z10) {
            while (i11 < c17011l3.f54993c) {
                aVar.m21429C1(i10, c17011l3.m20986e(i11));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int iM21423k2 = 0;
        for (int i13 = 0; i13 < c17011l3.f54993c; i13++) {
            iM21423k2 += AbstractC17147e3.m21423k1(c17011l3.m20986e(i13));
        }
        aVar.m21431E1(iM21423k2);
        while (i11 < c17011l3.f54993c) {
            aVar.m21430D1(c17011l3.m20986e(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static int m21515q(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17275w3)) {
            int iM21425m1 = 0;
            while (i10 < size) {
                iM21425m1 += AbstractC17147e3.m21425m1(list.get(i10).intValue());
                i10++;
            }
            return iM21425m1;
        }
        C17275w3 c17275w3 = (C17275w3) list;
        int iM21425m2 = 0;
        while (i10 < size) {
            iM21425m2 += AbstractC17147e3.m21425m1(c17275w3.m21743d(i10));
            i10++;
        }
        return iM21425m2;
    }

    /* JADX INFO: renamed from: r */
    public static void m21516r(int i10, List<Integer> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17275w3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.m21437t1(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC17147e3.f55166c;
                i12 += 4;
            }
            aVar.m21431E1(i12);
            while (i11 < list.size()) {
                aVar.m21436r1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C17275w3 c17275w3 = (C17275w3) list;
        if (!z10) {
            while (i11 < c17275w3.f55361c) {
                aVar.m21437t1(i10, c17275w3.m21743d(i11));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17275w3.f55361c; i15++) {
            c17275w3.m21743d(i15);
            Logger logger2 = AbstractC17147e3.f55166c;
            i14 += 4;
        }
        aVar.m21431E1(i14);
        while (i11 < c17275w3.f55361c) {
            aVar.m21436r1(c17275w3.m21743d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static int m21517s(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C17011L3)) {
            int iM21423k1 = 0;
            while (i10 < size) {
                iM21423k1 += AbstractC17147e3.m21423k1(list.get(i10).longValue());
                i10++;
            }
            return iM21423k1;
        }
        C17011L3 c17011l3 = (C17011L3) list;
        int iM21423k2 = 0;
        while (i10 < size) {
            iM21423k2 += AbstractC17147e3.m21423k1(c17011l3.m20986e(i10));
            i10++;
        }
        return iM21423k2;
    }

    /* JADX INFO: renamed from: t */
    public static void m21518t(int i10, List<Long> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17011L3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.m21438u1(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC17147e3.f55166c;
                i12 += 8;
            }
            aVar.m21431E1(i12);
            while (i11 < list.size()) {
                aVar.m21442y1(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        C17011L3 c17011l3 = (C17011L3) list;
        if (!z10) {
            while (i11 < c17011l3.f54993c) {
                aVar.m21438u1(i10, c17011l3.m20986e(i11));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c17011l3.f54993c; i15++) {
            c17011l3.m20986e(i15);
            Logger logger2 = AbstractC17147e3.f55166c;
            i14 += 8;
        }
        aVar.m21431E1(i14);
        while (i11 < c17011l3.f54993c) {
            aVar.m21442y1(c17011l3.m20986e(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m21519u(int i10, List<Integer> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17275w3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = list.get(i11).intValue();
                    aVar.m21433G1(i10, (iIntValue >> 31) ^ (iIntValue << 1));
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int iM21425m1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = list.get(i12).intValue();
                iM21425m1 += AbstractC17147e3.m21425m1((iIntValue2 >> 31) ^ (iIntValue2 << 1));
            }
            aVar.m21431E1(iM21425m1);
            while (i11 < list.size()) {
                int iIntValue3 = list.get(i11).intValue();
                aVar.m21431E1((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                i11++;
            }
            return;
        }
        C17275w3 c17275w3 = (C17275w3) list;
        if (!z10) {
            while (i11 < c17275w3.f55361c) {
                int iM21743d = c17275w3.m21743d(i11);
                aVar.m21433G1(i10, (iM21743d >> 31) ^ (iM21743d << 1));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int iM21425m2 = 0;
        for (int i13 = 0; i13 < c17275w3.f55361c; i13++) {
            int iM21743d2 = c17275w3.m21743d(i13);
            iM21425m2 += AbstractC17147e3.m21425m1((iM21743d2 >> 31) ^ (iM21743d2 << 1));
        }
        aVar.m21431E1(iM21425m2);
        while (i11 < c17275w3.f55361c) {
            int iM21743d3 = c17275w3.m21743d(i11);
            aVar.m21431E1((iM21743d3 >> 31) ^ (iM21743d3 << 1));
            i11++;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m21520v(int i10, List<Long> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17011L3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = list.get(i11).longValue();
                    aVar.m21429C1(i10, (jLongValue >> 63) ^ (jLongValue << 1));
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int iM21423k1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = list.get(i12).longValue();
                iM21423k1 += AbstractC17147e3.m21423k1((jLongValue2 >> 63) ^ (jLongValue2 << 1));
            }
            aVar.m21431E1(iM21423k1);
            while (i11 < list.size()) {
                long jLongValue3 = list.get(i11).longValue();
                aVar.m21430D1((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                i11++;
            }
            return;
        }
        C17011L3 c17011l3 = (C17011L3) list;
        if (!z10) {
            while (i11 < c17011l3.f54993c) {
                long jM20986e = c17011l3.m20986e(i11);
                aVar.m21429C1(i10, (jM20986e >> 63) ^ (jM20986e << 1));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int iM21423k2 = 0;
        for (int i13 = 0; i13 < c17011l3.f54993c; i13++) {
            long jM20986e2 = c17011l3.m20986e(i13);
            iM21423k2 += AbstractC17147e3.m21423k1((jM20986e2 >> 63) ^ (jM20986e2 << 1));
        }
        aVar.m21431E1(iM21423k2);
        while (i11 < c17011l3.f54993c) {
            long jM20986e3 = c17011l3.m20986e(i11);
            aVar.m21430D1((jM20986e3 >> 63) ^ (jM20986e3 << 1));
            i11++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m21521w(int i10, List<Integer> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17275w3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.m21433G1(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int iM21425m1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM21425m1 += AbstractC17147e3.m21425m1(list.get(i12).intValue());
            }
            aVar.m21431E1(iM21425m1);
            while (i11 < list.size()) {
                aVar.m21431E1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C17275w3 c17275w3 = (C17275w3) list;
        if (!z10) {
            while (i11 < c17275w3.f55361c) {
                aVar.m21433G1(i10, c17275w3.m21743d(i11));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int iM21425m2 = 0;
        for (int i13 = 0; i13 < c17275w3.f55361c; i13++) {
            iM21425m2 += AbstractC17147e3.m21425m1(c17275w3.m21743d(i13));
        }
        aVar.m21431E1(iM21425m2);
        while (i11 < c17275w3.f55361c) {
            aVar.m21431E1(c17275w3.m21743d(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m21522x(int i10, List<Long> list, InterfaceC16956D4 interfaceC16956D4, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
        c17163g3.getClass();
        boolean z11 = list instanceof C17011L3;
        int i11 = 0;
        AbstractC17147e3.a aVar = c17163g3.f55198a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.m21429C1(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            aVar.m21432F1(i10, 2);
            int iM21423k1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM21423k1 += AbstractC17147e3.m21423k1(list.get(i12).longValue());
            }
            aVar.m21431E1(iM21423k1);
            while (i11 < list.size()) {
                aVar.m21430D1(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        C17011L3 c17011l3 = (C17011L3) list;
        if (!z10) {
            while (i11 < c17011l3.f54993c) {
                aVar.m21429C1(i10, c17011l3.m20986e(i11));
                i11++;
            }
            return;
        }
        aVar.m21432F1(i10, 2);
        int iM21423k2 = 0;
        for (int i13 = 0; i13 < c17011l3.f54993c; i13++) {
            iM21423k2 += AbstractC17147e3.m21423k1(c17011l3.m20986e(i13));
        }
        aVar.m21431E1(iM21423k2);
        while (i11 < c17011l3.f54993c) {
            aVar.m21430D1(c17011l3.m20986e(i11));
            i11++;
        }
    }
}
