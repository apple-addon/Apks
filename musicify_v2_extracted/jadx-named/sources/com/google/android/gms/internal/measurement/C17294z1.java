package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import p000A.C0001b;
import p118F9.C1357c;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17294z1 {
    /* JADX INFO: renamed from: a */
    public static double m21755a(double d10) {
        if (Double.isNaN(d10)) {
            return 0.0d;
        }
        if (Double.isInfinite(d10) || d10 == 0.0d || d10 == -0.0d) {
            return d10;
        }
        return Math.floor(Math.abs(d10)) * ((double) (d10 > 0.0d ? 1 : -1));
    }

    /* JADX INFO: renamed from: b */
    public static EnumC17062T m21756b(String str) {
        EnumC17062T enumC17062TM21291a = (str == null || str.isEmpty()) ? null : EnumC17062T.m21291a(Integer.parseInt(str));
        if (enumC17062TM21291a != null) {
            return enumC17062TM21291a;
        }
        throw new IllegalArgumentException(C0001b.m5e("Unsupported commandId ", str));
    }

    /* JADX INFO: renamed from: c */
    public static Object m21757c(InterfaceC17229q interfaceC17229q) {
        if (InterfaceC17229q.f55293w.equals(interfaceC17229q)) {
            return null;
        }
        if (InterfaceC17229q.f55292v.equals(interfaceC17229q)) {
            return "";
        }
        if (interfaceC17229q instanceof C17222p) {
            return m21758d((C17222p) interfaceC17229q);
        }
        if (!(interfaceC17229q instanceof C17159g)) {
            return !interfaceC17229q.mo21455d().isNaN() ? interfaceC17229q.mo21455d() : interfaceC17229q.mo21456e();
        }
        ArrayList arrayList = new ArrayList();
        C17159g c17159g = (C17159g) interfaceC17229q;
        c17159g.getClass();
        int i10 = 0;
        while (i10 < c17159g.m21447A()) {
            if (i10 >= c17159g.m21447A()) {
                throw new NoSuchElementException(C1357c.m2282a(i10, "Out of bounds index: "));
            }
            int i11 = i10 + 1;
            Object objM21757c = m21757c(c17159g.m21463u(i10));
            if (objM21757c != null) {
                arrayList.add(objM21757c);
            }
            i10 = i11;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static HashMap m21758d(C17222p c17222p) {
        HashMap map = new HashMap();
        c17222p.getClass();
        for (String str : new ArrayList(c17222p.f55283a.keySet())) {
            Object objM21757c = m21757c(c17222p.mo21459n(str));
            if (objM21757c != null) {
                map.put(str, objM21757c);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: e */
    public static void m21759e(int i10, String str, List list) {
        if (list.size() == i10) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires " + i10 + " parameters found " + list.size());
    }

    /* JADX INFO: renamed from: f */
    public static void m21760f(EnumC17062T enumC17062T, int i10, ArrayList arrayList) {
        m21759e(i10, enumC17062T.name(), arrayList);
    }

    /* JADX INFO: renamed from: g */
    public static void m21761g(C17204m2 c17204m2) {
        int iM21763i = m21763i(c17204m2.m21601c("runtime.counter").mo21455d().doubleValue() + 1.0d);
        if (iM21763i > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        c17204m2.m21605g("runtime.counter", new C17180j(Double.valueOf(iM21763i)));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m21762h(InterfaceC17229q interfaceC17229q, InterfaceC17229q interfaceC17229q2) {
        if (!interfaceC17229q.getClass().equals(interfaceC17229q2.getClass())) {
            return false;
        }
        if ((interfaceC17229q instanceof C17278x) || (interfaceC17229q instanceof C17215o)) {
            return true;
        }
        if (interfaceC17229q instanceof C17180j) {
            if (Double.isNaN(interfaceC17229q.mo21455d().doubleValue()) || Double.isNaN(interfaceC17229q2.mo21455d().doubleValue())) {
                return false;
            }
            return interfaceC17229q.mo21455d().equals(interfaceC17229q2.mo21455d());
        }
        if (interfaceC17229q instanceof C17243s) {
            return interfaceC17229q.mo21456e().equals(interfaceC17229q2.mo21456e());
        }
        if (interfaceC17229q instanceof C17166h) {
            return interfaceC17229q.mo21457f().equals(interfaceC17229q2.mo21457f());
        }
        return interfaceC17229q == interfaceC17229q2;
    }

    /* JADX INFO: renamed from: i */
    public static int m21763i(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10) || d10 == 0.0d) {
            return 0;
        }
        return (int) ((Math.floor(Math.abs(d10)) * ((double) (d10 > 0.0d ? 1 : -1))) % 4.294967296E9d);
    }

    /* JADX INFO: renamed from: j */
    public static void m21764j(int i10, String str, List list) {
        if (list.size() >= i10) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at least " + i10 + " parameters found " + list.size());
    }

    /* JADX INFO: renamed from: k */
    public static void m21765k(EnumC17062T enumC17062T, int i10, ArrayList arrayList) {
        m21764j(i10, enumC17062T.name(), arrayList);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m21766l(InterfaceC17229q interfaceC17229q) {
        if (interfaceC17229q == null) {
            return false;
        }
        Double dMo21455d = interfaceC17229q.mo21455d();
        return !dMo21455d.isNaN() && dMo21455d.doubleValue() >= 0.0d && dMo21455d.equals(Double.valueOf(Math.floor(dMo21455d.doubleValue())));
    }

    /* JADX INFO: renamed from: m */
    public static void m21767m(int i10, String str, ArrayList arrayList) {
        if (arrayList.size() <= i10) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at most " + i10 + " parameters found " + arrayList.size());
    }
}
