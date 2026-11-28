package Z2;

/* JADX INFO: renamed from: Z2.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2759i0 {
    public static final p129fi.a a(H0.h r4, p150gi.c r5) {
            boolean r0 = r5 instanceof Z2.C2755g0
            if (r0 == 0) goto L13
            r0 = r5
            Z2.g0 r0 = (Z2.C2755g0) r0
            int r1 = r0.f27757b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27757b = r1
            goto L18
        L13:
            Z2.g0 r0 = new Z2.g0
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f27756a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f27757b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            p020ai.r.b(r5)
            goto L49
        L2f:
            p020ai.r.b(r5)
            ei.e r5 = r0.getContext()
            Z2.G$a r2 = Z2.G.a.f27645a
            ei.e$a r5 = r5.get(r2)
            Z2.G r5 = (Z2.G) r5
            if (r5 == 0) goto L4f
            r0.f27757b = r3
            fi.a r4 = r5.k(r4, r0)
            if (r4 != r1) goto L49
            return r1
        L49:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
        L4f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "provideContent requires a ContentReceiver and should only be called from GlanceAppWidget.provideGlance"
            r4.<init>(r5)
            throw r4
    }

    public static final java.lang.Object b(Z2.AbstractC2753f0 r5, android.content.Context r6, p150gi.c r7) {
            boolean r0 = r7 instanceof Z2.C2757h0
            if (r0 == 0) goto L13
            r0 = r7
            Z2.h0 r0 = (Z2.C2757h0) r0
            int r1 = r0.f27766e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27766e = r1
            goto L18
        L13:
            Z2.h0 r0 = new Z2.h0
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f27765d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f27766e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.util.Iterator r5 = r0.f27764c
            android.content.Context r6 = r0.f27763b
            Z2.f0 r2 = r0.f27762a
            p020ai.r.b(r7)
            goto L61
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            android.content.Context r6 = r0.f27763b
            Z2.f0 r5 = r0.f27762a
            p020ai.r.b(r7)
            goto L59
        L40:
            p020ai.r.b(r7)
            Z2.j0 r7 = new Z2.j0
            r7.<init>(r6)
            java.lang.Class r2 = r5.getClass()
            r0.f27762a = r5
            r0.f27763b = r6
            r0.f27766e = r4
            java.io.Serializable r7 = r7.d(r2, r0)
            if (r7 != r1) goto L59
            goto L7b
        L59:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
            r2 = r5
            r5 = r7
        L61:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L7c
            java.lang.Object r7 = r5.next()
            X2.r r7 = (X2.r) r7
            r0.f27762a = r2
            r0.f27763b = r6
            r0.f27764c = r5
            r0.f27766e = r3
            java.lang.Object r7 = r2.f(r6, r7, r0)
            if (r7 != r1) goto L61
        L7b:
            return r1
        L7c:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
