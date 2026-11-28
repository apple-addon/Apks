package p033b9;

/* JADX INFO: renamed from: b9.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3087a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35473b;

    public /* synthetic */ C3087a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f35472a = r2
            r0.f35473b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            java.lang.String r1 = "$this$DisposableEffect"
            java.lang.Object r2 = r3.f35473b
            int r3 = r3.f35472a
            switch(r3) {
                case 0: goto Lae;
                case 1: goto L99;
                case 2: goto L8c;
                case 3: goto L74;
                case 4: goto L63;
                case 5: goto L47;
                case 6: goto L36;
                case 7: goto L24;
                case 8: goto L12;
                default: goto La;
            }
        La:
            z0.L r2 = (p506z0.L) r2
            r2.a(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L12:
            z0.S r4 = (p506z0.S) r4
            int r3 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            kotlin.jvm.internal.l.g(r4, r1)
            com.apple.android.music.replayinapp.ReplayInAppFragment r2 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r2
            r2.invalidateOptionsMenu()
            com.apple.android.music.replayinapp.ReplayInAppFragment$b r3 = new com.apple.android.music.replayinapp.ReplayInAppFragment$b
            r3.<init>()
            return r3
        L24:
            z0.S r4 = (p506z0.S) r4
            int r3 = com.apple.android.music.radio3.RadioScheduleFragment.f48281d
            kotlin.jvm.internal.l.g(r4, r1)
            com.apple.android.music.radio3.RadioScheduleFragment r2 = (com.apple.android.music.radio3.RadioScheduleFragment) r2
            com.apple.android.music.metrics.c.i(r2, r0)
            com.apple.android.music.radio3.RadioScheduleFragment$b r3 = new com.apple.android.music.radio3.RadioScheduleFragment$b
            r3.<init>()
            return r3
        L36:
            m1.y0$a r4 = (m1.y0.a) r4
            java.lang.String r3 = "$this$layout"
            kotlin.jvm.internal.l.g(r4, r3)
            m1.y0 r2 = (p252m1.y0) r2
            r3 = 0
            r0 = 0
            r4.h(r2, r0, r0, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L47:
            R0.d r4 = (R0.d) r4
            Q.g r3 = new Q.g
            r3.<init>()
            l0.b1 r2 = (p233l0.b1) r2
            Q.k r4 = r2.f63160Z
            r4.a(r3)
            r2.f63165e0 = r3
            M.a r3 = M.c.a(r2)
            if (r3 == 0) goto L60
            r3.a()
        L60:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L63:
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.Object r3 = r2.get(r3)
            com.apple.android.music.ui.modal.Z r3 = (com.apple.android.music.ui.modal.Z) r3
            java.lang.String r3 = r3.f50831a
            return r3
        L74:
            G7.a$b r4 = (G7.a.b) r4
            java.lang.String r3 = "urlData"
            kotlin.jvm.internal.l.g(r4, r3)
            com.apple.android.music.commerce.fragments.StorePageFragment r2 = (com.apple.android.music.commerce.fragments.StorePageFragment) r2
            java.util.Objects.toString(r2)
            java.lang.String r3 = r4.f5073a
            if (r3 == 0) goto L89
            java.util.HashMap<java.lang.String, java.lang.String> r4 = r4.f5074b
            r2.I1(r3, r0, r4)
        L89:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L8c:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = (com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel) r2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            boolean r3 = com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.a(r2, r4)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        L99:
            java.lang.Long r4 = (java.lang.Long) r4
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment) r2
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r3 = r2.f38789a
            if (r3 == 0) goto Lab
            kotlin.jvm.internal.l.d(r4)
            long r0 = r4.longValue()
            r3.putBackSwipedItem(r0)
        Lab:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        Lae:
            com.apple.android.music.icloud2.model.AddNewMemberViewModel$b r4 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.b) r4
            int r3 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
            java.lang.String r3 = "contact"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = r4.f43467c
            java.lang.String r4 = r4.f43466b
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment r2 = (com.apple.android.music.icloud2.fragment.AddNewMemberFragment) r2
            r2.y1(r3, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
