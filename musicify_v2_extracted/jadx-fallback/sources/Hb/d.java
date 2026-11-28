package Hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.q<com.apple.android.music.storeapi.modelprivate.Request, com.apple.android.music.storeapi.modelprivate.Response, java.util.List<? extends p476xb.d>, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hb.d f6196a = null;

    static {
            Hb.d r0 = new Hb.d
            java.lang.String r4 = "shouldRetry(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;Ljava/util/List;)Z"
            r5 = 1
            r1 = 3
            java.lang.Class<Hb.e> r2 = Hb.e.class
            java.lang.String r3 = "shouldRetry"
            r0.<init>(r1, r2, r3, r4, r5)
            Hb.d.f6196a = r0
            return
    }

    @Override // p308oi.q
    public final java.lang.Boolean invoke(com.apple.android.music.storeapi.modelprivate.Request r1, com.apple.android.music.storeapi.modelprivate.Response r2, java.util.List<? extends p476xb.d> r3) {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Request r1 = (com.apple.android.music.storeapi.modelprivate.Request) r1
            com.apple.android.music.storeapi.modelprivate.Response r2 = (com.apple.android.music.storeapi.modelprivate.Response) r2
            java.util.List r3 = (java.util.List) r3
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "p1"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "p2"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L25
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L25
            goto L3f
        L25:
            java.util.Iterator r0 = r3.iterator()
        L29:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r0.next()
            xb.d r1 = (p476xb.d) r1
            xb.d$c r1 = r1.type()
            xb.d$c r2 = xb.d.c.SetStoreFront
            if (r1 != r2) goto L29
            r0 = 1
            goto L40
        L3f:
            r0 = 0
        L40:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
