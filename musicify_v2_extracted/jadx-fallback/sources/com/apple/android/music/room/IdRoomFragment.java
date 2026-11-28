package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002$\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00040\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/apple/android/music/room/IdRoomFragment;", "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "<init>", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdRoomFragment extends com.apple.android.music.room.BaseMediaApiRoomFragment<com.apple.android.music.mediaapi.models.MediaEntity[], com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController<com.apple.android.music.mediaapi.models.MediaEntity[]>> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f48575h = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48576g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Bundle f48577a;

        public a(android.os.Bundle r1) {
                r0 = this;
                r0.<init>()
                r0.f48577a = r1
                return
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r5) {
                r4 = this;
                android.os.Bundle r4 = r4.f48577a
                if (r4 == 0) goto L1d
                java.lang.String r5 = "collabroom_playlist_pid"
                boolean r0 = r4.containsKey(r5)
                r1 = 1
                if (r0 != r1) goto L1d
                com.apple.android.music.room.viewmodel.PidRoomViewModel r0 = new com.apple.android.music.room.viewmodel.PidRoomViewModel
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()
                long r2 = r4.getLong(r5)
                r0.<init>(r1, r2, r4)
                return r0
            L1d:
                com.apple.android.music.room.viewmodel.IdRoomViewModel r4 = new com.apple.android.music.room.viewmodel.IdRoomViewModel
                com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.a.c()
                r4.<init>(r5)
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.IdRoomFragment f48578a;

        public b(com.apple.android.music.room.IdRoomFragment r1) {
                r0 = this;
                r0.f48578a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.room.IdRoomFragment r0 = r0.f48578a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.IdRoomFragment.b f48579a;

        public c(com.apple.android.music.room.IdRoomFragment.b r1) {
                r0 = this;
                r0.f48579a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.room.IdRoomFragment$b r0 = r0.f48579a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48580a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f48580a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48580a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48581a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f48581a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48581a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    public IdRoomFragment() {
            r5 = this;
            r5.<init>()
            K.b r0 = new K.b
            r1 = 1
            r0.<init>(r5, r1)
            com.apple.android.music.room.IdRoomFragment$b r1 = new com.apple.android.music.room.IdRoomFragment$b
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.room.IdRoomFragment$c r3 = new com.apple.android.music.room.IdRoomFragment$c
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.room.viewmodel.IdRoomViewModel> r3 = com.apple.android.music.room.viewmodel.IdRoomViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.room.IdRoomFragment$d r3 = new com.apple.android.music.room.IdRoomFragment$d
            r3.<init>(r1)
            com.apple.android.music.room.IdRoomFragment$e r4 = new com.apple.android.music.room.IdRoomFragment$e
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f48576g = r0
            return
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final boolean A1() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final com.apple.android.music.room.viewmodel.IdRoomViewModel B1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48576g
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.room.viewmodel.IdRoomViewModel r0 = (com.apple.android.music.room.viewmodel.IdRoomViewModel) r0
            return r0
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r12, android.view.ViewGroup r13, android.os.Bundle r14) {
            r11 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r12, r0)
            com.apple.android.music.room.viewmodel.IdRoomViewModel r0 = r11.B1()
            android.os.Bundle r1 = r11.getArguments()
            if (r1 == 0) goto L16
            java.lang.String r2 = "item_id"
            java.lang.String r1 = r1.getString(r2)
            goto L17
        L16:
            r1 = 0
        L17:
            r0.setId(r1)
            com.apple.android.music.room.viewmodel.IdRoomViewModel r0 = r11.B1()
            boolean r1 = r11.isAddMusicMode()
            r0.setAddMusicMode(r1)
            com.apple.android.music.room.viewmodel.IdRoomViewModel r0 = r11.B1()
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L84
            com.apple.android.music.room.viewmodel.IdRoomViewModel r0 = r11.B1()
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "platform"
            java.lang.String r3 = "android"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "art[url]"
            java.lang.String r4 = "c,f"
            r2.<init>(r3, r4)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "omit[resource:artists]"
            java.lang.String r5 = "relationships"
            r3.<init>(r4, r5)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "extend[albums]"
            java.lang.String r6 = "artistUrl"
            r4.<init>(r5, r6)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "fields[albums]"
            java.lang.String r7 = "artistName,artistUrl,artwork,contentRating,editorialArtwork,editorialVideo,editorialNotes,name,playParams,releaseDate,url,trackCount"
            r5.<init>(r6, r7)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "include[albums]"
            java.lang.String r8 = "artists,composers"
            r6.<init>(r7, r8)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r9 = "include[songs]"
            r7.<init>(r9, r8)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "relate[songs]"
            java.lang.String r10 = "albums"
            r8.<init>(r9, r10)
            kotlin.Pair[] r1 = new kotlin.Pair[]{r1, r2, r3, r4, r5, r6, r7, r8}
            java.util.Map r1 = p042bi.H.s(r1)
            r0.setPathQueryParams(r1)
        L84:
            android.view.View r11 = super.onCreateView(r12, r13, r14)
            return r11
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            androidx.recyclerview.widget.RecyclerView r1 = r1.getRecyclerView()
            androidx.recyclerview.widget.RecyclerView$t r1 = r1.getRecycledViewPool()
            r1.a()
            return
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final com.airbnb.epoxy.r r1(java.lang.String r9) {
            r8 = this;
            java.lang.Integer r0 = r8.f48556d
            if (r0 != 0) goto L5
            goto Lb
        L5:
            int r0 = r0.intValue()
            if (r0 == 0) goto Le
        Lb:
            r0 = 1
        Lc:
            r3 = r0
            goto L10
        Le:
            r0 = 0
            goto Lc
        L10:
            ya.t r1 = new ya.t
            android.content.Context r2 = r8.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            Xa.b r5 = new Xa.b
            androidx.lifecycle.C r4 = r8.getViewLifecycleOwner()
            java.lang.String r6 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r4, r6)
            com.apple.android.music.viewmodel.SocialBadgingViewModel r7 = r8.t1()
            r5.<init>(r4, r7)
            r4 = r6
            androidx.lifecycle.C r6 = r8.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r6, r4)
            J9.a r7 = r8.getPlaylistSession()
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            android.os.Bundle r2 = r8.getArguments()
            if (r2 == 0) goto L4a
            java.lang.String r3 = "profileViewRelationShipKey"
            java.lang.String r2 = r2.getString(r3)
            goto L4b
        L4a:
            r2 = 0
        L4b:
            r1.f85153g = r2
            android.os.Bundle r2 = r8.getArguments()
            boolean r2 = Bh.b.e(r2)
            r1.f85154h = r2
            com.apple.android.music.room.epoxy.IdRoomEpoxyController r2 = new com.apple.android.music.room.epoxy.IdRoomEpoxyController
            android.content.Context r3 = r8.requireContext()
            kotlin.jvm.internal.l.f(r3, r0)
            com.apple.android.music.room.viewmodel.IdRoomViewModel r8 = r8.B1()
            r2.<init>(r3, r8, r1, r9)
            return r2
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final /* bridge */ /* synthetic */ com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel<com.apple.android.music.mediaapi.models.MediaEntity[]> u1() {
            r0 = this;
            com.apple.android.music.room.viewmodel.IdRoomViewModel r0 = r0.B1()
            return r0
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final int w1() {
            r3 = this;
            java.lang.Integer r0 = r3.f48556d
            if (r0 != 0) goto L5
            goto L1d
        L5:
            int r1 = r0.intValue()
            r2 = 9
            if (r1 != r2) goto L1d
            android.content.Context r3 = r3.requireContext()
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2131427435(0x7f0b006b, float:1.8476486E38)
            int r3 = r3.getInteger(r0)
            return r3
        L1d:
            if (r0 != 0) goto L20
            goto L28
        L20:
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L28
            return r1
        L28:
            int r3 = super.w1()
            return r3
    }
}
