package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4613h4 {
    public static void a(int i10, List<Boolean> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof V2;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.x1(i10, list.get(i11).booleanValue());
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC4591e3.f53722c;
                i12++;
            }
            aVar.E1(i12);
            while (i11 < list.size()) {
                aVar.q1(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        V2 v9 = (V2) list;
        if (!z10) {
            while (i11 < v9.f53623c) {
                v9.e(i11);
                aVar.x1(i10, v9.f53622b[i11]);
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < v9.f53623c; i15++) {
            v9.e(i15);
            boolean z12 = v9.f53622b[i15];
            Logger logger2 = AbstractC4591e3.f53722c;
            i14++;
        }
        aVar.E1(i14);
        while (i11 < v9.f53623c) {
            v9.e(i11);
            aVar.q1(v9.f53622b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public static void b(C4633k3 c4633k3, Object obj, Object obj2) {
        c4633k3.getClass();
        C4647m3<AbstractC4695t3.c> c4647m3 = ((AbstractC4695t3.d) obj2).zzc;
        if (c4647m3.f53821a.isEmpty()) {
            return;
        }
        C4647m3<AbstractC4695t3.c> c4647m3T = ((AbstractC4695t3.d) obj).t();
        c4647m3T.getClass();
        C4620i4 c4620i4 = c4647m3.f53821a;
        if (c4620i4.f53757b > 0) {
            c4647m3T.b(c4620i4.b(0));
            throw null;
        }
        Iterator it = c4620i4.f().iterator();
        if (it.hasNext()) {
            c4647m3T.b((Map.Entry) it.next());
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
    public static void c(Object obj, Object obj2) {
        AbstractC4695t3 abstractC4695t3 = (AbstractC4695t3) obj;
        C4662o4 c4662o4 = abstractC4695t3.zzb;
        C4662o4 c4662o5 = ((AbstractC4695t3) obj2).zzb;
        C4662o4 c4662o6 = C4662o4.f53832f;
        if (!c4662o6.equals(c4662o5)) {
            if (c4662o6.equals(c4662o4)) {
                int i10 = c4662o4.f53833a + c4662o5.f53833a;
                int[] iArrCopyOf = Arrays.copyOf(c4662o4.f53834b, i10);
                System.arraycopy(c4662o5.f53834b, 0, iArrCopyOf, c4662o4.f53833a, c4662o5.f53833a);
                Object[] objArrCopyOf = Arrays.copyOf(c4662o4.f53835c, i10);
                System.arraycopy(c4662o5.f53835c, 0, objArrCopyOf, c4662o4.f53833a, c4662o5.f53833a);
                c4662o4 = new C4662o4(i10, iArrCopyOf, objArrCopyOf, true);
            } else {
                c4662o4.getClass();
                if (!c4662o5.equals(c4662o6)) {
                    if (!c4662o4.f53837e) {
                        throw new UnsupportedOperationException();
                    }
                    int i11 = c4662o4.f53833a + c4662o5.f53833a;
                    c4662o4.b(i11);
                    System.arraycopy(c4662o5.f53834b, 0, c4662o4.f53834b, c4662o4.f53833a, c4662o5.f53833a);
                    System.arraycopy(c4662o5.f53835c, 0, c4662o4.f53835c, c4662o4.f53833a, c4662o5.f53833a);
                    c4662o4.f53833a = i11;
                }
            }
        }
        abstractC4695t3.zzb = c4662o4;
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int e(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4716w3)) {
            int iK1 = 0;
            while (i10 < size) {
                iK1 += AbstractC4591e3.k1(list.get(i10).intValue());
                i10++;
            }
            return iK1;
        }
        C4716w3 c4716w3 = (C4716w3) list;
        int iK2 = 0;
        while (i10 < size) {
            iK2 += AbstractC4591e3.k1(c4716w3.d(i10));
            i10++;
        }
        return iK2;
    }

    public static void f(int i10, List<Double> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof C4598f3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    double dDoubleValue = list.get(i11).doubleValue();
                    aVar.getClass();
                    aVar.u1(i10, Double.doubleToRawLongBits(dDoubleValue));
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC4591e3.f53722c;
                i12 += 8;
            }
            aVar.E1(i12);
            while (i11 < list.size()) {
                aVar.y1(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
                i11++;
            }
            return;
        }
        C4598f3 c4598f3 = (C4598f3) list;
        if (!z10) {
            while (i11 < c4598f3.f53742c) {
                c4598f3.e(i11);
                double d11 = c4598f3.f53741b[i11];
                aVar.getClass();
                aVar.u1(i10, Double.doubleToRawLongBits(d11));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c4598f3.f53742c; i15++) {
            c4598f3.e(i15);
            double d12 = c4598f3.f53741b[i15];
            Logger logger2 = AbstractC4591e3.f53722c;
            i14 += 8;
        }
        aVar.E1(i14);
        while (i11 < c4598f3.f53742c) {
            c4598f3.e(i11);
            aVar.y1(Double.doubleToRawLongBits(c4598f3.f53741b[i11]));
            i11++;
        }
    }

    public static void g(int i10, List<Integer> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof C4716w3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.B1(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int iK1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iK1 += AbstractC4591e3.k1(list.get(i12).intValue());
            }
            aVar.E1(iK1);
            while (i11 < list.size()) {
                aVar.A1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C4716w3 c4716w3 = (C4716w3) list;
        if (!z10) {
            while (i11 < c4716w3.f53916c) {
                aVar.B1(i10, c4716w3.d(i11));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int iK2 = 0;
        for (int i13 = 0; i13 < c4716w3.f53916c; i13++) {
            iK2 += AbstractC4591e3.k1(c4716w3.d(i13));
        }
        aVar.E1(iK2);
        while (i11 < c4716w3.f53916c) {
            aVar.A1(c4716w3.d(i11));
            i11++;
        }
    }

    public static void h(int i10, List<Integer> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof C4716w3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.t1(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC4591e3.f53722c;
                i12 += 4;
            }
            aVar.E1(i12);
            while (i11 < list.size()) {
                aVar.r1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C4716w3 c4716w3 = (C4716w3) list;
        if (!z10) {
            while (i11 < c4716w3.f53916c) {
                aVar.t1(i10, c4716w3.d(i11));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c4716w3.f53916c; i15++) {
            c4716w3.d(i15);
            Logger logger2 = AbstractC4591e3.f53722c;
            i14 += 4;
        }
        aVar.E1(i14);
        while (i11 < c4716w3.f53916c) {
            aVar.r1(c4716w3.d(i11));
            i11++;
        }
    }

    public static int i(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4716w3)) {
            int iK1 = 0;
            while (i10 < size) {
                iK1 += AbstractC4591e3.k1(list.get(i10).intValue());
                i10++;
            }
            return iK1;
        }
        C4716w3 c4716w3 = (C4716w3) list;
        int iK2 = 0;
        while (i10 < size) {
            iK2 += AbstractC4591e3.k1(c4716w3.d(i10));
            i10++;
        }
        return iK2;
    }

    public static void j(int i10, List<Long> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof L3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.u1(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC4591e3.f53722c;
                i12 += 8;
            }
            aVar.E1(i12);
            while (i11 < list.size()) {
                aVar.y1(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        L3 l10 = (L3) list;
        if (!z10) {
            while (i11 < l10.f53550c) {
                aVar.u1(i10, l10.e(i11));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < l10.f53550c; i15++) {
            l10.e(i15);
            Logger logger2 = AbstractC4591e3.f53722c;
            i14 += 8;
        }
        aVar.E1(i14);
        while (i11 < l10.f53550c) {
            aVar.y1(l10.e(i11));
            i11++;
        }
    }

    public static int k(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof L3)) {
            int iK1 = 0;
            while (i10 < size) {
                iK1 += AbstractC4591e3.k1(list.get(i10).longValue());
                i10++;
            }
            return iK1;
        }
        L3 l10 = (L3) list;
        int iK2 = 0;
        while (i10 < size) {
            iK2 += AbstractC4591e3.k1(l10.e(i10));
            i10++;
        }
        return iK2;
    }

    public static void l(int i10, List<Float> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof C4688s3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    float fFloatValue = list.get(i11).floatValue();
                    aVar.getClass();
                    aVar.t1(i10, Float.floatToRawIntBits(fFloatValue));
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC4591e3.f53722c;
                i12 += 4;
            }
            aVar.E1(i12);
            while (i11 < list.size()) {
                aVar.r1(Float.floatToRawIntBits(list.get(i11).floatValue()));
                i11++;
            }
            return;
        }
        C4688s3 c4688s3 = (C4688s3) list;
        if (!z10) {
            while (i11 < c4688s3.f53877c) {
                c4688s3.e(i11);
                float f10 = c4688s3.f53876b[i11];
                aVar.getClass();
                aVar.t1(i10, Float.floatToRawIntBits(f10));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c4688s3.f53877c; i15++) {
            c4688s3.e(i15);
            float f11 = c4688s3.f53876b[i15];
            Logger logger2 = AbstractC4591e3.f53722c;
            i14 += 4;
        }
        aVar.E1(i14);
        while (i11 < c4688s3.f53877c) {
            c4688s3.e(i11);
            aVar.r1(Float.floatToRawIntBits(c4688s3.f53876b[i11]));
            i11++;
        }
    }

    public static int m(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4716w3)) {
            int iM1 = 0;
            while (i10 < size) {
                int iIntValue = list.get(i10).intValue();
                iM1 += AbstractC4591e3.m1((iIntValue >> 31) ^ (iIntValue << 1));
                i10++;
            }
            return iM1;
        }
        C4716w3 c4716w3 = (C4716w3) list;
        int iM2 = 0;
        while (i10 < size) {
            int iD = c4716w3.d(i10);
            iM2 += AbstractC4591e3.m1((iD >> 31) ^ (iD << 1));
            i10++;
        }
        return iM2;
    }

    public static void n(int i10, List<Integer> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof C4716w3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.B1(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int iK1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iK1 += AbstractC4591e3.k1(list.get(i12).intValue());
            }
            aVar.E1(iK1);
            while (i11 < list.size()) {
                aVar.A1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C4716w3 c4716w3 = (C4716w3) list;
        if (!z10) {
            while (i11 < c4716w3.f53916c) {
                aVar.B1(i10, c4716w3.d(i11));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int iK2 = 0;
        for (int i13 = 0; i13 < c4716w3.f53916c; i13++) {
            iK2 += AbstractC4591e3.k1(c4716w3.d(i13));
        }
        aVar.E1(iK2);
        while (i11 < c4716w3.f53916c) {
            aVar.A1(c4716w3.d(i11));
            i11++;
        }
    }

    public static int o(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof L3)) {
            int iK1 = 0;
            while (i10 < size) {
                long jLongValue = list.get(i10).longValue();
                iK1 += AbstractC4591e3.k1((jLongValue >> 63) ^ (jLongValue << 1));
                i10++;
            }
            return iK1;
        }
        L3 l10 = (L3) list;
        int iK2 = 0;
        while (i10 < size) {
            long jE = l10.e(i10);
            iK2 += AbstractC4591e3.k1((jE >> 63) ^ (jE << 1));
            i10++;
        }
        return iK2;
    }

    public static void p(int i10, List<Long> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof L3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.C1(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int iK1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iK1 += AbstractC4591e3.k1(list.get(i12).longValue());
            }
            aVar.E1(iK1);
            while (i11 < list.size()) {
                aVar.D1(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        L3 l10 = (L3) list;
        if (!z10) {
            while (i11 < l10.f53550c) {
                aVar.C1(i10, l10.e(i11));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int iK2 = 0;
        for (int i13 = 0; i13 < l10.f53550c; i13++) {
            iK2 += AbstractC4591e3.k1(l10.e(i13));
        }
        aVar.E1(iK2);
        while (i11 < l10.f53550c) {
            aVar.D1(l10.e(i11));
            i11++;
        }
    }

    public static int q(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4716w3)) {
            int iM1 = 0;
            while (i10 < size) {
                iM1 += AbstractC4591e3.m1(list.get(i10).intValue());
                i10++;
            }
            return iM1;
        }
        C4716w3 c4716w3 = (C4716w3) list;
        int iM2 = 0;
        while (i10 < size) {
            iM2 += AbstractC4591e3.m1(c4716w3.d(i10));
            i10++;
        }
        return iM2;
    }

    public static void r(int i10, List<Integer> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof C4716w3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.t1(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC4591e3.f53722c;
                i12 += 4;
            }
            aVar.E1(i12);
            while (i11 < list.size()) {
                aVar.r1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C4716w3 c4716w3 = (C4716w3) list;
        if (!z10) {
            while (i11 < c4716w3.f53916c) {
                aVar.t1(i10, c4716w3.d(i11));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c4716w3.f53916c; i15++) {
            c4716w3.d(i15);
            Logger logger2 = AbstractC4591e3.f53722c;
            i14 += 4;
        }
        aVar.E1(i14);
        while (i11 < c4716w3.f53916c) {
            aVar.r1(c4716w3.d(i11));
            i11++;
        }
    }

    public static int s(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof L3)) {
            int iK1 = 0;
            while (i10 < size) {
                iK1 += AbstractC4591e3.k1(list.get(i10).longValue());
                i10++;
            }
            return iK1;
        }
        L3 l10 = (L3) list;
        int iK2 = 0;
        while (i10 < size) {
            iK2 += AbstractC4591e3.k1(l10.e(i10));
            i10++;
        }
        return iK2;
    }

    public static void t(int i10, List<Long> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof L3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.u1(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC4591e3.f53722c;
                i12 += 8;
            }
            aVar.E1(i12);
            while (i11 < list.size()) {
                aVar.y1(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        L3 l10 = (L3) list;
        if (!z10) {
            while (i11 < l10.f53550c) {
                aVar.u1(i10, l10.e(i11));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < l10.f53550c; i15++) {
            l10.e(i15);
            Logger logger2 = AbstractC4591e3.f53722c;
            i14 += 8;
        }
        aVar.E1(i14);
        while (i11 < l10.f53550c) {
            aVar.y1(l10.e(i11));
            i11++;
        }
    }

    public static void u(int i10, List<Integer> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof C4716w3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = list.get(i11).intValue();
                    aVar.G1(i10, (iIntValue >> 31) ^ (iIntValue << 1));
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int iM1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = list.get(i12).intValue();
                iM1 += AbstractC4591e3.m1((iIntValue2 >> 31) ^ (iIntValue2 << 1));
            }
            aVar.E1(iM1);
            while (i11 < list.size()) {
                int iIntValue3 = list.get(i11).intValue();
                aVar.E1((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                i11++;
            }
            return;
        }
        C4716w3 c4716w3 = (C4716w3) list;
        if (!z10) {
            while (i11 < c4716w3.f53916c) {
                int iD = c4716w3.d(i11);
                aVar.G1(i10, (iD >> 31) ^ (iD << 1));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int iM2 = 0;
        for (int i13 = 0; i13 < c4716w3.f53916c; i13++) {
            int iD2 = c4716w3.d(i13);
            iM2 += AbstractC4591e3.m1((iD2 >> 31) ^ (iD2 << 1));
        }
        aVar.E1(iM2);
        while (i11 < c4716w3.f53916c) {
            int iD3 = c4716w3.d(i11);
            aVar.E1((iD3 >> 31) ^ (iD3 << 1));
            i11++;
        }
    }

    public static void v(int i10, List<Long> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof L3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = list.get(i11).longValue();
                    aVar.C1(i10, (jLongValue >> 63) ^ (jLongValue << 1));
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int iK1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = list.get(i12).longValue();
                iK1 += AbstractC4591e3.k1((jLongValue2 >> 63) ^ (jLongValue2 << 1));
            }
            aVar.E1(iK1);
            while (i11 < list.size()) {
                long jLongValue3 = list.get(i11).longValue();
                aVar.D1((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                i11++;
            }
            return;
        }
        L3 l10 = (L3) list;
        if (!z10) {
            while (i11 < l10.f53550c) {
                long jE = l10.e(i11);
                aVar.C1(i10, (jE >> 63) ^ (jE << 1));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int iK2 = 0;
        for (int i13 = 0; i13 < l10.f53550c; i13++) {
            long jE2 = l10.e(i13);
            iK2 += AbstractC4591e3.k1((jE2 >> 63) ^ (jE2 << 1));
        }
        aVar.E1(iK2);
        while (i11 < l10.f53550c) {
            long jE3 = l10.e(i11);
            aVar.D1((jE3 >> 63) ^ (jE3 << 1));
            i11++;
        }
    }

    public static void w(int i10, List<Integer> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof C4716w3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.G1(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int iM1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM1 += AbstractC4591e3.m1(list.get(i12).intValue());
            }
            aVar.E1(iM1);
            while (i11 < list.size()) {
                aVar.E1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C4716w3 c4716w3 = (C4716w3) list;
        if (!z10) {
            while (i11 < c4716w3.f53916c) {
                aVar.G1(i10, c4716w3.d(i11));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int iM2 = 0;
        for (int i13 = 0; i13 < c4716w3.f53916c; i13++) {
            iM2 += AbstractC4591e3.m1(c4716w3.d(i13));
        }
        aVar.E1(iM2);
        while (i11 < c4716w3.f53916c) {
            aVar.E1(c4716w3.d(i11));
            i11++;
        }
    }

    public static void x(int i10, List<Long> list, D4 d10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C4605g3 c4605g3 = (C4605g3) d10;
        c4605g3.getClass();
        boolean z11 = list instanceof L3;
        int i11 = 0;
        AbstractC4591e3.a aVar = c4605g3.f53754a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    aVar.C1(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            aVar.F1(i10, 2);
            int iK1 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iK1 += AbstractC4591e3.k1(list.get(i12).longValue());
            }
            aVar.E1(iK1);
            while (i11 < list.size()) {
                aVar.D1(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        L3 l10 = (L3) list;
        if (!z10) {
            while (i11 < l10.f53550c) {
                aVar.C1(i10, l10.e(i11));
                i11++;
            }
            return;
        }
        aVar.F1(i10, 2);
        int iK2 = 0;
        for (int i13 = 0; i13 < l10.f53550c; i13++) {
            iK2 += AbstractC4591e3.k1(l10.e(i13));
        }
        aVar.E1(iK2);
        while (i11 < l10.f53550c) {
            aVar.D1(l10.e(i11));
            i11++;
        }
    }
}
