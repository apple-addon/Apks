package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51892c;

    public /* synthetic */ b(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f51890a = r2
            r0.f51891b = r1
            r0.f51892c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            int r0 = r5.f51890a
            switch(r0) {
                case 0: goto L48;
                case 1: goto L18;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f51891b
            z0.L r0 = (p506z0.L) r0
            r0.v(r6)
            java.lang.Object r5 = r5.f51892c
            F.L r5 = (F.L) r5
            if (r5 == 0) goto L15
            r5.d(r6)
        L15:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L18:
            U.E r6 = (U.E) r6
            java.lang.String r0 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Object r0 = r5.f51891b
            Sb.B3 r0 = (Sb.B3) r0
            java.util.List<T> r1 = r0.f19361a
            int r1 = r1.size()
            Di.r r2 = new Di.r
            r3 = 2
            r2.<init>(r0, r3)
            k8.t1 r3 = new k8.t1
            java.lang.Object r5 = r5.f51892c
            oi.l r5 = (p308oi.l) r5
            r3.<init>(r0, r5, r0)
            H0.h r5 = new H0.h
            r0 = 2039820996(0x799532c4, float:9.683524E34)
            r4 = 1
            r5.<init>(r0, r3, r4)
            r0 = 0
            r6.b(r1, r0, r2, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L48:
            z0.S r6 = (p506z0.S) r6
            java.lang.Object r0 = r5.f51891b
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r0
            java.lang.Object r5 = r5.f51892c
            android.content.Context r5 = (android.content.Context) r5
            z0.Q r5 = com.apple.mediaservices.amsuikit.pageview.PageViewKt.b(r0, r5, r6)
            return r5
    }
}
