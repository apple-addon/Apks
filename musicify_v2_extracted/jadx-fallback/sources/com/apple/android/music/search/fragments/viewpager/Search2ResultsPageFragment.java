package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;", "Lcom/apple/android/music/search/fragments/viewpager/v;", "LHa/b;", "LHa/c;", "<init>", "()V", "Lcom/apple/android/music/events/ConnectedToCellularEvent;", "e", "", "onEventMainThread", "(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V", "Lcom/apple/android/music/events/ConnectedToWifiEvent;", "(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2ResultsPageFragment extends com.apple.android.music.search.fragments.viewpager.v implements Ha.b, Ha.c {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final /* synthetic */ int f48906p0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public p338q8.AbstractC6007m5 f48907f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public p515z9.f f48908g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f48909h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController f48910i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f48911j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public com.apple.android.music.metrics.d f48912k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f48913l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public com.apple.android.music.radio2.v f48914m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public com.apple.android.music.library3.C3696l f48915n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public com.apple.android.music.common.actionsheet.b0 f48916o0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment a(androidx.fragment.app.ComponentCallbacksC2867o r3, p515z9.f r4, int r5, boolean r6, int r7) {
                java.lang.String r0 = "searchSectionType"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r0 = new com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment
                r0.<init>()
                android.os.Bundle r1 = new android.os.Bundle
                r1.<init>()
                java.lang.String r2 = "search2_results_section_type"
                r1.putSerializable(r2, r4)
                java.lang.String r4 = "search2_results_section_type_position"
                r1.putInt(r4, r5)
                java.lang.String r4 = "search2_results_is_library"
                r1.putBoolean(r4, r6)
                java.lang.String r4 = "intent_key_fragments_to_pop"
                r1.putInt(r4, r7)
                com.apple.android.music.collection.fragment.DialogHostFragmentKt.f(r3, r1)
                r0.setArguments(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48917a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f48918b = null;

        static {
                com.apple.android.music.common.U0[] r0 = com.apple.android.music.common.U0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.LOADING     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.music.common.U0 r3 = com.apple.android.music.common.U0.CACHED     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                com.apple.android.music.common.U0 r4 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r4 = 4
                com.apple.android.music.common.U0 r5 = com.apple.android.music.common.U0.FAIL     // Catch: java.lang.NoSuchFieldError -> L2b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r0[r5] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.b.f48917a = r0
                z9.f[] r0 = p515z9.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                z9.f r5 = p515z9.f.TOP_RESULTS     // Catch: java.lang.NoSuchFieldError -> L3c
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3c
                r0[r5] = r1     // Catch: java.lang.NoSuchFieldError -> L3c
            L3c:
                z9.f r1 = p515z9.f.ARTISTS     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                z9.f r1 = p515z9.f.ALBUMS     // Catch: java.lang.NoSuchFieldError -> L4c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4c
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L4c
            L4c:
                z9.f r1 = p515z9.f.SONGS     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                z9.f r1 = p515z9.f.PLAYLISTS     // Catch: java.lang.NoSuchFieldError -> L5d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5d
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5d
            L5d:
                z9.f r1 = p515z9.f.RADIO_SHOWS     // Catch: java.lang.NoSuchFieldError -> L66
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L66
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L66
            L66:
                z9.f r1 = p515z9.f.RADIO_EPISODES     // Catch: java.lang.NoSuchFieldError -> L6f
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6f
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6f
            L6f:
                z9.f r1 = p515z9.f.STATIONS     // Catch: java.lang.NoSuchFieldError -> L79
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L79
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L79
            L79:
                z9.f r1 = p515z9.f.MUSIC_VIDEOS     // Catch: java.lang.NoSuchFieldError -> L83
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L83
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L83
            L83:
                z9.f r1 = p515z9.f.VIDEO_EXTRAS     // Catch: java.lang.NoSuchFieldError -> L8d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8d
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L8d
            L8d:
                z9.f r1 = p515z9.f.CATEGORIES     // Catch: java.lang.NoSuchFieldError -> L97
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L97
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L97
            L97:
                z9.f r1 = p515z9.f.CURATORS     // Catch: java.lang.NoSuchFieldError -> La1
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> La1
                r2 = 12
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> La1
            La1:
                z9.f r1 = p515z9.f.PROFILES     // Catch: java.lang.NoSuchFieldError -> Lab
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lab
                r2 = 13
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lab
            Lab:
                z9.f r1 = p515z9.f.COMPOSERS     // Catch: java.lang.NoSuchFieldError -> Lb5
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb5
                r2 = 14
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lb5
            Lb5:
                z9.f r1 = p515z9.f.TV_MOVIES     // Catch: java.lang.NoSuchFieldError -> Lbf
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lbf
                r2 = 15
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lbf
            Lbf:
                z9.f r1 = p515z9.f.RECORD_LABELS     // Catch: java.lang.NoSuchFieldError -> Lc9
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc9
                r2 = 16
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lc9
            Lc9:
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.b.f48918b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.airbnb.epoxy.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment f48919a;

        public c(com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f48919a = r1
                return
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(com.airbnb.epoxy.C3238o r2) {
                r1 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r2 = r1.f48919a
                com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0 = r2.f48910i0
                if (r0 == 0) goto Le
                r0.removeModelBuildListener(r1)
            Le:
                int r1 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.f48906p0
                androidx.fragment.app.o r1 = r2.getParentFragment()
                java.util.Objects.toString(r1)
                androidx.fragment.app.o r1 = r2.getParentFragment()
                boolean r2 = r1 instanceof com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment
                if (r2 == 0) goto L22
                com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r1 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r1
                goto L23
            L22:
                r1 = 0
            L23:
                if (r1 == 0) goto L28
                r1.L1()
            L28:
                return
        }
    }

    public Search2ResultsPageFragment() {
            r1 = this;
            r1.<init>()
            z9.f r0 = p515z9.f.NONE
            r1.f48908g0 = r0
            return
    }

    @Override // Da.a
    public final p398t8.c B1() {
            r0 = this;
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0 = r0.f48910i0
            if (r0 == 0) goto L9
            t8.c r0 = r0.getContainerDownloadProgressListener()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // Ha.c
    public final void C0(com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.getTitle()
            r3.getId()
            com.apple.android.music.search.Search2PageResultsViewModel r2 = r2.K1()
            if (r2 == 0) goto L1d
            J9.a r2 = r2.getPlaylistSession()
            if (r2 == 0) goto L1d
            r0 = 8
            r1 = 0
            J9.a.e(r2, r3, r1, r4, r0)
        L1d:
            return
    }

    @Override // Da.a
    public final void F1(Da.a.EnumC0030a r3) {
            r2 = this;
            java.lang.String r0 = "searchType"
            kotlin.jvm.internal.l.g(r3, r0)
            z9.f r3 = r2.f48908g0
            java.util.Objects.toString(r3)
            android.view.View r3 = r2.f2839X
            r0 = 8
            r3.setVisibility(r0)
            com.apple.android.music.common.views.Loader r3 = r2.f2838W
            if (r3 == 0) goto L18
            r3.b()
        L18:
            android.view.View r3 = r2.f2840Y
            r3.setVisibility(r0)
            android.view.View r3 = r2.f2841Z
            r0 = 2131364229(0x7f0a0985, float:1.834829E38)
            android.view.View r3 = r3.findViewById(r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            z9.f r0 = r2.f48908g0
            int[] r1 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.b.f48918b
            int r0 = r0.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 2: goto L65;
                case 3: goto L61;
                case 4: goto L5d;
                case 5: goto L59;
                case 6: goto L55;
                case 7: goto L51;
                case 8: goto L4d;
                case 9: goto L49;
                case 10: goto L45;
                case 11: goto L41;
                case 12: goto L3d;
                case 13: goto L39;
                default: goto L35;
            }
        L35:
            r0 = 2132019441(0x7f1408f1, float:1.9677217E38)
            goto L68
        L39:
            r0 = 2132019437(0x7f1408ed, float:1.9677209E38)
            goto L68
        L3d:
            r0 = 2132019434(0x7f1408ea, float:1.9677203E38)
            goto L68
        L41:
            r0 = 2132019433(0x7f1408e9, float:1.96772E38)
            goto L68
        L45:
            r0 = 2132019444(0x7f1408f4, float:1.9677223E38)
            goto L68
        L49:
            r0 = 2132019435(0x7f1408eb, float:1.9677205E38)
            goto L68
        L4d:
            r0 = 2132019443(0x7f1408f3, float:1.9677221E38)
            goto L68
        L51:
            r0 = 2132019438(0x7f1408ee, float:1.967721E38)
            goto L68
        L55:
            r0 = 2132019439(0x7f1408ef, float:1.9677213E38)
            goto L68
        L59:
            r0 = 2132019436(0x7f1408ec, float:1.9677207E38)
            goto L68
        L5d:
            r0 = 2132019442(0x7f1408f2, float:1.967722E38)
            goto L68
        L61:
            r0 = 2132019431(0x7f1408e7, float:1.9677197E38)
            goto L68
        L65:
            r0 = 2132019432(0x7f1408e8, float:1.9677199E38)
        L68:
            r3.setText(r0)
            android.view.View r2 = r2.f2841Z
            r3 = 0
            r2.setVisibility(r3)
            return
    }

    @Override // Da.a
    public final void H1(Da.a.EnumC0030a r2) {
            r1 = this;
            java.lang.String r0 = "searchType"
            kotlin.jvm.internal.l.g(r2, r0)
            super.H1(r2)
            return
    }

    @Override // com.apple.android.music.search.fragments.viewpager.v
    public final void I1(java.lang.String r1, Da.a.EnumC0030a r2) {
            r0 = this;
            java.lang.String r0 = "searchType"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse J1(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2) {
            r1 = this;
            z9.f r1 = r1.f48908g0
            int[] r0 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment.b.f48918b
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 0
            switch(r1) {
                case 1: goto L8e;
                case 2: goto L86;
                case 3: goto L7e;
                case 4: goto L76;
                case 5: goto L6e;
                case 6: goto L66;
                case 7: goto L5e;
                case 8: goto L56;
                case 9: goto L4e;
                case 10: goto L46;
                case 11: goto L3e;
                case 12: goto L36;
                case 13: goto L2e;
                case 14: goto L26;
                case 15: goto L1e;
                case 16: goto L16;
                default: goto Le;
            }
        Le:
            if (r2 == 0) goto L15
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getTop()
            return r1
        L15:
            return r0
        L16:
            if (r2 == 0) goto L1d
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getRecord_label()
            return r1
        L1d:
            return r0
        L1e:
            if (r2 == 0) goto L25
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getTv_movies()
            return r1
        L25:
            return r0
        L26:
            if (r2 == 0) goto L2d
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getComposer()
            return r1
        L2d:
            return r0
        L2e:
            if (r2 == 0) goto L35
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getProfile()
            return r1
        L35:
            return r0
        L36:
            if (r2 == 0) goto L3d
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getCurator()
            return r1
        L3d:
            return r0
        L3e:
            if (r2 == 0) goto L45
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getCategory()
            return r1
        L45:
            return r0
        L46:
            if (r2 == 0) goto L4d
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getVideo_extra()
            return r1
        L4d:
            return r0
        L4e:
            if (r2 == 0) goto L55
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getMusic_video()
            return r1
        L55:
            return r0
        L56:
            if (r2 == 0) goto L5d
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getStation()
            return r1
        L5d:
            return r0
        L5e:
            if (r2 == 0) goto L65
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getRadio_episode()
            return r1
        L65:
            return r0
        L66:
            if (r2 == 0) goto L6d
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getRadio_show()
            return r1
        L6d:
            return r0
        L6e:
            if (r2 == 0) goto L75
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getPlaylist()
            return r1
        L75:
            return r0
        L76:
            if (r2 == 0) goto L7d
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getSong()
            return r1
        L7d:
            return r0
        L7e:
            if (r2 == 0) goto L85
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getAlbum()
            return r1
        L85:
            return r0
        L86:
            if (r2 == 0) goto L8d
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getArtist()
            return r1
        L8d:
            return r0
        L8e:
            if (r2 == 0) goto L95
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r2.getTop()
            return r1
        L95:
            return r0
    }

    public final com.apple.android.music.search.Search2PageResultsViewModel K1() {
            r0 = this;
            androidx.fragment.app.o r0 = r0.getParentFragment()
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r0 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r0
            if (r0 == 0) goto Ld
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r0.K1()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // Ha.c
    public final void U0(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.toString()
            com.apple.android.music.search.Search2PageResultsViewModel r1 = r1.K1()
            if (r1 == 0) goto L18
            J9.a r1 = r1.getPlaylistSession()
            if (r1 == 0) goto L18
            r0 = 0
            r1.n(r2, r0)
        L18:
            return
    }

    @Override // Ha.b
    public final void Y(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            java.lang.Long r0 = r5.getPersistentId()
            if (r0 == 0) goto L10
            long r0 = r0.longValue()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L19
        L10:
            com.apple.android.music.search.Search2PageResultsViewModel r4 = r4.K1()
            if (r4 == 0) goto L19
            r4.getPid(r5)
        L19:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ha.b
    public final void c0() {
            r3 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L19
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 == 0) goto L19
            androidx.fragment.app.t r3 = r3.requireActivity()
            com.apple.android.music.common.r.u0(r3)
            return
        L19:
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r0 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            java.lang.String r1 = "subscribe"
            r2 = 0
            r0.<init>(r1, r2, r2)
            r1 = 15
            r3.notifyActivityOfEvent(r1, r0)
            return
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final N8.d getMetricImpressionLogger() {
            r1 = this;
            boolean r0 = r1.f48913l0
            if (r0 == 0) goto L7
            com.apple.android.music.metrics.d r1 = r1.f48912k0
            return r1
        L7:
            r1 = 0
            return r1
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPage() {
            r1 = this;
            z9.f r1 = r1.f48908g0
            java.lang.String r1 = r1.g()
            java.lang.String r0 = "Search_"
            java.lang.String r1 = A.b.e(r0, r1)
            return r1
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "Search"
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r4 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1 = r4.f48910i0
            r2 = 0
            if (r1 == 0) goto L12
            boolean r1 = r1.hasResults()
            r3 = 1
            if (r1 != r3) goto L12
            r2 = r3
        L12:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            java.lang.String r2 = "hasResults"
            r0.put(r2, r1)
            com.apple.android.music.search.Search2PageResultsViewModel r4 = r4.K1()
            if (r4 == 0) goto L32
            com.apple.android.music.mediaapi.models.internals.Meta r4 = r4.getSearchResultsMeta()
            if (r4 == 0) goto L32
            com.apple.android.music.mediaapi.models.internals.Metrics r4 = r4.getMetrics()
            if (r4 == 0) goto L32
            java.lang.String r4 = r4.getDataSetId()
            goto L33
        L32:
            r4 = 0
        L33:
            if (r4 == 0) goto L3a
            java.lang.String r1 = "dataSetId"
            r0.put(r1, r4)
        L3a:
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            z9.f r0 = r0.f48908g0
            java.lang.String r0 = r0.g()
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageSearchTerm() {
            r0 = this;
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r0 = r0.f2844c0
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getNewSearchTerm()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Search"
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageUrl() {
            r2 = this;
            boolean r0 = r2.f48911j0
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0 = r2.f48910i0
            if (r0 == 0) goto Lf
            java.lang.String r0 = r0.getCurrentPageUrl()
            goto L10
        Lf:
            r0 = r1
        L10:
            if (r0 != 0) goto L1e
            com.apple.android.music.search.Search2PageResultsViewModel r2 = r2.K1()
            if (r2 == 0) goto L1d
            java.lang.String r2 = r2.getPageUrl()
            return r2
        L1d:
            return r1
        L1e:
            return r0
    }

    @Override // Ha.c
    public final java.lang.Boolean isItemInSession(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r1.toString()
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r0.K1()
            if (r0 == 0) goto L18
            J9.a r0 = r0.getPlaylistSession()
            if (r0 == 0) goto L18
            boolean r0 = r0.f(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L18:
            r0 = 0
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricEnabled() {
            r0 = this;
            boolean r0 = r0.f48913l0
            return r0
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            boolean r0 = r0.f48913l0
            return r0
    }

    @Override // Ha.b
    public final void j0() {
            r0 = this;
            return
    }

    @Override // Ha.b
    public final void l0(com.apple.android.music.mediaapi.models.Search2Hint r1) {
            r0 = this;
            return
    }

    @Override // Ha.b
    public final void o(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            if (r2 == 0) goto L26
            androidx.fragment.app.t r0 = r1.getActivity()
            if (r0 == 0) goto L26
            boolean r0 = r1.isFragmentFinishing()
            if (r0 == 0) goto Lf
            goto L26
        Lf:
            androidx.fragment.app.o r1 = r1.getParentFragment()
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r1 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r1
            if (r1 == 0) goto L20
            androidx.lifecycle.d0 r1 = r1.f48934s0
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.search2.RecentlySearchedViewModel r1 = (com.apple.android.music.search2.RecentlySearchedViewModel) r1
            goto L21
        L20:
            r1 = 0
        L21:
            if (r1 == 0) goto L26
            r1.addToRecentlySearched(r2)
        L26:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1 = r1.f48910i0
            if (r1 == 0) goto Lc
            r1.onAddToLibrarySuccessMLEvent(r2)
        Lc:
            return
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r5) {
            r4 = this;
            android.content.Context r0 = r4.getContext()
            if (r0 == 0) goto L12
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L12
            r1 = 2130903071(0x7f03001f, float:1.741295E38)
            r0.getStringArray(r1)
        L12:
            android.os.Bundle r0 = r4.getArguments()
            if (r0 == 0) goto L1f
            java.lang.String r1 = "search2_results_section_type"
            java.lang.Object r0 = r0.get(r1)
            goto L20
        L1f:
            r0 = 0
        L20:
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.others.SearchSectionType"
            kotlin.jvm.internal.l.e(r0, r1)
            z9.f r0 = (p515z9.f) r0
            r4.f48908g0 = r0
            android.os.Bundle r0 = r4.getArguments()
            if (r0 == 0) goto L37
            java.lang.String r1 = "search2_results_section_type_position"
            int r0 = r0.getInt(r1)
            r4.f48909h0 = r0
        L37:
            android.os.Bundle r0 = r4.getArguments()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L49
            java.lang.String r3 = "search2_results_is_library"
            boolean r0 = r0.getBoolean(r3, r2)
            if (r0 != r1) goto L49
            r0 = r1
            goto L4a
        L49:
            r0 = r2
        L4a:
            r4.f48911j0 = r0
            z9.f r0 = r4.f48908g0
            z9.f r3 = p515z9.f.TOP_RESULTS
            if (r0 != r3) goto L53
            goto L54
        L53:
            r1 = r2
        L54:
            r4.f48913l0 = r1
            super.onCreate(r5)
            z9.f r5 = r4.f48908g0
            java.util.Objects.toString(r5)
            com.apple.android.music.figarometrics.events.PageRenderEvent r5 = r4.f2845d0
            long r0 = java.lang.System.currentTimeMillis()
            r5.setPageRequestTime(r0)
            com.apple.android.music.search.Search2PageResultsViewModel r5 = r4.K1()
            java.util.Objects.toString(r5)
            com.apple.android.music.search.Search2PageResultsViewModel r5 = r4.K1()
            if (r5 == 0) goto L7b
            boolean r4 = r4.isAddMusicToPlaylistMode()
            r5.setAddMusicMode(r4)
        L7b:
            return
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r9, android.view.ViewGroup r10, android.os.Bundle r11) {
            r8 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r9, r0)
            super.onCreateView(r9, r10, r11)
            q8.W2 r11 = androidx.databinding.g.f30585b
            r0 = 2131558999(0x7f0d0257, float:1.874333E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r9 = androidx.databinding.g.d(r9, r0, r10, r1, r11)
            q8.m5 r9 = (p338q8.AbstractC6007m5) r9
            r8.f48907f0 = r9
            android.os.Bundle r9 = r8.getArguments()
            if (r9 == 0) goto L45
            boolean r9 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r9)
            r10 = 1
            if (r9 != r10) goto L45
            android.content.res.Resources r9 = r8.getResources()
            r10 = 2131165588(0x7f070194, float:1.7945397E38)
            float r9 = r9.getDimension(r10)
            android.content.res.Resources r10 = r8.getResources()
            r11 = 2131166503(0x7f070527, float:1.7947253E38)
            float r10 = r10.getDimension(r11)
            q8.m5 r11 = r8.f48907f0
            if (r11 == 0) goto L45
            float r10 = r10 - r9
            java.lang.Float r9 = java.lang.Float.valueOf(r10)
            r11.o0(r9)
        L45:
            android.os.Bundle r9 = r8.getArguments()
            if (r9 == 0) goto L51
            java.lang.String r10 = "intent_key_fragments_to_pop"
            int r1 = r9.getInt(r10, r1)
        L51:
            Ga.a r5 = new Ga.a
            boolean r9 = r8.f48911j0
            r5.<init>(r9, r8)
            r5.f41705y = r1
            com.apple.android.music.search.Search2PageResultsViewModel r9 = r8.K1()
            r10 = 0
            if (r9 == 0) goto L66
            J9.a r9 = r9.getPlaylistSession()
            goto L67
        L66:
            r9 = r10
        L67:
            if (r9 == 0) goto L6b
            r5.f41695b = r9
        L6b:
            z9.f r9 = r8.f48908g0
            java.lang.String r9 = r9.e()
            r5.f5232Y = r9
            int r9 = r8.f48909h0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r5.f5233Z = r9
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r2 = new com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController
            boolean r6 = r8.f48911j0
            androidx.lifecycle.C r7 = r8.getViewLifecycleOwner()
            java.lang.String r9 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r7, r9)
            r4 = r8
            r3 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            r3.f48910i0 = r2
            boolean r8 = r3.isAddMusicToPlaylistMode()
            r2.setAddMusicMode(r8)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r8 = r3.f48910i0
            if (r8 == 0) goto La3
            z9.f r9 = r3.f48908g0
            java.lang.String r9 = r9.e()
            r8.setMParentId(r9)
        La3:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r8 = r3.f48910i0
            if (r8 == 0) goto Lac
            z9.f r9 = r3.f48908g0
            r8.setMSearchSectionType(r9)
        Lac:
            com.apple.android.music.radio2.v r8 = new com.apple.android.music.radio2.v
            r9 = 1
            r8.<init>(r3, r9)
            r3.f48914m0 = r8
            com.apple.android.music.library3.l r8 = new com.apple.android.music.library3.l
            r9 = 2
            r8.<init>(r3, r9)
            r3.f48915n0 = r8
            com.apple.android.music.common.actionsheet.b0 r8 = new com.apple.android.music.common.actionsheet.b0
            r9 = 3
            r8.<init>(r3, r9)
            r3.f48916o0 = r8
            q8.m5 r8 = r3.f48907f0
            if (r8 == 0) goto Lcb
            android.view.View r8 = r8.f30564d
            return r8
        Lcb:
            return r10
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r1 = this;
            r0 = 0
            r1.f48910i0 = r0
            r1.f48907f0 = r0
            super.onDestroyView()
            return
    }

    public final void onEventMainThread(com.apple.android.music.events.ConnectedToCellularEvent r1) {
            r0 = this;
            java.util.Objects.toString(r1)
            android.view.View r1 = r0.errorPage
            if (r1 == 0) goto La
            r0.reload()
        La:
            return
    }

    public final void onEventMainThread(com.apple.android.music.events.ConnectedToWifiEvent r1) {
            r0 = this;
            java.util.Objects.toString(r1)
            android.view.View r1 = r0.errorPage
            if (r1 == 0) goto La
            r0.reload()
        La:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1 = r1.f48910i0
            if (r1 == 0) goto Lc
            r1.onRemoveFromLibraryFailedMLEvent(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1 = r1.f48910i0
            if (r1 == 0) goto Lc
            r1.onRemoveFromLibrarySuccessMLEvent(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1 = r1.f48910i0
            if (r1 == 0) goto Lc
            r1.onRemoveOfflineAvailableSuccessMLEvent(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r5 = this;
            super.onResume()
            z9.f r0 = r5.f48908g0
            r0.getClass()
            androidx.recyclerview.widget.RecyclerView r0 = r5.f2835T
            if (r0 == 0) goto Lf
            r0.requestLayout()
        Lf:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 1
            r1.<init>(r2)
            z9.f r2 = r5.f48908g0
            java.lang.String r2 = r2.e()
            N8.c r3 = new N8.c
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3.f13212a = r2
            r2 = 0
            r3.f13213b = r2
            java.lang.String r4 = "SearchResultSection"
            r3.f13214c = r4
            r4 = 0
            r3.f13215d = r4
            r3.f13216e = r2
            r3.f13217f = r0
            r3.f13218g = r4
            r3.f13220i = r4
            r3.f13221j = r4
            r3.f13224n = r4
            r3.f13225o = r4
            r3.f13222k = r1
            r3.f13226p = r4
            r3.f13227q = r4
            r3.f13228r = r2
            r3.f13229s = r2
            r3.l = r4
            r3.f13223m = r4
            r3.f13219h = r4
            r3.f13230t = r4
            N8.d r5 = r5.getMetricImpressionLogger()
            if (r5 == 0) goto L61
            java.lang.String r0 = "SearchResults"
            r5.h(r3, r0)
        L61:
            return
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r5 = this;
            super.onStart()
            com.apple.android.music.metrics.d r0 = r5.f48912k0
            if (r0 != 0) goto Le
            com.apple.android.music.metrics.d r0 = new com.apple.android.music.metrics.d
            r0.<init>()
            r5.f48912k0 = r0
        Le:
            com.apple.android.music.metrics.d r0 = r5.f48912k0
            if (r0 == 0) goto L17
            androidx.recyclerview.widget.RecyclerView r1 = r5.f2835T
            r0.a(r1)
        L17:
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0 = r5.f48910i0
            if (r0 == 0) goto L20
            com.apple.android.music.metrics.d r1 = r5.f48912k0
            r0.setImpressionLogger(r1)
        L20:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 1
            r1.<init>(r2)
            N8.c r2 = new N8.c
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.String r3 = "SearchResults"
            r2.f13212a = r3
            r4 = 0
            r2.f13213b = r4
            r2.f13214c = r3
            r3 = 0
            r2.f13215d = r3
            r2.f13216e = r4
            r2.f13217f = r0
            r2.f13218g = r3
            r2.f13220i = r3
            r2.f13221j = r3
            r2.f13224n = r3
            r2.f13225o = r3
            r2.f13222k = r1
            r2.f13226p = r3
            r2.f13227q = r3
            r2.f13228r = r4
            r2.f13229s = r4
            r2.l = r3
            r2.f13223m = r3
            r2.f13219h = r3
            r2.f13230t = r3
            N8.d r5 = r5.getMetricImpressionLogger()
            if (r5 == 0) goto L6c
            java.lang.String r0 = "SearchResultsController"
            r5.h(r2, r0)
        L6c:
            return
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r2 = this;
            super.onStop()
            z9.f r0 = r2.f48908g0
            r0.getClass()
            com.apple.android.music.metrics.d r0 = r2.f48912k0
            if (r0 == 0) goto L11
            androidx.recyclerview.widget.RecyclerView r1 = r2.f2835T
            r0.m(r1)
        L11:
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = r2.f2845d0
            if (r2 == 0) goto L21
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            r2.collectData()
            com.apple.android.music.metrics.f r0 = com.apple.android.music.metrics.f.f()
            r0.d(r2)
        L21:
            return
    }

    @Override // com.apple.android.music.search.fragments.viewpager.v, Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r6, android.os.Bundle r7) {
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r6, r0)
            super.onViewCreated(r6, r7)
            r5.D1()
            z9.f r6 = r5.f48908g0
            java.util.Objects.toString(r6)
            com.apple.android.music.radio2.v r6 = r5.f48914m0
            if (r6 == 0) goto L27
            com.apple.android.music.search.Search2PageResultsViewModel r7 = r5.K1()
            if (r7 == 0) goto L27
            androidx.lifecycle.MutableLiveData r7 = r7.getSearchResultsPageLiveData()
            if (r7 == 0) goto L27
            androidx.lifecycle.C r0 = r5.getViewLifecycleOwner()
            r7.observe(r0, r6)
        L27:
            com.apple.android.music.library3.l r6 = r5.f48915n0
            if (r6 == 0) goto L3e
            com.apple.android.music.search.Search2PageResultsViewModel r7 = r5.K1()
            if (r7 == 0) goto L3e
            androidx.lifecycle.MutableLiveData r7 = r7.getParsedEntitiesLiveData()
            if (r7 == 0) goto L3e
            androidx.lifecycle.C r0 = r5.getViewLifecycleOwner()
            r7.observe(r0, r6)
        L3e:
            com.apple.android.music.common.actionsheet.b0 r6 = r5.f48916o0
            if (r6 == 0) goto L55
            com.apple.android.music.search.Search2PageResultsViewModel r7 = r5.K1()
            if (r7 == 0) goto L55
            androidx.lifecycle.MutableLiveData r7 = r7.getPidLiveData()
            if (r7 == 0) goto L55
            androidx.lifecycle.C r0 = r5.getViewLifecycleOwner()
            r7.observe(r0, r6)
        L55:
            com.apple.android.music.search.Search2PageResultsViewModel r6 = r5.K1()
            if (r6 == 0) goto L62
            boolean r7 = r5.isAddMusicToPlaylistMode()
            r6.setAddMusicMode(r7)
        L62:
            android.content.res.Resources r6 = r5.getResources()
            r7 = 2131166476(0x7f07050c, float:1.7947198E38)
            float r6 = r6.getDimension(r7)
            V7.c r7 = new V7.c
            android.content.Context r0 = r5.getContext()
            r7.<init>(r6, r0)
            android.content.Context r6 = r5.getContext()
            if (r6 == 0) goto L88
            r0 = 2131100748(0x7f06044c, float:1.7813886E38)
            int r6 = r6.getColor(r0)
            android.graphics.Paint r0 = r7.f23515a
            r0.setColor(r6)
        L88:
            android.content.res.Resources r6 = r5.getResources()
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            r0 = 1056964608(0x3f000000, float:0.5)
            r1 = 1
            float r6 = android.util.TypedValue.applyDimension(r1, r0, r6)
            int r6 = (int) r6
            float r6 = (float) r6
            r7.f23516b = r6
            androidx.recyclerview.widget.RecyclerView r6 = r5.f2835T
            r6.g(r7)
            androidx.recyclerview.widget.LinearLayoutManager r6 = new androidx.recyclerview.widget.LinearLayoutManager
            r5.getContext()
            r6.<init>(r1)
            androidx.recyclerview.widget.RecyclerView r7 = r5.f2835T
            r7.setLayoutManager(r6)
            r7.setHasFixedSize(r1)
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r6 = r5.f48910i0
            r0 = 0
            if (r6 == 0) goto Lba
            com.airbnb.epoxy.s r6 = r6.getAdapter()
            goto Lbb
        Lba:
            r6 = r0
        Lbb:
            r7.setAdapter(r6)
            boolean r6 = r5.isAddMusicToPlaylistMode()
            r2 = 0
            if (r6 != 0) goto Ldb
            androidx.lifecycle.C r6 = r5.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r6, r3)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r5.getFloatingElementsViewModel()
            androidx.lifecycle.H r3 = r3.getContainerBottomGradientOverlayColor()
            r4 = 24
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(r7, r6, r3, r2, r4)
        Ldb:
            boolean r6 = r5.isAddMusicToPlaylistMode()
            if (r6 != 0) goto Lea
            android.graphics.drawable.Drawable r6 = Ia.d.f7557a
            androidx.recyclerview.widget.RecyclerView r6 = r5.f2835T
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r7 = r5.f48910i0
            Ia.d.a.b(r6, r7)
        Lea:
            Qj.l0 r6 = com.apple.android.music.player.C3890e.f46365g
            r7 = 3
            androidx.lifecycle.CoroutineLiveData r6 = androidx.lifecycle.C2916n.b(r6, r0, r7)
            androidx.lifecycle.C r7 = r5.getViewLifecycleOwner()
            b9.m r3 = new b9.m
            r4 = 4
            r3.<init>(r5, r4)
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment$sam$androidx_lifecycle_Observer$0
            r4.<init>(r3)
            r6.observe(r7, r4)
            r5.refreshViews()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r1)
            N8.c r1 = new N8.c
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.String r3 = "SearchResultsController"
            r1.f13212a = r3
            r1.f13213b = r2
            r1.f13214c = r3
            r1.f13215d = r0
            r1.f13216e = r2
            r1.f13217f = r6
            r1.f13218g = r0
            r1.f13220i = r0
            r1.f13221j = r0
            r1.f13224n = r0
            r1.f13225o = r0
            r1.f13222k = r7
            r1.f13226p = r0
            r1.f13227q = r0
            r1.f13228r = r2
            r1.f13229s = r2
            r1.l = r0
            r1.f13223m = r0
            r1.f13219h = r0
            r1.f13230t = r0
            N8.d r5 = r5.getMetricImpressionLogger()
            if (r5 == 0) goto L14f
            java.lang.String r6 = "-1"
            r5.h(r1, r6)
        L14f:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
            r6 = this;
            z9.f r0 = r6.f48908g0
            java.util.Objects.toString(r0)
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r6.K1()
            r1 = 0
            if (r0 == 0) goto L68
            z9.f r2 = r6.f48908g0
            boolean r0 = r0.isSearchSectionFetched(r2)
            r2 = 1
            if (r0 != r2) goto L68
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r6.K1()
            if (r0 == 0) goto L22
            z9.f r3 = r6.f48908g0
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.getCacheEntities(r3)
            goto L23
        L22:
            r0 = r1
        L23:
            z9.f r3 = r6.f48908g0
            if (r0 == 0) goto L30
            java.util.List r4 = r0.getData()
            if (r4 == 0) goto L30
            r4.size()
        L30:
            java.util.Objects.toString(r3)
            r3 = 0
            if (r0 == 0) goto L41
            java.util.List r4 = r0.getData()
            if (r4 == 0) goto L41
            int r4 = r4.size()
            goto L42
        L41:
            r4 = r3
        L42:
            if (r0 == 0) goto L56
            java.util.List r5 = r0.getData()
            if (r5 == 0) goto L56
            java.lang.Object r5 = p042bi.v.d0(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 == 0) goto L56
            java.lang.String r1 = r5.getTitle()
        L56:
            if (r1 == 0) goto L59
            goto L5a
        L59:
            r2 = r3
        L5a:
            if (r4 <= 0) goto L84
            if (r2 == 0) goto L84
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r6 = r6.f48910i0
            if (r6 == 0) goto L84
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.CACHED
            r6.setData(r0, r1)
            return
        L68:
            z9.f r0 = r6.f48908g0
            java.util.Objects.toString(r0)
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r6.K1()
            if (r0 == 0) goto L79
            z9.f r1 = r6.f48908g0
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r0.getCacheEntities(r1)
        L79:
            com.apple.android.music.search.Search2PageResultsViewModel r0 = r6.K1()
            if (r0 == 0) goto L84
            z9.f r6 = r6.f48908g0
            r0.fetchEntities(r1, r6)
        L84:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r2 = this;
            boolean r0 = r2.canLoadContent()
            if (r0 == 0) goto L29
            r2.removeErrorPage()
            androidx.fragment.app.o r2 = r2.getParentFragment()
        Ld:
            if (r2 == 0) goto L19
            boolean r0 = r2 instanceof com.apple.android.music.common.BaseActivityFragment
            if (r0 == 0) goto L14
            goto L19
        L14:
            androidx.fragment.app.o r2 = r2.getParentFragment()
            goto Ld
        L19:
            r0 = 0
            if (r2 != 0) goto L1d
            goto L24
        L1d:
            boolean r1 = r2 instanceof com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment
            if (r1 == 0) goto L24
            r0 = r2
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r0 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r0
        L24:
            if (r0 == 0) goto L29
            r0.reload()
        L29:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void uncheckCheckboxItemAtPosition(java.lang.String r1, int r2) {
            r0 = this;
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r0 = r0.f48910i0
            if (r0 == 0) goto L7
            r0.notifyModelChanged(r2)
        L7:
            return
    }
}
