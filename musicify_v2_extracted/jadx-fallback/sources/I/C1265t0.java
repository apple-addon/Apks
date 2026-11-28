package I;

/* JADX INFO: renamed from: I.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1265t0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6859b;

    public /* synthetic */ C1265t0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6858a = r2
            r0.f6859b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 0
            java.lang.Object r1 = r8.f6859b
            int r8 = r8.f6858a
            switch(r8) {
                case 0: goto L1ab;
                case 1: goto L1a0;
                case 2: goto L198;
                case 3: goto L180;
                case 4: goto L16c;
                case 5: goto L126;
                case 6: goto L8e;
                case 7: goto L79;
                case 8: goto L3a;
                case 9: goto L2c;
                default: goto L8;
            }
        L8:
            java.io.File r9 = (java.io.File) r9
            int r8 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            java.lang.String r8 = "assetFile"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.replayinapp.ReplayInAppFragment r1 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r1
            r1.dismissAlertDialog()
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()
            K.j0 r0 = new K.j0
            r2 = 2
            r0.<init>(r1, r2, r9)
            com.apple.android.music.ui.modal.d1 r8 = com.apple.android.music.replayinapp.q.a(r8, r9, r0)
            r1.showModalBottomSheet(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L2c:
            java.lang.Long r9 = (java.lang.Long) r9
            long r8 = r9.longValue()
            w0.p1 r1 = (p446w0.C6472p1) r1
            r1.e(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L3a:
            S0.f r9 = (S0.f) r9
            java.lang.String r8 = "$this$drawWithCache"
            kotlin.jvm.internal.l.g(r9, r8)
            S0.b r8 = r9.f18920a
            long r2 = r8.c()
            r8 = 32
            long r2 = r2 >> r8
            int r0 = (int) r2
            float r0 = java.lang.Float.intBitsToFloat(r0)
            int r0 = p347qi.a.b(r0)
            S0.b r2 = r9.f18920a
            long r2 = r2.c()
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            int r2 = p347qi.a.b(r2)
            long r6 = (long) r0
            long r6 = r6 << r8
            long r2 = (long) r2
            long r2 = r2 & r4
            long r2 = r2 | r6
            la.n0 r8 = new la.n0
            Y0.e r1 = (Y0.e) r1
            r8.<init>(r1, r2)
            lh.f r8 = r9.d(r8)
            return r8
        L79:
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r8 = "id"
            kotlin.jvm.internal.l.g(r9, r8)
            int r8 = com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment.f50059b
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r1 = (com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment) r1
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r8 = r1.r1()
            r8.decline(r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L8e:
            com.apple.android.music.common.T0 r9 = (com.apple.android.music.common.T0) r9
            int r8 = com.apple.android.music.search2.RecentlySearchedFragment.f49053m0
            T r8 = r9.f40704c
            com.apple.android.music.search2.RecentlySearchedViewModel$a r8 = (com.apple.android.music.search2.RecentlySearchedViewModel.a) r8
            if (r8 == 0) goto L9b
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r8 = r8.f49066a
            goto L9c
        L9b:
            r8 = r0
        L9c:
            com.apple.android.music.search2.RecentlySearchedFragment r1 = (com.apple.android.music.search2.RecentlySearchedFragment) r1
            boolean r9 = r1.isAddMusicToPlaylistMode()
            if (r9 == 0) goto Ld5
            if (r8 == 0) goto Ld4
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r8.iterator()
        Lb1:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto Ld2
            java.lang.Object r2 = r8.next()
            r3 = r2
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            int r3 = r3.getContentType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.util.Set<java.lang.Integer> r4 = r1.f49059k0
            boolean r3 = r4.contains(r3)
            if (r3 == 0) goto Lb1
            r9.add(r2)
            goto Lb1
        Ld2:
            r8 = r9
            goto Ld5
        Ld4:
            r8 = r0
        Ld5:
            boolean r9 = r1.canLoadContent()
            if (r9 == 0) goto Ldd
            r0 = r8
            goto L107
        Ldd:
            if (r8 == 0) goto L107
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
        Lea:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L107
            java.lang.Object r9 = r8.next()
            r2 = r9
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            java.lang.Boolean r2 = r2.isFromLibrary()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto Lea
            r0.add(r9)
            goto Lea
        L107:
            com.apple.android.music.search2.RecentlySearchedEpoxyController r8 = r1.f49055g0
            if (r8 == 0) goto L10e
            r8.setData(r0)
        L10e:
            boolean r8 = r1.isFragmentFinishing()
            if (r8 != 0) goto L123
            android.view.View r8 = r1.getView()
            if (r8 == 0) goto L123
            A3.b r9 = new A3.b
            r0 = 4
            r9.<init>(r1, r0)
            r8.post(r9)
        L123:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L126:
            com.apple.android.music.common.T0 r9 = (com.apple.android.music.common.T0) r9
            int r8 = com.apple.android.music.connect.fragments.ReportConcernFragment.f42932c
            com.apple.android.music.common.U0 r8 = r9.f40702a
            com.apple.android.music.common.U0 r9 = com.apple.android.music.common.U0.SUCCESS
            com.apple.android.music.connect.fragments.ReportConcernFragment r1 = (com.apple.android.music.connect.fragments.ReportConcernFragment) r1
            if (r8 != r9) goto L149
            com.apple.android.music.ui.modal.a r8 = new com.apple.android.music.ui.modal.a
            r9 = 2132019377(0x7f1408b1, float:1.9677087E38)
            java.lang.String r9 = r1.getString(r9)
            F7.f r2 = new F7.f
            r3 = 8
            r2.<init>(r1, r3)
            r8.<init>(r9, r0, r2)
            r1.showAlertDialog(r8)
            goto L169
        L149:
            com.apple.android.music.common.U0 r9 = com.apple.android.music.common.U0.LOADING
            if (r8 == r9) goto L169
            com.apple.android.music.ui.modal.a r8 = new com.apple.android.music.ui.modal.a
            r9 = 2132019075(0x7f140783, float:1.9676475E38)
            java.lang.String r9 = r1.getString(r9)
            r0 = 2132019629(0x7f1409ad, float:1.9677598E38)
            java.lang.String r0 = r1.getString(r0)
            F7.g r2 = new F7.g
            r3 = 3
            r2.<init>(r1, r3)
            r8.<init>(r9, r0, r2)
            r1.showAlertDialog(r8)
        L169:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L16c:
            java.lang.String[] r9 = (java.lang.String[]) r9
            if (r9 == 0) goto L17d
            int r8 = r9.length
            if (r8 != 0) goto L174
            goto L17d
        L174:
            java.util.List r8 = p042bi.n.m0(r9)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r8)
        L17d:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L180:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r9 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse) r9
            int r8 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.f43438f
            java.lang.String r8 = "it"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment r1 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment) r1
            com.apple.android.music.common.viewmodel.FamilyViewModel r8 = r1.t1()
            r8.refreshFamilyMemberDetails()
            r1.finish()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L198:
            androidx.lifecycle.CoroutineLiveData r1 = (androidx.lifecycle.CoroutineLiveData) r1
            r1.setValue(r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1a0:
            m1.y0$a r9 = (m1.y0.a) r9
            m1.y0 r1 = (p252m1.y0) r1
            r8 = 0
            m1.y0.a.k(r9, r1, r8, r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1ab:
            java.lang.Long r9 = (java.lang.Long) r9
            r9.longValue()
            oi.l r1 = (p308oi.l) r1
            java.lang.Object r8 = r1.invoke(r9)
            return r8
    }
}
