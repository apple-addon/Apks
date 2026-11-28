package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I.R0<O1.f> f68990a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I.R0<O1.f> f68991b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I.R0<O1.f> f68992c = null;

    static {
            I.R0 r0 = new I.R0
            I.w r1 = I.D.f6594a
            r2 = 120(0x78, float:1.68E-43)
            r3 = 2
            r0.<init>(r2, r1, r3)
            p331q0.O.f68990a = r0
            I.R0 r0 = new I.R0
            I.w r1 = new I.w
            r4 = 1053609165(0x3ecccccd, float:0.4)
            r5 = 0
            r6 = 1058642330(0x3f19999a, float:0.6)
            r7 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r4, r5, r6, r7)
            r8 = 150(0x96, float:2.1E-43)
            r0.<init>(r8, r1, r3)
            p331q0.O.f68991b = r0
            I.R0 r0 = new I.R0
            I.w r1 = new I.w
            r1.<init>(r4, r5, r6, r7)
            r0.<init>(r2, r1, r3)
            p331q0.O.f68992c = r0
            return
    }

    public static final java.lang.Object a(I.C1231c r7, float r8, Q.j r9, Q.j r10, p150gi.c r11) {
            r0 = 0
            if (r10 == 0) goto L1c
            boolean r9 = r10 instanceof Q.m.b
            I.R0<O1.f> r1 = p331q0.O.f68990a
            if (r9 == 0) goto Lb
        L9:
            r0 = r1
            goto L1a
        Lb:
            boolean r9 = r10 instanceof Q.b
            if (r9 == 0) goto L10
            goto L9
        L10:
            boolean r9 = r10 instanceof Q.g
            if (r9 == 0) goto L15
            goto L9
        L15:
            boolean r9 = r10 instanceof Q.d
            if (r9 == 0) goto L1a
            goto L9
        L1a:
            r3 = r0
            goto L36
        L1c:
            if (r9 == 0) goto L1a
            boolean r10 = r9 instanceof Q.m.b
            I.R0<O1.f> r1 = p331q0.O.f68991b
            if (r10 == 0) goto L25
        L24:
            goto L9
        L25:
            boolean r10 = r9 instanceof Q.b
            if (r10 == 0) goto L2a
            goto L24
        L2a:
            boolean r10 = r9 instanceof Q.g
            if (r10 == 0) goto L31
            I.R0<O1.f> r0 = p331q0.O.f68992c
            goto L1a
        L31:
            boolean r9 = r9 instanceof Q.d
            if (r9 == 0) goto L1a
            goto L24
        L36:
            if (r3 == 0) goto L4e
            O1.f r2 = new O1.f
            r2.<init>(r8)
            r6 = 12
            r4 = 0
            r1 = r7
            r5 = r11
            java.lang.Object r7 = I.C1231c.c(r1, r2, r3, r4, r5, r6)
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            if (r7 != r8) goto L4b
            return r7
        L4b:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L4e:
            r1 = r7
            r5 = r11
            O1.f r7 = new O1.f
            r7.<init>(r8)
            java.lang.Object r7 = r1.e(r7, r5)
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            if (r7 != r8) goto L5e
            return r7
        L5e:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
