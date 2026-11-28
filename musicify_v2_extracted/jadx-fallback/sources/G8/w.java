package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements Dh.e, J4.C1391e1.c, J4.C1373a3.g, Dh.g, com.airbnb.epoxy.g0, com.airbnb.epoxy.i0, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5127b;

    public /* synthetic */ w(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5126a = r2
            r0.f5127b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = r5.f5127b
            int r5 = r5.f5126a
            switch(r5) {
                case 0: goto L86;
                case 4: goto L7e;
                case 6: goto L2a;
                default: goto L7;
            }
        L7:
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.String r5 = "error"
            kotlin.jvm.internal.l.g(r6, r5)
            boolean r5 = r6 instanceof com.apple.android.music.model.ServerException
            if (r5 == 0) goto L1a
            r5 = r6
            com.apple.android.music.model.ServerException r5 = (com.apple.android.music.model.ServerException) r5
            int r5 = r5.getErrorCode()
            goto L1c
        L1a:
            r5 = 400(0x190, float:5.6E-43)
        L1c:
            r6.getMessage()
            com.apple.android.music.utils.y r0 = (com.apple.android.music.utils.C4184y) r0
            r0.getClass()
            r0.f51477p = r5
            r0.c()
            return
        L2a:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            java.lang.String r5 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
            java.lang.String r5 = "collectionItemView"
            kotlin.jvm.internal.l.g(r6, r5)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r0
            com.apple.android.music.model.BaseContentItem r5 = r0.f46818c
            if (r5 == 0) goto L7d
            long r1 = r5.getPersistentId()
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L51
            com.apple.android.music.model.BaseContentItem r5 = r0.f46818c
            long r1 = r5.getPersistentId()
            long r3 = r6.getPersistentId()
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L69
        L51:
            com.apple.android.music.model.BaseContentItem r5 = r0.f46818c
            java.lang.String r5 = r5.getId()
            if (r5 == 0) goto L7d
            com.apple.android.music.model.BaseContentItem r5 = r0.f46818c
            java.lang.String r5 = r5.getId()
            java.lang.String r1 = r6.getId()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r1)
            if (r5 == 0) goto L7d
        L69:
            com.apple.android.music.model.BaseContentItem r5 = r0.f46818c
            if (r5 == 0) goto L6e
            goto L6f
        L6e:
            r5 = 0
        L6f:
            if (r5 == 0) goto L76
            com.apple.android.music.model.BaseContentItem r6 = (com.apple.android.music.model.BaseContentItem) r6
            r5.overwriteLibraryDataFrom(r6)
        L76:
            com.apple.android.music.model.BaseContentItem r5 = r0.f46818c
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5.setProgress(r6)
        L7d:
            return
        L7e:
            com.apple.android.music.library.LibraryDetailsViewModel r0 = (com.apple.android.music.library.LibraryDetailsViewModel) r0
            com.apple.android.medialibrary.results.SVMediaError r6 = (com.apple.android.medialibrary.results.SVMediaError) r6
            com.apple.android.music.library.LibraryDetailsViewModel.b(r0, r6)
            return
        L86:
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.String r5 = "it"
            kotlin.jvm.internal.l.g(r6, r5)
            java.lang.String r5 = "removeDownloadableAlbum query operation resulted in ERROR "
            G8.x r0 = (G8.x) r0
            r0.k(r5)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f5127b
            com.apple.android.music.common.N r0 = (com.apple.android.music.common.N) r0
            java.util.List r1 = (java.util.List) r1
            Ih.q r0 = com.apple.android.music.common.N.p(r0, r1)
            return r0
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.v1 r1 = (com.apple.android.music.v1) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f5127b
            com.apple.android.music.listennow.ListenNowEpoxyController r0 = (com.apple.android.music.listennow.ListenNowEpoxyController) r0
            com.apple.android.music.listennow.ListenNowEpoxyController.g(r0, r1, r2)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f5127b
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.j0(r0, r2)
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r0 = r0.f5127b
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r0 = r0.f8389f
            J4.n4 r0 = r0.f8095t
            r0.n()
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.x0 r1 = (com.apple.android.music.C4193x0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f5127b
            com.apple.android.music.radio2.RadioEpoxyController r0 = (com.apple.android.music.radio2.RadioEpoxyController) r0
            com.apple.android.music.radio2.RadioEpoxyController.f(r0, r1, r2, r3)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.Q r1 = (com.apple.android.music.Q) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f5127b
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.K(r0, r1, r2, r3)
            return
    }
}
