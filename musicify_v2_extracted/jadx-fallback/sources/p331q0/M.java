package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p331q0.C5765j<p331q0.N> f68984a;

    public M(p331q0.N r7, p308oi.l<? super p331q0.N, java.lang.Boolean> r8) {
            r6 = this;
            r6.<init>()
            I.R0<java.lang.Float> r4 = p331q0.L.f68978c
            q0.j r0 = new q0.j
            Sb.N2 r2 = new Sb.N2
            r1 = 7
            r2.<init>(r6, r1)
            Ck.h0 r3 = new Ck.h0
            r1 = 13
            r3.<init>(r6, r1)
            r1 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f68984a = r0
            return
    }

    public final O1.c a() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "The density on DrawerState ("
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = ") was not set. Did you use DrawerState with the Drawer composable?"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
    }
}
