package Ck;

import kotlin.Unit;

/* JADX INFO: renamed from: Ck.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1032q {

    /* JADX INFO: renamed from: Ck.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ O0.i a(InterfaceC1032q interfaceC1032q, O0.i iVar, boolean z10, p308oi.l lVar, p308oi.a aVar, int i10) {
            if ((i10 & 1) != 0) {
                z10 = true;
            }
            boolean z11 = z10;
            if ((i10 & 4) != 0) {
                lVar = new C1030o(0);
            }
            p308oi.l lVar2 = lVar;
            if ((i10 & 8) != 0) {
                aVar = new C1031p(0);
            }
            return interfaceC1032q.a(iVar, z11, null, lVar2, aVar, InterfaceC1018c.b.f2303a);
        }
    }

    O0.i a(O0.i iVar, boolean z10, Q.k kVar, p308oi.l<? super U0.c, Unit> lVar, p308oi.a<Unit> aVar, InterfaceC1018c interfaceC1018c);

    O0.i b(O0.i iVar, p308oi.l lVar, p308oi.a aVar);
}
