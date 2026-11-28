package S;

/* JADX INFO: renamed from: S.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2099x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S.C2103z f18888a = null;

    static {
            S.z r0 = new S.z
            S.e$l r1 = S.C2057e.f18733c
            O0.e$a r2 = O0.c.a.f14350m
            r0.<init>(r1, r2)
            S.C2099x.f18888a = r0
            return
    }

    public static final S.C2103z a(S.C2057e.m r5, O0.e.a r6, p506z0.InterfaceC6988n r7, int r8) {
            S.e$l r0 = S.C2057e.f18733c
            boolean r0 = kotlin.jvm.internal.l.c(r5, r0)
            if (r0 == 0) goto L1c
            O0.e$a r0 = O0.c.a.f14350m
            boolean r0 = kotlin.jvm.internal.l.c(r6, r0)
            if (r0 == 0) goto L1c
            r5 = -1446604504(0xffffffffa9c69128, float:-8.818147E-14)
            r7.P(r5)
            r7.J()
            S.z r5 = S.C2099x.f18888a
            return r5
        L1c:
            r0 = -1446550657(0xffffffffa9c7637f, float:-8.854635E-14)
            r7.P(r0)
            r0 = r8 & 14
            r0 = r0 ^ 6
            r1 = 0
            r2 = 1
            r3 = 4
            if (r0 <= r3) goto L31
            boolean r0 = r7.O(r5)
            if (r0 != 0) goto L35
        L31:
            r0 = r8 & 6
            if (r0 != r3) goto L37
        L35:
            r0 = r2
            goto L38
        L37:
            r0 = r1
        L38:
            r3 = r8 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 32
            if (r3 <= r4) goto L46
            boolean r3 = r7.O(r6)
            if (r3 != 0) goto L4a
        L46:
            r8 = r8 & 48
            if (r8 != r4) goto L4b
        L4a:
            r1 = r2
        L4b:
            r8 = r0 | r1
            java.lang.Object r0 = r7.A()
            if (r8 != 0) goto L57
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r8) goto L5f
        L57:
            S.z r0 = new S.z
            r0.<init>(r5, r6)
            r7.t(r0)
        L5f:
            S.z r0 = (S.C2103z) r0
            r7.J()
            return r0
    }
}
