package p506z0;

/* JADX INFO: renamed from: z0.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6987m0 {
    public static final p506z0.InterfaceC6983k0 a(p108ei.e r1) {
            z0.k0$a r0 = p506z0.InterfaceC6983k0.a.f86048a
            ei.e$a r1 = r1.get(r0)
            z0.k0 r1 = (p506z0.InterfaceC6983k0) r1
            if (r1 == 0) goto Lb
            return r1
        Lb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext."
            r1.<init>(r0)
            throw r1
    }

    public static final java.lang.Object b(p308oi.l r2, p150gi.i r3) {
            ei.e r0 = r3.getContext()
            z0.k0 r0 = a(r0)
            z0.l0 r1 = new z0.l0
            r1.<init>(r2)
            java.lang.Object r2 = r0.o(r1, r3)
            return r2
    }
}
