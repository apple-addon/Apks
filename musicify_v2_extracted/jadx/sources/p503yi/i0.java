package p503yi;

import Bi.r;
import Di.t;
import Ei.H;
import Ei.e0;
import Gi.a;
import Gi.c;
import Hi.N;
import Ji.d;
import Ji.g;
import Ji.i;
import Ji.j;
import Ji.k;
import Ki.C1633f;
import Mi.b;
import Ni.C1677c;
import Ni.p;
import Ni.w;
import Oi.n;
import Qi.h;
import Re.M;
import Vi.Y;
import W.K;
import Wi.m;
import Wi.z;
import com.google.android.gms.internal.cast.B0;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.x;
import p065cj.e;
import p087dj.f;
import p348qj.C6242e;
import p348qj.C6249l;
import p348qj.u;
import p426uj.C6321m;
import vj.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f85741a = new ConcurrentHashMap();

    public static final j a(Class<?> cls) {
        a aVarL;
        c cVarL;
        l.g(cls, "<this>");
        ClassLoader classLoaderD = C1633f.d(cls);
        q0 q0Var = new q0(classLoaderD);
        ConcurrentHashMap concurrentHashMap = f85741a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(q0Var);
        if (weakReference != null) {
            j jVar = (j) weakReference.get();
            if (jVar != null) {
                return jVar;
            }
            concurrentHashMap.remove(q0Var, weakReference);
        }
        g gVar = new g(classLoaderD);
        ClassLoader classLoader = Unit.class.getClassLoader();
        l.f(classLoader, "getClassLoader(...)");
        g gVar2 = new g(classLoader);
        d dVar = new d(classLoaderD);
        String moduleName = "runtime module for " + classLoaderD;
        i iVar = i.f9417b;
        k kVar = k.f9420a;
        l.g(moduleName, "moduleName");
        p408tj.c cVar = new p408tj.c("DeserializationComponentsForJava.ModuleData");
        Di.k kVar2 = new Di.k(cVar, Di.k.a.FROM_DEPENDENCIES);
        N n10 = new N(f.q("<" + moduleName + '>'), cVar, kVar2, 56);
        p408tj.k kVar3 = cVar.f76300a;
        kVar3.lock();
        try {
            if (kVar2.f1461a != null) {
                throw new AssertionError("Built-ins module is already set: " + kVar2.f1461a + " (attempting to reset to " + n10 + ")");
            }
            kVar2.f1461a = n10;
            kVar3.unlock();
            kVar2.f2935f = new Di.i(n10, 0);
            m mVar = new m();
            p381sa.d dVar2 = new p381sa.d(2);
            H h3 = new H(cVar, n10);
            z.a aVar = z.a.f25153a;
            n.a aVar2 = n.f15188a;
            Oi.i iVar2 = Oi.i.f15180a;
            x xVar = x.f36258a;
            K k10 = new K(cVar);
            e0.a aVar3 = e0.a.f3436a;
            b bVar = b.f12590a;
            r rVar = new r(n10, h3);
            w javaTypeEnhancementState = w.f13545d;
            l.g(javaTypeEnhancementState, "javaTypeEnhancementState");
            C1677c c1677c = new C1677c(javaTypeEnhancementState);
            Qi.d dVar3 = Qi.d.f15896a;
            Y y10 = new Y();
            p pVar = p.f13524a;
            vj.n.f77922b.getClass();
            o oVar = vj.n.a.f77924b;
            h hVar = new h(new Qi.c(cVar, dVar, gVar, mVar, aVar2, iVar, iVar2, k10, kVar, dVar2, aVar, aVar3, bVar, n10, rVar, c1677c, y10, pVar, dVar3, oVar, javaTypeEnhancementState, new M(3)));
            e jvmMetadataVersion = e.f37353g;
            l.g(jvmMetadataVersion, "jvmMetadataVersion");
            Wi.n nVar = new Wi.n(gVar, mVar);
            Wi.j jVar2 = new Wi.j(n10, h3, cVar, gVar);
            jVar2.f25103f = jvmMetadataVersion;
            List listL = Bd.c.l(C6321m.f77064a);
            Bi.m mVar2 = n10.f6405d;
            Di.k kVar4 = mVar2 instanceof Di.k ? (Di.k) mVar2 : null;
            Wi.o oVar2 = Wi.o.f25132a;
            if (kVar4 == null || (aVarL = kVar4.L()) == null) {
                aVarL = a.C0059a.f5507a;
            }
            a aVar4 = aVarL;
            if (kVar4 == null || (cVarL = kVar4.L()) == null) {
                cVarL = c.b.f5509a;
            }
            C6249l c6249l = new C6249l(cVar, n10, nVar, jVar2, hVar, iVar, oVar2, xVar, h3, aVar4, cVarL, p065cj.h.f37361a, oVar, new K(cVar), listL, u.f74483a);
            mVar.f25129a = c6249l;
            dVar2.f75504b = new L3.p(hVar);
            t additionalClassPartsProvider = kVar2.L();
            t platformDependentDeclarationFilter = kVar2.L();
            K k11 = new K(cVar);
            l.g(additionalClassPartsProvider, "additionalClassPartsProvider");
            l.g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
            Di.x xVar2 = new Di.x(cVar, gVar2, n10);
            B0 b10 = new B0(xVar2);
            p369rj.a aVar5 = p369rj.a.f75149m;
            xVar2.f74425d = new C6249l(cVar, n10, b10, new C6242e(n10, h3, aVar5), xVar2, p042bi.o.t(new Ci.a(cVar, n10), new Di.g(cVar, n10)), h3, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar5.f68615a, oVar, k11, 262144);
            n10.f6408g = new Hi.K(p042bi.n.m0(new N[]{n10}), 0);
            n10.f6409h = new Hi.r(p042bi.o.t(hVar, xVar2), "CompositeProvider@RuntimeModuleData for " + n10);
            j jVar3 = new j(c6249l, new Ji.a(gVar, mVar));
            while (true) {
                WeakReference weakReference2 = (WeakReference) concurrentHashMap.putIfAbsent(q0Var, new WeakReference(jVar3));
                if (weakReference2 == null) {
                    return jVar3;
                }
                j jVar4 = (j) weakReference2.get();
                if (jVar4 != null) {
                    return jVar4;
                }
                concurrentHashMap.remove(q0Var, weakReference2);
            }
        } catch (Throwable th2) {
            try {
                cVar.f76301b.getClass();
                throw th2;
            } catch (Throwable th3) {
                kVar3.unlock();
                throw th3;
            }
        }
    }
}
