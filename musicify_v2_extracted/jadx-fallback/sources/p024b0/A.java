package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34140a;

    public /* synthetic */ A(int r1) {
            r0 = this;
            r0.f34140a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r2 = r2.f34140a
            switch(r2) {
                case 0: goto L61;
                case 1: goto L59;
                case 2: goto L4f;
                case 3: goto L48;
                case 4: goto L41;
                case 5: goto L3a;
                default: goto L5;
            }
        L5:
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"
            kotlin.jvm.internal.l.e(r3, r2)
            java.util.List r3 = (java.util.List) r3
            r2 = 0
            java.lang.Object r2 = r3.get(r2)
            r0 = 0
            if (r2 == 0) goto L17
            java.lang.Integer r2 = (java.lang.Integer) r2
            goto L18
        L17:
            r2 = r0
        L18:
            kotlin.jvm.internal.l.d(r2)
            int r2 = r2.intValue()
            r1 = 1
            java.lang.Object r3 = r3.get(r1)
            if (r3 == 0) goto L29
            r0 = r3
            java.lang.Integer r0 = (java.lang.Integer) r0
        L29:
            kotlin.jvm.internal.l.d(r0)
            int r3 = r0.intValue()
            long r2 = Nj.C1727u0.d(r2, r3)
            z1.W r0 = new z1.W
            r0.<init>(r2)
            return r0
        L3a:
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.CharSequence r2 = com.apple.android.music.storeapi.modelprivate.BagKey.a(r3)
            return r2
        L41:
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r3 = (com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type) r3
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r2 = com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.a(r3)
            return r2
        L48:
            com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper r3 = (com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper) r3
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = com.apple.mediaservices.amskit.network.HTTPResponse.i(r3)
            return r2
        L4f:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            if (r3 == 0) goto L56
            r3.toString()
        L56:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L59:
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.intValue()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L61:
            z1.Q r3 = (p507z1.Q) r3
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
