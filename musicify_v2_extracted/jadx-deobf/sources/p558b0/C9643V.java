package p558b0;

import android.os.Trace;
import bi.C10085x;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p253M0.AbstractC3574g;
import p253M0.C3569b;
import p253M0.C3581n;
import p279N5.C3865U;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p808p1.C21471o0;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;
import p985z1.C25643A;
import p985z1.C25665X;
import p985z1.C25666Y;
import p985z1.C25672c;
import p985z1.C25689t;

/* JADX INFO: renamed from: b0.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9643V {

    /* JADX INFO: renamed from: a */
    public static final C25519E1 f34944a = new C25519E1(new C3865U(1));

    /* JADX INFO: renamed from: b */
    public static Boolean f34945b;

    /* JADX WARN: Code duplicated, block: B:10:0x003e A[Catch: RejectedExecutionException -> 0x008d, TryCatch #0 {RejectedExecutionException -> 0x008d, blocks: (B:8:0x0038, B:14:0x0045, B:16:0x005a, B:21:0x0065, B:23:0x0077, B:26:0x0088, B:25:0x007b, B:18:0x0060, B:10:0x003e), top: B:32:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0042  */
    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b A[Catch: RejectedExecutionException -> 0x008d, TryCatch #0 {RejectedExecutionException -> 0x008d, blocks: (B:8:0x0038, B:14:0x0045, B:16:0x005a, B:21:0x0065, B:23:0x0077, B:26:0x0088, B:25:0x007b, B:18:0x0060, B:10:0x003e), top: B:32:0x0038 }] */
    /* JADX INFO: renamed from: a */
    public static final void m14007a(final C25672c c25672c, final C25665X c25665x, final AbstractC0751f.a aVar, final List<C25672c.d<C25643A>> list, InterfaceC25604n interfaceC25604n, int i10) {
        boolean z10;
        boolean zMo31815e;
        Object objMo31795A;
        Executor executor = (Executor) interfaceC25604n.mo31835y(f34944a);
        if (executor == null || !m14008b(c25672c.f88265b.length())) {
            interfaceC25604n.mo31810P(-523310345);
            interfaceC25604n.mo31804J();
            return;
        }
        interfaceC25604n.mo31810P(-518761746);
        final EnumC4300n enumC4300n = (EnumC4300n) interfaceC25604n.mo31835y(C21471o0.f69657n);
        final InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        if (((i10 & 112) ^ 48) > 32) {
            try {
                if (interfaceC25604n.mo31809O(c25665x)) {
                    z10 = true;
                } else if ((i10 & 48) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zMo31815e = z10 | interfaceC25604n.mo31815e(enumC4300n.ordinal()) | interfaceC25604n.mo31797C(list) | ((((i10 & 14) ^ 6) <= 4 && interfaceC25604n.mo31809O(c25672c)) || (i10 & 6) == 4) | interfaceC25604n.mo31809O(interfaceC4289c) | interfaceC25604n.mo31797C(aVar);
                objMo31795A = interfaceC25604n.mo31795A();
                if (zMo31815e || objMo31795A == InterfaceC25604n.a.f87992a) {
                    Object obj = new Runnable() { // from class: b0.T
                        @Override // java.lang.Runnable
                        public final void run() {
                            C3569b c3569bMo5481C;
                            C25665X c25665x2 = c25665x;
                            EnumC4300n enumC4300n2 = enumC4300n;
                            C25672c c25672c2 = c25672c;
                            InterfaceC4289c interfaceC4289c2 = interfaceC4289c;
                            AbstractC0751f.a aVar2 = aVar;
                            Trace.beginSection("BackgroundTextMeasurement");
                            try {
                                AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
                                C3569b c3569b = abstractC3574gM5537j instanceof C3569b ? (C3569b) abstractC3574gM5537j : null;
                                if (c3569b == null || (c3569bMo5481C = c3569b.mo5481C(null, null)) == null) {
                                    throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                                }
                                try {
                                    AbstractC3574g abstractC3574gM5509j = c3569bMo5481C.m5509j();
                                    try {
                                        C25665X c25665xM31999a = C25666Y.m31999a(c25665x2, enumC4300n2);
                                        List list2 = list;
                                        if (list2 == null) {
                                            list2 = C10085x.f36819a;
                                        }
                                        new C25689t(c25672c2, c25665xM31999a, list2, interfaceC4289c2, aVar2).mo3107b();
                                        Unit unit = Unit.f64582a;
                                        AbstractC3574g.m5507q(abstractC3574gM5509j);
                                        c3569bMo5481C.mo5498w().mo5515a();
                                        c3569bMo5481C.mo5483c();
                                        Trace.endSection();
                                    } catch (Throwable th2) {
                                        AbstractC3574g.m5507q(abstractC3574gM5509j);
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        c3569bMo5481C.mo5483c();
                                        throw th4;
                                    }
                                }
                            } catch (Throwable th5) {
                                Trace.endSection();
                                throw th5;
                            }
                        }
                    };
                    interfaceC25604n.mo31830t(obj);
                    objMo31795A = obj;
                }
                executor.execute((Runnable) objMo31795A);
            } catch (RejectedExecutionException unused) {
            }
        } else {
            if ((i10 & 48) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            zMo31815e = z10 | interfaceC25604n.mo31815e(enumC4300n.ordinal()) | interfaceC25604n.mo31797C(list) | ((((i10 & 14) ^ 6) <= 4 && interfaceC25604n.mo31809O(c25672c)) || (i10 & 6) == 4) | interfaceC25604n.mo31809O(interfaceC4289c) | interfaceC25604n.mo31797C(aVar);
            objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31815e) {
                Object obj2 = new Runnable() { // from class: b0.T
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3569b c3569bMo5481C;
                        C25665X c25665x2 = c25665x;
                        EnumC4300n enumC4300n2 = enumC4300n;
                        C25672c c25672c2 = c25672c;
                        InterfaceC4289c interfaceC4289c2 = interfaceC4289c;
                        AbstractC0751f.a aVar2 = aVar;
                        Trace.beginSection("BackgroundTextMeasurement");
                        try {
                            AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
                            C3569b c3569b = abstractC3574gM5537j instanceof C3569b ? (C3569b) abstractC3574gM5537j : null;
                            if (c3569b == null || (c3569bMo5481C = c3569b.mo5481C(null, null)) == null) {
                                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                            }
                            try {
                                AbstractC3574g abstractC3574gM5509j = c3569bMo5481C.m5509j();
                                try {
                                    C25665X c25665xM31999a = C25666Y.m31999a(c25665x2, enumC4300n2);
                                    List list2 = list;
                                    if (list2 == null) {
                                        list2 = C10085x.f36819a;
                                    }
                                    new C25689t(c25672c2, c25665xM31999a, list2, interfaceC4289c2, aVar2).mo3107b();
                                    Unit unit = Unit.f64582a;
                                    AbstractC3574g.m5507q(abstractC3574gM5509j);
                                    c3569bMo5481C.mo5498w().mo5515a();
                                    c3569bMo5481C.mo5483c();
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    AbstractC3574g.m5507q(abstractC3574gM5509j);
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    c3569bMo5481C.mo5483c();
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                };
                interfaceC25604n.mo31830t(obj2);
                objMo31795A = obj2;
            } else {
                Object obj3 = new Runnable() { // from class: b0.T
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3569b c3569bMo5481C;
                        C25665X c25665x2 = c25665x;
                        EnumC4300n enumC4300n2 = enumC4300n;
                        C25672c c25672c2 = c25672c;
                        InterfaceC4289c interfaceC4289c2 = interfaceC4289c;
                        AbstractC0751f.a aVar2 = aVar;
                        Trace.beginSection("BackgroundTextMeasurement");
                        try {
                            AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
                            C3569b c3569b = abstractC3574gM5537j instanceof C3569b ? (C3569b) abstractC3574gM5537j : null;
                            if (c3569b == null || (c3569bMo5481C = c3569b.mo5481C(null, null)) == null) {
                                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                            }
                            try {
                                AbstractC3574g abstractC3574gM5509j = c3569bMo5481C.m5509j();
                                try {
                                    C25665X c25665xM31999a = C25666Y.m31999a(c25665x2, enumC4300n2);
                                    List list2 = list;
                                    if (list2 == null) {
                                        list2 = C10085x.f36819a;
                                    }
                                    new C25689t(c25672c2, c25665xM31999a, list2, interfaceC4289c2, aVar2).mo3107b();
                                    Unit unit = Unit.f64582a;
                                    AbstractC3574g.m5507q(abstractC3574gM5509j);
                                    c3569bMo5481C.mo5498w().mo5515a();
                                    c3569bMo5481C.mo5483c();
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    AbstractC3574g.m5507q(abstractC3574gM5509j);
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    c3569bMo5481C.mo5483c();
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                };
                interfaceC25604n.mo31830t(obj3);
                objMo31795A = obj3;
            }
            executor.execute((Runnable) objMo31795A);
        }
        interfaceC25604n.mo31804J();
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m14008b(int i10) {
        if (i10 >= 8 && i10 < 1000) {
            if (f34945b == null) {
                f34945b = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
            }
            Boolean bool = f34945b;
            C19981l.m26522d(bool);
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
