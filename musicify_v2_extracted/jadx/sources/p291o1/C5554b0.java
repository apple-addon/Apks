package p291o1;

import B0.c;
import F.G;
import O0.i;
import java.util.HashSet;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: o1.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5554b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f66675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f66676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C5586v f66677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC5558d0 f66678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I0 f66679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i.c f66680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c<i.b> f66681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c<i.b> f66682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c<i> f66683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f66684j;

    /* JADX INFO: renamed from: o1.b0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i.c f66685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f66686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c<i.b> f66687c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c<i.b> f66688d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f66689e;

        public a(i.c cVar, int i10, c<i.b> cVar2, c<i.b> cVar3, boolean z10) {
            this.f66685a = cVar;
            this.f66686b = i10;
            this.f66687c = cVar2;
            this.f66688d = cVar3;
            this.f66689e = z10;
        }

        public final boolean a(int i10, int i11) {
            c<i.b> cVar = this.f66687c;
            int i12 = this.f66686b;
            i.b bVar = cVar.f755a[i10 + i12];
            i.b bVar2 = this.f66688d.f755a[i12 + i11];
            return l.c(bVar, bVar2) || bVar.getClass() == bVar2.getClass();
        }
    }

    /* JADX INFO: renamed from: o1.b0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends i.c {
        public final String toString() {
            return "<Head>";
        }
    }

    public C5554b0(E e10) {
        this.f66675a = e10;
        b bVar = new b();
        bVar.f14370d = -1;
        this.f66676b = bVar;
        C5586v c5586v = new C5586v(e10);
        this.f66677c = c5586v;
        this.f66678d = c5586v;
        I0 i10 = c5586v.f66811z0;
        this.f66679e = i10;
        this.f66680f = i10;
        this.f66683i = new c<>(0, new i[16]);
    }

    public static final void a(C5554b0 c5554b0, i.c cVar, AbstractC5558d0 abstractC5558d0) {
        c5554b0.getClass();
        for (i.c cVar2 = cVar.f14371e; cVar2 != null; cVar2 = cVar2.f14371e) {
            if (cVar2 == c5554b0.f66676b) {
                E eH = c5554b0.f66675a.H();
                abstractC5558d0.f66712V = eH != null ? eH.f66494i0.f66677c : null;
                c5554b0.f66678d = abstractC5558d0;
                return;
            } else {
                if ((cVar2.f14369c & 2) != 0) {
                    return;
                }
                cVar2.q2(abstractC5558d0);
            }
        }
    }

    public static i.c b(i.b bVar, i.c cVar) {
        i.c cVarA;
        if (bVar instanceof Y) {
            cVarA = ((Y) bVar).a();
            cVarA.f14369c = C5566h0.f(cVarA);
        } else {
            C5555c c5555c = new C5555c();
            c5555c.f14369c = C5566h0.d(bVar);
            c5555c.f66691L = bVar;
            c5555c.f66692M = true;
            c5555c.f66694T = new HashSet<>();
            cVarA = c5555c;
        }
        if (cVarA.f14366H) {
            p234l1.a.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        cVarA.f14375j = true;
        i.c cVar2 = cVar.f14372f;
        if (cVar2 != null) {
            cVar2.f14371e = cVarA;
            cVarA.f14372f = cVar2;
        }
        cVar.f14372f = cVarA;
        cVarA.f14371e = cVar;
        return cVarA;
    }

    public static i.c c(i.c cVar) {
        boolean z10 = cVar.f14366H;
        if (z10) {
            G<Object> g10 = C5566h0.f66780a;
            if (!z10) {
                p234l1.a.b("autoInvalidateRemovedNode called on unattached node");
            }
            C5566h0.a(cVar, -1, 2);
            cVar.o2();
            cVar.i2();
        }
        i.c cVar2 = cVar.f14372f;
        i.c cVar3 = cVar.f14371e;
        if (cVar2 != null) {
            cVar2.f14371e = cVar3;
            cVar.f14372f = null;
        }
        if (cVar3 != null) {
            cVar3.f14372f = cVar2;
            cVar.f14371e = null;
        }
        l.d(cVar3);
        return cVar3;
    }

    public static void h(i.b bVar, i.b bVar2, i.c cVar) {
        if ((bVar instanceof Y) && (bVar2 instanceof Y)) {
            l.e(cVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((Y) bVar2).c(cVar);
            if (cVar.f14366H) {
                C5566h0.c(cVar);
                return;
            } else {
                cVar.f14376k = true;
                return;
            }
        }
        if (!(cVar instanceof C5555c)) {
            p234l1.a.b("Unknown Modifier.Node type");
            return;
        }
        C5555c c5555c = (C5555c) cVar;
        if (c5555c.f14366H) {
            c5555c.s2();
        }
        c5555c.f66691L = bVar2;
        c5555c.f14369c = C5566h0.d(bVar2);
        if (c5555c.f14366H) {
            c5555c.r2(false);
        }
        if (cVar.f14366H) {
            C5566h0.c(cVar);
        } else {
            cVar.f14376k = true;
        }
    }

    public final boolean d(int i10) {
        return (this.f66680f.f14370d & i10) != 0;
    }

    public final void e() {
        for (i.c cVar = this.f66680f; cVar != null; cVar = cVar.f14372f) {
            cVar.n2();
            if (cVar.f14375j) {
                G<Object> g10 = C5566h0.f66780a;
                if (!cVar.f14366H) {
                    p234l1.a.b("autoInvalidateInsertedNode called on unattached node");
                }
                C5566h0.a(cVar, -1, 1);
            }
            if (cVar.f14376k) {
                C5566h0.c(cVar);
            }
            cVar.f14375j = false;
            cVar.f14376k = false;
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
    public final void f(int r32, B0.c<O0.i.b> r33, B0.c<O0.i.b> r34, O0.i.c r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p291o1.C5554b0.f(int, B0.c, B0.c, O0.i$c, boolean):void");
    }

    public final void g() {
        E e10;
        C c10;
        p0 p0Var;
        i.c cVar = this.f66679e.f14371e;
        AbstractC5558d0 abstractC5558d0 = this.f66677c;
        while (true) {
            e10 = this.f66675a;
            if (cVar == null) {
                break;
            }
            B bC = C5571k.c(cVar);
            if (bC != null) {
                AbstractC5558d0 abstractC5558d1 = cVar.f14374h;
                if (abstractC5558d1 != null) {
                    c10 = (C) abstractC5558d1;
                    B b10 = c10.f66456z0;
                    c10.k2(bC);
                    if (b10 != cVar && (p0Var = c10.f66733q0) != null) {
                        p0Var.invalidate();
                    }
                } else {
                    c10 = new C(e10, bC);
                    cVar.q2(c10);
                }
                abstractC5558d0.f66712V = c10;
                c10.f66711U = abstractC5558d0;
                abstractC5558d0 = c10;
            } else {
                cVar.q2(abstractC5558d0);
            }
            cVar = cVar.f14371e;
        }
        E eH = e10.H();
        abstractC5558d0.f66712V = eH != null ? eH.f66494i0.f66677c : null;
        this.f66678d = abstractC5558d0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        i.c cVar = this.f66680f;
        I0 i10 = this.f66679e;
        if (cVar == i10) {
            sb2.append("]");
        } else {
            while (cVar != null && cVar != i10) {
                sb2.append(String.valueOf(cVar));
                if (cVar.f14372f == i10) {
                    sb2.append("]");
                    break;
                }
                sb2.append(",");
                cVar = cVar.f14372f;
            }
        }
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }
}
