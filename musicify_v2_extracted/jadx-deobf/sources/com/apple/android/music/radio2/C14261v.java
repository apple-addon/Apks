package com.apple.android.music.radio2;

import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.fragments.viewpager.C14723f;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p076Da.AbstractC0841a;
import p993z9.EnumC25768f;

/* JADX INFO: renamed from: com.apple.android.music.radio2.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14261v implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f49526a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f49527b;

    public /* synthetic */ C14261v(BaseActivityFragment baseActivityFragment, int i10) {
        this.f49526a = i10;
        this.f49527b = baseActivityFragment;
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
    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        AppSearchResultsResponse appSearchResultsResponse;
        List<MediaEntity> data;
        Search2PageResultsViewModel.C14648d c14648d;
        MutableLiveData<C11590T0<Search2PageResultsViewModel.C14648d>> searchResultsPageLiveData;
        AppSearchResultsResponse appSearchResultsResponse2;
        SearchResultsResponse.SearchSectionResultResponse sharedTop;
        List<MediaEntity> data2;
        Search2PageResultsViewModel.C14648d c14648d2;
        MutableLiveData<C11590T0<Search2PageResultsViewModel.C14648d>> searchResultsPageLiveData2;
        AppSearchResultsResponse appSearchResultsResponse3;
        SearchResultsResponse.SearchSectionResultResponse sharedPlaylist;
        AppSearchResultsResponse appSearchResultsResponse4;
        BaseActivityFragment baseActivityFragment = this.f49527b;
        switch (this.f49526a) {
            case 0:
                C14262w.m17700w1((C14262w) baseActivityFragment, (C11590T0) obj);
                break;
            default:
                C11590T0 viewModelResult = (C11590T0) obj;
                int i10 = Search2ResultsPageFragment.f50271p0;
                C19981l.m26525g(viewModelResult, "viewModelResult");
                Search2ResultsPageFragment search2ResultsPageFragment = (Search2ResultsPageFragment) baseActivityFragment;
                Objects.toString(search2ResultsPageFragment.f50273g0);
                EnumC25768f enumC25768f = search2ResultsPageFragment.f50273g0;
                RecyclerView recyclerView = search2ResultsPageFragment.f2837T;
                if (recyclerView != null) {
                    recyclerView.getVisibility();
                }
                Objects.toString(enumC25768f);
                EnumC11592U0 enumC11592U0 = viewModelResult.f41890a;
                int i11 = enumC11592U0 == null ? -1 : Search2ResultsPageFragment.C14696b.f50282a[enumC11592U0.ordinal()];
                if (i11 == 1) {
                    SearchResultsEpoxyController searchResultsEpoxyController = search2ResultsPageFragment.f50275i0;
                    if (searchResultsEpoxyController != null && searchResultsEpoxyController.getIsFirstLoad()) {
                        search2ResultsPageFragment.mo1498H1(AbstractC0841a.a.STORE);
                        break;
                    }
                } else {
                    T t9 = viewModelResult.f41892c;
                    SearchResultsResponse searchResultsResponse = null;
                    searchResultsResponse = null;
                    if (i11 == 2) {
                        Search2PageResultsViewModel.C14648d c14648d3 = (Search2PageResultsViewModel.C14648d) t9;
                        if (c14648d3 != null && (appSearchResultsResponse = c14648d3.f50175a) != null) {
                            searchResultsResponse = appSearchResultsResponse.getSearchResultsResponse();
                        }
                        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponseM18900J1 = search2ResultsPageFragment.m18900J1(searchResultsResponse);
                        if (searchSectionResultResponseM18900J1 != null) {
                            List<MediaEntity> data3 = searchSectionResultResponseM18900J1.getData();
                            if (data3 == null || data3.isEmpty()) {
                                Objects.toString(search2ResultsPageFragment.f50273g0);
                            } else {
                                SearchResultsEpoxyController searchResultsEpoxyController2 = search2ResultsPageFragment.f50275i0;
                                if (searchResultsEpoxyController2 != null) {
                                    searchResultsEpoxyController2.setData(searchSectionResultResponseM18900J1, EnumC11592U0.CACHED);
                                }
                            }
                        } else {
                            Objects.toString(search2ResultsPageFragment.f50273g0);
                        }
                        break;
                    } else if (i11 == 3) {
                        search2ResultsPageFragment.m1493C1();
                        Search2PageResultsViewModel.C14648d c14648d4 = (Search2PageResultsViewModel.C14648d) t9;
                        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponseM18900J2 = search2ResultsPageFragment.m18900J1((c14648d4 == null || (appSearchResultsResponse4 = c14648d4.f50175a) == null) ? null : appSearchResultsResponse4.getSearchResultsResponse());
                        if (searchSectionResultResponseM18900J2 != null) {
                            List<MediaEntity> data4 = searchSectionResultResponseM18900J2.getData();
                            if (data4 == null || data4.isEmpty()) {
                                Objects.toString(search2ResultsPageFragment.f50273g0);
                                search2ResultsPageFragment.mo1496F1(AbstractC0841a.a.STORE);
                            } else {
                                Search2PageResultsViewModel search2PageResultsViewModelM18901K1 = search2ResultsPageFragment.m18901K1();
                                search2ResultsPageFragment.f2839V = search2PageResultsViewModelM18901K1 != null ? search2PageResultsViewModelM18901K1.getLastHintSearchTerm() : null;
                                EnumC25768f enumC25768f2 = search2ResultsPageFragment.f50273g0;
                                List<MediaEntity> data5 = searchSectionResultResponseM18900J2.getData();
                                if (data5 != null) {
                                    data5.size();
                                }
                                Objects.toString(enumC25768f2);
                                search2ResultsPageFragment.m1495E1(AbstractC0841a.a.STORE);
                                SearchResultsEpoxyController searchResultsEpoxyController3 = search2ResultsPageFragment.f50275i0;
                                if (searchResultsEpoxyController3 != null) {
                                    searchResultsEpoxyController3.getIsFirstLoad();
                                }
                                Search2PageResultsViewModel search2PageResultsViewModelM18901K2 = search2ResultsPageFragment.m18901K1();
                                if ((search2PageResultsViewModelM18901K2 != null && search2PageResultsViewModelM18901K2.isSearchSectionFetched(search2ResultsPageFragment.f50273g0)) || search2ResultsPageFragment.f50276j0) {
                                    Objects.toString(search2ResultsPageFragment.f50273g0);
                                    SearchResultsEpoxyController searchResultsEpoxyController4 = search2ResultsPageFragment.f50275i0;
                                    if (searchResultsEpoxyController4 != null) {
                                        searchResultsEpoxyController4.setCurrentSearchingTerm(search2ResultsPageFragment.f2839V);
                                    }
                                    SearchResultsEpoxyController searchResultsEpoxyController5 = search2ResultsPageFragment.f50275i0;
                                    if (searchResultsEpoxyController5 != null) {
                                        searchResultsEpoxyController5.addModelBuildListener(new C14723f(search2ResultsPageFragment));
                                    }
                                    SearchResultsEpoxyController searchResultsEpoxyController6 = search2ResultsPageFragment.f50275i0;
                                    if (searchResultsEpoxyController6 != null) {
                                        searchResultsEpoxyController6.setData(searchSectionResultResponseM18900J2, EnumC11592U0.SUCCESS);
                                    }
                                    SearchResultsEpoxyController searchResultsEpoxyController7 = search2ResultsPageFragment.f50275i0;
                                    if (searchResultsEpoxyController7 != null) {
                                        searchResultsEpoxyController7.setFirstLoad(false);
                                    }
                                } else {
                                    Objects.toString(search2ResultsPageFragment.f50273g0);
                                    Search2PageResultsViewModel search2PageResultsViewModelM18901K3 = search2ResultsPageFragment.m18901K1();
                                    if (search2PageResultsViewModelM18901K3 != null) {
                                        search2PageResultsViewModelM18901K3.fetchEntities(searchSectionResultResponseM18900J2, search2ResultsPageFragment.f50273g0);
                                    }
                                }
                            }
                        } else {
                            Objects.toString(search2ResultsPageFragment.f50273g0);
                            EnumC25768f enumC25768f3 = search2ResultsPageFragment.f50273g0;
                            if (enumC25768f3 == EnumC25768f.PLAYLISTS) {
                                List<MediaEntity> data6 = (c14648d4 == null || (appSearchResultsResponse3 = c14648d4.f50175a) == null || (sharedPlaylist = appSearchResultsResponse3.getSharedPlaylist()) == null) ? null : sharedPlaylist.getData();
                                if (data6 == null || data6.isEmpty()) {
                                    search2ResultsPageFragment.mo1496F1(AbstractC0841a.a.STORE);
                                } else {
                                    SearchResultsEpoxyController searchResultsEpoxyController8 = search2ResultsPageFragment.f50275i0;
                                    if (searchResultsEpoxyController8 == null || !searchResultsEpoxyController8.hasResults()) {
                                        SearchResultsEpoxyController searchResultsEpoxyController9 = search2ResultsPageFragment.f50275i0;
                                        if (searchResultsEpoxyController9 == null || !searchResultsEpoxyController9.getIsSocialItemsAdded()) {
                                            search2ResultsPageFragment.m1495E1(AbstractC0841a.a.STORE);
                                            SearchResultsEpoxyController searchResultsEpoxyController10 = search2ResultsPageFragment.f50275i0;
                                            if (searchResultsEpoxyController10 != null) {
                                                searchResultsEpoxyController10.setFirstLoad(false);
                                            }
                                            Search2PageResultsViewModel search2PageResultsViewModelM18901K4 = search2ResultsPageFragment.m18901K1();
                                            C11590T0<Search2PageResultsViewModel.C14648d> value = (search2PageResultsViewModelM18901K4 == null || (searchResultsPageLiveData2 = search2PageResultsViewModelM18901K4.getSearchResultsPageLiveData()) == null) ? null : searchResultsPageLiveData2.getValue();
                                            AppSearchResultsResponse appSearchResultsResponse5 = (value == null || (c14648d2 = value.f41892c) == null) ? null : c14648d2.f50175a;
                                            SearchResultsResponse.SearchSectionResultResponse sharedPlaylist2 = appSearchResultsResponse5 != null ? appSearchResultsResponse5.getSharedPlaylist() : null;
                                            if (sharedPlaylist2 != null && (data2 = sharedPlaylist2.getData()) != null) {
                                                data2.size();
                                            }
                                            Objects.toString(sharedPlaylist2);
                                            SearchResultsEpoxyController searchResultsEpoxyController11 = search2ResultsPageFragment.f50275i0;
                                            if (searchResultsEpoxyController11 != null) {
                                                searchResultsEpoxyController11.addSocialItems(sharedPlaylist2);
                                            }
                                        }
                                    }
                                }
                            } else if (enumC25768f3 != EnumC25768f.TOP_RESULTS) {
                                search2ResultsPageFragment.mo1496F1(AbstractC0841a.a.STORE);
                            } else {
                                List<MediaEntity> data7 = (c14648d4 == null || (appSearchResultsResponse2 = c14648d4.f50175a) == null || (sharedTop = appSearchResultsResponse2.getSharedTop()) == null) ? null : sharedTop.getData();
                                if (data7 == null || data7.isEmpty()) {
                                    search2ResultsPageFragment.mo1496F1(AbstractC0841a.a.STORE);
                                } else {
                                    SearchResultsEpoxyController searchResultsEpoxyController12 = search2ResultsPageFragment.f50275i0;
                                    if (searchResultsEpoxyController12 == null || !searchResultsEpoxyController12.hasResults()) {
                                        SearchResultsEpoxyController searchResultsEpoxyController13 = search2ResultsPageFragment.f50275i0;
                                        if (searchResultsEpoxyController13 == null || !searchResultsEpoxyController13.getIsSocialItemsAdded()) {
                                            search2ResultsPageFragment.m1495E1(AbstractC0841a.a.STORE);
                                            SearchResultsEpoxyController searchResultsEpoxyController14 = search2ResultsPageFragment.f50275i0;
                                            if (searchResultsEpoxyController14 != null) {
                                                searchResultsEpoxyController14.setFirstLoad(false);
                                            }
                                            Search2PageResultsViewModel search2PageResultsViewModelM18901K5 = search2ResultsPageFragment.m18901K1();
                                            C11590T0<Search2PageResultsViewModel.C14648d> value2 = (search2PageResultsViewModelM18901K5 == null || (searchResultsPageLiveData = search2PageResultsViewModelM18901K5.getSearchResultsPageLiveData()) == null) ? null : searchResultsPageLiveData.getValue();
                                            AppSearchResultsResponse appSearchResultsResponse6 = (value2 == null || (c14648d = value2.f41892c) == null) ? null : c14648d.f50175a;
                                            SearchResultsResponse.SearchSectionResultResponse sharedTop2 = appSearchResultsResponse6 != null ? appSearchResultsResponse6.getSharedTop() : null;
                                            if (sharedTop2 != null && (data = sharedTop2.getData()) != null) {
                                                data.size();
                                            }
                                            Objects.toString(sharedTop2);
                                            SearchResultsEpoxyController searchResultsEpoxyController15 = search2ResultsPageFragment.f50275i0;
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
                        search2ResultsPageFragment.m1493C1();
                        break;
                    }
                }
                break;
        }
    }
}
