package p291o1;

import O0.i;

/* JADX INFO: renamed from: o1.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5564g0 {
    public static final i.c a(InterfaceC5569j interfaceC5569j, int i10) {
        i.c cVar = interfaceC5569j.g().f14372f;
        if (cVar == null || (cVar.f14370d & i10) == 0) {
            return null;
        }
        while (cVar != null) {
            int i11 = cVar.f14369c;
            if ((i11 & 2) != 0) {
                return null;
            }
            if ((i11 & i10) != 0) {
                return cVar;
            }
            cVar = cVar.f14372f;
        }
        return null;
    }
}
