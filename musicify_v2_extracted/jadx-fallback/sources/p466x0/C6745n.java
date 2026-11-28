package p466x0;

/* JADX INFO: renamed from: x0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6745n {
    public static final java.lang.Object a(p308oi.a r4, p308oi.p r5, p150gi.c r6) {
            boolean r0 = r6 instanceof p466x0.C6743l
            if (r0 == 0) goto L13
            r0 = r6
            x0.l r0 = (p466x0.C6743l) r0
            int r1 = r0.f82630b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f82630b = r1
            goto L18
        L13:
            x0.l r0 = new x0.l
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f82629a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f82630b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)     // Catch: p466x0.C6736h -> L41
            goto L41
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            x0.m r6 = new x0.m     // Catch: p466x0.C6736h -> L41
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: p466x0.C6736h -> L41
            r0.f82630b = r3     // Catch: p466x0.C6736h -> L41
            java.lang.Object r4 = Nj.H.e(r6, r0)     // Catch: p466x0.C6736h -> L41
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static final <T> O0.i b(O0.i r1, p466x0.C6752v<T> r2, O.D0 r3, p308oi.p<? super O1.l, ? super O1.a, ? extends kotlin.Pair<? extends p466x0.V<T>, ? extends T>> r4) {
            x0.W r0 = new x0.W
            r0.<init>(r2, r4, r3)
            O0.i r1 = r1.d1(r0)
            return r1
    }
}
