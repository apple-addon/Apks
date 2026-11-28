package p065cj;

import J3.B;
import Yi.c;
import Yi.k;
import Yi.m;
import Yi.t;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p021aj.b;
import p021aj.e;
import p021aj.g;
import p042bi.o;
import p042bi.p;
import p042bi.v;
import p042bi.z;
import p043bj.a;
import p109ej.d;
import p109ej.f;
import p109ej.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f37361a;

    static {
        f fVar = new f();
        fVar.a(a.f36261a);
        fVar.a(a.f36262b);
        fVar.a(a.f36263c);
        fVar.a(a.f36264d);
        fVar.a(a.f36265e);
        fVar.a(a.f36266f);
        fVar.a(a.f36267g);
        fVar.a(a.f36268h);
        fVar.a(a.f36269i);
        fVar.a(a.f36270j);
        fVar.a(a.f36271k);
        fVar.a(a.l);
        fVar.a(a.f36272m);
        fVar.a(a.f36273n);
        f37361a = fVar;
    }

    public static d.b a(c proto, p021aj.c nameResolver, g typeTable) {
        String strJ0;
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(typeTable, "typeTable");
        ej.h.f<c, a.b> constructorSignature = a.f36261a;
        l.f(constructorSignature, "constructorSignature");
        a.b bVar = (a.b) e.a(proto, constructorSignature);
        String strC = (bVar == null || (bVar.f36288b & 1) != 1) ? "<init>" : nameResolver.c(bVar.f36289c);
        if (bVar == null || (bVar.f36288b & 2) != 2) {
            List<t> list = proto.f27100e;
            l.f(list, "getValueParameterList(...)");
            List<t> list2 = list;
            ArrayList arrayList = new ArrayList(p.A(list2, 10));
            for (t tVar : list2) {
                l.d(tVar);
                String strE = e(p021aj.f.e(tVar, typeTable), nameResolver);
                if (strE == null) {
                    return null;
                }
                arrayList.add(strE);
            }
            strJ0 = v.j0(arrayList, "", "(", ")V", null, 56);
        } else {
            strJ0 = nameResolver.c(bVar.f36290d);
        }
        return new d.b(strC, strJ0);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 java.lang.String, still in use, count: 2, list:
          (r4v2 java.lang.String) from 0x0052: IF  (r4v2 java.lang.String) == (null java.lang.String)  -> B:23:0x0054 A[HIDDEN] (LINE:83)
          (r4v2 java.lang.String) from 0x0055: PHI (r4 I:??) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:22:0x0052, B:20:0x0043] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static cj.d.a b(Yi.m r4, p021aj.c r5, p021aj.g r6, boolean r7) {
        /*
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.l.g(r6, r0)
            ej.h$f<Yi.m, bj.a$c> r0 = p043bj.a.f36264d
            java.lang.String r1 = "propertySignature"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p021aj.e.a(r4, r0)
            bj.a$c r0 = (bj.a.c) r0
            r1 = 0
            if (r0 != 0) goto L20
            goto L54
        L20:
            int r2 = r0.f36298b
            r3 = 1
            r2 = r2 & r3
            if (r2 != r3) goto L29
            bj.a$a r0 = r0.f36299c
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 != 0) goto L2f
            if (r7 == 0) goto L2f
            goto L54
        L2f:
            if (r0 == 0) goto L39
            int r7 = r0.f36277b
            r7 = r7 & r3
            if (r7 != r3) goto L39
            int r7 = r0.f36278c
            goto L3b
        L39:
            int r7 = r4.f27237f
        L3b:
            if (r0 == 0) goto L4a
            int r2 = r0.f36277b
            r3 = 2
            r2 = r2 & r3
            if (r2 != r3) goto L4a
            int r4 = r0.f36279d
            java.lang.String r4 = r5.c(r4)
            goto L55
        L4a:
            Yi.p r4 = p021aj.f.d(r4, r6)
            java.lang.String r4 = e(r4, r5)
            if (r4 != 0) goto L55
        L54:
            return r1
        L55:
            cj.d$a r6 = new cj.d$a
            java.lang.String r5 = r5.c(r7)
            r6.<init>(r5, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p065cj.h.b(Yi.m, aj.c, aj.g, boolean):cj.d$a");
    }

    public static d.b c(Yi.h proto, p021aj.c nameResolver, g typeTable) {
        String strA;
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(typeTable, "typeTable");
        ej.h.f<Yi.h, a.b> methodSignature = a.f36262b;
        l.f(methodSignature, "methodSignature");
        a.b bVar = (a.b) e.a(proto, methodSignature);
        int i10 = (bVar == null || (bVar.f36288b & 1) != 1) ? proto.f27173f : bVar.f36289c;
        if (bVar == null || (bVar.f36288b & 2) != 2) {
            List listU = o.u(p021aj.f.b(proto, typeTable));
            List<t> list = proto.f27163L;
            l.f(list, "getValueParameterList(...)");
            List<t> list2 = list;
            ArrayList arrayList = new ArrayList(p.A(list2, 10));
            for (t tVar : list2) {
                l.d(tVar);
                arrayList.add(p021aj.f.e(tVar, typeTable));
            }
            ArrayList arrayListU0 = v.u0(arrayList, listU);
            ArrayList arrayList2 = new ArrayList(p.A(arrayListU0, 10));
            Iterator it = arrayListU0.iterator();
            while (it.hasNext()) {
                String strE = e((Yi.p) it.next(), nameResolver);
                if (strE == null) {
                    return null;
                }
                arrayList2.add(strE);
            }
            String strE2 = e(p021aj.f.c(proto, typeTable), nameResolver);
            if (strE2 == null) {
                return null;
            }
            strA = B.a(new StringBuilder(), v.j0(arrayList2, "", "(", ")", null, 56), strE2);
        } else {
            strA = nameResolver.c(bVar.f36290d);
        }
        return new d.b(nameResolver.c(i10), strA);
    }

    public static final boolean d(m proto) {
        l.g(proto, "proto");
        b.a aVar = c.f37348a;
        Object objF = proto.f(a.f36265e);
        l.f(objF, "getExtension(...)");
        return aVar.c(((Number) objF).intValue()).booleanValue();
    }

    public static String e(Yi.p pVar, p021aj.c cVar) {
        if ((pVar.f27296c & 16) == 16) {
            return b.b(cVar.b(pVar.f27302j));
        }
        return null;
    }

    public static final Pair<f, Yi.b> f(String[] strArr, String[] strings) throws j {
        l.g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.a(strArr));
        f fVarG = g(byteArrayInputStream, strings);
        Yi.b.a aVar = Yi.b.f27037m0;
        aVar.getClass();
        d dVar = new d(byteArrayInputStream);
        p109ej.p pVar = (p109ej.p) aVar.a(dVar, f37361a);
        try {
            dVar.a(0);
            p109ej.b.b(pVar);
            return new Pair<>(fVarG, (Yi.b) pVar);
        } catch (j e10) {
            e10.f57396a = pVar;
            throw e10;
        }
    }

    public static f g(ByteArrayInputStream byteArrayInputStream, String[] strings) {
        a.d dVar = (a.d) a.d.f36313h.c(byteArrayInputStream, f37361a);
        l.f(dVar, "parseDelimitedFrom(...)");
        l.g(strings, "strings");
        List<Integer> list = dVar.f36316c;
        Set setR0 = list.isEmpty() ? z.f36260a : v.R0(list);
        List<a.d.c> list2 = dVar.f36315b;
        l.f(list2, "getRecordList(...)");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list2.size());
        for (a.d.c cVar : list2) {
            int i10 = cVar.f36327c;
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(cVar);
            }
        }
        arrayList.trimToSize();
        return new f(strings, setR0, arrayList);
    }

    public static final Pair<f, k> h(String[] data, String[] strings) throws j {
        l.g(data, "data");
        l.g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.a(data));
        f fVarG = g(byteArrayInputStream, strings);
        k.a aVar = k.f27194x;
        aVar.getClass();
        d dVar = new d(byteArrayInputStream);
        p109ej.p pVar = (p109ej.p) aVar.a(dVar, f37361a);
        try {
            dVar.a(0);
            p109ej.b.b(pVar);
            return new Pair<>(fVarG, (k) pVar);
        } catch (j e10) {
            e10.f57396a = pVar;
            throw e10;
        }
    }
}
