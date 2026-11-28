package com.apple.android.music.search.fragments.viewpager;

import E1.M;
import H.C1151a;
import J3.C1334e;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.v0;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.common.views.U;
import com.apple.android.music.listennow.ViewOnClickListenerC3763m;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.QueryContext;
import com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse;
import com.apple.android.music.mediaapi.models.internals.Citation;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.QueryContextLink;
import com.apple.android.music.mediaapi.models.internals.ReasonEmptyResult;
import com.apple.android.music.mediaapi.models.internals.Results;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search2.RecentlySearchedViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.f1;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Metadata;
import p338q8.AbstractC5896fc;
import p338q8.AbstractC5973k5;
import p338q8.AbstractC5997lc;
import p338q8.C2;
import p338q8.Mb;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;", "LDa/a;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2ResultsPagerFragment extends Da.a {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final /* synthetic */ int f48920u0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public AbstractC5973k5 f48921f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ViewPager2 f48922g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public CustomSearchView f48923h0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f48926k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Ga.e f48927l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public HashMap<Integer, p515z9.f> f48928m0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public a f48930o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public com.google.android.material.tabs.c f48931p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public com.apple.android.music.library2.y f48932q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final d0 f48933r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final d0 f48934s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final ViewOnLongClickListenerC4069h f48935t0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f48924i0 = -1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f48925j0 = true;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final HashMap<Integer, String> f48929n0 = new HashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends A5.b {
        public final boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f48936m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final HashMap<Integer, p515z9.f> f48937n;

        public a(Search2ResultsPagerFragment search2ResultsPagerFragment, HashMap map, boolean z10, int i10) {
            super(search2ResultsPagerFragment);
            this.l = z10;
            this.f48936m = i10;
            this.f48937n = map;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int d() {
            HashMap<Integer, p515z9.f> map = this.f48937n;
            if (map != null) {
                return map.size();
            }
            return 0;
        }

        @Override // A5.b
        public final ComponentCallbacksC2867o y(int i10) {
            int i11 = this.f48936m;
            boolean z10 = this.l;
            HashMap<Integer, p515z9.f> map = this.f48937n;
            p515z9.f fVar = map != null ? map.get(Integer.valueOf(i10)) : null;
            int i12 = Search2ResultsPagerFragment.f48920u0;
            Objects.toString(fVar);
            Search2ResultsPagerFragment search2ResultsPagerFragment = Search2ResultsPagerFragment.this;
            if (fVar != null) {
                int i13 = Search2ResultsPageFragment.f48906p0;
                return Search2ResultsPageFragment.a.a(search2ResultsPagerFragment, fVar, i10, z10, i11);
            }
            int i14 = Search2ResultsPageFragment.f48906p0;
            return Search2ResultsPageFragment.a.a(search2ResultsPagerFragment, p515z9.f.NONE, i10, z10, i11);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48939a;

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
            f48939a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return Search2ResultsPagerFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f48941a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
            super(0);
            this.f48941a = cVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48941a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48942a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f48942a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48942a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48943a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f48943a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48943a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return Search2ResultsPagerFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f48945a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(g gVar) {
            super(0);
            this.f48945a = gVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48945a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48946a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f48946a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48946a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48947a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p020ai.k kVar) {
            super(0);
            this.f48947a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48947a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.apple.android.music.search.fragments.viewpager.h] */
    public Search2ResultsPagerFragment() {
        Ba.A a10 = new Ba.A(this, 5);
        c cVar = new c();
        p020ai.m mVar = p020ai.m.NONE;
        p020ai.k kVarA = p020ai.l.a(mVar, new d(cVar));
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f48933r0 = a0.a(this, h3.b(Search2PageResultsViewModel.class), new e(kVarA), new f(kVarA), a10);
        G5.d dVar = new G5.d(this, 4);
        p020ai.k kVarA2 = p020ai.l.a(mVar, new h(new g()));
        this.f48934s0 = a0.a(this, h3.b(RecentlySearchedViewModel.class), new i(kVarA2), new j(kVarA2), dVar);
        this.f48935t0 = new View.OnLongClickListener() { // from class: com.apple.android.music.search.fragments.viewpager.h
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                Search2ResultsPagerFragment search2ResultsPagerFragment = this.f49009a;
                Ga.e eVar = search2ResultsPagerFragment.f48927l0;
                if (eVar != null) {
                    eVar.s(0, view, MediaEntity.toCollectionItemView$default(search2ResultsPagerFragment.f2844c0.queryContext, null, 1, null));
                }
                return true;
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010a  */
    /* JADX WARN: Code duplicated, block: B:308:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:314:0x040a  */
    /* JADX WARN: Code duplicated, block: B:315:0x040f  */
    /* JADX WARN: Code duplicated, block: B:321:0x041b  */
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
    public static void I1(Search2ResultsPagerFragment search2ResultsPagerFragment, T0 viewModelResult) {
        Search2PageResultsViewModel search2PageResultsViewModelK1;
        ViewPager2 viewPager2;
        C2 c10;
        AbstractC5896fc abstractC5896fc;
        CustomTextView customTextView;
        Meta searchResultsMeta;
        Results results;
        Meta searchResultsMeta2;
        Results results2;
        HashMap<Integer, p515z9.f> map;
        AppSearchResultsResponse appSearchResultsResponse;
        SearchResultsResponse.SearchSectionResultResponse sharedTop;
        List<MediaEntity> data;
        List<MediaEntity> list;
        String title;
        List<MediaEntity> data2;
        Meta searchResultsMeta3;
        Results results3;
        AbstractC5973k5 abstractC5973k5;
        C2 c11;
        TabLayout tabLayout;
        Meta searchResultsMeta4;
        Results results4;
        Boolean hideCategories;
        String strA;
        String text;
        String label;
        SpannableString spannableString;
        QueryContextLink[] links;
        QueryContextLink queryContextLink;
        Mb mb2;
        String label2;
        QueryContextLink[] links2;
        QueryContextLink queryContextLink2;
        String source;
        Citation[] citations;
        Citation citation;
        Citation citation2;
        Citation citation3;
        Citation citation4;
        Citation citation5;
        Citation citation6;
        Citation citation7;
        Citation citation8;
        QueryContext queryContext;
        QueryContext queryContext2;
        QueryContext queryContext3;
        QueryContext queryContext4;
        Meta searchResultsMeta5;
        Metrics metrics;
        boolean z10 = true;
        kotlin.jvm.internal.l.g(viewModelResult, "viewModelResult");
        RecyclerView recyclerView = search2ResultsPagerFragment.f2835T;
        if (recyclerView != null) {
            recyclerView.getVisibility();
        }
        U0 u9 = viewModelResult.f40702a;
        int i10 = u9 == null ? -1 : b.f48939a[u9.ordinal()];
        if (i10 == 1) {
            HashMap<Integer, p515z9.f> map2 = search2ResultsPagerFragment.f48928m0;
            if (map2 != null && !map2.isEmpty()) {
                z10 = false;
            }
            if (z10) {
                search2ResultsPagerFragment.H1(Da.a.EnumC0030a.STORE);
                return;
            }
            return;
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 != 4) {
                return;
            }
            search2ResultsPagerFragment.C1();
            search2ResultsPagerFragment.showResponseErrorPage(false);
            return;
        }
        search2ResultsPagerFragment.C1();
        if (search2ResultsPagerFragment.f48928m0 == null) {
            Search2PageResultsViewModel.d dVar = (Search2PageResultsViewModel.d) viewModelResult.f40704c;
            if (dVar == null || (appSearchResultsResponse = dVar.f48812a) == null) {
                map = null;
            } else {
                SearchViewModel<Object> searchViewModel = search2ResultsPagerFragment.f2844c0;
                if (searchViewModel != null) {
                    SearchResultsResponse searchResultsResponse = appSearchResultsResponse.getSearchResultsResponse();
                    searchViewModel.queryContext = searchResultsResponse != null ? searchResultsResponse.getQueryContext() : null;
                }
                SearchViewModel<Object> searchViewModel2 = search2ResultsPagerFragment.f2844c0;
                if (searchViewModel2 != null && (queryContext4 = searchViewModel2.queryContext) != null) {
                    Search2PageResultsViewModel search2PageResultsViewModelK2 = search2ResultsPagerFragment.K1();
                    queryContext4.setDataSetId((search2PageResultsViewModelK2 == null || (searchResultsMeta5 = search2PageResultsViewModelK2.getSearchResultsMeta()) == null || (metrics = searchResultsMeta5.getMetrics()) == null) ? null : metrics.getDataSetId());
                }
                SearchViewModel<Object> searchViewModel3 = search2ResultsPagerFragment.f2844c0;
                if (searchViewModel3 != null && (queryContext3 = searchViewModel3.queryContext) != null) {
                    queryContext3.setSearchTerm(searchViewModel3.getNewSearchTerm());
                }
                SearchViewModel<Object> searchViewModel4 = search2ResultsPagerFragment.f2844c0;
                if (searchViewModel4 != null) {
                    SearchResultsResponse searchResultsResponse2 = appSearchResultsResponse.getSearchResultsResponse();
                    searchViewModel4.citations = (searchResultsResponse2 == null || (queryContext2 = searchResultsResponse2.getQueryContext()) == null) ? null : queryContext2.getCitations();
                }
                SearchViewModel<Object> searchViewModel5 = search2ResultsPagerFragment.f2844c0;
                if (searchViewModel5 != null) {
                    SearchResultsResponse searchResultsResponse3 = appSearchResultsResponse.getSearchResultsResponse();
                    searchViewModel5.links = (searchResultsResponse3 == null || (queryContext = searchResultsResponse3.getQueryContext()) == null) ? null : queryContext.getLinks();
                }
                SearchResultsResponse searchResultsResponse4 = appSearchResultsResponse.getSearchResultsResponse();
                QueryContext queryContext5 = searchResultsResponse4 != null ? searchResultsResponse4.getQueryContext() : null;
                AbstractC5973k5 abstractC5973k6 = search2ResultsPagerFragment.f48921f0;
                if (abstractC5973k6 != null) {
                    abstractC5973k6.t0(queryContext5 != null ? queryContext5.getText() : null);
                }
                AbstractC5973k5 abstractC5973k7 = search2ResultsPagerFragment.f48921f0;
                if (abstractC5973k7 != null) {
                    abstractC5973k7.u0(queryContext5 != null ? queryContext5.getAnswer() : null);
                }
                AbstractC5973k5 abstractC5973k8 = search2ResultsPagerFragment.f48921f0;
                if (abstractC5973k8 != null) {
                    if (queryContext5 == null || (citations = queryContext5.getCitations()) == null || citations.length == 0) {
                        source = null;
                    } else {
                        Citation[] citations2 = queryContext5.getCitations();
                        Integer numValueOf = citations2 != null ? Integer.valueOf(citations2.length) : null;
                        if (numValueOf != null && numValueOf.intValue() == 0) {
                            source = null;
                        } else if (numValueOf != null && numValueOf.intValue() == 1) {
                            Citation[] citations3 = queryContext5.getCitations();
                            if (citations3 == null || (citation8 = (Citation) p042bi.n.S(citations3)) == null) {
                                source = null;
                            } else {
                                source = citation8.getSource();
                            }
                        } else if (numValueOf != null && numValueOf.intValue() == 2) {
                            Citation[] citations4 = queryContext5.getCitations();
                            String source2 = (citations4 == null || (citation7 = citations4[0]) == null) ? null : citation7.getSource();
                            Citation[] citations5 = queryContext5.getCitations();
                            String source3 = (citations5 == null || (citation6 = citations5[1]) == null) ? null : citation6.getSource();
                            String string = search2ResultsPagerFragment.getResources().getString(R.string.two_query_context_sources);
                            kotlin.jvm.internal.l.f(string, "getString(...)");
                            source = String.format(string, Arrays.copyOf(new Object[]{source2, source3}, 2));
                        } else if (numValueOf != null && numValueOf.intValue() == 3) {
                            Citation[] citations6 = queryContext5.getCitations();
                            String source4 = (citations6 == null || (citation5 = citations6[0]) == null) ? null : citation5.getSource();
                            Citation[] citations7 = queryContext5.getCitations();
                            String source5 = (citations7 == null || (citation4 = citations7[1]) == null) ? null : citation4.getSource();
                            Citation[] citations8 = queryContext5.getCitations();
                            String source6 = (citations8 == null || (citation3 = citations8[2]) == null) ? null : citation3.getSource();
                            String string2 = search2ResultsPagerFragment.getResources().getString(R.string.three_query_context_sources);
                            kotlin.jvm.internal.l.f(string2, "getString(...)");
                            source = String.format(string2, Arrays.copyOf(new Object[]{source4, source5, source6}, 3));
                        } else {
                            Citation[] citations9 = queryContext5.getCitations();
                            String source7 = (citations9 == null || (citation2 = citations9[0]) == null) ? null : citation2.getSource();
                            Citation[] citations10 = queryContext5.getCitations();
                            String source8 = (citations10 == null || (citation = citations10[1]) == null) ? null : citation.getSource();
                            Citation[] citations11 = queryContext5.getCitations();
                            int length = citations11 != null ? citations11.length : 0;
                            String string3 = search2ResultsPagerFragment.getResources().getString(R.string.many_query_context_sources);
                            kotlin.jvm.internal.l.f(string3, "getString(...)");
                            source = String.format(string3, Arrays.copyOf(new Object[]{source7, source8, Integer.valueOf(length - 2)}, 3));
                        }
                    }
                    abstractC5973k8.s0(source);
                }
                QueryContextLink[] links3 = queryContext5 != null ? queryContext5.getLinks() : null;
                if (links3 != null && links3.length != 0) {
                    String text2 = queryContext5 != null ? queryContext5.getText() : null;
                    if (text2 != null && text2.length() != 0) {
                        String text3 = queryContext5 != null ? queryContext5.getText() : null;
                        if (text3 == null || text3.length() == 0) {
                            strA = null;
                        } else {
                            if (queryContext5 == null || (links2 = queryContext5.getLinks()) == null || (queryContextLink2 = (QueryContextLink) p042bi.n.S(links2)) == null || (label2 = queryContextLink2.getLabel()) == null) {
                                label2 = "";
                            }
                            strA = C1334e.a(queryContext5 != null ? queryContext5.getText() : null, " ", label2);
                        }
                        AbstractC5973k5 abstractC5973k9 = search2ResultsPagerFragment.f48921f0;
                        CustomTextView customTextView2 = (abstractC5973k9 == null || (mb2 = abstractC5973k9.f72779Z) == null) ? null : mb2.f70567Z;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strA);
                        com.apple.android.music.search.fragments.viewpager.i iVar = new com.apple.android.music.search.fragments.viewpager.i(search2ResultsPagerFragment);
                        if (queryContext5 == null || (text = queryContext5.getText()) == null) {
                            text = "";
                        }
                        if (queryContext5 == null || (links = queryContext5.getLinks()) == null || (queryContextLink = (QueryContextLink) p042bi.n.S(links)) == null || (label = queryContextLink.getLabel()) == null) {
                            label = "";
                        }
                        int length2 = text.length() + 1;
                        spannableStringBuilder.setSpan(iVar, length2, label.length() + length2, 33);
                        Context contextRequireContext = search2ResultsPagerFragment.requireContext();
                        int i11 = f1.f51264a;
                        Drawable drawable = contextRequireContext.getDrawable(R.drawable.search_toplevelcontext_safety_arrow);
                        if (drawable == null) {
                            spannableString = new SpannableString("");
                        } else {
                            Drawable drawableMutate = drawable.mutate();
                            drawableMutate.setBounds(0, 0, drawableMutate.getIntrinsicWidth(), drawableMutate.getIntrinsicHeight());
                            int color = contextRequireContext.getColor(R.color.color_primary);
                            drawableMutate.setTintMode(PorterDuff.Mode.SRC_IN);
                            drawableMutate.setTint(color);
                            spannableString = new SpannableString("  ");
                            spannableString.setSpan(new ImageSpan(drawableMutate, 2), 1, 2, 18);
                        }
                        spannableStringBuilder.append((CharSequence) spannableString);
                        AbstractC5973k5 abstractC5973k10 = search2ResultsPagerFragment.f48921f0;
                        if (abstractC5973k10 != null) {
                            abstractC5973k10.r0(spannableStringBuilder);
                        }
                        if (customTextView2 != null) {
                            customTextView2.setMovementMethod(LinkMovementMethod.getInstance());
                        }
                    }
                }
                Search2PageResultsViewModel search2PageResultsViewModelK3 = search2ResultsPagerFragment.K1();
                if (((search2PageResultsViewModelK3 == null || (searchResultsMeta4 = search2PageResultsViewModelK3.getSearchResultsMeta()) == null || (results4 = searchResultsMeta4.getResults()) == null || (hideCategories = results4.getHideCategories()) == null) ? false : hideCategories.booleanValue()) && (abstractC5973k5 = search2ResultsPagerFragment.f48921f0) != null && (c11 = abstractC5973k5.f72780a0) != null && (tabLayout = c11.f69697Z) != null) {
                    tabLayout.setVisibility(8);
                }
                map = new HashMap<>();
                Search2PageResultsViewModel search2PageResultsViewModelK4 = search2ResultsPagerFragment.K1();
                String[] rawOrder = (search2PageResultsViewModelK4 == null || (searchResultsMeta3 = search2PageResultsViewModelK4.getSearchResultsMeta()) == null || (results3 = searchResultsMeta3.getResults()) == null) ? null : results3.getRawOrder();
                if (rawOrder == null || rawOrder.length == 0) {
                    rawOrder = AppSearchResultsResponse.ResultDisplayDetails.INSTANCE.getDefaultOrder();
                } else if (p202ja.T0.a()) {
                    String tag = AppSearchResultsResponse.ResultDisplayDetails.PROFILES.getTag();
                    int length3 = rawOrder.length;
                    Object[] objArrCopyOf = Arrays.copyOf(rawOrder, length3 + 1);
                    objArrCopyOf[length3] = tag;
                    rawOrder = (String[]) objArrCopyOf;
                }
                boolean z11 = rawOrder.length == 0;
                HashMap<Integer, String> map3 = search2ResultsPagerFragment.f48929n0;
                if (!z11) {
                    int i12 = -1;
                    for (String str : rawOrder) {
                        AppSearchResultsResponse.ResultDisplayDetails resultDetailsByName = AppSearchResultsResponse.ResultDisplayDetails.INSTANCE.getResultDetailsByName(str);
                        SearchResultsResponse.SearchSectionResultResponse responseOfType = appSearchResultsResponse.getResponseOfType(str);
                        boolean z12 = responseOfType == null || (data2 = responseOfType.getData()) == null || data2.isEmpty();
                        if (resultDetailsByName != null && ((!resultDetailsByName.getHideInAddMusicMode() || !search2ResultsPagerFragment.isAddMusicToPlaylistMode()) && (resultDetailsByName.getSearchSectionType() != p515z9.f.MUSIC_VIDEOS || search2ResultsPagerFragment.getContext() == null || MediaPlaybackPreferences.getInstance().areMusicVideosAllowed()))) {
                            if (resultDetailsByName.getSearchSectionType() == p515z9.f.PLAYLISTS && appSearchResultsResponse.getSharedPlaylist() != null) {
                                SearchResultsResponse.SearchSectionResultResponse sharedPlaylist = appSearchResultsResponse.getSharedPlaylist();
                                List<MediaEntity> data3 = sharedPlaylist != null ? sharedPlaylist.getData() : null;
                                if (data3 != null && !data3.isEmpty()) {
                                    z12 = false;
                                } else if (resultDetailsByName.getSearchSectionType() == p515z9.f.TOP_RESULTS) {
                                    sharedTop = appSearchResultsResponse.getSharedTop();
                                    if (sharedTop != null) {
                                        data = sharedTop.getData();
                                    } else {
                                        data = null;
                                    }
                                    list = data;
                                    if (list != null) {
                                        z12 = false;
                                    }
                                }
                            } else if (resultDetailsByName.getSearchSectionType() == p515z9.f.TOP_RESULTS && appSearchResultsResponse.getSharedTop() != null) {
                                sharedTop = appSearchResultsResponse.getSharedTop();
                                if (sharedTop != null) {
                                    data = sharedTop.getData();
                                } else {
                                    data = null;
                                }
                                list = data;
                                if (list != null && !list.isEmpty()) {
                                    z12 = false;
                                }
                            }
                            if (!z12) {
                                i12++;
                                map.put(Integer.valueOf(i12), resultDetailsByName.getSearchSectionType());
                                Integer numValueOf2 = Integer.valueOf(i12);
                                if (responseOfType == null || (title = responseOfType.getName()) == null) {
                                    title = resultDetailsByName.getTitle();
                                }
                                map3.put(numValueOf2, title);
                            }
                        }
                    }
                }
                map.toString();
                Objects.toString(map3);
            }
            search2ResultsPagerFragment.f48928m0 = map;
        }
        HashMap<Integer, p515z9.f> map4 = search2ResultsPagerFragment.f48928m0;
        if (map4 != null) {
            map4.isEmpty();
        }
        HashMap<Integer, p515z9.f> map5 = search2ResultsPagerFragment.f48928m0;
        if (map5 == null || map5.isEmpty()) {
            search2ResultsPagerFragment.F1(Da.a.EnumC0030a.STORE);
            Search2PageResultsViewModel search2PageResultsViewModelK5 = search2ResultsPagerFragment.K1();
            String[] order = (search2PageResultsViewModelK5 == null || (searchResultsMeta2 = search2PageResultsViewModelK5.getSearchResultsMeta()) == null || (results2 = searchResultsMeta2.getResults()) == null) ? null : results2.getOrder();
            if (order == null || order.length == 0) {
                Search2PageResultsViewModel search2PageResultsViewModelK6 = search2ResultsPagerFragment.K1();
                ReasonEmptyResult reason = (search2PageResultsViewModelK6 == null || (searchResultsMeta = search2PageResultsViewModelK6.getSearchResultsMeta()) == null || (results = searchResultsMeta.getResults()) == null) ? null : results.getReason();
                if (reason != null) {
                    reason.getText();
                }
                if (reason != null) {
                    reason.getKind();
                }
                AbstractC5973k5 abstractC5973k11 = search2ResultsPagerFragment.f48921f0;
                if (abstractC5973k11 == null || (abstractC5896fc = abstractC5973k11.f72782c0) == null || (customTextView = abstractC5896fc.f72348Y) == null) {
                    return;
                }
                customTextView.setText(reason != null ? reason.getText() : null);
                return;
            }
            return;
        }
        ViewPager2 viewPager3 = search2ResultsPagerFragment.f48922g0;
        if (viewPager3 != null) {
            viewPager3.setVisibility(0);
        }
        a aVar = search2ResultsPagerFragment.f48930o0;
        if (aVar != null) {
            aVar.d();
        }
        Objects.toString(aVar);
        ViewPager2 viewPager4 = search2ResultsPagerFragment.f48922g0;
        if ((viewPager4 != null ? viewPager4.getAdapter() : null) != null) {
            return;
        }
        a aVar2 = search2ResultsPagerFragment.new a(search2ResultsPagerFragment, search2ResultsPagerFragment.f48928m0, search2ResultsPagerFragment.f48926k0 == 1, search2ResultsPagerFragment.numOfFragmentsToPop);
        search2ResultsPagerFragment.f48930o0 = aVar2;
        ViewPager2 viewPager5 = search2ResultsPagerFragment.f48922g0;
        if (viewPager5 != null) {
            viewPager5.setAdapter(aVar2);
        }
        AbstractC5973k5 abstractC5973k12 = search2ResultsPagerFragment.f48921f0;
        TabLayout tabLayout2 = (abstractC5973k12 == null || (c10 = abstractC5973k12.f72780a0) == null) ? null : c10.f69697Z;
        if (tabLayout2 != null && (viewPager2 = search2ResultsPagerFragment.f48922g0) != null) {
            com.google.android.material.tabs.c cVar = new com.google.android.material.tabs.c(tabLayout2, viewPager2, true, new C2.f(search2ResultsPagerFragment));
            search2ResultsPagerFragment.f48931p0 = cVar;
            cVar.a();
        }
        ViewPager2 viewPager6 = search2ResultsPagerFragment.f48922g0;
        if (viewPager6 != null) {
            viewPager6.b(new com.apple.android.music.search.fragments.viewpager.j(search2ResultsPagerFragment));
        }
        Search2PageResultsViewModel search2PageResultsViewModelK7 = search2ResultsPagerFragment.K1();
        if ((search2PageResultsViewModelK7 == null || search2PageResultsViewModelK7.getSelectedFilterIndex() != -1) && (search2PageResultsViewModelK1 = search2ResultsPagerFragment.K1()) != null) {
            int selectedFilterIndex = search2PageResultsViewModelK1.getSelectedFilterIndex();
            ViewPager2 viewPager7 = search2ResultsPagerFragment.f48922g0;
            if (viewPager7 != null) {
                viewPager7.d(selectedFilterIndex, false);
            }
        }
    }

    @Override // Da.a
    public final void F1(Da.a.EnumC0030a searchType) {
        kotlin.jvm.internal.l.g(searchType, "searchType");
        super.F1(searchType);
        ViewPager2 viewPager2 = this.f48922g0;
        if (viewPager2 != null) {
            viewPager2.setVisibility(8);
        }
    }

    @Override // Da.a
    public final void H1(Da.a.EnumC0030a enumC0030a) {
        super.H1(enumC0030a);
        ViewPager2 viewPager2 = this.f48922g0;
        if (viewPager2 != null) {
            viewPager2.setVisibility(8);
        }
    }

    public final Search2ResultsPageFragment J1() {
        ViewPager2 viewPager2 = this.f48922g0;
        int currentItem = viewPager2 != null ? viewPager2.getCurrentItem() : -1;
        if (currentItem == -1) {
            return null;
        }
        try {
            ComponentCallbacksC2867o componentCallbacksC2867oE = getChildFragmentManager().E("f" + currentItem);
            if (componentCallbacksC2867oE instanceof Search2ResultsPageFragment) {
                return (Search2ResultsPageFragment) componentCallbacksC2867oE;
            }
        } catch (IllegalStateException unused) {
        }
        return null;
    }

    public final Search2PageResultsViewModel K1() {
        return (Search2PageResultsViewModel) this.f48933r0.getValue();
    }

    public final void L1() {
        N8.c cVarE;
        SearchViewModel<Object> searchViewModel = this.f2844c0;
        Objects.toString(searchViewModel != null ? searchViewModel.queryContext : null);
        SearchViewModel<Object> searchViewModel2 = this.f2844c0;
        QueryContext queryContext = searchViewModel2 != null ? searchViewModel2.queryContext : null;
        if (queryContext == null) {
            return;
        }
        Search2ResultsPageFragment search2ResultsPageFragmentJ1 = J1();
        N8.d metricImpressionLogger = search2ResultsPageFragmentJ1 != null ? search2ResultsPageFragmentJ1.getF26924a() : null;
        Objects.toString(metricImpressionLogger);
        if (metricImpressionLogger != null) {
            String answer = queryContext.getAnswer();
            if (answer == null) {
                answer = "SearchQueryContext";
            }
            cVarE = metricImpressionLogger.e(answer);
        } else {
            cVarE = null;
        }
        if (cVarE == null) {
            N8.c.b bVar = new N8.c.b();
            bVar.f13243k = queryContext.getText();
            bVar.f13234b = "SearchQueryContext";
            String answer2 = queryContext.getAnswer();
            if (answer2 == null) {
                answer2 = "SearchQueryContext";
            }
            bVar.f13233a = answer2;
            bVar.f13236d = -1;
            bVar.b(System.currentTimeMillis());
            N8.c cVarA = bVar.a();
            Search2ResultsPageFragment search2ResultsPageFragmentJ2 = J1();
            N8.d metricImpressionLogger2 = search2ResultsPageFragmentJ2 != null ? search2ResultsPageFragmentJ2.getF26924a() : null;
            if (metricImpressionLogger2 != null) {
                metricImpressionLogger2.h(cVarA, "0");
            }
        }
        if (metricImpressionLogger != null) {
            String answer3 = queryContext.getAnswer();
            metricImpressionLogger.b(answer3 != null ? answer3 : "SearchQueryContext");
        }
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        return "Search_".concat(getMetricPageId());
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        if (this.f48924i0 == -1) {
            return "";
        }
        ViewPager2 viewPager2 = this.f48922g0;
        if ((viewPager2 != null ? viewPager2.getAdapter() : null) == null) {
            return "";
        }
        ViewPager2 viewPager3 = this.f48922g0;
        RecyclerView.f adapter = viewPager3 != null ? viewPager3.getAdapter() : null;
        kotlin.jvm.internal.l.e(adapter, "null cannot be cast to non-null type com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.ScreenSlidePagerAdapter");
        int i10 = this.f48924i0;
        HashMap<Integer, p515z9.f> map = ((a) adapter).f48937n;
        p515z9.f fVar = map != null ? map.get(Integer.valueOf(i10)) : null;
        String strE = fVar != null ? fVar.e() : null;
        return strE == null ? "" : strE;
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

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
        SearchViewModel<Object> searchViewModel = this.f2844c0;
        if (searchViewModel != null) {
            searchViewModel.setShowSearchKeyboardAutomatically(Boolean.FALSE);
        }
        return M.g(this).f();
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f48932q0 = new com.apple.android.music.library2.y(this, 2);
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String newSearchTerm;
        Search2PageResultsViewModel search2PageResultsViewModelK1;
        MutableLiveData<T0<Search2PageResultsViewModel.d>> searchResultsPageLiveData;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        com.apple.android.music.library2.y yVar = this.f48932q0;
        if (yVar != null && (search2PageResultsViewModelK1 = K1()) != null && (searchResultsPageLiveData = search2PageResultsViewModelK1.getSearchResultsPageLiveData()) != null) {
            searchResultsPageLiveData.observe(getViewLifecycleOwner(), yVar);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f48926k0 = arguments.getInt("source_selected_tab_search");
        }
        Search2PageResultsViewModel search2PageResultsViewModelK2 = K1();
        if (search2PageResultsViewModelK2 != null) {
            search2PageResultsViewModelK2.setAddMusicMode(isAddMusicToPlaylistMode());
        }
        Bundle arguments2 = getArguments();
        this.numOfFragmentsToPop = arguments2 != null ? arguments2.getInt("intent_key_fragments_to_pop", 0) : 0;
        SearchViewModel<Object> searchViewModel = this.f2844c0;
        if (searchViewModel != null && (newSearchTerm = searchViewModel.getNewSearchTerm()) != null) {
            Da.a.EnumC0030a enumC0030a = this.f48926k0 == 0 ? Da.a.EnumC0030a.STORE : Da.a.EnumC0030a.LIBRARY;
            H1(enumC0030a);
            Objects.toString(enumC0030a);
            Search2PageResultsViewModel search2PageResultsViewModelK3 = K1();
            if (search2PageResultsViewModelK3 != null) {
                search2PageResultsViewModelK3.performSearch(newSearchTerm, enumC0030a);
            }
        }
        AbstractC5973k5 abstractC5973k5 = (AbstractC5973k5) androidx.databinding.g.d(inflater, R.layout.fragment_search2_view_pager, viewGroup, false, androidx.databinding.g.f30585b);
        abstractC5973k5.g0(getViewLifecycleOwner());
        abstractC5973k5.v0(getMainViewModel().getLiveStatusBarHeight());
        abstractC5973k5.q0(isAddMusicToPlaylistMode());
        abstractC5973k5.o0(isTablet() ? f1.d(requireContext()) : 0);
        Bundle arguments3 = getArguments();
        if (arguments3 != null && DialogHostFragmentKt.c(arguments3)) {
            abstractC5973k5.p0(Float.valueOf(getResources().getDimension(R.dimen.playlist_item_margin_horizontal)));
        }
        this.f48921f0 = abstractC5973k5;
        View view = abstractC5973k5.f30564d;
        if (view != null) {
            J3.F f10 = new J3.F(this);
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            x2.E.d.m(view, f10);
        }
        return view;
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        this.f48927l0 = null;
        com.google.android.material.tabs.c cVar = this.f48931p0;
        if (cVar != null && cVar.f55180g) {
            cVar.b();
            this.f48931p0 = null;
        }
        ViewPager2 viewPager2 = this.f48922g0;
        if (viewPager2 != null) {
            viewPager2.setAdapter(null);
        }
        this.f48922g0 = null;
        this.f48923h0 = null;
        this.f48930o0 = null;
        this.f48928m0 = null;
        this.f48929n0.clear();
        this.f48921f0 = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        if (item.getItemId() != R.id.menu_item_positive_option) {
            return super.onOptionsItemSelected(item);
        }
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
            return false;
        }
        popUntilAddMusicFragment();
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        CustomSearchView customSearchView = this.f48923h0;
        if (customSearchView != null) {
            customSearchView.clearFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x015e  */
    @Override // Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        Mb mb2;
        ExpandCollapseTextView expandCollapseTextView;
        Mb mb3;
        CustomTextView customTextView;
        Mb mb4;
        CustomTextView customTextView2;
        Mb mb5;
        MaterialCardView materialCardView;
        Mb mb6;
        CustomTextView customTextView3;
        Mb mb7;
        CustomTextView customTextView4;
        Mb mb8;
        ExpandCollapseTextView expandCollapseTextView2;
        Mb mb9;
        CustomTextView customTextView5;
        CustomSearchView customSearchView;
        String newSearchTerm;
        Resources resources;
        Resources resources2;
        AbstractC5997lc abstractC5997lc;
        AbstractC5997lc abstractC5997lc2;
        AbstractC5997lc abstractC5997lc3;
        RelativeLayout relativeLayout;
        LinearLayout linearLayout;
        AbstractC5997lc abstractC5997lc4;
        AbstractC5896fc abstractC5896fc;
        C2 c10;
        int i10 = 1;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        this.f48927l0 = new Ga.e(this, false);
        AbstractC5973k5 abstractC5973k5 = this.f48921f0;
        ViewPager2 viewPager2 = (abstractC5973k5 == null || (c10 = abstractC5973k5.f72780a0) == null) ? null : c10.f69696Y;
        this.f48922g0 = viewPager2;
        this.f2841Z = (abstractC5973k5 == null || (abstractC5896fc = abstractC5973k5.f72782c0) == null) ? null : abstractC5896fc.f72347X;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(2);
        }
        ViewPager2 viewPager3 = this.f48922g0;
        if (viewPager3 != null) {
            viewPager3.setUserInputEnabled(false);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        N8.c cVar = new N8.c();
        new ArrayList();
        cVar.f13212a = "filters";
        cVar.f13213b = 0;
        cVar.f13214c = "shelf";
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
        N8.d dVar = this.f2846e0;
        if (dVar != null) {
            dVar.h(cVar, "-1");
        }
        AbstractC5973k5 abstractC5973k6 = this.f48921f0;
        ImageButton imageButton = (abstractC5973k6 == null || (abstractC5997lc4 = abstractC5973k6.f72781b0) == null) ? null : abstractC5997lc4.f72906X;
        if (imageButton != null) {
            imageButton.setVisibility(0);
        }
        if (imageButton != null) {
            imageButton.setOnClickListener(new D9.b(this, 5));
        }
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.c(arguments)) {
            AbstractC5973k5 abstractC5973k7 = this.f48921f0;
            if (abstractC5973k7 != null && (linearLayout = abstractC5973k7.f72777X) != null) {
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                linearLayout.setLayoutParams(marginLayoutParams);
            }
            AbstractC5973k5 abstractC5973k8 = this.f48921f0;
            if (abstractC5973k8 != null && (abstractC5997lc3 = abstractC5973k8.f72781b0) != null && (relativeLayout = abstractC5997lc3.f72909a0) != null) {
                relativeLayout.setPadding(relativeLayout.getPaddingLeft(), 0, relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
            }
            if (imageButton != null) {
                imageButton.setVisibility(8);
            }
            AbstractC5973k5 abstractC5973k9 = this.f48921f0;
            ImageButton imageButton2 = (abstractC5973k9 == null || (abstractC5997lc2 = abstractC5973k9.f72781b0) == null) ? null : abstractC5997lc2.f72907Y;
            if (imageButton2 != null) {
                imageButton2.setVisibility(8);
            }
            if (imageButton2 != null) {
                imageButton2.setOnClickListener(new ViewOnClickListenerC3763m(this, i10));
            }
        }
        AbstractC5973k5 abstractC5973k10 = this.f48921f0;
        CustomSearchView customSearchView2 = (abstractC5973k10 == null || (abstractC5997lc = abstractC5973k10.f72781b0) == null) ? null : abstractC5997lc.f72911c0;
        this.f48923h0 = customSearchView2;
        if (customSearchView2 != null) {
            customSearchView2.setIconifiedByDefault(false);
        }
        SearchViewModel<Object> searchViewModel = this.f2844c0;
        if (searchViewModel == null || (newSearchTerm = searchViewModel.getNewSearchTerm()) == null) {
            string = null;
        } else if (this.f48926k0 == 0) {
            Context context = getContext();
            if (context == null || (resources2 = context.getResources()) == null) {
                string = null;
            } else {
                string = resources2.getString(R.string.search_query_in_apple_music, TextUtils.htmlEncode(newSearchTerm));
            }
        } else {
            Context context2 = getContext();
            if (context2 == null || (resources = context2.getResources()) == null) {
                string = null;
            } else {
                string = resources.getString(R.string.search_query_in_library, TextUtils.htmlEncode(newSearchTerm));
            }
        }
        if (string != null && (customSearchView = this.f48923h0) != null) {
            C4153i c4153i = C4153i.f51285a;
            customSearchView.s(Html.fromHtml(string, 0), false);
        }
        CustomSearchView customSearchView3 = this.f48923h0;
        if (customSearchView3 != null) {
            customSearchView3.clearFocus();
        }
        BagConfig bagConfigB = C1151a.b();
        CustomSearchView customSearchView4 = this.f48923h0;
        if (customSearchView4 != null) {
            customSearchView4.setQueryHint(getString((bagConfigB == null || !bagConfigB.getIsSearchLyricsEnabled()) ? R.string.search_apple_music : R.string.search_hint_complete));
        }
        CustomSearchView customSearchView5 = this.f48923h0;
        if (customSearchView5 != null) {
            customSearchView5.setOnQueryTextFocusChangeListener(new U(this, i10));
        }
        CustomSearchView customSearchView6 = this.f48923h0;
        EditText editText = customSearchView6 != null ? (EditText) customSearchView6.findViewById(R.id.search_src_text) : null;
        if (editText != null) {
            editText.setTextDirection(2);
            editText.setTextAlignment(2);
        }
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        x2.E.c.b(view);
        AbstractC5973k5 abstractC5973k11 = this.f48921f0;
        if (abstractC5973k11 != null && (mb9 = abstractC5973k11.f72779Z) != null && (customTextView5 = mb9.f70569b0) != null) {
            customTextView5.setLineHeight(customTextView5.getLineHeight() + 2);
        }
        AbstractC5973k5 abstractC5973k12 = this.f48921f0;
        if (abstractC5973k12 != null && (mb8 = abstractC5973k12.f72779Z) != null && (expandCollapseTextView2 = mb8.f70568a0) != null) {
            expandCollapseTextView2.setLineHeight(expandCollapseTextView2.getLineHeight() + 2);
            expandCollapseTextView2.setActionContext("searchQueryContext");
        }
        AbstractC5973k5 abstractC5973k13 = this.f48921f0;
        if (abstractC5973k13 != null && (mb7 = abstractC5973k13.f72779Z) != null && (customTextView4 = mb7.f70567Z) != null) {
            customTextView4.setLineHeight(customTextView4.getLineHeight() + 2);
        }
        AbstractC5973k5 abstractC5973k14 = this.f48921f0;
        if (abstractC5973k14 != null && (mb6 = abstractC5973k14.f72779Z) != null && (customTextView3 = mb6.f70566Y) != null) {
            customTextView3.setOnClickListener(new Gf.m(this, 3));
        }
        AbstractC5973k5 abstractC5973k15 = this.f48921f0;
        ViewOnLongClickListenerC4069h viewOnLongClickListenerC4069h = this.f48935t0;
        if (abstractC5973k15 != null && (mb5 = abstractC5973k15.f72779Z) != null && (materialCardView = mb5.f70565X) != null) {
            materialCardView.setOnLongClickListener(viewOnLongClickListenerC4069h);
        }
        AbstractC5973k5 abstractC5973k16 = this.f48921f0;
        if (abstractC5973k16 != null && (mb4 = abstractC5973k16.f72779Z) != null && (customTextView2 = mb4.f70569b0) != null) {
            customTextView2.setOnLongClickListener(viewOnLongClickListenerC4069h);
        }
        AbstractC5973k5 abstractC5973k17 = this.f48921f0;
        if (abstractC5973k17 != null && (mb3 = abstractC5973k17.f72779Z) != null && (customTextView = mb3.f70566Y) != null) {
            customTextView.setOnLongClickListener(viewOnLongClickListenerC4069h);
        }
        AbstractC5973k5 abstractC5973k18 = this.f48921f0;
        if (abstractC5973k18 == null || (mb2 = abstractC5973k18.f72779Z) == null || (expandCollapseTextView = mb2.f70568a0) == null) {
            return;
        }
        expandCollapseTextView.setOnLongClickListener(viewOnLongClickListenerC4069h);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        Search2PageResultsViewModel search2PageResultsViewModelK1 = K1();
        if (search2PageResultsViewModelK1 != null) {
            search2PageResultsViewModelK1.refreshSearchResultsData();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showResponseErrorPage(boolean z10) {
        super.showResponseErrorPage(z10);
        ViewPager2 viewPager2 = this.f48922g0;
        if (viewPager2 != null) {
            viewPager2.setVisibility(8);
        }
    }
}
