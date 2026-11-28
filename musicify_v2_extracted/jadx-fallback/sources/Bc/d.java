package Bc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1236a;

    public /* synthetic */ d(int r1) {
            r0 = this;
            r0.f1236a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r3 = r3.f1236a
            switch(r3) {
                case 0: goto L61;
                case 1: goto L5a;
                case 2: goto L53;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.l.c(r4, r3)
            if (r0 == 0) goto L15
            long r3 = O1.p.f14409c
            O1.p r0 = new O1.p
            r0.<init>(r3)
            goto L52
        L15:
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"
            kotlin.jvm.internal.l.e(r4, r0)
            java.util.List r4 = (java.util.List) r4
            r0 = 0
            java.lang.Object r0 = r4.get(r0)
            r1 = 0
            if (r0 == 0) goto L27
            java.lang.Float r0 = (java.lang.Float) r0
            goto L28
        L27:
            r0 = r1
        L28:
            kotlin.jvm.internal.l.d(r0)
            float r0 = r0.floatValue()
            r2 = 1
            java.lang.Object r4 = r4.get(r2)
            z1.I r2 = p507z1.H.f86269y
            kotlin.jvm.internal.l.c(r4, r3)
            if (r4 == 0) goto L44
            oi.l<java.lang.Object, java.lang.Object> r3 = r2.f86275b
            java.lang.Object r3 = r3.invoke(r4)
            r1 = r3
            O1.r r1 = (O1.r) r1
        L44:
            kotlin.jvm.internal.l.d(r1)
            long r3 = r1.f14412a
            long r3 = O1.q.p(r3, r0)
            O1.p r0 = new O1.p
            r0.<init>(r3)
        L52:
            return r0
        L53:
            gk.g r4 = (gk.g) r4
            kotlin.Unit r3 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt.a(r4)
            return r3
        L5a:
            com.apple.mediaservices.amskit.bindings.Session r4 = (com.apple.mediaservices.amskit.bindings.Session) r4
            com.apple.mediaservices.amskit.bindings.MescalProviderImpl r3 = com.apple.mediaservices.amskit.AMSKit.o(r4)
            return r3
        L61:
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r4 = (com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl) r4
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r3 = com.apple.mediaservices.amskit.datastorage.AMSAnyVector.Companion.a(r4)
            return r3
    }
}
