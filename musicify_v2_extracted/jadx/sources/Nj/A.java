package Nj;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Object] */
    public static final p108ei.e a(p108ei.e eVar, p108ei.e eVar2, final boolean z10) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) eVar.fold(bool, new C1732x(0))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) eVar2.fold(bool, new C1732x(0))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return eVar.plus(eVar2);
        }
        final kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        f10.f62969a = eVar2;
        p108ei.f fVar = p108ei.f.f57341a;
        p108ei.e eVar3 = (p108ei.e) eVar.fold(fVar, new p308oi.p() { // from class: Nj.y
            /* JADX WARN: Type inference failed for: r3v3, types: [T, ei.e] */
            @Override // p308oi.p
            public final Object invoke(Object obj, Object obj2) {
                p108ei.e eVar4 = (p108ei.e) obj;
                ei.e.a aVar = (ei.e.a) obj2;
                if (!(aVar instanceof InterfaceC1730w)) {
                    return eVar4.plus(aVar);
                }
                kotlin.jvm.internal.F f11 = f10;
                if (((p108ei.e) f11.f62969a).get(aVar.getKey()) == null) {
                    return eVar4.plus(z10 ? ((InterfaceC1730w) aVar).r() : (InterfaceC1730w) aVar);
                }
                f11.f62969a = ((p108ei.e) f11.f62969a).minusKey(aVar.getKey());
                return eVar4.plus(((InterfaceC1730w) aVar).C());
            }
        });
        if (zBooleanValue2) {
            f10.f62969a = ((p108ei.e) f10.f62969a).fold(fVar, new C1735z(0, (byte) 0));
        }
        return eVar3.plus((p108ei.e) f10.f62969a);
    }

    public static final p108ei.e b(G g10, p108ei.e eVar) {
        p108ei.e eVarA = a(g10.getCoroutineContext(), eVar, true);
        Xj.c cVar = Y.f13596a;
        return (eVarA == cVar || eVarA.get(ei.d.a.f57340a) != null) ? eVarA : eVarA.plus(cVar);
    }

    public static final U0<?> c(Continuation<?> continuation, p108ei.e eVar, Object obj) {
        U0<?> u9 = null;
        if ((continuation instanceof p150gi.d) && eVar.get(V0.f13591a) != null) {
            p150gi.d callerFrame = (p150gi.d) continuation;
            while (!(callerFrame instanceof V) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof U0) {
                    u9 = (U0) callerFrame;
                    break;
                }
            }
            if (u9 != null) {
                u9.F0(eVar, obj);
            }
        }
        return u9;
    }
}
