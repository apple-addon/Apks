package Ki;

import Ei.InterfaceC1072e;
import Ei.N;
import Vi.Q;
import Vi.Z;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import p348qj.AbstractC6252o;
import p348qj.C6245h;
import p348qj.C6247j;
import p348qj.C6249l;
import p348qj.C6251n;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11254b;

    public /* synthetic */ n() {
        this.f11253a = 2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:70:0x0182  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean zEquals;
        Object next;
        Ei.I i10;
        C6251n c6251nA;
        AbstractC6252o abstractC6252o;
        p087dj.f fVarF;
        InterfaceC1072e interfaceC1072eC;
        switch (this.f11253a) {
            case 0:
                Method method = (Method) obj;
                boolean z10 = false;
                if (!method.isSynthetic()) {
                    if (((t) this.f11254b).f11260a.isEnum()) {
                        String name = method.getName();
                        if (kotlin.jvm.internal.l.c(name, "values")) {
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            kotlin.jvm.internal.l.f(parameterTypes, "getParameterTypes(...)");
                            if (parameterTypes.length == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (kotlin.jvm.internal.l.c(name, "valueOf")) {
                            zEquals = Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
                        } else {
                            zEquals = false;
                        }
                        if (!zEquals) {
                            z10 = true;
                        }
                    } else {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.b((String) this.f11254b, Q.f24269b);
                return Unit.f62964a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                p173i1.F f10 = (p173i1.F) this.f11254b;
                if (f10 != null) {
                    f10.f59426c = zBooleanValue;
                }
                return Unit.f62964a;
            case 3:
                C6247j.a key = (C6247j.a) obj;
                kotlin.jvm.internal.l.g(key, "key");
                C6247j c6247j = (C6247j) this.f11254b;
                c6247j.getClass();
                C6249l c6249l = c6247j.f74436a;
                Iterator<Gi.b> it = c6249l.f74451k.iterator();
                do {
                    boolean zHasNext = it.hasNext();
                    p087dj.b bVar = key.f74438a;
                    if (!zHasNext) {
                        if (C6247j.f74435c.contains(bVar)) {
                            return null;
                        }
                        C6245h c6245hA = key.f74439b;
                        if (c6245hA == null && (c6245hA = c6249l.f74444d.a(bVar)) == null) {
                            return null;
                        }
                        p087dj.b bVarE = bVar.e();
                        p021aj.c cVar = c6245hA.f74431a;
                        Yi.b bVar2 = c6245hA.f74432b;
                        p021aj.a aVar = c6245hA.f74433c;
                        if (bVarE != null) {
                            InterfaceC1072e interfaceC1072eA = c6247j.a(bVarE, null);
                            p388sj.j jVar = interfaceC1072eA instanceof p388sj.j ? (p388sj.j) interfaceC1072eA : null;
                            if (jVar == null) {
                                return null;
                            }
                            if (!jVar.U().m().contains(bVar.f())) {
                                return null;
                            }
                            c6251nA = jVar.f75739x;
                        } else {
                            Iterator it2 = N.g(c6249l.f74446f, bVar.f56893a).iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    Ei.I i11 = (Ei.I) next;
                                    if (i11 instanceof AbstractC6252o) {
                                        abstractC6252o = (AbstractC6252o) i11;
                                        fVarF = bVar.f();
                                        abstractC6252o.getClass();
                                    }
                                } else {
                                    next = null;
                                }
                                i10 = (Ei.I) next;
                                if (i10 == null) {
                                    return null;
                                }
                                Yi.s sVar = bVar2.f27061g0;
                                kotlin.jvm.internal.l.f(sVar, "getTypeTable(...)");
                                p021aj.g gVar = new p021aj.g(sVar);
                                p021aj.h hVar = p021aj.h.f29181b;
                                Yi.v vVar = bVar2.f27064i0;
                                kotlin.jvm.internal.l.f(vVar, "getVersionRequirementTable(...)");
                                c6251nA = c6247j.f74436a.a(i10, cVar, gVar, aj.h.a.a(vVar), aVar, null);
                                aVar = aVar;
                            } while (!((p388sj.q) ((p348qj.p) abstractC6252o).l()).m().contains(fVarF));
                            i10 = (Ei.I) next;
                            if (i10 == null) {
                                return null;
                            }
                            Yi.s sVar2 = bVar2.f27061g0;
                            kotlin.jvm.internal.l.f(sVar2, "getTypeTable(...)");
                            p021aj.g gVar2 = new p021aj.g(sVar2);
                            p021aj.h hVar2 = p021aj.h.f29181b;
                            Yi.v vVar2 = bVar2.f27064i0;
                            kotlin.jvm.internal.l.f(vVar2, "getVersionRequirementTable(...)");
                            c6251nA = c6247j.f74436a.a(i10, cVar, gVar2, aj.h.a.a(vVar2), aVar, null);
                            aVar = aVar;
                        }
                        return new p388sj.j(c6251nA, bVar2, cVar, aVar, c6245hA.f74434d);
                    }
                    interfaceC1072eC = it.next().c(bVar);
                } while (interfaceC1072eC == null);
                return interfaceC1072eC;
            default:
                p252m1.A coordinates = (p252m1.A) obj;
                kotlin.jvm.internal.l.g(coordinates, "coordinates");
                ((InterfaceC6995q0) this.f11254b).o(Float.intBitsToFloat((int) (coordinates.I(0L) & 4294967295L)));
                return Unit.f62964a;
        }
    }

    public /* synthetic */ n(Object obj, int i10) {
        this.f11253a = i10;
        this.f11254b = obj;
    }
}
