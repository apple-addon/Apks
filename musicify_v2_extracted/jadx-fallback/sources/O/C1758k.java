package O;

/* JADX INFO: renamed from: O.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1758k {
    static {
            return
    }

    public static final java.lang.Object a(O.C1768p r2, float r3, O.InterfaceC1739b r4, O.Y r5, java.lang.Object r6, I.InterfaceC1249l r7, p150gi.i r8) {
            float r5 = r5.c(r6)
            kotlin.jvm.internal.C r6 = new kotlin.jvm.internal.C
            r6.<init>()
            z0.z0 r0 = r2.f14169j
            float r0 = r0.a()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L17
            r2 = 0
            goto L1d
        L17:
            z0.z0 r2 = r2.f14169j
            float r2 = r2.a()
        L1d:
            r6.f62966a = r2
            boolean r2 = java.lang.Float.isNaN(r5)
            if (r2 != 0) goto L40
            float r2 = r6.f62966a
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 != 0) goto L2c
            goto L40
        L2c:
            r0 = r6
            L1.g r6 = new L1.g
            r1 = 1
            r6.<init>(r4, r1, r0)
            r4 = r3
            r3 = r5
            r5 = r7
            r7 = r8
            java.lang.Object r2 = I.C1269v0.a(r2, r3, r4, r5, r6, r7)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L40
            return r2
        L40:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static final java.lang.Object b(Ck.e0 r4, O.C1764n.a r5, p150gi.c r6) {
            boolean r0 = r6 instanceof O.C1752h
            if (r0 == 0) goto L13
            r0 = r6
            O.h r0 = (O.C1752h) r0
            int r1 = r0.f14007b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14007b = r1
            goto L18
        L13:
            O.h r0 = new O.h
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f14006a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f14007b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)     // Catch: O.C1736a -> L41
            goto L41
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            O.i r6 = new O.i     // Catch: O.C1736a -> L41
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: O.C1736a -> L41
            r0.f14007b = r3     // Catch: O.C1736a -> L41
            java.lang.Object r4 = Nj.H.e(r6, r0)     // Catch: O.C1736a -> L41
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static java.lang.Object c(O.C1768p r3, Sb.C4 r4, p150gi.i r5) {
            boolean r0 = r3.d()
            r1 = 0
            if (r0 == 0) goto L12
            I.R0 r0 = r3.f14163d
            if (r0 == 0) goto Lc
            goto L14
        Lc:
            java.lang.String r3 = "snapAnimationSpec"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L12:
            I.R0 r0 = O.C1742c.f13957a
        L14:
            O.e r2 = new O.e
            r2.<init>(r3, r0, r1)
            K.O0 r0 = K.O0.Default
            java.lang.Object r3 = r3.a(r4, r0, r2, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L24
            return r3
        L24:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public static final java.lang.Object d(O.C1768p r11, java.lang.Object r12, I.InterfaceC1249l r13, I.InterfaceC1274y r14, p150gi.c r15) {
            boolean r0 = r15 instanceof O.C1748f
            if (r0 == 0) goto L13
            r0 = r15
            O.f r0 = (O.C1748f) r0
            int r1 = r0.f13993c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13993c = r1
            goto L18
        L13:
            O.f r0 = new O.f
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f13992b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13993c
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            kotlin.jvm.internal.C r11 = r0.f13991a
            p020ai.r.b(r15)
            goto L53
        L2a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L32:
            p020ai.r.b(r15)
            kotlin.jvm.internal.C r8 = new kotlin.jvm.internal.C
            r8.<init>()
            r8.f62966a = r3
            O.g r5 = new O.g
            r10 = 0
            r6 = r11
            r7 = r13
            r9 = r14
            r5.<init>(r6, r7, r8, r9, r10)
            r0.f13991a = r8
            r0.f13993c = r4
            K.O0 r11 = K.O0.Default
            java.lang.Object r11 = r6.a(r12, r11, r5, r0)
            if (r11 != r1) goto L52
            return r1
        L52:
            r11 = r8
        L53:
            float r11 = r11.f62966a
            float r3 = r3 - r11
            java.lang.Float r11 = new java.lang.Float
            r11.<init>(r3)
            return r11
    }

    public static java.lang.Object e(O.C1768p r3, java.lang.Object r4, Sb.A4.a.C0200a r5) {
            boolean r0 = r3.d()
            r1 = 0
            if (r0 == 0) goto L12
            I.R0 r0 = r3.f14163d
            if (r0 == 0) goto Lc
            goto L14
        Lc:
            java.lang.String r3 = "snapAnimationSpec"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L12:
            I.R0 r0 = O.C1742c.f13957a
        L14:
            boolean r2 = r3.d()
            if (r2 == 0) goto L25
            I.y<java.lang.Float> r2 = r3.f14164e
            if (r2 == 0) goto L1f
            goto L27
        L1f:
            java.lang.String r3 = "decayAnimationSpec"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L25:
            I.z r2 = O.C1742c.f13958b
        L27:
            java.lang.Object r3 = d(r3, r4, r0, r2, r5)
            return r3
    }
}
