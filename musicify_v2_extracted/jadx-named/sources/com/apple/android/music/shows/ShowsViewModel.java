package com.apple.android.music.shows;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.StoreResponseViewModel;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentRating;
import com.apple.android.music.model.Credits;
import com.apple.android.music.model.GroupingPageData;
import com.apple.android.music.model.Language;
import com.apple.android.music.model.Link;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.Show;
import com.apple.android.music.model.ShowsAndMoviesLanguages;
import com.apple.android.music.model.ShowsGroupingPageResponse;
import com.apple.android.music.model.ShowsPageModule;
import com.apple.android.music.model.TextBlockDItem;
import com.apple.android.music.model.Trailer;
import com.apple.android.music.model.TvEpisode;
import com.apple.android.music.model.TvSeason;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import p013Ad.C0117c;
import p017Ah.C0135a;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25931q;
import p108F.C1199a;
import p196J4.C2570G0;
import p270Mh.C3755i;
import p428U9.C6673b;
import p428U9.C6675d;
import p734kb.C19892f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ShowsViewModel extends StoreResponseViewModel<C15113c> {
    private static final String[] PREFERRED_TRAILER_FLAVORS = {"720pHdVideo", "hdMusicVideo", "sdVideo"};
    private static final String TAG = "ShowsViewModel";
    private Map<String, C6673b> bookkeeperData;
    private TextAppearanceSpan castCrewSubtitleTextAppearanceSpan;
    private TextAppearanceSpan castCrewValuesTextAppearanceSpan;
    private int extrasBackgroundColor;
    private boolean hasSeasons;
    private boolean isEpisode;
    private int mainContentType;
    private String recommendationId;
    private ShowsGroupingPageResponse showsGroupingPageResponse;
    private MutableLiveData<String> titleLiveData;
    private String url;

    /* JADX INFO: renamed from: com.apple.android.music.shows.ShowsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C15107a implements InterfaceC0873e<ShowsViewModel> {
        public C15107a() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(ShowsViewModel showsViewModel) throws Throwable {
            ShowsViewModel.this.processResponse(showsViewModel);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.shows.ShowsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C15108b implements InterfaceC0875g<ShowsGroupingPageResponse, InterfaceC25931q<ShowsViewModel>> {
        public C15108b() {
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final InterfaceC25931q<ShowsViewModel> mo32311apply(ShowsGroupingPageResponse showsGroupingPageResponse) throws Throwable {
            ShowsGroupingPageResponse showsGroupingPageResponse2 = showsGroupingPageResponse;
            GroupingPageData pageData = showsGroupingPageResponse2.getPageData();
            BaseShow baseShow = (pageData == null || pageData.getId() == null) ? null : (BaseShow) showsGroupingPageResponse2.getStorePlatformData().get(pageData.getId());
            if (baseShow == null) {
                return AbstractC25927m.m32286e(new Throwable("loadDataFromServer error Null collectionItem "));
            }
            ShowsViewModel showsViewModel = ShowsViewModel.this;
            if (!TextUtils.isEmpty(showsViewModel.recommendationId) && TextUtils.isEmpty(baseShow.getRecommendationId())) {
                baseShow.setRecommendationId(showsViewModel.recommendationId);
            }
            C6675d c6675d = new C6675d(StoreResponseViewModel.getContext());
            ArrayList arrayList = new ArrayList();
            arrayList.add(baseShow.getId());
            if (baseShow instanceof Show) {
                arrayList.addAll(showsViewModel.extractEpisodeIds((Show) baseShow, showsGroupingPageResponse2.getStorePlatformData()));
            }
            C1199a c1199aM9038a = c6675d.m9038a(arrayList);
            showsViewModel.setResponse(showsGroupingPageResponse2);
            showsViewModel.setBookkeeperData(c1199aM9038a);
            return AbstractC25927m.m32287g(showsViewModel);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.shows.ShowsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C15109c implements Comparator<TvEpisode> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f51386a;

        public C15109c(boolean z10) {
            this.f51386a = z10;
        }

        @Override // java.util.Comparator
        public final int compare(TvEpisode tvEpisode, TvEpisode tvEpisode2) {
            int episodeNumber;
            int episodeNumber2;
            TvEpisode tvEpisode3 = tvEpisode;
            TvEpisode tvEpisode4 = tvEpisode2;
            if (this.f51386a) {
                episodeNumber = tvEpisode4.getEpisodeNumber();
                episodeNumber2 = tvEpisode3.getEpisodeNumber();
            } else {
                episodeNumber = tvEpisode3.getEpisodeNumber();
                episodeNumber2 = tvEpisode4.getEpisodeNumber();
            }
            return episodeNumber - episodeNumber2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.shows.ShowsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C15110d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51387a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f51388b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f51389c;

        static {
            int[] iArr = new int[Show.BrandType.values().length];
            f51389c = iArr;
            try {
                iArr[Show.BrandType.NONLINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51389c[Show.BrandType.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[TvEpisode.VideoSubType.values().length];
            f51388b = iArr2;
            try {
                iArr2[TvEpisode.VideoSubType.TRAILER.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f51388b[TvEpisode.VideoSubType.EPISODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f51388b[TvEpisode.VideoSubType.SEASONBONUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f51388b[TvEpisode.VideoSubType.EPISODEBONUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[ShowsFragment.EnumC15106b.values().length];
            f51387a = iArr3;
            try {
                iArr3[ShowsFragment.EnumC15106b.CAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f51387a[ShowsFragment.EnumC15106b.PRODUCERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f51387a[ShowsFragment.EnumC15106b.DIRECTOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f51387a[ShowsFragment.EnumC15106b.SCREENWRITERS.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public ShowsViewModel(PageRenderEvent pageRenderEvent) {
        super(pageRenderEvent);
        this.isEpisode = false;
        this.hasSeasons = false;
        this.titleLiveData = new MutableLiveData<>();
    }

    private PageModule buildSection(Collection<? extends CollectionItemView> collection, String str, int i10) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        PageModule pageModule = new PageModule();
        pageModule.setTitle(str);
        pageModule.setKind(i10);
        ArrayList arrayList = new ArrayList();
        for (CollectionItemView collectionItemView : collection) {
            if (collectionItemView != null) {
                arrayList.add(collectionItemView);
            }
        }
        pageModule.setContentItems(arrayList);
        return pageModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<String> extractEpisodeIds(Show show, Map<String, CollectionItemView> map) {
        CollectionItemView collectionItemView;
        ArrayList<String> arrayList = new ArrayList<>();
        Map<String, TvSeason> seasons = show.getSeasons();
        if (seasons != null) {
            Iterator<Map.Entry<String, TvSeason>> it = seasons.entrySet().iterator();
            while (it.hasNext()) {
                TvSeason value = it.next().getValue();
                if (value != null) {
                    if (value.getChildrenIds().isEmpty() && (collectionItemView = map.get(value.getId())) != null) {
                        value = (TvSeason) collectionItemView;
                    }
                    Iterator<Map.Entry<String, TvEpisode>> it2 = value.getEpisodeMap().entrySet().iterator();
                    while (it2.hasNext()) {
                        TvEpisode value2 = it2.next().getValue();
                        if (value2 != null && value2.shouldBookmarkPlayPosition()) {
                            arrayList.add(value2.getId());
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private Map<String, C6673b> getBookkeeperData() {
        return this.bookkeeperData;
    }

    private List<CollectionItemView> getCollectionItemFromStorePlatform(List<String> list, Map<String, CollectionItemView> map) {
        CollectionItemView collectionItemView;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str != null && (collectionItemView = map.get(str)) != null) {
                arrayList.add(collectionItemView);
            }
        }
        return arrayList;
    }

    private String getSecondarySubtitleTvEpisodes(TvEpisode tvEpisode, boolean z10) {
        Show.BrandType brandType = tvEpisode.getBrandType();
        if (brandType == null) {
            brandType = Show.BrandType.LINEAR;
        }
        int i10 = C15110d.f51388b[tvEpisode.getVideoSubType().ordinal()];
        if (i10 == 1) {
            return getString(R.string.shows_trailer_clip_asset);
        }
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return getString(R.string.shows_extra);
            }
            return null;
        }
        if (brandType == Show.BrandType.NONLINEAR && tvEpisode.getComputedReleaseDate() != null) {
            return tvEpisode.getComputedReleaseDate();
        }
        if (z10) {
            return getString(R.string.episode, Integer.valueOf(tvEpisode.getTrackNumber()));
        }
        return getString(R.string.season, Integer.valueOf(tvEpisode.getSeasonNumber())) + " - " + getString(R.string.episode, Integer.valueOf(tvEpisode.getTrackNumber()));
    }

    private List<TextBlockDItem> getShowInformationViews(BaseShow baseShow) {
        ArrayList arrayList = new ArrayList();
        String studioName = baseShow.getStudioName();
        if (studioName != null) {
            TextBlockDItem textBlockDItem = new TextBlockDItem();
            textBlockDItem.setTitle(getString(R.string.show_info_studio));
            textBlockDItem.setSubTitle(studioName);
            arrayList.add(textBlockDItem);
        }
        String computedGenreName = baseShow.getComputedGenreName();
        if (computedGenreName != null) {
            TextBlockDItem textBlockDItem2 = new TextBlockDItem();
            textBlockDItem2.setTitle(getString(R.string.show_info_genre));
            textBlockDItem2.setSubTitle(computedGenreName);
            arrayList.add(textBlockDItem2);
        }
        String computedReleaseDate = baseShow.getComputedReleaseDate();
        if (computedReleaseDate != null) {
            TextBlockDItem textBlockDItem3 = new TextBlockDItem();
            textBlockDItem3.setTitle(getString(R.string.show_info_air_date));
            textBlockDItem3.setSubTitle(computedReleaseDate);
            arrayList.add(textBlockDItem3);
        }
        ContentRating contentRating = baseShow.getContentRating();
        String name = contentRating != null ? contentRating.getName() : null;
        if (name != null) {
            TextBlockDItem textBlockDItem4 = new TextBlockDItem();
            textBlockDItem4.setTitle(getString(R.string.show_info_rating));
            textBlockDItem4.setSubTitle(name);
            arrayList.add(textBlockDItem4);
        }
        baseShow.getComputedReleaseDate();
        String copyright = baseShow.getCopyright();
        if (copyright != null) {
            TextBlockDItem textBlockDItem5 = new TextBlockDItem();
            textBlockDItem5.setTitle("");
            textBlockDItem5.setSubTitle("");
            arrayList.add(textBlockDItem5);
            TextBlockDItem textBlockDItem6 = new TextBlockDItem();
            textBlockDItem6.setTitle("");
            textBlockDItem6.setSubTitle(copyright);
            arrayList.add(textBlockDItem6);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadDataFromServer$0(Throwable th2) throws Throwable {
        getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, th2));
        th2.getMessage();
    }

    private void postTitle(String str) {
        this.titleLiveData.postValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:152:0x03c6  */
    public void processResponse(ShowsViewModel showsViewModel) {
        int i10;
        ShowsGroupingPageResponse showsGroupingPageResponse;
        PageModule pageModule;
        Iterator<List<Trailer>> it;
        TextBlockDItem textBlockDItem;
        TextBlockDItem textBlockDItem2;
        PageModule pageModuleBuildSection;
        PageModule pageModuleBuildSection2;
        PageModule pageModuleBuildSection3;
        String string;
        List<String> xmerchAdamIds;
        PageModule pageModuleBuildSection4;
        ArrayList arrayList;
        ShowsGroupingPageResponse showsGroupingPageResponse2 = this.showsGroupingPageResponse;
        Map<String, C6673b> map = this.bookkeeperData;
        PageModule rootPageModule = showsGroupingPageResponse2.getRootPageModule();
        GroupingPageData pageData = showsGroupingPageResponse2.getPageData();
        ShowsPageModule showsPageModule = new ShowsPageModule();
        showsPageModule.setContentItems(new LinkedList());
        Map<String, CollectionItemView> storePlatformData = showsGroupingPageResponse2.getStorePlatformData();
        this.isEpisode = false;
        if (pageData == null || pageData.getId() == null) {
            i10 = 0;
        } else {
            CollectionItemView collectionItemView = storePlatformData.get(pageData.getId());
            if (getTitle() == null && collectionItemView != null) {
                postTitle(collectionItemView.getTitle());
            }
            boolean z10 = collectionItemView instanceof BaseShow;
            if (z10) {
                showsPageModule.addCollection(collectionItemView);
            }
            if (collectionItemView instanceof Show) {
                Show show = (Show) collectionItemView;
                if (show.getSeasons() != null) {
                    int size = show.getSeasons().size();
                    if (size > 1) {
                        this.hasSeasons = true;
                    }
                    List<CollectionItemView> collectionItemFromStorePlatform = getCollectionItemFromStorePlatform(new ArrayList<>(show.getSeasons().keySet()), storePlatformData);
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    Iterator<CollectionItemView> it2 = collectionItemFromStorePlatform.iterator();
                    while (it2.hasNext()) {
                        TvSeason tvSeason = (TvSeason) it2.next();
                        if (tvSeason.getEpisodeMap().size() > 0) {
                            arrayList = arrayList2;
                            HashMap<TvEpisode.VideoSubType, List<TvEpisode>> mapSortEpisodes = sortEpisodes(tvSeason.getEpisodeMap().values(), show, tvSeason, size, map);
                            arrayList.addAll(0, mapSortEpisodes.get(TvEpisode.VideoSubType.TRAILER));
                            arrayList3.addAll(0, mapSortEpisodes.get(TvEpisode.VideoSubType.SEASONBONUS));
                            List<TvEpisode> list = mapSortEpisodes.get(TvEpisode.VideoSubType.EPISODE);
                            tvSeason.setEpisodes(list);
                            if (size > 1) {
                                showsPageModule.addCollection(buildSection(list, getString(R.string.season, Integer.valueOf(tvSeason.getSeasonNumber())), C13449BR.sideImage));
                            } else {
                                PageModule pageModule2 = new PageModule();
                                pageModule2.setTitle(getString(R.string.episodes));
                                pageModule2.setKind(C13449BR.shuffleActionAllowed);
                                showsPageModule.addCollection(pageModule2);
                                showsPageModule.addCollections(list);
                            }
                            arrayList4.add(tvSeason);
                        } else {
                            arrayList = arrayList2;
                        }
                        arrayList2 = arrayList;
                        showsGroupingPageResponse2 = showsGroupingPageResponse2;
                        rootPageModule = rootPageModule;
                    }
                    showsGroupingPageResponse = showsGroupingPageResponse2;
                    pageModule = rootPageModule;
                    ArrayList arrayList5 = arrayList2;
                    arrayList5.addAll(arrayList3);
                    showsPageModule.addCollection(buildSection(arrayList5, getString(R.string.trailers_and_bonus_content), 326));
                    show.setTvSeasonList(arrayList4);
                    setBookMarkDataForShow(show, map);
                } else {
                    showsGroupingPageResponse = showsGroupingPageResponse2;
                    pageModule = rootPageModule;
                }
            } else {
                showsGroupingPageResponse = showsGroupingPageResponse2;
                pageModule = rootPageModule;
                if (collectionItemView instanceof Movie) {
                    List<List<Trailer>> movieClips = ((Movie) collectionItemView).getMovieClips();
                    ArrayList arrayList6 = new ArrayList();
                    Iterator<List<Trailer>> it3 = movieClips.iterator();
                    while (it3.hasNext()) {
                        List<Trailer> next = it3.next();
                        int i11 = 0;
                        while (true) {
                            if (i11 >= next.size()) {
                                it = it3;
                                break;
                            }
                            Trailer trailer = next.get(i11);
                            String[] strArr = PREFERRED_TRAILER_FLAVORS;
                            int length = strArr.length;
                            int i12 = 0;
                            while (i12 < length) {
                                it = it3;
                                if (strArr[i12].equalsIgnoreCase(trailer.getFlavor())) {
                                    arrayList6.add(trailer);
                                    break;
                                } else {
                                    i12++;
                                    it3 = it;
                                }
                            }
                            it = it3;
                            if (i11 == next.size() - 1) {
                                trailer.getFlavor();
                                arrayList6.add(trailer);
                                break;
                            } else {
                                i11++;
                                it3 = it;
                            }
                        }
                        it3 = it;
                    }
                    if (!arrayList6.isEmpty()) {
                        showsPageModule.addCollection(buildSection(arrayList6, getString(arrayList6.size() == 1 ? R.string.shows_trailer_clip_asset : R.string.trailers), 326));
                    }
                } else if (collectionItemView instanceof TvEpisode) {
                    this.isEpisode = true;
                    TvEpisode tvEpisode = (TvEpisode) collectionItemView;
                    tvEpisode.setExtraInfo(getSecondarySubtitleTvEpisodes(tvEpisode, true));
                    List<String> otherEpisodes = pageData.getOtherEpisodes();
                    if (otherEpisodes != null && otherEpisodes.size() > 0) {
                        List<CollectionItemView> collectionItemFromStorePlatform2 = getCollectionItemFromStorePlatform(otherEpisodes, storePlatformData);
                        if (collectionItemFromStorePlatform2.size() > 0) {
                            for (CollectionItemView collectionItemView2 : collectionItemFromStorePlatform2) {
                                if (collectionItemView2.getContentType() == 27) {
                                    TvEpisode tvEpisode2 = (TvEpisode) collectionItemView2;
                                    tvEpisode2.setSecondarySubTitle(getSecondarySubtitleTvEpisodes(tvEpisode2, true));
                                }
                            }
                            PageModule pageModuleBuildSection5 = buildSection(collectionItemFromStorePlatform2, getString(R.string.more_from_show), 326);
                            if (pageModuleBuildSection5 != null) {
                                showsPageModule.addCollection(pageModuleBuildSection5);
                            }
                        }
                    }
                }
            }
            if (z10) {
                BaseShow baseShow = (BaseShow) collectionItemView;
                setBookKeeperTime(baseShow, map.get(baseShow.getId()));
                long playbackDuration = baseShow.getPlaybackDuration();
                if (playbackDuration > 0) {
                    int i13 = (int) (playbackDuration / 60);
                    int i14 = i13 / 60;
                    int i15 = i13 % 60;
                    StringBuilder sb2 = new StringBuilder();
                    if (i14 > 0) {
                        sb2.append(getResources().getString(R.string.show_duration_hr, Integer.valueOf(i14)));
                        sb2.append(" ");
                    }
                    if (i15 > 0) {
                        sb2.append(getResources().getString(R.string.show_duration_min, Integer.valueOf(i15)));
                    }
                    baseShow.setDurationInMins(sb2.toString());
                }
                List<String> playlistIds = baseShow.getPlaylistIds();
                if (playlistIds != null) {
                    Iterator<CollectionItemView> it4 = getCollectionItemFromStorePlatform(playlistIds, storePlatformData).iterator();
                    while (it4.hasNext()) {
                        PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) it4.next();
                        if (playlistCollectionItem != null && playlistCollectionItem.getChildren() != null && playlistCollectionItem.getChildren().size() > 0) {
                            String string2 = getString(R.string.songs_in_the_show);
                            if (baseShow instanceof Movie) {
                                string2 = getString(R.string.show_songsinthismovie);
                            }
                            ArrayList arrayList7 = new ArrayList();
                            Iterator<String> it5 = playlistCollectionItem.getChildrenIds().iterator();
                            while (it5.hasNext()) {
                                CollectionItemView collectionItemView3 = playlistCollectionItem.getChildren().get(it5.next());
                                if (collectionItemView3 != null) {
                                    arrayList7.add(collectionItemView3);
                                }
                            }
                            showsPageModule.addCollection(buildSection(arrayList7, string2, 327));
                        }
                    }
                }
                boolean z11 = baseShow instanceof Movie;
                if (z11 && (xmerchAdamIds = pageData.getXmerchAdamIds()) != null && xmerchAdamIds.size() > 0) {
                    List<CollectionItemView> collectionItemFromStorePlatform3 = getCollectionItemFromStorePlatform(xmerchAdamIds, storePlatformData);
                    if (collectionItemFromStorePlatform3.size() > 0 && (pageModuleBuildSection4 = buildSection(collectionItemFromStorePlatform3, getString(R.string.show_featured_albums), 326)) != null) {
                        showsPageModule.addCollection(pageModuleBuildSection4);
                    }
                }
                if (pageModule != null && pageModule.getChildren() != null && pageModule.getChildren().size() > 0) {
                    for (PageModule pageModule3 : pageModule.getChildren()) {
                        if (pageModule3 != null) {
                            showsPageModule.addCollection(pageModule3);
                            Iterator<PageModule> it6 = pageModule3.getChildren().iterator();
                            while (it6.hasNext()) {
                                showsPageModule.addCollection(it6.next());
                            }
                        }
                    }
                }
                Map<String, List<Link>> credits = baseShow.getCredits();
                if (credits != null && !credits.isEmpty()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (String str : credits.keySet()) {
                        ShowsFragment.EnumC15106b enumC15106bM19127a = ShowsFragment.EnumC15106b.m19127a(str);
                        if (enumC15106bM19127a != null) {
                            int i16 = C15110d.f51387a[enumC15106bM19127a.ordinal()];
                            if (i16 == 1) {
                                string = getString(R.string.show_cast_crew_cast);
                            } else if (i16 == 2) {
                                string = getString(R.string.show_cast_crew_producers);
                            } else if (i16 == 3) {
                                string = getString(R.string.show_cast_crew_directors);
                            } else if (i16 != 4) {
                                string = str;
                            } else {
                                string = getString(R.string.show_cast_crew_screenwriters);
                            }
                        } else {
                            string = str;
                        }
                        linkedHashMap.put(string, credits.get(str));
                    }
                    if (!linkedHashMap.isEmpty()) {
                        showsPageModule.addCollection(new Credits(linkedHashMap, getString(R.string.cast_and_crew), this.castCrewSubtitleTextAppearanceSpan, this.castCrewValuesTextAppearanceSpan));
                    }
                }
                List<String> musicArtists = pageData.getMusicArtists();
                if (musicArtists != null) {
                    List<CollectionItemView> collectionItemFromStorePlatform4 = getCollectionItemFromStorePlatform(musicArtists, storePlatformData);
                    String string3 = getString(R.string.artist_in_this_show);
                    if (z11) {
                        string3 = getString(R.string.show_artistsinthismovie);
                    }
                    PageModule pageModuleBuildSection6 = buildSection(collectionItemFromStorePlatform4, string3, 326);
                    if (pageModuleBuildSection6 != null) {
                        pageModuleBuildSection6.setBackgroundColor(this.extrasBackgroundColor);
                        showsPageModule.addCollection(pageModuleBuildSection6);
                    }
                }
                List<TextBlockDItem> showInformationViews = getShowInformationViews(baseShow);
                if (!showInformationViews.isEmpty() && (pageModuleBuildSection3 = buildSection(showInformationViews, getString(R.string.show_info_information), C13449BR.showcaseTimeCaption)) != null) {
                    pageModuleBuildSection3.setBackgroundColor(this.extrasBackgroundColor);
                    showsPageModule.addCollection(pageModuleBuildSection3);
                }
                ShowsAndMoviesLanguages languages = showsGroupingPageResponse.getPageData().getLanguages();
                if (languages != null) {
                    baseShow.setLanguages(languages);
                }
                ShowsAndMoviesLanguages languages2 = baseShow.getLanguages();
                Context context = StoreResponseViewModel.getContext();
                C0117c c0117c = new C0117c(2);
                c0117c.f392b = Collections.EMPTY_LIST;
                c0117c.f394d = context;
                Language primary = languages2.getPrimary();
                c0117c.f393c = primary;
                List<Language> additional = languages2.getAdditional();
                c0117c.f392b = additional;
                ArrayList arrayList8 = new ArrayList();
                if (primary != null) {
                    textBlockDItem = new TextBlockDItem();
                    textBlockDItem.setTitle(context.getString(R.string.show_primary_language));
                    textBlockDItem.setSubTitle(c0117c.m256a(primary));
                } else {
                    textBlockDItem = null;
                }
                if (textBlockDItem != null) {
                    arrayList8.add(textBlockDItem);
                }
                if (additional.isEmpty()) {
                    textBlockDItem2 = null;
                } else {
                    textBlockDItem2 = new TextBlockDItem();
                    textBlockDItem2.setTitle(context.getString(R.string.show_additional_language));
                    StringBuilder sb3 = new StringBuilder();
                    if (!additional.isEmpty()) {
                        Iterator<Language> it7 = additional.iterator();
                        while (it7.hasNext()) {
                            sb3.append(c0117c.m256a(it7.next()));
                            sb3.append("\n");
                        }
                        sb3.setLength(sb3.length() - 1);
                    }
                    textBlockDItem2.setSubTitle(sb3.toString());
                }
                if (textBlockDItem2 != null) {
                    arrayList8.add(textBlockDItem2);
                }
                if (!arrayList8.isEmpty() && (pageModuleBuildSection2 = buildSection(arrayList8, getString(R.string.languages), C13449BR.showcaseTimeCaption)) != null) {
                    pageModuleBuildSection2.setBackgroundColor(this.extrasBackgroundColor);
                    showsPageModule.addCollection(pageModuleBuildSection2);
                }
                Language language = (Language) c0117c.f393c;
                baseShow.setHasCC(language != null ? language.hasClosedCaptioning() : false);
                ArrayList arrayList9 = new ArrayList();
                Language language2 = (Language) c0117c.f393c;
                boolean zHasAudioDescription = language2 != null ? language2.hasAudioDescription() : false;
                Context context2 = (Context) c0117c.f394d;
                if (zHasAudioDescription) {
                    TextBlockDItem textBlockDItem3 = new TextBlockDItem();
                    textBlockDItem3.setTitle(context2.getString(R.string.show_hasAD));
                    textBlockDItem3.setAccessibilityItem(true);
                    textBlockDItem3.setSubTitle(context2.getString(R.string.show_accessibility_ad));
                    arrayList9.add(textBlockDItem3);
                }
                if (language2 != null ? language2.hasSDH() : false) {
                    TextBlockDItem textBlockDItem4 = new TextBlockDItem();
                    textBlockDItem4.setTitle(context2.getString(R.string.show_hasSDH));
                    textBlockDItem4.setAccessibilityItem(true);
                    textBlockDItem4.setSubTitle(context2.getString(R.string.show_accessibility_sdh));
                    arrayList9.add(textBlockDItem4);
                }
                Language language3 = (Language) c0117c.f393c;
                if (language3 != null ? language3.hasClosedCaptioning() : false) {
                    TextBlockDItem textBlockDItem5 = new TextBlockDItem();
                    textBlockDItem5.setTitle(context2.getString(R.string.show_cc));
                    textBlockDItem5.setAccessibilityItem(true);
                    textBlockDItem5.setSubTitle(context2.getString(R.string.show_accessibility_cc));
                    arrayList9.add(textBlockDItem5);
                }
                if (!arrayList9.isEmpty() && (pageModuleBuildSection = buildSection(arrayList9, getString(R.string.show_accessibility), C13449BR.showcaseTimeCaption)) != null) {
                    pageModuleBuildSection.setBackgroundColor(this.extrasBackgroundColor);
                    showsPageModule.addCollection(pageModuleBuildSection);
                }
            }
            i10 = 0;
        }
        this.mainContentType = showsPageModule.getItemAtIndex(i10).getContentType();
        getPageResponse().postValue(new C11590T0(EnumC11592U0.SUCCESS, new C15113c(showsPageModule), null));
    }

    private void setBookKeeperTime(BaseShow baseShow, C6673b c6673b) {
        if (c6673b == null || baseShow == null || !baseShow.shouldBookmarkPlayPosition() || baseShow.getPlaybackDuration() <= 0) {
            return;
        }
        baseShow.setBookMarkPercentage((int) ((c6673b.f22514b * 100) / baseShow.getPlaybackDuration()));
        if (baseShow instanceof TvEpisode) {
            ((TvEpisode) baseShow).setHasBeenPlayed(c6673b.f22515c);
        }
    }

    private void setBookMarkDataForShow(Show show, Map<String, C6673b> map) {
        boolean z10;
        int i10 = C15110d.f51389c[show.getBrandType().ordinal()];
        TvEpisode tvEpisode = null;
        boolean z11 = true;
        boolean z12 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            List<TvSeason> allSeasons = show.getAllSeasons();
            if (allSeasons != null && allSeasons.size() > 0) {
                tvEpisode = (TvEpisode) allSeasons.iterator().next().getFirstEpisode();
            }
            if (allSeasons != null) {
                Iterator<TvSeason> it = allSeasons.iterator();
                boolean z13 = false;
                loop0: while (true) {
                    if (!it.hasNext()) {
                        z11 = z13;
                        break;
                    }
                    List<TvEpisode> allEpisodes = it.next().getAllEpisodes();
                    if (allEpisodes != null) {
                        for (TvEpisode tvEpisode2 : allEpisodes) {
                            if (!tvEpisode2.hasBeenPlayed()) {
                                if (tvEpisode != null && tvEpisode.getBookMarkPercentage() > 0) {
                                    break loop0;
                                }
                                z11 = false;
                                tvEpisode = tvEpisode2;
                                break loop0;
                            }
                            z13 = tvEpisode2.getBookMarkPercentage() > 0;
                            tvEpisode = tvEpisode2;
                        }
                    }
                }
            } else {
                z11 = false;
            }
            if (tvEpisode != null) {
                if (z11) {
                    show.setTitleEpisodeBookmark(getString(R.string.show_resume_episode_));
                } else {
                    show.setTitleEpisodeBookmark(getString(R.string.season, Integer.valueOf(tvEpisode.getSeasonNumber())) + ", " + getString(R.string.episode, Integer.valueOf(tvEpisode.getTrackNumber())));
                }
                show.setBookmarkEpisodeToPlay(tvEpisode);
                return;
            }
            return;
        }
        List<TvSeason> allSeasons2 = show.getAllSeasons();
        if (allSeasons2 != null && allSeasons2.size() > 0) {
            tvEpisode = (TvEpisode) allSeasons2.iterator().next().getFirstEpisode();
        }
        if (allSeasons2 != null) {
            Iterator<TvSeason> it2 = allSeasons2.iterator();
            boolean z14 = false;
            while (true) {
                if (it2.hasNext()) {
                    List<TvEpisode> allEpisodes2 = it2.next().getAllEpisodes();
                    if (allEpisodes2 != null) {
                        Iterator<TvEpisode> it3 = allEpisodes2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                TvEpisode next = it3.next();
                                if (next.hasBeenPlayed()) {
                                    z10 = next.getBookMarkPercentage() > 0;
                                    if (!z10) {
                                        z14 = z10;
                                        tvEpisode = next;
                                    }
                                } else if (tvEpisode == null || tvEpisode.getBookMarkPercentage() <= 0) {
                                    if (next.getEpisodeNumber() == allEpisodes2.get(0).getEpisodeNumber()) {
                                        z10 = false;
                                        z12 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    tvEpisode = next;
                                }
                                z11 = z10;
                                tvEpisode = next;
                            } else {
                                continue;
                            }
                        }
                    }
                } else {
                    z11 = z14;
                }
            }
        } else {
            z11 = false;
        }
        if (tvEpisode != null) {
            if (z11) {
                show.setTitleEpisodeBookmark(getString(R.string.show_resume_episode_));
            } else if (z12) {
                show.setTitleEpisodeBookmark(getString(R.string.show_play_latest_episode_));
            } else {
                show.setTitleEpisodeBookmark(getString(R.string.show_play_next_episode_));
            }
            show.setBookmarkEpisodeToPlay(tvEpisode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBookkeeperData(Map<String, C6673b> map) {
        this.bookkeeperData = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponse(ShowsGroupingPageResponse showsGroupingPageResponse) {
        this.showsGroupingPageResponse = showsGroupingPageResponse;
    }

    private void setTitle(String str) {
        this.titleLiveData.setValue(str);
    }

    private void setUrl(String str) {
        this.url = str;
    }

    private HashMap<TvEpisode.VideoSubType, List<TvEpisode>> sortEpisodes(Collection<TvEpisode> collection, Show show, TvSeason tvSeason, int i10, Map<String, C6673b> map) {
        ArrayList arrayList = new ArrayList();
        ArrayList<BaseShow> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<TvEpisode> it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TvEpisode next = it.next();
            next.setEditorBrandType(show.getBrandType());
            TvEpisode.VideoSubType videoSubType = next.getVideoSubType();
            next.setSeasonNumber(tvSeason.getSeasonNumber());
            next.setSecondarySubTitle(getSecondarySubtitleTvEpisodes(next, false));
            int i11 = C15110d.f51388b[videoSubType.ordinal()];
            if (i11 == 1) {
                arrayList.add(next);
            } else if (i11 == 2) {
                next.setMultipleSeasons(i10 > 1);
                arrayList2.add(next);
            } else if (i11 == 3) {
                arrayList3.add(next);
            }
        }
        boolean z10 = C15110d.f51389c[show.getBrandType().ordinal()] == 1;
        sortSeason(arrayList, true);
        sortSeason(arrayList2, z10);
        sortSeason(arrayList3, false);
        for (BaseShow baseShow : arrayList2) {
            setBookKeeperTime(baseShow, map.get(baseShow.getId()));
        }
        HashMap<TvEpisode.VideoSubType, List<TvEpisode>> map2 = new HashMap<>();
        map2.put(TvEpisode.VideoSubType.TRAILER, arrayList);
        map2.put(TvEpisode.VideoSubType.EPISODE, arrayList2);
        map2.put(TvEpisode.VideoSubType.SEASONBONUS, arrayList3);
        return map2;
    }

    private void sortSeason(List list, boolean z10) {
        Collections.sort(list, new C15109c(z10));
    }

    public int getMainContentType() {
        return this.mainContentType;
    }

    public ShowsGroupingPageResponse getResponse() {
        return this.showsGroupingPageResponse;
    }

    public String getTitle() {
        return this.titleLiveData.getValue();
    }

    public MutableLiveData<String> getTitleLiveData() {
        return this.titleLiveData;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean hasSeasons() {
        return this.hasSeasons;
    }

    public void init(Bundle bundle) {
        if (bundle != null && bundle.getString("url") != null) {
            setUrl(bundle.getString("url"));
            setTitle(bundle.getString("titleOfPage"));
        } else {
            if (bundle == null || bundle.getString("adamId") == null) {
                return;
            }
            fetchShowId(bundle.getString("adamId"));
            setTitle(bundle.getString("titleOfPage"));
        }
    }

    public boolean isEpisode() {
        return this.isEpisode;
    }

    public void loadDataFromServer() {
        if (getResponse() != null && getBookkeeperData() != null) {
            processResponse(this);
            return;
        }
        C0135a compositeDisposable = getCompositeDisposable();
        C3755i c3755iM32292f = C19892f.m26350a(this.url, null, null, ShowsGroupingPageResponse.class).m32292f(new C15108b());
        C15107a c15107a = new C15107a();
        C11497D0 c11497d0 = new C11497D0();
        c11497d0.f41620a = new C2570G0(this, 6);
        compositeDisposable.mo316c(c3755iM32292f.m32295j(c15107a, c11497d0.m15767a()));
    }

    public void setCastCrewTextAppearanceSpans(TextAppearanceSpan textAppearanceSpan, TextAppearanceSpan textAppearanceSpan2) {
        this.castCrewSubtitleTextAppearanceSpan = textAppearanceSpan;
        this.castCrewValuesTextAppearanceSpan = textAppearanceSpan2;
    }

    public void setExtrasBackgroundColor(int i10) {
        this.extrasBackgroundColor = i10;
    }

    public void setRecommendationId(String str) {
        this.recommendationId = str;
    }

    private void fetchShowId(String str) {
    }
}
