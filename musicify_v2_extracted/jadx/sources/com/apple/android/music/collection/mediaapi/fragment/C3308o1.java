package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3308o1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39240c;

    public /* synthetic */ C3308o1(Object obj, int i10, Object obj2) {
        this.f39238a = i10;
        this.f39239b = obj;
        this.f39240c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v7 java.lang.Object, still in use, count: 2, list:
          (r1v7 java.lang.Object) from 0x0034: PHI (r1 I:??) = (r1v3 java.lang.Object), (r1v7 java.lang.Object) binds: [B:10:0x0033, B:22:0x0034] A[DONT_GENERATE, DONT_INLINE]
          (r1v7 java.lang.Object) from 0x0024: CHECK_CAST (U.l) (r1v7 java.lang.Object)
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
    @Override // p308oi.a
    public final java.lang.Object invoke() {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f39240c
            java.lang.Object r1 = r10.f39239b
            int r10 = r10.f39238a
            switch(r10) {
                case 0: goto L50;
                default: goto L9;
            }
        L9:
            U.L r1 = (U.L) r1
            U.w r10 = r1.j()
            java.util.List r10 = r10.h()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L19:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L33
            java.lang.Object r1 = r10.next()
            r2 = r1
            U.l r2 = (U.InterfaceC2412l) r2
            java.lang.Object r2 = r2.getKey()
            java.lang.String r3 = "header"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L19
            goto L34
        L33:
            r1 = 0
        L34:
            U.l r1 = (U.InterfaceC2412l) r1
            if (r1 == 0) goto L45
            int r10 = r1.a()
            float r10 = (float) r10
            float r10 = -r10
            r0 = 0
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L4b
            r10 = r0
            goto L4b
        L45:
            t7.e r0 = (p397t7.e) r0
            float r10 = r0.a()
        L4b:
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            return r10
        L50:
            java.util.HashMap<java.lang.String, java.lang.String> r10 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.ui.modal.O0 r0 = (com.apple.android.music.ui.modal.O0) r0
            r2 = r1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r2
            r2.showModalBottomSheet(r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTION_SHEET
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            java.lang.String r6 = r2.getMetricPageId()
            r7 = 0
            r8 = 0
            r5 = 0
            r9 = 492(0x1ec, float:6.9E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.fragment.C3308o1.invoke():java.lang.Object");
    }
}
