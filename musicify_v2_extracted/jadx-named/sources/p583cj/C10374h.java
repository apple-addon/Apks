package p583cj;

import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10087z;
import bj.C10088a;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p515Yi.C7997b;
import p515Yi.C7998c;
import p515Yi.C8003h;
import p515Yi.C8006k;
import p515Yi.C8008m;
import p515Yi.C8011p;
import p515Yi.C8015t;
import p552aj.C8551b;
import p552aj.C8554e;
import p552aj.C8555f;
import p552aj.C8556g;
import p552aj.InterfaceC8552c;
import p626ej.AbstractC18314b;
import p626ej.AbstractC18320h;
import p626ej.C18316d;
import p626ej.C18318f;
import p626ej.C18322j;
import p626ej.InterfaceC18328p;

/* JADX INFO: renamed from: cj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10374h {

    /* JADX INFO: renamed from: a */
    public static final C18318f f37944a;

    static {
        C18318f c18318f = new C18318f();
        c18318f.m24399a(C10088a.f36822a);
        c18318f.m24399a(C10088a.f36823b);
        c18318f.m24399a(C10088a.f36824c);
        c18318f.m24399a(C10088a.f36825d);
        c18318f.m24399a(C10088a.f36826e);
        c18318f.m24399a(C10088a.f36827f);
        c18318f.m24399a(C10088a.f36828g);
        c18318f.m24399a(C10088a.f36829h);
        c18318f.m24399a(C10088a.f36830i);
        c18318f.m24399a(C10088a.f36831j);
        c18318f.m24399a(C10088a.f36832k);
        c18318f.m24399a(C10088a.f36833l);
        c18318f.m24399a(C10088a.f36834m);
        c18318f.m24399a(C10088a.f36835n);
        f37944a = c18318f;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC10370d.b m14861a(C7998c proto, InterfaceC8552c nameResolver, C8556g typeTable) {
        String strM14454j0;
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(typeTable, "typeTable");
        AbstractC18320h.f<C7998c, C10088a.b> constructorSignature = C10088a.f36822a;
        C19981l.m26524f(constructorSignature, "constructorSignature");
        C10088a.b bVar = (C10088a.b) C8554e.m11045a(proto, constructorSignature);
        String strMo11043c = (bVar == null || (bVar.f36850b & 1) != 1) ? "<init>" : nameResolver.mo11043c(bVar.f36851c);
        if (bVar == null || (bVar.f36850b & 2) != 2) {
            List<C8015t> list = proto.f27471e;
            C19981l.m26524f(list, "getValueParameterList(...)");
            List<C8015t> list2 = list;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
            for (C8015t c8015t : list2) {
                C19981l.m26522d(c8015t);
                String strM14865e = m14865e(C8555f.m11051e(c8015t, typeTable), nameResolver);
                if (strM14865e == null) {
                    return null;
                }
                arrayList.add(strM14865e);
            }
            strM14454j0 = C10083v.m14454j0(arrayList, "", "(", ")V", null, 56);
        } else {
            strM14454j0 = nameResolver.mo11043c(bVar.f36852d);
        }
        return new AbstractC10370d.b(strMo11043c, strM14454j0);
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
    /* JADX INFO: renamed from: b */
    public static p583cj.AbstractC10370d.a m14862b(p515Yi.C8008m r4, p552aj.InterfaceC8552c r5, p552aj.C8556g r6, boolean r7) {
        /*
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.C19981l.m26525g(r4, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.C19981l.m26525g(r5, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.C19981l.m26525g(r6, r0)
            ej.h$f<Yi.m, bj.a$c> r0 = bj.C10088a.f36825d
            java.lang.String r1 = "propertySignature"
            kotlin.jvm.internal.C19981l.m26524f(r0, r1)
            java.lang.Object r0 = p552aj.C8554e.m11045a(r4, r0)
            bj.a$c r0 = (bj.C10088a.c) r0
            r1 = 0
            if (r0 != 0) goto L20
            goto L54
        L20:
            int r2 = r0.f36861b
            r3 = 1
            r2 = r2 & r3
            if (r2 != r3) goto L29
            bj.a$a r0 = r0.f36862c
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 != 0) goto L2f
            if (r7 == 0) goto L2f
            goto L54
        L2f:
            if (r0 == 0) goto L39
            int r7 = r0.f36839b
            r7 = r7 & r3
            if (r7 != r3) goto L39
            int r7 = r0.f36840c
            goto L3b
        L39:
            int r7 = r4.f27613f
        L3b:
            if (r0 == 0) goto L4a
            int r2 = r0.f36839b
            r3 = 2
            r2 = r2 & r3
            if (r2 != r3) goto L4a
            int r4 = r0.f36841d
            java.lang.String r4 = r5.mo11043c(r4)
            goto L55
        L4a:
            Yi.p r4 = p552aj.C8555f.m11050d(r4, r6)
            java.lang.String r4 = m14865e(r4, r5)
            if (r4 != 0) goto L55
        L54:
            return r1
        L55:
            cj.d$a r6 = new cj.d$a
            java.lang.String r5 = r5.mo11043c(r7)
            r6.<init>(r5, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p583cj.C10374h.m14862b(Yi.m, aj.c, aj.g, boolean):cj.d$a");
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC10370d.b m14863c(C8003h proto, InterfaceC8552c nameResolver, C8556g typeTable) {
        String strM3847a;
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(typeTable, "typeTable");
        AbstractC18320h.f<C8003h, C10088a.b> methodSignature = C10088a.f36823b;
        C19981l.m26524f(methodSignature, "methodSignature");
        C10088a.b bVar = (C10088a.b) C8554e.m11045a(proto, methodSignature);
        int i10 = (bVar == null || (bVar.f36850b & 1) != 1) ? proto.f27545f : bVar.f36851c;
        if (bVar == null || (bVar.f36850b & 2) != 2) {
            List listM14391u = C10076o.m14391u(C8555f.m11048b(proto, typeTable));
            List<C8015t> list = proto.f27535L;
            C19981l.m26524f(list, "getValueParameterList(...)");
            List<C8015t> list2 = list;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
            for (C8015t c8015t : list2) {
                C19981l.m26522d(c8015t);
                arrayList.add(C8555f.m11051e(c8015t, typeTable));
            }
            ArrayList arrayListM14465u0 = C10083v.m14465u0(arrayList, listM14391u);
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayListM14465u0, 10));
            Iterator it = arrayListM14465u0.iterator();
            while (it.hasNext()) {
                String strM14865e = m14865e((C8011p) it.next(), nameResolver);
                if (strM14865e == null) {
                    return null;
                }
                arrayList2.add(strM14865e);
            }
            String strM14865e2 = m14865e(C8555f.m11049c(proto, typeTable), nameResolver);
            if (strM14865e2 == null) {
                return null;
            }
            strM3847a = C2446B.m3847a(new StringBuilder(), C10083v.m14454j0(arrayList2, "", "(", ")", null, 56), strM14865e2);
        } else {
            strM3847a = nameResolver.mo11043c(bVar.f36852d);
        }
        return new AbstractC10370d.b(nameResolver.mo11043c(i10), strM3847a);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m14864d(C8008m proto) {
        C19981l.m26525g(proto, "proto");
        C8551b.a aVar = C10369c.f37931a;
        Object objM24422f = proto.m24422f(C10088a.f36826e);
        C19981l.m26524f(objM24422f, "getExtension(...)");
        return aVar.m11037c(((Number) objM24422f).intValue()).booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public static String m14865e(C8011p c8011p, InterfaceC8552c interfaceC8552c) {
        if ((c8011p.f27674c & 16) == 16) {
            return C10368b.m14858b(interfaceC8552c.mo11042b(c8011p.f27680j));
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final Pair<C10372f, C7997b> m14866f(String[] strArr, String[] strings) throws C18322j {
        C19981l.m26525g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(C10367a.m14856a(strArr));
        C10372f c10372fM14867g = m14867g(byteArrayInputStream, strings);
        C7997b.a aVar = C7997b.f27406m0;
        aVar.getClass();
        C18316d c18316d = new C18316d(byteArrayInputStream);
        InterfaceC18328p interfaceC18328p = (InterfaceC18328p) aVar.mo10460a(c18316d, f37944a);
        try {
            c18316d.m24356a(0);
            AbstractC18314b.m24336b(interfaceC18328p);
            return new Pair<>(c10372fM14867g, (C7997b) interfaceC18328p);
        } catch (C18322j e10) {
            e10.f58917a = interfaceC18328p;
            throw e10;
        }
    }

    /* JADX INFO: renamed from: g */
    public static C10372f m14867g(ByteArrayInputStream byteArrayInputStream, String[] strings) {
        C10088a.d dVar = (C10088a.d) C10088a.d.f36876h.m24337c(byteArrayInputStream, f37944a);
        C19981l.m26524f(dVar, "parseDelimitedFrom(...)");
        C19981l.m26525g(strings, "strings");
        List<Integer> list = dVar.f36879c;
        Set setM14433R0 = list.isEmpty() ? C10087z.f36821a : C10083v.m14433R0(list);
        List<C10088a.d.c> list2 = dVar.f36878b;
        C19981l.m26524f(list2, "getRecordList(...)");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list2.size());
        for (C10088a.d.c cVar : list2) {
            int i10 = cVar.f36890c;
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(cVar);
            }
        }
        arrayList.trimToSize();
        return new C10372f(strings, setM14433R0, arrayList);
    }

    /* JADX INFO: renamed from: h */
    public static final Pair<C10372f, C8006k> m14868h(String[] data, String[] strings) throws C18322j {
        C19981l.m26525g(data, "data");
        C19981l.m26525g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(C10367a.m14856a(data));
        C10372f c10372fM14867g = m14867g(byteArrayInputStream, strings);
        C8006k.a aVar = C8006k.f27569x;
        aVar.getClass();
        C18316d c18316d = new C18316d(byteArrayInputStream);
        InterfaceC18328p interfaceC18328p = (InterfaceC18328p) aVar.mo10460a(c18316d, f37944a);
        try {
            c18316d.m24356a(0);
            AbstractC18314b.m24336b(interfaceC18328p);
            return new Pair<>(c10372fM14867g, (C8006k) interfaceC18328p);
        } catch (C18322j e10) {
            e10.f58917a = interfaceC18328p;
            throw e10;
        }
    }
}
