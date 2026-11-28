package p383sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.T f75595a = null;

    static {
            Q7.f r0 = new Q7.f
            r1 = 6
            r0.<init>(r1)
            z0.T r1 = new z0.T
            r1.<init>(r0)
            p383sc.A.f75595a = r1
            return
    }

    public static final void a(p383sc.q r3, H0.h r4, p506z0.InterfaceC6988n r5, int r6) {
            java.lang.String r0 = "colors"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 2075500264(0x7bb59ee8, float:1.8860575E36)
            z0.q r5 = r5.i(r0)
            boolean r0 = r5.O(r3)
            if (r0 == 0) goto L14
            r0 = 4
            goto L15
        L14:
            r0 = 2
        L15:
            r0 = r0 | r6
            r0 = r0 & 19
            r1 = 18
            if (r0 != r1) goto L27
            boolean r0 = r5.j()
            if (r0 != 0) goto L23
            goto L27
        L23:
            r5.I()
            goto L3e
        L27:
            z0.T r0 = p383sc.A.f75595a
            z0.P0 r0 = r0.b(r3)
            z0.T r1 = p446w0.S5.f78580a
            z1.X r2 = p507z1.X.f86330d
            z0.P0 r1 = r1.b(r2)
            z0.P0[] r0 = new p506z0.P0[]{r0, r1}
            r1 = 56
            p506z0.F.b(r0, r4, r5, r1)
        L3e:
            z0.S0 r5 = r5.a0()
            if (r5 == 0) goto L4b
            sc.z r0 = new sc.z
            r0.<init>(r3, r4, r6)
            r5.f85921d = r0
        L4b:
            return
    }
}
