package com.apple.android.music.library3;

import J3.C1330c;
import J3.C1334e;
import J3.C1358q;
import J3.C1367y;
import Nj.C1699g;
import Nj.C1727u0;
import Nj.InterfaceC1721r0;
import Qj.C1822a0;
import Qj.C1823b;
import Qj.C1825c;
import Qj.C1837l;
import Qj.C1838m;
import Qj.C1839n;
import Qj.C1844t;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Re.InterfaceC1941l;
import Rj.C2043a;
import com.apple.android.music.playback.BR;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p242la.C5335f0;
import p426uj.AbstractC6333z;
import p507z1.C7032u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q0 implements InterfaceC1941l, Re.Q, na.b {
    public static final int A(int i10, int i11) {
        return (i10 >> i11) & 31;
    }

    public static final Nj.J0 B(InterfaceC1832g interfaceC1832g, Nj.G g10) {
        return C1699g.c(g10, null, null, new C1837l(interfaceC1832g, null), 3);
    }

    public static final Rj.k C(InterfaceC1832g interfaceC1832g, p308oi.p pVar) {
        int i10 = Qj.O.f16010a;
        return H(interfaceC1832g, new Qj.N(pVar, null));
    }

    public static final C1825c D(Pj.v vVar) {
        return new C1825c(vVar, false);
    }

    public static final Qj.l0 E(InterfaceC1832g interfaceC1832g, Nj.G g10, Qj.u0 u0Var, Object obj) {
        Qj.t0 t0VarA = Qj.Z.a(interfaceC1832g, 1);
        Qj.y0 y0VarA = Qj.z0.a(obj);
        return new Qj.l0(y0VarA, C1699g.b(g10, t0VarA.f16214d, u0Var.equals(Qj.u0.a.f16218a) ? Nj.I.DEFAULT : Nj.I.UNDISPATCHED, new Qj.Y(u0Var, t0VarA.f16211a, y0VarA, obj, null)));
    }

    public static final Qj.I F(InterfaceC1832g interfaceC1832g, int i10) {
        if (i10 > 0) {
            return new Qj.I(interfaceC1832g, i10);
        }
        throw new IllegalArgumentException(C1358q.d(i10, "Requested element count ", " should be positive").toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object G(C1822a0 c1822a0, Collection collection, p150gi.c cVar) {
        C1838m c1838m;
        if (cVar instanceof C1838m) {
            c1838m = (C1838m) cVar;
            int i10 = c1838m.f16138c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1838m.f16138c = i10 - Integer.MIN_VALUE;
            } else {
                c1838m = new C1838m(cVar);
            }
        } else {
            c1838m = new C1838m(cVar);
        }
        Object obj = c1838m.f16137b;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1838m.f16138c;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Collection collection2 = c1838m.f16136a;
            p020ai.r.b(obj);
            return collection2;
        }
        p020ai.r.b(obj);
        InterfaceC1833h<? super Object> c1839n = new C1839n<>(collection);
        c1838m.f16136a = collection;
        c1838m.f16138c = 1;
        return c1822a0.collect(c1839n, c1838m) == obj2 ? obj2 : collection;
    }

    public static final Rj.k H(InterfaceC1832g interfaceC1832g, p308oi.q qVar) {
        int i10 = Qj.O.f16010a;
        return new Rj.k(qVar, interfaceC1832g, p108ei.f.f57341a, -2, Pj.a.SUSPEND);
    }

    public static final long I(long j10, long j11) {
        int iE;
        int iG = p507z1.W.g(j10);
        int iF = p507z1.W.f(j10);
        if ((p507z1.W.g(j11) < p507z1.W.f(j10)) && (p507z1.W.g(j10) < p507z1.W.f(j11))) {
            if (p507z1.W.a(j11, j10)) {
                iG = p507z1.W.g(j11);
                iF = iG;
            } else {
                if (p507z1.W.a(j10, j11)) {
                    iE = p507z1.W.e(j11);
                } else {
                    int iG2 = p507z1.W.g(j11);
                    if (iG >= p507z1.W.f(j11) || iG2 > iG) {
                        iF = p507z1.W.g(j11);
                    } else {
                        iG = p507z1.W.g(j11);
                        iE = p507z1.W.e(j11);
                    }
                }
                iF -= iE;
            }
        } else if (iF > p507z1.W.g(j11)) {
            iG -= p507z1.W.e(j11);
            iE = p507z1.W.e(j11);
            iF -= iE;
        }
        return C1727u0.d(iG, iF);
    }

    public static boolean J(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static final Object[] b(Object[] objArr, int i10, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        C5335f0.l(0, i10, 6, objArr, objArr2);
        C5335f0.g(i10 + 2, i10, objArr.length, objArr, objArr2);
        objArr2[i10] = obj;
        objArr2[i10 + 1] = obj2;
        return objArr2;
    }

    public static final Object[] d(int i10, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        C5335f0.l(0, i10, 6, objArr, objArr2);
        C5335f0.g(i10, i10 + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final Qj.k0 e(Qj.o0 o0Var) {
        return new Qj.k0(o0Var, null);
    }

    public static final Qj.l0 f(Qj.j0 j0Var) {
        return new Qj.l0(j0Var, null);
    }

    public static InterfaceC1832g g(InterfaceC1832g interfaceC1832g, int i10) {
        Pj.a aVar = Pj.a.SUSPEND;
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(F9.c.a(i10, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i10 == -1) {
            aVar = Pj.a.DROP_OLDEST;
            i10 = 0;
        }
        int i11 = i10;
        Pj.a aVar2 = aVar;
        return interfaceC1832g instanceof Rj.r ? Rj.r.a.a((Rj.r) interfaceC1832g, null, i11, aVar2, 1) : new Rj.j(interfaceC1832g, null, i11, aVar2, 2);
    }

    public static final C1823b h(p308oi.p pVar) {
        return new C1823b(pVar, p108ei.f.f57341a, -2, Pj.a.SUSPEND);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Serializable i(InterfaceC1832g interfaceC1832g, InterfaceC1833h interfaceC1833h, p150gi.c cVar) throws Throwable {
        Qj.A a10;
        kotlin.jvm.internal.F f10;
        InterfaceC1721r0 interfaceC1721r0;
        CancellationException cancellationExceptionI;
        if (cVar instanceof Qj.A) {
            a10 = (Qj.A) cVar;
            int i10 = a10.f15919c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                a10.f15919c = i10 - Integer.MIN_VALUE;
            } else {
                a10 = new Qj.A(cVar);
            }
        } else {
            a10 = new Qj.A(cVar);
        }
        Object obj = a10.f15918b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = a10.f15919c;
        if (i11 == 0) {
            kotlin.jvm.internal.F fA = C1367y.a(obj);
            try {
                Qj.B b10 = new Qj.B(interfaceC1833h, fA);
                a10.f15917a = fA;
                a10.f15919c = 1;
                if (interfaceC1832g.collect(b10, a10) == aVar) {
                    return aVar;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                f10 = fA;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = a10.f15917a;
            try {
                p020ai.r.b(obj);
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        Throwable th4 = (Throwable) f10.f62969a;
        if ((th4 != null && th4.equals(th)) || ((interfaceC1721r0 = (InterfaceC1721r0) a10.getContext().get(InterfaceC1721r0.a.f13653a)) != null && interfaceC1721r0.e0() && (cancellationExceptionI = interfaceC1721r0.i()) != null && cancellationExceptionI.equals(th))) {
            throw th;
        }
        if (th4 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            L0.a.g(th4, th);
            throw th4;
        }
        L0.a.g(th, th4);
        throw th;
    }

    public static final Object j(InterfaceC1832g interfaceC1832g, Continuation continuation) {
        Object objCollect = interfaceC1832g.collect(Rj.t.f18531a, continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }

    public static final Object k(InterfaceC1832g interfaceC1832g, p308oi.p pVar, Continuation continuation) {
        Object objJ = j(g(C(interfaceC1832g, pVar), 0), continuation);
        return objJ == p129fi.a.COROUTINE_SUSPENDED ? objJ : Unit.f62964a;
    }

    public static final p484xj.f l(p484xj.f receiver, HashSet hashSet) {
        p484xj.f fVarL;
        vj.r rVar = vj.r.f77928a;
        p426uj.Y yP0 = rVar.p0(receiver);
        if (!hashSet.add(yP0)) {
            return null;
        }
        Ei.g0 g0VarQ = vj.b.a.q(yP0);
        if (g0VarQ != null) {
            if (!(g0VarQ instanceof Ei.g0)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(g0VarQ);
                sb2.append(", ");
                throw new IllegalArgumentException(C1330c.c(kotlin.jvm.internal.G.f62970a, g0VarQ.getClass(), sb2).toString());
            }
            p484xj.f fVarN = D1.c.n(g0VarQ);
            p484xj.f fVarL2 = l(fVarN, hashSet);
            if (fVarL2 == null) {
                return null;
            }
            boolean z10 = vj.b.a.B(rVar.p0(fVarN)) || ((fVarN instanceof p484xj.h) && vj.b.a.H((p484xj.h) fVarN));
            if ((fVarL2 instanceof p484xj.h) && vj.b.a.H((p484xj.h) fVarL2) && vj.b.a.G(receiver) && z10) {
                return rVar.q0(fVarN);
            }
            return (vj.b.a.G(fVarL2) || !vj.b.a.E(receiver)) ? fVarL2 : rVar.q0(fVarL2);
        }
        if (vj.b.a.B(yP0)) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (!(receiver instanceof AbstractC6333z)) {
                StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb3.append(receiver);
                sb3.append(", ");
                throw new IllegalArgumentException(C1330c.c(kotlin.jvm.internal.G.f62970a, receiver.getClass(), sb3).toString());
            }
            p426uj.H hI = p151gj.j.i((AbstractC6333z) receiver);
            if (hI == null || (fVarL = l(hI, hashSet)) == null) {
                return null;
            }
            if (!vj.b.a.G(receiver)) {
                return fVarL;
            }
            if (!vj.b.a.G(fVarL) && (!(fVarL instanceof p484xj.h) || !vj.b.a.H((p484xj.h) fVarL))) {
                return rVar.q0(fVarL);
            }
        }
        return receiver;
    }

    public static final C1825c m(Pj.c cVar) {
        return new C1825c(cVar, true);
    }

    public static byte[] n(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        for (int i10 = 0; i10 < 16; i10++) {
            byte b10 = (byte) ((bArr[i10] << 1) & BR.isShowOffYourPlaylistMode);
            bArr2[i10] = b10;
            if (i10 < 15) {
                bArr2[i10] = (byte) (((byte) ((bArr[i10 + 1] >> 7) & 1)) | b10);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }

    public static final InterfaceC1832g o(InterfaceC1832g interfaceC1832g) {
        return interfaceC1832g instanceof Qj.x0 ? interfaceC1832g : C1844t.a(interfaceC1832g, C1844t.f16209a, C1844t.f16210b);
    }

    public static final Qj.D p(InterfaceC1832g interfaceC1832g, int i10) {
        if (i10 >= 0) {
            return new Qj.D(interfaceC1832g, i10);
        }
        throw new IllegalArgumentException(F9.c.a(i10, "Drop count should be non-negative, but had ").toString());
    }

    public static final Object q(InterfaceC1833h interfaceC1833h, InterfaceC1832g interfaceC1832g, Continuation continuation) throws Throwable {
        if (interfaceC1833h instanceof Qj.E0) {
            throw ((Qj.E0) interfaceC1833h).f15956a;
        }
        Object objCollect = interfaceC1832g.collect(interfaceC1833h, continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }

    public static final int r(int i10, List list) {
        int i11;
        byte b10;
        int i12 = ((C7032u) p042bi.v.l0(list)).f86412c;
        if (i10 > ((C7032u) p042bi.v.l0(list)).f86412c) {
            F1.a.a("Index " + i10 + " should be less or equal than last line's end " + i12);
        }
        int size = list.size() - 1;
        int i13 = 0;
        while (true) {
            if (i13 > size) {
                i11 = -(i13 + 1);
                break;
            }
            i11 = (i13 + size) >>> 1;
            C7032u c7032u = (C7032u) list.get(i11);
            if (c7032u.f86411b > i10) {
                b10 = 1;
            } else {
                b10 = c7032u.f86412c <= i10 ? (byte) -1 : (byte) 0;
            }
            if (b10 >= 0) {
                if (b10 <= 0) {
                    break;
                }
                size = i11 - 1;
            } else {
                i13 = i11 + 1;
            }
        }
        if (i11 >= 0 && i11 < list.size()) {
            return i11;
        }
        StringBuilder sbC = C1334e.c(i11, "Found paragraph index ", " should be in range [0, ");
        sbC.append(list.size());
        sbC.append(").\nDebug info: index=");
        sbC.append(i10);
        sbC.append(", paragraphs=[");
        sbC.append(Q1.a.b(list, null, new I.U0(9), 31));
        sbC.append(']');
        F1.a.a(sbC.toString());
        return i11;
    }

    public static final int s(int i10, List list) {
        byte b10;
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            C7032u c7032u = (C7032u) list.get(i12);
            if (c7032u.f86413d > i10) {
                b10 = 1;
            } else {
                b10 = c7032u.f86414e <= i10 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i11 = i12 + 1;
            } else {
                if (b10 <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final int t(ArrayList arrayList, float f10) {
        byte b10;
        if (f10 <= 0.0f) {
            return 0;
        }
        if (f10 >= ((C7032u) p042bi.v.l0(arrayList)).f86416g) {
            return p042bi.o.s(arrayList);
        }
        int size = arrayList.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            C7032u c7032u = (C7032u) arrayList.get(i11);
            if (c7032u.f86415f > f10) {
                b10 = 1;
            } else {
                b10 = c7032u.f86416g <= f10 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i10 = i11 + 1;
            } else {
                if (b10 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final void u(ArrayList arrayList, long j10, p308oi.l lVar) {
        int size = arrayList.size();
        for (int iR = r(p507z1.W.g(j10), arrayList); iR < size; iR++) {
            C7032u c7032u = (C7032u) arrayList.get(iR);
            if (c7032u.f86411b >= p507z1.W.f(j10)) {
                return;
            }
            if (c7032u.f86411b != c7032u.f86412c) {
                lVar.invoke(c7032u);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, Uj.y] */
    public static final Object v(InterfaceC1832g interfaceC1832g, Continuation continuation) {
        Qj.S s10;
        kotlin.jvm.internal.F f10;
        C2043a e10;
        Qj.P p8;
        if (continuation instanceof Qj.S) {
            s10 = (Qj.S) continuation;
            int i10 = s10.f16022d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                s10.f16022d = i10 - Integer.MIN_VALUE;
            } else {
                s10 = new Qj.S(continuation);
            }
        } else {
            s10 = new Qj.S(continuation);
        }
        Object obj = s10.f16021c;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = s10.f16022d;
        ?? r10 = Rj.u.f18532a;
        if (i11 == 0) {
            kotlin.jvm.internal.F fA = C1367y.a(obj);
            fA.f62969a = r10;
            Qj.P p10 = new Qj.P(fA);
            try {
                s10.f16019a = fA;
                s10.f16020b = p10;
                s10.f16022d = 1;
                if (interfaceC1832g.collect(p10, s10) == obj2) {
                    return obj2;
                }
                f10 = fA;
            } catch (C2043a e11) {
                f10 = fA;
                e10 = e11;
                p8 = p10;
                if (e10.f18461a == p8) {
                    throw e10;
                }
                C1727u0.i(s10.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p8 = s10.f16020b;
            f10 = s10.f16019a;
            try {
                p020ai.r.b(obj);
            } catch (C2043a e12) {
                e10 = e12;
                if (e10.f18461a == p8) {
                    throw e10;
                }
                C1727u0.i(s10.getContext());
            }
        }
        T t9 = f10.f62969a;
        if (t9 != r10) {
            return t9;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, Uj.y] */
    public static final Object w(InterfaceC1832g interfaceC1832g, p308oi.p pVar, Continuation continuation) {
        Qj.T t9;
        kotlin.jvm.internal.F f10;
        C2043a e10;
        Qj.Q q2;
        if (continuation instanceof Qj.T) {
            t9 = (Qj.T) continuation;
            int i10 = t9.f16026d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                t9.f16026d = i10 - Integer.MIN_VALUE;
            } else {
                t9 = new Qj.T(continuation);
            }
        } else {
            t9 = new Qj.T(continuation);
        }
        Object obj = t9.f16025c;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = t9.f16026d;
        ?? r10 = Rj.u.f18532a;
        if (i11 == 0) {
            kotlin.jvm.internal.F fA = C1367y.a(obj);
            fA.f62969a = r10;
            Qj.Q q10 = new Qj.Q(pVar, fA);
            try {
                t9.f16023a = fA;
                t9.f16024b = q10;
                t9.f16026d = 1;
                if (interfaceC1832g.collect(q10, t9) == obj2) {
                    return obj2;
                }
                f10 = fA;
            } catch (C2043a e11) {
                f10 = fA;
                e10 = e11;
                q2 = q10;
                if (e10.f18461a == q2) {
                    throw e10;
                }
                C1727u0.i(t9.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q2 = t9.f16024b;
            f10 = t9.f16023a;
            try {
                p020ai.r.b(obj);
            } catch (C2043a e12) {
                e10 = e12;
                if (e10.f18461a == q2) {
                    throw e10;
                }
                C1727u0.i(t9.getContext());
            }
        }
        T t10 = f10.f62969a;
        if (t10 != r10) {
            return t10;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object x(InterfaceC1832g interfaceC1832g, Continuation continuation) {
        Qj.W w;
        kotlin.jvm.internal.F f10;
        C2043a e10;
        Qj.U u9;
        if (continuation instanceof Qj.W) {
            w = (Qj.W) continuation;
            int i10 = w.f16038d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w.f16038d = i10 - Integer.MIN_VALUE;
            } else {
                w = new Qj.W(continuation);
            }
        } else {
            w = new Qj.W(continuation);
        }
        Object obj = w.f16037c;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = w.f16038d;
        if (i11 == 0) {
            kotlin.jvm.internal.F fA = C1367y.a(obj);
            Qj.U u10 = new Qj.U(fA);
            try {
                w.f16035a = fA;
                w.f16036b = u10;
                w.f16038d = 1;
                if (interfaceC1832g.collect(u10, w) == obj2) {
                    return obj2;
                }
                f10 = fA;
            } catch (C2043a e11) {
                f10 = fA;
                e10 = e11;
                u9 = u10;
                if (e10.f18461a == u9) {
                    throw e10;
                }
                C1727u0.i(w.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u9 = w.f16036b;
            f10 = w.f16035a;
            try {
                p020ai.r.b(obj);
            } catch (C2043a e12) {
                e10 = e12;
                if (e10.f18461a == u9) {
                    throw e10;
                }
                C1727u0.i(w.getContext());
            }
        }
        return f10.f62969a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object y(InterfaceC1832g interfaceC1832g, p308oi.p pVar, p150gi.c cVar) {
        Qj.X x10;
        kotlin.jvm.internal.F f10;
        C2043a e10;
        Qj.V v9;
        if (cVar instanceof Qj.X) {
            x10 = (Qj.X) cVar;
            int i10 = x10.f16042d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                x10.f16042d = i10 - Integer.MIN_VALUE;
            } else {
                x10 = new Qj.X(cVar);
            }
        } else {
            x10 = new Qj.X(cVar);
        }
        Object obj = x10.f16041c;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = x10.f16042d;
        if (i11 == 0) {
            kotlin.jvm.internal.F fA = C1367y.a(obj);
            Qj.V v10 = new Qj.V(pVar, fA);
            try {
                x10.f16039a = fA;
                x10.f16040b = v10;
                x10.f16042d = 1;
                if (interfaceC1832g.collect(v10, x10) == obj2) {
                    return obj2;
                }
                f10 = fA;
            } catch (C2043a e11) {
                f10 = fA;
                e10 = e11;
                v9 = v10;
                if (e10.f18461a == v9) {
                    throw e10;
                }
                C1727u0.i(x10.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v9 = x10.f16040b;
            f10 = x10.f16039a;
            try {
                p020ai.r.b(obj);
            } catch (C2043a e12) {
                e10 = e12;
                if (e10.f18461a == v9) {
                    throw e10;
                }
                C1727u0.i(x10.getContext());
            }
        }
        return f10.f62969a;
    }

    public static final InterfaceC1832g z(InterfaceC1832g interfaceC1832g, p108ei.e eVar) {
        if (eVar.get(InterfaceC1721r0.a.f13653a) == null) {
            if (eVar.equals(p108ei.f.f57341a)) {
                return interfaceC1832g;
            }
            return interfaceC1832g instanceof Rj.r ? Rj.r.a.a((Rj.r) interfaceC1832g, eVar, 0, null, 6) : new Rj.j(interfaceC1832g, eVar, 0, null, 12);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + eVar).toString());
    }

    @Override // Re.Q
    public Object a() {
        return Long.valueOf(((L4) I4.f53457b.get()).j0());
    }

    @Override // Re.InterfaceC1941l
    public String c(String str, String str2) {
        return null;
    }
}
