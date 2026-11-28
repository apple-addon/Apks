package com.apple.android.music.search.fragments.viewpager;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C3238o;
import com.airbnb.epoxy.c0;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.actionsheet.b0;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.events.ConnectedToCellularEvent;
import com.apple.android.music.events.ConnectedToWifiEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library3.C3696l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.search2.RecentlySearchedViewModel;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import p033b9.C3099m;
import p338q8.AbstractC6007m5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;", "Lcom/apple/android/music/search/fragments/viewpager/v;", "LHa/b;", "LHa/c;", "<init>", "()V", "Lcom/apple/android/music/events/ConnectedToCellularEvent;", "e", "", "onEventMainThread", "(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V", "Lcom/apple/android/music/events/ConnectedToWifiEvent;", "(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2ResultsPageFragment extends v implements Ha.b, Ha.c {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final /* synthetic */ int f48906p0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public AbstractC6007m5 f48907f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public p515z9.f f48908g0 = p515z9.f.NONE;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f48909h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public SearchResultsEpoxyController f48910i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f48911j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public com.apple.android.music.metrics.d f48912k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f48913l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public com.apple.android.music.radio2.v f48914m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public C3696l f48915n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public b0 f48916o0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static Search2ResultsPageFragment a(ComponentCallbacksC2867o componentCallbacksC2867o, p515z9.f searchSectionType, int i10, boolean z10, int i11) {
            kotlin.jvm.internal.l.g(searchSectionType, "searchSectionType");
            Search2ResultsPageFragment search2ResultsPageFragment = new Search2ResultsPageFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("search2_results_section_type", searchSectionType);
            bundle.putInt("search2_results_section_type_position", i10);
            bundle.putBoolean("search2_results_is_library", z10);
            bundle.putInt("intent_key_fragments_to_pop", i11);
            DialogHostFragmentKt.f(componentCallbacksC2867o, bundle);
            search2ResultsPageFragment.setArguments(bundle);
            return search2ResultsPageFragment;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f48918b;

        static {
            int[] iArr = new int[U0.values().length];
            try {
                iArr[U0.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U0.CACHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U0.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[U0.FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f48917a = iArr;
            int[] iArr2 = new int[p515z9.f.values().length];
            try {
                iArr2[p515z9.f.TOP_RESULTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[p515z9.f.ARTISTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[p515z9.f.ALBUMS.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[p515z9.f.SONGS.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[p515z9.f.PLAYLISTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[p515z9.f.RADIO_SHOWS.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[p515z9.f.RADIO_EPISODES.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[p515z9.f.STATIONS.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[p515z9.f.MUSIC_VIDEOS.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[p515z9.f.VIDEO_EXTRAS.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[p515z9.f.CATEGORIES.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[p515z9.f.CURATORS.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[p515z9.f.PROFILES.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[p515z9.f.COMPOSERS.ordinal()] = 14;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[p515z9.f.TV_MOVIES.ordinal()] = 15;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[p515z9.f.RECORD_LABELS.ordinal()] = 16;
            } catch (NoSuchFieldError unused20) {
            }
            f48918b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements c0 {
        public c() {
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(C3238o result) {
            kotlin.jvm.internal.l.g(result, "result");
            Search2ResultsPageFragment search2ResultsPageFragment = Search2ResultsPageFragment.this;
            SearchResultsEpoxyController searchResultsEpoxyController = search2ResultsPageFragment.f48910i0;
            if (searchResultsEpoxyController != null) {
                searchResultsEpoxyController.removeModelBuildListener(this);
            }
            int i10 = Search2ResultsPageFragment.f48906p0;
            Objects.toString(search2ResultsPageFragment.getParentFragment());
            ComponentCallbacksC2867o parentFragment = search2ResultsPageFragment.getParentFragment();
            Search2ResultsPagerFragment search2ResultsPagerFragment = parentFragment instanceof Search2ResultsPagerFragment ? (Search2ResultsPagerFragment) parentFragment : null;
            if (search2ResultsPagerFragment != null) {
                search2ResultsPagerFragment.L1();
            }
        }
    }

    @Override // Da.a
    public final p398t8.c B1() {
        SearchResultsEpoxyController searchResultsEpoxyController = this.f48910i0;
        if (searchResultsEpoxyController != null) {
            return searchResultsEpoxyController.getContainerDownloadProgressListener();
        }
        return null;
    }

    @Override // Ha.c
    public final void C0(MediaEntity item, int i10) {
        J9.a playlistSession;
        kotlin.jvm.internal.l.g(item, "item");
        item.getTitle();
        item.getId();
        Search2PageResultsViewModel search2PageResultsViewModelK1 = K1();
        if (search2PageResultsViewModelK1 == null || (playlistSession = search2PageResultsViewModelK1.getPlaylistSession()) == null) {
            return;
        }
        J9.a.e(playlistSession, item, null, i10, 8);
    }

    @Override // Da.a
    public final void F1(Da.a.EnumC0030a searchType) {
        int i10;
        kotlin.jvm.internal.l.g(searchType, "searchType");
        Objects.toString(this.f48908g0);
        this.f2839X.setVisibility(8);
        Loader loader = this.f2838W;
        if (loader != null) {
            loader.b();
        }
        this.f2840Y.setVisibility(8);
        TextView textView = (TextView) this.f2841Z.findViewById(R.id.search_no_results_text);
        switch (b.f48918b[this.f48908g0.ordinal()]) {
            case 2:
                i10 = R.string.search_no_artist_results;
                break;
            case 3:
                i10 = R.string.search_no_album_results;
                break;
            case 4:
                i10 = R.string.search_no_song_results;
                break;
            case 5:
                i10 = R.string.search_no_playlist_results;
                break;
            case 6:
                i10 = R.string.search_no_radioshow_results;
                break;
            case 7:
                i10 = R.string.search_no_radioepisode_results;
                break;
            case 8:
                i10 = R.string.search_no_station_results;
                break;
            case 9:
                i10 = R.string.search_no_musicvideo_results;
                break;
            case 10:
                i10 = R.string.search_no_video_extra_results;
                break;
            case 11:
                i10 = R.string.search_no_category_results;
                break;
            case 12:
                i10 = R.string.search_no_curator_results;
                break;
            case 13:
                i10 = R.string.search_no_profile_results;
                break;
            default:
                i10 = R.string.search_no_result_title;
                break;
        }
        textView.setText(i10);
        this.f2841Z.setVisibility(0);
    }

    @Override // Da.a
    public final void H1(Da.a.EnumC0030a searchType) {
        kotlin.jvm.internal.l.g(searchType, "searchType");
        super.H1(searchType);
    }

    @Override // com.apple.android.music.search.fragments.viewpager.v
    public final void I1(String str, Da.a.EnumC0030a searchType) {
        kotlin.jvm.internal.l.g(searchType, "searchType");
    }

    public final SearchResultsResponse.SearchSectionResultResponse J1(SearchResultsResponse searchResultsResponse) {
        switch (b.f48918b[this.f48908g0.ordinal()]) {
            case 1:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getTop();
                }
                return null;
            case 2:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getArtist();
                }
                return null;
            case 3:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getAlbum();
                }
                return null;
            case 4:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getSong();
                }
                return null;
            case 5:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getPlaylist();
                }
                return null;
            case 6:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getRadio_show();
                }
                return null;
            case 7:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getRadio_episode();
                }
                return null;
            case 8:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getStation();
                }
                return null;
            case 9:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getMusic_video();
                }
                return null;
            case 10:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getVideo_extra();
                }
                return null;
            case 11:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getCategory();
                }
                return null;
            case 12:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getCurator();
                }
                return null;
            case 13:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getProfile();
                }
                return null;
            case 14:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getComposer();
                }
                return null;
            case 15:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getTv_movies();
                }
                return null;
            case 16:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getRecord_label();
                }
                return null;
            default:
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getTop();
                }
                return null;
        }
    }

    public final Search2PageResultsViewModel K1() {
        Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) getParentFragment();
        if (search2ResultsPagerFragment != null) {
            return search2ResultsPagerFragment.K1();
        }
        return null;
    }

    @Override // Ha.c
    public final void U0(MediaEntity item) {
        J9.a playlistSession;
        kotlin.jvm.internal.l.g(item, "item");
        item.toString();
        Search2PageResultsViewModel search2PageResultsViewModelK1 = K1();
        if (search2PageResultsViewModelK1 == null || (playlistSession = search2PageResultsViewModelK1.getPlaylistSession()) == null) {
            return;
        }
        playlistSession.n(item, null);
    }

    @Override // Ha.b
    public final void Y(MediaEntity mediaEntity) {
        Search2PageResultsViewModel search2PageResultsViewModelK1;
        Long persistentId = mediaEntity.getPersistentId();
        if ((persistentId == null || persistentId.longValue() <= 0) && (search2PageResultsViewModelK1 = K1()) != null) {
            search2PageResultsViewModelK1.getPid(mediaEntity);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // Ha.b
    public final void c0() {
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                com.apple.android.music.common.r.u0(requireActivity());
                return;
            }
        }
        notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final N8.d getF26924a() {
        if (this.f48913l0) {
            return this.f48912k0;
        }
        return null;
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        return A.b.e("Search_", this.f48908g0.g());
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        Meta searchResultsMeta;
        Metrics metrics;
        HashMap<String, Object> map = new HashMap<>();
        SearchResultsEpoxyController searchResultsEpoxyController = this.f48910i0;
        boolean z10 = false;
        if (searchResultsEpoxyController != null && searchResultsEpoxyController.hasResults()) {
            z10 = true;
        }
        map.put("hasResults", Boolean.valueOf(z10));
        Search2PageResultsViewModel search2PageResultsViewModelK1 = K1();
        String dataSetId = (search2PageResultsViewModelK1 == null || (searchResultsMeta = search2PageResultsViewModelK1.getSearchResultsMeta()) == null || (metrics = searchResultsMeta.getMetrics()) == null) ? null : metrics.getDataSetId();
        if (dataSetId != null) {
            map.put("dataSetId", dataSetId);
        }
        return map;
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return this.f48908g0.g();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageSearchTerm() {
        SearchViewModel<Object> searchViewModel = this.f2844c0;
        if (searchViewModel != null) {
            return searchViewModel.getNewSearchTerm();
        }
        return null;
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Search";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        if (this.f48911j0) {
            return null;
        }
        SearchResultsEpoxyController searchResultsEpoxyController = this.f48910i0;
        String currentPageUrl = searchResultsEpoxyController != null ? searchResultsEpoxyController.getCurrentPageUrl() : null;
        if (currentPageUrl != null) {
            return currentPageUrl;
        }
        Search2PageResultsViewModel search2PageResultsViewModelK1 = K1();
        if (search2PageResultsViewModelK1 != null) {
            return search2PageResultsViewModelK1.getPageUrl();
        }
        return null;
    }

    @Override // Ha.c
    public final Boolean isItemInSession(MediaEntity mediaEntity) {
        J9.a playlistSession;
        mediaEntity.toString();
        Search2PageResultsViewModel search2PageResultsViewModelK1 = K1();
        if (search2PageResultsViewModelK1 == null || (playlistSession = search2PageResultsViewModelK1.getPlaylistSession()) == null) {
            return null;
        }
        return Boolean.valueOf(playlistSession.f(mediaEntity));
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: isMetricEnabled, reason: from getter */
    public final boolean getF48888h0() {
        return this.f48913l0;
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return this.f48913l0;
    }

    @Override // Ha.b
    public final void o(MediaEntity mediaEntity) {
        if (mediaEntity == null || getActivity() == null || isFragmentFinishing()) {
            return;
        }
        Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) getParentFragment();
        RecentlySearchedViewModel recentlySearchedViewModel = search2ResultsPagerFragment != null ? (RecentlySearchedViewModel) search2ResultsPagerFragment.f48934s0.getValue() : null;
        if (recentlySearchedViewModel != null) {
            recentlySearchedViewModel.addToRecentlySearched(mediaEntity);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        SearchResultsEpoxyController searchResultsEpoxyController = this.f48910i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.onAddToLibrarySuccessMLEvent(e10);
        }
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        Resources resources;
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            resources.getStringArray(R.array.search_results_categories);
        }
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get("search2_results_section_type") : null;
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type com.apple.android.music.mediaapi.others.SearchSectionType");
        this.f48908g0 = (p515z9.f) obj;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            this.f48909h0 = arguments2.getInt("search2_results_section_type_position");
        }
        Bundle arguments3 = getArguments();
        this.f48911j0 = arguments3 != null && arguments3.getBoolean("search2_results_is_library", false);
        this.f48913l0 = this.f48908g0 == p515z9.f.TOP_RESULTS;
        super.onCreate(bundle);
        Objects.toString(this.f48908g0);
        this.f2845d0.setPageRequestTime(System.currentTimeMillis());
        Objects.toString(K1());
        Search2PageResultsViewModel search2PageResultsViewModelK1 = K1();
        if (search2PageResultsViewModelK1 != null) {
            search2PageResultsViewModelK1.setAddMusicMode(isAddMusicToPlaylistMode());
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        this.f48907f0 = (AbstractC6007m5) androidx.databinding.g.d(inflater, R.layout.fragment_search, viewGroup, false, androidx.databinding.g.f30585b);
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.c(arguments)) {
            float dimension = getResources().getDimension(R.dimen.favorite_icon_width_16);
            float dimension2 = getResources().getDimension(R.dimen.playlist_item_margin_horizontal);
            AbstractC6007m5 abstractC6007m5 = this.f48907f0;
            if (abstractC6007m5 != null) {
                abstractC6007m5.o0(Float.valueOf(dimension2 - dimension));
            }
        }
        Bundle arguments2 = getArguments();
        int i10 = arguments2 != null ? arguments2.getInt("intent_key_fragments_to_pop", 0) : 0;
        Ga.a aVar = new Ga.a(this.f48911j0, this);
        aVar.f41705y = i10;
        Search2PageResultsViewModel search2PageResultsViewModelK1 = K1();
        J9.a playlistSession = search2PageResultsViewModelK1 != null ? search2PageResultsViewModelK1.getPlaylistSession() : null;
        if (playlistSession != null) {
            aVar.f41695b = playlistSession;
        }
        aVar.f5232Y = this.f48908g0.e();
        aVar.f5233Z = Integer.valueOf(this.f48909h0);
        boolean z10 = this.f48911j0;
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        SearchResultsEpoxyController searchResultsEpoxyController = new SearchResultsEpoxyController(this, this, aVar, z10, viewLifecycleOwner);
        this.f48910i0 = searchResultsEpoxyController;
        searchResultsEpoxyController.setAddMusicMode(isAddMusicToPlaylistMode());
        SearchResultsEpoxyController searchResultsEpoxyController2 = this.f48910i0;
        if (searchResultsEpoxyController2 != null) {
            searchResultsEpoxyController2.setMParentId(this.f48908g0.e());
        }
        SearchResultsEpoxyController searchResultsEpoxyController3 = this.f48910i0;
        if (searchResultsEpoxyController3 != null) {
            searchResultsEpoxyController3.setMSearchSectionType(this.f48908g0);
        }
        this.f48914m0 = new com.apple.android.music.radio2.v(this, 1);
        this.f48915n0 = new C3696l(this, 2);
        this.f48916o0 = new b0(this, 3);
        AbstractC6007m5 abstractC6007m6 = this.f48907f0;
        if (abstractC6007m6 != null) {
            return abstractC6007m6.f30564d;
        }
        return null;
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        this.f48910i0 = null;
        this.f48907f0 = null;
        super.onDestroyView();
    }

    public final void onEventMainThread(ConnectedToCellularEvent e10) {
        Objects.toString(e10);
        if (this.errorPage != null) {
            reload();
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        SearchResultsEpoxyController searchResultsEpoxyController = this.f48910i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.onRemoveFromLibraryFailedMLEvent(e10);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        SearchResultsEpoxyController searchResultsEpoxyController = this.f48910i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.onRemoveFromLibrarySuccessMLEvent(e10);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        SearchResultsEpoxyController searchResultsEpoxyController = this.f48910i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.onRemoveOfflineAvailableSuccessMLEvent(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        this.f48908g0.getClass();
        RecyclerView recyclerView = this.f2835T;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        String strE = this.f48908g0.e();
        N8.c cVar = new N8.c();
        new ArrayList();
        cVar.f13212a = strE;
        cVar.f13213b = 0;
        cVar.f13214c = "SearchResultSection";
        cVar.f13215d = null;
        cVar.f13216e = 0;
        cVar.f13217f = arrayList;
        cVar.f13218g = null;
        cVar.f13220i = null;
        cVar.f13221j = null;
        cVar.f13224n = null;
        cVar.f13225o = null;
        cVar.f13222k = arrayList2;
        cVar.f13226p = null;
        cVar.f13227q = null;
        cVar.f13228r = false;
        cVar.f13229s = false;
        cVar.l = null;
        cVar.f13223m = null;
        cVar.f13219h = null;
        cVar.f13230t = null;
        N8.d metricImpressionLogger = getF26924a();
        if (metricImpressionLogger != null) {
            metricImpressionLogger.h(cVar, "SearchResults");
        }
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        if (this.f48912k0 == null) {
            this.f48912k0 = new com.apple.android.music.metrics.d();
        }
        com.apple.android.music.metrics.d dVar = this.f48912k0;
        if (dVar != null) {
            dVar.a(this.f2835T);
        }
        SearchResultsEpoxyController searchResultsEpoxyController = this.f48910i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.setImpressionLogger(this.f48912k0);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        N8.c cVar = new N8.c();
        new ArrayList();
        cVar.f13212a = "SearchResults";
        cVar.f13213b = 0;
        cVar.f13214c = "SearchResults";
        cVar.f13215d = null;
        cVar.f13216e = 0;
        cVar.f13217f = arrayList;
        cVar.f13218g = null;
        cVar.f13220i = null;
        cVar.f13221j = null;
        cVar.f13224n = null;
        cVar.f13225o = null;
        cVar.f13222k = arrayList2;
        cVar.f13226p = null;
        cVar.f13227q = null;
        cVar.f13228r = false;
        cVar.f13229s = false;
        cVar.l = null;
        cVar.f13223m = null;
        cVar.f13219h = null;
        cVar.f13230t = null;
        N8.d metricImpressionLogger = getF26924a();
        if (metricImpressionLogger != null) {
            metricImpressionLogger.h(cVar, "SearchResultsController");
        }
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        this.f48908g0.getClass();
        com.apple.android.music.metrics.d dVar = this.f48912k0;
        if (dVar != null) {
            dVar.m(this.f2835T);
        }
        PageRenderEvent pageRenderEvent = this.f2845d0;
        if (pageRenderEvent != null) {
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            pageRenderEvent.collectData();
            com.apple.android.music.metrics.f.f().d(pageRenderEvent);
        }
    }

    @Override // com.apple.android.music.search.fragments.viewpager.v, Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        Search2PageResultsViewModel search2PageResultsViewModelK1;
        MutableLiveData<MediaEntity> pidLiveData;
        Search2PageResultsViewModel search2PageResultsViewModelK2;
        MutableLiveData<T0<Search2PageResultsViewModel.c>> parsedEntitiesLiveData;
        Search2PageResultsViewModel search2PageResultsViewModelK3;
        MutableLiveData<T0<Search2PageResultsViewModel.d>> searchResultsPageLiveData;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        D1();
        Objects.toString(this.f48908g0);
        com.apple.android.music.radio2.v vVar = this.f48914m0;
        if (vVar != null && (search2PageResultsViewModelK3 = K1()) != null && (searchResultsPageLiveData = search2PageResultsViewModelK3.getSearchResultsPageLiveData()) != null) {
            searchResultsPageLiveData.observe(getViewLifecycleOwner(), vVar);
        }
        C3696l c3696l = this.f48915n0;
        if (c3696l != null && (search2PageResultsViewModelK2 = K1()) != null && (parsedEntitiesLiveData = search2PageResultsViewModelK2.getParsedEntitiesLiveData()) != null) {
            parsedEntitiesLiveData.observe(getViewLifecycleOwner(), c3696l);
        }
        b0 b0Var = this.f48916o0;
        if (b0Var != null && (search2PageResultsViewModelK1 = K1()) != null && (pidLiveData = search2PageResultsViewModelK1.getPidLiveData()) != null) {
            pidLiveData.observe(getViewLifecycleOwner(), b0Var);
        }
        Search2PageResultsViewModel search2PageResultsViewModelK4 = K1();
        if (search2PageResultsViewModelK4 != null) {
            search2PageResultsViewModelK4.setAddMusicMode(isAddMusicToPlaylistMode());
        }
        V7.c cVar = new V7.c(getResources().getDimension(R.dimen.padding_20), getContext());
        Context context = getContext();
        if (context != null) {
            cVar.f23515a.setColor(context.getColor(R.color.translucent_separator_color));
        }
        cVar.f23516b = (int) TypedValue.applyDimension(1, 0.5f, getResources().getDisplayMetrics());
        this.f2835T.g(cVar);
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        RecyclerView recyclerView = this.f2835T;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        SearchResultsEpoxyController searchResultsEpoxyController = this.f48910i0;
        recyclerView.setAdapter(searchResultsEpoxyController != null ? searchResultsEpoxyController.getAdapter() : null);
        if (!isAddMusicToPlaylistMode()) {
            androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(recyclerView, viewLifecycleOwner, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
        }
        if (!isAddMusicToPlaylistMode()) {
            Drawable drawable = Ia.d.f7557a;
            Ia.d.a.b(this.f2835T, this.f48910i0);
        }
        C2916n.b(C3890e.f46365g, null, 3).observe(getViewLifecycleOwner(), new Search2ResultsPageFragment$sam$androidx_lifecycle_Observer$0(new C3099m(this, 4)));
        refreshViews();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        N8.c cVar2 = new N8.c();
        new ArrayList();
        cVar2.f13212a = "SearchResultsController";
        cVar2.f13213b = 0;
        cVar2.f13214c = "SearchResultsController";
        cVar2.f13215d = null;
        cVar2.f13216e = 0;
        cVar2.f13217f = arrayList;
        cVar2.f13218g = null;
        cVar2.f13220i = null;
        cVar2.f13221j = null;
        cVar2.f13224n = null;
        cVar2.f13225o = null;
        cVar2.f13222k = arrayList2;
        cVar2.f13226p = null;
        cVar2.f13227q = null;
        cVar2.f13228r = false;
        cVar2.f13229s = false;
        cVar2.l = null;
        cVar2.f13223m = null;
        cVar2.f13219h = null;
        cVar2.f13230t = null;
        N8.d metricImpressionLogger = getF26924a();
        if (metricImpressionLogger != null) {
            metricImpressionLogger.h(cVar2, "-1");
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        SearchResultsEpoxyController searchResultsEpoxyController;
        List<MediaEntity> data;
        MediaEntity mediaEntity;
        List<MediaEntity> data2;
        List<MediaEntity> data3;
        Objects.toString(this.f48908g0);
        Search2PageResultsViewModel search2PageResultsViewModelK1 = K1();
        title = null;
        title = null;
        String title = null;
        if (search2PageResultsViewModelK1 != null) {
            if (search2PageResultsViewModelK1.isSearchSectionFetched(this.f48908g0)) {
                Search2PageResultsViewModel search2PageResultsViewModelK2 = K1();
                SearchResultsResponse.SearchSectionResultResponse cacheEntities = search2PageResultsViewModelK2 != null ? search2PageResultsViewModelK2.getCacheEntities(this.f48908g0) : null;
                p515z9.f fVar = this.f48908g0;
                if (cacheEntities != null && (data3 = cacheEntities.getData()) != null) {
                    data3.size();
                }
                Objects.toString(fVar);
                int size = (cacheEntities == null || (data2 = cacheEntities.getData()) == null) ? 0 : data2.size();
                if (cacheEntities != null && (data = cacheEntities.getData()) != null && (mediaEntity = (MediaEntity) p042bi.v.d0(data)) != null) {
                    title = mediaEntity.getTitle();
                }
                boolean z10 = title != null;
                if (size <= 0 || !z10 || (searchResultsEpoxyController = this.f48910i0) == null) {
                    return;
                }
                searchResultsEpoxyController.setData(cacheEntities, U0.CACHED);
                return;
            }
        }
        Objects.toString(this.f48908g0);
        Search2PageResultsViewModel search2PageResultsViewModelK3 = K1();
        SearchResultsResponse.SearchSectionResultResponse cacheEntities2 = search2PageResultsViewModelK3 != null ? search2PageResultsViewModelK3.getCacheEntities(this.f48908g0) : null;
        Search2PageResultsViewModel search2PageResultsViewModelK4 = K1();
        if (search2PageResultsViewModelK4 != null) {
            search2PageResultsViewModelK4.fetchEntities(cacheEntities2, this.f48908g0);
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        if (canLoadContent()) {
            removeErrorPage();
            ComponentCallbacksC2867o parentFragment = getParentFragment();
            while (parentFragment != null && !(parentFragment instanceof BaseActivityFragment)) {
                parentFragment = parentFragment.getParentFragment();
            }
            SearchLandingFragment searchLandingFragment = null;
            if (parentFragment != null && (parentFragment instanceof SearchLandingFragment)) {
                searchLandingFragment = (SearchLandingFragment) parentFragment;
            }
            if (searchLandingFragment != null) {
                searchLandingFragment.reload();
            }
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void uncheckCheckboxItemAtPosition(String str, int i10) {
        SearchResultsEpoxyController searchResultsEpoxyController = this.f48910i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.notifyModelChanged(i10);
        }
    }

    public final void onEventMainThread(ConnectedToWifiEvent e10) {
        Objects.toString(e10);
        if (this.errorPage != null) {
            reload();
        }
    }

    @Override // Ha.b
    public final void j0() {
    }

    @Override // Ha.b
    public final void l0(Search2Hint search2Hint) {
    }
}
