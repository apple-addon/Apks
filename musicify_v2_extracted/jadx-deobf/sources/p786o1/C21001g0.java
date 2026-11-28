package p786o1;

import p294O0.InterfaceC4280i;

/* JADX INFO: renamed from: o1.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21001g0 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i.c m27755a(InterfaceC21006j interfaceC21006j, int i10) {
        InterfaceC4280i.c cVar = interfaceC21006j.mo6438g().f14554f;
        if (cVar == null || (cVar.f14552d & i10) == 0) {
            return null;
        }
        while (cVar != null) {
            int i11 = cVar.f14551c;
            if ((i11 & 2) != 0) {
                return null;
            }
            if ((i11 & i10) != 0) {
                return cVar;
            }
            cVar = cVar.f14554f;
        }
        return null;
    }
}
