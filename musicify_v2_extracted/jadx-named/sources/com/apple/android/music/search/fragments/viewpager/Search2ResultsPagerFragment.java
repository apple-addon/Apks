package com.apple.android.music.search.fragments.viewpager;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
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
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.common.views.ViewOnFocusChangeListenerC12104U;
import com.apple.android.music.library2.C12875y;
import com.apple.android.music.listennow.ViewOnClickListenerC13192m;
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
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p005A5.AbstractC0066b;
import p032Ba.C0278A;
import p046C2.C0480f;
import p075D9.ViewOnClickListenerC0825b;
import p076Da.AbstractC0841a;
import p089E1.C0953M;
import p135G5.C1548d;
import p140Ga.C1630e;
import p145Gf.ViewOnClickListenerC1685m;
import p150H.C1787a;
import p195J3.C2454F;
import p195J3.C2495e;
import p282N8.C3931c;
import p282N8.C3932d;
import p712ja.C19403T0;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC21906C2;
import p829q8.AbstractC22085Mb;
import p829q8.AbstractC22413fc;
import p829q8.AbstractC22496k5;
import p829q8.AbstractC22521lc;
import p865s3.AbstractC23015a;
import p943x2.C24861E;
import p943x2.C24873Q;
import p993z9.EnumC25768f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;", "LDa/a;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Search2ResultsPagerFragment extends AbstractC0841a {

    /* JADX INFO: renamed from: u0 */
    public static final /* synthetic */ int f50285u0 = 0;

    /* JADX INFO: renamed from: f0 */
    public AbstractC22496k5 f50286f0;

    /* JADX INFO: renamed from: g0 */
    public ViewPager2 f50287g0;

    /* JADX INFO: renamed from: h0 */
    public CustomSearchView f50288h0;

    /* JADX INFO: renamed from: k0 */
    public int f50291k0;

    /* JADX INFO: renamed from: l0 */
    public C1630e f50292l0;

    /* JADX INFO: renamed from: m0 */
    public HashMap<Integer, EnumC25768f> f50293m0;

    /* JADX INFO: renamed from: o0 */
    public C14698a f50295o0;

    /* JADX INFO: renamed from: p0 */
    public C17681c f50296p0;

    /* JADX INFO: renamed from: q0 */
    public C12875y f50297q0;

    /* JADX INFO: renamed from: r0 */
    public final C9163d0 f50298r0;

    /* JADX INFO: renamed from: s0 */
    public final C9163d0 f50299s0;

    /* JADX INFO: renamed from: t0 */
    public final ViewOnLongClickListenerC14725h f50300t0;

    /* JADX INFO: renamed from: i0 */
    public int f50289i0 = -1;

    /* JADX INFO: renamed from: j0 */
    public boolean f50290j0 = true;

    /* JADX INFO: renamed from: n0 */
    public final HashMap<Integer, String> f50294n0 = new HashMap<>();

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class C14698a extends AbstractC0066b {

        /* JADX INFO: renamed from: l */
        public final boolean f50301l;

        /* JADX INFO: renamed from: m */
        public final int f50302m;

        /* JADX INFO: renamed from: n */
        public final HashMap<Integer, EnumC25768f> f50303n;

        public C14698a(Search2ResultsPagerFragment search2ResultsPagerFragment, HashMap map, boolean z10, int i10) {
            super(search2ResultsPagerFragment);
            this.f50301l = z10;
            this.f50302m = i10;
            this.f50303n = map;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: d */
        public final int mo8627d() {
            HashMap<Integer, EnumC25768f> map = this.f50303n;
            if (map != null) {
                return map.size();
            }
            return 0;
        }

        @Override // p005A5.AbstractC0066b
        /* JADX INFO: renamed from: y */
        public final ComponentCallbacksC9028o mo203y(int i10) {
            int i11 = this.f50302m;
            boolean z10 = this.f50301l;
            HashMap<Integer, EnumC25768f> map = this.f50303n;
            EnumC25768f enumC25768f = map != null ? map.get(Integer.valueOf(i10)) : null;
            int i12 = Search2ResultsPagerFragment.f50285u0;
            Objects.toString(enumC25768f);
            Search2ResultsPagerFragment search2ResultsPagerFragment = Search2ResultsPagerFragment.this;
            if (enumC25768f != null) {
                int i13 = Search2ResultsPageFragment.f50271p0;
                return Search2ResultsPageFragment.C14695a.m18902a(search2ResultsPagerFragment, enumC25768f, i10, z10, i11);
            }
            int i14 = Search2ResultsPageFragment.f50271p0;
            return Search2ResultsPageFragment.C14695a.m18902a(search2ResultsPagerFragment, EnumC25768f.NONE, i10, z10, i11);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14699b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50305a;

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
            f50305a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14700c extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14700c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return Search2ResultsPagerFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14701d extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14700c f50307a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14701d(C14700c c14700c) {
            super(0);
            this.f50307a = c14700c;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50307a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14702e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50308a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14702e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50308a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50308a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14703f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50309a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14703f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50309a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50309a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14704g extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14704g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return Search2ResultsPagerFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14705h extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14704g f50311a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14705h(C14704g c14704g) {
            super(0);
            this.f50311a = c14704g;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50311a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14706i extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50312a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14706i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50312a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50312a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14707j extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50313a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14707j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50313a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50313a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.apple.android.music.search.fragments.viewpager.h] */
    public Search2ResultsPagerFragment() {
        C0278A c0278a = new C0278A(this, 5);
        C14700c c14700c = new C14700c();
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(enumC8536m, new C14701d(c14700c));
        C19966H c19966h = C19965G.f64588a;
        this.f50298r0 = C9009a0.m12306a(this, c19966h.mo26494b(Search2PageResultsViewModel.class), new C14702e(interfaceC8534kM11030a), new C14703f(interfaceC8534kM11030a), c0278a);
        C1548d c1548d = new C1548d(this, 4);
        InterfaceC8534k interfaceC8534kM11030a2 = C8535l.m11030a(enumC8536m, new C14705h(new C14704g()));
        this.f50299s0 = C9009a0.m12306a(this, c19966h.mo26494b(RecentlySearchedViewModel.class), new C14706i(interfaceC8534kM11030a2), new C14707j(interfaceC8534kM11030a2), c1548d);
        this.f50300t0 = new View.OnLongClickListener() { // from class: com.apple.android.music.search.fragments.viewpager.h
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                Search2ResultsPagerFragment search2ResultsPagerFragment = this.f50376a;
                C1630e c1630e = search2ResultsPagerFragment.f50292l0;
                if (c1630e != null) {
                    c1630e.mo15846s(0, view, MediaEntity.toCollectionItemView$default(search2ResultsPagerFragment.f2846c0.queryContext, null, 1, null));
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
    /* JADX INFO: renamed from: I1 */
    public static void m18903I1(Search2ResultsPagerFragment search2ResultsPagerFragment, C11590T0 viewModelResult) {
        Search2PageResultsViewModel search2PageResultsViewModelM18905K1;
        ViewPager2 viewPager2;
        AbstractC21906C2 abstractC21906C2;
        AbstractC22413fc abstractC22413fc;
        CustomTextView customTextView;
        Meta searchResultsMeta;
        Results results;
        Meta searchResultsMeta2;
        Results results2;
        HashMap<Integer, EnumC25768f> map;
        AppSearchResultsResponse appSearchResultsResponse;
        SearchResultsResponse.SearchSectionResultResponse sharedTop;
        List<MediaEntity> data;
        List<MediaEntity> list;
        String title;
        List<MediaEntity> data2;
        Meta searchResultsMeta3;
        Results results3;
        AbstractC22496k5 abstractC22496k5;
        AbstractC21906C2 abstractC21906C3;
        TabLayout tabLayout;
        Meta searchResultsMeta4;
        Results results4;
        Boolean hideCategories;
        String strM3980a;
        String text;
        String label;
        SpannableString spannableString;
        QueryContextLink[] links;
        QueryContextLink queryContextLink;
        AbstractC22085Mb abstractC22085Mb;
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
        C19981l.m26525g(viewModelResult, "viewModelResult");
        RecyclerView recyclerView = search2ResultsPagerFragment.f2837T;
        if (recyclerView != null) {
            recyclerView.getVisibility();
        }
        EnumC11592U0 enumC11592U0 = viewModelResult.f41890a;
        int i10 = enumC11592U0 == null ? -1 : C14699b.f50305a[enumC11592U0.ordinal()];
        if (i10 == 1) {
            HashMap<Integer, EnumC25768f> map2 = search2ResultsPagerFragment.f50293m0;
            if (map2 != null && !map2.isEmpty()) {
                z10 = false;
            }
            if (z10) {
                search2ResultsPagerFragment.mo1498H1(AbstractC0841a.a.STORE);
                return;
            }
            return;
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 != 4) {
                return;
            }
            search2ResultsPagerFragment.m1493C1();
            search2ResultsPagerFragment.showResponseErrorPage(false);
            return;
        }
        search2ResultsPagerFragment.m1493C1();
        if (search2ResultsPagerFragment.f50293m0 == null) {
            Search2PageResultsViewModel.C14648d c14648d = (Search2PageResultsViewModel.C14648d) viewModelResult.f41892c;
            if (c14648d == null || (appSearchResultsResponse = c14648d.f50175a) == null) {
                map = null;
            } else {
                SearchViewModel<Object> searchViewModel = search2ResultsPagerFragment.f2846c0;
                if (searchViewModel != null) {
                    SearchResultsResponse searchResultsResponse = appSearchResultsResponse.getSearchResultsResponse();
                    searchViewModel.queryContext = searchResultsResponse != null ? searchResultsResponse.getQueryContext() : null;
                }
                SearchViewModel<Object> searchViewModel2 = search2ResultsPagerFragment.f2846c0;
                if (searchViewModel2 != null && (queryContext4 = searchViewModel2.queryContext) != null) {
                    Search2PageResultsViewModel search2PageResultsViewModelM18905K2 = search2ResultsPagerFragment.m18905K1();
                    queryContext4.setDataSetId((search2PageResultsViewModelM18905K2 == null || (searchResultsMeta5 = search2PageResultsViewModelM18905K2.getSearchResultsMeta()) == null || (metrics = searchResultsMeta5.getMetrics()) == null) ? null : metrics.getDataSetId());
                }
                SearchViewModel<Object> searchViewModel3 = search2ResultsPagerFragment.f2846c0;
                if (searchViewModel3 != null && (queryContext3 = searchViewModel3.queryContext) != null) {
                    queryContext3.setSearchTerm(searchViewModel3.getNewSearchTerm());
                }
                SearchViewModel<Object> searchViewModel4 = search2ResultsPagerFragment.f2846c0;
                if (searchViewModel4 != null) {
                    SearchResultsResponse searchResultsResponse2 = appSearchResultsResponse.getSearchResultsResponse();
                    searchViewModel4.citations = (searchResultsResponse2 == null || (queryContext2 = searchResultsResponse2.getQueryContext()) == null) ? null : queryContext2.getCitations();
                }
                SearchViewModel<Object> searchViewModel5 = search2ResultsPagerFragment.f2846c0;
                if (searchViewModel5 != null) {
                    SearchResultsResponse searchResultsResponse3 = appSearchResultsResponse.getSearchResultsResponse();
                    searchViewModel5.links = (searchResultsResponse3 == null || (queryContext = searchResultsResponse3.getQueryContext()) == null) ? null : queryContext.getLinks();
                }
                SearchResultsResponse searchResultsResponse4 = appSearchResultsResponse.getSearchResultsResponse();
                QueryContext queryContext5 = searchResultsResponse4 != null ? searchResultsResponse4.getQueryContext() : null;
                AbstractC22496k5 abstractC22496k6 = search2ResultsPagerFragment.f50286f0;
                if (abstractC22496k6 != null) {
                    abstractC22496k6.mo28960t0(queryContext5 != null ? queryContext5.getText() : null);
                }
                AbstractC22496k5 abstractC22496k7 = search2ResultsPagerFragment.f50286f0;
                if (abstractC22496k7 != null) {
                    abstractC22496k7.mo28961u0(queryContext5 != null ? queryContext5.getAnswer() : null);
                }
                AbstractC22496k5 abstractC22496k8 = search2ResultsPagerFragment.f50286f0;
                if (abstractC22496k8 != null) {
                    if (queryContext5 == null || (citations = queryContext5.getCitations()) == null || citations.length == 0) {
                        source = null;
                    } else {
                        Citation[] citations2 = queryContext5.getCitations();
                        Integer numValueOf = citations2 != null ? Integer.valueOf(citations2.length) : null;
                        if (numValueOf != null && numValueOf.intValue() == 0) {
                            source = null;
                        } else if (numValueOf != null && numValueOf.intValue() == 1) {
                            Citation[] citations3 = queryContext5.getCitations();
                            if (citations3 == null || (citation8 = (Citation) C10075n.m14359S(citations3)) == null) {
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
                            C19981l.m26524f(string, "getString(...)");
                            source = String.format(string, Arrays.copyOf(new Object[]{source2, source3}, 2));
                        } else if (numValueOf != null && numValueOf.intValue() == 3) {
                            Citation[] citations6 = queryContext5.getCitations();
                            String source4 = (citations6 == null || (citation5 = citations6[0]) == null) ? null : citation5.getSource();
                            Citation[] citations7 = queryContext5.getCitations();
                            String source5 = (citations7 == null || (citation4 = citations7[1]) == null) ? null : citation4.getSource();
                            Citation[] citations8 = queryContext5.getCitations();
                            String source6 = (citations8 == null || (citation3 = citations8[2]) == null) ? null : citation3.getSource();
                            String string2 = search2ResultsPagerFragment.getResources().getString(R.string.three_query_context_sources);
                            C19981l.m26524f(string2, "getString(...)");
                            source = String.format(string2, Arrays.copyOf(new Object[]{source4, source5, source6}, 3));
                        } else {
                            Citation[] citations9 = queryContext5.getCitations();
                            String source7 = (citations9 == null || (citation2 = citations9[0]) == null) ? null : citation2.getSource();
                            Citation[] citations10 = queryContext5.getCitations();
                            String source8 = (citations10 == null || (citation = citations10[1]) == null) ? null : citation.getSource();
                            Citation[] citations11 = queryContext5.getCitations();
                            int length = citations11 != null ? citations11.length : 0;
                            String string3 = search2ResultsPagerFragment.getResources().getString(R.string.many_query_context_sources);
                            C19981l.m26524f(string3, "getString(...)");
                            source = String.format(string3, Arrays.copyOf(new Object[]{source7, source8, Integer.valueOf(length - 2)}, 3));
                        }
                    }
                    abstractC22496k8.mo28959s0(source);
                }
                QueryContextLink[] links3 = queryContext5 != null ? queryContext5.getLinks() : null;
                if (links3 != null && links3.length != 0) {
                    String text2 = queryContext5 != null ? queryContext5.getText() : null;
                    if (text2 != null && text2.length() != 0) {
                        String text3 = queryContext5 != null ? queryContext5.getText() : null;
                        if (text3 == null || text3.length() == 0) {
                            strM3980a = null;
                        } else {
                            if (queryContext5 == null || (links2 = queryContext5.getLinks()) == null || (queryContextLink2 = (QueryContextLink) C10075n.m14359S(links2)) == null || (label2 = queryContextLink2.getLabel()) == null) {
                                label2 = "";
                            }
                            strM3980a = C2495e.m3980a(queryContext5 != null ? queryContext5.getText() : null, " ", label2);
                        }
                        AbstractC22496k5 abstractC22496k9 = search2ResultsPagerFragment.f50286f0;
                        CustomTextView customTextView2 = (abstractC22496k9 == null || (abstractC22085Mb = abstractC22496k9.f74487Z) == null) ? null : abstractC22085Mb.f72275Z;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM3980a);
                        C14726i c14726i = new C14726i(search2ResultsPagerFragment);
                        if (queryContext5 == null || (text = queryContext5.getText()) == null) {
                            text = "";
                        }
                        if (queryContext5 == null || (links = queryContext5.getLinks()) == null || (queryContextLink = (QueryContextLink) C10075n.m14359S(links)) == null || (label = queryContextLink.getLabel()) == null) {
                            label = "";
                        }
                        int length2 = text.length() + 1;
                        spannableStringBuilder.setSpan(c14726i, length2, label.length() + length2, 33);
                        Context contextRequireContext = search2ResultsPagerFragment.requireContext();
                        int i11 = C15557f1.f52645a;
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
                        AbstractC22496k5 abstractC22496k10 = search2ResultsPagerFragment.f50286f0;
                        if (abstractC22496k10 != null) {
                            abstractC22496k10.mo28958r0(spannableStringBuilder);
                        }
                        if (customTextView2 != null) {
                            customTextView2.setMovementMethod(LinkMovementMethod.getInstance());
                        }
                    }
                }
                Search2PageResultsViewModel search2PageResultsViewModelM18905K3 = search2ResultsPagerFragment.m18905K1();
                if (((search2PageResultsViewModelM18905K3 == null || (searchResultsMeta4 = search2PageResultsViewModelM18905K3.getSearchResultsMeta()) == null || (results4 = searchResultsMeta4.getResults()) == null || (hideCategories = results4.getHideCategories()) == null) ? false : hideCategories.booleanValue()) && (abstractC22496k5 = search2ResultsPagerFragment.f50286f0) != null && (abstractC21906C3 = abstractC22496k5.f74488a0) != null && (tabLayout = abstractC21906C3.f71405Z) != null) {
                    tabLayout.setVisibility(8);
                }
                map = new HashMap<>();
                Search2PageResultsViewModel search2PageResultsViewModelM18905K4 = search2ResultsPagerFragment.m18905K1();
                String[] rawOrder = (search2PageResultsViewModelM18905K4 == null || (searchResultsMeta3 = search2PageResultsViewModelM18905K4.getSearchResultsMeta()) == null || (results3 = searchResultsMeta3.getResults()) == null) ? null : results3.getRawOrder();
                if (rawOrder == null || rawOrder.length == 0) {
                    rawOrder = AppSearchResultsResponse.ResultDisplayDetails.INSTANCE.getDefaultOrder();
                } else if (C19403T0.m25713a()) {
                    String tag = AppSearchResultsResponse.ResultDisplayDetails.PROFILES.getTag();
                    int length3 = rawOrder.length;
                    Object[] objArrCopyOf = Arrays.copyOf(rawOrder, length3 + 1);
                    objArrCopyOf[length3] = tag;
                    rawOrder = (String[]) objArrCopyOf;
                }
                boolean z11 = rawOrder.length == 0;
                HashMap<Integer, String> map3 = search2ResultsPagerFragment.f50294n0;
                if (!z11) {
                    int i12 = -1;
                    for (String str : rawOrder) {
                        AppSearchResultsResponse.ResultDisplayDetails resultDetailsByName = AppSearchResultsResponse.ResultDisplayDetails.INSTANCE.getResultDetailsByName(str);
                        SearchResultsResponse.SearchSectionResultResponse responseOfType = appSearchResultsResponse.getResponseOfType(str);
                        boolean z12 = responseOfType == null || (data2 = responseOfType.getData()) == null || data2.isEmpty();
                        if (resultDetailsByName != null && ((!resultDetailsByName.getHideInAddMusicMode() || !search2ResultsPagerFragment.isAddMusicToPlaylistMode()) && (resultDetailsByName.getSearchSectionType() != EnumC25768f.MUSIC_VIDEOS || search2ResultsPagerFragment.getContext() == null || MediaPlaybackPreferences.getInstance().areMusicVideosAllowed()))) {
                            if (resultDetailsByName.getSearchSectionType() == EnumC25768f.PLAYLISTS && appSearchResultsResponse.getSharedPlaylist() != null) {
                                SearchResultsResponse.SearchSectionResultResponse sharedPlaylist = appSearchResultsResponse.getSharedPlaylist();
                                List<MediaEntity> data3 = sharedPlaylist != null ? sharedPlaylist.getData() : null;
                                if (data3 != null && !data3.isEmpty()) {
                                    z12 = false;
                                } else if (resultDetailsByName.getSearchSectionType() == EnumC25768f.TOP_RESULTS) {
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
                            } else if (resultDetailsByName.getSearchSectionType() == EnumC25768f.TOP_RESULTS && appSearchResultsResponse.getSharedTop() != null) {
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
            search2ResultsPagerFragment.f50293m0 = map;
        }
        HashMap<Integer, EnumC25768f> map4 = search2ResultsPagerFragment.f50293m0;
        if (map4 != null) {
            map4.isEmpty();
        }
        HashMap<Integer, EnumC25768f> map5 = search2ResultsPagerFragment.f50293m0;
        if (map5 == null || map5.isEmpty()) {
            search2ResultsPagerFragment.mo1496F1(AbstractC0841a.a.STORE);
            Search2PageResultsViewModel search2PageResultsViewModelM18905K5 = search2ResultsPagerFragment.m18905K1();
            String[] order = (search2PageResultsViewModelM18905K5 == null || (searchResultsMeta2 = search2PageResultsViewModelM18905K5.getSearchResultsMeta()) == null || (results2 = searchResultsMeta2.getResults()) == null) ? null : results2.getOrder();
            if (order == null || order.length == 0) {
                Search2PageResultsViewModel search2PageResultsViewModelM18905K6 = search2ResultsPagerFragment.m18905K1();
                ReasonEmptyResult reason = (search2PageResultsViewModelM18905K6 == null || (searchResultsMeta = search2PageResultsViewModelM18905K6.getSearchResultsMeta()) == null || (results = searchResultsMeta.getResults()) == null) ? null : results.getReason();
                if (reason != null) {
                    reason.getText();
                }
                if (reason != null) {
                    reason.getKind();
                }
                AbstractC22496k5 abstractC22496k11 = search2ResultsPagerFragment.f50286f0;
                if (abstractC22496k11 == null || (abstractC22413fc = abstractC22496k11.f74490c0) == null || (customTextView = abstractC22413fc.f74056Y) == null) {
                    return;
                }
                customTextView.setText(reason != null ? reason.getText() : null);
                return;
            }
            return;
        }
        ViewPager2 viewPager3 = search2ResultsPagerFragment.f50287g0;
        if (viewPager3 != null) {
            viewPager3.setVisibility(0);
        }
        C14698a c14698a = search2ResultsPagerFragment.f50295o0;
        if (c14698a != null) {
            c14698a.mo8627d();
        }
        Objects.toString(c14698a);
        ViewPager2 viewPager4 = search2ResultsPagerFragment.f50287g0;
        if ((viewPager4 != null ? viewPager4.getAdapter() : null) != null) {
            return;
        }
        C14698a c14698a2 = search2ResultsPagerFragment.new C14698a(search2ResultsPagerFragment, search2ResultsPagerFragment.f50293m0, search2ResultsPagerFragment.f50291k0 == 1, search2ResultsPagerFragment.numOfFragmentsToPop);
        search2ResultsPagerFragment.f50295o0 = c14698a2;
        ViewPager2 viewPager5 = search2ResultsPagerFragment.f50287g0;
        if (viewPager5 != null) {
            viewPager5.setAdapter(c14698a2);
        }
        AbstractC22496k5 abstractC22496k12 = search2ResultsPagerFragment.f50286f0;
        TabLayout tabLayout2 = (abstractC22496k12 == null || (abstractC21906C2 = abstractC22496k12.f74488a0) == null) ? null : abstractC21906C2.f71405Z;
        if (tabLayout2 != null && (viewPager2 = search2ResultsPagerFragment.f50287g0) != null) {
            C17681c c17681c = new C17681c(tabLayout2, viewPager2, true, new C0480f(search2ResultsPagerFragment));
            search2ResultsPagerFragment.f50296p0 = c17681c;
            c17681c.m22534a();
        }
        ViewPager2 viewPager6 = search2ResultsPagerFragment.f50287g0;
        if (viewPager6 != null) {
            viewPager6.m13904b(new C14727j(search2ResultsPagerFragment));
        }
        Search2PageResultsViewModel search2PageResultsViewModelM18905K7 = search2ResultsPagerFragment.m18905K1();
        if ((search2PageResultsViewModelM18905K7 == null || search2PageResultsViewModelM18905K7.getSelectedFilterIndex() != -1) && (search2PageResultsViewModelM18905K1 = search2ResultsPagerFragment.m18905K1()) != null) {
            int selectedFilterIndex = search2PageResultsViewModelM18905K1.getSelectedFilterIndex();
            ViewPager2 viewPager7 = search2ResultsPagerFragment.f50287g0;
            if (viewPager7 != null) {
                viewPager7.m13906d(selectedFilterIndex, false);
            }
        }
    }

    @Override // p076Da.AbstractC0841a
    /* JADX INFO: renamed from: F1 */
    public final void mo1496F1(AbstractC0841a.a searchType) {
        C19981l.m26525g(searchType, "searchType");
        super.mo1496F1(searchType);
        ViewPager2 viewPager2 = this.f50287g0;
        if (viewPager2 != null) {
            viewPager2.setVisibility(8);
        }
    }

    @Override // p076Da.AbstractC0841a
    /* JADX INFO: renamed from: H1 */
    public final void mo1498H1(AbstractC0841a.a aVar) {
        super.mo1498H1(aVar);
        ViewPager2 viewPager2 = this.f50287g0;
        if (viewPager2 != null) {
            viewPager2.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: J1 */
    public final Search2ResultsPageFragment m18904J1() {
        ViewPager2 viewPager2 = this.f50287g0;
        int currentItem = viewPager2 != null ? viewPager2.getCurrentItem() : -1;
        if (currentItem == -1) {
            return null;
        }
        try {
            ComponentCallbacksC9028o componentCallbacksC9028oM12158E = getChildFragmentManager().m12158E("f" + currentItem);
            if (componentCallbacksC9028oM12158E instanceof Search2ResultsPageFragment) {
                return (Search2ResultsPageFragment) componentCallbacksC9028oM12158E;
            }
        } catch (IllegalStateException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: K1 */
    public final Search2PageResultsViewModel m18905K1() {
        return (Search2PageResultsViewModel) this.f50298r0.getValue();
    }

    /* JADX INFO: renamed from: L1 */
    public final void m18906L1() {
        C3931c c3931cM6032e;
        SearchViewModel<Object> searchViewModel = this.f2846c0;
        Objects.toString(searchViewModel != null ? searchViewModel.queryContext : null);
        SearchViewModel<Object> searchViewModel2 = this.f2846c0;
        QueryContext queryContext = searchViewModel2 != null ? searchViewModel2.queryContext : null;
        if (queryContext == null) {
            return;
        }
        Search2ResultsPageFragment search2ResultsPageFragmentM18904J1 = m18904J1();
        C3932d metricImpressionLogger = search2ResultsPageFragmentM18904J1 != null ? search2ResultsPageFragmentM18904J1.getF27290a() : null;
        Objects.toString(metricImpressionLogger);
        if (metricImpressionLogger != null) {
            String answer = queryContext.getAnswer();
            if (answer == null) {
                answer = "SearchQueryContext";
            }
            c3931cM6032e = metricImpressionLogger.m6032e(answer);
        } else {
            c3931cM6032e = null;
        }
        if (c3931cM6032e == null) {
            C3931c.b bVar = new C3931c.b();
            bVar.f13411k = queryContext.getText();
            bVar.f13402b = "SearchQueryContext";
            String answer2 = queryContext.getAnswer();
            if (answer2 == null) {
                answer2 = "SearchQueryContext";
            }
            bVar.f13401a = answer2;
            bVar.f13404d = -1;
            bVar.m6023b(System.currentTimeMillis());
            C3931c c3931cM6022a = bVar.m6022a();
            Search2ResultsPageFragment search2ResultsPageFragmentM18904J2 = m18904J1();
            C3932d metricImpressionLogger2 = search2ResultsPageFragmentM18904J2 != null ? search2ResultsPageFragmentM18904J2.getF27290a() : null;
            if (metricImpressionLogger2 != null) {
                metricImpressionLogger2.m6035h(c3931cM6022a, "0");
            }
        }
        if (metricImpressionLogger != null) {
            String answer3 = queryContext.getAnswer();
            metricImpressionLogger.m6029b(answer3 != null ? answer3 : "SearchQueryContext");
        }
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return "Search_".concat(getMetricPageId());
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        if (this.f50289i0 == -1) {
            return "";
        }
        ViewPager2 viewPager2 = this.f50287g0;
        if ((viewPager2 != null ? viewPager2.getAdapter() : null) == null) {
            return "";
        }
        ViewPager2 viewPager3 = this.f50287g0;
        RecyclerView.AbstractC9405f adapter = viewPager3 != null ? viewPager3.getAdapter() : null;
        C19981l.m26523e(adapter, "null cannot be cast to non-null type com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.ScreenSlidePagerAdapter");
        int i10 = this.f50289i0;
        HashMap<Integer, EnumC25768f> map = ((C14698a) adapter).f50303n;
        EnumC25768f enumC25768f = map != null ? map.get(Integer.valueOf(i10)) : null;
        String strM32191e = enumC25768f != null ? enumC25768f.m32191e() : null;
        return strM32191e == null ? "" : strM32191e;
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

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final boolean onBackPressed() {
        SearchViewModel<Object> searchViewModel = this.f2846c0;
        if (searchViewModel != null) {
            searchViewModel.setShowSearchKeyboardAutomatically(Boolean.FALSE);
        }
        return C0953M.m1666g(this).m6721f();
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f50297q0 = new C12875y(this, 2);
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String newSearchTerm;
        Search2PageResultsViewModel search2PageResultsViewModelM18905K1;
        MutableLiveData<C11590T0<Search2PageResultsViewModel.C14648d>> searchResultsPageLiveData;
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        C12875y c12875y = this.f50297q0;
        if (c12875y != null && (search2PageResultsViewModelM18905K1 = m18905K1()) != null && (searchResultsPageLiveData = search2PageResultsViewModelM18905K1.getSearchResultsPageLiveData()) != null) {
            searchResultsPageLiveData.observe(getViewLifecycleOwner(), c12875y);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f50291k0 = arguments.getInt("source_selected_tab_search");
        }
        Search2PageResultsViewModel search2PageResultsViewModelM18905K2 = m18905K1();
        if (search2PageResultsViewModelM18905K2 != null) {
            search2PageResultsViewModelM18905K2.setAddMusicMode(isAddMusicToPlaylistMode());
        }
        Bundle arguments2 = getArguments();
        this.numOfFragmentsToPop = arguments2 != null ? arguments2.getInt("intent_key_fragments_to_pop", 0) : 0;
        SearchViewModel<Object> searchViewModel = this.f2846c0;
        if (searchViewModel != null && (newSearchTerm = searchViewModel.getNewSearchTerm()) != null) {
            AbstractC0841a.a aVar = this.f50291k0 == 0 ? AbstractC0841a.a.STORE : AbstractC0841a.a.LIBRARY;
            mo1498H1(aVar);
            Objects.toString(aVar);
            Search2PageResultsViewModel search2PageResultsViewModelM18905K3 = m18905K1();
            if (search2PageResultsViewModelM18905K3 != null) {
                search2PageResultsViewModelM18905K3.performSearch(newSearchTerm, aVar);
            }
        }
        AbstractC22496k5 abstractC22496k5 = (AbstractC22496k5) C8878g.m11715d(inflater, R.layout.fragment_search2_view_pager, viewGroup, false, C8878g.f31039b);
        abstractC22496k5.mo11685g0(getViewLifecycleOwner());
        abstractC22496k5.mo28962v0(getMainViewModel().getLiveStatusBarHeight());
        abstractC22496k5.mo28957q0(isAddMusicToPlaylistMode());
        abstractC22496k5.mo28955o0(isTablet() ? C15557f1.m19400d(requireContext()) : 0);
        Bundle arguments3 = getArguments();
        if (arguments3 != null && DialogHostFragmentKt.m15260c(arguments3)) {
            abstractC22496k5.mo28956p0(Float.valueOf(getResources().getDimension(R.dimen.playlist_item_margin_horizontal)));
        }
        this.f50286f0 = abstractC22496k5;
        View view = abstractC22496k5.f31017d;
        if (view != null) {
            C2454F c2454f = new C2454F(this);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.d.m30944m(view, c2454f);
        }
        return view;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        this.f50292l0 = null;
        C17681c c17681c = this.f50296p0;
        if (c17681c != null && c17681c.f56650g) {
            c17681c.m22535b();
            this.f50296p0 = null;
        }
        ViewPager2 viewPager2 = this.f50287g0;
        if (viewPager2 != null) {
            viewPager2.setAdapter(null);
        }
        this.f50287g0 = null;
        this.f50288h0 = null;
        this.f50295o0 = null;
        this.f50293m0 = null;
        this.f50294n0.clear();
        this.f50286f0 = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        if (item.getItemId() != R.id.menu_item_positive_option) {
            return super.onOptionsItemSelected(item);
        }
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
            return false;
        }
        popUntilAddMusicFragment();
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        CustomSearchView customSearchView = this.f50288h0;
        if (customSearchView != null) {
            customSearchView.clearFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x015e  */
    @Override // p076Da.AbstractC0841a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        AbstractC22085Mb abstractC22085Mb;
        ExpandCollapseTextView expandCollapseTextView;
        AbstractC22085Mb abstractC22085Mb2;
        CustomTextView customTextView;
        AbstractC22085Mb abstractC22085Mb3;
        CustomTextView customTextView2;
        AbstractC22085Mb abstractC22085Mb4;
        MaterialCardView materialCardView;
        AbstractC22085Mb abstractC22085Mb5;
        CustomTextView customTextView3;
        AbstractC22085Mb abstractC22085Mb6;
        CustomTextView customTextView4;
        AbstractC22085Mb abstractC22085Mb7;
        ExpandCollapseTextView expandCollapseTextView2;
        AbstractC22085Mb abstractC22085Mb8;
        CustomTextView customTextView5;
        CustomSearchView customSearchView;
        String newSearchTerm;
        Resources resources;
        Resources resources2;
        AbstractC22521lc abstractC22521lc;
        AbstractC22521lc abstractC22521lc2;
        AbstractC22521lc abstractC22521lc3;
        RelativeLayout relativeLayout;
        LinearLayout linearLayout;
        AbstractC22521lc abstractC22521lc4;
        AbstractC22413fc abstractC22413fc;
        AbstractC21906C2 abstractC21906C2;
        int i10 = 1;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        this.f50292l0 = new C1630e(this, false);
        AbstractC22496k5 abstractC22496k5 = this.f50286f0;
        ViewPager2 viewPager2 = (abstractC22496k5 == null || (abstractC21906C2 = abstractC22496k5.f74488a0) == null) ? null : abstractC21906C2.f71404Y;
        this.f50287g0 = viewPager2;
        this.f2843Z = (abstractC22496k5 == null || (abstractC22413fc = abstractC22496k5.f74490c0) == null) ? null : abstractC22413fc.f74055X;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(2);
        }
        ViewPager2 viewPager3 = this.f50287g0;
        if (viewPager3 != null) {
            viewPager3.setUserInputEnabled(false);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        C3931c c3931c = new C3931c();
        new ArrayList();
        c3931c.f13379a = "filters";
        c3931c.f13380b = 0;
        c3931c.f13381c = "shelf";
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
        C3932d c3932d = this.f2848e0;
        if (c3932d != null) {
            c3932d.m6035h(c3931c, "-1");
        }
        AbstractC22496k5 abstractC22496k6 = this.f50286f0;
        ImageButton imageButton = (abstractC22496k6 == null || (abstractC22521lc4 = abstractC22496k6.f74489b0) == null) ? null : abstractC22521lc4.f74614X;
        if (imageButton != null) {
            imageButton.setVisibility(0);
        }
        if (imageButton != null) {
            imageButton.setOnClickListener(new ViewOnClickListenerC0825b(this, 5));
        }
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.m15260c(arguments)) {
            AbstractC22496k5 abstractC22496k7 = this.f50286f0;
            if (abstractC22496k7 != null && (linearLayout = abstractC22496k7.f74485X) != null) {
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                linearLayout.setLayoutParams(marginLayoutParams);
            }
            AbstractC22496k5 abstractC22496k8 = this.f50286f0;
            if (abstractC22496k8 != null && (abstractC22521lc3 = abstractC22496k8.f74489b0) != null && (relativeLayout = abstractC22521lc3.f74617a0) != null) {
                relativeLayout.setPadding(relativeLayout.getPaddingLeft(), 0, relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
            }
            if (imageButton != null) {
                imageButton.setVisibility(8);
            }
            AbstractC22496k5 abstractC22496k9 = this.f50286f0;
            ImageButton imageButton2 = (abstractC22496k9 == null || (abstractC22521lc2 = abstractC22496k9.f74489b0) == null) ? null : abstractC22521lc2.f74615Y;
            if (imageButton2 != null) {
                imageButton2.setVisibility(8);
            }
            if (imageButton2 != null) {
                imageButton2.setOnClickListener(new ViewOnClickListenerC13192m(this, i10));
            }
        }
        AbstractC22496k5 abstractC22496k10 = this.f50286f0;
        CustomSearchView customSearchView2 = (abstractC22496k10 == null || (abstractC22521lc = abstractC22496k10.f74489b0) == null) ? null : abstractC22521lc.f74619c0;
        this.f50288h0 = customSearchView2;
        if (customSearchView2 != null) {
            customSearchView2.setIconifiedByDefault(false);
        }
        SearchViewModel<Object> searchViewModel = this.f2846c0;
        if (searchViewModel == null || (newSearchTerm = searchViewModel.getNewSearchTerm()) == null) {
            string = null;
        } else if (this.f50291k0 == 0) {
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
        if (string != null && (customSearchView = this.f50288h0) != null) {
            C15564i c15564i = C15564i.f52666a;
            customSearchView.m11309s(Html.fromHtml(string, 0), false);
        }
        CustomSearchView customSearchView3 = this.f50288h0;
        if (customSearchView3 != null) {
            customSearchView3.clearFocus();
        }
        BagConfig bagConfigM3016b = C1787a.m3016b();
        CustomSearchView customSearchView4 = this.f50288h0;
        if (customSearchView4 != null) {
            customSearchView4.setQueryHint(getString((bagConfigM3016b == null || !bagConfigM3016b.getIsSearchLyricsEnabled()) ? R.string.search_apple_music : R.string.search_hint_complete));
        }
        CustomSearchView customSearchView5 = this.f50288h0;
        if (customSearchView5 != null) {
            customSearchView5.setOnQueryTextFocusChangeListener(new ViewOnFocusChangeListenerC12104U(this, i10));
        }
        CustomSearchView customSearchView6 = this.f50288h0;
        EditText editText = customSearchView6 != null ? (EditText) customSearchView6.findViewById(R.id.search_src_text) : null;
        if (editText != null) {
            editText.setTextDirection(2);
            editText.setTextAlignment(2);
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.c.m30931b(view);
        AbstractC22496k5 abstractC22496k11 = this.f50286f0;
        if (abstractC22496k11 != null && (abstractC22085Mb8 = abstractC22496k11.f74487Z) != null && (customTextView5 = abstractC22085Mb8.f72277b0) != null) {
            customTextView5.setLineHeight(customTextView5.getLineHeight() + 2);
        }
        AbstractC22496k5 abstractC22496k12 = this.f50286f0;
        if (abstractC22496k12 != null && (abstractC22085Mb7 = abstractC22496k12.f74487Z) != null && (expandCollapseTextView2 = abstractC22085Mb7.f72276a0) != null) {
            expandCollapseTextView2.setLineHeight(expandCollapseTextView2.getLineHeight() + 2);
            expandCollapseTextView2.setActionContext("searchQueryContext");
        }
        AbstractC22496k5 abstractC22496k13 = this.f50286f0;
        if (abstractC22496k13 != null && (abstractC22085Mb6 = abstractC22496k13.f74487Z) != null && (customTextView4 = abstractC22085Mb6.f72275Z) != null) {
            customTextView4.setLineHeight(customTextView4.getLineHeight() + 2);
        }
        AbstractC22496k5 abstractC22496k14 = this.f50286f0;
        if (abstractC22496k14 != null && (abstractC22085Mb5 = abstractC22496k14.f74487Z) != null && (customTextView3 = abstractC22085Mb5.f72274Y) != null) {
            customTextView3.setOnClickListener(new ViewOnClickListenerC1685m(this, 3));
        }
        AbstractC22496k5 abstractC22496k15 = this.f50286f0;
        ViewOnLongClickListenerC14725h viewOnLongClickListenerC14725h = this.f50300t0;
        if (abstractC22496k15 != null && (abstractC22085Mb4 = abstractC22496k15.f74487Z) != null && (materialCardView = abstractC22085Mb4.f72273X) != null) {
            materialCardView.setOnLongClickListener(viewOnLongClickListenerC14725h);
        }
        AbstractC22496k5 abstractC22496k16 = this.f50286f0;
        if (abstractC22496k16 != null && (abstractC22085Mb3 = abstractC22496k16.f74487Z) != null && (customTextView2 = abstractC22085Mb3.f72277b0) != null) {
            customTextView2.setOnLongClickListener(viewOnLongClickListenerC14725h);
        }
        AbstractC22496k5 abstractC22496k17 = this.f50286f0;
        if (abstractC22496k17 != null && (abstractC22085Mb2 = abstractC22496k17.f74487Z) != null && (customTextView = abstractC22085Mb2.f72274Y) != null) {
            customTextView.setOnLongClickListener(viewOnLongClickListenerC14725h);
        }
        AbstractC22496k5 abstractC22496k18 = this.f50286f0;
        if (abstractC22496k18 == null || (abstractC22085Mb = abstractC22496k18.f74487Z) == null || (expandCollapseTextView = abstractC22085Mb.f72276a0) == null) {
            return;
        }
        expandCollapseTextView.setOnLongClickListener(viewOnLongClickListenerC14725h);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        Search2PageResultsViewModel search2PageResultsViewModelM18905K1 = m18905K1();
        if (search2PageResultsViewModelM18905K1 != null) {
            search2PageResultsViewModelM18905K1.refreshSearchResultsData();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void showResponseErrorPage(boolean z10) {
        super.showResponseErrorPage(z10);
        ViewPager2 viewPager2 = this.f50287g0;
        if (viewPager2 != null) {
            viewPager2.setVisibility(8);
        }
    }
}
