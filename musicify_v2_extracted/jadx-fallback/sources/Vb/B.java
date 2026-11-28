package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23712b;

    public /* synthetic */ B(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f23711a = r2
            r0.f23712b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            java.lang.String r0 = "it"
            r1 = 3
            r2 = 1
            r3 = 0
            java.lang.Object r4 = r5.f23712b
            int r5 = r5.f23711a
            switch(r5) {
                case 0: goto L11b;
                case 1: goto L105;
                case 2: goto Lf6;
                case 3: goto Lc3;
                case 4: goto Lad;
                case 5: goto L8b;
                case 6: goto L6b;
                case 7: goto L62;
                case 8: goto L2f;
                default: goto Lc;
            }
        Lc:
            U.E r6 = (U.E) r6
            int r5 = com.apple.android.music.radio3.RadioScheduleFragment.f48281d
            java.lang.String r5 = "$this$StackedListScreen"
            kotlin.jvm.internal.l.g(r6, r5)
            com.apple.android.music.radio3.RadioScheduleFragment$d r5 = new com.apple.android.music.radio3.RadioScheduleFragment$d
            com.apple.android.music.radio3.RadioScheduleFragment r4 = (com.apple.android.music.radio3.RadioScheduleFragment) r4
            r5.<init>(r4)
            H0.h r0 = new H0.h
            r4 = 746048422(0x2c77cba6, float:3.5213859E-12)
            r0.<init>(r4, r5, r2)
            U.E.f(r6, r3, r0, r1)
            H0.h r5 = p300oa.a.f67111a
            U.E.f(r6, r3, r5, r1)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L2f:
            U0.c r6 = (U0.c) r6
            l0.b1 r4 = (p233l0.b1) r4
            l0.l1 r5 = r4.f63154T
            long r0 = r6.f21743a
            m1.A r5 = r5.b()
            if (r5 == 0) goto L47
            boolean r6 = r5.b()
            if (r6 == 0) goto L47
            long r0 = r5.i(r0)
        L47:
            l0.l1 r5 = r4.f63154T
            int r5 = r5.d(r0, r2)
            if (r5 < 0) goto L58
            l0.m1 r6 = r4.f63153Q
            long r2 = Nj.C1727u0.d(r5, r5)
            r6.j(r2)
        L58:
            m0.q r5 = r4.f63155U
            b0.F0 r6 = p024b0.F0.Cursor
            r5.z(r6, r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L62:
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$UpdatedListener r4 = (com.apple.android.music.playback.player.cache.MediaAssetCacheManager.UpdatedListener) r4
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            kotlin.Unit r5 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.a(r4, r6)
            return r5
        L6b:
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            com.apple.android.music.library2.LibraryRecyclerContentFragment r4 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r4
            r4.f44113a0 = r3
            if (r6 != 0) goto L85
            android.os.Handler r5 = new android.os.Handler
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            r5.<init>(r6)
            F6.f r6 = new F6.f
            r6.<init>(r4, r1)
            r5.post(r6)
            goto L88
        L85:
            r6.toString()
        L88:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L8b:
            com.apple.android.music.common.T0 r6 = (com.apple.android.music.common.T0) r6
            java.lang.String r5 = "viewModelResult"
            kotlin.jvm.internal.l.g(r6, r5)
            com.apple.android.music.common.U0 r5 = r6.f40702a
            java.util.Objects.toString(r5)
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS
            com.apple.android.music.commerce.fragments.StorePageFragment r4 = (com.apple.android.music.commerce.fragments.StorePageFragment) r4
            if (r5 != r0) goto La5
            T r5 = r6.f40704c
            com.apple.android.music.storeapi.modelprivate.Response r5 = (com.apple.android.music.storeapi.modelprivate.Response) r5
            r4.D1(r5)
            goto Laa
        La5:
            java.lang.Throwable r5 = r6.f40703b
            r4.C1(r5)
        Laa:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lad:
            r9.h r6 = (p359r9.h) r6
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment) r4
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r5 = r4.d1()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r6 = r4.d1()
            boolean r6 = r6.isHost()
            r5.queryPlaylistCollaborators(r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lc3:
            java.lang.Integer r6 = (java.lang.Integer) r6
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r4
            android.view.View r5 = r4.f38641y
            if (r5 == 0) goto Lf0
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            if (r0 == 0) goto Le8
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r6 = r6.intValue()
            android.content.Context r1 = r4.requireContext()
            int r1 = com.apple.android.music.utils.f1.d(r1)
            int r1 = r1 + r6
            r0.topMargin = r1
            r5.setLayoutParams(r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Le8:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r5.<init>(r6)
            throw r5
        Lf0:
            java.lang.String r5 = "classicalPrestoTooltipViewLayout"
            kotlin.jvm.internal.l.m(r5)
            throw r3
        Lf6:
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a r6 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a) r6
            int r5 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.f43438f
            kotlin.jvm.internal.l.g(r6, r0)
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            r4.setValue(r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L105:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r6 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse) r6
            int r5 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment r4 = (com.apple.android.music.icloud2.fragment.AddNewMemberFragment) r4
            com.apple.android.music.common.viewmodel.FamilyViewModel r5 = r4.t1()
            r5.refreshFamilyMemberDetails()
            r4.finish()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L11b:
            w1.L r6 = (p447w1.L) r6
            java.lang.String r5 = "$this$semantics"
            kotlin.jvm.internal.l.g(r6, r5)
            r5 = 0
            p447w1.H.n(r6, r5)
            java.lang.String r4 = (java.lang.String) r4
            p447w1.H.h(r4, r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
