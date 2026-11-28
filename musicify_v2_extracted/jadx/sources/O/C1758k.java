package O;

import I.C1269v0;
import I.InterfaceC1249l;
import I.InterfaceC1274y;
import Sb.A4;
import Sb.C4;
import kotlin.Unit;

/* JADX INFO: renamed from: O.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1758k {
    public static final Object a(C1768p c1768p, float f10, InterfaceC1739b interfaceC1739b, Y y10, Object obj, InterfaceC1249l interfaceC1249l, p150gi.i iVar) {
        Object objA;
        float fC = y10.c(obj);
        kotlin.jvm.internal.C c10 = new kotlin.jvm.internal.C();
        c10.f62966a = Float.isNaN(c1768p.f14169j.a()) ? 0.0f : c1768p.f14169j.a();
        if (!Float.isNaN(fC)) {
            float f11 = c10.f62966a;
            if (f11 != fC && (objA = C1269v0.a(f11, fC, f10, interfaceC1249l, new L1.g(interfaceC1739b, 1, c10), iVar)) == p129fi.a.COROUTINE_SUSPENDED) {
                return objA;
            }
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(Ck.e0 e0Var, C1764n.a aVar, p150gi.c cVar) {
        C1752h c1752h;
        if (cVar instanceof C1752h) {
            c1752h = (C1752h) cVar;
            int i10 = c1752h.f14007b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1752h.f14007b = i10 - Integer.MIN_VALUE;
            } else {
                c1752h = new C1752h(cVar);
            }
        } else {
            c1752h = new C1752h(cVar);
        }
        Object obj = c1752h.f14006a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1752h.f14007b;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                C1754i c1754i = new C1754i(e0Var, aVar, null);
                c1752h.f14007b = 1;
                if (Nj.H.e(c1754i, c1752h) == aVar2) {
                    return aVar2;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
        } catch (C1736a unused) {
        }
        return Unit.f62964a;
    }

    public static Object c(C1768p c1768p, C4 c10, p150gi.i iVar) {
        I.R0 r10;
        if (c1768p.d()) {
            r10 = c1768p.f14163d;
            if (r10 == null) {
                kotlin.jvm.internal.l.m("snapAnimationSpec");
                throw null;
            }
        } else {
            r10 = C1742c.f13957a;
        }
        Object objA = c1768p.a(c10, K.O0.Default, new C1746e(c1768p, r10, null), iVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(C1768p c1768p, Object obj, InterfaceC1249l interfaceC1249l, InterfaceC1274y interfaceC1274y, p150gi.c cVar) {
        C1748f c1748f;
        kotlin.jvm.internal.C c10;
        if (cVar instanceof C1748f) {
            c1748f = (C1748f) cVar;
            int i10 = c1748f.f13993c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1748f.f13993c = i10 - Integer.MIN_VALUE;
            } else {
                c1748f = new C1748f(cVar);
            }
        } else {
            c1748f = new C1748f(cVar);
        }
        Object obj2 = c1748f.f13992b;
        Object obj3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1748f.f13993c;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            kotlin.jvm.internal.C c11 = new kotlin.jvm.internal.C();
            c11.f62966a = 0.0f;
            p308oi.r c1750g = new C1750g(c1768p, interfaceC1249l, c11, interfaceC1274y, null);
            c1748f.f13991a = c11;
            c1748f.f13993c = 1;
            if (c1768p.a(obj, K.O0.Default, c1750g, c1748f) == obj3) {
                return obj3;
            }
            c10 = c11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c10 = c1748f.f13991a;
            p020ai.r.b(obj2);
        }
        return new Float(0.0f - c10.f62966a);
    }

    public static Object e(C1768p c1768p, Object obj, A4.a.C0200a c0200a) {
        I.R0 r10;
        InterfaceC1274y interfaceC1274y;
        if (c1768p.d()) {
            r10 = c1768p.f14163d;
            if (r10 == null) {
                kotlin.jvm.internal.l.m("snapAnimationSpec");
                throw null;
            }
        } else {
            r10 = C1742c.f13957a;
        }
        if (c1768p.d()) {
            interfaceC1274y = c1768p.f14164e;
            if (interfaceC1274y == null) {
                kotlin.jvm.internal.l.m("decayAnimationSpec");
                throw null;
            }
        } else {
            interfaceC1274y = C1742c.f13958b;
        }
        return d(c1768p, obj, r10, interfaceC1274y, c0200a);
    }
}
