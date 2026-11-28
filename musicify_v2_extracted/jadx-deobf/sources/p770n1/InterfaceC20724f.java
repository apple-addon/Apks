package p770n1;

import de.AbstractC18125f;
import p022B0.C0212c;
import p294O0.InterfaceC4280i;
import p741l1.C20115a;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C20991b0;
import p786o1.C21008k;
import p786o1.InterfaceC21006j;

/* JADX INFO: renamed from: n1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20724f extends InterfaceC21006j {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX INFO: renamed from: K1 */
    default Object mo27283K1(C20726h c20726h) {
        C20991b0 c20991b0;
        if (!mo6438g().f14548H) {
            C20115a.m26656a("ModifierLocal accessed from an unattached node");
        }
        if (!mo6438g().f14548H) {
            C20115a.m26657b("visitAncestors called on an unattached node");
        }
        InterfaceC4280i.c cVar = mo6438g().f14553e;
        C20956E c20956eM27770g = C21008k.m27770g(this);
        while (c20956eM27770g != null) {
            if ((c20956eM27770g.f68163i0.f68354f.f14552d & 32) != 0) {
                while (cVar != null) {
                    if ((cVar.f14551c & 32) != 0) {
                        ?? M27765b = cVar;
                        ?? c0212c = 0;
                        while (M27765b != 0) {
                            if (M27765b instanceof InterfaceC20724f) {
                                InterfaceC20724f interfaceC20724f = (InterfaceC20724f) M27765b;
                                if (interfaceC20724f.mo27284e0().mo24103H0(c20726h)) {
                                    return interfaceC20724f.mo27284e0().mo24109O0(c20726h);
                                }
                            } else if ((M27765b.f14551c & 32) != 0 && (M27765b instanceof AbstractC21012m)) {
                                InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                int i10 = 0;
                                M27765b = M27765b;
                                c0212c = c0212c;
                                while (cVar2 != null) {
                                    if ((cVar2.f14551c & 32) != 0) {
                                        i10++;
                                        c0212c = c0212c;
                                        if (i10 == 1) {
                                            M27765b = cVar2;
                                        } else {
                                            if (c0212c == 0) {
                                                c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                            }
                                            if (M27765b != 0) {
                                                c0212c.m403e(M27765b);
                                                M27765b = 0;
                                            }
                                            c0212c.m403e(cVar2);
                                        }
                                    }
                                    cVar2 = cVar2.f14554f;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                }
                                if (i10 == 1) {
                                }
                            }
                            M27765b = C21008k.m27765b(c0212c);
                        }
                    }
                    cVar = cVar.f14553e;
                }
            }
            c20956eM27770g = c20956eM27770g.m27563H();
            cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
        }
        return c20726h.f67316a.invoke();
    }

    /* JADX INFO: renamed from: e0 */
    default AbstractC18125f mo27284e0() {
        return C20720b.f67315b;
    }
}
