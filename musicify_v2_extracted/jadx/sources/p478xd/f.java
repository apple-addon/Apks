package p478xd;

import Bd.e;
import Bd.h;
import H.C1151a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;
import p303od.a;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.u;
import p303od.v;
import p303od.w;
import p422ud.C6303a;
import p422ud.C6305c;
import p422ud.g;
import p422ud.n;
import p422ud.p;
import p440vd.d;
import p498yd.r;
import p518zd.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f83811c = new f();
    private static final long serialVersionUID = 1;

    /* JADX WARN: Code duplicated, block: B:124:0x0242  */
    /* JADX WARN: Multi-variable type inference failed */
    public final c i(w wVar, p pVar, j jVar, boolean z10, g gVar) throws i {
        d dVarE;
        Object objA;
        boolean z11;
        Object objJ;
        boolean zT;
        Object obj;
        p303od.g gVarV0 = gVar.V0();
        pVar.w();
        c.a aVar = new c.a(gVarV0, gVar, pVar.s());
        l lVarG = b.g(wVar, gVar);
        if (lVarG instanceof l) {
            ((l) lVarG).b(wVar);
        }
        l<?> lVarQ = wVar.q(lVarG, aVar);
        boolean zX1 = gVarV0.x1();
        hd.p.b bVar = null;
        u uVar = wVar.f67407a;
        if (zX1 || gVarV0.Y0()) {
            p303od.g gVarL1 = gVarV0.l1();
            p440vd.c<?> cVarU = uVar.c().u(uVar, gVar, gVarV0);
            dVarE = cVarU == null ? e(uVar, gVarL1) : cVarU.a(uVar, gVarL1, uVar.f74287e.e(uVar, gVar, gVarL1));
        } else {
            dVarE = null;
        }
        p440vd.c<?> cVarA = uVar.c().A(uVar, gVar, gVarV0);
        d dVarE2 = cVarA == null ? e(uVar, gVarV0) : cVarA.a(uVar, gVarV0, uVar.f74287e.e(uVar, gVar, gVarV0));
        n nVar = jVar.f83816b;
        try {
            p303od.g gVarA = jVar.a(gVar, z10, gVarV0);
            if (dVarE != null) {
                if (gVarA == null) {
                    gVarA = gVarV0;
                }
                if (gVarA.l1() == null) {
                    wVar.v(nVar, pVar, "serialization type " + gVarA + " has no content", new Object[0]);
                    throw null;
                }
                gVarA = gVarA.C1(dVarE);
                gVarA.getClass();
            }
            p303od.g gVar2 = gVarA == null ? gVarV0 : gVarA;
            g gVarO = pVar.o();
            if (gVarO == null) {
                wVar.v(nVar, pVar, "could not determine property type", new Object[0]);
                throw null;
            }
            Class<?> clsT0 = gVarO.T0();
            Class<?> cls = gVar2.f67370b;
            u uVar2 = jVar.f83815a;
            uVar2.h(cls).getClass();
            uVar2.h(clsT0).getClass();
            hd.p.b[] bVarArr = {jVar.f83819e, null, null};
            hd.p.b bVar2 = hd.p.b.f59216e;
            for (int i10 = 0; i10 < 3; i10++) {
                hd.p.b bVarA = bVarArr[i10];
                if (bVarA != null) {
                    if (bVar != null) {
                        bVarA = bVar.a(bVarA);
                    }
                    bVar = bVarA;
                }
            }
            hd.p.b bVarA2 = bVar.a(pVar.e());
            hd.p.a aVar2 = hd.p.a.USE_DEFAULTS;
            hd.p.a aVar3 = bVarA2.f59217a;
            if (aVar3 == aVar2) {
                aVar3 = hd.p.a.ALWAYS;
            }
            int i11 = j.a.f83821a[aVar3.ordinal()];
            p342qd.f<?> fVar = nVar.f76800c;
            C6303a c6303a = nVar.f76802e;
            d dVar = dVarE2;
            if (i11 != 1) {
                if (i11 == 2) {
                    if (gVar2.Y0()) {
                        objJ = c.f83786U;
                    } else {
                        obj = null;
                    }
                    zT = true;
                } else if (i11 != 3) {
                    if (i11 != 4) {
                        zT = i11 == 5;
                        if (!gVar2.x1() || uVar2.j(v.WRITE_EMPTY_JSON_ARRAYS)) {
                            obj = null;
                        } else {
                            objJ = c.f83786U;
                        }
                    } else {
                        objJ = wVar.s(bVarA2.f59219c);
                        if (objJ != null) {
                            zT = wVar.t(objJ);
                        }
                    }
                    obj = objJ;
                } else {
                    objJ = c.f83786U;
                }
                obj = objJ;
                zT = true;
            } else {
                if (jVar.f83820f) {
                    Object objNewInstance = jVar.f83818d;
                    if (objNewInstance == null) {
                        boolean zG = uVar2.g(p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS);
                        C6305c c6305c = c6303a.h1().f76747a;
                        if (c6305c == null) {
                            objNewInstance = null;
                        } else {
                            if (zG) {
                                boolean zG2 = fVar.g(p303od.n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
                                Member memberJ1 = c6305c.j1();
                                if (memberJ1 != null) {
                                    Bd.g.c(memberJ1, zG2);
                                }
                            }
                            try {
                                objNewInstance = c6305c.f76755e.newInstance(new Object[0]);
                            } catch (Exception e10) {
                                e = e10;
                                while (e.getCause() != null) {
                                    e = e.getCause();
                                }
                                Annotation[] annotationArr = Bd.g.f1245a;
                                if (e instanceof Error) {
                                    throw ((Error) e);
                                }
                                Bd.g.q(e);
                                throw new IllegalArgumentException("Failed to instantiate bean of type " + c6303a.f76737c.getName() + ": (" + e.getClass().getName() + ") " + Bd.g.f(e), e);
                            }
                        }
                        if (objNewInstance == null) {
                            objNewInstance = Boolean.FALSE;
                        }
                        jVar.f83818d = objNewInstance;
                    }
                    Object obj2 = objNewInstance == Boolean.FALSE ? null : jVar.f83818d;
                    if (obj2 != null) {
                        if (uVar.g(p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                            boolean zG3 = uVar2.g(p303od.n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
                            Member memberJ2 = gVar.j1();
                            if (memberJ2 != null) {
                                Bd.g.c(memberJ2, zG3);
                            }
                        }
                        try {
                            objA = gVar.k1(obj2);
                            z11 = false;
                        } catch (Exception e11) {
                            e = e11;
                            String strT = pVar.t();
                            while (e.getCause() != null) {
                                e = e.getCause();
                            }
                            Annotation[] annotationArr2 = Bd.g.f1245a;
                            if (e instanceof Error) {
                                throw ((Error) e);
                            }
                            Bd.g.q(e);
                            StringBuilder sbH = C1151a.h("Failed to get property '", strT, "' of default ");
                            sbH.append(obj2.getClass().getName());
                            sbH.append(" instance");
                            throw new IllegalArgumentException(sbH.toString());
                        }
                    } else {
                        objA = e.a(gVar2);
                        z11 = true;
                    }
                } else {
                    objA = e.a(gVar2);
                    z11 = true;
                }
                objJ = objA;
                if (objJ != null) {
                    if (objJ.getClass().isArray()) {
                        objJ = Bd.c.j(objJ);
                    }
                    zT = z11;
                    obj = objJ;
                }
                obj = objJ;
                zT = true;
            }
            Class<?>[] clsArrN = pVar.n();
            if (clsArrN == null) {
                if (!nVar.f76804g) {
                    nVar.f76804g = true;
                    a aVar4 = nVar.f76801d;
                    Class<?>[] clsArrO = aVar4 == null ? null : aVar4.O(c6303a);
                    if (clsArrO == null && !fVar.g(p303od.n.DEFAULT_VIEW_INCLUSION)) {
                        clsArrO = n.f76798j;
                    }
                    nVar.f76803f = clsArrO;
                }
                clsArrN = nVar.f76803f;
            }
            c cVar = new c(pVar, gVar, c6303a.f76744k, gVarV0, lVarQ, dVar, gVarA, zT, obj, clsArrN);
            a aVar5 = jVar.f83817c;
            Object objQ = aVar5.q(gVar);
            if (objQ != null) {
                cVar.f(wVar.x(gVar, objQ));
            }
            Bd.n nVarN = aVar5.N(gVar);
            return nVarN != null ? new r(cVar, nVarN) : cVar;
        } catch (i e12) {
            wVar.v(nVar, pVar, Bd.g.f(e12), new Object[0]);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:278:0x0435  */
    /* JADX WARN: Code duplicated, block: B:301:0x0491  */
    /* JADX WARN: Code duplicated, block: B:310:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:367:0x0595  */
    /* JADX WARN: Code duplicated, block: B:401:0x0622  */
    /* JADX WARN: Code duplicated, block: B:403:0x0628  */
    /* JADX WARN: Code duplicated, block: B:404:0x062f  */
    /* JADX WARN: Code duplicated, block: B:406:0x0633  */
    /* JADX WARN: Code duplicated, block: B:407:0x063e  */
    /* JADX WARN: Code duplicated, block: B:410:0x065c  */
    /* JADX WARN: Code duplicated, block: B:415:0x0678  */
    /* JADX WARN: Code duplicated, block: B:417:0x068f  */
    /* JADX WARN: Code duplicated, block: B:421:0x069c  */
    /* JADX WARN: Code duplicated, block: B:425:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:428:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:435:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:437:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:440:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:445:0x0708  */
    /* JADX WARN: Code duplicated, block: B:450:0x072f  */
    /* JADX WARN: Code duplicated, block: B:458:0x075c  */
    /* JADX WARN: Code duplicated, block: B:459:0x0763  */
    /* JADX WARN: Code duplicated, block: B:461:0x076a  */
    /* JADX WARN: Code duplicated, block: B:463:0x0776  */
    /* JADX WARN: Code duplicated, block: B:466:0x0783  */
    /* JADX WARN: Code duplicated, block: B:469:0x0795  */
    /* JADX WARN: Code duplicated, block: B:471:0x079f  */
    /* JADX WARN: Code duplicated, block: B:473:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:474:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:476:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:480:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:484:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:488:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:490:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:492:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:493:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:496:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:499:0x0803  */
    /* JADX WARN: Code duplicated, block: B:504:0x081b  */
    /* JADX WARN: Code duplicated, block: B:505:0x0822  */
    /* JADX WARN: Code duplicated, block: B:507:0x0830  */
    /* JADX WARN: Code duplicated, block: B:509:0x0839  */
    /* JADX WARN: Code duplicated, block: B:512:0x084f  */
    /* JADX WARN: Code duplicated, block: B:514:0x0865 A[LOOP:4: B:508:0x0837->B:514:0x0865, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:517:0x0895 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:518:0x0897  */
    /* JADX WARN: Code duplicated, block: B:519:0x089b  */
    /* JADX WARN: Code duplicated, block: B:523:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:524:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:526:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:529:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:531:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:532:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:535:0x091a  */
    /* JADX WARN: Code duplicated, block: B:541:0x0944  */
    /* JADX WARN: Code duplicated, block: B:543:0x095c  */
    /* JADX WARN: Code duplicated, block: B:547:0x098f  */
    /* JADX WARN: Code duplicated, block: B:549:0x0999 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:550:0x099b  */
    /* JADX WARN: Code duplicated, block: B:552:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:554:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:555:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:559:0x09bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:561:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:563:0x09ca  */
    /* JADX WARN: Code duplicated, block: B:566:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:568:0x09da  */
    /* JADX WARN: Code duplicated, block: B:569:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:571:0x09df  */
    /* JADX WARN: Code duplicated, block: B:601:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:602:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:607:0x0a90  */
    /* JADX WARN: Code duplicated, block: B:618:0x066c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x0668 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x06c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x06ae A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x0813 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x07fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x086e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x084d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x07be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x07c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x07c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x0729 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x0704 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x070b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x0738 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x0702 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x074b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x073c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x06eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01bf, code lost:
    
        if (r10.f59204b == p164hd.InterfaceC5015i.c.OBJECT) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p303od.l j(p303od.w r36, p303od.g r37, p422ud.n r38, boolean r39) throws p303od.i {
        /*
            Method dump skipped, instruction units count: 2736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p478xd.f.j(od.w, od.g, ud.n, boolean):od.l");
    }

    public final l<Object> k(w wVar, p303od.g gVar) throws i {
        Object objE;
        u uVar = wVar.f67407a;
        n nVarI = uVar.i(gVar);
        C6303a c6303a = nVarI.f76802e;
        l<Object> lVarG = b.g(wVar, c6303a);
        if (lVarG != null) {
            return lVarG;
        }
        h hVar = null;
        boolean z10 = false;
        try {
            p303od.g gVarA0 = uVar.c().a0(uVar, c6303a, gVar);
            if (gVarA0 != gVar) {
                if (!gVarA0.v1(gVar.f67370b)) {
                    nVarI = uVar.i(gVarA0);
                }
                z10 = true;
            }
            a aVar = nVarI.f76801d;
            if (aVar != null && (objE = aVar.E(nVarI.f76802e)) != null) {
                if (objE instanceof h) {
                    hVar = (h) objE;
                } else {
                    Class cls = (Class) objE;
                    if (cls != h.a.class && !Bd.g.l(cls)) {
                        if (!h.class.isAssignableFrom(cls)) {
                            throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
                        }
                        p342qd.f<?> fVar = nVarI.f76800c;
                        fVar.e();
                        hVar = (h) Bd.g.e(cls, fVar.g(p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS));
                    }
                }
            }
            if (hVar == null) {
                return j(wVar, gVarA0, nVarI, z10);
            }
            wVar.o();
            p303od.g gVarA = hVar.a();
            if (!gVarA.v1(gVarA0.f67370b)) {
                nVarI = uVar.i(gVarA);
                lVarG = b.g(wVar, nVarI.f76802e);
            }
            if (lVarG == null && !gVarA.y1()) {
                lVarG = j(wVar, gVarA, nVarI, true);
            }
            return new M(hVar, gVarA, lVarG);
        } catch (i e10) {
            wVar.w(nVarI, e10.c(), new Object[0]);
            throw null;
        }
    }

    public final Bd.d l() {
        return new Bd.d(p342qd.h.f74291a);
    }
}
