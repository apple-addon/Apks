package H0;

import F.K;
import F.L;
import F.Y;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import p506z0.C6964d1;
import p506z0.InterfaceC6961c1;
import p506z0.InterfaceC6980j;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Set<InterfaceC6961c1> f5953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public N0.h f5954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B0.c<C6964d1> f5955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public L<C6964d1> f5956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B0.c<C6964d1> f5957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B0.c<Object> f5958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final B0.c<p308oi.a<Unit>> f5959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public L<InterfaceC6980j> f5960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public K<S0, k> f5961i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<B0.c<C6964d1>> f5962j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public L f5963k;

    public o() {
        B0.c<C6964d1> cVar = new B0.c<>(0, new C6964d1[16]);
        this.f5955c = cVar;
        this.f5956d = Y.a();
        this.f5957e = cVar;
        this.f5958f = new B0.c<>(0, new Object[16]);
        this.f5959g = new B0.c<>(0, new p308oi.a[16]);
    }

    public static final boolean f(C6964d1 c6964d1, B0.c<C6964d1> cVar) {
        C6964d1[] c6964d1Arr = cVar.f755a;
        int i10 = cVar.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            InterfaceC6961c1 interfaceC6961c1 = c6964d1Arr[i11].f86007a;
            if (interfaceC6961c1 instanceof k) {
                B0.c<C6964d1> cVar2 = ((k) interfaceC6961c1).f5948b;
                if (cVar2.s(c6964d1) || f(c6964d1, cVar2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a() {
        this.f5953a = null;
        this.f5954b = null;
        B0.c<C6964d1> cVar = this.f5955c;
        cVar.o();
        this.f5956d.e();
        this.f5957e = cVar;
        this.f5958f.o();
        this.f5959g.o();
        this.f5960h = null;
        this.f5961i = null;
        this.f5962j = null;
    }

    public final void b() {
        Set<InterfaceC6961c1> set = this.f5953a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator<InterfaceC6961c1> it = set.iterator();
            while (it.hasNext()) {
                InterfaceC6961c1 next = it.next();
                it.remove();
                next.e();
            }
            Unit unit = Unit.f62964a;
        } finally {
            Trace.endSection();
        }
    }

    public final void c() {
        Set<InterfaceC6961c1> set = this.f5953a;
        if (set == null) {
            return;
        }
        this.f5963k = null;
        B0.c<Object> cVar = this.f5958f;
        if (cVar.f757c != 0) {
            Trace.beginSection("Compose:onForgotten");
            try {
                L<InterfaceC6980j> l = this.f5960h;
                for (int i10 = cVar.f757c - 1; -1 < i10; i10--) {
                    Object obj = cVar.f755a[i10];
                    try {
                        if (obj instanceof C6964d1) {
                            InterfaceC6961c1 interfaceC6961c1 = ((C6964d1) obj).f86007a;
                            set.remove(interfaceC6961c1);
                            interfaceC6961c1.f();
                        }
                        if (obj instanceof InterfaceC6980j) {
                            if (l == null || !l.a((InterfaceC6980j) obj)) {
                                ((InterfaceC6980j) obj).e();
                            } else {
                                ((InterfaceC6980j) obj).a();
                            }
                        }
                        Unit unit = Unit.f62964a;
                    } catch (Throwable th2) {
                        N0.h hVar = this.f5954b;
                        if (hVar != null) {
                            hVar.e(obj, th2);
                        }
                        throw th2;
                    }
                }
                Unit unit2 = Unit.f62964a;
                Trace.endSection();
            } catch (Throwable th3) {
                Trace.endSection();
                throw th3;
            }
        }
        B0.c<C6964d1> cVar2 = this.f5955c;
        if (cVar2.f757c != 0) {
            Trace.beginSection("Compose:onRemembered");
            try {
                Set<InterfaceC6961c1> set2 = this.f5953a;
                if (set2 != null) {
                    C6964d1[] c6964d1Arr = cVar2.f755a;
                    int i11 = cVar2.f757c;
                    for (int i12 = 0; i12 < i11; i12++) {
                        C6964d1 c6964d1 = c6964d1Arr[i12];
                        InterfaceC6961c1 interfaceC6961c2 = c6964d1.f86007a;
                        set2.remove(interfaceC6961c2);
                        try {
                            interfaceC6961c2.d();
                            Unit unit3 = Unit.f62964a;
                        } catch (Throwable th4) {
                            N0.h hVar2 = this.f5954b;
                            if (hVar2 != null) {
                                hVar2.e(c6964d1, th4);
                            }
                            throw th4;
                        }
                    }
                }
                Unit unit4 = Unit.f62964a;
                Trace.endSection();
            } catch (Throwable th5) {
                Trace.endSection();
                throw th5;
            }
        }
    }

    public final void d() {
        B0.c<p308oi.a<Unit>> cVar = this.f5959g;
        if (cVar.f757c != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                p308oi.a<Unit>[] aVarArr = cVar.f755a;
                int i10 = cVar.f757c;
                for (int i11 = 0; i11 < i10; i11++) {
                    aVarArr[i11].invoke();
                }
                cVar.o();
                Unit unit = Unit.f62964a;
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void e(C6964d1 c6964d1) {
        if (!this.f5956d.a(c6964d1)) {
            L l = this.f5963k;
            if (l == null || !l.a(c6964d1)) {
                this.f5958f.e(c6964d1);
                return;
            }
            return;
        }
        this.f5956d.l(c6964d1);
        if (!this.f5957e.s(c6964d1)) {
            B0.c<C6964d1> cVar = this.f5955c;
            if (!cVar.s(c6964d1)) {
                f(c6964d1, cVar);
            }
        }
        Set<InterfaceC6961c1> set = this.f5953a;
        if (set == null) {
            return;
        }
        set.add(c6964d1.f86007a);
    }

    public final void g(Set set, N0.h hVar) {
        a();
        this.f5953a = set;
        this.f5954b = hVar;
    }

    public final void h(C6964d1 c6964d1) {
        this.f5957e.e(c6964d1);
        this.f5956d.d(c6964d1);
    }
}
