package com.apple.android.music.widget.charts;

import Ei.k0;
import Gj.A;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.S;
import Nj.Y;
import Xj.b;
import android.app.Application;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.c0;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.TopChartsEntity;
import com.apple.android.music.mediaapi.models.internals.TopChartsResult;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.x;
import p042bi.y;
import p308oi.p;
import p455w9.Q;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 L2\u00020\u0001:\u0002MNB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bH\u0094@¢\u0006\u0004\b\u0011\u0010\nJ\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001a\u0010\nR/\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u0017R+\u0010%\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010\u0017R7\u0010,\u001a\b\u0012\u0004\u0012\u00020&0\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020&0\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R/\u00103\u001a\u0004\u0018\u00010-2\b\u0010\u001b\u001a\u0004\u0018\u00010-8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u00100\"\u0004\b1\u00102R7\u00107\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\u001d\u001a\u0004\b5\u0010)\"\u0004\b6\u0010+R+\u0010;\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010\u001d\u001a\u0004\b9\u0010\u001f\"\u0004\b:\u0010\u0017R/\u0010B\u001a\u0004\u0018\u00010<2\b\u0010\u001b\u001a\u0004\u0018\u00010<8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010\u001d\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0013\u0010K\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\bJ\u0010\u001f¨\u0006O"}, d2 = {"Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadSelectedPlaylist", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "keyword", "", "Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;", "queryChartSections", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadPreview", "loadChartSections", "()V", "resetSearch", "query", "onSearchQueryChange", "(Ljava/lang/String;)V", "playlistId", "selectDataSource", "saveSelections", "<set-?>", "dataSourcePlaylistId$delegate", "Lz0/t0;", "getDataSourcePlaylistId", "()Ljava/lang/String;", "setDataSourcePlaylistId", "dataSourcePlaylistId", "previewTitle$delegate", "getPreviewTitle", "setPreviewTitle", "previewTitle", "Lsc/k;", "previewItems$delegate", "getPreviewItems", "()Ljava/util/List;", "setPreviewItems", "(Ljava/util/List;)V", "previewItems", "", "previewErrorReason$delegate", "getPreviewErrorReason", "()Ljava/lang/Integer;", "setPreviewErrorReason", "(Ljava/lang/Integer;)V", "previewErrorReason", "chartSections$delegate", "getChartSections", "setChartSections", "chartSections", "searchQuery$delegate", "getSearchQuery", "setSearchQuery", "searchQuery", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "dataSourcePlaylist$delegate", "getDataSourcePlaylist", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setDataSourcePlaylist", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "dataSourcePlaylist", "LNj/r0;", "loadJob", "LNj/r0;", "searchJob", "LNj/D;", "searchErrorHandler", "LNj/D;", "getDataSourceTitle", "dataSourceTitle", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChartsWidgetConfigViewModel extends WidgetConfigViewModel {
    public static final int $stable = 8;
    private static final String COUNTRY_CHART_KEY = "daily-global-top";
    private static final String PLAYLISTS_TYPE = "playlists";
    private static final int PREVIEW_ITEM_COUNT = 5;
    private static final long SEARCH_DEBOUNCE_MS = 250;
    private static final String TAG = "ChartsWidgetConfigViewModel";

    /* JADX INFO: renamed from: chartSections$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 chartSections;

    /* JADX INFO: renamed from: dataSourcePlaylist$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 dataSourcePlaylist;

    /* JADX INFO: renamed from: dataSourcePlaylistId$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 dataSourcePlaylistId;
    private InterfaceC1721r0 loadJob;

    /* JADX INFO: renamed from: previewErrorReason$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewErrorReason;

    /* JADX INFO: renamed from: previewItems$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewItems;

    /* JADX INFO: renamed from: previewTitle$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewTitle;
    private final D searchErrorHandler;
    private InterfaceC1721r0 searchJob;

    /* JADX INFO: renamed from: searchQuery$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 searchQuery;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f51589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Integer f51590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f51591c;

        public a(String str, Integer num, ArrayList arrayList) {
            this.f51589a = str;
            this.f51590b = num;
            this.f51591c = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f51589a, aVar.f51589a) && kotlin.jvm.internal.l.c(this.f51590b, aVar.f51590b) && this.f51591c.equals(aVar.f51591c);
        }

        public final int hashCode() {
            String str = this.f51589a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.f51590b;
            return this.f51591c.hashCode() + ((iHashCode + (num != null ? num.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "ChartSection(title=" + this.f51589a + ", titleRes=" + this.f51590b + ", items=" + this.f51591c + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$loadChartSections$1", f = "ChartsWidgetConfigViewModel.kt", l = {98}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ChartsWidgetConfigViewModel f51592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f51593b;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChartsWidgetConfigViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ChartsWidgetConfigViewModel chartsWidgetConfigViewModel;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51593b;
            if (i10 == 0) {
                r.b(obj);
                ChartsWidgetConfigViewModel chartsWidgetConfigViewModel2 = ChartsWidgetConfigViewModel.this;
                this.f51592a = chartsWidgetConfigViewModel2;
                this.f51593b = 1;
                Object objQueryChartSections = chartsWidgetConfigViewModel2.queryChartSections(null, this);
                if (objQueryChartSections == aVar) {
                    return aVar;
                }
                obj = objQueryChartSections;
                chartsWidgetConfigViewModel = chartsWidgetConfigViewModel2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                chartsWidgetConfigViewModel = this.f51592a;
                r.b(obj);
            }
            chartsWidgetConfigViewModel.setChartSections((List) obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel", f = "ChartsWidgetConfigViewModel.kt", l = {65, 66, 79, 90}, m = "loadPreview")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ChartsWidgetConfigViewModel f51595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ChartsWidgetConfigViewModel f51596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f51597c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51599e;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f51597c = obj;
            this.f51599e |= Integer.MIN_VALUE;
            return ChartsWidgetConfigViewModel.this.loadPreview(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel", f = "ChartsWidgetConfigViewModel.kt", l = {BR.height}, m = "loadSelectedPlaylist")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ChartsWidgetConfigViewModel f51600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f51601b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f51603d;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f51601b = obj;
            this.f51603d |= Integer.MIN_VALUE;
            return ChartsWidgetConfigViewModel.this.loadSelectedPlaylist(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$loadSelectedPlaylist$playlist$1", f = "ChartsWidgetConfigViewModel.kt", l = {BR.heroArtwork}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<G, Continuation<? super MediaEntity>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f51605b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f51605b = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f51605b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super MediaEntity> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51604a;
            if (i10 == 0) {
                r.b(obj);
                Q q2 = new Q(false);
                List listL = Bd.c.l(this.f51605b);
                this.f51604a = 1;
                obj = q2.H("playlists", listL, y.f36259a, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
                return null;
            }
            return (MediaEntity) p042bi.n.W(0, data);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$onSearchQueryChange$1", f = "ChartsWidgetConfigViewModel.kt", l = {120, 121}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ChartsWidgetConfigViewModel f51606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f51607b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f51609d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f51609d = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChartsWidgetConfigViewModel.this.new g(this.f51609d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ChartsWidgetConfigViewModel chartsWidgetConfigViewModel;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51607b;
            if (i10 == 0) {
                r.b(obj);
                this.f51607b = 1;
                if (S.b(ChartsWidgetConfigViewModel.SEARCH_DEBOUNCE_MS, this) != aVar) {
                }
                return aVar;
            }
            if (i10 == 1) {
                r.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                chartsWidgetConfigViewModel = this.f51606a;
                r.b(obj);
            }
            chartsWidgetConfigViewModel.setChartSections((List) obj);
            return Unit.f62964a;
            String string = A.k0(this.f51609d).toString();
            if (string.length() == 0) {
                string = null;
            }
            ChartsWidgetConfigViewModel chartsWidgetConfigViewModel2 = ChartsWidgetConfigViewModel.this;
            this.f51606a = chartsWidgetConfigViewModel2;
            this.f51607b = 2;
            obj = chartsWidgetConfigViewModel2.queryChartSections(string, this);
            if (obj != aVar) {
                chartsWidgetConfigViewModel = chartsWidgetConfigViewModel2;
                chartsWidgetConfigViewModel.setChartSections((List) obj);
                return Unit.f62964a;
            }
            return aVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel", f = "ChartsWidgetConfigViewModel.kt", l = {BR.imageUrl}, m = "queryChartSections")
    public static final class h extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f51610a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f51612c;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f51610a = obj;
            this.f51612c |= Integer.MIN_VALUE;
            return ChartsWidgetConfigViewModel.this.queryChartSections(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$resetSearch$1", f = "ChartsWidgetConfigViewModel.kt", l = {107}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ChartsWidgetConfigViewModel f51613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f51614b;

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChartsWidgetConfigViewModel.this.new i(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ChartsWidgetConfigViewModel chartsWidgetConfigViewModel;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51614b;
            if (i10 == 0) {
                r.b(obj);
                ChartsWidgetConfigViewModel chartsWidgetConfigViewModel2 = ChartsWidgetConfigViewModel.this;
                this.f51613a = chartsWidgetConfigViewModel2;
                this.f51614b = 1;
                Object objQueryChartSections = chartsWidgetConfigViewModel2.queryChartSections(null, this);
                if (objQueryChartSections == aVar) {
                    return aVar;
                }
                obj = objQueryChartSections;
                chartsWidgetConfigViewModel = chartsWidgetConfigViewModel2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                chartsWidgetConfigViewModel = this.f51613a;
                r.b(obj);
            }
            chartsWidgetConfigViewModel.setChartSections((List) obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel", f = "ChartsWidgetConfigViewModel.kt", l = {BR.footnote, BR.friendsSetting, BR.hasCollab}, m = "saveSelections")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ChartsWidgetConfigViewModel f51616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f51617b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f51619d;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f51617b = obj;
            this.f51619d |= Integer.MIN_VALUE;
            return ChartsWidgetConfigViewModel.this.saveSelections(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$saveSelections$entity$1$1", f = "ChartsWidgetConfigViewModel.kt", l = {BR.fullName}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p<G, Continuation<? super MediaEntity>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f51621b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f51621b = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f51621b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super MediaEntity> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51620a;
            if (i10 == 0) {
                r.b(obj);
                Q q2 = new Q(false);
                List listL = Bd.c.l(this.f51621b);
                this.f51620a = 1;
                obj = q2.H("playlists", listL, y.f36259a, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
                return null;
            }
            return (MediaEntity) p042bi.n.W(0, data);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ChartsWidgetConfigViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$selectDataSource$2", f = "ChartsWidgetConfigViewModel.kt", l = {141}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51622a;

        public m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChartsWidgetConfigViewModel.this.new m(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51622a;
            if (i10 == 0) {
                r.b(obj);
                this.f51622a = 1;
                if (ChartsWidgetConfigViewModel.this.loadSelectedPlaylist(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ChartsWidgetConfigViewModel.TAG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartsWidgetConfigViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        kotlin.jvm.internal.l.g(application, "application");
        kotlin.jvm.internal.l.g(savedStateHandle, "savedStateHandle");
        this.dataSourcePlaylistId = C4.f.h(null);
        this.previewTitle = C4.f.h("");
        x xVar = x.f36258a;
        this.previewItems = C4.f.h(xVar);
        this.previewErrorReason = C4.f.h(null);
        this.chartSections = C4.f.h(xVar);
        this.searchQuery = C4.f.h("");
        this.dataSourcePlaylist = C4.f.h(null);
        this.searchErrorHandler = new n(D.a.f13561a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MediaEntity getDataSourcePlaylist() {
        return (MediaEntity) this.dataSourcePlaylist.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadSelectedPlaylist(Continuation<? super Unit> continuation) throws Throwable {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f51603d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f51603d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objF = eVar.f51601b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f51603d;
        if (i11 == 0) {
            r.b(objF);
            String dataSourcePlaylistId = getDataSourcePlaylistId();
            if (dataSourcePlaylistId == null) {
                return Unit.f62964a;
            }
            Xj.c cVar = Y.f13596a;
            b bVar = b.f26480b;
            f fVar = new f(dataSourcePlaylistId, null);
            eVar.f51600a = this;
            eVar.f51603d = 1;
            objF = C1699g.f(bVar, fVar, eVar);
            if (objF == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = eVar.f51600a;
            r.b(objF);
        }
        MediaEntity mediaEntity = (MediaEntity) objF;
        if (mediaEntity == null) {
            p144gc.d dVarD = p144gc.d.d();
            Application application = this.getApplication();
            dVarD.getClass();
            this.setPreviewErrorReason(p144gc.d.f(application) ? null : new Integer(R.string.appwidget_state_offline));
            this.setPreviewTitleRes(new Integer(R.string.appwidget_name_charts));
            return Unit.f62964a;
        }
        this.setPreviewErrorReason(null);
        this.setDataSourcePlaylist(mediaEntity);
        String title = mediaEntity.getTitle();
        if (title == null) {
            title = "";
        }
        this.setPreviewTitle(title);
        p281nc.m.f65847c.getClass();
        ArrayList arrayListL = p281nc.m.l(mediaEntity);
        List<p383sc.k> listK = arrayListL != null ? k0.k(5, arrayListL) : null;
        if (listK == null) {
            listK = x.f36258a;
        }
        this.setPreviewItems(listK);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    public final Object queryChartSections(String str, Continuation<? super List<a>> continuation) {
        h hVar;
        boolean zC;
        ?? arrayList;
        Sa.Q q2;
        String name;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f51612c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f51612c = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objK = hVar.f51610a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar.f51612c;
        if (i11 == 0) {
            r.b(objK);
            p281nc.m mVar = p281nc.m.f65847c;
            hVar.f51612c = 1;
            objK = mVar.k(str, hVar);
            if (objK == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objK);
        }
        TopChartsResult topChartsResult = (TopChartsResult) objK;
        x xVar = x.f36258a;
        if (topChartsResult == null) {
            return xVar;
        }
        List listP = p042bi.n.P(new TopChartsEntity[][]{topChartsResult.getCityCharts(), topChartsResult.getDailyGlobalTopCharts()});
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listP.iterator();
        while (it.hasNext()) {
            TopChartsEntity topChartsEntity = (TopChartsEntity) p042bi.n.S((TopChartsEntity[]) it.next());
            a aVar2 = null;
            aVar2 = null;
            aVar2 = null;
            aVar2 = null;
            if (topChartsEntity != null && ((zC = kotlin.jvm.internal.l.c(topChartsEntity.getChart(), COUNTRY_CHART_KEY)) || ((name = topChartsEntity.getName()) != null && !A.Q(name)))) {
                MediaEntity[] data = topChartsEntity.getData();
                if (data != null) {
                    arrayList = new ArrayList();
                    for (MediaEntity mediaEntity : data) {
                        String id2 = mediaEntity.getId();
                        if (id2 == null) {
                            q2 = null;
                        } else {
                            String title = mediaEntity.getTitle();
                            if (title == null) {
                                title = id2;
                            }
                            q2 = new Sa.Q(id2, title, null);
                        }
                        if (q2 != null) {
                            arrayList.add(q2);
                        }
                    }
                } else {
                    arrayList = 0;
                }
                if (arrayList == 0) {
                    arrayList = xVar;
                }
                if (!arrayList.isEmpty()) {
                    String name2 = !zC ? topChartsEntity.getName() : null;
                    Integer num = zC ? new Integer(R.string.appwidget_config_list_header_countries) : null;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : (Iterable) arrayList) {
                        if (hashSet.add(((Sa.Q) obj).f19232a)) {
                            arrayList3.add(obj);
                        }
                    }
                    aVar2 = new a(name2, num, arrayList3);
                }
            }
            if (aVar2 != null) {
                arrayList2.add(aVar2);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setChartSections(List<a> list) {
        this.chartSections.setValue(list);
    }

    private final void setDataSourcePlaylist(MediaEntity mediaEntity) {
        this.dataSourcePlaylist.setValue(mediaEntity);
    }

    private final void setDataSourcePlaylistId(String str) {
        this.dataSourcePlaylistId.setValue(str);
    }

    private final void setPreviewErrorReason(Integer num) {
        this.previewErrorReason.setValue(num);
    }

    private final void setPreviewItems(List<p383sc.k> list) {
        this.previewItems.setValue(list);
    }

    private final void setPreviewTitle(String str) {
        this.previewTitle.setValue(str);
    }

    private final void setSearchQuery(String str) {
        this.searchQuery.setValue(str);
    }

    public final List<a> getChartSections() {
        return (List) this.chartSections.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getDataSourcePlaylistId() {
        return (String) this.dataSourcePlaylistId.getValue();
    }

    public final String getDataSourceTitle() {
        MediaEntity dataSourcePlaylist = getDataSourcePlaylist();
        if (dataSourcePlaylist != null) {
            return dataSourcePlaylist.getTitle();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer getPreviewErrorReason() {
        return (Integer) this.previewErrorReason.getValue();
    }

    public final List<p383sc.k> getPreviewItems() {
        return (List) this.previewItems.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPreviewTitle() {
        return (String) this.previewTitle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getSearchQuery() {
        return (String) this.searchQuery.getValue();
    }

    public final void loadChartSections() {
        if (getChartSections().isEmpty()) {
            InterfaceC1721r0 interfaceC1721r0 = this.searchJob;
            if (interfaceC1721r0 != null) {
                interfaceC1721r0.a(null);
            }
            this.searchJob = C1699g.c(c0.a(this), this.searchErrorHandler, null, new c(null), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00de  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1 A[PHI: r8 r9
      0x00f1: PHI (r8v7 'this' com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel) = 
      (r8v2 'this' com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel)
      (r8v13 'this' com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel)
     binds: [B:52:0x00ee, B:17:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x00f1: PHI (r9v27 java.lang.Object) = (r9v11 java.lang.Object), (r9v1 java.lang.Object) binds: [B:52:0x00ee, B:17:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        if (r9 == r1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0133, code lost:
    
        if (r8.loadSelectedPlaylist(r0) == r1) goto L70;
     */
    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadPreview(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.loadPreview(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onSearchQueryChange(String query) {
        kotlin.jvm.internal.l.g(query, "query");
        setSearchQuery(query);
        InterfaceC1721r0 interfaceC1721r0 = this.searchJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.searchJob = C1699g.c(c0.a(this), this.searchErrorHandler, null, new g(query, null), 2);
    }

    public final void resetSearch() {
        setSearchQuery("");
        InterfaceC1721r0 interfaceC1721r0 = this.searchJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.searchJob = C1699g.c(c0.a(this), this.searchErrorHandler, null, new i(null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (r8 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
    
        if (r2.i(r4, r7, r8, r0) == r1) goto L32;
     */
    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveSelections(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.j
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$j r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.j) r0
            int r1 = r0.f51619d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51619d = r1
            goto L18
        L13:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$j r0 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$j
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f51617b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51619d
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L42
            if (r2 == r5) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            p020ai.r.b(r8)
            goto L89
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r7 = r0.f51616a
            p020ai.r.b(r8)
            goto L70
        L3c:
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r7 = r0.f51616a
            p020ai.r.b(r8)
            goto L50
        L42:
            p020ai.r.b(r8)
            r0.f51616a = r7
            r0.f51619d = r5
            java.lang.Object r8 = super.saveSelections(r0)
            if (r8 != r1) goto L50
            goto L88
        L50:
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r7.getDataSourcePlaylist()
            if (r8 != 0) goto L74
            java.lang.String r8 = r7.getDataSourcePlaylistId()
            if (r8 == 0) goto L73
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$k r5 = new com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$k
            r5.<init>(r8, r6)
            r0.f51616a = r7
            r0.f51619d = r4
            java.lang.Object r8 = Nj.C1699g.f(r2, r5, r0)
            if (r8 != r1) goto L70
            goto L88
        L70:
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            goto L74
        L73:
            r8 = r6
        L74:
            nc.m r2 = p281nc.m.f65847c
            int r4 = r7.getAppWidgetId()
            java.lang.String r7 = r7.getDataSourcePlaylistId()
            r0.f51616a = r6
            r0.f51619d = r3
            java.lang.Object r7 = r2.i(r4, r7, r8, r0)
            if (r7 != r1) goto L89
        L88:
            return r1
        L89:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.saveSelections(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void selectDataSource(String playlistId) {
        kotlin.jvm.internal.l.g(playlistId, "playlistId");
        if (playlistId.equals(getDataSourcePlaylistId())) {
            return;
        }
        setDataSourcePlaylistId(playlistId);
        InterfaceC1721r0 interfaceC1721r0 = this.loadJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.loadJob = C1699g.c(c0.a(this), new l(D.a.f13561a), null, new m(null), 2);
    }
}
