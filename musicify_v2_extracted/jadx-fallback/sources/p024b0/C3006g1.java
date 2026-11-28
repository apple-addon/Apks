package p024b0;

/* JADX INFO: renamed from: b0.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3006g1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34518d;

    public /* synthetic */ C3006g1(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f34515a = r4
            r0.f34516b = r1
            r0.f34517c = r2
            r0.f34518d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r28) {
            r27 = this;
            r0 = r27
            java.lang.Object r1 = r0.f34518d
            java.lang.Object r2 = r0.f34517c
            java.lang.Object r3 = r0.f34516b
            int r0 = r0.f34515a
            switch(r0) {
                case 0: goto L39;
                default: goto Ld;
            }
        Ld:
            r0 = r28
            java.lang.Integer r0 = (java.lang.Integer) r0
            com.apple.android.music.search.d r4 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r3 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r3
            boolean r3 = r3.isTablet()
            if (r3 == 0) goto L2a
            int r0 = r0.intValue()
            android.content.Context r2 = (android.content.Context) r2
            int r2 = com.apple.android.music.utils.f1.d(r2)
            int r2 = r2 + r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
        L2a:
            int r0 = r0.intValue()
            float r0 = (float) r0
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1 = (com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager) r1
            r1.f37540i0 = r0
            r1.F0()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L39:
            r0 = r28
            z1.c$d r0 = (p507z1.C7015c.d) r0
            kotlin.jvm.internal.B r3 = (kotlin.jvm.internal.B) r3
            boolean r4 = r3.f62965a
            z1.c$d r2 = (p507z1.C7015c.d) r2
            if (r4 == 0) goto L82
            T r4 = r0.f86357a
            boolean r4 = r4 instanceof p507z1.L
            if (r4 == 0) goto L82
            int r4 = r2.f86358b
            int r5 = r0.f86358b
            if (r5 != r4) goto L82
            int r4 = r2.f86359c
            int r6 = r0.f86359c
            if (r6 != r4) goto L82
            z1.c$d r4 = new z1.c$d
            z1.L r1 = (p507z1.L) r1
            if (r1 != 0) goto L7e
            z1.L r7 = new z1.L
            r24 = 0
            r25 = 0
            r8 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r26 = 65535(0xffff, float:9.1834E-41)
            r7.<init>(r8, r10, r12, r13, r14, r15, r16, r17, r19, r20, r21, r22, r24, r25, r26)
            r1 = r7
        L7e:
            r4.<init>(r5, r6, r1)
            goto L83
        L82:
            r4 = r0
        L83:
            boolean r0 = r2.equals(r0)
            r3.f62965a = r0
            return r4
    }
}
