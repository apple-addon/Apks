package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4735z1 {
    public static double a(double d10) {
        if (Double.isNaN(d10)) {
            return 0.0d;
        }
        if (Double.isInfinite(d10) || d10 == 0.0d || d10 == -0.0d) {
            return d10;
        }
        return Math.floor(Math.abs(d10)) * ((double) (d10 > 0.0d ? 1 : -1));
    }

    public static T b(String str) {
        T tA = (str == null || str.isEmpty()) ? null : T.a(Integer.parseInt(str));
        if (tA != null) {
            return tA;
        }
        throw new IllegalArgumentException(A.b.e("Unsupported commandId ", str));
    }

    public static Object c(InterfaceC4671q interfaceC4671q) {
        if (InterfaceC4671q.w.equals(interfaceC4671q)) {
            return null;
        }
        if (InterfaceC4671q.f53848v.equals(interfaceC4671q)) {
            return "";
        }
        if (interfaceC4671q instanceof C4664p) {
            return d((C4664p) interfaceC4671q);
        }
        if (!(interfaceC4671q instanceof C4601g)) {
            return !interfaceC4671q.d().isNaN() ? interfaceC4671q.d() : interfaceC4671q.e();
        }
        ArrayList arrayList = new ArrayList();
        C4601g c4601g = (C4601g) interfaceC4671q;
        c4601g.getClass();
        int i10 = 0;
        while (i10 < c4601g.A()) {
            if (i10 >= c4601g.A()) {
                throw new NoSuchElementException(F9.c.a(i10, "Out of bounds index: "));
            }
            int i11 = i10 + 1;
            Object objC = c(c4601g.u(i10));
            if (objC != null) {
                arrayList.add(objC);
            }
            i10 = i11;
        }
        return arrayList;
    }

    public static HashMap d(C4664p c4664p) {
        HashMap map = new HashMap();
        c4664p.getClass();
        for (String str : new ArrayList(c4664p.f53839a.keySet())) {
            Object objC = c(c4664p.n(str));
            if (objC != null) {
                map.put(str, objC);
            }
        }
        return map;
    }

    public static void e(int i10, String str, List list) {
        if (list.size() == i10) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires " + i10 + " parameters found " + list.size());
    }

    public static void f(T t9, int i10, ArrayList arrayList) {
        e(i10, t9.name(), arrayList);
    }

    public static void g(C4646m2 c4646m2) {
        int i10 = i(c4646m2.c("runtime.counter").d().doubleValue() + 1.0d);
        if (i10 > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        c4646m2.g("runtime.counter", new C4622j(Double.valueOf(i10)));
    }

    public static boolean h(InterfaceC4671q interfaceC4671q, InterfaceC4671q interfaceC4671q2) {
        if (!interfaceC4671q.getClass().equals(interfaceC4671q2.getClass())) {
            return false;
        }
        if ((interfaceC4671q instanceof C4719x) || (interfaceC4671q instanceof C4657o)) {
            return true;
        }
        if (interfaceC4671q instanceof C4622j) {
            if (Double.isNaN(interfaceC4671q.d().doubleValue()) || Double.isNaN(interfaceC4671q2.d().doubleValue())) {
                return false;
            }
            return interfaceC4671q.d().equals(interfaceC4671q2.d());
        }
        if (interfaceC4671q instanceof C4684s) {
            return interfaceC4671q.e().equals(interfaceC4671q2.e());
        }
        if (interfaceC4671q instanceof C4608h) {
            return interfaceC4671q.f().equals(interfaceC4671q2.f());
        }
        return interfaceC4671q == interfaceC4671q2;
    }

    public static int i(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10) || d10 == 0.0d) {
            return 0;
        }
        return (int) ((Math.floor(Math.abs(d10)) * ((double) (d10 > 0.0d ? 1 : -1))) % 4.294967296E9d);
    }

    public static void j(int i10, String str, List list) {
        if (list.size() >= i10) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at least " + i10 + " parameters found " + list.size());
    }

    public static void k(T t9, int i10, ArrayList arrayList) {
        j(i10, t9.name(), arrayList);
    }

    public static boolean l(InterfaceC4671q interfaceC4671q) {
        if (interfaceC4671q == null) {
            return false;
        }
        Double d10 = interfaceC4671q.d();
        return !d10.isNaN() && d10.doubleValue() >= 0.0d && d10.equals(Double.valueOf(Math.floor(d10.doubleValue())));
    }

    public static void m(int i10, String str, ArrayList arrayList) {
        if (arrayList.size() <= i10) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at most " + i10 + " parameters found " + arrayList.size());
    }
}
