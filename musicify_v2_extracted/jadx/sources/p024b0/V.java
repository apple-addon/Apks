package p024b0;

import D1.f;
import M0.C1640b;
import M0.g;
import N5.U;
import O1.c;
import O1.n;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.x;
import p312p1.C5675o0;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p507z1.A;
import p507z1.C7015c;
import p507z1.C7031t;
import p507z1.X;
import p507z1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E1 f34415a = new E1(new U(1));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f34416b;

    /* JADX WARN: Code duplicated, block: B:10:0x003e A[Catch: RejectedExecutionException -> 0x008d, TryCatch #0 {RejectedExecutionException -> 0x008d, blocks: (B:8:0x0038, B:14:0x0045, B:16:0x005a, B:21:0x0065, B:23:0x0077, B:26:0x0088, B:25:0x007b, B:18:0x0060, B:10:0x003e), top: B:32:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0042  */
    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b A[Catch: RejectedExecutionException -> 0x008d, TryCatch #0 {RejectedExecutionException -> 0x008d, blocks: (B:8:0x0038, B:14:0x0045, B:16:0x005a, B:21:0x0065, B:23:0x0077, B:26:0x0088, B:25:0x007b, B:18:0x0060, B:10:0x003e), top: B:32:0x0038 }] */
    public static final void a(final C7015c c7015c, final X x10, final f.a aVar, final List<C7015c.d<A>> list, InterfaceC6988n interfaceC6988n, int i10) {
        boolean z10;
        boolean zE;
        Object objA;
        Executor executor = (Executor) interfaceC6988n.y(f34415a);
        if (executor == null || !b(c7015c.f86347b.length())) {
            interfaceC6988n.P(-523310345);
            interfaceC6988n.J();
            return;
        }
        interfaceC6988n.P(-518761746);
        final n nVar = (n) interfaceC6988n.y(C5675o0.f67971n);
        final c cVar = (c) interfaceC6988n.y(C5675o0.f67966h);
        if (((i10 & 112) ^ 48) > 32) {
            try {
                if (interfaceC6988n.O(x10)) {
                    z10 = true;
                } else if ((i10 & 48) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zE = z10 | interfaceC6988n.e(nVar.ordinal()) | interfaceC6988n.C(list) | ((((i10 & 14) ^ 6) <= 4 && interfaceC6988n.O(c7015c)) || (i10 & 6) == 4) | interfaceC6988n.O(cVar) | interfaceC6988n.C(aVar);
                objA = interfaceC6988n.A();
                if (zE || objA == InterfaceC6988n.a.f86081a) {
                    Object obj = new Runnable() { // from class: b0.T
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1640b c1640bC;
                            X x11 = x10;
                            n nVar2 = nVar;
                            C7015c c7015c2 = c7015c;
                            c cVar2 = cVar;
                            f.a aVar2 = aVar;
                            Trace.beginSection("BackgroundTextMeasurement");
                            try {
                                g gVarJ = M0.n.j();
                                C1640b c1640b = gVarJ instanceof C1640b ? (C1640b) gVarJ : null;
                                if (c1640b == null || (c1640bC = c1640b.C(null, null)) == null) {
                                    throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                                }
                                try {
                                    g gVarJ2 = c1640bC.j();
                                    try {
                                        X xA = Y.a(x11, nVar2);
                                        List list2 = list;
                                        if (list2 == null) {
                                            list2 = x.f36258a;
                                        }
                                        new C7031t(c7015c2, xA, list2, cVar2, aVar2).b();
                                        Unit unit = Unit.f62964a;
                                        g.q(gVarJ2);
                                        c1640bC.w().a();
                                        c1640bC.c();
                                        Trace.endSection();
                                    } catch (Throwable th2) {
                                        g.q(gVarJ2);
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        c1640bC.c();
                                        throw th4;
                                    }
                                }
                            } catch (Throwable th5) {
                                Trace.endSection();
                                throw th5;
                            }
                        }
                    };
                    interfaceC6988n.t(obj);
                    objA = obj;
                }
                executor.execute((Runnable) objA);
            } catch (RejectedExecutionException unused) {
            }
        } else {
            if ((i10 & 48) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            zE = z10 | interfaceC6988n.e(nVar.ordinal()) | interfaceC6988n.C(list) | ((((i10 & 14) ^ 6) <= 4 && interfaceC6988n.O(c7015c)) || (i10 & 6) == 4) | interfaceC6988n.O(cVar) | interfaceC6988n.C(aVar);
            objA = interfaceC6988n.A();
            if (zE) {
                Object obj2 = new Runnable() { // from class: b0.T
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1640b c1640bC;
                        X x11 = x10;
                        n nVar2 = nVar;
                        C7015c c7015c2 = c7015c;
                        c cVar2 = cVar;
                        f.a aVar2 = aVar;
                        Trace.beginSection("BackgroundTextMeasurement");
                        try {
                            g gVarJ = M0.n.j();
                            C1640b c1640b = gVarJ instanceof C1640b ? (C1640b) gVarJ : null;
                            if (c1640b == null || (c1640bC = c1640b.C(null, null)) == null) {
                                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                            }
                            try {
                                g gVarJ2 = c1640bC.j();
                                try {
                                    X xA = Y.a(x11, nVar2);
                                    List list2 = list;
                                    if (list2 == null) {
                                        list2 = x.f36258a;
                                    }
                                    new C7031t(c7015c2, xA, list2, cVar2, aVar2).b();
                                    Unit unit = Unit.f62964a;
                                    g.q(gVarJ2);
                                    c1640bC.w().a();
                                    c1640bC.c();
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    g.q(gVarJ2);
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    c1640bC.c();
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                };
                interfaceC6988n.t(obj2);
                objA = obj2;
            } else {
                Object obj3 = new Runnable() { // from class: b0.T
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1640b c1640bC;
                        X x11 = x10;
                        n nVar2 = nVar;
                        C7015c c7015c2 = c7015c;
                        c cVar2 = cVar;
                        f.a aVar2 = aVar;
                        Trace.beginSection("BackgroundTextMeasurement");
                        try {
                            g gVarJ = M0.n.j();
                            C1640b c1640b = gVarJ instanceof C1640b ? (C1640b) gVarJ : null;
                            if (c1640b == null || (c1640bC = c1640b.C(null, null)) == null) {
                                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                            }
                            try {
                                g gVarJ2 = c1640bC.j();
                                try {
                                    X xA = Y.a(x11, nVar2);
                                    List list2 = list;
                                    if (list2 == null) {
                                        list2 = x.f36258a;
                                    }
                                    new C7031t(c7015c2, xA, list2, cVar2, aVar2).b();
                                    Unit unit = Unit.f62964a;
                                    g.q(gVarJ2);
                                    c1640bC.w().a();
                                    c1640bC.c();
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    g.q(gVarJ2);
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    c1640bC.c();
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                };
                interfaceC6988n.t(obj3);
                objA = obj3;
            }
            executor.execute((Runnable) objA);
        }
        interfaceC6988n.J();
    }

    public static final boolean b(int i10) {
        if (i10 >= 8 && i10 < 1000) {
            if (f34416b == null) {
                f34416b = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
            }
            Boolean bool = f34416b;
            l.d(bool);
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
