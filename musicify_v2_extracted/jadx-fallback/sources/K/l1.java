package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9741b;

    public /* synthetic */ l1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f9740a = r2
            r0.f9741b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r14 = this;
            r0 = 0
            java.lang.Object r1 = r14.f9741b
            int r14 = r14.f9740a
            switch(r14) {
                case 0: goto L229;
                case 1: goto L221;
                case 2: goto L37;
                case 3: goto L20;
                case 4: goto L16;
                case 5: goto Lf;
                default: goto L8;
            }
        L8:
            z0.q r1 = (p506z0.C6994q) r1
            N0.a r14 = r1.V()
            return r14
        Lf:
            q0.j r1 = (p331q0.C5765j) r1
            q0.J r14 = r1.b()
            return r14
        L16:
            int r14 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r1 = (com.apple.android.music.social.fragments.SocialProfileFragment) r1
            r1.v1(r0)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L20:
            int r14 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            com.apple.android.music.settings2.fragment.SettingsFragment r1 = (com.apple.android.music.settings2.fragment.SettingsFragment) r1
            O4.w r2 = E1.M.g(r1)
            O4.L r5 = r1.f49502d
            r6 = 0
            r3 = 2131364283(0x7f0a09bb, float:1.8348399E38)
            r4 = 0
            r7 = 10
            M9.p.p(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L37:
            int r14 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.fragment.AlbumPageFragment r1 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r1
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r14 = r1.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r14 = r14.getData()
            com.apple.android.music.mediaapi.models.Album r14 = (com.apple.android.music.mediaapi.models.Album) r14
            if (r14 != 0) goto L49
            goto L218
        L49:
            android.content.Context r2 = r1.getContext()
            if (r2 != 0) goto L51
            goto L218
        L51:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r3 = r1.y1()
            Qj.x0 r3 = r3.getContainerState()
            java.lang.Object r3 = r3.getValue()
            B7.i r3 = (B7.i) r3
            B7.h r3 = r3.f960b
            E7.g r4 = E7.g.f3220a
            r4.getClass()
            java.lang.String r4 = "state"
            kotlin.jvm.internal.l.g(r3, r4)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            r5 = 1
            if (r4 == 0) goto Lb7
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            boolean r4 = r4.isReady()
            if (r4 != r5) goto Lb7
            B7.h$e r4 = B7.h.e.f958a
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L85
            E7.t r4 = E7.t.f3253a
            goto Lb9
        L85:
            B7.h$c r4 = B7.h.c.f956a
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L90
            E7.u r4 = E7.u.f3254a
            goto Lb9
        L90:
            B7.h$b r4 = B7.h.b.f955a
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L9b
            E7.x r4 = E7.x.f3257a
            goto Lb9
        L9b:
            B7.h$a r4 = B7.h.a.f954a
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto La6
            E7.y r4 = E7.y.f3258a
            goto Lb9
        La6:
            B7.h$d r4 = B7.h.d.f957a
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto Lb1
            E7.v r4 = E7.v.f3255a
            goto Lb9
        Lb1:
            ai.n r14 = new ai.n
            r14.<init>()
            throw r14
        Lb7:
            E7.w r4 = E7.w.f3256a
        Lb9:
            r14.getId()
            r3.toString()
            java.util.Objects.toString(r4)
            E7.t r3 = E7.t.f3253a
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
            E7.i r6 = r1.f39674c
            r7 = 0
            if (r3 == 0) goto L113
            android.content.Context r0 = r1.getContext()
            if (r0 != 0) goto Ld4
            goto Le1
        Ld4:
            gc.d r3 = p144gc.d.d()
            r3.getClass()
            boolean r3 = p144gc.d.f(r0)
            if (r3 == 0) goto L104
        Le1:
            com.apple.android.music.model.CollectionItemView r14 = r14.toCollectionItemView(r7)
            boolean r0 = r14 instanceof com.apple.android.music.model.BaseContentItem
            if (r0 == 0) goto Lec
            r7 = r14
            com.apple.android.music.model.BaseContentItem r7 = (com.apple.android.music.model.BaseContentItem) r7
        Lec:
            if (r7 != 0) goto Lf0
            goto L218
        Lf0:
            D7.d$a r14 = D7.d.a.f2681a
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r0 = r1.y1()
            boolean r14 = r0.dispatchContainer(r14)
            if (r14 == 0) goto L218
            com.apple.android.music.metrics.b.r(r2, r7)
            F9.o.a(r7, r2)
            goto L218
        L104:
            r6.getClass()
            gc.d r14 = p144gc.d.d()
            r14.getClass()
            p144gc.d.i(r0)
            goto L218
        L113:
            E7.u r3 = E7.u.f3254a
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
            if (r3 == 0) goto L165
            android.content.Context r3 = r1.getContext()
            if (r3 != 0) goto L122
            goto L12f
        L122:
            gc.d r4 = p144gc.d.d()
            r4.getClass()
            boolean r4 = p144gc.d.f(r3)
            if (r4 == 0) goto L156
        L12f:
            com.apple.android.music.model.CollectionItemView r14 = r14.toCollectionItemView(r7)
            boolean r3 = r14 instanceof com.apple.android.music.model.BaseContentItem
            if (r3 == 0) goto L13a
            r7 = r14
            com.apple.android.music.model.BaseContentItem r7 = (com.apple.android.music.model.BaseContentItem) r7
        L13a:
            if (r7 != 0) goto L13e
            goto L218
        L13e:
            D7.d$b r14 = D7.d.b.f2682a
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r1.y1()
            boolean r14 = r1.dispatchContainer(r14)
            if (r14 == 0) goto L218
            java.lang.String r14 = "button"
            com.apple.android.music.metrics.b.z(r2, r7, r14)
            r14 = 20
            com.apple.android.music.download.controller.a.d(r2, r7, r0, r14)
            goto L218
        L156:
            r6.getClass()
            gc.d r14 = p144gc.d.d()
            r14.getClass()
            p144gc.d.i(r3)
            goto L218
        L165:
            E7.x r2 = E7.x.f3257a
            boolean r2 = kotlin.jvm.internal.l.c(r4, r2)
            if (r2 == 0) goto L185
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>()
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r10)
            O4.w r8 = E1.M.g(r1)
            r9 = 2131362585(0x7f0a0319, float:1.8344955E38)
            r13 = 12
            r11 = 0
            r12 = 0
            M9.p.p(r8, r9, r10, r11, r12, r13)
            goto L218
        L185:
            E7.y r2 = E7.y.f3258a
            boolean r2 = kotlin.jvm.internal.l.c(r4, r2)
            if (r2 == 0) goto L1ef
            androidx.fragment.app.t r2 = r1.requireActivity()
            boolean r3 = r2 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r3 == 0) goto L198
            com.apple.android.music.common.activity.BaseActivity r2 = (com.apple.android.music.common.activity.BaseActivity) r2
            goto L199
        L198:
            r2 = r7
        L199:
            if (r2 != 0) goto L19d
            goto L218
        L19d:
            com.apple.android.music.settings.services.MediaTransferService$b r3 = com.apple.android.music.settings.services.MediaTransferService.f49220f
            com.apple.android.music.settings.services.MediaTransferService$b r4 = com.apple.android.music.settings.services.MediaTransferService.b.ONGOING
            if (r3 != r4) goto L1cf
            com.apple.android.music.download.g r14 = com.apple.android.music.settings.services.MediaTransferService.f49219e
            com.apple.android.music.download.g r0 = com.apple.android.music.download.g.SDCARD
            if (r14 != r0) goto L1b1
            r14 = 2132018944(0x7f140700, float:1.9676209E38)
            java.lang.String r14 = r1.getString(r14)
            goto L1b8
        L1b1:
            r14 = 2132018942(0x7f1406fe, float:1.9676205E38)
            java.lang.String r14 = r1.getString(r14)
        L1b8:
            kotlin.jvm.internal.l.d(r14)
            com.apple.android.music.commerce.fragments.b$c r0 = new com.apple.android.music.commerce.fragments.b$c
            r0.<init>()
            r3 = 2132018946(0x7f140702, float:1.9676213E38)
            java.lang.String r1 = r1.getString(r3)
            r0.f40223a = r1
            r0.f40224b = r14
            r2.l0(r0)
            goto L218
        L1cf:
            com.apple.android.music.model.CollectionItemView r14 = r14.toCollectionItemView(r7)
            boolean r3 = r14 instanceof com.apple.android.music.model.BaseContentItem
            if (r3 == 0) goto L1da
            r7 = r14
            com.apple.android.music.model.BaseContentItem r7 = (com.apple.android.music.model.BaseContentItem) r7
        L1da:
            if (r7 != 0) goto L1dd
            goto L218
        L1dd:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r14 = r1.y1()
            int r14 = r14.getLaunchMode()
            if (r14 != r5) goto L1e8
            goto L1e9
        L1e8:
            r5 = r0
        L1e9:
            r14 = 48
            com.apple.android.music.common.actionsheet.C3427s.f(r2, r7, r5, r0, r14)
            goto L218
        L1ef:
            E7.w r0 = E7.w.f3256a
            boolean r0 = kotlin.jvm.internal.l.c(r4, r0)
            if (r0 == 0) goto L210
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L20c
            androidx.fragment.app.t r14 = r1.getActivity()
            if (r14 == 0) goto L218
            com.apple.android.music.common.r.u0(r14)
            goto L218
        L20c:
            r1.showContextualUpsell(r14)
            goto L218
        L210:
            E7.v r14 = E7.v.f3255a
            boolean r14 = kotlin.jvm.internal.l.c(r4, r14)
            if (r14 == 0) goto L21b
        L218:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L21b:
            ai.n r14 = new ai.n
            r14.<init>()
            throw r14
        L221:
            b0.J1 r14 = new b0.J1
            O.D0 r1 = (O.D0) r1
            r14.<init>(r1)
            return r14
        L229:
            K.m1 r1 = (K.m1) r1
            K.p1 r14 = r1.f9745L
            z0.A0 r14 = r14.f9763e
            int r14 = r14.p()
            float r14 = (float) r14
            java.lang.Float r14 = java.lang.Float.valueOf(r14)
            return r14
    }
}
