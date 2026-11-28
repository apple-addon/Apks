package H;

/* JADX INFO: renamed from: H.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1162f0 extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5791b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1162f0(Object obj, int i10) {
        super(1);
        this.f5790a = i10;
        this.f5791b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v5 e.t, still in use, count: 2, list:
          (r1v5 e.t) from 0x002d: PHI (r1 I:??) = (r1v2 e.t), (r1v5 e.t) binds: [B:10:0x002c, B:22:0x002d] A[DONT_GENERATE, DONT_INLINE]
          (r1v5 e.t) from 0x0027: IGET (r1v5 e.t) A[WRAPPED] (LINE:40) e.t.a boolean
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
    public final java.lang.Object invoke(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.f5790a
            switch(r0) {
                case 0: goto L40;
                default: goto L5;
            }
        L5:
            e.b r4 = (p089e.C4946b) r4
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r3 = r3.f5791b
            e.y r3 = (p089e.y) r3
            bi.l<e.t> r0 = r3.f57047b
            int r1 = r0.d()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L1a:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.previous()
            r2 = r1
            e.t r2 = (p089e.t) r2
            boolean r2 = r2.f57039a
            if (r2 == 0) goto L1a
            goto L2d
        L2c:
            r1 = 0
        L2d:
            e.t r1 = (p089e.t) r1
            e.t r0 = r3.f57048c
            if (r0 == 0) goto L36
            r3.c()
        L36:
            r3.f57048c = r1
            if (r1 == 0) goto L3d
            r1.d(r4)
        L3d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L40:
            V0.M r4 = (V0.M) r4
            java.lang.Object r3 = r3.f5791b
            I.C0$d r3 = (I.C0.d) r3
            z0.C0 r3 = r3.f6585h
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r4.r(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: H.C1162f0.invoke(java.lang.Object):java.lang.Object");
    }
}
