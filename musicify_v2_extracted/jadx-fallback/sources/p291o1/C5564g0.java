package p291o1;

/* JADX INFO: renamed from: o1.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5564g0 {
    public static final O0.i.c a(p291o1.InterfaceC5569j r2, int r3) {
            O0.i$c r2 = r2.g()
            O0.i$c r2 = r2.f14372f
            if (r2 != 0) goto L9
            goto L1f
        L9:
            int r0 = r2.f14370d
            r0 = r0 & r3
            if (r0 != 0) goto Lf
            goto L1f
        Lf:
            if (r2 == 0) goto L1f
            int r0 = r2.f14369c
            r1 = r0 & 2
            if (r1 == 0) goto L18
            goto L1f
        L18:
            r0 = r0 & r3
            if (r0 == 0) goto L1c
            return r2
        L1c:
            O0.i$c r2 = r2.f14372f
            goto Lf
        L1f:
            r2 = 0
            return r2
    }
}
