package Z2;

/* JADX INFO: renamed from: Z2.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2759i0 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final p129fi.a a(H0.h hVar, p150gi.c cVar) {
        C2755g0 c2755g0;
        if (cVar instanceof C2755g0) {
            c2755g0 = (C2755g0) cVar;
            int i10 = c2755g0.f27757b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2755g0.f27757b = i10 - Integer.MIN_VALUE;
            } else {
                c2755g0 = new C2755g0(cVar);
            }
        } else {
            c2755g0 = new C2755g0(cVar);
        }
        Object obj = c2755g0.f27756a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2755g0.f27757b;
        if (i11 == 0) {
            p020ai.r.b(obj);
            G g10 = (G) c2755g0.getContext().get(G.a.f27645a);
            if (g10 == null) {
                throw new IllegalStateException("provideContent requires a ContentReceiver and should only be called from GlanceAppWidget.provideGlance");
            }
            c2755g0.f27757b = 1;
            if (g10.k(hVar, c2755g0) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        throw new p020ai.h();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:20:0x0061->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        if (r7 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(Z2.AbstractC2753f0 r5, android.content.Context r6, p150gi.c r7) {
        /*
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
        */
        throw new UnsupportedOperationException("Method not decompiled: Z2.C2759i0.b(Z2.f0, android.content.Context, gi.c):java.lang.Object");
    }
}
