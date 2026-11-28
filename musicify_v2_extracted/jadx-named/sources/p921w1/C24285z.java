package p921w1;

import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C21008k;
import p786o1.InterfaceC20961G0;

/* JADX INFO: renamed from: w1.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24285z {
    /* JADX WARN: Code duplicated, block: B:35:0x0062 A[LOOP:0: B:4:0x000b->B:35:0x0062, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0065 A[EDGE_INSN: B:43:0x0065->B:36:0x0065 BREAK  A[LOOP:0: B:4:0x000b->B:35:0x0062], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final C24284y m30511a(C20956E c20956e, boolean z10) {
        InterfaceC4280i.c cVar = c20956e.f68163i0.f68354f;
        Object obj = null;
        if ((cVar.f14552d & 8) != 0) {
            loop0: while (cVar != null) {
                if ((cVar.f14551c & 8) == 0) {
                    if ((cVar.f14552d & 8) != 0) {
                        break;
                        break;
                    }
                    cVar = cVar.f14554f;
                } else {
                    InterfaceC4280i.c cVarM27765b = cVar;
                    C0212c c0212c = null;
                    while (cVarM27765b != null) {
                        if (cVarM27765b instanceof InterfaceC20961G0) {
                            obj = cVarM27765b;
                            break loop0;
                        }
                        if ((cVarM27765b.f14551c & 8) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                            int i10 = 0;
                            for (InterfaceC4280i.c cVar2 = ((AbstractC21012m) cVarM27765b).f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
                                if ((cVar2.f14551c & 8) != 0) {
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
                    if ((cVar.f14552d & 8) != 0) {
                        break;
                    }
                    cVar = cVar.f14554f;
                }
            }
        }
        C19981l.m26522d(obj);
        InterfaceC4280i.c cVarMo6438g = ((InterfaceC20961G0) obj).mo6438g();
        C24276q c24276qMo27604u = c20956e.mo27604u();
        if (c24276qMo27604u == null) {
            c24276qMo27604u = new C24276q();
        }
        return new C24284y(cVarMo6438g, z10, c20956e, c24276qMo27604u);
    }
}
