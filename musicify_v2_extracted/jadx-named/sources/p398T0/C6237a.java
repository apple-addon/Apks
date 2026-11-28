package p398T0;

import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p294O0.InterfaceC4280i;
import p741l1.C20115a;
import p757m1.InterfaceC20519g;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C20991b0;
import p786o1.C21008k;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: T0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6237a {
    /* JADX WARN: Code duplicated, block: B:55:0x009f A[PHI: r0
      0x009f: PHI (r0v10 int) = (r0v5 int), (r0v6 int), (r0v7 int), (r0v8 int), (r0v9 int) binds: [B:54:0x009d, B:57:0x00a2, B:60:0x00a6, B:63:0x00aa, B:66:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public static final <T> T m8543a(C6228J c6228j, int i10, InterfaceC21233l<? super InterfaceC20519g.a, ? extends T> interfaceC21233l) {
        int i11;
        InterfaceC4280i.c cVarM27765b;
        InterfaceC20519g interfaceC20519gM8514v2;
        C20991b0 c20991b0;
        if (!c6228j.f14549a.f14548H) {
            C20115a.m26657b("visitAncestors called on an unattached node");
        }
        InterfaceC4280i.c cVar = c6228j.f14549a.f14553e;
        C20956E c20956eM27770g = C21008k.m27770g(c6228j);
        loop0: while (true) {
            i11 = 1;
            if (c20956eM27770g == null) {
                cVarM27765b = null;
                break;
            }
            if ((c20956eM27770g.f68163i0.f68354f.f14552d & 1024) != 0) {
                while (cVar != null) {
                    if ((cVar.f14551c & 1024) != 0) {
                        cVarM27765b = cVar;
                        C0212c c0212c = null;
                        while (cVarM27765b != null) {
                            if (cVarM27765b instanceof C6228J) {
                                break loop0;
                            }
                            if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                int i12 = 0;
                                for (InterfaceC4280i.c cVar2 = ((AbstractC21012m) cVarM27765b).f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
                                    if ((cVar2.f14551c & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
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
                                if (i12 == 1) {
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
        C6228J c6228j2 = (C6228J) cVarM27765b;
        if ((c6228j2 != null && C19981l.m26521c(c6228j2.m8514v2(), c6228j.m8514v2())) || (interfaceC20519gM8514v2 = c6228j.m8514v2()) == null) {
            return null;
        }
        int i13 = 5;
        if (i10 == 5) {
            i11 = i13;
        } else {
            i13 = 6;
            if (i10 == 6) {
                i11 = i13;
            } else {
                i13 = 3;
                if (i10 == 3) {
                    i11 = i13;
                } else {
                    i13 = 4;
                    if (i10 == 4) {
                        i11 = i13;
                    } else {
                        i13 = 2;
                        if (i10 == 1) {
                            i11 = i13;
                        } else if (i10 != 2) {
                            throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                        }
                    }
                }
            }
        }
        return (T) interfaceC20519gM8514v2.mo9790X0(interfaceC21233l, i11);
    }
}
