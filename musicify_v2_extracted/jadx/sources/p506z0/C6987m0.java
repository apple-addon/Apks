package p506z0;

import p108ei.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: renamed from: z0.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6987m0 {
    public static final InterfaceC6983k0 a(e eVar) {
        InterfaceC6983k0 interfaceC6983k0 = (InterfaceC6983k0) eVar.get(InterfaceC6983k0.a.f86048a);
        if (interfaceC6983k0 != null) {
            return interfaceC6983k0;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final Object b(l lVar, i iVar) {
        return a(iVar.getContext()).o(new C6985l0(lVar), iVar);
    }
}
