package p503yi;

import Ei.InterfaceC1088v;
import Ei.a0;
import Ei.n0;
import Yi.s;
import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC5259c;
import kotlin.jvm.internal.C5266j;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.InterfaceC5265i;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.y;
import p042bi.v;
import p065cj.a;
import p065cj.e;
import p065cj.h;
import p109ej.b;
import p109ej.p;
import p146ge.o;
import p426uj.AbstractC6333z;
import p445vi.d;
import p445vi.f;
import p445vi.g;
import p445vi.i;
import p445vi.j;
import p445vi.m;
import p445vi.n;
import p483xi.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class k0 extends H {
    public static E k(AbstractC5259c abstractC5259c) {
        f owner = abstractC5259c.getOwner();
        return owner instanceof E ? (E) owner : C6935h.f85739b;
    }

    @Override // kotlin.jvm.internal.H
    public final g a(C5266j c5266j) {
        E container = k(c5266j);
        String name = c5266j.getName();
        String signature = c5266j.getSignature();
        Object boundReceiver = c5266j.getBoundReceiver();
        l.g(container, "container");
        l.g(name, "name");
        l.g(signature, "signature");
        return new H(container, name, signature, null, boundReceiver);
    }

    @Override // kotlin.jvm.internal.H
    public final d b(Class cls) {
        return C6934g.a(cls);
    }

    @Override // kotlin.jvm.internal.H
    public final f c(Class jClass) {
        Object objPutIfAbsent;
        o oVar = C6934g.f85737a;
        l.g(jClass, "jClass");
        o oVar2 = C6934g.f85738b;
        oVar2.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) oVar2.f58793b;
        Object objInvoke = concurrentHashMap.get(jClass);
        if (objInvoke == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(jClass, (objInvoke = ((p308oi.l) oVar2.f58792a).invoke(jClass)))) != null) {
            objInvoke = objPutIfAbsent;
        }
        return (f) objInvoke;
    }

    @Override // kotlin.jvm.internal.H
    public final i d(kotlin.jvm.internal.o oVar) {
        return new J(k(oVar), oVar.getName(), oVar.getSignature(), oVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.H
    public final j e(q qVar) {
        return new L(k(qVar), qVar.getName(), qVar.getSignature(), qVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.H
    public final m f(u uVar) {
        return new X(k(uVar), uVar.getName(), uVar.getSignature(), uVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.H
    public final n g(w wVar) {
        return new Y(k(wVar), wVar.getName(), wVar.getSignature(), wVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.H
    public final p445vi.o h(y yVar) {
        return new Z(k(yVar), yVar.getName(), yVar.getSignature());
    }

    @Override // kotlin.jvm.internal.H
    public final String i(InterfaceC5265i interfaceC5265i) throws p109ej.j {
        H hB;
        Metadata metadata = (Metadata) interfaceC5265i.getClass().getAnnotation(Metadata.class);
        H h3 = null;
        if (metadata != null) {
            String[] strArrD1 = metadata.d1();
            if (strArrD1.length == 0) {
                strArrD1 = null;
            }
            if (strArrD1 != null) {
                String[] strings = metadata.d2();
                p109ej.f fVar = h.f37361a;
                l.g(strings, "strings");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.a(strArrD1));
                p109ej.f fVar2 = h.f37361a;
                p065cj.f fVarG = h.g(byteArrayInputStream, strings);
                Yi.h.a aVar = Yi.h.f27161X;
                p109ej.f fVar3 = h.f37361a;
                aVar.getClass();
                p109ej.d dVar = new p109ej.d(byteArrayInputStream);
                p pVar = (p) aVar.a(dVar, fVar3);
                try {
                    dVar.a(0);
                    b.b(pVar);
                    Pair pair = new Pair(fVarG, (Yi.h) pVar);
                    p065cj.f fVar4 = (p065cj.f) pair.component1();
                    Yi.h hVar = (Yi.h) pair.component2();
                    e eVar = new e(metadata.mv(), (metadata.xi() & 8) != 0);
                    Class<?> cls = interfaceC5265i.getClass();
                    s sVar = hVar.f27164M;
                    l.f(sVar, "getTypeTable(...)");
                    h3 = new H(C6935h.f85739b, (a0) p0.f(cls, hVar, fVar4, new p021aj.g(sVar), eVar, c.f84137a));
                } catch (p109ej.j e10) {
                    e10.f57396a = pVar;
                    throw e10;
                }
            }
        }
        if (h3 == null || (hB = p0.b(h3)) == null) {
            return super.i(interfaceC5265i);
        }
        p130fj.q qVar = m0.f85768a;
        InterfaceC1088v interfaceC1088vX = hB.r();
        StringBuilder sb2 = new StringBuilder();
        m0.a(interfaceC1088vX, sb2);
        List<n0> listG = interfaceC1088vX.g();
        l.f(listG, "getValueParameters(...)");
        v.h0(listG, sb2, ", ", "(", ")", l0.f85766a, 48);
        sb2.append(" -> ");
        AbstractC6333z returnType = interfaceC1088vX.getReturnType();
        l.d(returnType);
        sb2.append(m0.d(returnType));
        return sb2.toString();
    }

    @Override // kotlin.jvm.internal.H
    public final String j(kotlin.jvm.internal.n nVar) {
        return i(nVar);
    }
}
