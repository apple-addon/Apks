package p874t1;

import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import p022B0.C0212c;
import p294O0.InterfaceC4280i;
import p741l1.C20115a;
import p786o1.AbstractC20995d0;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C20991b0;
import p786o1.C21008k;
import p786o1.InterfaceC21006j;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: t1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23247c {
    /* JADX INFO: renamed from: a */
    public static final Object m29548a(InterfaceC21006j interfaceC21006j, InterfaceC21222a interfaceC21222a, AbstractC18775c abstractC18775c) {
        Object obj;
        C20991b0 c20991b0;
        if (!interfaceC21006j.mo6438g().f14548H) {
            return Unit.f64582a;
        }
        if (!interfaceC21006j.mo6438g().f14548H) {
            C20115a.m26657b("visitAncestors called on an unattached node");
        }
        InterfaceC4280i.c cVar = interfaceC21006j.mo6438g().f14553e;
        C20956E c20956eM27770g = C21008k.m27770g(interfaceC21006j);
        loop0: while (true) {
            obj = null;
            if (c20956eM27770g == null) {
                break;
            }
            if ((c20956eM27770g.f68163i0.f68354f.f14552d & 524288) != 0) {
                while (cVar != null) {
                    if ((cVar.f14551c & 524288) != 0) {
                        InterfaceC4280i.c cVarM27765b = cVar;
                        C0212c c0212c = null;
                        while (cVarM27765b != null) {
                            if (cVarM27765b instanceof InterfaceC23245a) {
                                obj = cVarM27765b;
                                break loop0;
                            }
                            if ((cVarM27765b.f14551c & 524288) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                int i10 = 0;
                                for (InterfaceC4280i.c cVar2 = ((AbstractC21012m) cVarM27765b).f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
                                    if ((cVar2.f14551c & 524288) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVarM27765b = cVar2;
                                        } else {
                                            if (c0212c == null) {
                                                c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                            }
                                            if (cVarM27765b != null) {
                                                c0212c.m403e(cVarM27765b);
                                                cVarM27765b = null;
                                            }
                                            c0212c.m403e(cVar2);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            cVarM27765b = C21008k.m27765b(c0212c);
                        }
                    }
                    cVar = cVar.f14553e;
                }
            }
            c20956eM27770g = c20956eM27770g.m27563H();
            cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
        }
        InterfaceC23245a interfaceC23245a = (InterfaceC23245a) obj;
        if (interfaceC23245a == null) {
            return Unit.f64582a;
        }
        AbstractC20995d0 abstractC20995d0M27769f = C21008k.m27769f(interfaceC21006j);
        Object objMo10319Y1 = interfaceC23245a.mo10319Y1(abstractC20995d0M27769f, new C23246b(interfaceC21222a, abstractC20995d0M27769f), abstractC18775c);
        return objMo10319Y1 == EnumC18475a.COROUTINE_SUSPENDED ? objMo10319Y1 : Unit.f64582a;
    }
}
