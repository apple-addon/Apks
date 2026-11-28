package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B0 implements Dh.e, C3.C1004w.a, Dh.g, rf.A.b, com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter, com.airbnb.epoxy.g0, v5.p.e {
    public static java.lang.Object c(com.apple.android.music.storeapi.model.BagConfig r1, java.lang.String r2, java.lang.Boolean r3) {
            com.apple.android.music.storeapi.model.BagConfig$BagValueReader r0 = new com.apple.android.music.storeapi.model.BagConfig$BagValueReader
            r0.<init>(r1, r2, r3)
            java.lang.Object r1 = r0.value()
            return r1
    }

    public static p506z0.C6967e1 f(p108ei.e r1, p506z0.C6994q r2) {
            z0.e1 r0 = new z0.e1
            r0.<init>(r1)
            r2.t(r0)
            return r0
    }

    public static void g(int r0, H0.h r1, p506z0.C6994q r2, boolean r3) {
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r2, r0)
            r2.Y(r3)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r0.recordException(r1)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r4) {
            r3 = this;
            com.apple.android.music.common.N$b r4 = (com.apple.android.music.common.N.b) r4
            com.apple.android.music.common.O r3 = r4.f40566a
            boolean r0 = r4.f40569d
            com.apple.android.music.model.CollectionItemView r1 = r3.f40600d
            com.apple.android.music.model.ArtworkVariantType r2 = r3.f40599c
            if (r0 == 0) goto L11
            java.lang.String r0 = r4.f40568c
            r1.setImageUrl(r0, r2)
        L11:
            boolean r0 = r4.f40571f
            if (r0 == 0) goto L1a
            java.lang.String r4 = r4.f40570e
            r1.setImageUrlCacheKey(r4, r2)
        L1a:
            return r3
    }

    @Override // rf.A.b
    public p468x2.V b(android.view.View r5, p468x2.V r6, rf.A.c r7) {
            r4 = this;
            android.content.res.Resources r4 = r5.getResources()
            r0 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r4 = r4.getBoolean(r0)
            int r0 = r6.b()
            int r1 = r6.c()
            int r2 = r7.f74951a
            if (r4 == 0) goto L19
            r3 = r1
            goto L1a
        L19:
            r3 = r0
        L1a:
            int r2 = r2 + r3
            r7.f74951a = r2
            int r3 = r7.f74953c
            if (r4 == 0) goto L22
            goto L23
        L22:
            r0 = r1
        L23:
            int r3 = r3 + r0
            r7.f74953c = r3
            int r4 = r7.f74954d
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r7 = r7.f74952b
            r5.setPaddingRelative(r2, r7, r3, r4)
            return r6
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.K r1 = (com.apple.android.music.K) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.f0(r1, r2)
            return
    }

    @Override // v5.p.e
    public void e(v5.p.d r1, p433v5.p r2) {
            r0 = this;
            r1.c(r2)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }

    @Override // com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter
    public boolean isFormatAllowed(com.google.android.exoplayer2.Format r1, int r2, boolean r3) {
            r0 = this;
            boolean r0 = com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter.a(r1, r2, r3)
            return r0
    }
}
