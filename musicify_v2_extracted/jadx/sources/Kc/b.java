package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10760a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10761b;

    public /* synthetic */ b() {
    }

    /* JADX WARN: Failed to build post-dominance tree
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 13
    	at jadx.core.dex.visitors.blocks.DominatorTree.build(DominatorTree.java:68)
    	at jadx.core.dex.visitors.blocks.PostDominatorTree.compute(PostDominatorTree.java:32)
    	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:93)
    	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
     */
    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getId()" because "imPostDom" is null
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:190)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:72)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            r4 = this;
            int r0 = r4.f10760a
            switch(r0) {
                case 0: goto L4a;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f10761b
            Re.R0 r4 = (Re.R0) r4
            Re.o4 r0 = r4.f17602x
            Re.R0.g(r0)
            r0.g()
            long r0 = r0.q0()
            r2 = 1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L3d
            Re.I1 r4 = r4.f17574M
            Re.R0.e(r4)
            r4.g()
            Re.W1 r0 = r4.f17433x
            if (r0 == 0) goto L2a
            r0.a()
        L2a:
            java.lang.Thread r0 = new java.lang.Thread
            Re.R0.e(r4)
            Re.p4 r1 = new Re.p4
            r1.<init>()
            r1.f18060b = r4
            r0.<init>(r1)
            r0.start()
            goto L49
        L3d:
            Re.m0 r4 = r4.f17600j
            Re.R0.h(r4)
            java.lang.String r0 = "registerTrigger called but app not eligible"
            Re.o0 r4 = r4.f17994j
            r4.b(r0)
        L49:
            return
        L4a:
            java.lang.Object r4 = r4.f10761b
            Kc.c r4 = (Kc.c) r4
            r4.getClass()
        L51:
            java.lang.ref.ReferenceQueue<Kc.p<?>> r0 = r4.f10764c     // Catch: java.lang.InterruptedException -> L5d
            java.lang.ref.Reference r0 = r0.remove()     // Catch: java.lang.InterruptedException -> L5d
            Kc.c$a r0 = (Kc.c.a) r0     // Catch: java.lang.InterruptedException -> L5d
            r4.b(r0)     // Catch: java.lang.InterruptedException -> L5d
            goto L51
        L5d:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: Kc.b.run():void");
    }

    public b(c cVar) {
        this.f10761b = cVar;
    }
}
