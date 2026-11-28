package U5;

/* JADX INFO: renamed from: U5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2431e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22135b;

    public /* synthetic */ C2431e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f22134a = r2
            r0.f22135b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r4.f22135b
            int r4 = r4.f22134a
            switch(r4) {
                case 0: goto L115;
                case 1: goto Lfd;
                case 2: goto La2;
                case 3: goto L99;
                case 4: goto L86;
                case 5: goto L66;
                case 6: goto L51;
                case 7: goto L40;
                case 8: goto L36;
                case 9: goto L26;
                case 10: goto L12;
                default: goto L9;
            }
        L9:
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r2 = (com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel) r2
            java.util.List r5 = (java.util.List) r5
            java.util.List r4 = com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel.d(r2, r5)
            return r4
        L12:
            z0.S r5 = (p506z0.S) r5
            int r4 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            java.lang.String r4 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r5, r4)
            com.apple.android.music.replayinapp.ReplayInAppFragment r2 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r2
            r2.showUpsell()
            com.apple.android.music.replayinapp.ReplayInAppFragment$c r4 = new com.apple.android.music.replayinapp.ReplayInAppFragment$c
            r4.<init>()
            return r4
        L26:
            O1.l r5 = (O1.l) r5
            long r4 = r5.f14406a
            r0 = 32
            long r4 = r4 >> r0
            int r4 = (int) r4
            z0.r0 r2 = (p506z0.InterfaceC6996r0) r2
            r2.f(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L36:
            m1.A r5 = (p252m1.A) r5
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r2.setValue(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L40:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r4 = r5.intValue()
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r2.get(r4)
            com.apple.android.music.ui.modal.Z r4 = (com.apple.android.music.ui.modal.Z) r4
            java.lang.String r4 = r4.f50831a
            return r4
        L51:
            com.apple.android.music.storeapi.model.BagConfig r5 = (com.apple.android.music.storeapi.model.BagConfig) r5
            com.apple.android.music.search.d r4 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            java.lang.String r4 = "storeConfig"
            kotlin.jvm.internal.l.g(r5, r4)
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r2 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r2
            com.apple.android.music.search2.SearchLandingViewModel r4 = r2.t1()
            r4.getLandingSearchItems()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L66:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            com.apple.android.music.library2.LibraryRecyclerContentFragment r2 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r2
            r2.f44112Z = r1
            if (r5 != 0) goto L80
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            r4.<init>(r5)
            F6.d r5 = new F6.d
            r5.<init>(r2, r0)
            r4.post(r5)
            goto L83
        L80:
            r5.toString()
        L83:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L86:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r4 = "js"
            kotlin.jvm.internal.l.g(r5, r4)
            com.apple.android.music.commerce.fragments.StorePageFragment r2 = (com.apple.android.music.commerce.fragments.StorePageFragment) r2
            G7.e r4 = r2.f40137c
            if (r4 == 0) goto L96
            r4.evaluateJavascript(r5, r1)
        L96:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L99:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = (com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel) r2
            kotlin.Unit r5 = (kotlin.Unit) r5
            androidx.lifecycle.H r4 = com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.b(r2, r5)
            return r4
        La2:
            java.lang.Integer r5 = (java.lang.Integer) r5
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r4 = r2.d1()
            androidx.lifecycle.H r4 = r4.getManageCollabLiveData()
            java.lang.Object r4 = r4.getValue()
            r9.c r4 = (p359r9.c) r4
            if (r4 == 0) goto Lb8
            java.util.ArrayList r1 = r4.f74876a
        Lb8:
            if (r1 == 0) goto Lbd
            r1.size()
        Lbd:
            if (r1 == 0) goto Lcc
            kotlin.jvm.internal.l.d(r5)
            int r4 = r5.intValue()
            java.lang.Object r4 = r1.remove(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
        Lcc:
            if (r1 == 0) goto Lec
            r1.size()
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r4 = r2.f38789a
            if (r4 == 0) goto Lec
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r2.d1()
            com.apple.android.music.model.Playlist r0 = r0.getPlaylistCollectionItemView()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r2.d1()
            androidx.lifecycle.H r1 = r1.getManageCollabLiveData()
            java.lang.Object r1 = r1.getValue()
            r4.setData(r0, r1)
        Lec:
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r4 = r2.f38789a
            if (r4 == 0) goto Lfa
            kotlin.jvm.internal.l.d(r5)
            int r5 = r5.intValue()
            r4.notifyModelChanged(r5)
        Lfa:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lfd:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r5 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse) r5
            int r4 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
            java.lang.String r4 = "it"
            kotlin.jvm.internal.l.g(r5, r4)
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment r2 = (com.apple.android.music.icloud2.fragment.AddNewMemberFragment) r2
            com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r2.t1()
            r4.refreshFamilyMemberDetails()
            r2.finish()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L115:
            java.lang.String r2 = (java.lang.String) r2
            o5.a r5 = (p295o5.a) r5
            java.lang.String r4 = "_connection"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)"
            o5.c r4 = r5.J0(r4)
            r4.J(r0, r2)     // Catch: java.lang.Throwable -> L139
            boolean r5 = r4.H0()     // Catch: java.lang.Throwable -> L139
            r1 = 0
            if (r5 == 0) goto L13b
            long r2 = r4.n0(r1)     // Catch: java.lang.Throwable -> L139
            int r5 = (int) r2
            if (r5 == 0) goto L136
            goto L137
        L136:
            r0 = r1
        L137:
            r1 = r0
            goto L13b
        L139:
            r5 = move-exception
            goto L143
        L13b:
            r4.close()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            return r4
        L143:
            r4.close()
            throw r5
    }
}
