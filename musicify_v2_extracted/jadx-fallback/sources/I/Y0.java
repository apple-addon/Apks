package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6692a;

    public /* synthetic */ Y0(int r1) {
            r0 = this;
            r0.f6692a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r3 = r3.f6692a
            switch(r3) {
                case 0: goto L94;
                case 1: goto L7d;
                case 2: goto L6c;
                case 3: goto L64;
                case 4: goto L5c;
                case 5: goto L55;
                case 6: goto L4e;
                case 7: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r4, r3)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            K1.n$a r4 = new K1.n$a
            r4.<init>(r3)
            return r4
        L16:
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r4, r3)
            java.util.List r4 = (java.util.List) r4
            r3 = 1
            java.lang.Object r3 = r4.get(r3)
            L0.u r0 = p507z1.H.f86248b
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            r2 = 0
            if (r1 == 0) goto L2f
        L2d:
            r3 = r2
            goto L3b
        L2f:
            if (r3 == 0) goto L2d
            java.lang.Object r0 = r0.f11357b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r3 = r0.invoke(r3)
            java.util.List r3 = (java.util.List) r3
        L3b:
            r0 = 0
            java.lang.Object r4 = r4.get(r0)
            if (r4 == 0) goto L45
            r2 = r4
            java.lang.String r2 = (java.lang.String) r2
        L45:
            kotlin.jvm.internal.l.d(r2)
            z1.c r4 = new z1.c
            r4.<init>(r3, r2)
            return r4
        L4e:
            gk.z r4 = (gk.z) r4
            kotlin.Unit r3 = com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt.j(r4)
            return r3
        L55:
            com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper r4 = (com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper) r4
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = com.apple.mediaservices.amskit.marketing.MarketingItem.a(r4)
            return r3
        L5c:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.booleanValue()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L64:
            p1.I0 r4 = (p312p1.I0) r4
            r4.getClass()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L6c:
            s3.a r4 = (p374s3.a) r4
            java.lang.String r3 = "$this$initializer"
            kotlin.jvm.internal.l.g(r4, r3)
            R4.c$a r3 = new R4.c$a
            androidx.lifecycle.SavedStateHandle r4 = androidx.lifecycle.U.a(r4)
            r3.<init>(r4)
            return r3
        L7d:
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r3 = "it"
            kotlin.jvm.internal.l.g(r4, r3)
            boolean r3 = r4 instanceof android.content.ContextWrapper
            r0 = 0
            if (r3 == 0) goto L8c
            android.content.ContextWrapper r4 = (android.content.ContextWrapper) r4
            goto L8d
        L8c:
            r4 = r0
        L8d:
            if (r4 == 0) goto L93
            android.content.Context r0 = r4.getBaseContext()
        L93:
            return r0
        L94:
            I.o r4 = (I.C1255o) r4
            float r3 = r4.f6810a
            O1.f r4 = new O1.f
            r4.<init>(r3)
            return r4
    }
}
