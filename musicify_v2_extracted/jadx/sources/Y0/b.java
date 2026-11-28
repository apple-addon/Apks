package Y0;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26536b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, int i10) {
        super(1);
        this.f26535a = i10;
        this.f26536b = obj;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v10 e.t, still in use, count: 2, list:
          (r0v10 e.t) from 0x0031: PHI (r0 I:??) = (r0v7 e.t), (r0v10 e.t) binds: [B:12:0x0030, B:35:0x0031] A[DONT_GENERATE, DONT_INLINE]
          (r0v10 e.t) from 0x002b: IGET (r0v10 e.t) A[WRAPPED] (LINE:44) e.t.a boolean
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = r6.f26535a
            switch(r0) {
                case 0: goto L3b;
                default: goto L5;
            }
        L5:
            e.b r7 = (p089e.C4946b) r7
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r6 = r6.f26536b
            e.y r6 = (p089e.y) r6
            e.t r0 = r6.f57048c
            if (r0 != 0) goto L33
            bi.l<e.t> r6 = r6.f57047b
            int r0 = r6.d()
            java.util.ListIterator r6 = r6.listIterator(r0)
        L1e:
            boolean r0 = r6.hasPrevious()
            if (r0 == 0) goto L30
            java.lang.Object r0 = r6.previous()
            r1 = r0
            e.t r1 = (p089e.t) r1
            boolean r1 = r1.f57039a
            if (r1 == 0) goto L1e
            goto L31
        L30:
            r0 = 0
        L31:
            e.t r0 = (p089e.t) r0
        L33:
            if (r0 == 0) goto L38
            r0.c(r7)
        L38:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L3b:
            X0.e r7 = (X0.e) r7
            java.lang.Object r6 = r6.f26536b
            Y0.e r6 = (Y0.e) r6
            V0.k r0 = r6.l
            boolean r1 = r6.f26554n
            if (r1 == 0) goto L6e
            boolean r1 = r6.w
            if (r1 == 0) goto L6e
            if (r0 == 0) goto L6e
            X0.a$b r1 = r7.E1()
            long r2 = r1.d()
            V0.x r4 = r1.a()
            r4.save()
            X0.b r4 = r1.f25374a     // Catch: java.lang.Throwable -> L69
            r5 = 1
            r4.f(r0, r5)     // Catch: java.lang.Throwable -> L69
            r6.d(r7)     // Catch: java.lang.Throwable -> L69
            H.C1151a.i(r1, r2)
            goto L71
        L69:
            r6 = move-exception
            H.C1151a.i(r1, r2)
            throw r6
        L6e:
            r6.d(r7)
        L71:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Y0.b.invoke(java.lang.Object):java.lang.Object");
    }
}
