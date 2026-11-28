package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class RoomFragment extends com.apple.android.music.room.BaseRoomFragment<com.apple.android.music.model.rooms.RoomResponse> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f48617j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.common.C0 f48618k;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p338q8.W2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.RoomFragment f48619b;

        public a(com.apple.android.music.room.RoomFragment r1) {
                r0 = this;
                r0.f48619b = r1
                r0.<init>()
                return
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final void d(android.widget.TextView r4, com.apple.android.music.model.CollectionItemView r5, boolean r6) {
                r3 = this;
                com.apple.android.music.room.RoomFragment r0 = r3.f48619b
                com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r0.f48570g
                boolean r0 = r0.isFromCache
                if (r0 == 0) goto L56
                int r0 = r5.getContentType()
                r1 = 14
                r2 = -1
                if (r0 != r1) goto L1a
                r0 = r5
                com.apple.android.music.model.UploadedVideo r0 = (com.apple.android.music.model.UploadedVideo) r0
                long r0 = r0.getPlaybackDuration()
            L18:
                int r0 = (int) r0
                goto L3f
            L1a:
                r1 = 30
                if (r0 != r1) goto L26
                r0 = r5
                com.apple.android.music.model.Movie r0 = (com.apple.android.music.model.Movie) r0
                long r0 = r0.getPlaybackDuration()
                goto L18
            L26:
                r1 = 33
                if (r0 != r1) goto L32
                r0 = r5
                com.apple.android.music.model.Show r0 = (com.apple.android.music.model.Show) r0
                long r0 = r0.getPlaybackDuration()
                goto L18
            L32:
                r1 = 27
                if (r0 != r1) goto L3e
                r0 = r5
                com.apple.android.music.model.TvEpisode r0 = (com.apple.android.music.model.TvEpisode) r0
                long r0 = r0.getPlaybackDuration()
                goto L18
            L3e:
                r0 = r2
            L3f:
                if (r0 != r2) goto L43
                r0 = 0
                goto L4c
            L43:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r0 = Bj.a.d(r0, r1)
            L4c:
                if (r0 != 0) goto L52
                super.d(r4, r5, r6)
                return
            L52:
                r4.setText(r0)
                return
            L56:
                super.d(r4, r5, r6)
                return
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final com.apple.android.music.common.R0 f(android.content.Context r3, Z6.f r4) {
                r2 = this;
                com.apple.android.music.room.RoomFragment r2 = r2.f48619b
                com.apple.android.music.common.C0 r0 = r2.f48618k
                if (r0 == 0) goto Lb
                Z6.f r1 = r0.f41694a
                if (r1 != r4) goto Lb
                return r0
            Lb:
                com.apple.android.music.common.C0 r0 = new com.apple.android.music.common.C0
                r0.<init>(r3, r4)
                r2.f48618k = r0
                return r0
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final void u(android.view.View r7, float r8, float r9, com.apple.android.music.model.CollectionItemView r10, int r11) {
                r6 = this;
                android.content.Context r0 = r7.getContext()
                boolean r0 = com.apple.android.music.utils.f1.j(r0)
                if (r0 == 0) goto L24
                android.content.Context r9 = r7.getContext()
                android.content.res.Resources r9 = r9.getResources()
                r0 = 2131165498(0x7f07013a, float:1.7945215E38)
                float r9 = r9.getDimension(r0)
                int r9 = (int) r9
                float r3 = (float) r9
                r0 = r6
                r1 = r7
                r2 = r8
                r4 = r10
                r5 = r11
                super.u(r1, r2, r3, r4, r5)
                return
            L24:
                super.u(r7, r8, r9, r10, r11)
                return
        }

        @Override // p338q8.W2
        public final int z() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends com.apple.android.music.room.n {
        @Override // com.apple.android.music.room.n, com.apple.android.music.common.C3568x
        public final int b(int r2) {
                r1 = this;
                r0 = 12
                if (r2 == r0) goto L9
                int r1 = super.b(r2)
                return r1
            L9:
                r1 = 2131559320(0x7f0d0398, float:1.874398E38)
                return r1
        }
    }

    public RoomFragment() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f48617j = r0
            return
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final void A1(com.apple.android.music.model.BaseResponse r2) {
            r1 = this;
            com.apple.android.music.model.rooms.RoomResponse r2 = (com.apple.android.music.model.rooms.RoomResponse) r2
            java.lang.String r2 = r2.getComponentName()
            java.lang.String r0 = "artist_see_all_page"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L14
            java.lang.String r2 = "artist_see_all"
            r1.pushPlayActivityFeatureName(r2)
            return
        L14:
            java.lang.String r2 = "room"
            r1.pushPlayActivityFeatureName(r2)
            return
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final void r1(android.os.Bundle r3) {
            r2 = this;
            super.r1(r3)
            java.lang.String r0 = "show_radio_provider"
            r1 = 0
            boolean r3 = r3.getBoolean(r0, r1)
            r2.f48617j = r3
            return
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final p338q8.InterfaceC6171w0 s1() {
            r1 = this;
            com.apple.android.music.room.RoomFragment$a r0 = new com.apple.android.music.room.RoomFragment$a
            r0.<init>(r1)
            return r0
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final int x1() {
            r4 = this;
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r4.f48570g
            int r0 = r0.getContentType()
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r1 = r4.f48570g
            boolean r2 = r1.isFromCache
            r3 = 1
            if (r2 == 0) goto Le
            goto L2c
        Le:
            if (r0 != r3) goto L16
            boolean r1 = r1.isShouldShowAsTracklist()
            if (r1 != 0) goto L1f
        L16:
            r1 = 42
            if (r0 != r1) goto L1b
            goto L1f
        L1b:
            r1 = 9
            if (r0 != r1) goto L2c
        L1f:
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r4.f48570g
            boolean r0 = r0.isHomogeneous()
            if (r0 == 0) goto L2c
            int r4 = r4.t1()
            return r4
        L2c:
            return r3
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final com.apple.android.music.common.C3568x y1() {
            r2 = this;
            boolean r0 = r2.f48617j
            if (r0 == 0) goto La
            com.apple.android.music.room.RoomFragment$b r2 = new com.apple.android.music.room.RoomFragment$b
            r2.<init>()
            return r2
        La:
            com.apple.android.music.room.n r0 = new com.apple.android.music.room.n
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r2 = r2.f48570g
            boolean r2 = r2.isShouldShowAsTracklist()
            r0.<init>()
            r1 = 0
            r0.f48643d = r1
            r1 = 1
            r0.f48644e = r1
            r0.f48642c = r2
            return r0
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final com.apple.android.music.room.BaseRoomViewModel<com.apple.android.music.model.rooms.RoomResponse> z1() {
            r3 = this;
            ic.b r0 = new ic.b
            com.apple.android.music.figarometrics.events.PageRenderEvent r1 = r3.metricsPageRenderEvent
            r0.<init>(r1)
            androidx.lifecycle.f0 r1 = r3.getViewModelStore()
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r3, r2)
            u3.d r2 = new u3.d
            r2.<init>(r1, r0, r3)
            java.lang.Class<com.apple.android.music.room.viewmodel.RoomViewModel> r3 = com.apple.android.music.room.viewmodel.RoomViewModel.class
            vi.d r3 = p287ni.a.k(r3)
            java.lang.String r0 = r3.h()
            if (r0 == 0) goto L37
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r0 = r1.concat(r0)
            androidx.lifecycle.b0 r3 = r2.a(r0, r3)
            com.apple.android.music.room.BaseRoomViewModel r3 = (com.apple.android.music.room.BaseRoomViewModel) r3
            return r3
        L37:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r0)
            throw r3
    }
}
