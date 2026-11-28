package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1076b;

    public /* synthetic */ a0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1075a = r2
            r0.f1076b = r1
            r0.<init>()
            return
    }

    public /* synthetic */ a0(p291o1.H r1, Y0.e r2) {
            r0 = this;
            r2 = 10
            r0.f1075a = r2
            r0.<init>()
            r0.f1076b = r1
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r0 = 3
            java.lang.Object r1 = r6.f1076b
            int r6 = r6.f1075a
            switch(r6) {
                case 0: goto Lc6;
                case 1: goto Lb4;
                case 2: goto La6;
                case 3: goto L9d;
                case 4: goto L89;
                case 5: goto L7a;
                case 6: goto L5f;
                case 7: goto L55;
                case 8: goto L20;
                case 9: goto L17;
                default: goto L8;
            }
        L8:
            X0.e r7 = (X0.e) r7
            java.lang.String r6 = "$this$record"
            kotlin.jvm.internal.l.g(r7, r6)
            o1.H r1 = (p291o1.H) r1
            p133g1.c.h(r1)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L17:
            com.apple.android.music.concerts.ConcertHubViewModel r1 = (com.apple.android.music.concerts.ConcertHubViewModel) r1
            android.location.Location r7 = (android.location.Location) r7
            kotlin.Unit r6 = com.apple.android.music.concerts.ConcertHubViewModel.d(r1, r7)
            return r6
        L20:
            java.util.List r7 = (java.util.List) r7
            com.apple.android.music.player.fragment.PlayerSongViewFragment r1 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r1
            q8.la r6 = r1.f46690b0
            r2 = 0
            java.lang.String r3 = "songViewBinding"
            if (r6 == 0) goto L51
            r4 = 0
            if (r7 == 0) goto L35
            java.lang.Object r5 = p042bi.v.e0(r4, r7)
            java.lang.String r5 = (java.lang.String) r5
            goto L36
        L35:
            r5 = r2
        L36:
            r6.t0(r5)
            q8.la r6 = r1.f46690b0
            if (r6 == 0) goto L4d
            if (r7 == 0) goto L43
            int r4 = r7.size()
        L43:
            int r7 = java.lang.Math.min(r4, r0)
            r6.u0(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L4d:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L51:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L55:
            java.lang.Integer r7 = (java.lang.Integer) r7
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            r1.S()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L5f:
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 != 0) goto L64
            goto L77
        L64:
            int r6 = r7.intValue()
            r7 = 8
            if (r6 != r7) goto L77
            androidx.viewpager2.widget.ViewPager2 r1 = (androidx.viewpager2.widget.ViewPager2) r1
            androidx.recyclerview.widget.RecyclerView$f r6 = r1.getAdapter()
            if (r6 == 0) goto L77
            r6.g()
        L77:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L7a:
            z0.S r7 = (p506z0.S) r7
            java.lang.String r6 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r7, r6)
            com.apple.android.music.collection.mediaapi.fragment.g1 r6 = new com.apple.android.music.collection.mediaapi.fragment.g1
            z0.r0 r1 = (p506z0.InterfaceC6996r0) r1
            r6.<init>(r1)
            return r6
        L89:
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            java.util.HashMap<java.lang.String, java.lang.String> r7 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r7 = r1.x1()
            r7.setCoverSelected(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L9d:
            android.widget.CompoundButton r1 = (android.widget.CompoundButton) r1
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            kotlin.Unit r6 = com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.j(r1, r7)
            return r6
        La6:
            E1.p r7 = (E1.C1057p) r7
            b0.U0 r1 = (p024b0.U0) r1
            b0.Q0 r6 = r1.f34406r
            int r7 = r7.f3146a
            r6.b(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lb4:
            w1.L r7 = (p447w1.L) r7
            java.lang.String r6 = "$this$semantics"
            kotlin.jvm.internal.l.g(r7, r6)
            p447w1.H.n(r7, r0)
            java.lang.String r1 = (java.lang.String) r1
            p447w1.H.p(r1, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lc6:
            V0.M r7 = (V0.M) r7
            java.lang.String r6 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r7, r6)
            z0.D1 r1 = (p506z0.D1) r1
            java.lang.Object r6 = r1.getValue()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            r7.r(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
