package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryDetailsPageFragment extends com.apple.android.music.library.fragments.g0<com.apple.android.music.library.LibraryDetailsViewModel> implements com.google.android.material.appbar.AppBarLayout.g, ia.a.c {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final /* synthetic */ int f43795w0 = 0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.apple.android.music.common.recyclerview.SafeRecyclerView f43796L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.library.FastScroller f43797M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Ia.f f43798Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f43799T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Z6.d f43800U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public h9.c f43801V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public com.apple.android.music.common.C3568x f43802W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public androidx.swiperefreshlayout.widget.SwipeRefreshLayout f43803X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public p119f8.a f43804Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public p099e9.a f43805Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public android.os.Parcelable f43806a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public android.os.Parcelable f43807b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public com.apple.android.music.library.fragments.LibraryDetailsPageFragment.m f43808c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f43809d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public com.apple.android.music.library.LibraryDetailsViewModel f43810e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public com.apple.android.music.common.banner.ActionBannerViewModel f43811f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public N8.d f43812g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public com.google.android.material.appbar.AppBarLayout f43813h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomSearchView f43814i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public android.view.View f43815j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public androidx.constraintlayout.widget.ConstraintLayout f43816k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public android.widget.LinearLayout f43817l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public Hh.i f43818m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public java.lang.String f43819n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public p338q8.AbstractC6111s8 f43820o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final com.apple.android.music.library.fragments.LibraryDetailsPageFragment.a f43821p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f43822q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f43823r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f f43824s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final com.apple.android.music.library.fragments.LibraryDetailsPageFragment.j f43825t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final com.apple.android.music.library.fragments.LibraryDetailsPageFragment.k f43826u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final androidx.lifecycle.K<java.lang.Boolean> f43827v0;














    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43828a;

        public a(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f43828a = r1
                return
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
        public final void a() {
                r5 = this;
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r5.f43828a
                boolean r1 = r0.canLoadContent()
                if (r1 == 0) goto L20
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
                com.apple.android.medialibrary.library.MediaLibrary$g r1 = com.apple.android.medialibrary.library.MediaLibrary.g.UserInitiatedPoll
                G8.p r2 = new G8.p
                r3 = 7
                r2.<init>(r5, r3)
                J4.P0 r3 = new J4.P0
                r4 = 3
                r3.<init>(r5, r4)
                r0.l(r1, r2, r3)
                return
            L20:
                androidx.swiperefreshlayout.widget.SwipeRefreshLayout r5 = r0.f43803X
                r0 = 0
                r5.setRefreshing(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends androidx.recyclerview.widget.LinearLayoutManager {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43829h0;

        public b(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1) {
                r0 = this;
                r0.f43829h0 = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
        public final int I0(int r1, androidx.recyclerview.widget.RecyclerView.u r2, androidx.recyclerview.widget.RecyclerView.z r3) {
                r0 = this;
                int r2 = super.I0(r1, r2, r3)
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r0.f43829h0
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment$j r0 = r0.f43825t0
                if (r0 == 0) goto L15
                java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r0.invoke(r3, r1)
            L15:
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager {

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43830p0;

        public c(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1, int r2) {
                r0 = this;
                r0.f43830p0 = r1
                r0.<init>(r2)
                return
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
        public final int I0(int r1, androidx.recyclerview.widget.RecyclerView.u r2, androidx.recyclerview.widget.RecyclerView.z r3) {
                r0 = this;
                int r2 = super.I0(r1, r2, r3)
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r0.f43830p0
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment$j r0 = r0.f43825t0
                if (r0 == 0) goto L15
                java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r0.invoke(r3, r1)
            L15:
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager {

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43831p0;

        public d(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1, int r2) {
                r0 = this;
                r0.f43831p0 = r1
                r0.<init>(r2)
                return
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
        public final int I0(int r1, androidx.recyclerview.widget.RecyclerView.u r2, androidx.recyclerview.widget.RecyclerView.z r3) {
                r0 = this;
                int r2 = super.I0(r1, r2, r3)
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r0.f43831p0
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment$j r0 = r0.f43825t0
                if (r0 == 0) goto L15
                java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r0.invoke(r3, r1)
            L15:
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends p099e9.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43832b;

        public e(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1) {
                r0 = this;
                r0.f43832b = r1
                r0.<init>()
                return
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final void e(p338q8.InterfaceC6171w0 r1, android.widget.TextView r2, com.apple.android.music.model.CollectionItemView r3) {
                r0 = this;
                r0 = 0
                java.lang.String r0 = r1.q(r2, r3, r0)
                if (r0 == 0) goto Lf
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lf
                r0 = 1
                goto L10
            Lf:
                r0 = 2
            L10:
                r2.setMaxLines(r0)
                return
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final java.lang.String q(android.widget.TextView r3, com.apple.android.music.model.CollectionItemView r4, boolean r5) {
                r2 = this;
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r2.f43832b
                com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43810e0
                com.apple.android.music.library.model.LibrarySections r0 = r0.getLibrarySectionToShowAlbumSubSection()
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ARTISTS
                if (r0 != r1) goto L2e
                boolean r0 = r4 instanceof com.apple.android.music.model.AlbumCollectionItem
                if (r0 != 0) goto L14
                boolean r1 = r4 instanceof com.apple.android.music.model.MusicVideo
                if (r1 == 0) goto L2e
            L14:
                if (r0 == 0) goto L1d
                com.apple.android.music.model.AlbumCollectionItem r4 = (com.apple.android.music.model.AlbumCollectionItem) r4
                java.lang.String r2 = r4.getReleasedYear()
                goto L23
            L1d:
                com.apple.android.music.model.MusicVideo r4 = (com.apple.android.music.model.MusicVideo) r4
                java.lang.String r2 = r4.getReleaseYear()
            L23:
                if (r2 == 0) goto L2c
                boolean r3 = r2.isEmpty()
                if (r3 != 0) goto L2c
                return r2
            L2c:
                r2 = 0
                return r2
            L2e:
                java.lang.String r2 = super.q(r3, r4, r5)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends androidx.recyclerview.widget.RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43833a;

        public f(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1) {
                r0 = this;
                r0.f43833a = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void a(androidx.recyclerview.widget.RecyclerView r1, int r2) {
                r0 = this;
                int r1 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
                r1 = 1
                if (r2 != r1) goto L6
                goto L7
            L6:
                r1 = 0
            L7:
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r0.f43833a
                r0.f43822q0 = r1
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(androidx.recyclerview.widget.RecyclerView r1, int r2, int r3) {
                r0 = this;
                int r1 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r0.f43833a
                if (r3 == 0) goto L9
                r0.dismissKeyboard()
            L9:
                r1 = 0
                r0.f43823r0 = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g implements p308oi.l<android.view.View, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f43834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43835b;

        public g(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1, android.view.View r2) {
                r0 = this;
                r0.<init>()
                r0.f43835b = r1
                r0.f43834a = r2
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(android.view.View r2) {
                r1 = this;
                android.view.View r2 = (android.view.View) r2
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r2 = r1.f43835b
                android.view.View r2 = r2.f43815j0
                com.apple.android.music.library.fragments.B r0 = new com.apple.android.music.library.fragments.B
                r0.<init>(r1)
                p468x2.N.a(r2, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43836a;

        public h(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f43836a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r3) {
                r2 = this;
                com.apple.android.music.common.views.b0 r0 = new com.apple.android.music.common.views.b0
                r1 = 2131361921(0x7f0a0081, float:1.8343608E38)
                r0.<init>(r1)
                r0.f42562j = r3
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r2 = r2.f43836a
                r2.onOptionsItemSelected(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43837a = null;

        static {
                com.apple.android.music.library.model.LibrarySections[] r0 = com.apple.android.music.library.model.LibrarySections.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment.i.f43837a = r0
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.i.f43837a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.GENRES     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.i.f43837a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPOSERS     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.i.f43837a     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.SONGS     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j implements p308oi.p<java.lang.Integer, java.lang.Integer, java.lang.Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43838a;

        public j(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f43838a = r1
                return
        }

        @Override // p308oi.p
        public final java.lang.Void invoke(java.lang.Integer r1, java.lang.Integer r2) {
                r0 = this;
                java.lang.Integer r1 = (java.lang.Integer) r1
                java.lang.Integer r2 = (java.lang.Integer) r2
                int r2 = r2.intValue()
                int r1 = r1.intValue()
                int r2 = r2 - r1
                if (r2 <= 0) goto L10
                goto L3c
            L10:
                if (r2 >= 0) goto L3c
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r0.f43838a
                boolean r1 = r0.f43822q0
                if (r1 == 0) goto L3c
                boolean r1 = r0.f43823r0
                if (r1 != 0) goto L3c
                int r1 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
                com.apple.android.music.library.LibraryDetailsViewModel r1 = r0.f43810e0
                boolean r1 = r1.isArtistDetailPage()
                if (r1 != 0) goto L2e
                com.apple.android.music.library.LibraryDetailsViewModel r1 = r0.f43810e0
                boolean r1 = r1.isComposerDetailPage()
                if (r1 == 0) goto L3c
            L2e:
                android.widget.RelativeLayout r1 = r0.f45380j
                int r1 = r1.getVisibility()
                if (r1 == 0) goto L3c
                android.widget.RelativeLayout r0 = r0.f45380j
                r1 = 0
                r0.setVisibility(r1)
            L3c:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class k implements androidx.recyclerview.widget.RecyclerView.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43839a;

        public k(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f43839a = r1
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(androidx.recyclerview.widget.RecyclerView r1, android.view.MotionEvent r2) {
                r0 = this;
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final boolean c(androidx.recyclerview.widget.RecyclerView r1, android.view.MotionEvent r2) {
                r0 = this;
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r0.f43839a
                r0.dismissKeyboard()
                r0 = 0
                return r0
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void e(boolean r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class l implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.CustomTextButton f43840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43841b;

        public l(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1, com.apple.android.music.common.views.CustomTextButton r2) {
                r0 = this;
                r0.<init>()
                r0.f43841b = r1
                r0.f43840a = r2
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r8) {
                r7 = this;
                com.apple.android.music.common.views.CustomTextButton r0 = r7.f43840a
                java.lang.CharSequence r0 = r0.getText()
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r7 = r7.f43841b
                if (r0 == 0) goto L1d
                r1 = 2132018665(0x7f1405e9, float:1.9675643E38)
                java.lang.String r1 = r7.getString(r1)
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L1d
                r8 = 100
                r7.z1(r8)
                return
            L1d:
                if (r0 == 0) goto L32
                r1 = 2132018683(0x7f1405fb, float:1.967568E38)
                java.lang.String r1 = r7.getString(r1)
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L32
                com.apple.android.music.library.LibraryDetailsViewModel r7 = r7.f43810e0
                r7.reinitializeLibrary()
                return
            L32:
                com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
                if (r0 == 0) goto L94
                com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
                com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
                boolean r0 = r0.isReady()
                if (r0 != 0) goto L45
                goto L94
            L45:
                android.os.Bundle r3 = new android.os.Bundle
                r3.<init>()
                java.lang.String r0 = "intent_key_library_downloaded_music"
                boolean r1 = r7.isDownloadedMusicMode()
                r3.putBoolean(r0, r1)
                com.apple.android.music.library.LibraryDetailsViewModel r0 = r7.f43810e0
                boolean r0 = r0.isAddItemToPlaylistMode()
                if (r0 == 0) goto L7b
                com.apple.android.music.utils.w0 r0 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST_WITH_TRACKS
                com.apple.android.music.utils.ExtensionsKt.k(r3, r0)
                android.os.Bundle r0 = r7.getArguments()
                java.lang.String r1 = "intent_key_add_item_to_playlist"
                java.io.Serializable r0 = r0.getSerializable(r1)
                r3.putSerializable(r1, r0)
                android.os.Bundle r7 = r7.getArguments()
                java.lang.String r0 = "intent_key_add_item_to_playlist_in_mode"
                boolean r7 = r7.getBoolean(r0)
                r3.putBoolean(r0, r7)
                goto L80
            L7b:
                com.apple.android.music.utils.w0 r7 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST
                com.apple.android.music.utils.ExtensionsKt.k(r3, r7)
            L80:
                O4.w r1 = Hj.d.b(r8)
                java.lang.String r7 = "intent_destination_id"
                r8 = 2131362547(0x7f0a02f3, float:1.8344878E38)
                int r2 = r3.getInt(r7, r8)
                r5 = 0
                r6 = 12
                r4 = 0
                M9.p.p(r1, r2, r3, r4, r5, r6)
            L94:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class m implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f43842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f43843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f43844c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43845d;

        public m(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r3) {
                r2 = this;
                r2.<init>()
                r2.f43845d = r3
                r0 = 0
                r2.f43842a = r0
                java.lang.String r3 = ""
                r2.f43843b = r3
                r3 = 2
                r2.f43844c = r3
                return
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F r3, z3.F.b r4) {
                r2 = this;
                r0 = 4
                r1 = 5
                int[] r0 = new int[]{r0, r1}
                z3.q r4 = r4.f86462a
                boolean r4 = r4.a(r0)
                if (r4 == 0) goto L32
                int r4 = r3.getPlaybackState()
                boolean r3 = r3.getPlayWhenReady()
                int r3 = com.apple.android.music.player.f1.b(r4, r3)
                int r4 = r2.f43844c
                if (r4 == r3) goto L32
                r2.f43844c = r3
                int r4 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
                r4 = 1
                if (r3 == r4) goto L29
                if (r3 != 0) goto L28
                goto L29
            L28:
                r4 = 0
            L29:
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r2 = r2.f43845d
                com.apple.android.music.library.LibraryDetailsViewModel r2 = r2.f43810e0
                if (r2 == 0) goto L32
                r2.updateCurrentPlayingItemState(r4)
            L32:
                return
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y r6) {
                r5 = this;
                android.os.Bundle r6 = r6.f87167J
                if (r6 == 0) goto L35
                java.lang.String r0 = "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"
                java.lang.String r0 = r6.getString(r0)
                java.lang.String r1 = "com.apple.android.music.playback.metadata.PERSISTENT_ID"
                long r1 = r6.getLong(r1)
                int r6 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
                r3 = 0
                int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r6 == 0) goto L1e
                long r3 = r5.f43842a
                int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r6 != 0) goto L28
            L1e:
                if (r0 == 0) goto L35
                java.lang.String r6 = r5.f43843b
                boolean r6 = r0.equals(r6)
                if (r6 != 0) goto L35
            L28:
                r5.f43842a = r1
                r5.f43843b = r0
                com.apple.android.music.library.fragments.LibraryDetailsPageFragment r5 = r5.f43845d
                com.apple.android.music.library.LibraryDetailsViewModel r5 = r5.f43810e0
                if (r5 == 0) goto L35
                r5.updateCurrentPlayingItem(r1, r0)
            L35:
                return
        }
    }

    public LibraryDetailsPageFragment() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f43799T = r0
            r1 = 0
            r2.f43818m0 = r1
            r2.f43819n0 = r1
            r2.f43820o0 = r1
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$a r1 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$a
            r1.<init>(r2)
            r2.f43821p0 = r1
            r2.f43822q0 = r0
            r0 = 1
            r2.f43823r0 = r0
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$f r0 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$f
            r0.<init>(r2)
            r2.f43824s0 = r0
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$j r0 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$j
            r0.<init>(r2)
            r2.f43825t0 = r0
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$k r0 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$k
            r0.<init>(r2)
            r2.f43826u0 = r0
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$5 r0 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$5
            r0.<init>(r2)
            r2.f43827v0 = r0
            return
    }

    public final void B1(int r5) {
            r4 = this;
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r4.f43796L
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            androidx.recyclerview.widget.GridLayoutManager r0 = (androidx.recyclerview.widget.GridLayoutManager) r0
            if (r0 != 0) goto L47
            android.content.Context r0 = r4.getContext()
            if (r0 == 0) goto L15
            android.content.Context r0 = r4.getContext()
            goto L1b
        L15:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
        L1b:
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$c r1 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$c
            r4.getContext()
            boolean r2 = r4.isTablet()
            int r2 = r4.G1(r5, r0, r2)
            r1.<init>(r4, r2)
            com.apple.android.music.common.recyclerview.SafeRecyclerView r2 = r4.f43796L
            com.apple.android.music.library.fragments.x r3 = new com.apple.android.music.library.fragments.x
            r3.<init>(r4)
            r2.g(r3)
            com.apple.android.music.common.recyclerview.SafeRecyclerView r2 = r4.f43796L
            boolean r3 = r4.isTablet()
            int r0 = r4.G1(r5, r0, r3)
            com.apple.android.music.common.F0 r0 = r4.H1(r0)
            r2.g(r0)
            r0 = r1
        L47:
            android.os.Parcelable r1 = r4.f43806a0
            if (r1 == 0) goto L4e
            r0.v0(r1)
        L4e:
            com.apple.android.music.common.recyclerview.SafeRecyclerView r1 = r4.f43796L
            r1.setLayoutManager(r0)
            i9.a r1 = new i9.a
            r1.<init>()
            r4.f43802W = r1
            r4.D1(r0, r5)
            e9.b r5 = new e9.b
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r4.f43810e0
            boolean r0 = r0.isDisableNonOfflineContent()
            r5.<init>(r0)
            r4.f43805Z = r5
            return
    }

    public final void C1(int r4) {
            r3 = this;
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r3.f43796L
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            if (r0 != 0) goto L24
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r3.f43796L
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$b r1 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$b
            r3.getContext()
            r1.<init>(r3)
            r0.setLayoutManager(r1)
            android.os.Parcelable r0 = r3.f43806a0
            if (r0 == 0) goto L24
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r3.f43796L
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            android.os.Parcelable r1 = r3.f43806a0
            r0.v0(r1)
        L24:
            i9.b r0 = new i9.b
            r0.<init>()
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r3.f43810e0
            com.apple.android.music.library.model.LibrarySections r1 = r1.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r1 != r2) goto L35
            r1 = 1
            goto L36
        L35:
            r1 = 0
        L36:
            r0.f59738e = r1
            r3.f43802W = r0
            e9.b r1 = new e9.b
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r3.f43810e0
            boolean r2 = r2.isDisableNonOfflineContent()
            r1.<init>(r2)
            r3.f43805Z = r1
            boolean r3 = r3.isTablet()
            r1 = 2131559359(0x7f0d03bf, float:1.874406E38)
            if (r3 == 0) goto L52
            r3 = r1
            goto L55
        L52:
            r3 = 2131559358(0x7f0d03be, float:1.8744058E38)
        L55:
            r2 = 3
            if (r4 == r2) goto L63
            r2 = 5
            if (r4 == r2) goto L63
            r1 = 7
            if (r4 == r1) goto L60
            r1 = r3
            goto L63
        L60:
            r1 = 2131559360(0x7f0d03c0, float:1.8744062E38)
        L63:
            r0.f59736c = r1
            return
    }

    public final void D1(androidx.recyclerview.widget.GridLayoutManager r2, int r3) {
            r1 = this;
            r0 = 5
            if (r3 == r0) goto L11
            r0 = 3
            if (r3 == r0) goto L11
            r0 = 2
            if (r3 == r0) goto L11
            r0 = 4
            if (r3 == r0) goto L11
            r0 = 6
            if (r3 != r0) goto L10
            goto L11
        L10:
            return
        L11:
            com.apple.android.music.library.fragments.w r0 = new com.apple.android.music.library.fragments.w
            r0.<init>(r1, r3)
            r1 = 1
            r0.f33069c = r1
            r0.f33070d = r1
            r2.f33063n0 = r0
            return
    }

    public final h9.c E1(int r9, p120f9.b r10) {
            r8 = this;
            h9.c r0 = r8.f43801V
            r8.f43801V = r0
            J9.a r0 = r8.getPlaylistSession()
            h9.c r1 = r8.f43801V
            if (r1 != 0) goto L31
            r1 = 6
            if (r9 == r1) goto L2b
            r1 = 7
            if (r9 != r1) goto L13
            goto L2b
        L13:
            h9.c r1 = new h9.c
            android.content.Context r2 = r8.getContext()
            r1.<init>(r2, r10, r0, r8)
            r8.f43801V = r1
            if (r0 == 0) goto L31
            e9.a r1 = r8.f43805Z
            e9.b r1 = (p099e9.b) r1
            boolean r2 = r0.C()
            r1.f57188e = r2
            goto L31
        L2b:
            com.apple.android.music.library.fragments.z r1 = r8.F1(r9, r10)
            r8.f43801V = r1
        L31:
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r8.f43810e0
            boolean r1 = r1.isAddItemToPlaylistMode()
            r2 = 0
            java.lang.String r3 = "intent_key_is_editing_collaboration_playlist"
            java.lang.String r4 = "intent_key_fragments_to_pop"
            java.lang.String r5 = "intent_key_add_item_to_playlist_in_mode"
            if (r1 == 0) goto L81
            h9.c r1 = r8.f43801V
            android.os.Bundle r6 = r8.getArguments()
            java.lang.String r7 = "intent_key_add_item_to_playlist"
            java.io.Serializable r6 = r6.getSerializable(r7)
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r1.f41697d = r6
            h9.c r1 = r8.f43801V
            android.os.Bundle r6 = r8.getArguments()
            boolean r6 = r6.getBoolean(r5)
            r1.f41701h = r6
            h9.c r1 = r8.f43801V
            android.os.Bundle r6 = r8.getArguments()
            int r6 = r6.getInt(r4)
            r1.f41705y = r6
            h9.c r1 = r8.f43801V
            android.os.Bundle r6 = r8.getArguments()
            boolean r6 = r6.getBoolean(r3, r2)
            r1.f41692L = r6
            if (r10 == 0) goto L81
            h9.c r1 = r8.f43801V
            com.apple.android.music.model.CollectionItemView r10 = r10.f58030k
            if (r10 == 0) goto L7e
            r10 = 1
            goto L7f
        L7e:
            r10 = r2
        L7f:
            r1.f59094a0 = r10
        L81:
            boolean r10 = r8.isAddMusicToPlaylistMode()
            if (r10 == 0) goto Lb3
            h9.c r10 = r8.f43801V
            if (r0 == 0) goto L8e
            r10.f41695b = r0
            goto L91
        L8e:
            r10.getClass()
        L91:
            h9.c r10 = r8.f43801V
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r8.f43810e0
            int r0 = r0.getPlaylistTrackCount()
            r10.f41696c = r0
            h9.c r10 = r8.f43801V
            android.os.Bundle r0 = r8.getArguments()
            int r0 = r0.getInt(r4)
            r10.f41705y = r0
            h9.c r10 = r8.f43801V
            android.os.Bundle r0 = r8.getArguments()
            boolean r0 = r0.getBoolean(r3, r2)
            r10.f41692L = r0
        Lb3:
            h9.c r10 = r8.f43801V
            r10.f59089V = r9
            android.os.Bundle r9 = r8.getArguments()
            boolean r9 = r9.getBoolean(r5)
            r10.f41701h = r9
            h9.c r9 = r8.f43801V
            boolean r10 = r8.isDownloadedMusicMode()
            r9.f59090W = r10
            h9.c r9 = r8.f43801V
            boolean r10 = r8.isDownloadedMusicMode()
            r9.f59093Z = r10
            h9.c r9 = r8.f43801V
            com.apple.android.music.library.LibraryDetailsViewModel r10 = r8.f43810e0
            com.apple.android.music.library.model.LibrarySections r10 = r10.getDetailTypeSection()
            r9.f59095b0 = r10
            h9.c r9 = r8.f43801V
            com.apple.android.music.library.LibraryDetailsViewModel r10 = r8.f43810e0
            F9.a r10 = r10.getFilterByEntity()
            r9.f41704x = r10
            h9.c r9 = r8.f43801V
            com.apple.android.music.library.LibraryDetailsViewModel r10 = r8.f43810e0
            boolean r10 = r10.isTopLibrarySection()
            r9.f59096c0 = r10
            h9.c r8 = r8.f43801V
            return r8
    }

    public final com.apple.android.music.library.fragments.C3642z F1(int r7, p120f9.b r8) {
            r6 = this;
            com.apple.android.music.library.fragments.z r0 = new com.apple.android.music.library.fragments.z
            android.content.Context r1 = r6.getContext()
            J9.a r3 = r6.getPlaylistSession()
            r4 = r6
            r5 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f59089V = r5
            boolean r6 = r4.isDownloadedMusicMode()
            r0.f59090W = r6
            boolean r6 = r4.isDownloadedMusicMode()
            r0.f59093Z = r6
            com.apple.android.music.library.LibraryDetailsViewModel r6 = r4.f43810e0
            com.apple.android.music.library.model.LibrarySections r6 = r6.getDetailTypeSection()
            r0.f59095b0 = r6
            return r0
    }

    public final int G1(int r2, android.content.Context r3, boolean r4) {
            r1 = this;
            android.os.Bundle r0 = r1.getArguments()
            if (r0 == 0) goto L1c
            android.os.Bundle r1 = r1.getArguments()
            boolean r1 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r1)
            if (r1 == 0) goto L1c
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131427448(0x7f0b0078, float:1.8476513E38)
            int r1 = r1.getInteger(r2)
            return r1
        L1c:
            int r1 = W.K.e(r2, r3, r4)
            return r1
    }

    public final com.apple.android.music.common.F0 H1(int r4) {
            r3 = this;
            android.os.Bundle r0 = r3.getArguments()
            if (r0 == 0) goto L2c
            android.os.Bundle r0 = r3.getArguments()
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            if (r0 == 0) goto L2c
            com.apple.android.music.common.F0 r0 = new com.apple.android.music.common.F0
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131165414(0x7f0700e6, float:1.7945044E38)
            int r1 = r1.getDimensionPixelSize(r2)
            android.content.res.Resources r3 = r3.getResources()
            r2 = 2131166503(0x7f070527, float:1.7947253E38)
            int r3 = r3.getDimensionPixelSize(r2)
            r0.<init>(r4, r1, r3)
            goto L35
        L2c:
            com.apple.android.music.common.F0 r0 = new com.apple.android.music.common.F0
            android.content.Context r3 = r3.getContext()
            r0.<init>(r3, r4)
        L35:
            r3 = 0
            r0.f40451j = r3
            return r0
    }

    public final void I1(int r5) {
            r4 = this;
            i9.a r0 = new i9.a
            boolean r1 = r4.isAddMusicToPlaylistMode()
            r0.<init>()
            r0.f59735e = r1
            r1 = 2131559352(0x7f0d03b8, float:1.8744046E38)
            r0.f59733c = r1
            r1 = 2131559388(0x7f0d03dc, float:1.8744119E38)
            r0.f59734d = r1
            r4.f43802W = r0
            h9.c r0 = new h9.c
            android.content.Context r1 = r4.getContext()
            r2 = 0
            J9.a r3 = r4.getPlaylistSession()
            r0.<init>(r1, r2, r3, r4)
            r4.f43801V = r0
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r4.f43810e0
            int r1 = r1.getPlaybackFilterContentType()
            r0.f59089V = r1
            h9.c r0 = r4.f43801V
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r4.f43810e0
            long r1 = r1.getPlaybackFilterId()
            r0.f59088U = r1
            h9.c r0 = r4.f43801V
            boolean r1 = r4.isDownloadedMusicMode()
            r0.f59090W = r1
            h9.c r0 = r4.f43801V
            boolean r1 = r4.isDownloadedMusicMode()
            r0.f59093Z = r1
            h9.c r0 = r4.f43801V
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r4.f43810e0
            com.apple.android.music.library.model.LibrarySections r1 = r1.getDetailTypeSection()
            r0.f59095b0 = r1
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r4.f43810e0
            java.lang.String r0 = r0.getLibrarySearchAdamId()
            r1 = 1
            if (r0 == 0) goto L73
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L73
            java.lang.String r2 = "0"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L73
            h9.c r0 = r4.f43801V
            boolean r2 = r4.isAddMusicToPlaylistMode()
            r2 = r2 ^ r1
            r0.f59087T = r2
        L73:
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$d r0 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$d
            r4.getContext()
            boolean r2 = r4.isTablet()
            android.content.Context r3 = r4.getContext()
            int r2 = r4.G1(r5, r3, r2)
            r0.<init>(r4, r2)
            com.apple.android.music.library.fragments.v r2 = new com.apple.android.music.library.fragments.v
            r2.<init>(r4, r5)
            r2.f33069c = r1
            r2.f33070d = r1
            r0.f33063n0 = r2
            com.apple.android.music.common.recyclerview.SafeRecyclerView r1 = r4.f43796L
            r1.setLayoutManager(r0)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$e r0 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$e
            r0.<init>(r4)
            r4.f43805Z = r0
            boolean r0 = r4.isAddMusicToPlaylistMode()
            if (r0 == 0) goto Lb3
            h9.c r0 = r4.f43801V
            J9.a r1 = r4.getPlaylistSession()
            if (r1 == 0) goto Laf
            r0.f41695b = r1
            goto Lb8
        Laf:
            r0.getClass()
            goto Lb8
        Lb3:
            h9.c r0 = r4.f43801V
            r0.getClass()
        Lb8:
            h9.c r0 = r4.f43801V
            J9.a r1 = r4.getPlaylistSession()
            if (r1 == 0) goto Lc3
            r0.f41695b = r1
            goto Lc6
        Lc3:
            r0.getClass()
        Lc6:
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r4.f43796L
            com.apple.android.music.library.fragments.x r1 = new com.apple.android.music.library.fragments.x
            r1.<init>(r4)
            r0.g(r1)
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r4.f43796L
            boolean r1 = r4.isTablet()
            android.content.Context r2 = r4.getContext()
            int r5 = r4.G1(r5, r2, r1)
            com.apple.android.music.common.F0 r4 = r4.H1(r5)
            r0.g(r4)
            return
    }

    public final void J1(int r3) {
            r2 = this;
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r2.f43796L
            com.apple.android.music.library.fragments.A r1 = new com.apple.android.music.library.fragments.A
            r2.getContext()
            r1.<init>(r2)
            r0.setLayoutManager(r1)
            i9.b r0 = new i9.b
            r0.<init>()
            r1 = 2131559388(0x7f0d03dc, float:1.8744119E38)
            r0.f59737d = r1
            r2.f43802W = r0
            e9.b r0 = new e9.b
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r2.f43810e0
            boolean r1 = r1.isDisableNonOfflineContent()
            r0.<init>(r1)
            r2.f43805Z = r0
            r0 = 0
            com.apple.android.music.library.fragments.z r0 = r2.F1(r3, r0)
            r1 = 26
            if (r3 == r1) goto L33
            r1 = 27
            if (r3 != r1) goto L36
        L33:
            r3 = 1
            r0.f59092Y = r3
        L36:
            r2.f43801V = r0
            return
    }

    public final void K1(android.content.Context r3) {
            r2 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L3b
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 != 0) goto L13
            goto L3b
        L13:
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r2.f43810e0
            boolean r0 = r0.isFavoritedArtist()
            java.lang.String r1 = "contextualAction"
            if (r0 == 0) goto L2c
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r2.f43810e0
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getDetailPageArtist()
            com.apple.android.music.metrics.b.S(r3, r0, r1)
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r2.f43810e0
            r2.unfavoriteArtist()
            return
        L2c:
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r2.f43810e0
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getDetailPageArtist()
            com.apple.android.music.metrics.b.A(r3, r0, r1)
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r2.f43810e0
            r2.favoriteArtist()
            return
        L3b:
            androidx.fragment.app.t r2 = r2.getActivity()
            com.apple.android.music.common.r.u0(r2)
            return
    }

    public final void L1() {
            r2 = this;
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r2.f43810e0
            r0.onNetworkChange()
            e9.a r0 = r2.f43805Z
            if (r0 == 0) goto L1c
            boolean r1 = r0 instanceof p099e9.b
            if (r1 == 0) goto L1c
            e9.b r0 = (p099e9.b) r0
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r2.f43810e0
            boolean r1 = r1.isDisableNonOfflineContent()
            r0.f57185b = r1
            Z6.d r0 = r2.f43800U
            r0.g()
        L1c:
            q8.s8 r0 = r2.f43820o0
            boolean r2 = r2.canLoadContent()
            r2 = r2 ^ 1
            r0.t0(r2)
            return
    }

    public final void M1() {
            r3 = this;
            boolean r0 = r3.isFragmentFinishing()
            if (r0 != 0) goto L3d
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r3.f43810e0
            if (r0 != 0) goto Lb
            goto L3d
        Lb:
            int r0 = r0.getPageContentType()
            r1 = 1
            if (r0 != r1) goto L3d
            J4.x r0 = r3.getMediaBrowser()
            if (r0 == 0) goto L3d
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$m r1 = r3.f43808c0
            if (r1 != 0) goto L3d
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$m r1 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$m
            r1.<init>(r3)
            r3.f43808c0 = r1
            r0.Y(r1)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$m r1 = r3.f43808c0
            z3.y r2 = r0.i0()
            r1.onMediaMetadataChanged(r2)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$m r3 = r3.f43808c0
            r1 = 4
            int[] r1 = new int[]{r1}
            z3.F$b r1 = com.apple.android.music.player.f1.c(r1)
            r3.onEvents(r0, r1)
        L3d:
            return
    }

    public final boolean N1() {
            r4 = this;
            java.lang.Boolean r0 = p202ja.Y.f60603O
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            goto L2f
        L9:
            ja.Y r0 = p202ja.Y.f60604a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.Y.f60603O     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)
            r0 = r1
            goto L2f
        L17:
            r4 = move-exception
            goto L43
        L19:
            ja.E0 r1 = p202ja.Y.j()     // Catch: java.lang.Throwable -> L17
            O2.e$a<java.lang.Boolean> r2 = p202ja.Y.w     // Catch: java.lang.Throwable -> L17
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L17
            java.lang.Object r1 = r1.d(r2, r3)     // Catch: java.lang.Throwable -> L17
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L17
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L17
            p202ja.Y.f60603O = r1     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)
            r0 = r2
        L2f:
            if (r0 != 0) goto L41
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r4.f43810e0
            int r0 = r0.getPageContentType()
            r1 = 1
            if (r0 != r1) goto L41
            boolean r4 = r4.isTablet()
            if (r4 != 0) goto L41
            return r1
        L41:
            r4 = 0
            return r4
        L43:
            monitor-exit(r0)
            throw r4
    }

    public final void O1() {
            r3 = this;
            J4.x r0 = r3.getMediaBrowser()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$m r1 = r3.f43808c0
            if (r1 == 0) goto L20
            if (r0 == 0) goto L20
            z3.y r2 = r0.i0()
            r1.onMediaMetadataChanged(r2)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$m r3 = r3.f43808c0
            r1 = 4
            int[] r1 = new int[]{r1}
            z3.F$b r1 = com.apple.android.music.player.f1.c(r1)
            r3.onEvents(r0, r1)
            return
        L20:
            r3.M1()
            return
    }

    public final void P1(int r4, p120f9.b r5) {
            r3 = this;
            h9.c r0 = r3.f43801V
            r0.A0(r5)
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r3.f43810e0
            java.lang.String r0 = r0.getLibrarySearchAdamId()
            r1 = 1
            if (r0 == 0) goto L25
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L25
            java.lang.String r2 = "0"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L25
            h9.c r0 = r3.f43801V
            boolean r2 = r3.isAddMusicToPlaylistMode()
            r2 = r2 ^ r1
            r0.f59087T = r2
        L25:
            boolean r0 = r3.isAddMusicToPlaylistMode()
            if (r0 == 0) goto L3d
            Z6.d r0 = r3.f43800U
            r0.f28207h = r1
            h9.c r0 = r3.f43801V
            J9.a r1 = r3.getPlaylistSession()
            if (r1 == 0) goto L3a
            r0.f41695b = r1
            goto L3d
        L3a:
            r0.getClass()
        L3d:
            Z6.d r0 = r3.f43800U
            h9.c r1 = r3.f43801V
            r0.z(r1)
            r3.R1(r4, r5)
            return
    }

    public final void Q1(p120f9.b r2, long r3, java.lang.String r5, int r6) {
            r1 = this;
            h9.c r0 = r1.f43801V
            r0.f59088U = r3
            if (r5 == 0) goto L1c
            boolean r3 = r5.isEmpty()
            if (r3 != 0) goto L1c
            java.lang.String r3 = "0"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L1c
            boolean r3 = r1.isAddMusicToPlaylistMode()
            r3 = r3 ^ 1
            r0.f59087T = r3
        L1c:
            r1.f43801V = r0
            r1.R1(r6, r2)
            return
    }

    public final void R1(int r5, p120f9.b r6) {
            r4 = this;
            r4.E1(r5, r6)
            boolean r5 = r4.isAddMusicToPlaylistMode()
            e9.a r0 = r4.f43805Z
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lf
            r3 = r2
            goto L10
        Lf:
            r3 = r1
        L10:
            r5 = r5 & r3
            if (r5 == 0) goto L22
            boolean r5 = r0 instanceof p099e9.b
            if (r5 == 0) goto L22
            e9.b r0 = (p099e9.b) r0
            com.apple.android.music.model.CollectionItemView r5 = r6.f58030k
            if (r5 == 0) goto L1f
            r5 = r2
            goto L20
        L1f:
            r5 = r1
        L20:
            r0.f57186c = r5
        L22:
            if (r6 == 0) goto L4d
            Z6.d r5 = r4.f43800U
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r4.f43810e0
            com.apple.android.music.library.model.LibrarySections r0 = r0.getDetailTypeSection()
            java.util.Objects.toString(r0)
            int[] r0 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.i.f43837a
            com.apple.android.music.library.LibraryDetailsViewModel r3 = r4.f43810e0
            com.apple.android.music.library.model.LibrarySections r3 = r3.getDetailTypeSection()
            int r3 = r3.ordinal()
            r0 = r0[r3]
            if (r0 == r2) goto L4a
            r3 = 2
            if (r0 == r3) goto L4a
            r3 = 3
            if (r0 == r3) goto L4a
            r3 = 4
            if (r0 == r3) goto L4b
            r2 = r1
            goto L4b
        L4a:
            r2 = -1
        L4b:
            r5.f28209j = r2
        L4d:
            Z6.d r5 = r4.f43800U
            r5.A(r6)
            com.apple.android.music.common.recyclerview.SafeRecyclerView r5 = r4.f43796L
            r5.S()
            Z6.d r5 = r4.f43800U
            e9.a r0 = r4.f43805Z
            r5.l = r0
            r4.O1()
            f8.a r4 = r4.f43804Y
            r4.g(r6, r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
            r2 = this;
            r2.isAdded()
            androidx.fragment.app.t r0 = r2.getActivity()
            r1 = 0
            if (r0 == 0) goto L13
            androidx.fragment.app.t r0 = r2.getActivity()
            android.view.View r0 = r0.getCurrentFocus()
            goto L14
        L13:
            r0 = r1
        L14:
            java.util.Objects.toString(r0)
            super.dismissKeyboard()
            boolean r0 = r2.isAdded()
            if (r0 == 0) goto L35
            androidx.fragment.app.t r0 = r2.getActivity()
            if (r0 == 0) goto L2e
            androidx.fragment.app.t r2 = r2.getActivity()
            android.view.View r1 = r2.getCurrentFocus()
        L2e:
            boolean r2 = r1 instanceof androidx.appcompat.widget.SearchView.SearchAutoComplete
            if (r2 == 0) goto L35
            r1.clearFocus()
        L35:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final int getEditPlaylistSessionTrackCount() {
            r0 = this;
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43810e0
            int r0 = r0.getPlaylistTrackCount()
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final N8.d getMetricImpressionLogger() {
            r0 = this;
            N8.d r0 = r0.f43812g0
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPage() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.getMetricPageType()
            r0.append(r1)
            java.lang.String r1 = "_"
            r0.append(r1)
            java.lang.String r2 = r2.getMetricPageId()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$PageContext r0 = com.apple.android.music.figarometrics.events.Event.PageContext.Library
            java.lang.String r0 = r0.name()
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r2 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r2.f43810e0
            java.lang.String r2 = r2.getPageTitle()
            java.lang.String r1 = "content"
            r0.put(r1, r2)
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r2 = this;
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r2.f43810e0
            boolean r0 = r0.isArtistDetailPage()
            if (r0 == 0) goto Lf
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r2.f43810e0
            java.lang.String r2 = r2.getLibrarySearchAdamId()
            return r2
        Lf:
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r2.f43810e0
            java.lang.String r0 = r0.getMetricPageId()
            if (r0 == 0) goto L1e
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r2.f43810e0
            java.lang.String r2 = r2.getMetricPageId()
            return r2
        L1e:
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r2.f43810e0
            java.lang.String r0 = r0.getLibrarySearchAdamId()
            if (r0 == 0) goto L35
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L35
            java.lang.String r1 = "0"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L35
            return r0
        L35:
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r2.f43810e0
            java.lang.String r2 = r2.getPageTitle()
            return r2
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r1 = this;
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r1.f43810e0
            boolean r0 = r0.isArtistDetailPage()
            if (r0 == 0) goto Lf
            com.apple.android.music.figarometrics.events.Event$PageType r1 = com.apple.android.music.figarometrics.events.Event.PageType.Artist
            java.lang.String r1 = r1.name()
            return r1
        Lf:
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r1.f43810e0
            com.apple.android.music.library.model.LibrarySections r1 = r1.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            if (r1 != r0) goto L20
            com.apple.android.music.figarometrics.events.Event$PageType r1 = com.apple.android.music.figarometrics.events.Event.PageType.SeeAll
            java.lang.String r1 = r1.name()
            return r1
        L20:
            com.apple.android.music.figarometrics.events.Event$PageType r1 = com.apple.android.music.figarometrics.events.Event.PageType.Library
            java.lang.String r1 = r1.name()
            return r1
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getRefUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
            r3 = this;
            android.os.Bundle r0 = r3.getArguments()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L10
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            if (r0 == 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            boolean r3 = super.isAddMusicMode()
            if (r3 == 0) goto L1a
            if (r0 == 0) goto L1a
            return r2
        L1a:
            return r1
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void loadData() {
            r0 = this;
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43810e0
            if (r0 == 0) goto L7
            r0.loadData()
        L7:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(android.os.Bundle r2) {
            r1 = this;
            super.onActivityCreated(r2)
            if (r2 == 0) goto Ld
            java.lang.String r0 = "recycler_state"
            android.os.Parcelable r2 = r2.getParcelable(r0)
            r1.f43806a0 = r2
        Ld:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1) {
            r0 = this;
            r0.loadData()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r5) {
            r4 = this;
            super.onConfigurationChanged(r5)
            android.content.Context r5 = r4.getContext()
            if (r5 == 0) goto Le
            android.content.Context r5 = r4.getContext()
            goto L14
        Le:
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
        L14:
            android.content.Context r0 = r4.getContext()
            com.apple.android.music.common.recyclerview.SafeRecyclerView r1 = r4.f43796L
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r4.f43810e0
            int r2 = r2.getPageContentType()
            boolean r3 = r4.isTablet()
            int r5 = r4.G1(r2, r5, r3)
            com.apple.android.music.utils.f1.l(r0, r1, r5)
            com.apple.android.music.common.recyclerview.SafeRecyclerView r5 = r4.f43796L
            androidx.recyclerview.widget.RecyclerView$n r5 = r5.getLayoutManager()
            boolean r5 = r5 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r5 == 0) goto L69
            com.apple.android.music.library.LibraryDetailsViewModel r5 = r4.f43810e0
            boolean r5 = r5.isShowAlbumsListForContentType()
            if (r5 == 0) goto L58
            com.apple.android.music.common.recyclerview.SafeRecyclerView r5 = r4.f43796L
            androidx.recyclerview.widget.RecyclerView$n r5 = r5.getLayoutManager()
            androidx.recyclerview.widget.GridLayoutManager r5 = (androidx.recyclerview.widget.GridLayoutManager) r5
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r4.f43810e0
            int r0 = r0.getPageContentType()
            com.apple.android.music.library.fragments.v r1 = new com.apple.android.music.library.fragments.v
            r1.<init>(r4, r0)
            r4 = 1
            r1.f33069c = r4
            r1.f33070d = r4
            r5.f33063n0 = r1
            return
        L58:
            com.apple.android.music.common.recyclerview.SafeRecyclerView r5 = r4.f43796L
            androidx.recyclerview.widget.RecyclerView$n r5 = r5.getLayoutManager()
            androidx.recyclerview.widget.GridLayoutManager r5 = (androidx.recyclerview.widget.GridLayoutManager) r5
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r4.f43810e0
            int r0 = r0.getPageContentType()
            r4.D1(r5, r0)
        L69:
            return
    }

    @Override // com.apple.android.music.library.fragments.g0, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            N8.d r6 = new N8.d
            r6.<init>()
            r5.f43812g0 = r6
            androidx.fragment.app.t r6 = r5.requireActivity()
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r6, r0)
            androidx.lifecycle.f0 r0 = r6.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r6.getDefaultViewModelProviderFactory()
            s3.a r6 = r6.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "factory"
            u3.d r6 = C3.C0993k.c(r1, r2, r0, r1, r6)
            java.lang.Class<com.apple.android.music.common.banner.ActionBannerViewModel> r0 = com.apple.android.music.common.banner.ActionBannerViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            java.lang.String r2 = "Local and anonymous classes can not be ViewModels"
            if (r1 == 0) goto L8b
            java.lang.String r3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r3.concat(r1)
            androidx.lifecycle.b0 r6 = r6.a(r1, r0)
            com.apple.android.music.common.banner.ActionBannerViewModel r6 = (com.apple.android.music.common.banner.ActionBannerViewModel) r6
            r5.f43811f0 = r6
            ic.a r6 = new ic.a
            androidx.fragment.app.t r0 = r5.getActivity()
            r6.<init>(r0)
            androidx.lifecycle.f0 r0 = r5.getViewModelStore()
            s3.a r1 = r5.getDefaultViewModelCreationExtras()
            java.lang.String r4 = "store"
            kotlin.jvm.internal.l.g(r0, r4)
            java.lang.String r4 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r1, r4)
            u3.d r4 = new u3.d
            r4.<init>(r0, r6, r1)
            java.lang.Class<com.apple.android.music.library.LibraryDetailsViewModel> r6 = com.apple.android.music.library.LibraryDetailsViewModel.class
            vi.d r6 = p287ni.a.k(r6)
            java.lang.String r0 = r6.h()
            if (r0 == 0) goto L85
            java.lang.String r0 = r3.concat(r0)
            androidx.lifecycle.b0 r6 = r4.a(r0, r6)
            com.apple.android.music.library.LibraryDetailsViewModel r6 = (com.apple.android.music.library.LibraryDetailsViewModel) r6
            r5.f43810e0 = r6
            android.os.Bundle r6 = r5.getArguments()
            if (r6 == 0) goto L84
            com.apple.android.music.library.LibraryDetailsViewModel r5 = r5.f43810e0
            r5.init(r6)
        L84:
            return
        L85:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r2)
            throw r5
        L8b:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>(r2)
            throw r5
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreateOptionsMenu(android.view.Menu r3, android.view.MenuInflater r4) {
            r2 = this;
            super.onCreateOptionsMenu(r3, r4)
            com.apple.android.music.library.LibraryDetailsViewModel r4 = r2.f43810e0
            com.apple.android.music.library.model.LibrarySections r4 = r4.getLibrarySectionToShowAlbumSubSection()
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            if (r4 != r0) goto L25
            r4 = 2131362777(0x7f0a03d9, float:1.8345344E38)
            android.view.MenuItem r4 = r3.findItem(r4)
            if (r4 == 0) goto L25
            android.view.View r4 = r4.getActionView()
            if (r4 == 0) goto L25
            com.apple.android.music.common.activity.k r0 = new com.apple.android.music.common.activity.k
            r1 = 2
            r0.<init>(r2, r1)
            r4.setOnClickListener(r0)
        L25:
            r4 = 2131361921(0x7f0a0081, float:1.8343608E38)
            android.view.MenuItem r3 = r3.findItem(r4)
            r4 = 8
            if (r3 == 0) goto L57
            android.view.View r3 = r3.getActionView()
            boolean r0 = r2.N1()
            if (r0 == 0) goto L45
            if (r3 == 0) goto L4c
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$g r4 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$g
            r4.<init>(r2, r3)
            p468x2.N.a(r3, r4)
            goto L4c
        L45:
            android.view.View r0 = r2.f43815j0
            if (r0 == 0) goto L4c
            r0.setVisibility(r4)
        L4c:
            if (r3 == 0) goto L5e
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$h r4 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$h
            r4.<init>(r2)
            r3.setOnClickListener(r4)
            return
        L57:
            android.view.View r2 = r2.f43815j0
            if (r2 == 0) goto L5e
            r2.setVisibility(r4)
        L5e:
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r11, android.view.ViewGroup r12, android.os.Bundle r13) {
            r10 = this;
            r0 = 0
            r1 = 1
            r2 = 2
            super.onCreateView(r11, r12, r13)
            if (r13 == 0) goto L10
            java.lang.String r3 = "recycler_state"
            android.os.Parcelable r13 = r13.getParcelable(r3)
            r10.f43806a0 = r13
        L10:
            q8.W2 r13 = androidx.databinding.g.f30585b
            r3 = 2131559413(0x7f0d03f5, float:1.874417E38)
            androidx.databinding.ViewDataBinding r11 = androidx.databinding.g.d(r11, r3, r12, r0, r13)
            q8.s8 r11 = (p338q8.AbstractC6111s8) r11
            r10.f43820o0 = r11
            android.view.View r11 = r11.f30564d
            android.os.Bundle r12 = r10.getArguments()
            if (r12 == 0) goto L2d
            java.lang.String r13 = "intent_key_fragments_to_pop"
            int r12 = r12.getInt(r13, r0)
            r10.numOfFragmentsToPop = r12
        L2d:
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            r12.getSectionToDetail()
            q8.s8 r12 = r10.f43820o0
            q8.A2 r13 = r12.f73443d0
            com.apple.android.music.common.recyclerview.SafeRecyclerView r13 = r13.f69532b0
            r10.f43796L = r13
            com.google.android.material.appbar.AppBarLayout r12 = r12.f73437X
            r10.f43813h0 = r12
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            int r12 = r12.getSectionToDetail()
            r13 = 33
            r3 = 26
            if (r12 == r13) goto L63
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            int r12 = r12.getSectionToDetail()
            if (r12 == r3) goto L63
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            com.apple.android.music.library.model.LibrarySections r12 = r12.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r12 == r4) goto L63
            com.apple.android.music.common.recyclerview.SafeRecyclerView r12 = r10.f43796L
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$f r4 = r10.f43824s0
            r12.j(r4)
        L63:
            com.apple.android.music.common.recyclerview.SafeRecyclerView r12 = r10.f43796L
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$k r4 = r10.f43826u0
            r12.i(r4)
            q8.s8 r12 = r10.f43820o0
            q8.A2 r12 = r12.f73443d0
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r12 = r12.f69533c0
            r10.f43803X = r12
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$a r4 = r10.f43821p0
            r12.setOnRefreshListener(r4)
            q8.s8 r12 = r10.f43820o0
            q8.A2 r4 = r12.f73443d0
            com.apple.android.music.library.FastScroller r5 = r4.f69531a0
            r10.f43797M = r5
            android.view.View r4 = r4.f69529Y
            r10.f45379h = r4
            q8.T0 r12 = r12.f73446g0
            android.view.View r12 = r12.f30564d
            r10.f43815j0 = r12
            boolean r12 = r10.N1()
            r4 = 8
            if (r12 == 0) goto Lac
            q8.s8 r12 = r10.f43820o0
            q8.T0 r12 = r12.f73446g0
            com.apple.android.music.library.fragments.C r5 = new com.apple.android.music.library.fragments.C
            r5.<init>(r10)
            r12.addOnPropertyChangedCallback(r5)
            q8.s8 r12 = r10.f43820o0
            q8.T0 r12 = r12.f73446g0
            android.widget.ImageView r12 = r12.f71145Y
            com.apple.android.music.library.fragments.D r5 = new com.apple.android.music.library.fragments.D
            r5.<init>(r10)
            r12.setOnClickListener(r5)
            goto Lb3
        Lac:
            q8.s8 r12 = r10.f43820o0
            androidx.constraintlayout.widget.ConstraintLayout r12 = r12.f73440a0
            r12.setVisibility(r4)
        Lb3:
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            boolean r12 = r12.isArtistDetailPage()
            r5 = 2131166503(0x7f070527, float:1.7947253E38)
            if (r12 == 0) goto L143
            android.os.Bundle r12 = r10.getArguments()
            if (r12 == 0) goto Le1
            android.os.Bundle r12 = r10.getArguments()
            boolean r12 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r12)
            if (r12 == 0) goto Le1
            q8.s8 r12 = r10.f43820o0
            q8.u8 r12 = r12.f73439Z
            android.content.res.Resources r6 = r10.getResources()
            float r5 = r6.getDimension(r5)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r12.o0(r5)
        Le1:
            q8.s8 r12 = r10.f43820o0
            q8.u8 r5 = r12.f73439Z
            android.widget.RelativeLayout r6 = r5.f73630Z
            r10.f45380j = r6
            com.apple.android.music.common.views.CustomSearchView r5 = r5.f73629Y
            r10.f43814i0 = r5
            q8.u8 r12 = r12.f73445f0
            android.widget.RelativeLayout r12 = r12.f73630Z
            r12.setVisibility(r4)
            q8.s8 r12 = r10.f43820o0
            com.apple.android.music.common.views.CustomTextView r12 = r12.f73448i0
            android.view.ViewGroup$LayoutParams r12 = r12.getLayoutParams()
            androidx.appcompat.widget.LinearLayoutCompat$a r12 = (androidx.appcompat.widget.LinearLayoutCompat.a) r12
            int r5 = com.apple.android.music.utils.f1.f51264a
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2131165651(0x7f0701d3, float:1.7945525E38)
            float r5 = r5.getDimension(r6)
            int r5 = (int) r5
            r12.topMargin = r5
            q8.s8 r5 = r10.f43820o0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f73448i0
            r5.setLayoutParams(r12)
            q8.s8 r12 = r10.f43820o0
            q8.u8 r12 = r12.f73445f0
            android.view.View r12 = r12.f30564d
            android.view.ViewGroup$LayoutParams r12 = r12.getLayoutParams()
            androidx.appcompat.widget.LinearLayoutCompat$a r12 = (androidx.appcompat.widget.LinearLayoutCompat.a) r12
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2131165650(0x7f0701d2, float:1.7945523E38)
            float r5 = r5.getDimension(r6)
            int r5 = (int) r5
            r12.bottomMargin = r5
            q8.s8 r5 = r10.f43820o0
            q8.u8 r5 = r5.f73445f0
            android.view.View r5 = r5.f30564d
            r5.setLayoutParams(r12)
            goto L172
        L143:
            android.os.Bundle r12 = r10.getArguments()
            if (r12 == 0) goto L166
            android.os.Bundle r12 = r10.getArguments()
            boolean r12 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r12)
            if (r12 == 0) goto L166
            q8.s8 r12 = r10.f43820o0
            q8.u8 r12 = r12.f73445f0
            android.content.res.Resources r6 = r10.getResources()
            float r5 = r6.getDimension(r5)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r12.o0(r5)
        L166:
            q8.s8 r12 = r10.f43820o0
            q8.u8 r12 = r12.f73445f0
            android.widget.RelativeLayout r5 = r12.f73630Z
            r10.f45380j = r5
            com.apple.android.music.common.views.CustomSearchView r12 = r12.f73629Y
            r10.f43814i0 = r12
        L172:
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            boolean r12 = r12.isArtistDetailPage()
            if (r12 == 0) goto L1a1
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            java.lang.String r12 = r12.getArtworkUrl()
            if (r12 == 0) goto L1b2
            q8.s8 r12 = r10.f43820o0
            com.apple.android.music.library.LibraryDetailsViewModel r5 = r10.f43810e0
            java.lang.String r5 = r5.getArtworkUrl()
            r12.p0(r5)
            q8.s8 r12 = r10.f43820o0
            com.apple.android.music.library.LibraryDetailsViewModel r5 = r10.f43810e0
            int r5 = r5.getArtworkBgColor()
            r12.q0(r5)
            q8.s8 r12 = r10.f43820o0
            r5 = 2131232645(0x7f080785, float:1.8081405E38)
            r12.o0(r5)
            goto L1b2
        L1a1:
            q8.s8 r12 = r10.f43820o0
            com.apple.android.music.common.CustomImageView r12 = r12.f73438Y
            int r12 = r12.getVisibility()
            if (r12 == r4) goto L1b2
            q8.s8 r12 = r10.f43820o0
            com.apple.android.music.common.CustomImageView r12 = r12.f73438Y
            r12.setVisibility(r4)
        L1b2:
            boolean r12 = r10.isTablet()
            if (r12 == 0) goto L1ee
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            boolean r12 = r12.isTopLibrarySection()
            if (r12 == 0) goto L1df
            boolean r12 = r10.isDownloadedMusicMode()
            if (r12 != 0) goto L1df
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            java.lang.String r12 = r12.getPageTitle()
            if (r12 == 0) goto L1df
            com.apple.android.music.common.MainActivityViewModel r12 = r10.getMainViewModel()
            androidx.lifecycle.MutableLiveData r12 = r12.getLibraryTabName()
            com.apple.android.music.library.LibraryDetailsViewModel r5 = r10.f43810e0
            java.lang.String r5 = r5.getPageTitle()
            com.apple.android.music.utils.ExtensionsKt.x(r12, r5)
        L1df:
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            boolean r12 = r12.isTopLibrarySection()
            if (r12 == 0) goto L1ee
            q8.s8 r12 = r10.f43820o0
            com.apple.android.music.common.views.CustomTextView r12 = r12.f73448i0
            r12.setVisibility(r4)
        L1ee:
            q8.s8 r12 = r10.f43820o0
            com.apple.android.music.common.views.CustomTextView r12 = r12.f73448i0
            com.apple.android.music.library.LibraryDetailsViewModel r5 = r10.f43810e0
            java.lang.String r5 = r5.getPageTitle()
            r12.setText(r5)
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            boolean r12 = r12.isArtistDetailPage()
            if (r12 == 0) goto L22e
            q8.s8 r12 = r10.f43820o0
            com.apple.android.music.common.views.CustomTextView r12 = r12.f73448i0
            r12.setGravity(r1)
            q8.s8 r12 = r10.f43820o0
            com.apple.android.music.common.views.CustomTextView r12 = r12.f73448i0
            com.apple.android.music.library.fragments.u r5 = new com.apple.android.music.library.fragments.u
            r5.<init>(r10)
            p468x2.N.a(r12, r5)
            q8.s8 r12 = r10.f43820o0
            com.apple.android.music.common.views.CustomTextView r12 = r12.f73448i0
            com.apple.android.music.collection.fragment.b r5 = new com.apple.android.music.collection.fragment.b
            r5.<init>(r10, r1)
            r12.setOnClickListener(r5)
            q8.s8 r12 = r10.f43820o0
            com.apple.android.music.common.CustomImageView r12 = r12.f73438Y
            com.apple.android.music.collection.fragment.c r5 = new com.apple.android.music.collection.fragment.c
            r5.<init>(r10, r1)
            r12.setOnClickListener(r5)
        L22e:
            q8.s8 r12 = r10.f43820o0
            q8.u8 r5 = r12.f73439Z
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f73628X
            r10.f43816k0 = r5
            q8.A2 r12 = r12.f73443d0
            q8.l8 r12 = r12.f69528X
            android.widget.LinearLayout r5 = r12.f72872Y
            r10.f43817l0 = r5
            q8.n8 r5 = r12.f72873Z
            android.widget.LinearLayout r5 = r5.f73047X
            com.apple.android.music.library.LibraryDetailsViewModel r6 = r10.f43810e0
            java.lang.String r6 = r6.getPageTitle()
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r7 = 2132018645(0x7f1405d5, float:1.9675603E38)
            java.lang.String r6 = r10.getString(r7, r6)
            com.apple.android.music.common.views.CustomTextView r12 = r12.f72871X
            r12.setText(r6)
            com.apple.android.music.library.fragments.q r12 = new com.apple.android.music.library.fragments.q
            r12.<init>(r10)
            r5.setOnClickListener(r12)
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            boolean r12 = r12.isArtistDetailPage()
            if (r12 != 0) goto L292
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            boolean r12 = r12.isComposerDetailPage()
            if (r12 != 0) goto L292
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            int r12 = r12.getSectionToDetail()
            if (r12 != r3) goto L279
            goto L292
        L279:
            q8.s8 r12 = r10.f43820o0
            int r5 = com.apple.android.music.utils.f1.f51264a
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2131166150(0x7f0703c6, float:1.7946537E38)
            float r5 = r5.getDimension(r6)
            r12.s0(r5)
            goto L29d
        L292:
            android.widget.RelativeLayout r12 = r10.f45380j
            r12.setVisibility(r4)
            q8.s8 r12 = r10.f43820o0
            r5 = 0
            r12.s0(r5)
        L29d:
            q8.s8 r12 = r10.f43820o0
            boolean r5 = r10.canLoadContent()
            r5 = r5 ^ r1
            r12.t0(r5)
            android.view.View r12 = r10.f45379h
            r5 = 2131362672(0x7f0a0370, float:1.8345131E38)
            android.view.View r12 = r12.findViewById(r5)
            com.apple.android.music.common.views.CustomTextButton r12 = (com.apple.android.music.common.views.CustomTextButton) r12
            android.view.View r5 = r10.f45379h
            r6 = 2131362675(0x7f0a0373, float:1.8345137E38)
            android.view.View r5 = r5.findViewById(r6)
            android.widget.TextView r5 = (android.widget.TextView) r5
            android.view.View r6 = r10.f45379h
            r7 = 2131362673(0x7f0a0371, float:1.8345133E38)
            android.view.View r6 = r6.findViewById(r7)
            android.widget.TextView r6 = (android.widget.TextView) r6
            com.apple.android.music.library.LibraryDetailsViewModel r7 = r10.f43810e0
            com.apple.android.music.library.model.LibrarySections r7 = r7.getDetailTypeSection()
            java.util.Objects.toString(r7)
            com.apple.android.music.library.LibraryDetailsViewModel r7 = r10.f43810e0
            com.apple.android.music.library.model.LibrarySections r7 = r7.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r8 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            if (r7 != r8) goto L340
            q8.s8 r7 = r10.f43820o0
            q8.A2 r7 = r7.f73443d0
            com.apple.android.music.common.views.Loader r7 = r7.f69534d0
            r10.f43809d0 = r7
            r7.setIsIndeterminate(r1)
            com.apple.android.music.library.LibraryDetailsViewModel r7 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r7 = r7.getPlaylistLoaderTextLiveData()
            androidx.lifecycle.C r8 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$6 r9 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$6
            r9.<init>(r10)
            r7.observe(r8, r9)
            com.apple.android.music.library.LibraryDetailsViewModel r7 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r7 = r7.getPlaylistsLoaderVisibleLiveData()
            androidx.lifecycle.C r8 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.s r9 = new com.apple.android.music.library.fragments.s
            r9.<init>(r10, r0)
            r7.observe(r8, r9)
            com.apple.android.music.library.LibraryDetailsViewModel r7 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r7 = r7.getPlaylistLoaderTextLiveData()
            androidx.lifecycle.C r8 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$7 r9 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$7
            r9.<init>(r10)
            r7.observe(r8, r9)
            com.apple.android.music.library.LibraryDetailsViewModel r7 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r7 = r7.getPlaylistLoaderLiveData()
            androidx.lifecycle.C r8 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$8 r9 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$8
            r9.<init>(r10)
            r7.observe(r8, r9)
            com.apple.android.music.library.LibraryDetailsViewModel r7 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r7 = r7.getDismissFragmentLiveData()
            androidx.lifecycle.C r8 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.t r9 = new com.apple.android.music.library.fragments.t
            r9.<init>(r10)
            r7.observe(r8, r9)
        L340:
            boolean r7 = r10.isTablet()
            if (r7 == 0) goto L36c
            java.lang.StringBuffer r7 = new java.lang.StringBuffer
            java.lang.String r8 = "library / "
            r7.<init>(r8)
            boolean r8 = r10.isDownloadedMusicMode()
            if (r8 == 0) goto L358
            java.lang.String r8 = "downloaded_music / "
            r7.append(r8)
        L358:
            com.apple.android.music.library.LibraryDetailsViewModel r8 = r10.f43810e0
            com.apple.android.music.library.model.LibrarySections r8 = r8.getDetailTypeSection()
            java.lang.String r8 = r8.getPlayActivityFeatureName()
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r10.setPlayActivityFeatureName(r7)
        L36c:
            android.view.ViewGroup$LayoutParams r7 = r12.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r7 = (android.widget.LinearLayout.LayoutParams) r7
            androidx.fragment.app.t r8 = r10.getActivity()
            java.text.DateFormat r9 = p338q8.G0.f69971a
            boolean r9 = com.apple.android.music.utils.f1.j(r8)
            if (r9 == 0) goto L38c
            android.content.res.Resources r8 = r8.getResources()
            android.util.DisplayMetrics r8 = r8.getDisplayMetrics()
            int r8 = r8.widthPixels
            int r8 = r8 / 4
        L38a:
            float r8 = (float) r8
            goto L398
        L38c:
            android.content.res.Resources r8 = r8.getResources()
            r9 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r8 = r8.getDimensionPixelSize(r9)
            goto L38a
        L398:
            int r8 = (int) r8
            r7.setMarginStart(r8)
            int r8 = r7.getMarginStart()
            r7.setMarginEnd(r8)
            r12.setLayoutParams(r7)
            r7 = 2132019076(0x7f140784, float:1.9676477E38)
            java.lang.String r7 = r10.getString(r7)
            r12.setText(r7)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$l r7 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$l
            r7.<init>(r10, r12)
            r12.setOnClickListener(r7)
            com.apple.android.music.library.LibraryDetailsViewModel r7 = r10.f43810e0
            int r7 = r7.getPageContentType()
            com.apple.android.music.library.LibraryDetailsViewModel r8 = r10.f43810e0
            boolean r8 = r8.isShowAlbumsListForContentType()
            r9 = 27
            if (r8 == 0) goto L3fe
            com.apple.android.music.library.FastScroller r7 = r10.f43797M
            r7.setVisibility(r4)
            com.apple.android.music.library.LibraryDetailsViewModel r7 = r10.f43810e0
            int r7 = r7.getSectionToDetail()
            r8 = 6
            if (r7 == r8) goto L3f3
            if (r7 == r3) goto L3e9
            if (r7 == r13) goto L3df
            r10.I1(r7)
            goto L4a8
        L3df:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            r13.getPageTitle()
            r10.J1(r3)
            goto L4a8
        L3e9:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            r13.getPageTitle()
            r10.J1(r9)
            goto L4a8
        L3f3:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            int r13 = r13.getSectionToDetail()
            r10.I1(r13)
            goto L4a8
        L3fe:
            if (r7 == r3) goto L49e
            if (r7 == r9) goto L493
            switch(r7) {
                case 1: goto L488;
                case 2: goto L473;
                case 3: goto L468;
                case 4: goto L441;
                case 5: goto L436;
                case 6: goto L41f;
                case 7: goto L413;
                case 8: goto L407;
                default: goto L405;
            }
        L405:
            goto L4a8
        L407:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            java.lang.String r3 = "Genres"
            r13.setMetricPageId(r3)
            r10.C1(r7)
            goto L4a8
        L413:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            java.lang.String r3 = "Composers"
            r13.setMetricPageId(r3)
            r10.C1(r7)
            goto L4a8
        L41f:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            java.lang.String r3 = "Artists"
            r13.setMetricPageId(r3)
            boolean r13 = r10.isTablet()
            if (r13 == 0) goto L431
            r10.B1(r7)
            goto L4a8
        L431:
            r10.C1(r7)
            goto L4a8
        L436:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            java.lang.String r3 = "Compilations"
            r13.setMetricPageId(r3)
            r10.B1(r7)
            goto L4a8
        L441:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            com.apple.android.music.library.model.LibrarySections r13 = r13.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r13 != r3) goto L453
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            java.lang.String r3 = "MadeForYou"
            r13.setMetricPageId(r3)
            goto L45a
        L453:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            java.lang.String r3 = "LibraryPlaylistsMain"
            r13.setMetricPageId(r3)
        L45a:
            boolean r13 = r10.isTablet()
            if (r13 == 0) goto L464
            r10.B1(r7)
            goto L4a8
        L464:
            r10.C1(r7)
            goto L4a8
        L468:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            java.lang.String r3 = "Albums"
            r13.setMetricPageId(r3)
            r10.B1(r7)
            goto L4a8
        L473:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            java.lang.String r3 = "Videos"
            r13.setMetricPageId(r3)
            boolean r13 = r10.isAddMusicToPlaylistMode()
            if (r13 == 0) goto L484
            r10.C1(r7)
            goto L4a8
        L484:
            r10.B1(r7)
            goto L4a8
        L488:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            java.lang.String r3 = "Songs"
            r13.setMetricPageId(r3)
            r10.C1(r7)
            goto L4a8
        L493:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            java.lang.String r3 = "TV Episodes"
            r13.setMetricPageId(r3)
            r10.C1(r7)
            goto L4a8
        L49e:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            java.lang.String r3 = "TV Seasons"
            r13.setMetricPageId(r3)
            r10.C1(r7)
        L4a8:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            int r13 = r13.getPageContentType()
            com.apple.android.music.common.x r3 = r10.f43802W
            r7 = 0
            h9.c r13 = r10.E1(r13, r7)
            Z6.d r8 = new Z6.d
            android.content.Context r9 = r10.getContext()
            r8.<init>(r9, r7, r3, r7)
            r10.f43800U = r8
            N8.d r3 = r10.f43812g0
            r8.f28211m = r3
            e9.a r3 = r10.f43805Z
            if (r3 == 0) goto L4cb
            r8.l = r3
            goto L4d6
        L4cb:
            e9.a r3 = new e9.a
            r3.<init>()
            r10.f43805Z = r3
            Z6.d r8 = r10.f43800U
            r8.l = r3
        L4d6:
            Z6.d r3 = r10.f43800U
            r3.z(r13)
            Z6.d r3 = r10.f43800U
            boolean r8 = r10.isAddMusicToPlaylistMode()
            r3.f28207h = r8
            Z6.d r3 = r10.f43800U
            com.apple.android.music.library.LibraryDetailsViewModel r8 = r10.f43810e0
            com.apple.android.music.library.model.LibrarySections r8 = r8.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r9 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r8 != r9) goto L4f1
            r8 = r1
            goto L4f2
        L4f1:
            r8 = r0
        L4f2:
            r3.f28208i = r8
            com.apple.android.music.common.recyclerview.SafeRecyclerView r3 = r10.f43796L
            Z6.d r8 = r10.f43800U
            r3.setAdapter(r8)
            com.apple.android.music.library.FastScroller r3 = r10.f43797M
            com.apple.android.music.common.recyclerview.SafeRecyclerView r8 = r10.f43796L
            com.apple.android.music.library.FastScroller$d r9 = new com.apple.android.music.library.FastScroller$d
            r9.<init>(r8, r3)
            int r8 = r3.getHeight()
            if (r8 == 0) goto L510
            int r8 = r3.getHeight()
            r9.f43658c = r8
        L510:
            r3.setScrollListener(r9)
            com.apple.android.music.library.FastScroller r3 = r10.f43797M
            r3.setEnabled(r0)
            com.apple.android.music.library.FastScroller r0 = r10.f43797M
            r0.setVisibility(r4)
            Ia.f r0 = new Ia.f
            r0.<init>()
            r10.f43798Q = r0
            f8.a r0 = new f8.a
            Z6.d r3 = r10.f43800U
            com.apple.android.music.common.recyclerview.SafeRecyclerView r4 = r10.f43796L
            androidx.recyclerview.widget.RecyclerView$n r4 = r4.getLayoutManager()
            r0.<init>(r3, r4, r13)
            r10.f43804Y = r0
            boolean r13 = r10.isAddMusicToPlaylistMode()
            if (r13 == 0) goto L53f
            f8.a r13 = r10.f43804Y
            Z6.d r13 = r13.f57999c
            r13.f28207h = r1
        L53f:
            r10.O1()
            boolean r13 = r10.isAddMusicToPlaylistMode()
            if (r13 != 0) goto L566
            com.apple.android.music.common.recyclerview.SafeRecyclerView r13 = r10.f43796L
            androidx.recyclerview.widget.RecyclerView$n r13 = r13.getLayoutManager()
            boolean r13 = r13 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r13 != 0) goto L566
            Ia.f r13 = r10.f43798Q
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r10.f43796L
            r13.getClass()
            androidx.recyclerview.widget.p r1 = new androidx.recyclerview.widget.p
            Ia.e r3 = new Ia.e
            r3.<init>(r13, r10)
            r1.<init>(r3)
            r1.i(r0)
        L566:
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r13 = r13.getPlaylistErrorButtonLabelLiveData()
            androidx.lifecycle.C r0 = r10.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.b r1 = new com.apple.android.music.collection.mediaapi.fragment.b
            r1.<init>(r12, r2)
            r13.observe(r0, r1)
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r13 = r13.getArtistWithNoContentLiveData()
            androidx.lifecycle.C r0 = r10.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.c r1 = new com.apple.android.music.collection.mediaapi.fragment.c
            r1.<init>(r10, r2)
            r13.observe(r0, r1)
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r13 = r13.getLibraryResponse()
            androidx.lifecycle.C r0 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$10 r1 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$10
            r1.<init>(r10)
            r13.observe(r0, r1)
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r13 = r13.getFastScrollerVisibleLiveData()
            androidx.lifecycle.C r0 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$11 r1 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$11
            r1.<init>(r10)
            r13.observe(r0, r1)
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r13 = r13.isRefreshingLiveData()
            androidx.lifecycle.C r0 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$12 r1 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$12
            r1.<init>(r10)
            r13.observe(r0, r1)
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r13 = r13.getRefreshLayoutEnabledLiveData()
            androidx.lifecycle.C r0 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$13 r1 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$13
            r1.<init>(r10)
            r13.observe(r0, r1)
            com.apple.android.music.library.LibraryDetailsViewModel r13 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r13 = r13.getErrorPageButtonVisible()
            androidx.lifecycle.C r0 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$14 r1 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$14
            r1.<init>(r10, r12)
            r13.observe(r0, r1)
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r12 = r12.getErrorTitleLiveData()
            androidx.lifecycle.C r13 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$15 r0 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$15
            r0.<init>(r10, r5)
            r12.observe(r13, r0)
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r12 = r12.getErrorDescriptionLiveData()
            androidx.lifecycle.C r13 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$16 r0 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$16
            r0.<init>(r10, r6)
            r12.observe(r13, r0)
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r12 = r12.isErrorLayoutVisibleLiveData()
            androidx.lifecycle.C r13 = r10.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$17 r0 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$17
            r0.<init>(r10)
            r12.observe(r13, r0)
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r12 = r12.getInvalidateOptionMenuLiveData()
            androidx.lifecycle.C r13 = r10.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.d r0 = new com.apple.android.music.collection.mediaapi.fragment.d
            r0.<init>(r10, r2)
            r12.observe(r13, r0)
            com.apple.android.music.library.LibraryDetailsViewModel r12 = r10.f43810e0
            androidx.lifecycle.MutableLiveData r12 = r12.getDisableArtistDetailPageHeaderLiveData()
            androidx.lifecycle.C r13 = r10.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.e r0 = new com.apple.android.music.collection.mediaapi.fragment.e
            r0.<init>(r10, r2)
            r12.observe(r13, r0)
            boolean r12 = r10.isMetricEnabled()
            if (r12 == 0) goto L649
            com.apple.android.music.metrics.b r12 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.metrics.c.i(r10, r7)
        L649:
            return r11
    }

    @Override // com.apple.android.music.library.fragments.g0, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            Hh.i r0 = r1.f43818m0
            if (r0 == 0) goto L12
            boolean r0 = r0.e()
            if (r0 != 0) goto L12
            Hh.i r0 = r1.f43818m0
            r0.getClass()
            Eh.b.a(r0)
        L12:
            r0 = 0
            r1.f43812g0 = r0
            r1.f43811f0 = r0
            r1.f43810e0 = r0
            super.onDestroy()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r3.f43796L
            if (r0 == 0) goto L19
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            if (r0 == 0) goto L19
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r3.f43796L
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            android.os.Parcelable r0 = r0.w0()
            r3.f43807b0 = r0
            r0 = 1
            r3.f43799T = r0
        L19:
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r3.f43803X
            r1 = 0
            if (r0 == 0) goto L21
            r0.setOnRefreshListener(r1)
        L21:
            com.apple.android.music.library.FastScroller r0 = r3.f43797M
            if (r0 == 0) goto L34
            com.apple.android.music.common.recyclerview.SafeRecyclerView r2 = r3.f43796L
            if (r2 == 0) goto L34
            com.apple.android.music.library.FastScroller$d r0 = r0.getScrollListener()
            if (r0 == 0) goto L34
            com.apple.android.music.common.recyclerview.SafeRecyclerView r2 = r3.f43796L
            r2.l0(r0)
        L34:
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r3.f43796L
            if (r0 == 0) goto L44
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$f r2 = r3.f43824s0
            r0.l0(r2)
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r3.f43796L
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$k r2 = r3.f43826u0
            r0.k0(r2)
        L44:
            q8.s8 r0 = r3.f43820o0
            if (r0 == 0) goto L4b
            r0.k0()
        L4b:
            Z6.d r0 = r3.f43800U
            if (r0 == 0) goto L59
            r0.f28212n = r1
            r0.f28203d = r1
            r0.f28210k = r1
            r0.f28204e = r1
            r0.f28205f = r1
        L59:
            h9.c r0 = r3.f43801V
            if (r0 == 0) goto L61
            r0.f41694a = r1
            r0.f59095b0 = r1
        L61:
            f8.a r0 = r3.f43804Y
            if (r0 == 0) goto L6b
            r0.f57997a = r1
            r0.f57998b = r1
            r0.f57999c = r1
        L6b:
            Ia.f r0 = r3.f43798Q
            if (r0 == 0) goto L71
            r0.f7565a = r1
        L71:
            r3.f43820o0 = r1
            r3.f43796L = r1
            r3.f43803X = r1
            r3.f43797M = r1
            r3.f45379h = r1
            r3.f43815j0 = r1
            r3.f43809d0 = r1
            r3.f43798Q = r1
            r3.f43800U = r1
            r3.f43801V = r1
            r3.f43802W = r1
            r3.f43804Y = r1
            r3.f43805Z = r1
            r3.f43814i0 = r1
            r3.f43816k0 = r1
            r3.f43817l0 = r1
            r3.f43813h0 = r1
            r3.f45380j = r1
            super.onDestroyView()
            return
    }

    public void onEventMainThread(com.apple.android.music.common.event.MediaControllerReadyEvent r1) {
            r0 = this;
            r0.M1()
            return
    }

    @Override // com.apple.android.music.library.fragments.g0, androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r6) {
            r5 = this;
            int r0 = r6.getItemId()
            r1 = 2131363899(0x7f0a083b, float:1.834762E38)
            r2 = 1
            if (r0 != r1) goto L2a
            com.apple.android.music.library2.LibraryViewModel r6 = r5.getLibraryViewModel()
            android.content.Context r0 = r5.getContext()
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r5.f43810e0
            long r3 = r1.getParentPidForNewPlaylists()
            r6.createNewPlaylist(r0, r3)
            android.content.Context r5 = r5.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            java.lang.String r1 = "NewPlaylist"
            r3 = 0
            com.apple.android.music.metrics.b.v(r5, r6, r0, r1, r3)
            return r2
        L2a:
            int r0 = r6.getItemId()
            r1 = 2131362777(0x7f0a03d9, float:1.8345344E38)
            if (r0 != r1) goto L3b
            android.content.Context r6 = r5.requireContext()
            r5.K1(r6)
            return r2
        L3b:
            boolean r5 = super.onOptionsItemSelected(r6)
            return r5
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r1 = this;
            super.onPause()
            r1.dismissKeyboard()
            boolean r0 = r1.isTablet()
            if (r0 == 0) goto L10
            r0 = 0
            r1.setHasOptionsMenu(r0)
        L10:
            return
    }

    @Override // com.apple.android.music.library.fragments.g0, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(android.view.Menu r6) {
            r5 = this;
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r5.f43810e0
            com.apple.android.music.library.model.LibrarySections r0 = r0.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            r2 = 1
            if (r0 != r1) goto L17
            r0 = 2131363899(0x7f0a083b, float:1.834762E38)
            android.view.MenuItem r0 = r6.findItem(r0)
            if (r0 == 0) goto L17
            r0.setVisible(r2)
        L17:
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r5.f43810e0
            com.apple.android.music.library.model.LibrarySections r0 = r0.getLibrarySectionToShowAlbumSubSection()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            if (r0 != r1) goto L7f
            r0 = 2131362777(0x7f0a03d9, float:1.8345344E38)
            android.view.MenuItem r0 = r6.findItem(r0)
            if (r0 == 0) goto L7f
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r5.f43810e0
            r1.isFavoritedArtist()
            android.view.View r1 = r0.getActionView()
            if (r1 == 0) goto L7c
            r3 = 2131362776(0x7f0a03d8, float:1.8345342E38)
            android.view.View r1 = r1.findViewById(r3)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            if (r1 == 0) goto L7c
            com.apple.android.music.library.LibraryDetailsViewModel r3 = r5.f43810e0
            boolean r3 = r3.isFavoritedArtist()
            if (r3 == 0) goto L50
            r3 = 2132017749(0x7f140255, float:1.9673785E38)
            java.lang.String r3 = r5.getString(r3)
            goto L57
        L50:
            r3 = 2132017747(0x7f140253, float:1.9673781E38)
            java.lang.String r3 = r5.getString(r3)
        L57:
            r1.setContentDescription(r3)
            com.apple.android.music.library.LibraryDetailsViewModel r3 = r5.f43810e0
            boolean r3 = r3.isFavoritedArtist()
            if (r3 == 0) goto L6e
            android.content.Context r3 = r5.requireContext()
            r4 = 2131232230(0x7f0805e6, float:1.8080563E38)
            android.graphics.drawable.Drawable r3 = r3.getDrawable(r4)
            goto L79
        L6e:
            android.content.Context r3 = r5.requireContext()
            r4 = 2131232229(0x7f0805e5, float:1.8080561E38)
            android.graphics.drawable.Drawable r3 = r3.getDrawable(r4)
        L79:
            r1.setImageDrawable(r3)
        L7c:
            r0.setVisible(r2)
        L7f:
            super.onPrepareOptionsMenu(r6)
            r0 = 2131361921(0x7f0a0081, float:1.8343608E38)
            android.view.MenuItem r6 = r6.findItem(r0)
            if (r6 == 0) goto La2
            boolean r6 = r6.isVisible()
            if (r6 == 0) goto La2
            androidx.lifecycle.K<java.lang.Boolean> r6 = r5.f43827v0
            if (r6 == 0) goto La2
            com.apple.android.music.common.banner.ActionBannerViewModel r0 = r5.f43811f0
            androidx.lifecycle.H r0 = r0.getSortBubbleTipVisibilityLiveResult()
            androidx.lifecycle.C r5 = r5.getViewLifecycleOwner()
            r0.observe(r5, r6)
        La2:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1) {
            r0 = this;
            r0.loadData()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            int r2 = r2.f3289c
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r1.f43810e0
            int r0 = r0.getPageContentType()
            if (r2 == r0) goto L14
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r1.f43810e0
            boolean r2 = r2.isHasMixedContentTypes()
            if (r2 == 0) goto L13
            goto L14
        L13:
            return
        L14:
            r1.loadData()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r4 = this;
            super.onResume()
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r4.f43810e0
            boolean r0 = r0.isHasConnectivity()
            gc.d r1 = p144gc.d.d()
            android.content.Context r2 = r4.getContext()
            r1.getClass()
            boolean r1 = p144gc.d.f(r2)
            if (r0 == r1) goto L1d
            r4.L1()
        L1d:
            J4.x r0 = r4.getMediaBrowser()
            if (r0 == 0) goto L3d
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$m r1 = r4.f43808c0
            if (r1 == 0) goto L3d
            z3.y r2 = r0.i0()
            r1.onMediaMetadataChanged(r2)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$m r1 = r4.f43808c0
            r2 = 4
            int[] r2 = new int[]{r2}
            z3.F$b r2 = com.apple.android.music.player.f1.c(r2)
            r1.onEvents(r0, r2)
            goto L40
        L3d:
            r4.M1()
        L40:
            boolean r0 = r4.isTablet()
            if (r0 == 0) goto L50
            int r0 = r4.getOptionsMenuLayout()
            if (r0 == 0) goto L50
            r0 = 1
            r4.setHasOptionsMenu(r0)
        L50:
            androidx.fragment.app.t r0 = r4.getActivity()
            if (r0 == 0) goto L64
            com.apple.android.music.common.activity.c r1 = new com.apple.android.music.common.activity.c
            androidx.lifecycle.C r2 = r4.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.y r3 = new com.apple.android.music.library.fragments.y
            r3.<init>(r4)
            r1.<init>(r2, r0, r3)
        L64:
            r4.loadData()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            super.onSaveInstanceState(r3)
            java.lang.String r0 = "intent_key_library_downloaded_music"
            boolean r1 = r2.isDownloadedMusicMode()
            r3.putBoolean(r0, r1)
            boolean r0 = r2.f43799T
            java.lang.String r1 = "recycler_state"
            if (r0 == 0) goto L18
            android.os.Parcelable r2 = r2.f43807b0
            r3.putParcelable(r1, r2)
            return
        L18:
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r2.f43796L
            if (r0 == 0) goto L2f
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            if (r0 == 0) goto L2f
            com.apple.android.music.common.recyclerview.SafeRecyclerView r2 = r2.f43796L
            androidx.recyclerview.widget.RecyclerView$n r2 = r2.getLayoutManager()
            android.os.Parcelable r2 = r2.w0()
            r3.putParcelable(r1, r2)
        L2f:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            boolean r0 = r1.isDownloadedMusicMode()
            if (r0 == 0) goto L15
            if (r2 == 0) goto L12
            int r2 = r2.f45415d
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r1.f43810e0
            int r0 = r0.getPageContentType()
            if (r2 != r0) goto L15
        L12:
            r1.loadData()
        L15:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r6 = this;
            r0 = 7
            super.onStart()
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r6.f43810e0
            r1.onStart()
            Z6.d r1 = r6.f43800U
            if (r1 == 0) goto L15
            N8.d r2 = r1.f28211m
            if (r2 != 0) goto L15
            N8.d r2 = r6.f43812g0
            r1.f28211m = r2
        L15:
            boolean r1 = r6.isTablet()
            if (r1 == 0) goto L23
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r6.f43810e0
            boolean r1 = r1.isTopLibrarySection()
            if (r1 != 0) goto L28
        L23:
            com.google.android.material.appbar.AppBarLayout r1 = r6.f43813h0
            r1.a(r6)
        L28:
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r6.f43810e0
            int r1 = r1.getPageContentType()
            if (r1 == 0) goto L116
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r6.f43810e0
            int r1 = r1.getSectionToDetail()
            r2 = 26
            if (r1 == r2) goto L116
            com.apple.android.music.common.views.CustomSearchView r1 = r6.f43814i0
            int r1 = r1.getVisibility()
            r2 = 0
            if (r1 == 0) goto L48
            com.apple.android.music.common.views.CustomSearchView r1 = r6.f43814i0
            r1.setVisibility(r2)
        L48:
            boolean r1 = r6.isTablet()
            r3 = 2
            if (r1 == 0) goto L92
            android.widget.RelativeLayout r1 = r6.f45380j
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
            android.content.res.Resources r4 = r6.getResources()
            r5 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r4 = r4.getDimension(r5)
            int r4 = (int) r4
            int r5 = com.apple.android.music.utils.f1.f51264a
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r5 = r5.getResources()
            android.content.res.Configuration r5 = r5.getConfiguration()
            int r5 = r5.orientation
            if (r5 != r3) goto L89
            android.util.DisplayMetrics r4 = com.apple.android.music.utils.f1.g()
            int r4 = r4.widthPixels
            android.util.DisplayMetrics r5 = com.apple.android.music.utils.f1.g()
            int r5 = r5.heightPixels
            int r4 = r4 - r5
            int r4 = java.lang.Math.abs(r4)
            int r4 = r4 / r3
        L89:
            r1.leftMargin = r4
            r1.rightMargin = r4
            android.widget.RelativeLayout r4 = r6.f45380j
            r4.setLayoutParams(r1)
        L92:
            com.apple.android.music.common.views.CustomSearchView r1 = r6.f43814i0
            r1.setIconifiedByDefault(r2)
            com.apple.android.music.common.views.CustomSearchView r1 = r6.f43814i0
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r6.f43810e0
            java.lang.String r2 = r2.getSearchViewContentDescription()
            r1.setContentDescription(r2)
            com.apple.android.music.common.views.CustomSearchView r1 = r6.f43814i0
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r6.f43810e0
            java.lang.String r2 = r2.getSearchViewQueryHint()
            r1.setQueryHint(r2)
            com.apple.android.music.common.views.CustomSearchView r1 = r6.f43814i0
            r2 = 2131364234(0x7f0a098a, float:1.83483E38)
            android.view.View r1 = r1.findViewById(r2)
            android.widget.EditText r1 = (android.widget.EditText) r1
            if (r1 == 0) goto Lc0
            r1.setTextDirection(r3)
            r1.setTextAlignment(r3)
        Lc0:
            com.apple.android.music.common.views.CustomSearchView r1 = r6.f43814i0
            com.apple.android.music.library.fragments.r r2 = new com.apple.android.music.library.fragments.r
            r2.<init>(r6)
            r1.setOnQueryTextFocusChangeListener(r2)
            Hh.i r1 = r6.f43818m0
            if (r1 == 0) goto Ldc
            boolean r1 = r1.e()
            if (r1 != 0) goto Ldc
            Hh.i r1 = r6.f43818m0
            r1.getClass()
            Eh.b.a(r1)
        Ldc:
            com.apple.android.music.common.views.CustomSearchView r1 = r6.f43814i0
            Xh.b r1 = com.apple.android.music.search.f.a(r1)
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            Kh.r r1 = r1.n()
            zh.l r3 = p502yh.a.a()
            Kh.p r1 = r1.i(r3)
            r3 = 250(0xfa, double:1.235E-321)
            Kh.c r1 = r1.e(r3, r2)
            J4.S r2 = new J4.S
            r2.<init>(r6, r0)
            zh.i r1 = r1.m(r2)
            H.a r2 = new H.a
            r2.<init>(r0)
            r1.getClass()
            Kh.q r0 = new Kh.q
            r0.<init>(r1, r2)
            Fh.a$e r1 = Fh.a.f4431d
            Fh.a$j r2 = Fh.a.f4432e
            Hh.i r0 = r0.j(r1, r2)
            r6.f43818m0 = r0
        L116:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r2 = this;
            super.onStop()
            J4.x r0 = r2.getMediaBrowser()
            if (r0 == 0) goto L13
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$m r1 = r2.f43808c0
            if (r1 == 0) goto L13
            r0.m(r1)
            r0 = 0
            r2.f43808c0 = r0
        L13:
            Hh.i r0 = r2.f43818m0
            if (r0 == 0) goto L25
            boolean r0 = r0.e()
            if (r0 != 0) goto L25
            Hh.i r0 = r2.f43818m0
            r0.getClass()
            Eh.b.a(r0)
        L25:
            com.google.android.material.appbar.AppBarLayout r0 = r2.f43813h0
            java.util.ArrayList r0 = r0.f54240h
            if (r0 == 0) goto L2e
            r0.remove(r2)
        L2e:
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r2.f43810e0
            r0 = 1
            r2.setForceReloadData(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            super.onViewCreated(r4, r5)
            com.apple.android.music.common.recyclerview.SafeRecyclerView r4 = r3.f43796L
            androidx.recyclerview.widget.RecyclerView$n r4 = r4.getLayoutManager()
            boolean r4 = r4 instanceof androidx.recyclerview.widget.GridLayoutManager
            r5 = 1
            if (r4 == 0) goto L41
            com.apple.android.music.library.LibraryDetailsViewModel r4 = r3.f43810e0
            boolean r4 = r4.isShowAlbumsListForContentType()
            if (r4 == 0) goto L30
            com.apple.android.music.common.recyclerview.SafeRecyclerView r4 = r3.f43796L
            androidx.recyclerview.widget.RecyclerView$n r4 = r4.getLayoutManager()
            androidx.recyclerview.widget.GridLayoutManager r4 = (androidx.recyclerview.widget.GridLayoutManager) r4
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r3.f43810e0
            int r0 = r0.getPageContentType()
            com.apple.android.music.library.fragments.v r1 = new com.apple.android.music.library.fragments.v
            r1.<init>(r3, r0)
            r1.f33069c = r5
            r1.f33070d = r5
            r4.f33063n0 = r1
            goto L41
        L30:
            com.apple.android.music.common.recyclerview.SafeRecyclerView r4 = r3.f43796L
            androidx.recyclerview.widget.RecyclerView$n r4 = r4.getLayoutManager()
            androidx.recyclerview.widget.GridLayoutManager r4 = (androidx.recyclerview.widget.GridLayoutManager) r4
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r3.f43810e0
            int r0 = r0.getPageContentType()
            r3.D1(r4, r0)
        L41:
            boolean r4 = r3.isAddMusicMode()
            if (r4 != 0) goto L91
            com.apple.android.music.common.recyclerview.SafeRecyclerView r4 = r3.f43796L
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r3.getFloatingElementsViewModel()
            androidx.lifecycle.H r1 = r1.getContainerBottomGradientOverlayColor()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.a(r4, r0, r1)
            com.apple.android.music.library.fragments.h r4 = com.apple.android.music.library.fragments.C3625h.f44011a
            android.view.View r4 = r3.getView()
            if (r4 == 0) goto L6a
            r0 = 2131362134(0x7f0a0156, float:1.834404E38)
            android.view.View r4 = r4.findViewById(r0)
            eightbitlab.com.blurview.BlurTarget r4 = (eightbitlab.com.blurview.BlurTarget) r4
            goto L6b
        L6a:
            r4 = 0
        L6b:
            android.view.View r0 = r3.getView()
            if (r0 == 0) goto L91
            r1 = 2131362804(0x7f0a03f4, float:1.8345399E38)
            android.view.View r0 = r0.findViewById(r1)
            androidx.compose.ui.platform.ComposeView r0 = (androidx.compose.ui.platform.ComposeView) r0
            if (r0 == 0) goto L91
            p1.i1$c r1 = p1.i1.c.f67935a
            r0.setViewCompositionStrategy(r1)
            com.apple.android.music.library.fragments.l r1 = new com.apple.android.music.library.fragments.l
            r1.<init>(r4, r3)
            H0.h r4 = new H0.h
            r2 = -1433322844(0xffffffffaa913aa4, float:-2.5797864E-13)
            r4.<init>(r2, r1, r5)
            r0.setContent(r4)
        L91:
            com.apple.android.music.library.LibraryDetailsViewModel r4 = r3.f43810e0
            androidx.lifecycle.MutableLiveData r4 = r4.getSearchResultsPageLiveData()
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$19 r0 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment$19
            r0.<init>(r3)
            r4.observe(r5, r0)
            return
    }

    @Override // com.google.android.material.appbar.AppBarLayout.b
    public final void p(com.google.android.material.appbar.AppBarLayout r2, int r3) {
            r1 = this;
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r1.f43810e0
            boolean r2 = r2.isArtistDetailPage()
            if (r2 == 0) goto L3b
            android.widget.RelativeLayout r2 = r1.f45380j
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L30
            com.apple.android.music.common.views.CustomSearchView r2 = r1.f43814i0
            boolean r2 = r2.hasFocus()
            if (r2 == 0) goto L25
            android.content.res.Resources r2 = r1.getResources()
            r3 = 2131166150(0x7f0703c6, float:1.7946537E38)
            float r2 = r2.getDimension(r3)
            int r3 = (int) r2
            goto L49
        L25:
            android.content.res.Resources r2 = r1.getResources()
            r0 = 2131165669(0x7f0701e5, float:1.7945562E38)
            r2.getDimension(r0)
            goto L49
        L30:
            android.content.res.Resources r2 = r1.getResources()
            r0 = 2131165670(0x7f0701e6, float:1.7945564E38)
            r2.getDimension(r0)
            goto L49
        L3b:
            boolean r2 = r1.isTablet()
            if (r2 == 0) goto L42
            goto L53
        L42:
            q8.s8 r2 = r1.f43820o0
            com.apple.android.music.common.views.CustomTextView r2 = r2.f73448i0
            r2.getHeight()
        L49:
            android.content.Context r1 = r1.getContext()
            androidx.fragment.app.o r1 = M9.p.j(r1)
            if (r1 != 0) goto L54
        L53:
            return
        L54:
            java.lang.Math.abs(r3)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void refreshAdapter(int r1) {
            r0 = this;
            if (r1 >= 0) goto Lc
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r0.f43796L
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            r0.g()
            return
        Lc:
            com.apple.android.music.common.recyclerview.SafeRecyclerView r0 = r0.f43796L
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            r0.h(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r2 = r2.f41790a
            boolean r2 = r1.isFragmentFinishing()
            if (r2 != 0) goto L25
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r1.f43810e0
            if (r2 == 0) goto L25
            int r2 = r2.getPageContentType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r2 = com.apple.android.music.collection.mediaapi.controller.b.c.a(r2)
            if (r2 == 0) goto L25
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r1.f43810e0
            r0 = 1
            r2.setForceReloadData(r0)
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r1.f43810e0
            r1.loadData()
        L25:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void s1() {
            r0 = this;
            r0.L1()
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
            r1 = this;
            com.apple.android.music.common.recyclerview.SafeRecyclerView r1 = r1.f43796L
            if (r1 == 0) goto L8
            r0 = 0
            r1.q0(r0)
        L8:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void setUserVisibleHint(boolean r2) {
            r1 = this;
            super.setUserVisibleHint(r2)
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r1.f43810e0
            if (r0 == 0) goto Le
            android.os.Bundle r1 = r1.getArguments()
            r0.setUserVisibleHint(r2, r1)
        Le:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final boolean shouldListenToDownloadState() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void t1() {
            r2 = this;
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r2.f43810e0
            android.os.Bundle r1 = r2.getArguments()
            r0.updateDownloadMusicMode(r1)
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r2.f43810e0
            r0.onDownloadedLibraryStateChanged()
            boolean r0 = r2.isTablet()
            if (r0 == 0) goto L17
            r2.x1()
        L17:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void u1() {
            r0 = this;
            r0.L1()
            return
    }

    @Override // com.apple.android.music.library.fragments.g0
    public final java.lang.Class<com.apple.android.music.library.LibraryDetailsViewModel> w1() {
            r0 = this;
            java.lang.Class<com.apple.android.music.library.LibraryDetailsViewModel> r0 = com.apple.android.music.library.LibraryDetailsViewModel.class
            return r0
    }

    @Override // com.apple.android.music.library.fragments.g0
    public final void x1() {
            r2 = this;
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r2.f43810e0
            if (r0 == 0) goto L8
            r1 = 1
            r0.setForceReloadData(r1)
        L8:
            r2.loadData()
            return
    }

    @Override // com.apple.android.music.library.fragments.g0
    public final void z1(int r1) {
            r0 = this;
            super.z1(r1)
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43810e0
            r0.invalidateOptionsMenu()
            return
    }
}
