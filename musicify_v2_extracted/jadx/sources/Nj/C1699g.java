package Nj;

import Uj.C2509h;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Nj.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1699g {
    public static O a(G g10, p108ei.e eVar, I i10, p308oi.p pVar, int i11) {
        if ((i11 & 1) != 0) {
            eVar = p108ei.f.f57341a;
        }
        if ((i11 & 2) != 0) {
            i10 = I.DEFAULT;
        }
        p108ei.e eVarB = A.b(g10, eVar);
        i10.getClass();
        O z0Var = i10 == I.LAZY ? new z0(eVarB, pVar) : new O(eVarB, true);
        z0Var.B0(i10, z0Var, pVar);
        return z0Var;
    }

    public static final J0 b(G g10, p108ei.e eVar, I i10, p308oi.p pVar) {
        p108ei.e eVarB = A.b(g10, eVar);
        i10.getClass();
        J0 a10 = i10 == I.LAZY ? new A0(eVarB, pVar) : new J0(eVarB, true);
        a10.B0(i10, a10, pVar);
        return a10;
    }

    public static /* synthetic */ J0 c(G g10, p108ei.e eVar, I i10, p308oi.p pVar, int i11) {
        if ((i11 & 1) != 0) {
            eVar = p108ei.f.f57341a;
        }
        if ((i11 & 2) != 0) {
            i10 = I.DEFAULT;
        }
        return b(g10, eVar, i10, pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T d(p108ei.e eVar, p308oi.p<? super G, ? super Continuation<? super T>, ? extends Object> pVar) throws Throwable {
        AbstractC1696e0 abstractC1696e0A;
        p108ei.e eVarA;
        long jL0;
        Thread threadCurrentThread = Thread.currentThread();
        ei.d.a aVar = ei.d.a.f57340a;
        p108ei.d dVar = (p108ei.d) eVar.get(aVar);
        p108ei.f fVar = p108ei.f.f57341a;
        if (dVar == null) {
            abstractC1696e0A = N0.a();
            eVarA = A.a(fVar, eVar.plus(abstractC1696e0A), true);
            Xj.c cVar = Y.f13596a;
            if (eVarA != cVar && eVarA.get(aVar) == null) {
                eVarA = eVarA.plus(cVar);
            }
        } else {
            if (dVar instanceof AbstractC1696e0) {
            }
            abstractC1696e0A = N0.f13574a.get();
            eVarA = A.a(fVar, eVar, true);
            Xj.c cVar2 = Y.f13596a;
            if (eVarA != cVar2 && eVarA.get(aVar) == null) {
                eVarA = eVarA.plus(cVar2);
            }
        }
        C1695e c1695e = new C1695e(eVarA, threadCurrentThread, abstractC1696e0A);
        c1695e.B0(I.DEFAULT, c1695e, pVar);
        AbstractC1696e0 abstractC1696e0 = c1695e.f13615e;
        if (abstractC1696e0 != null) {
            int i10 = AbstractC1696e0.f13616e;
            abstractC1696e0.D0(false);
        }
        while (true) {
            if (abstractC1696e0 != null) {
                try {
                    jL0 = abstractC1696e0.L0();
                } catch (Throwable th2) {
                    if (abstractC1696e0 != null) {
                        int i11 = AbstractC1696e0.f13616e;
                        abstractC1696e0.z0(false);
                    }
                    throw th2;
                }
            } else {
                jL0 = Long.MAX_VALUE;
            }
            if (c1695e.z()) {
                break;
            }
            LockSupport.parkNanos(c1695e, jL0);
            if (Thread.interrupted()) {
                c1695e.P(new InterruptedException());
            }
        }
        if (abstractC1696e0 != null) {
            int i12 = AbstractC1696e0.f13616e;
            abstractC1696e0.z0(false);
        }
        T t9 = (T) y0.a(C1733x0.f13666a.get(c1695e));
        C1726u c1726u = t9 instanceof C1726u ? (C1726u) t9 : null;
        if (c1726u == null) {
            return t9;
        }
        throw c1726u.f13662a;
    }

    public static final <T> Object f(p108ei.e eVar, p308oi.p<? super G, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        Object objA;
        p108ei.e context = continuation.getContext();
        p108ei.e eVarPlus = !((Boolean) eVar.fold(Boolean.FALSE, new C1732x(0))).booleanValue() ? context.plus(eVar) : A.a(context, eVar, false);
        C1727u0.i(eVarPlus);
        if (eVarPlus == context) {
            Uj.u uVar = new Uj.u(continuation, eVarPlus);
            objA = H1.a.l(uVar, true, uVar, pVar);
        } else {
            ei.d.a aVar = ei.d.a.f57340a;
            if (kotlin.jvm.internal.l.c(eVarPlus.get(aVar), context.get(aVar))) {
                U0 u9 = new U0(continuation, eVarPlus);
                p108ei.e eVar2 = u9.f13599c;
                Object objC = Uj.C.c(eVar2, null);
                try {
                    Object objL = H1.a.l(u9, true, u9, pVar);
                    Uj.C.a(eVar2, objC);
                    objA = objL;
                } catch (Throwable th2) {
                    Uj.C.a(eVar2, objC);
                    throw th2;
                }
            } else {
                V v9 = new V(continuation, eVarPlus);
                try {
                    C2509h.a(Unit.f62964a, com.apple.android.music.library3.W.c(com.apple.android.music.library3.W.b(v9, v9, pVar)));
                    do {
                        atomicIntegerFieldUpdater = V.f13590e;
                        int i10 = atomicIntegerFieldUpdater.get(v9);
                        if (i10 != 0) {
                            if (i10 != 2) {
                                throw new IllegalStateException("Already suspended");
                            }
                            objA = y0.a(C1733x0.f13666a.get(v9));
                            if (objA instanceof C1726u) {
                                throw ((C1726u) objA).f13662a;
                            }
                        }
                    } while (!atomicIntegerFieldUpdater.compareAndSet(v9, 0, 1));
                    objA = p129fi.a.COROUTINE_SUSPENDED;
                } catch (Throwable th3) {
                    th = th3;
                    if (th instanceof U) {
                        th = ((U) th).f13588a;
                    }
                    v9.resumeWith(p020ai.r.a(th));
                    throw th;
                }
            }
        }
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        return objA;
    }
}
