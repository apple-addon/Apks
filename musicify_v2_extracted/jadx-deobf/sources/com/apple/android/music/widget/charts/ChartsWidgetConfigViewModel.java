package com.apple.android.music.widget.charts;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.SavedStateHandle;
import bi.C10075n;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.TopChartsEntity;
import com.apple.android.music.mediaapi.models.internals.TopChartsResult;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import nc.C20794m;
import p035Bd.C0354c;
import p048C4.C0558f;
import p106Ei.C1151k0;
import p149Gj.C1708A;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p388Sa.C5780Q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p658gc.C18715d;
import p803oi.InterfaceC21237p;
import p929w9.C24445Q;
import p984z0.InterfaceC25623t0;
import sc.C23170k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 L2\u00020\u0001:\u0002MNB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bH\u0094@¢\u0006\u0004\b\u0011\u0010\nJ\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001a\u0010\nR/\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u0017R+\u0010%\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010\u0017R7\u0010,\u001a\b\u0012\u0004\u0012\u00020&0\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020&0\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R/\u00103\u001a\u0004\u0018\u00010-2\b\u0010\u001b\u001a\u0004\u0018\u00010-8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u00100\"\u0004\b1\u00102R7\u00107\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\u001d\u001a\u0004\b5\u0010)\"\u0004\b6\u0010+R+\u0010;\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010\u001d\u001a\u0004\b9\u0010\u001f\"\u0004\b:\u0010\u0017R/\u0010B\u001a\u0004\u0018\u00010<2\b\u0010\u001b\u001a\u0004\u0018\u00010<8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010\u001d\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0013\u0010K\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\bJ\u0010\u001f¨\u0006O"}, m26487d2 = {"Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadSelectedPlaylist", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "keyword", "", "Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;", "queryChartSections", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadPreview", "loadChartSections", "()V", "resetSearch", "query", "onSearchQueryChange", "(Ljava/lang/String;)V", "playlistId", "selectDataSource", "saveSelections", "<set-?>", "dataSourcePlaylistId$delegate", "Lz0/t0;", "getDataSourcePlaylistId", "()Ljava/lang/String;", "setDataSourcePlaylistId", "dataSourcePlaylistId", "previewTitle$delegate", "getPreviewTitle", "setPreviewTitle", "previewTitle", "Lsc/k;", "previewItems$delegate", "getPreviewItems", "()Ljava/util/List;", "setPreviewItems", "(Ljava/util/List;)V", "previewItems", "", "previewErrorReason$delegate", "getPreviewErrorReason", "()Ljava/lang/Integer;", "setPreviewErrorReason", "(Ljava/lang/Integer;)V", "previewErrorReason", "chartSections$delegate", "getChartSections", "setChartSections", "chartSections", "searchQuery$delegate", "getSearchQuery", "setSearchQuery", "searchQuery", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "dataSourcePlaylist$delegate", "getDataSourcePlaylist", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setDataSourcePlaylist", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "dataSourcePlaylist", "LNj/r0;", "loadJob", "LNj/r0;", "searchJob", "LNj/D;", "searchErrorHandler", "LNj/D;", "getDataSourceTitle", "dataSourceTitle", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChartsWidgetConfigViewModel extends WidgetConfigViewModel {
    public static final int $stable = 8;
    private static final String COUNTRY_CHART_KEY = "daily-global-top";
    private static final String PLAYLISTS_TYPE = "playlists";
    private static final int PREVIEW_ITEM_COUNT = 5;
    private static final long SEARCH_DEBOUNCE_MS = 250;
    private static final String TAG = "ChartsWidgetConfigViewModel";

    /* JADX INFO: renamed from: chartSections$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 chartSections;

    /* JADX INFO: renamed from: dataSourcePlaylist$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 dataSourcePlaylist;

    /* JADX INFO: renamed from: dataSourcePlaylistId$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 dataSourcePlaylistId;
    private InterfaceC4124r0 loadJob;

    /* JADX INFO: renamed from: previewErrorReason$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewErrorReason;

    /* JADX INFO: renamed from: previewItems$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewItems;

    /* JADX INFO: renamed from: previewTitle$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewTitle;
    private final InterfaceC4046D searchErrorHandler;
    private InterfaceC4124r0 searchJob;

    /* JADX INFO: renamed from: searchQuery$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 searchQuery;

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15629a {

        /* JADX INFO: renamed from: a */
        public final String f52977a;

        /* JADX INFO: renamed from: b */
        public final Integer f52978b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f52979c;

        public C15629a(String str, Integer num, ArrayList arrayList) {
            this.f52977a = str;
            this.f52978b = num;
            this.f52979c = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15629a)) {
                return false;
            }
            C15629a c15629a = (C15629a) obj;
            return C19981l.m26521c(this.f52977a, c15629a.f52977a) && C19981l.m26521c(this.f52978b, c15629a.f52978b) && this.f52979c.equals(c15629a.f52979c);
        }

        public final int hashCode() {
            String str = this.f52977a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.f52978b;
            return this.f52979c.hashCode() + ((iHashCode + (num != null ? num.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "ChartSection(title=" + this.f52977a + ", titleRes=" + this.f52978b + ", items=" + this.f52979c + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$loadChartSections$1", m24904f = "ChartsWidgetConfigViewModel.kt", m24905l = {98}, m24906m = "invokeSuspend")
    public static final class C15631c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public ChartsWidgetConfigViewModel f52980a;

        /* JADX INFO: renamed from: b */
        public int f52981b;

        public C15631c(Continuation<? super C15631c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChartsWidgetConfigViewModel.this.new C15631c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15631c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ChartsWidgetConfigViewModel chartsWidgetConfigViewModel;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52981b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ChartsWidgetConfigViewModel chartsWidgetConfigViewModel2 = ChartsWidgetConfigViewModel.this;
                this.f52980a = chartsWidgetConfigViewModel2;
                this.f52981b = 1;
                Object objQueryChartSections = chartsWidgetConfigViewModel2.queryChartSections(null, this);
                if (objQueryChartSections == enumC18475a) {
                    return enumC18475a;
                }
                obj = objQueryChartSections;
                chartsWidgetConfigViewModel = chartsWidgetConfigViewModel2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                chartsWidgetConfigViewModel = this.f52980a;
                C8541r.m11034b(obj);
            }
            chartsWidgetConfigViewModel.setChartSections((List) obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel", m24904f = "ChartsWidgetConfigViewModel.kt", m24905l = {65, 66, 79, 90}, m24906m = "loadPreview")
    public static final class C15632d extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public ChartsWidgetConfigViewModel f52983a;

        /* JADX INFO: renamed from: b */
        public ChartsWidgetConfigViewModel f52984b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f52985c;

        /* JADX INFO: renamed from: e */
        public int f52987e;

        public C15632d(Continuation<? super C15632d> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f52985c = obj;
            this.f52987e |= Integer.MIN_VALUE;
            return ChartsWidgetConfigViewModel.this.loadPreview(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel", m24904f = "ChartsWidgetConfigViewModel.kt", m24905l = {C13449BR.height}, m24906m = "loadSelectedPlaylist")
    public static final class C15633e extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public ChartsWidgetConfigViewModel f52988a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f52989b;

        /* JADX INFO: renamed from: d */
        public int f52991d;

        public C15633e(Continuation<? super C15633e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f52989b = obj;
            this.f52991d |= Integer.MIN_VALUE;
            return ChartsWidgetConfigViewModel.this.loadSelectedPlaylist(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$loadSelectedPlaylist$playlist$1", m24904f = "ChartsWidgetConfigViewModel.kt", m24905l = {C13449BR.heroArtwork}, m24906m = "invokeSuspend")
    public static final class C15634f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaEntity>, Object> {

        /* JADX INFO: renamed from: a */
        public int f52992a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f52993b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15634f(String str, Continuation<? super C15634f> continuation) {
            super(2, continuation);
            this.f52993b = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15634f(this.f52993b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaEntity> continuation) {
            return ((C15634f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52992a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C24445Q c24445q = new C24445Q(false);
                List listM568l = C0354c.m568l(this.f52993b);
                this.f52992a = 1;
                obj = c24445q.mo30573H("playlists", listM568l, C10086y.f36820a, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
                return null;
            }
            return (MediaEntity) C10075n.m14363W(0, data);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$onSearchQueryChange$1", m24904f = "ChartsWidgetConfigViewModel.kt", m24905l = {120, 121}, m24906m = "invokeSuspend")
    public static final class C15635g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public ChartsWidgetConfigViewModel f52994a;

        /* JADX INFO: renamed from: b */
        public int f52995b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f52997d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15635g(String str, Continuation<? super C15635g> continuation) {
            super(2, continuation);
            this.f52997d = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChartsWidgetConfigViewModel.this.new C15635g(this.f52997d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15635g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ChartsWidgetConfigViewModel chartsWidgetConfigViewModel;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52995b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f52995b = 1;
                if (C4075S.m6178b(ChartsWidgetConfigViewModel.SEARCH_DEBOUNCE_MS, this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                chartsWidgetConfigViewModel = this.f52994a;
                C8541r.m11034b(obj);
            }
            chartsWidgetConfigViewModel.setChartSections((List) obj);
            return Unit.f64582a;
            String string = C1708A.m2880k0(this.f52997d).toString();
            if (string.length() == 0) {
                string = null;
            }
            ChartsWidgetConfigViewModel chartsWidgetConfigViewModel2 = ChartsWidgetConfigViewModel.this;
            this.f52994a = chartsWidgetConfigViewModel2;
            this.f52995b = 2;
            obj = chartsWidgetConfigViewModel2.queryChartSections(string, this);
            if (obj != enumC18475a) {
                chartsWidgetConfigViewModel = chartsWidgetConfigViewModel2;
                chartsWidgetConfigViewModel.setChartSections((List) obj);
                return Unit.f64582a;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel", m24904f = "ChartsWidgetConfigViewModel.kt", m24905l = {C13449BR.imageUrl}, m24906m = "queryChartSections")
    public static final class C15636h extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f52998a;

        /* JADX INFO: renamed from: c */
        public int f53000c;

        public C15636h(Continuation<? super C15636h> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f52998a = obj;
            this.f53000c |= Integer.MIN_VALUE;
            return ChartsWidgetConfigViewModel.this.queryChartSections(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$resetSearch$1", m24904f = "ChartsWidgetConfigViewModel.kt", m24905l = {107}, m24906m = "invokeSuspend")
    public static final class C15637i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public ChartsWidgetConfigViewModel f53001a;

        /* JADX INFO: renamed from: b */
        public int f53002b;

        public C15637i(Continuation<? super C15637i> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChartsWidgetConfigViewModel.this.new C15637i(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15637i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ChartsWidgetConfigViewModel chartsWidgetConfigViewModel;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f53002b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ChartsWidgetConfigViewModel chartsWidgetConfigViewModel2 = ChartsWidgetConfigViewModel.this;
                this.f53001a = chartsWidgetConfigViewModel2;
                this.f53002b = 1;
                Object objQueryChartSections = chartsWidgetConfigViewModel2.queryChartSections(null, this);
                if (objQueryChartSections == enumC18475a) {
                    return enumC18475a;
                }
                obj = objQueryChartSections;
                chartsWidgetConfigViewModel = chartsWidgetConfigViewModel2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                chartsWidgetConfigViewModel = this.f53001a;
                C8541r.m11034b(obj);
            }
            chartsWidgetConfigViewModel.setChartSections((List) obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel", m24904f = "ChartsWidgetConfigViewModel.kt", m24905l = {C13449BR.footnote, C13449BR.friendsSetting, C13449BR.hasCollab}, m24906m = "saveSelections")
    public static final class C15638j extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public ChartsWidgetConfigViewModel f53004a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f53005b;

        /* JADX INFO: renamed from: d */
        public int f53007d;

        public C15638j(Continuation<? super C15638j> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f53005b = obj;
            this.f53007d |= Integer.MIN_VALUE;
            return ChartsWidgetConfigViewModel.this.saveSelections(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$saveSelections$entity$1$1", m24904f = "ChartsWidgetConfigViewModel.kt", m24905l = {C13449BR.fullName}, m24906m = "invokeSuspend")
    public static final class C15639k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaEntity>, Object> {

        /* JADX INFO: renamed from: a */
        public int f53008a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f53009b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15639k(String str, Continuation<? super C15639k> continuation) {
            super(2, continuation);
            this.f53009b = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15639k(this.f53009b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaEntity> continuation) {
            return ((C15639k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f53008a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C24445Q c24445q = new C24445Q(false);
                List listM568l = C0354c.m568l(this.f53009b);
                this.f53008a = 1;
                obj = c24445q.mo30573H("playlists", listM568l, C10086y.f36820a, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
                return null;
            }
            return (MediaEntity) C10075n.m14363W(0, data);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15640l extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ChartsWidgetConfigViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$selectDataSource$2", m24904f = "ChartsWidgetConfigViewModel.kt", m24905l = {141}, m24906m = "invokeSuspend")
    public static final class C15641m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f53010a;

        public C15641m(Continuation<? super C15641m> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChartsWidgetConfigViewModel.this.new C15641m(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15641m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f53010a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f53010a = 1;
                if (ChartsWidgetConfigViewModel.this.loadSelectedPlaylist(this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15642n extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ChartsWidgetConfigViewModel.TAG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartsWidgetConfigViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        this.dataSourcePlaylistId = C0558f.m1093h(null);
        this.previewTitle = C0558f.m1093h("");
        C10085x c10085x = C10085x.f36819a;
        this.previewItems = C0558f.m1093h(c10085x);
        this.previewErrorReason = C0558f.m1093h(null);
        this.chartSections = C0558f.m1093h(c10085x);
        this.searchQuery = C0558f.m1093h("");
        this.dataSourcePlaylist = C0558f.m1093h(null);
        this.searchErrorHandler = new C15642n(InterfaceC4046D.a.f13735a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MediaEntity getDataSourcePlaylist() {
        return (MediaEntity) this.dataSourcePlaylist.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadSelectedPlaylist(Continuation<? super Unit> continuation) throws Throwable {
        C15633e c15633e;
        if (continuation instanceof C15633e) {
            c15633e = (C15633e) continuation;
            int i10 = c15633e.f52991d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15633e.f52991d = i10 - Integer.MIN_VALUE;
            } else {
                c15633e = new C15633e(continuation);
            }
        } else {
            c15633e = new C15633e(continuation);
        }
        Object objM6224f = c15633e.f52989b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15633e.f52991d;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            String dataSourcePlaylistId = getDataSourcePlaylistId();
            if (dataSourcePlaylistId == null) {
                return Unit.f64582a;
            }
            C7858c c7858c = C4087Y.f13770a;
            ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
            C15634f c15634f = new C15634f(dataSourcePlaylistId, null);
            c15633e.f52988a = this;
            c15633e.f52991d = 1;
            objM6224f = C4101g.m6224f(executorC7857b, c15634f, c15633e);
            if (objM6224f == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c15633e.f52988a;
            C8541r.m11034b(objM6224f);
        }
        MediaEntity mediaEntity = (MediaEntity) objM6224f;
        if (mediaEntity == null) {
            C18715d c18715dM24829d = C18715d.m24829d();
            Application application = this.getApplication();
            c18715dM24829d.getClass();
            this.setPreviewErrorReason(C18715d.m24831f(application) ? null : new Integer(R.string.appwidget_state_offline));
            this.setPreviewTitleRes(new Integer(R.string.appwidget_name_charts));
            return Unit.f64582a;
        }
        this.setPreviewErrorReason(null);
        this.setDataSourcePlaylist(mediaEntity);
        String title = mediaEntity.getTitle();
        if (title == null) {
            title = "";
        }
        this.setPreviewTitle(title);
        C20794m.f67503c.getClass();
        ArrayList arrayListM27373l = C20794m.m27373l(mediaEntity);
        List<C23170k> listM1888k = arrayListM27373l != null ? C1151k0.m1888k(5, arrayListM27373l) : null;
        if (listM1888k == null) {
            listM1888k = C10085x.f36819a;
        }
        this.setPreviewItems(listM1888k);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    public final Object queryChartSections(String str, Continuation<? super List<C15629a>> continuation) {
        C15636h c15636h;
        boolean zM26521c;
        ?? arrayList;
        C5780Q c5780q;
        String name;
        if (continuation instanceof C15636h) {
            c15636h = (C15636h) continuation;
            int i10 = c15636h.f53000c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15636h.f53000c = i10 - Integer.MIN_VALUE;
            } else {
                c15636h = new C15636h(continuation);
            }
        } else {
            c15636h = new C15636h(continuation);
        }
        Object objM27374k = c15636h.f52998a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15636h.f53000c;
        if (i11 == 0) {
            C8541r.m11034b(objM27374k);
            C20794m c20794m = C20794m.f67503c;
            c15636h.f53000c = 1;
            objM27374k = c20794m.m27374k(str, c15636h);
            if (objM27374k == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM27374k);
        }
        TopChartsResult topChartsResult = (TopChartsResult) objM27374k;
        C10085x c10085x = C10085x.f36819a;
        if (topChartsResult == null) {
            return c10085x;
        }
        List listM14356P = C10075n.m14356P(new TopChartsEntity[][]{topChartsResult.getCityCharts(), topChartsResult.getDailyGlobalTopCharts()});
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listM14356P.iterator();
        while (it.hasNext()) {
            TopChartsEntity topChartsEntity = (TopChartsEntity) C10075n.m14359S((TopChartsEntity[]) it.next());
            C15629a c15629a = null;
            c15629a = null;
            c15629a = null;
            c15629a = null;
            if (topChartsEntity != null && ((zM26521c = C19981l.m26521c(topChartsEntity.getChart(), COUNTRY_CHART_KEY)) || ((name = topChartsEntity.getName()) != null && !C1708A.m2860Q(name)))) {
                MediaEntity[] data = topChartsEntity.getData();
                if (data != null) {
                    arrayList = new ArrayList();
                    for (MediaEntity mediaEntity : data) {
                        String id2 = mediaEntity.getId();
                        if (id2 == null) {
                            c5780q = null;
                        } else {
                            String title = mediaEntity.getTitle();
                            if (title == null) {
                                title = id2;
                            }
                            c5780q = new C5780Q(id2, title, null);
                        }
                        if (c5780q != null) {
                            arrayList.add(c5780q);
                        }
                    }
                } else {
                    arrayList = 0;
                }
                if (arrayList == 0) {
                    arrayList = c10085x;
                }
                if (!arrayList.isEmpty()) {
                    String name2 = !zM26521c ? topChartsEntity.getName() : null;
                    Integer num = zM26521c ? new Integer(R.string.appwidget_config_list_header_countries) : null;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : (Iterable) arrayList) {
                        if (hashSet.add(((C5780Q) obj).f19479a)) {
                            arrayList3.add(obj);
                        }
                    }
                    c15629a = new C15629a(name2, num, arrayList3);
                }
            }
            if (c15629a != null) {
                arrayList2.add(c15629a);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setChartSections(List<C15629a> list) {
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

    private final void setPreviewItems(List<C23170k> list) {
        this.previewItems.setValue(list);
    }

    private final void setPreviewTitle(String str) {
        this.previewTitle.setValue(str);
    }

    private final void setSearchQuery(String str) {
        this.searchQuery.setValue(str);
    }

    public final List<C15629a> getChartSections() {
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

    public final List<C23170k> getPreviewItems() {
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
            InterfaceC4124r0 interfaceC4124r0 = this.searchJob;
            if (interfaceC4124r0 != null) {
                interfaceC4124r0.mo6132a(null);
            }
            this.searchJob = C4101g.m6221c(C9161c0.m12808a(this), this.searchErrorHandler, null, new C15631c(null), 2);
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
    */
    public Object loadPreview(Continuation<? super Unit> continuation) throws Exception {
        C15632d c15632d;
        ChartsWidgetConfigViewModel chartsWidgetConfigViewModel;
        String id2;
        TopChartsEntity[] dailyGlobalTopCharts;
        TopChartsEntity topChartsEntity;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        MediaEntity mediaEntity2;
        if (continuation instanceof C15632d) {
            c15632d = (C15632d) continuation;
            int i10 = c15632d.f52987e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15632d.f52987e = i10 - Integer.MIN_VALUE;
            } else {
                c15632d = new C15632d(continuation);
            }
        } else {
            c15632d = new C15632d(continuation);
        }
        Object objM27191b = c15632d.f52985c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15632d.f52987e;
        if (i11 == 0) {
            C8541r.m11034b(objM27191b);
            if (getDataSourcePlaylistId() == null) {
                C20794m c20794m = C20794m.f67503c;
                int appWidgetId = getAppWidgetId();
                c15632d.f52983a = this;
                c15632d.f52984b = this;
                c15632d.f52987e = 1;
                objM27191b = c20794m.m27191b(appWidgetId, c15632d);
                if (objM27191b != enumC18475a) {
                    chartsWidgetConfigViewModel = this;
                }
            } else {
                if (this.getDataSourcePlaylistId() == null) {
                    C18715d c18715dM24829d = C18715d.m24829d();
                    Application application = this.getApplication();
                    c18715dM24829d.getClass();
                    this.setPreviewErrorReason(C18715d.m24831f(application) ? null : new Integer(R.string.appwidget_state_offline));
                    this.setPreviewTitleRes(new Integer(R.string.appwidget_name_charts));
                    return Unit.f64582a;
                }
                C20794m c20794m2 = C20794m.f67503c;
                int appWidgetId2 = this.getAppWidgetId();
                c15632d.f52983a = this;
                c15632d.f52984b = null;
                c15632d.f52987e = 3;
                objM27191b = c20794m2.m27190a(appWidgetId2, c15632d);
                if (objM27191b != enumC18475a) {
                    mediaEntity2 = (MediaEntity) objM27191b;
                    if (mediaEntity2 == null) {
                    }
                    c15632d.f52983a = null;
                    c15632d.f52987e = 4;
                }
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = c15632d.f52984b;
            chartsWidgetConfigViewModel = c15632d.f52983a;
            C8541r.m11034b(objM27191b);
        } else {
            if (i11 == 2) {
                this = c15632d.f52984b;
                chartsWidgetConfigViewModel = c15632d.f52983a;
                C8541r.m11034b(objM27191b);
                TopChartsResult topChartsResult = (TopChartsResult) objM27191b;
                id2 = (topChartsResult == null || (dailyGlobalTopCharts = topChartsResult.getDailyGlobalTopCharts()) == null || (topChartsEntity = (TopChartsEntity) C10075n.m14363W(0, dailyGlobalTopCharts)) == null || (data = topChartsEntity.getData()) == null || (mediaEntity = (MediaEntity) C10075n.m14363W(0, data)) == null) ? null : mediaEntity.getId();
                this.setDataSourcePlaylistId(id2);
                this = chartsWidgetConfigViewModel;
                if (this.getDataSourcePlaylistId() == null) {
                    C18715d c18715dM24829d2 = C18715d.m24829d();
                    Application application2 = this.getApplication();
                    c18715dM24829d2.getClass();
                    this.setPreviewErrorReason(C18715d.m24831f(application2) ? null : new Integer(R.string.appwidget_state_offline));
                    this.setPreviewTitleRes(new Integer(R.string.appwidget_name_charts));
                    return Unit.f64582a;
                }
                C20794m c20794m3 = C20794m.f67503c;
                int appWidgetId3 = this.getAppWidgetId();
                c15632d.f52983a = this;
                c15632d.f52984b = null;
                c15632d.f52987e = 3;
                objM27191b = c20794m3.m27190a(appWidgetId3, c15632d);
                if (objM27191b != enumC18475a) {
                    mediaEntity2 = (MediaEntity) objM27191b;
                    if (mediaEntity2 == null) {
                    }
                    c15632d.f52983a = null;
                    c15632d.f52987e = 4;
                }
                return enumC18475a;
            }
            if (i11 == 3) {
                this = c15632d.f52983a;
                C8541r.m11034b(objM27191b);
                mediaEntity2 = (MediaEntity) objM27191b;
                if (mediaEntity2 == null && C19981l.m26521c(mediaEntity2.getId(), this.getDataSourcePlaylistId())) {
                    this.setDataSourcePlaylist(mediaEntity2);
                    String title = mediaEntity2.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    this.setPreviewTitle(title);
                    C20794m.f67503c.getClass();
                    ArrayList arrayListM27373l = C20794m.m27373l(mediaEntity2);
                    List<C23170k> listM1888k = arrayListM27373l != null ? C1151k0.m1888k(5, arrayListM27373l) : null;
                    if (listM1888k == null) {
                        listM1888k = C10085x.f36819a;
                    }
                    this.setPreviewItems(listM1888k);
                    return Unit.f64582a;
                }
                c15632d.f52983a = null;
                c15632d.f52987e = 4;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM27191b);
            }
        }
        return Unit.f64582a;
        id2 = (String) objM27191b;
        if (id2 == null) {
            C20794m c20794m4 = C20794m.f67503c;
            c15632d.f52983a = chartsWidgetConfigViewModel;
            c15632d.f52984b = this;
            c15632d.f52987e = 2;
            objM27191b = c20794m4.m27374k(null, c15632d);
        } else {
            this.setDataSourcePlaylistId(id2);
            this = chartsWidgetConfigViewModel;
            if (this.getDataSourcePlaylistId() == null) {
                C18715d c18715dM24829d3 = C18715d.m24829d();
                Application application3 = this.getApplication();
                c18715dM24829d3.getClass();
                this.setPreviewErrorReason(C18715d.m24831f(application3) ? null : new Integer(R.string.appwidget_state_offline));
                this.setPreviewTitleRes(new Integer(R.string.appwidget_name_charts));
                return Unit.f64582a;
            }
            C20794m c20794m5 = C20794m.f67503c;
            int appWidgetId4 = this.getAppWidgetId();
            c15632d.f52983a = this;
            c15632d.f52984b = null;
            c15632d.f52987e = 3;
            objM27191b = c20794m5.m27190a(appWidgetId4, c15632d);
            if (objM27191b != enumC18475a) {
                mediaEntity2 = (MediaEntity) objM27191b;
                if (mediaEntity2 == null) {
                }
                c15632d.f52983a = null;
                c15632d.f52987e = 4;
            }
        }
        return enumC18475a;
    }

    public final void onSearchQueryChange(String query) {
        C19981l.m26525g(query, "query");
        setSearchQuery(query);
        InterfaceC4124r0 interfaceC4124r0 = this.searchJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.searchJob = C4101g.m6221c(C9161c0.m12808a(this), this.searchErrorHandler, null, new C15635g(query, null), 2);
    }

    public final void resetSearch() {
        setSearchQuery("");
        InterfaceC4124r0 interfaceC4124r0 = this.searchJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.searchJob = C4101g.m6221c(C9161c0.m12808a(this), this.searchErrorHandler, null, new C15637i(null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (r8 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
    
        if (r2.m27197i(r4, r7, r8, r0) == r1) goto L32;
     */
    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object saveSelections(Continuation<? super Unit> continuation) throws Throwable {
        C15638j c15638j;
        MediaEntity dataSourcePlaylist;
        if (continuation instanceof C15638j) {
            c15638j = (C15638j) continuation;
            int i10 = c15638j.f53007d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15638j.f53007d = i10 - Integer.MIN_VALUE;
            } else {
                c15638j = new C15638j(continuation);
            }
        } else {
            c15638j = new C15638j(continuation);
        }
        Object objM6224f = c15638j.f53005b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15638j.f53007d;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            c15638j.f53004a = this;
            c15638j.f53007d = 1;
            if (super.saveSelections(c15638j) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = c15638j.f53004a;
            C8541r.m11034b(objM6224f);
        } else if (i11 == 2) {
            this = c15638j.f53004a;
            C8541r.m11034b(objM6224f);
            dataSourcePlaylist = (MediaEntity) objM6224f;
            C20794m c20794m = C20794m.f67503c;
            int appWidgetId = this.getAppWidgetId();
            String dataSourcePlaylistId = this.getDataSourcePlaylistId();
            c15638j.f53004a = null;
            c15638j.f53007d = 3;
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM6224f);
        }
        return Unit.f64582a;
        dataSourcePlaylist = this.getDataSourcePlaylist();
        if (dataSourcePlaylist != null) {
            C20794m c20794m2 = C20794m.f67503c;
            int appWidgetId2 = this.getAppWidgetId();
            String dataSourcePlaylistId2 = this.getDataSourcePlaylistId();
            c15638j.f53004a = null;
            c15638j.f53007d = 3;
        } else {
            String dataSourcePlaylistId3 = this.getDataSourcePlaylistId();
            if (dataSourcePlaylistId3 != null) {
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                C15639k c15639k = new C15639k(dataSourcePlaylistId3, null);
                c15638j.f53004a = this;
                c15638j.f53007d = 2;
                objM6224f = C4101g.m6224f(executorC7857b, c15639k, c15638j);
            } else {
                dataSourcePlaylist = null;
                C20794m c20794m3 = C20794m.f67503c;
                int appWidgetId3 = this.getAppWidgetId();
                String dataSourcePlaylistId4 = this.getDataSourcePlaylistId();
                c15638j.f53004a = null;
                c15638j.f53007d = 3;
            }
        }
        return enumC18475a;
    }

    public final void selectDataSource(String playlistId) {
        C19981l.m26525g(playlistId, "playlistId");
        if (playlistId.equals(getDataSourcePlaylistId())) {
            return;
        }
        setDataSourcePlaylistId(playlistId);
        InterfaceC4124r0 interfaceC4124r0 = this.loadJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.loadJob = C4101g.m6221c(C9161c0.m12808a(this), new C15640l(InterfaceC4046D.a.f13735a), null, new C15641m(null), 2);
    }
}
