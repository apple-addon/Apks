package p151H0;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import p022B0.C0212c;
import p108F.C1184K;
import p108F.C1185L;
import p108F.C1197Y;
import p274N0.C3792h;
import p803oi.InterfaceC21222a;
import p984z0.C25550S0;
import p984z0.C25576d1;
import p984z0.InterfaceC25573c1;
import p984z0.InterfaceC25592j;

/* JADX INFO: renamed from: H0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1859o {

    /* JADX INFO: renamed from: a */
    public Set<InterfaceC25573c1> f5999a;

    /* JADX INFO: renamed from: b */
    public C3792h f6000b;

    /* JADX INFO: renamed from: c */
    public final C0212c<C25576d1> f6001c;

    /* JADX INFO: renamed from: d */
    public C1185L<C25576d1> f6002d;

    /* JADX INFO: renamed from: e */
    public C0212c<C25576d1> f6003e;

    /* JADX INFO: renamed from: f */
    public final C0212c<Object> f6004f;

    /* JADX INFO: renamed from: g */
    public final C0212c<InterfaceC21222a<Unit>> f6005g;

    /* JADX INFO: renamed from: h */
    public C1185L<InterfaceC25592j> f6006h;

    /* JADX INFO: renamed from: i */
    public C1184K<C25550S0, C1855k> f6007i;

    /* JADX INFO: renamed from: j */
    public ArrayList<C0212c<C25576d1>> f6008j;

    /* JADX INFO: renamed from: k */
    public C1185L f6009k;

    public C1859o() {
        C0212c<C25576d1> c0212c = new C0212c<>(0, new C25576d1[16]);
        this.f6001c = c0212c;
        this.f6002d = C1197Y.m2083a();
        this.f6003e = c0212c;
        this.f6004f = new C0212c<>(0, new Object[16]);
        this.f6005g = new C0212c<>(0, new InterfaceC21222a[16]);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m3079f(C25576d1 c25576d1, C0212c<C25576d1> c0212c) {
        C25576d1[] c25576d1Arr = c0212c.f732a;
        int i10 = c0212c.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            InterfaceC25573c1 interfaceC25573c1 = c25576d1Arr[i11].f87916a;
            if (interfaceC25573c1 instanceof C1855k) {
                C0212c<C25576d1> c0212c2 = ((C1855k) interfaceC25573c1).f5994b;
                if (c0212c2.m411s(c25576d1) || m3079f(c25576d1, c0212c2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m3080a() {
        this.f5999a = null;
        this.f6000b = null;
        C0212c<C25576d1> c0212c = this.f6001c;
        c0212c.m408o();
        this.f6002d.m2048e();
        this.f6003e = c0212c;
        this.f6004f.m408o();
        this.f6005g.m408o();
        this.f6006h = null;
        this.f6007i = null;
        this.f6008j = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m3081b() {
        Set<InterfaceC25573c1> set = this.f5999a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator<InterfaceC25573c1> it = set.iterator();
            while (it.hasNext()) {
                InterfaceC25573c1 next = it.next();
                it.remove();
                next.mo1183e();
            }
            Unit unit = Unit.f64582a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3082c() {
        Set<InterfaceC25573c1> set = this.f5999a;
        if (set == null) {
            return;
        }
        this.f6009k = null;
        C0212c<Object> c0212c = this.f6004f;
        if (c0212c.f734c != 0) {
            Trace.beginSection("Compose:onForgotten");
            try {
                C1185L<InterfaceC25592j> c1185l = this.f6006h;
                for (int i10 = c0212c.f734c - 1; -1 < i10; i10--) {
                    Object obj = c0212c.f732a[i10];
                    try {
                        if (obj instanceof C25576d1) {
                            InterfaceC25573c1 interfaceC25573c1 = ((C25576d1) obj).f87916a;
                            set.remove(interfaceC25573c1);
                            interfaceC25573c1.mo1184f();
                        }
                        if (obj instanceof InterfaceC25592j) {
                            if (c1185l == null || !c1185l.m2080a((InterfaceC25592j) obj)) {
                                ((InterfaceC25592j) obj).mo7158e();
                            } else {
                                ((InterfaceC25592j) obj).mo7157a();
                            }
                        }
                        Unit unit = Unit.f64582a;
                    } catch (Throwable th2) {
                        C3792h c3792h = this.f6000b;
                        if (c3792h != null) {
                            c3792h.mo5776e(obj, th2);
                        }
                        throw th2;
                    }
                }
                Unit unit2 = Unit.f64582a;
                Trace.endSection();
            } catch (Throwable th3) {
                Trace.endSection();
                throw th3;
            }
        }
        C0212c<C25576d1> c0212c2 = this.f6001c;
        if (c0212c2.f734c != 0) {
            Trace.beginSection("Compose:onRemembered");
            try {
                Set<InterfaceC25573c1> set2 = this.f5999a;
                if (set2 != null) {
                    C25576d1[] c25576d1Arr = c0212c2.f732a;
                    int i11 = c0212c2.f734c;
                    for (int i12 = 0; i12 < i11; i12++) {
                        C25576d1 c25576d1 = c25576d1Arr[i12];
                        InterfaceC25573c1 interfaceC25573c2 = c25576d1.f87916a;
                        set2.remove(interfaceC25573c2);
                        try {
                            interfaceC25573c2.mo1182d();
                            Unit unit3 = Unit.f64582a;
                        } catch (Throwable th4) {
                            C3792h c3792h2 = this.f6000b;
                            if (c3792h2 != null) {
                                c3792h2.mo5776e(c25576d1, th4);
                            }
                            throw th4;
                        }
                    }
                }
                Unit unit4 = Unit.f64582a;
                Trace.endSection();
            } catch (Throwable th5) {
                Trace.endSection();
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3083d() {
        C0212c<InterfaceC21222a<Unit>> c0212c = this.f6005g;
        if (c0212c.f734c != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                InterfaceC21222a<Unit>[] interfaceC21222aArr = c0212c.f732a;
                int i10 = c0212c.f734c;
                for (int i11 = 0; i11 < i10; i11++) {
                    interfaceC21222aArr[i11].invoke();
                }
                c0212c.m408o();
                Unit unit = Unit.f64582a;
            } finally {
                Trace.endSection();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3084e(C25576d1 c25576d1) {
        if (!this.f6002d.m2080a(c25576d1)) {
            C1185L c1185l = this.f6009k;
            if (c1185l == null || !c1185l.m2080a(c25576d1)) {
                this.f6004f.m403e(c25576d1);
                return;
            }
            return;
        }
        this.f6002d.m2055l(c25576d1);
        if (!this.f6003e.m411s(c25576d1)) {
            C0212c<C25576d1> c0212c = this.f6001c;
            if (!c0212c.m411s(c25576d1)) {
                m3079f(c25576d1, c0212c);
            }
        }
        Set<InterfaceC25573c1> set = this.f5999a;
        if (set == null) {
            return;
        }
        set.add(c25576d1.f87916a);
    }

    /* JADX INFO: renamed from: g */
    public final void m3085g(Set set, C3792h c3792h) {
        m3080a();
        this.f5999a = set;
        this.f6000b = c3792h;
    }

    /* JADX INFO: renamed from: h */
    public final void m3086h(C25576d1 c25576d1) {
        this.f6003e.m403e(c25576d1);
        this.f6002d.m2047d(c25576d1);
    }
}
