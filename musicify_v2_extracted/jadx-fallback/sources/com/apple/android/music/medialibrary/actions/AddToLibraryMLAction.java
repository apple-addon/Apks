package com.apple.android.music.medialibrary.actions;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AddToLibraryMLAction extends D9.q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f45392i = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.model.BaseContentItem f45393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Uj.C2505d f45394h;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$AddToLibraryStartMLEvent;", "LE9/b;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AddToLibraryStartMLEvent extends E9.b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.medialibrary.actions.AddToLibraryMLAction f45395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ D9.d f45397c;

        public a(com.apple.android.music.medialibrary.actions.AddToLibraryMLAction r1, java.lang.String r2, D9.d r3) {
                r0 = this;
                r0.<init>()
                r0.f45395a = r1
                r0.f45396b = r2
                r0.f45397c = r3
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                java.util.Map r2 = (java.util.Map) r2
                java.lang.String r0 = "response"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = r1.f45396b
                java.lang.Object r2 = r2.get(r0)
                boolean r0 = r2 instanceof com.apple.android.music.model.Album
                if (r0 == 0) goto L14
                com.apple.android.music.model.Album r2 = (com.apple.android.music.model.Album) r2
                goto L15
            L14:
                r2 = 0
            L15:
                com.apple.android.music.medialibrary.actions.AddToLibraryMLAction r0 = r1.f45395a
                r0.f45393g = r2
                D9.d r1 = r1.f45397c
                r0.p(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.medialibrary.actions.AddToLibraryMLAction f45398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ D9.d f45400c;

        public b(com.apple.android.music.medialibrary.actions.AddToLibraryMLAction r1, java.lang.String r2, D9.d r3) {
                r0 = this;
                r0.<init>()
                r0.f45398a = r1
                r0.f45399b = r2
                r0.f45400c = r3
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                java.util.Map r2 = (java.util.Map) r2
                java.lang.String r0 = "response"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = r1.f45399b
                java.lang.Object r2 = r2.get(r0)
                boolean r0 = r2 instanceof com.apple.android.music.model.Playlist
                if (r0 == 0) goto L14
                com.apple.android.music.model.Playlist r2 = (com.apple.android.music.model.Playlist) r2
                goto L15
            L14:
                r2 = 0
            L15:
                com.apple.android.music.medialibrary.actions.AddToLibraryMLAction r0 = r1.f45398a
                r0.f45393g = r2
                D9.d r1 = r1.f45400c
                r0.p(r1)
                return
        }
    }

    public AddToLibraryMLAction(com.apple.android.music.model.BaseContentItem r2) {
            r1 = this;
            r1.<init>()
            r1.f45393g = r2
            Nj.L0 r2 = Gj.p.c()
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ei.e r2 = ei.e.a.C0675a.c(r2, r0)
            Uj.d r2 = Nj.H.a(r2)
            r1.f45394h = r2
            return
    }

    @Override // D9.q, D9.e
    public final void c() {
            r4 = this;
            super.c()
            int r0 = r4.m()
            r1 = -1
            if (r0 != r1) goto L21
            com.apple.android.music.model.BaseContentItem r0 = r4.f45393g
            if (r0 == 0) goto L21
            lh.b r4 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r1 = new com.apple.android.music.events.SnackBarEvent
            W7.d$c r2 = W7.d.c.ADD_TO_LIBRARY
            int r0 = r0.getContentType()
            r1.<init>(r2, r0)
            r4.f(r1)
            return
        L21:
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r1 = new com.apple.android.music.events.SnackBarEvent
            int r4 = r4.m()
            r2 = 0
            r3 = 0
            r1.<init>(r3, r4, r2)
            r0.f(r1)
            return
    }

    @Override // D9.e
    @android.annotation.SuppressLint({"CheckResult"})
    public final void e(Dh.e<com.apple.android.medialibrary.results.SVMediaError> r5) {
            r4 = this;
            com.apple.android.music.model.BaseContentItem r0 = r4.f45393g
            if (r0 == 0) goto La
            java.lang.String r0 = r0.getId()
            if (r0 != 0) goto Lc
        La:
            java.lang.String r0 = ""
        Lc:
            com.apple.android.music.model.BaseContentItem r1 = r4.f45393g
            r2 = 4
            if (r1 == 0) goto L45
            boolean r3 = r1 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r3 == 0) goto L45
            boolean r3 = r1 instanceof com.apple.android.music.model.Album
            if (r3 == 0) goto L25
            com.apple.android.music.model.Album r1 = (com.apple.android.music.model.Album) r1
            java.util.Map r1 = r1.getChildren()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L45
        L25:
            java.util.List r1 = Bd.c.l(r0)
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.String r3 = "product"
            Mh.a r1 = p224kb.l.c(r1, r3, r2)
            com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$a r2 = new com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$a
            D9.d r5 = (D9.d) r5
            r2.<init>(r4, r0, r5)
            com.apple.android.music.common.D0 r4 = new com.apple.android.music.common.D0
            r4.<init>()
            com.apple.android.music.common.D0$a r4 = r4.a()
            r1.j(r2, r4)
            return
        L45:
            com.apple.android.music.model.BaseContentItem r1 = r4.f45393g
            boolean r3 = r1 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r3 == 0) goto L6f
            boolean r1 = r1 instanceof com.apple.android.music.model.Playlist
            if (r1 != 0) goto L6f
            java.util.List r1 = Bd.c.l(r0)
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.String r3 = "playlist-product"
            Mh.a r1 = p224kb.l.c(r1, r3, r2)
            com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$b r2 = new com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$b
            D9.d r5 = (D9.d) r5
            r2.<init>(r4, r0, r5)
            com.apple.android.music.common.D0 r4 = new com.apple.android.music.common.D0
            r4.<init>()
            com.apple.android.music.common.D0$a r4 = r4.a()
            r1.j(r2, r4)
            return
        L6f:
            D9.d r5 = (D9.d) r5
            r4.p(r5)
            return
    }

    @Override // D9.e
    public final java.lang.Object f() {
            r1 = this;
            com.apple.android.music.model.BaseContentItem r1 = r1.f45393g
            if (r1 == 0) goto L12
            r0 = 0
            r1.setLoading(r0)
            com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent r0 = new com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent
            java.lang.String r1 = r1.getId()
            r0.<init>(r1)
            return r0
        L12:
            r1 = 0
            return r1
    }

    @Override // D9.e
    public final java.lang.Object g() {
            r1 = this;
            com.apple.android.music.model.BaseContentItem r1 = r1.f45393g
            if (r1 == 0) goto L12
            r0 = 1
            r1.setLoading(r0)
            com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$AddToLibraryStartMLEvent r0 = new com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$AddToLibraryStartMLEvent
            java.lang.String r1 = r1.getId()
            r0.<init>(r1)
            return r0
        L12:
            r1 = 0
            return r1
    }

    @Override // D9.e
    public final java.lang.Object h() {
            r3 = this;
            com.apple.android.music.model.BaseContentItem r3 = r3.f45393g
            if (r3 == 0) goto L1d
            r0 = 0
            r3.setLoading(r0)
            r0 = 1
            r3.setInLibrary(r0)
            com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r0 = new com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent
            java.lang.String r1 = r3.getId()
            int r2 = r3.getContentType()
            r0.<init>(r1, r2)
            r3.getArtistId()
            return r0
        L1d:
            r3 = 0
            return r3
    }

    @Override // D9.e
    public final int i() {
            r0 = this;
            r0 = 41
            return r0
    }

    @Override // D9.e
    public final int j() {
            r0 = this;
            r0 = 40
            return r0
    }

    @Override // D9.e
    public final int k() {
            r0 = this;
            r0 = 27
            return r0
    }

    @Override // D9.q
    public final int n() {
            r0 = this;
            r0 = 0
            return r0
    }

    @android.annotation.SuppressLint({"CheckResult"})
    public final void p(D9.d r3) {
            r2 = this;
            D9.a r0 = new D9.a
            r1 = 0
            r0.<init>(r2, r3, r1)
            r3 = 3
            Uj.d r2 = r2.f45394h
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }
}
