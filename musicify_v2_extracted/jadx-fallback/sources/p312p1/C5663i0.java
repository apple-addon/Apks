package p312p1;

/* JADX INFO: renamed from: p1.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5663i0 {
    public final p129fi.a a(p291o1.q0 r5, p308oi.p r6, p150gi.c r7) {
            r4 = this;
            boolean r0 = r7 instanceof p312p1.C5653d0
            if (r0 == 0) goto L13
            r0 = r7
            p1.d0 r0 = (p312p1.C5653d0) r0
            int r1 = r0.f67900c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67900c = r1
            goto L18
        L13:
            p1.d0 r0 = new p1.d0
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f67898a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67900c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            p020ai.r.b(r7)
            goto L41
        L2f:
            p020ai.r.b(r7)
            p1.h0 r7 = new p1.h0
            r2 = 0
            r7.<init>(r6, r4, r2)
            r0.f67900c = r3
            fi.a r4 = p312p1.R0.b(r5, r2, r7, r0)
            if (r4 != r1) goto L41
            return r1
        L41:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
    }
}
