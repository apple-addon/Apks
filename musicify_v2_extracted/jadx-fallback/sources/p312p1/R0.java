package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.E1 f67833a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<p312p1.C5663i0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p1.R0.a f67834a = null;

        static {
                p1.R0$a r0 = new p1.R0$a
                r1 = 0
                r0.<init>(r1)
                p1.R0.a.f67834a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ p312p1.C5663i0 invoke() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    static {
            z0.E1 r0 = new z0.E1
            p1.R0$a r1 = p1.R0.a.f67834a
            r0.<init>(r1)
            p312p1.R0.f67833a = r0
            return
    }

    public static final p129fi.a a(p312p1.Q0 r4, p308oi.p r5, p150gi.c r6) {
            boolean r0 = r6 instanceof p312p1.S0
            if (r0 == 0) goto L13
            r0 = r6
            p1.S0 r0 = (p312p1.S0) r0
            int r1 = r0.f67836b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67836b = r1
            goto L18
        L13:
            p1.S0 r0 = new p1.S0
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f67835a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67836b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            p020ai.r.b(r6)
            goto L55
        L2f:
            p020ai.r.b(r6)
            O0.i$c r6 = r4.g()
            boolean r6 = r6.f14366H
            if (r6 == 0) goto L5b
            o1.q0 r6 = p291o1.C5571k.h(r4)
            o1.E r4 = p291o1.C5571k.g(r4)
            z0.G r4 = r4.f66487e0
            z0.E1 r2 = p312p1.R0.f67833a
            java.lang.Object r4 = r4.a(r2)
            p1.i0 r4 = (p312p1.C5663i0) r4
            r0.f67836b = r3
            fi.a r4 = b(r6, r4, r5, r0)
            if (r4 != r1) goto L55
            return r1
        L55:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
        L5b:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "establishTextInputSession called from an unattached node"
            r4.<init>(r5)
            throw r4
    }

    public static final p129fi.a b(p291o1.q0 r5, p312p1.C5663i0 r6, p308oi.p r7, p150gi.c r8) {
            boolean r0 = r8 instanceof p312p1.T0
            if (r0 == 0) goto L13
            r0 = r8
            p1.T0 r0 = (p312p1.T0) r0
            int r1 = r0.f67851b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67851b = r1
            goto L18
        L13:
            p1.T0 r0 = new p1.T0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f67850a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67851b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 == r3) goto L2e
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2e:
            p020ai.r.b(r8)
            goto L53
        L32:
            p020ai.r.b(r8)
            goto L44
        L36:
            p020ai.r.b(r8)
            if (r6 != 0) goto L4a
            r0.f67851b = r4
            fi.a r5 = r5.b(r7, r0)
            if (r5 != r1) goto L44
            goto L52
        L44:
            ai.h r5 = new ai.h
            r5.<init>()
            throw r5
        L4a:
            r0.f67851b = r3
            fi.a r5 = r6.a(r5, r7, r0)
            if (r5 != r1) goto L53
        L52:
            return r1
        L53:
            ai.h r5 = new ai.h
            r5.<init>()
            throw r5
    }
}
