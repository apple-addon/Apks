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
import androidx.databinding.C8878g;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10083v;
import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.InterfaceC10413c0;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.actionsheet.C11658b0;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.events.ConnectedToCellularEvent;
import com.apple.android.music.events.ConnectedToWifiEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library3.C12996l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.metrics.C13333d;
import com.apple.android.music.metrics.C13335f;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.radio2.C14261v;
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
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p076Da.AbstractC0841a;
import p140Ga.C1626a;
import p160Ha.InterfaceC1911b;
import p160Ha.InterfaceC1912c;
import p181Ia.C2347d;
import p201J9.InterfaceC2854a;
import p282N8.C3931c;
import p282N8.C3932d;
import p347Qb.C4777a;
import p445V7.C7050c;
import p567b9.C9892m;
import p829q8.AbstractC22531m5;
import p881t8.InterfaceC23302c;
import p993z9.EnumC25768f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\f¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;", "Lcom/apple/android/music/search/fragments/viewpager/v;", "LHa/b;", "LHa/c;", "<init>", "()V", "Lcom/apple/android/music/events/ConnectedToCellularEvent;", "e", "", "onEventMainThread", "(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V", "Lcom/apple/android/music/events/ConnectedToWifiEvent;", "(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Search2ResultsPageFragment extends AbstractC14739v implements InterfaceC1911b, InterfaceC1912c {

    /* JADX INFO: renamed from: p0 */
    public static final /* synthetic */ int f50271p0 = 0;

    /* JADX INFO: renamed from: f0 */
    public AbstractC22531m5 f50272f0;

    /* JADX INFO: renamed from: g0 */
    public EnumC25768f f50273g0 = EnumC25768f.NONE;

    /* JADX INFO: renamed from: h0 */
    public int f50274h0;

    /* JADX INFO: renamed from: i0 */
    public SearchResultsEpoxyController f50275i0;

    /* JADX INFO: renamed from: j0 */
    public boolean f50276j0;

    /* JADX INFO: renamed from: k0 */
    public C13333d f50277k0;

    /* JADX INFO: renamed from: l0 */
    public boolean f50278l0;

    /* JADX INFO: renamed from: m0 */
    public C14261v f50279m0;

    /* JADX INFO: renamed from: n0 */
    public C12996l f50280n0;

    /* JADX INFO: renamed from: o0 */
    public C11658b0 f50281o0;

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14695a {
        /* JADX INFO: renamed from: a */
        public static Search2ResultsPageFragment m18902a(ComponentCallbacksC9028o componentCallbacksC9028o, EnumC25768f searchSectionType, int i10, boolean z10, int i11) {
            C19981l.m26525g(searchSectionType, "searchSectionType");
            Search2ResultsPageFragment search2ResultsPageFragment = new Search2ResultsPageFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("search2_results_section_type", searchSectionType);
            bundle.putInt("search2_results_section_type_position", i10);
            bundle.putBoolean("search2_results_is_library", z10);
            bundle.putInt("intent_key_fragments_to_pop", i11);
            DialogHostFragmentKt.m15263f(componentCallbacksC9028o, bundle);
            search2ResultsPageFragment.setArguments(bundle);
            return search2ResultsPageFragment;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14696b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50282a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f50283b;

        static {
            int[] iArr = new int[EnumC11592U0.values().length];
            try {
                iArr[EnumC11592U0.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11592U0.CACHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11592U0.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11592U0.FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f50282a = iArr;
            int[] iArr2 = new int[EnumC25768f.values().length];
            try {
                iArr2[EnumC25768f.TOP_RESULTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC25768f.ARTISTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC25768f.ALBUMS.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC25768f.SONGS.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC25768f.PLAYLISTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC25768f.RADIO_SHOWS.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC25768f.RADIO_EPISODES.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[EnumC25768f.STATIONS.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[EnumC25768f.MUSIC_VIDEOS.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[EnumC25768f.VIDEO_EXTRAS.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[EnumC25768f.CATEGORIES.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[EnumC25768f.CURATORS.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[EnumC25768f.PROFILES.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[EnumC25768f.COMPOSERS.ordinal()] = 14;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[EnumC25768f.TV_MOVIES.ordinal()] = 15;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[EnumC25768f.RECORD_LABELS.ordinal()] = 16;
            } catch (NoSuchFieldError unused20) {
            }
            f50283b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14697c implements InterfaceC10413c0 {
        public C14697c() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10413c0
        /* JADX INFO: renamed from: a */
        public final void mo14940a(C10438o result) {
            C19981l.m26525g(result, "result");
            Search2ResultsPageFragment search2ResultsPageFragment = Search2ResultsPageFragment.this;
            SearchResultsEpoxyController searchResultsEpoxyController = search2ResultsPageFragment.f50275i0;
            if (searchResultsEpoxyController != null) {
                searchResultsEpoxyController.removeModelBuildListener(this);
            }
            int i10 = Search2ResultsPageFragment.f50271p0;
            Objects.toString(search2ResultsPageFragment.getParentFragment());
            ComponentCallbacksC9028o parentFragment = search2ResultsPageFragment.getParentFragment();
            Search2ResultsPagerFragment search2ResultsPagerFragment = parentFragment instanceof Search2ResultsPagerFragment ? (Search2ResultsPagerFragment) parentFragment : null;
            if (search2ResultsPagerFragment != null) {
                search2ResultsPagerFragment.m18906L1();
            }
        }
    }

    @Override // p076Da.AbstractC0841a
    /* JADX INFO: renamed from: B1 */
    public final InterfaceC23302c mo1492B1() {
        SearchResultsEpoxyController searchResultsEpoxyController = this.f50275i0;
        if (searchResultsEpoxyController != null) {
            return searchResultsEpoxyController.getContainerDownloadProgressListener();
        }
        return null;
    }

    @Override // p160Ha.InterfaceC1912c
    /* JADX INFO: renamed from: C0 */
    public final void mo3212C0(MediaEntity item, int i10) {
        InterfaceC2854a playlistSession;
        C19981l.m26525g(item, "item");
        item.getTitle();
        item.getId();
        Search2PageResultsViewModel search2PageResultsViewModelM18901K1 = m18901K1();
        if (search2PageResultsViewModelM18901K1 == null || (playlistSession = search2PageResultsViewModelM18901K1.getPlaylistSession()) == null) {
            return;
        }
        InterfaceC2854a.m4701e(playlistSession, item, null, i10, 8);
    }

    @Override // p076Da.AbstractC0841a
    /* JADX INFO: renamed from: F1 */
    public final void mo1496F1(AbstractC0841a.a searchType) {
        int i10;
        C19981l.m26525g(searchType, "searchType");
        Objects.toString(this.f50273g0);
        this.f2841X.setVisibility(8);
        Loader loader = this.f2840W;
        if (loader != null) {
            loader.m16160b();
        }
        this.f2842Y.setVisibility(8);
        TextView textView = (TextView) this.f2843Z.findViewById(R.id.search_no_results_text);
        switch (C14696b.f50283b[this.f50273g0.ordinal()]) {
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
        this.f2843Z.setVisibility(0);
    }

    @Override // p076Da.AbstractC0841a
    /* JADX INFO: renamed from: H1 */
    public final void mo1498H1(AbstractC0841a.a searchType) {
        C19981l.m26525g(searchType, "searchType");
        super.mo1498H1(searchType);
    }

    @Override // com.apple.android.music.search.fragments.viewpager.AbstractC14739v
    /* JADX INFO: renamed from: I1 */
    public final void mo18896I1(String str, AbstractC0841a.a searchType) {
        C19981l.m26525g(searchType, "searchType");
    }

    /* JADX INFO: renamed from: J1 */
    public final SearchResultsResponse.SearchSectionResultResponse m18900J1(SearchResultsResponse searchResultsResponse) {
        switch (C14696b.f50283b[this.f50273g0.ordinal()]) {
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

    /* JADX INFO: renamed from: K1 */
    public final Search2PageResultsViewModel m18901K1() {
        Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) getParentFragment();
        if (search2ResultsPagerFragment != null) {
            return search2ResultsPagerFragment.m18905K1();
        }
        return null;
    }

    @Override // p160Ha.InterfaceC1912c
    /* JADX INFO: renamed from: U0 */
    public final void mo3213U0(MediaEntity item) {
        InterfaceC2854a playlistSession;
        C19981l.m26525g(item, "item");
        item.toString();
        Search2PageResultsViewModel search2PageResultsViewModelM18901K1 = m18901K1();
        if (search2PageResultsViewModelM18901K1 == null || (playlistSession = search2PageResultsViewModelM18901K1.getPlaylistSession()) == null) {
            return;
        }
        playlistSession.mo3689n(item, null);
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: Y */
    public final void mo3207Y(MediaEntity mediaEntity) {
        Search2PageResultsViewModel search2PageResultsViewModelM18901K1;
        Long persistentId = mediaEntity.getPersistentId();
        if ((persistentId == null || persistentId.longValue() <= 0) && (search2PageResultsViewModelM18901K1 = m18901K1()) != null) {
            search2PageResultsViewModelM18901K1.getPid(mediaEntity);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: c0 */
    public final void mo3208c0() {
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7056j()) {
                C11931r.m16059u0(requireActivity());
                return;
            }
        }
        notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final C3932d getF27290a() {
        if (this.f50278l0) {
            return this.f50277k0;
        }
        return null;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return C0001b.m5e("Search_", this.f50273g0.m32192g());
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        Meta searchResultsMeta;
        Metrics metrics;
        HashMap<String, Object> map = new HashMap<>();
        SearchResultsEpoxyController searchResultsEpoxyController = this.f50275i0;
        boolean z10 = false;
        if (searchResultsEpoxyController != null && searchResultsEpoxyController.hasResults()) {
            z10 = true;
        }
        map.put("hasResults", Boolean.valueOf(z10));
        Search2PageResultsViewModel search2PageResultsViewModelM18901K1 = m18901K1();
        String dataSetId = (search2PageResultsViewModelM18901K1 == null || (searchResultsMeta = search2PageResultsViewModelM18901K1.getSearchResultsMeta()) == null || (metrics = searchResultsMeta.getMetrics()) == null) ? null : metrics.getDataSetId();
        if (dataSetId != null) {
            map.put("dataSetId", dataSetId);
        }
        return map;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return this.f50273g0.m32192g();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageSearchTerm() {
        SearchViewModel<Object> searchViewModel = this.f2846c0;
        if (searchViewModel != null) {
            return searchViewModel.getNewSearchTerm();
        }
        return null;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Search";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        if (this.f50276j0) {
            return null;
        }
        SearchResultsEpoxyController searchResultsEpoxyController = this.f50275i0;
        String currentPageUrl = searchResultsEpoxyController != null ? searchResultsEpoxyController.getCurrentPageUrl() : null;
        if (currentPageUrl != null) {
            return currentPageUrl;
        }
        Search2PageResultsViewModel search2PageResultsViewModelM18901K1 = m18901K1();
        if (search2PageResultsViewModelM18901K1 != null) {
            return search2PageResultsViewModelM18901K1.getPageUrl();
        }
        return null;
    }

    @Override // p160Ha.InterfaceC1912c
    public final Boolean isItemInSession(MediaEntity mediaEntity) {
        InterfaceC2854a playlistSession;
        mediaEntity.toString();
        Search2PageResultsViewModel search2PageResultsViewModelM18901K1 = m18901K1();
        if (search2PageResultsViewModelM18901K1 == null || (playlistSession = search2PageResultsViewModelM18901K1.getPlaylistSession()) == null) {
            return null;
        }
        return Boolean.valueOf(playlistSession.mo3681f(mediaEntity));
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled, reason: from getter */
    public final boolean getF50253h0() {
        return this.f50278l0;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return this.f50278l0;
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: o */
    public final void mo3211o(MediaEntity mediaEntity) {
        if (mediaEntity == null || getActivity() == null || isFragmentFinishing()) {
            return;
        }
        Search2ResultsPagerFragment search2ResultsPagerFragment = (Search2ResultsPagerFragment) getParentFragment();
        RecentlySearchedViewModel recentlySearchedViewModel = search2ResultsPagerFragment != null ? (RecentlySearchedViewModel) search2ResultsPagerFragment.f50299s0.getValue() : null;
        if (recentlySearchedViewModel != null) {
            recentlySearchedViewModel.addToRecentlySearched(mediaEntity);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        SearchResultsEpoxyController searchResultsEpoxyController = this.f50275i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.onAddToLibrarySuccessMLEvent(e10);
        }
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        Resources resources;
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            resources.getStringArray(R.array.search_results_categories);
        }
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get("search2_results_section_type") : null;
        C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.mediaapi.others.SearchSectionType");
        this.f50273g0 = (EnumC25768f) obj;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            this.f50274h0 = arguments2.getInt("search2_results_section_type_position");
        }
        Bundle arguments3 = getArguments();
        this.f50276j0 = arguments3 != null && arguments3.getBoolean("search2_results_is_library", false);
        this.f50278l0 = this.f50273g0 == EnumC25768f.TOP_RESULTS;
        super.onCreate(bundle);
        Objects.toString(this.f50273g0);
        this.f2847d0.setPageRequestTime(System.currentTimeMillis());
        Objects.toString(m18901K1());
        Search2PageResultsViewModel search2PageResultsViewModelM18901K1 = m18901K1();
        if (search2PageResultsViewModelM18901K1 != null) {
            search2PageResultsViewModelM18901K1.setAddMusicMode(isAddMusicToPlaylistMode());
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        this.f50272f0 = (AbstractC22531m5) C8878g.m11715d(inflater, R.layout.fragment_search, viewGroup, false, C8878g.f31039b);
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.m15260c(arguments)) {
            float dimension = getResources().getDimension(R.dimen.favorite_icon_width_16);
            float dimension2 = getResources().getDimension(R.dimen.playlist_item_margin_horizontal);
            AbstractC22531m5 abstractC22531m5 = this.f50272f0;
            if (abstractC22531m5 != null) {
                abstractC22531m5.mo28981o0(Float.valueOf(dimension2 - dimension));
            }
        }
        Bundle arguments2 = getArguments();
        int i10 = arguments2 != null ? arguments2.getInt("intent_key_fragments_to_pop", 0) : 0;
        C1626a c1626a = new C1626a(this.f50276j0, this);
        c1626a.f42899y = i10;
        Search2PageResultsViewModel search2PageResultsViewModelM18901K1 = m18901K1();
        InterfaceC2854a playlistSession = search2PageResultsViewModelM18901K1 != null ? search2PageResultsViewModelM18901K1.getPlaylistSession() : null;
        if (playlistSession != null) {
            c1626a.f42888b = playlistSession;
        }
        c1626a.f5270Y = this.f50273g0.m32191e();
        c1626a.f5271Z = Integer.valueOf(this.f50274h0);
        boolean z10 = this.f50276j0;
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        SearchResultsEpoxyController searchResultsEpoxyController = new SearchResultsEpoxyController(this, this, c1626a, z10, viewLifecycleOwner);
        this.f50275i0 = searchResultsEpoxyController;
        searchResultsEpoxyController.setAddMusicMode(isAddMusicToPlaylistMode());
        SearchResultsEpoxyController searchResultsEpoxyController2 = this.f50275i0;
        if (searchResultsEpoxyController2 != null) {
            searchResultsEpoxyController2.setMParentId(this.f50273g0.m32191e());
        }
        SearchResultsEpoxyController searchResultsEpoxyController3 = this.f50275i0;
        if (searchResultsEpoxyController3 != null) {
            searchResultsEpoxyController3.setMSearchSectionType(this.f50273g0);
        }
        this.f50279m0 = new C14261v(this, 1);
        this.f50280n0 = new C12996l(this, 2);
        this.f50281o0 = new C11658b0(this, 3);
        AbstractC22531m5 abstractC22531m6 = this.f50272f0;
        if (abstractC22531m6 != null) {
            return abstractC22531m6.f31017d;
        }
        return null;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        this.f50275i0 = null;
        this.f50272f0 = null;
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
        C19981l.m26525g(e10, "e");
        SearchResultsEpoxyController searchResultsEpoxyController = this.f50275i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.onRemoveFromLibraryFailedMLEvent(e10);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        SearchResultsEpoxyController searchResultsEpoxyController = this.f50275i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.onRemoveFromLibrarySuccessMLEvent(e10);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        SearchResultsEpoxyController searchResultsEpoxyController = this.f50275i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.onRemoveOfflineAvailableSuccessMLEvent(e10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        this.f50273g0.getClass();
        RecyclerView recyclerView = this.f2837T;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        String strM32191e = this.f50273g0.m32191e();
        C3931c c3931c = new C3931c();
        new ArrayList();
        c3931c.f13379a = strM32191e;
        c3931c.f13380b = 0;
        c3931c.f13381c = "SearchResultSection";
        c3931c.f13382d = null;
        c3931c.f13383e = 0;
        c3931c.f13384f = arrayList;
        c3931c.f13385g = null;
        c3931c.f13387i = null;
        c3931c.f13388j = null;
        c3931c.f13392n = null;
        c3931c.f13393o = null;
        c3931c.f13389k = arrayList2;
        c3931c.f13394p = null;
        c3931c.f13395q = null;
        c3931c.f13396r = false;
        c3931c.f13397s = false;
        c3931c.f13390l = null;
        c3931c.f13391m = null;
        c3931c.f13386h = null;
        c3931c.f13398t = null;
        C3932d metricImpressionLogger = getF27290a();
        if (metricImpressionLogger != null) {
            metricImpressionLogger.m6035h(c3931c, "SearchResults");
        }
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        if (this.f50277k0 == null) {
            this.f50277k0 = new C13333d();
        }
        C13333d c13333d = this.f50277k0;
        if (c13333d != null) {
            c13333d.m6028a(this.f2837T);
        }
        SearchResultsEpoxyController searchResultsEpoxyController = this.f50275i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.setImpressionLogger(this.f50277k0);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        C3931c c3931c = new C3931c();
        new ArrayList();
        c3931c.f13379a = "SearchResults";
        c3931c.f13380b = 0;
        c3931c.f13381c = "SearchResults";
        c3931c.f13382d = null;
        c3931c.f13383e = 0;
        c3931c.f13384f = arrayList;
        c3931c.f13385g = null;
        c3931c.f13387i = null;
        c3931c.f13388j = null;
        c3931c.f13392n = null;
        c3931c.f13393o = null;
        c3931c.f13389k = arrayList2;
        c3931c.f13394p = null;
        c3931c.f13395q = null;
        c3931c.f13396r = false;
        c3931c.f13397s = false;
        c3931c.f13390l = null;
        c3931c.f13391m = null;
        c3931c.f13386h = null;
        c3931c.f13398t = null;
        C3932d metricImpressionLogger = getF27290a();
        if (metricImpressionLogger != null) {
            metricImpressionLogger.m6035h(c3931c, "SearchResultsController");
        }
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        this.f50273g0.getClass();
        C13333d c13333d = this.f50277k0;
        if (c13333d != null) {
            c13333d.m6040m(this.f2837T);
        }
        PageRenderEvent pageRenderEvent = this.f2847d0;
        if (pageRenderEvent != null) {
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            pageRenderEvent.collectData();
            C13335f.m16940f().m6046d(pageRenderEvent);
        }
    }

    @Override // com.apple.android.music.search.fragments.viewpager.AbstractC14739v, p076Da.AbstractC0841a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        Search2PageResultsViewModel search2PageResultsViewModelM18901K1;
        MutableLiveData<MediaEntity> pidLiveData;
        Search2PageResultsViewModel search2PageResultsViewModelM18901K2;
        MutableLiveData<C11590T0<Search2PageResultsViewModel.C14647c>> parsedEntitiesLiveData;
        Search2PageResultsViewModel search2PageResultsViewModelM18901K3;
        MutableLiveData<C11590T0<Search2PageResultsViewModel.C14648d>> searchResultsPageLiveData;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        m1494D1();
        Objects.toString(this.f50273g0);
        C14261v c14261v = this.f50279m0;
        if (c14261v != null && (search2PageResultsViewModelM18901K3 = m18901K1()) != null && (searchResultsPageLiveData = search2PageResultsViewModelM18901K3.getSearchResultsPageLiveData()) != null) {
            searchResultsPageLiveData.observe(getViewLifecycleOwner(), c14261v);
        }
        C12996l c12996l = this.f50280n0;
        if (c12996l != null && (search2PageResultsViewModelM18901K2 = m18901K1()) != null && (parsedEntitiesLiveData = search2PageResultsViewModelM18901K2.getParsedEntitiesLiveData()) != null) {
            parsedEntitiesLiveData.observe(getViewLifecycleOwner(), c12996l);
        }
        C11658b0 c11658b0 = this.f50281o0;
        if (c11658b0 != null && (search2PageResultsViewModelM18901K1 = m18901K1()) != null && (pidLiveData = search2PageResultsViewModelM18901K1.getPidLiveData()) != null) {
            pidLiveData.observe(getViewLifecycleOwner(), c11658b0);
        }
        Search2PageResultsViewModel search2PageResultsViewModelM18901K4 = m18901K1();
        if (search2PageResultsViewModelM18901K4 != null) {
            search2PageResultsViewModelM18901K4.setAddMusicMode(isAddMusicToPlaylistMode());
        }
        C7050c c7050c = new C7050c(getResources().getDimension(R.dimen.padding_20), getContext());
        Context context = getContext();
        if (context != null) {
            c7050c.f23819a.setColor(context.getColor(R.color.translucent_separator_color));
        }
        c7050c.f23820b = (int) TypedValue.applyDimension(1, 0.5f, getResources().getDisplayMetrics());
        this.f2837T.m13472g(c7050c);
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        RecyclerView recyclerView = this.f2837T;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        SearchResultsEpoxyController searchResultsEpoxyController = this.f50275i0;
        recyclerView.setAdapter(searchResultsEpoxyController != null ? searchResultsEpoxyController.getAdapter() : null);
        if (!isAddMusicToPlaylistMode()) {
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C11934a.m16096c(recyclerView, viewLifecycleOwner, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
        }
        if (!isAddMusicToPlaylistMode()) {
            Drawable drawable = C2347d.f7637a;
            C2347d.a.m3722b(this.f2837T, this.f50275i0);
        }
        C9180n.m12819b(C13653e.f47636g, null, 3).observe(getViewLifecycleOwner(), new Search2ResultsPageFragment$sam$androidx_lifecycle_Observer$0(new C9892m(this, 4)));
        refreshViews();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        C3931c c3931c = new C3931c();
        new ArrayList();
        c3931c.f13379a = "SearchResultsController";
        c3931c.f13380b = 0;
        c3931c.f13381c = "SearchResultsController";
        c3931c.f13382d = null;
        c3931c.f13383e = 0;
        c3931c.f13384f = arrayList;
        c3931c.f13385g = null;
        c3931c.f13387i = null;
        c3931c.f13388j = null;
        c3931c.f13392n = null;
        c3931c.f13393o = null;
        c3931c.f13389k = arrayList2;
        c3931c.f13394p = null;
        c3931c.f13395q = null;
        c3931c.f13396r = false;
        c3931c.f13397s = false;
        c3931c.f13390l = null;
        c3931c.f13391m = null;
        c3931c.f13386h = null;
        c3931c.f13398t = null;
        C3932d metricImpressionLogger = getF27290a();
        if (metricImpressionLogger != null) {
            metricImpressionLogger.m6035h(c3931c, "-1");
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        SearchResultsEpoxyController searchResultsEpoxyController;
        List<MediaEntity> data;
        MediaEntity mediaEntity;
        List<MediaEntity> data2;
        List<MediaEntity> data3;
        Objects.toString(this.f50273g0);
        Search2PageResultsViewModel search2PageResultsViewModelM18901K1 = m18901K1();
        title = null;
        title = null;
        String title = null;
        if (search2PageResultsViewModelM18901K1 != null) {
            if (search2PageResultsViewModelM18901K1.isSearchSectionFetched(this.f50273g0)) {
                Search2PageResultsViewModel search2PageResultsViewModelM18901K2 = m18901K1();
                SearchResultsResponse.SearchSectionResultResponse cacheEntities = search2PageResultsViewModelM18901K2 != null ? search2PageResultsViewModelM18901K2.getCacheEntities(this.f50273g0) : null;
                EnumC25768f enumC25768f = this.f50273g0;
                if (cacheEntities != null && (data3 = cacheEntities.getData()) != null) {
                    data3.size();
                }
                Objects.toString(enumC25768f);
                int size = (cacheEntities == null || (data2 = cacheEntities.getData()) == null) ? 0 : data2.size();
                if (cacheEntities != null && (data = cacheEntities.getData()) != null && (mediaEntity = (MediaEntity) C10083v.m14448d0(data)) != null) {
                    title = mediaEntity.getTitle();
                }
                boolean z10 = title != null;
                if (size <= 0 || !z10 || (searchResultsEpoxyController = this.f50275i0) == null) {
                    return;
                }
                searchResultsEpoxyController.setData(cacheEntities, EnumC11592U0.CACHED);
                return;
            }
        }
        Objects.toString(this.f50273g0);
        Search2PageResultsViewModel search2PageResultsViewModelM18901K3 = m18901K1();
        SearchResultsResponse.SearchSectionResultResponse cacheEntities2 = search2PageResultsViewModelM18901K3 != null ? search2PageResultsViewModelM18901K3.getCacheEntities(this.f50273g0) : null;
        Search2PageResultsViewModel search2PageResultsViewModelM18901K4 = m18901K1();
        if (search2PageResultsViewModelM18901K4 != null) {
            search2PageResultsViewModelM18901K4.fetchEntities(cacheEntities2, this.f50273g0);
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        if (canLoadContent()) {
            removeErrorPage();
            ComponentCallbacksC9028o parentFragment = getParentFragment();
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

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void uncheckCheckboxItemAtPosition(String str, int i10) {
        SearchResultsEpoxyController searchResultsEpoxyController = this.f50275i0;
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

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: j0 */
    public final void mo3209j0() {
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: l0 */
    public final void mo3210l0(Search2Hint search2Hint) {
    }
}
