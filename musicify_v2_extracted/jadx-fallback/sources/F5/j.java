package F5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3901b;

    public /* synthetic */ j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3900a = r2
            r0.f3901b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            java.lang.Object r0 = r9.f3901b
            int r9 = r9.f3900a
            switch(r9) {
                case 0: goto Le0;
                case 1: goto Ld8;
                case 2: goto Ld0;
                case 3: goto Lc5;
                case 4: goto Lbd;
                case 5: goto Lb6;
                case 6: goto Laa;
                case 7: goto La3;
                case 8: goto L96;
                case 9: goto L89;
                case 10: goto L77;
                default: goto L7;
            }
        L7:
            int r9 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            com.apple.android.music.replayinapp.ReplayInAppFragment r0 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r0
            android.content.Context r9 = r0.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r9, r0)
            r0 = 2131232860(0x7f08085c, float:1.8081841E38)
            android.graphics.Bitmap r1 = p456wa.L.b(r9, r0)
            r0 = 2131232861(0x7f08085d, float:1.8081843E38)
            android.graphics.Bitmap r2 = p456wa.L.b(r9, r0)
            r0 = 2131232862(0x7f08085e, float:1.8081845E38)
            android.graphics.Bitmap r3 = p456wa.L.b(r9, r0)
            r0 = 2131232863(0x7f08085f, float:1.8081847E38)
            android.graphics.Bitmap r4 = p456wa.L.b(r9, r0)
            r0 = 2131232864(0x7f080860, float:1.808185E38)
            android.graphics.Bitmap r5 = p456wa.L.b(r9, r0)
            r0 = 2131232865(0x7f080861, float:1.8081851E38)
            android.graphics.Bitmap r6 = p456wa.L.b(r9, r0)
            r0 = 2131232866(0x7f080862, float:1.8081853E38)
            android.graphics.Bitmap r7 = p456wa.L.b(r9, r0)
            r0 = 2131232867(0x7f080863, float:1.8081855E38)
            android.graphics.Bitmap r8 = p456wa.L.b(r9, r0)
            android.graphics.Bitmap[] r0 = new android.graphics.Bitmap[]{r1, r2, r3, r4, r5, r6, r7, r8}
            java.util.List r0 = p042bi.o.t(r0)
            r1 = 2131232744(0x7f0807e8, float:1.8081606E38)
            android.graphics.Bitmap r1 = p456wa.L.b(r9, r1)
            r2 = 2131232745(0x7f0807e9, float:1.8081608E38)
            android.graphics.Bitmap r2 = p456wa.L.b(r9, r2)
            r3 = 2131232746(0x7f0807ea, float:1.808161E38)
            android.graphics.Bitmap r9 = p456wa.L.b(r9, r3)
            android.graphics.Bitmap[] r9 = new android.graphics.Bitmap[]{r1, r2, r9}
            java.util.List r9 = p042bi.o.t(r9)
            wa.E0 r1 = new wa.E0
            r1.<init>(r0, r9)
            return r1
        L77:
            I.n r0 = (I.C1253n) r0
            z0.C0 r9 = r0.f6803b
            java.lang.Object r9 = r9.getValue()
            U0.c r9 = (U0.c) r9
            long r0 = r9.f21743a
            U0.c r9 = new U0.c
            r9.<init>(r0)
            return r9
        L89:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.String r9 = r0.getTitle()
            java.lang.String r0 = "header title="
            java.lang.String r9 = A.b.e(r0, r9)
            return r9
        L96:
            java.lang.IllegalStateException r0 = (java.lang.IllegalStateException) r0
            java.lang.String r9 = r0.getMessage()
            java.lang.String r0 = "loadUserProfileWithHandleSuggestion() failed: "
            java.lang.String r9 = A.b.e(r0, r9)
            return r9
        La3:
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r0
            kotlin.Unit r9 = com.apple.mediaservices.amsuikit.pageview.PageViewKt.c(r0)
            return r9
        Laa:
            com.apple.android.music.ui.modal.Z r0 = (com.apple.android.music.ui.modal.Z) r0
            oi.a<kotlin.Unit> r9 = r0.f50834d
            if (r9 == 0) goto Lb3
            r9.invoke()
        Lb3:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lb6:
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r0 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r0
            ic.b r9 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.r1(r0)
            return r9
        Lbd:
            F7.c r0 = (F7.C1124c) r0
            r0.invoke()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lc5:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r0
            boolean r9 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.c(r0)
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            return r9
        Ld0:
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Ld8:
            U5.j r9 = new U5.j
            androidx.work.impl.WorkDatabase_Impl r0 = (androidx.work.impl.WorkDatabase_Impl) r0
            r9.<init>(r0)
            return r9
        Le0:
            F5.k r0 = (F5.k) r0
            int r9 = r0.f3903a
            long r1 = (long) r9
            java.math.BigInteger r9 = java.math.BigInteger.valueOf(r1)
            r1 = 32
            java.math.BigInteger r9 = r9.shiftLeft(r1)
            int r2 = r0.f3904b
            long r2 = (long) r2
            java.math.BigInteger r2 = java.math.BigInteger.valueOf(r2)
            java.math.BigInteger r9 = r9.or(r2)
            java.math.BigInteger r9 = r9.shiftLeft(r1)
            int r0 = r0.f3905c
            long r0 = (long) r0
            java.math.BigInteger r0 = java.math.BigInteger.valueOf(r0)
            java.math.BigInteger r9 = r9.or(r0)
            return r9
    }
}
