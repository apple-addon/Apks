package p786o1;

import java.util.HashSet;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p108F.C1180G;
import p294O0.InterfaceC4280i;
import p741l1.C20115a;

/* JADX INFO: renamed from: o1.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20991b0 {

    /* JADX INFO: renamed from: a */
    public final C20956E f68349a;

    /* JADX INFO: renamed from: b */
    public final b f68350b;

    /* JADX INFO: renamed from: c */
    public final C21030v f68351c;

    /* JADX INFO: renamed from: d */
    public AbstractC20995d0 f68352d;

    /* JADX INFO: renamed from: e */
    public final C20965I0 f68353e;

    /* JADX INFO: renamed from: f */
    public InterfaceC4280i.c f68354f;

    /* JADX INFO: renamed from: g */
    public C0212c<InterfaceC4280i.b> f68355g;

    /* JADX INFO: renamed from: h */
    public C0212c<InterfaceC4280i.b> f68356h;

    /* JADX INFO: renamed from: i */
    public final C0212c<InterfaceC4280i> f68357i;

    /* JADX INFO: renamed from: j */
    public a f68358j;

    /* JADX INFO: renamed from: o1.b0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC4280i.c f68359a;

        /* JADX INFO: renamed from: b */
        public int f68360b;

        /* JADX INFO: renamed from: c */
        public C0212c<InterfaceC4280i.b> f68361c;

        /* JADX INFO: renamed from: d */
        public C0212c<InterfaceC4280i.b> f68362d;

        /* JADX INFO: renamed from: e */
        public boolean f68363e;

        public a(InterfaceC4280i.c cVar, int i10, C0212c<InterfaceC4280i.b> c0212c, C0212c<InterfaceC4280i.b> c0212c2, boolean z10) {
            this.f68359a = cVar;
            this.f68360b = i10;
            this.f68361c = c0212c;
            this.f68362d = c0212c2;
            this.f68363e = z10;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m27712a(int i10, int i11) {
            C0212c<InterfaceC4280i.b> c0212c = this.f68361c;
            int i12 = this.f68360b;
            InterfaceC4280i.b bVar = c0212c.f732a[i10 + i12];
            InterfaceC4280i.b bVar2 = this.f68362d.f732a[i12 + i11];
            return C19981l.m26521c(bVar, bVar2) || bVar.getClass() == bVar2.getClass();
        }
    }

    /* JADX INFO: renamed from: o1.b0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends InterfaceC4280i.c {
        public final String toString() {
            return "<Head>";
        }
    }

    public C20991b0(C20956E c20956e) {
        this.f68349a = c20956e;
        b bVar = new b();
        bVar.f14552d = -1;
        this.f68350b = bVar;
        C21030v c21030v = new C21030v(c20956e);
        this.f68351c = c21030v;
        this.f68352d = c21030v;
        C20965I0 c20965i0 = c21030v.f68485z0;
        this.f68353e = c20965i0;
        this.f68354f = c20965i0;
        this.f68357i = new C0212c<>(0, new InterfaceC4280i[16]);
    }

    /* JADX INFO: renamed from: a */
    public static final void m27704a(C20991b0 c20991b0, InterfaceC4280i.c cVar, AbstractC20995d0 abstractC20995d0) {
        c20991b0.getClass();
        for (InterfaceC4280i.c cVar2 = cVar.f14553e; cVar2 != null; cVar2 = cVar2.f14553e) {
            if (cVar2 == c20991b0.f68350b) {
                C20956E c20956eM27563H = c20991b0.f68349a.m27563H();
                abstractC20995d0.f68386V = c20956eM27563H != null ? c20956eM27563H.f68163i0.f68351c : null;
                c20991b0.f68352d = abstractC20995d0;
                return;
            } else {
                if ((cVar2.f14551c & 2) != 0) {
                    return;
                }
                cVar2.mo6445q2(abstractC20995d0);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC4280i.c m27705b(InterfaceC4280i.b bVar, InterfaceC4280i.c cVar) {
        InterfaceC4280i.c cVarMo3013a;
        if (bVar instanceof AbstractC20986Y) {
            cVarMo3013a = ((AbstractC20986Y) bVar).mo3013a();
            cVarMo3013a.f14551c = C21003h0.m27761f(cVarMo3013a);
        } else {
            C20992c c20992c = new C20992c();
            c20992c.f14551c = C21003h0.m27759d(bVar);
            c20992c.f68365L = bVar;
            c20992c.f68366M = true;
            c20992c.f68368T = new HashSet<>();
            cVarMo3013a = c20992c;
        }
        if (cVarMo3013a.f14548H) {
            C20115a.m26657b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        cVarMo3013a.f14557j = true;
        InterfaceC4280i.c cVar2 = cVar.f14554f;
        if (cVar2 != null) {
            cVar2.f14553e = cVarMo3013a;
            cVarMo3013a.f14554f = cVar2;
        }
        cVar.f14554f = cVarMo3013a;
        cVarMo3013a.f14553e = cVar;
        return cVarMo3013a;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC4280i.c m27706c(InterfaceC4280i.c cVar) {
        boolean z10 = cVar.f14548H;
        if (z10) {
            C1180G<Object> c1180g = C21003h0.f68454a;
            if (!z10) {
                C20115a.m26657b("autoInvalidateRemovedNode called on unattached node");
            }
            C21003h0.m27756a(cVar, -1, 2);
            cVar.mo6443o2();
            cVar.mo6440i2();
        }
        InterfaceC4280i.c cVar2 = cVar.f14554f;
        InterfaceC4280i.c cVar3 = cVar.f14553e;
        if (cVar2 != null) {
            cVar2.f14553e = cVar3;
            cVar.f14554f = null;
        }
        if (cVar3 != null) {
            cVar3.f14554f = cVar2;
            cVar.f14553e = null;
        }
        C19981l.m26522d(cVar3);
        return cVar3;
    }

    /* JADX INFO: renamed from: h */
    public static void m27707h(InterfaceC4280i.b bVar, InterfaceC4280i.b bVar2, InterfaceC4280i.c cVar) {
        if ((bVar instanceof AbstractC20986Y) && (bVar2 instanceof AbstractC20986Y)) {
            C19981l.m26523e(cVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((AbstractC20986Y) bVar2).mo3014c(cVar);
            if (cVar.f14548H) {
                C21003h0.m27758c(cVar);
                return;
            } else {
                cVar.f14558k = true;
                return;
            }
        }
        if (!(cVar instanceof C20992c)) {
            C20115a.m26657b("Unknown Modifier.Node type");
            return;
        }
        C20992c c20992c = (C20992c) cVar;
        if (c20992c.f14548H) {
            c20992c.m27714s2();
        }
        c20992c.f68365L = bVar2;
        c20992c.f14551c = C21003h0.m27759d(bVar2);
        if (c20992c.f14548H) {
            c20992c.m27713r2(false);
        }
        if (cVar.f14548H) {
            C21003h0.m27758c(cVar);
        } else {
            cVar.f14558k = true;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m27708d(int i10) {
        return (this.f68354f.f14552d & i10) != 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m27709e() {
        for (InterfaceC4280i.c cVar = this.f68354f; cVar != null; cVar = cVar.f14554f) {
            cVar.mo6442n2();
            if (cVar.f14557j) {
                C1180G<Object> c1180g = C21003h0.f68454a;
                if (!cVar.f14548H) {
                    C20115a.m26657b("autoInvalidateInsertedNode called on unattached node");
                }
                C21003h0.m27756a(cVar, -1, 1);
            }
            if (cVar.f14558k) {
                C21003h0.m27758c(cVar);
            }
            cVar.f14557j = false;
            cVar.f14558k = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0147 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:39:0x010c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0123  */
    /* JADX WARN: Code duplicated, block: B:47:0x012d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0145  */
    /* JADX WARN: Code duplicated, block: B:71:0x0192  */
    /* JADX WARN: Code duplicated, block: B:72:0x0195  */
    /* JADX WARN: Code duplicated, block: B:74:0x0199  */
    /* JADX WARN: Code duplicated, block: B:75:0x019c  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:77:0x01a8
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: f */
    public final void m27710f(int r32, p022B0.C0212c<p294O0.InterfaceC4280i.b> r33, p022B0.C0212c<p294O0.InterfaceC4280i.b> r34, p294O0.InterfaceC4280i.c r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p786o1.C20991b0.m27710f(int, B0.c, B0.c, O0.i$c, boolean):void");
    }

    /* JADX INFO: renamed from: g */
    public final void m27711g() {
        C20956E c20956e;
        C20952C c20952c;
        InterfaceC21019p0 interfaceC21019p0;
        InterfaceC4280i.c cVar = this.f68353e.f14553e;
        AbstractC20995d0 abstractC20995d0 = this.f68351c;
        while (true) {
            c20956e = this.f68349a;
            if (cVar == null) {
                break;
            }
            InterfaceC20950B interfaceC20950BM27766c = C21008k.m27766c(cVar);
            if (interfaceC20950BM27766c != null) {
                AbstractC20995d0 abstractC20995d1 = cVar.f14556h;
                if (abstractC20995d1 != null) {
                    c20952c = (C20952C) abstractC20995d1;
                    InterfaceC20950B interfaceC20950B = c20952c.f68125z0;
                    c20952c.m27546k2(interfaceC20950BM27766c);
                    if (interfaceC20950B != cVar && (interfaceC21019p0 = c20952c.f68407q0) != null) {
                        interfaceC21019p0.invalidate();
                    }
                } else {
                    c20952c = new C20952C(c20956e, interfaceC20950BM27766c);
                    cVar.mo6445q2(c20952c);
                }
                abstractC20995d0.f68386V = c20952c;
                c20952c.f68385U = abstractC20995d0;
                abstractC20995d0 = c20952c;
            } else {
                cVar.mo6445q2(abstractC20995d0);
            }
            cVar = cVar.f14553e;
        }
        C20956E c20956eM27563H = c20956e.m27563H();
        abstractC20995d0.f68386V = c20956eM27563H != null ? c20956eM27563H.f68163i0.f68351c : null;
        this.f68352d = abstractC20995d0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        InterfaceC4280i.c cVar = this.f68354f;
        C20965I0 c20965i0 = this.f68353e;
        if (cVar == c20965i0) {
            sb2.append("]");
        } else {
            while (cVar != null && cVar != c20965i0) {
                sb2.append(String.valueOf(cVar));
                if (cVar.f14554f == c20965i0) {
                    sb2.append("]");
                    break;
                }
                sb2.append(",");
                cVar = cVar.f14554f;
            }
        }
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }
}
