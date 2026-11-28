package p150H;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1803f0 extends AbstractC19983n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5836a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5837b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1803f0(Object obj, int i10) {
        super(1);
        this.f5836a = i10;
        this.f5837b = obj;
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
    @Override // p803oi.InterfaceC21233l
    public final java.lang.Object invoke(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.f5836a
            switch(r0) {
                case 0: goto L40;
                default: goto L5;
            }
        L5:
            e.b r4 = (p609e.C18191b) r4
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.C19981l.m26525g(r4, r0)
            java.lang.Object r3 = r3.f5837b
            e.y r3 = (p609e.C18214y) r3
            bi.l<e.t> r0 = r3.f58560b
            int r1 = r0.mo1339d()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L1a:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.previous()
            r2 = r1
            e.t r2 = (p609e.AbstractC18209t) r2
            boolean r2 = r2.f58552a
            if (r2 == 0) goto L1a
            goto L2d
        L2c:
            r1 = 0
        L2d:
            e.t r1 = (p609e.AbstractC18209t) r1
            e.t r0 = r3.f58561c
            if (r0 == 0) goto L36
            r3.m24233c()
        L36:
            r3.f58561c = r1
            if (r1 == 0) goto L3d
            r1.mo24228d(r4)
        L3d:
            kotlin.Unit r3 = kotlin.Unit.f64582a
            return r3
        L40:
            V0.M r4 = (p438V0.InterfaceC6967M) r4
            java.lang.Object r3 = r3.f5837b
            I.C0$d r3 = (p170I.C2046C0.d) r3
            z0.C0 r3 = r3.f6649h
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r4.mo9354r(r3)
            kotlin.Unit r3 = kotlin.Unit.f64582a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p150H.C1803f0.invoke(java.lang.Object):java.lang.Object");
    }
}
