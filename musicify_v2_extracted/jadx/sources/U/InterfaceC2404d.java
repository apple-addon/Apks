package U;

import I.C1250l0;
import I.C1251m;

/* JADX INFO: renamed from: U.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2404d {
    static O0.i b(InterfaceC2404d interfaceC2404d, O0.i iVar) {
        long j10 = 1;
        return interfaceC2404d.c(iVar, C1251m.e(0.0f, 400.0f, null, 5), C1251m.e(0.0f, 400.0f, new O1.j((j10 & 4294967295L) | (j10 << 32)), 1), C1251m.e(0.0f, 400.0f, null, 5));
    }

    O0.i a();

    O0.i d();

    default O0.i c(O0.i iVar, C1250l0 c1250l0, C1250l0 c1250l1, C1250l0 c1250l2) {
        return iVar;
    }
}
