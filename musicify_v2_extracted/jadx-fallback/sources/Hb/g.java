package Hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g extends kotlin.jvm.internal.C5267k implements p308oi.q<com.apple.android.music.storeapi.modelprivate.Request, com.apple.android.music.storeapi.modelprivate.Response, java.util.List<? extends p476xb.d>, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hb.g f6199a = null;

    static {
            Hb.g r0 = new Hb.g
            java.lang.String r4 = "shouldRetry(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;Ljava/util/List;)Z"
            r5 = 1
            r1 = 3
            java.lang.Class<Hb.h> r2 = Hb.h.class
            java.lang.String r3 = "shouldRetry"
            r0.<init>(r1, r2, r3, r4, r5)
            Hb.g.f6199a = r0
            return
    }

    @Override // p308oi.q
    public final java.lang.Boolean invoke(com.apple.android.music.storeapi.modelprivate.Request r5, com.apple.android.music.storeapi.modelprivate.Response r6, java.util.List<? extends p476xb.d> r7) {
            r4 = this;
            com.apple.android.music.storeapi.modelprivate.Request r5 = (com.apple.android.music.storeapi.modelprivate.Request) r5
            com.apple.android.music.storeapi.modelprivate.Response r6 = (com.apple.android.music.storeapi.modelprivate.Response) r6
            java.util.List r7 = (java.util.List) r7
            java.lang.String r4 = "p0"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "p1"
            kotlin.jvm.internal.l.g(r6, r4)
            java.lang.String r4 = "p2"
            kotlin.jvm.internal.l.g(r7, r4)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r4 = r7 instanceof java.util.Collection
            r6 = 1
            r0 = 0
            if (r4 == 0) goto L28
            r4 = r7
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L28
        L26:
            r4 = r0
            goto L41
        L28:
            java.util.Iterator r4 = r7.iterator()
        L2c:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L26
            java.lang.Object r7 = r4.next()
            xb.d r7 = (p476xb.d) r7
            xb.d$c r7 = r7.type()
            xb.d$c r1 = xb.d.c.SetStoreFront
            if (r7 != r1) goto L2c
            r4 = r6
        L41:
            com.apple.android.music.storeapi.modelprivate.Request$Method r7 = r5.getMethod()
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Head
            if (r7 != r1) goto L4b
            r7 = r6
            goto L4c
        L4b:
            r7 = r0
        L4c:
            lb.b r1 = D1.v.e()
            java.lang.String r1 = r1.k()
            if (r1 == 0) goto L6c
            int r2 = r1.length()
            if (r2 <= 0) goto L5e
            r2 = r1
            goto L5f
        L5e:
            r2 = 0
        L5f:
            if (r2 == 0) goto L6c
            java.util.Map r2 = r5.getParams()
            java.lang.String r3 = "storefront"
            r2.put(r3, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L6c:
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r5.setMethod(r1)
            if (r7 == 0) goto L77
            if (r4 != 0) goto L77
            r5 = r6
            goto L78
        L77:
            r5 = r0
        L78:
            if (r4 != 0) goto L7e
            if (r5 == 0) goto L7d
            goto L7e
        L7d:
            r6 = r0
        L7e:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r6)
            return r4
    }
}
