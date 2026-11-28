package com.apple.android.music.radio2;

import androidx.lifecycle.K;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.fragments.viewpager.C4067f;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f48227b;

    public /* synthetic */ v(BaseActivityFragment baseActivityFragment, int i10) {
        this.f48226a = i10;
        this.f48227b = baseActivityFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        AppSearchResultsResponse appSearchResultsResponse;
        List<MediaEntity> data;
        Search2PageResultsViewModel.d dVar;
        MutableLiveData<T0<Search2PageResultsViewModel.d>> searchResultsPageLiveData;
        AppSearchResultsResponse appSearchResultsResponse2;
        SearchResultsResponse.SearchSectionResultResponse sharedTop;
        List<MediaEntity> data2;
        Search2PageResultsViewModel.d dVar2;
        MutableLiveData<T0<Search2PageResultsViewModel.d>> searchResultsPageLiveData2;
        AppSearchResultsResponse appSearchResultsResponse3;
        SearchResultsResponse.SearchSectionResultResponse sharedPlaylist;
        AppSearchResultsResponse appSearchResultsResponse4;
        BaseActivityFragment baseActivityFragment = this.f48227b;
        switch (this.f48226a) {
            case 0:
                w.w1((w) baseActivityFragment, (T0) obj);
                break;
            default:
                T0 viewModelResult = (T0) obj;
                int i10 = Search2ResultsPageFragment.f48906p0;
                kotlin.jvm.internal.l.g(viewModelResult, "viewModelResult");
                Search2ResultsPageFragment search2ResultsPageFragment = (Search2ResultsPageFragment) baseActivityFragment;
                Objects.toString(search2ResultsPageFragment.f48908g0);
                p515z9.f fVar = search2ResultsPageFragment.f48908g0;
                RecyclerView recyclerView = search2ResultsPageFragment.f2835T;
                if (recyclerView != null) {
                    recyclerView.getVisibility();
                }
                Objects.toString(fVar);
                U0 u9 = viewModelResult.f40702a;
                int i11 = u9 == null ? -1 : Search2ResultsPageFragment.b.f48917a[u9.ordinal()];
                if (i11 == 1) {
                    SearchResultsEpoxyController searchResultsEpoxyController = search2ResultsPageFragment.f48910i0;
                    if (searchResultsEpoxyController != null && searchResultsEpoxyController.getIsFirstLoad()) {
                        search2ResultsPageFragment.H1(Da.a.EnumC0030a.STORE);
                        break;
                    }
                } else {
                    T t9 = viewModelResult.f40704c;
                    SearchResultsResponse searchResultsResponse = null;
                    searchResultsResponse = null;
                    if (i11 == 2) {
                        Search2PageResultsViewModel.d dVar3 = (Search2PageResultsViewModel.d) t9;
                        if (dVar3 != null && (appSearchResultsResponse = dVar3.f48812a) != null) {
                            searchResultsResponse = appSearchResultsResponse.getSearchResultsResponse();
                        }
                        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponseJ1 = search2ResultsPageFragment.J1(searchResultsResponse);
                        if (searchSectionResultResponseJ1 != null) {
                            List<MediaEntity> data3 = searchSectionResultResponseJ1.getData();
                            if (data3 == null || data3.isEmpty()) {
                                Objects.toString(search2ResultsPageFragment.f48908g0);
                            } else {
                                SearchResultsEpoxyController searchResultsEpoxyController2 = search2ResultsPageFragment.f48910i0;
                                if (searchResultsEpoxyController2 != null) {
                                    searchResultsEpoxyController2.setData(searchSectionResultResponseJ1, U0.CACHED);
                                }
                            }
                        } else {
                            Objects.toString(search2ResultsPageFragment.f48908g0);
                        }
                        break;
                    } else if (i11 == 3) {
                        search2ResultsPageFragment.C1();
                        Search2PageResultsViewModel.d dVar4 = (Search2PageResultsViewModel.d) t9;
                        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponseJ2 = search2ResultsPageFragment.J1((dVar4 == null || (appSearchResultsResponse4 = dVar4.f48812a) == null) ? null : appSearchResultsResponse4.getSearchResultsResponse());
                        if (searchSectionResultResponseJ2 != null) {
                            List<MediaEntity> data4 = searchSectionResultResponseJ2.getData();
                            if (data4 == null || data4.isEmpty()) {
                                Objects.toString(search2ResultsPageFragment.f48908g0);
                                search2ResultsPageFragment.F1(Da.a.EnumC0030a.STORE);
                            } else {
                                Search2PageResultsViewModel search2PageResultsViewModelK1 = search2ResultsPageFragment.K1();
                                search2ResultsPageFragment.f2837V = search2PageResultsViewModelK1 != null ? search2PageResultsViewModelK1.getLastHintSearchTerm() : null;
                                p515z9.f fVar2 = search2ResultsPageFragment.f48908g0;
                                List<MediaEntity> data5 = searchSectionResultResponseJ2.getData();
                                if (data5 != null) {
                                    data5.size();
                                }
                                Objects.toString(fVar2);
                                search2ResultsPageFragment.E1(Da.a.EnumC0030a.STORE);
                                SearchResultsEpoxyController searchResultsEpoxyController3 = search2ResultsPageFragment.f48910i0;
                                if (searchResultsEpoxyController3 != null) {
                                    searchResultsEpoxyController3.getIsFirstLoad();
                                }
                                Search2PageResultsViewModel search2PageResultsViewModelK2 = search2ResultsPageFragment.K1();
                                if ((search2PageResultsViewModelK2 != null && search2PageResultsViewModelK2.isSearchSectionFetched(search2ResultsPageFragment.f48908g0)) || search2ResultsPageFragment.f48911j0) {
                                    Objects.toString(search2ResultsPageFragment.f48908g0);
                                    SearchResultsEpoxyController searchResultsEpoxyController4 = search2ResultsPageFragment.f48910i0;
                                    if (searchResultsEpoxyController4 != null) {
                                        searchResultsEpoxyController4.setCurrentSearchingTerm(search2ResultsPageFragment.f2837V);
                                    }
                                    SearchResultsEpoxyController searchResultsEpoxyController5 = search2ResultsPageFragment.f48910i0;
                                    if (searchResultsEpoxyController5 != null) {
                                        searchResultsEpoxyController5.addModelBuildListener(new C4067f(search2ResultsPageFragment));
                                    }
                                    SearchResultsEpoxyController searchResultsEpoxyController6 = search2ResultsPageFragment.f48910i0;
                                    if (searchResultsEpoxyController6 != null) {
                                        searchResultsEpoxyController6.setData(searchSectionResultResponseJ2, U0.SUCCESS);
                                    }
                                    SearchResultsEpoxyController searchResultsEpoxyController7 = search2ResultsPageFragment.f48910i0;
                                    if (searchResultsEpoxyController7 != null) {
                                        searchResultsEpoxyController7.setFirstLoad(false);
                                    }
                                } else {
                                    Objects.toString(search2ResultsPageFragment.f48908g0);
                                    Search2PageResultsViewModel search2PageResultsViewModelK3 = search2ResultsPageFragment.K1();
                                    if (search2PageResultsViewModelK3 != null) {
                                        search2PageResultsViewModelK3.fetchEntities(searchSectionResultResponseJ2, search2ResultsPageFragment.f48908g0);
                                    }
                                }
                            }
                        } else {
                            Objects.toString(search2ResultsPageFragment.f48908g0);
                            p515z9.f fVar3 = search2ResultsPageFragment.f48908g0;
                            if (fVar3 == p515z9.f.PLAYLISTS) {
                                List<MediaEntity> data6 = (dVar4 == null || (appSearchResultsResponse3 = dVar4.f48812a) == null || (sharedPlaylist = appSearchResultsResponse3.getSharedPlaylist()) == null) ? null : sharedPlaylist.getData();
                                if (data6 == null || data6.isEmpty()) {
                                    search2ResultsPageFragment.F1(Da.a.EnumC0030a.STORE);
                                } else {
                                    SearchResultsEpoxyController searchResultsEpoxyController8 = search2ResultsPageFragment.f48910i0;
                                    if (searchResultsEpoxyController8 == null || !searchResultsEpoxyController8.hasResults()) {
                                        SearchResultsEpoxyController searchResultsEpoxyController9 = search2ResultsPageFragment.f48910i0;
                                        if (searchResultsEpoxyController9 == null || !searchResultsEpoxyController9.getIsSocialItemsAdded()) {
                                            search2ResultsPageFragment.E1(Da.a.EnumC0030a.STORE);
                                            SearchResultsEpoxyController searchResultsEpoxyController10 = search2ResultsPageFragment.f48910i0;
                                            if (searchResultsEpoxyController10 != null) {
                                                searchResultsEpoxyController10.setFirstLoad(false);
                                            }
                                            Search2PageResultsViewModel search2PageResultsViewModelK4 = search2ResultsPageFragment.K1();
                                            T0<Search2PageResultsViewModel.d> value = (search2PageResultsViewModelK4 == null || (searchResultsPageLiveData2 = search2PageResultsViewModelK4.getSearchResultsPageLiveData()) == null) ? null : searchResultsPageLiveData2.getValue();
                                            AppSearchResultsResponse appSearchResultsResponse5 = (value == null || (dVar2 = value.f40704c) == null) ? null : dVar2.f48812a;
                                            SearchResultsResponse.SearchSectionResultResponse sharedPlaylist2 = appSearchResultsResponse5 != null ? appSearchResultsResponse5.getSharedPlaylist() : null;
                                            if (sharedPlaylist2 != null && (data2 = sharedPlaylist2.getData()) != null) {
                                                data2.size();
                                            }
                                            Objects.toString(sharedPlaylist2);
                                            SearchResultsEpoxyController searchResultsEpoxyController11 = search2ResultsPageFragment.f48910i0;
                                            if (searchResultsEpoxyController11 != null) {
                                                searchResultsEpoxyController11.addSocialItems(sharedPlaylist2);
                                            }
                                        }
                                    }
                                }
                            } else if (fVar3 != p515z9.f.TOP_RESULTS) {
                                search2ResultsPageFragment.F1(Da.a.EnumC0030a.STORE);
                            } else {
                                List<MediaEntity> data7 = (dVar4 == null || (appSearchResultsResponse2 = dVar4.f48812a) == null || (sharedTop = appSearchResultsResponse2.getSharedTop()) == null) ? null : sharedTop.getData();
                                if (data7 == null || data7.isEmpty()) {
                                    search2ResultsPageFragment.F1(Da.a.EnumC0030a.STORE);
                                } else {
                                    SearchResultsEpoxyController searchResultsEpoxyController12 = search2ResultsPageFragment.f48910i0;
                                    if (searchResultsEpoxyController12 == null || !searchResultsEpoxyController12.hasResults()) {
                                        SearchResultsEpoxyController searchResultsEpoxyController13 = search2ResultsPageFragment.f48910i0;
                                        if (searchResultsEpoxyController13 == null || !searchResultsEpoxyController13.getIsSocialItemsAdded()) {
                                            search2ResultsPageFragment.E1(Da.a.EnumC0030a.STORE);
                                            SearchResultsEpoxyController searchResultsEpoxyController14 = search2ResultsPageFragment.f48910i0;
                                            if (searchResultsEpoxyController14 != null) {
                                                searchResultsEpoxyController14.setFirstLoad(false);
                                            }
                                            Search2PageResultsViewModel search2PageResultsViewModelK5 = search2ResultsPageFragment.K1();
                                            T0<Search2PageResultsViewModel.d> value2 = (search2PageResultsViewModelK5 == null || (searchResultsPageLiveData = search2PageResultsViewModelK5.getSearchResultsPageLiveData()) == null) ? null : searchResultsPageLiveData.getValue();
                                            AppSearchResultsResponse appSearchResultsResponse6 = (value2 == null || (dVar = value2.f40704c) == null) ? null : dVar.f48812a;
                                            SearchResultsResponse.SearchSectionResultResponse sharedTop2 = appSearchResultsResponse6 != null ? appSearchResultsResponse6.getSharedTop() : null;
                                            if (sharedTop2 != null && (data = sharedTop2.getData()) != null) {
                                                data.size();
                                            }
                                            Objects.toString(sharedTop2);
                                            SearchResultsEpoxyController searchResultsEpoxyController15 = search2ResultsPageFragment.f48910i0;
                                            if (searchResultsEpoxyController15 != null) {
                                                searchResultsEpoxyController15.addSocialItems(sharedTop2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    } else if (i11 == 4) {
                        search2ResultsPageFragment.C1();
                        break;
                    }
                }
                break;
        }
    }
}
