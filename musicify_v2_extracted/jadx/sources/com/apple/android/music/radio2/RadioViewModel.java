package com.apple.android.music.radio2;

import Ba.J;
import Ck.C1031p;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import Sa.C2130d;
import Sa.C2132f;
import Sa.C2133g;
import Sa.C2134h;
import X8.o0;
import android.accounts.NetworkErrorException;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.format.DateFormat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.K;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.C3457e0;
import com.apple.android.music.common.Q0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.w0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.StationEvent;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioShow;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4187z0;
import com.apple.android.music.utils.EnumC4182x;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.InterfaceC2824d;
import p042bi.H;
import p202ja.a1;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n0\t¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0018\u001a\u001a\u0012\u0006\b\u0001\u0012\u00020\u0016\u0018\u00010\u0015j\f\u0012\u0006\b\u0001\u0012\u00020\u0016\u0018\u0001`\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b'\u0010%J\r\u0010(\u001a\u00020\u0010¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u00062\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002¢\u0006\u0004\b+\u0010,JE\u00105\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020-0/2\u001e\u00104\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00120201H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u0010\bR\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b@\u0010AR!\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00100\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010:\u001a\u0004\bD\u0010\u000eR\u001b\u0010J\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010:\u001a\u0004\bH\u0010IR,\u0010K\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u001202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR(\u0010N\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR/\u0010T\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n0P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010:\u001a\u0004\bR\u0010SR/\u0010W\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010/0\n0P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010:\u001a\u0004\bV\u0010SR/\u0010\\\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020Y\u0018\u00010X0\n0P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010:\u001a\u0004\b[\u0010SR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020]0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\"\u0010`\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010-0\n0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010_R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020b0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010:R$\u0010e\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR%\u0010l\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n0\t8F¢\u0006\u0006\u001a\u0004\bk\u0010\u000eR%\u0010n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010/0\n0\t8F¢\u0006\u0006\u001a\u0004\bm\u0010\u000eR%\u0010p\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020Y\u0018\u00010X0\n0\t8F¢\u0006\u0006\u001a\u0004\bo\u0010\u000eR\u001f\u0010r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010-0\n0P8F¢\u0006\u0006\u001a\u0004\bq\u0010SR\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020]0\t8F¢\u0006\u0006\u001a\u0004\bs\u0010\u000eR\u001b\u0010y\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\bu\u0010v*\u0004\bw\u0010x¨\u0006|"}, d2 = {"Lcom/apple/android/music/radio2/RadioViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "loadRadioGroupings", "()Landroidx/lifecycle/H;", "fetchRadioRecentlyPlayed", "", "stationId", "Lcom/apple/android/music/mediaapi/models/StationEvent;", "getCurrentlyPlayingShow", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/StationEvent;", "Ljava/util/ArrayList;", "Lcom/apple/android/music/model/RadioShow;", "Lkotlin/collections/ArrayList;", "getUpcomingShows", "(Ljava/lang/String;)Ljava/util/ArrayList;", "Lcom/apple/android/music/radio2/RadioEpoxyController;", "epoxyCtrl", "onSaveInstanceState", "(Lcom/apple/android/music/radio2/RadioEpoxyController;)V", "onRestoreInstanceState", "Landroidx/lifecycle/C;", "owner", "refreshForBanner", "(Landroidx/lifecycle/C;)V", "url", "getPersonalStationItem", "(Ljava/lang/String;)V", "genreStationUrl", "getGenreStationId", "getMediaApiDefaultDomain", "()Ljava/lang/String;", "groupings", "buildMultiplyRadioShowsMap", "(Ljava/util/List;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", Relationship.STATION_RELATIONSHIP_KEY, "", "eventsArray", "", "Lcom/apple/android/music/utils/z0;", "", "stationIdToShowsMap", "populateShowsForStation", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V", "purgeSubscriptionUpsell", "Lcom/apple/android/music/common/Q0;", "mStateInterpreter$delegate", "Lai/k;", "getMStateInterpreter", "()Lcom/apple/android/music/common/Q0;", "mStateInterpreter", "Lw9/a;", "mMediaApi$delegate", "getMMediaApi", "()Lw9/a;", "mMediaApi", "mCipEligibleLiveData$delegate", "getMCipEligibleLiveData", "mCipEligibleLiveData", "Landroid/os/Bundle;", "mEpoxyBundle$delegate", "getMEpoxyBundle", "()Landroid/os/Bundle;", "mEpoxyBundle", "mMultiplyStationIdToShowsMap", "Ljava/util/Map;", "Landroidx/lifecycle/K;", "mInternalGroupingsObs", "Landroidx/lifecycle/K;", "Landroidx/lifecycle/MutableLiveData;", "mInternalGroupingsLiveResult$delegate", "getMInternalGroupingsLiveResult", "()Landroidx/lifecycle/MutableLiveData;", "mInternalGroupingsLiveResult", "mInternalRecentsLiveResult$delegate", "getMInternalRecentsLiveResult", "mInternalRecentsLiveResult", "LR7/a;", "Lcom/apple/android/music/common/w0;", "mInternalBannerResult$delegate", "getMInternalBannerResult", "mInternalBannerResult", "LX8/o0;", "mInternalPageIdResult", "Landroidx/lifecycle/MutableLiveData;", "mInternalGenreStationItemResult", "Lai/k;", "LAh/a;", "mCompDisposableDelegate", "Ljava/util/Date;", "nextLiveRadioUpdateTime", "Ljava/util/Date;", "getNextLiveRadioUpdateTime", "()Ljava/util/Date;", "setNextLiveRadioUpdateTime", "(Ljava/util/Date;)V", "getRadioGroupingsLiveResult", "radioGroupingsLiveResult", "getRadioRecentsLiveResult", "radioRecentsLiveResult", "getBannerLiveResult", "bannerLiveResult", "getPersonalGenreStationItemResult", "personalGenreStationItemResult", "getPageIdResult", "pageIdResult", "getMCompDisposable", "()LAh/a;", "getMCompDisposable$delegate", "(Lcom/apple/android/music/radio2/RadioViewModel;)Ljava/lang/Object;", "mCompDisposable", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final boolean DEBUG = false;
    private static final int MAX_FUTURE_SHOWS_RETURNED = 12;
    private static final String TAG = "RadioViewModel";

    /* JADX INFO: renamed from: mCipEligibleLiveData$delegate, reason: from kotlin metadata */
    private final p020ai.k mCipEligibleLiveData;
    private final p020ai.k<Ah.a> mCompDisposableDelegate;

    /* JADX INFO: renamed from: mEpoxyBundle$delegate, reason: from kotlin metadata */
    private final p020ai.k mEpoxyBundle;

    /* JADX INFO: renamed from: mInternalBannerResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mInternalBannerResult;
    private final MutableLiveData<T0<MediaEntity>> mInternalGenreStationItemResult;

    /* JADX INFO: renamed from: mInternalGroupingsLiveResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mInternalGroupingsLiveResult;
    private final K<T0<List<EditorialElement>>> mInternalGroupingsObs;
    private final MutableLiveData<o0> mInternalPageIdResult;

    /* JADX INFO: renamed from: mInternalRecentsLiveResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mInternalRecentsLiveResult;

    /* JADX INFO: renamed from: mMediaApi$delegate, reason: from kotlin metadata */
    private final p020ai.k mMediaApi;
    private final Map<String, C4187z0<Long, StationEvent>> mMultiplyStationIdToShowsMap;

    /* JADX INFO: renamed from: mStateInterpreter$delegate, reason: from kotlin metadata */
    private final p020ai.k mStateInterpreter;
    private Date nextLiveRadioUpdateTime;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioViewModel f48131a;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(RadioViewModel radioViewModel) {
            D.a aVar = D.a.f13561a;
            this.f48131a = radioViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = RadioViewModel.TAG;
            this.f48131a.getMInternalRecentsLiveResult().postValue(new T0(U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio2.RadioViewModel$fetchRadioRecentlyPlayed$1", f = "RadioViewModel.kt", l = {BR.isDownloading}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48133b;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = RadioViewModel.this.new c(continuation);
            cVar.f48133b = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48132a;
            RadioViewModel radioViewModel = RadioViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                G g10 = (G) this.f48133b;
                InterfaceC6589a mMediaApi = radioViewModel.getMMediaApi();
                this.f48133b = g10;
                this.f48132a = 1;
                obj = mMediaApi.d(p042bi.y.f36259a, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
                Exception exc = new Exception("Null response for Radio recently played stations. Server response: " + (mediaApiResponse != null ? mediaApiResponse.getData() : null));
                String unused = RadioViewModel.TAG;
                exc.getMessage();
                radioViewModel.getMInternalRecentsLiveResult().postValue(new T0(U0.FAIL, null, exc));
            } else {
                radioViewModel.getMInternalRecentsLiveResult().postValue(new T0(U0.SUCCESS, data, null));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioViewModel f48135a;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(RadioViewModel radioViewModel) {
            D.a aVar = D.a.f13561a;
            this.f48135a = radioViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = RadioViewModel.TAG;
            this.f48135a.getPersonalGenreStationItemResult().postValue(new T0<>(U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio2.RadioViewModel$getGenreStationId$1", f = "RadioViewModel.kt", l = {528}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashMap f48136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48138c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ RadioViewModel f48139d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, RadioViewModel radioViewModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f48138c = str;
            this.f48139d = radioViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f48138c, this.f48139d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            HashMap map;
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48137b;
            RadioViewModel radioViewModel = this.f48139d;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Uri uri = Uri.parse(this.f48138c);
                HashMap map2 = new HashMap();
                for (String str : uri.getQueryParameterNames()) {
                    String strC = F9.j.c("filter[", str, "]");
                    if (uri.getQueryParameter(str) != null) {
                        String queryParameter = uri.getQueryParameter(str);
                        kotlin.jvm.internal.l.d(queryParameter);
                        map2.put(strC, queryParameter);
                    }
                }
                map2.put("with", "broadcastStations");
                InterfaceC6589a mMediaApi = radioViewModel.getMMediaApi();
                this.f48136a = map2;
                this.f48137b = 1;
                obj = mMediaApi.n0(map2, this);
                if (obj == aVar) {
                    return aVar;
                }
                map = map2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = this.f48136a;
                p020ai.r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.Q(data);
            String unused = RadioViewModel.TAG;
            if (mediaApiResponse != null) {
                mediaApiResponse.getData();
            }
            Objects.toString(mediaEntity);
            Objects.toString(map);
            if (mediaEntity != null) {
                radioViewModel.getPersonalGenreStationItemResult().postValue(new T0<>(U0.SUCCESS, mediaEntity, null));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioViewModel f48140a;

        /* JADX WARN: Illegal instructions before constructor call */
        public f(RadioViewModel radioViewModel) {
            D.a aVar = D.a.f13561a;
            this.f48140a = radioViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = RadioViewModel.TAG;
            this.f48140a.getPersonalGenreStationItemResult().postValue(new T0<>(U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio2.RadioViewModel$getPersonalStationItem$1", f = "RadioViewModel.kt", l = {498}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f48142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RadioViewModel f48143c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, RadioViewModel radioViewModel, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f48142b = str;
            this.f48143c = radioViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f48142b, this.f48143c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            MediaEntity mediaEntity;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48141a;
            RadioViewModel radioViewModel = this.f48143c;
            if (i10 == 0) {
                p020ai.r.b(obj);
                HashMap map = new HashMap();
                String str = this.f48142b;
                map.put("filter[identity]", UtilsKt.c(str) ? String.valueOf(Uri.parse(str).getLastPathSegment()) : "personal");
                InterfaceC6589a mMediaApi = radioViewModel.getMMediaApi();
                this.f48141a = 1;
                obj = mMediaApi.G("stations", map, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) p042bi.n.S(data)) != null) {
                String unused = RadioViewModel.TAG;
                mediaEntity.getId();
                mediaEntity.getTitle();
                radioViewModel.getPersonalGenreStationItemResult().postValue(new T0<>(U0.SUCCESS, mediaEntity, null));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioViewModel f48144a;

        /* JADX WARN: Illegal instructions before constructor call */
        public h(RadioViewModel radioViewModel) {
            D.a aVar = D.a.f13561a;
            this.f48144a = radioViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = RadioViewModel.TAG;
            boolean z10 = th2 instanceof SocketTimeoutException;
            RadioViewModel radioViewModel = this.f48144a;
            if (z10 || (th2.getCause() instanceof SocketTimeoutException)) {
                radioViewModel.getMInternalGroupingsLiveResult().postValue(new T0(U0.FAIL_RETRY_SUGGESTED, null, th2));
                return;
            }
            if ((th2 instanceof NetworkErrorException) || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (th2.getCause() instanceof ConnectException)) {
                radioViewModel.getMInternalGroupingsLiveResult().postValue(new T0(U0.NETWORK_FAIL, null, th2));
            } else {
                radioViewModel.getMInternalGroupingsLiveResult().postValue(new T0(U0.FAIL, null, th2));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio2.RadioViewModel$loadRadioGroupings$1", f = "RadioViewModel.kt", l = {BR.imageAspectRatio}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f48145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48146b;

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadioViewModel.this.new i(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String str;
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48146b;
            RadioViewModel radioViewModel = RadioViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                radioViewModel.getMStateInterpreter().getClass();
                Qb.a.f15781a.getClass();
                String str2 = Qb.a.h() ? "subscriber" : "nonsubscriber";
                String unused = RadioViewModel.TAG;
                radioViewModel.getMStateInterpreter().getClass();
                Qb.a.h();
                InterfaceC6589a mMediaApi = radioViewModel.getMMediaApi();
                Map mapS = H.s(new Pair("name", "radio"), new Pair("platform", "android"), new Pair(Grouping.Relationship.TABS, str2), new Pair("extend[stations]", "editorialArtwork"), new Pair("include[stations]", RadioStation.Relationship.EVENTS), new Pair("art[station-events:url]", "c"));
                this.f48145a = str2;
                this.f48146b = 1;
                Object objI0 = mMediaApi.i0(mapS, this);
                if (objI0 == aVar) {
                    return aVar;
                }
                str = str2;
                obj = objI0;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str3 = this.f48145a;
                p020ai.r.b(obj);
                str = str3;
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            com.apple.android.music.groupings.a.C0516a c0516a = com.apple.android.music.groupings.a.f43278a;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
            z zVar = new z();
            MutableLiveData mInternalGroupingsLiveResult = radioViewModel.getMInternalGroupingsLiveResult();
            MutableLiveData mutableLiveData = radioViewModel.mInternalPageIdResult;
            c0516a.getClass();
            com.apple.android.music.groupings.a.C0516a.a(mediaEntity, zVar, mInternalGroupingsLiveResult, mutableLiveData, str, "Radio");
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            Date startTime;
            Date startTime2;
            MediaEntity mediaEntity = (MediaEntity) t9;
            StationEvent stationEvent = mediaEntity instanceof StationEvent ? (StationEvent) mediaEntity : null;
            long time = -1;
            Long lValueOf = Long.valueOf((stationEvent == null || (startTime2 = stationEvent.getStartTime()) == null) ? -1L : startTime2.getTime());
            MediaEntity mediaEntity2 = (MediaEntity) t10;
            StationEvent stationEvent2 = mediaEntity2 instanceof StationEvent ? (StationEvent) mediaEntity2 : null;
            if (stationEvent2 != null && (startTime = stationEvent2.getStartTime()) != null) {
                time = startTime.getTime();
            }
            return com.apple.android.music.library3.librarypin.o.g(lValueOf, Long.valueOf(time));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.mStateInterpreter = p020ai.l.b(new C2132f(3));
        this.mMediaApi = p020ai.l.b(new C1031p(5));
        this.mCipEligibleLiveData = p020ai.l.b(new C2133g(3));
        this.mEpoxyBundle = p020ai.l.b(new C2134h(4));
        this.mMultiplyStationIdToShowsMap = new LinkedHashMap();
        this.mInternalGroupingsObs = new K() { // from class: com.apple.android.music.radio2.y
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                RadioViewModel.mInternalGroupingsObs$lambda$4(this.f48254a, (T0) obj);
            }
        };
        this.mInternalGroupingsLiveResult = p020ai.l.b(new J(this, 6));
        this.mInternalRecentsLiveResult = p020ai.l.b(new Ba.K(this, 4));
        this.mInternalBannerResult = p020ai.l.b(new G5.h(4));
        this.mInternalPageIdResult = new MutableLiveData<>();
        this.mInternalGenreStationItemResult = new MutableLiveData<>();
        this.mCompDisposableDelegate = p020ai.l.b(new C2130d(4));
    }

    private final void buildMultiplyRadioShowsMap(List<? extends EditorialElement> groupings) {
        String kind;
        Relationship relationship;
        MediaEntity[] entities;
        String kind2;
        Map<String, Relationship> relationships;
        Relationship relationship2;
        MediaEntity[] entities2;
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships2;
        Relationship relationship3;
        MediaEntity[] entities3;
        if (groupings != null) {
            for (EditorialElement editorialElement : groupings) {
                String kind3 = editorialElement.getKind();
                if ((kind3 != null && Integer.parseInt(kind3) == 488) || ((kind = editorialElement.getKind()) != null && Integer.parseInt(kind) == 316)) {
                    Map<String, Relationship> relationships3 = editorialElement.getRelationships();
                    if (relationships3 == null || (relationship = relationships3.get("children")) == null || (entities = relationship.getEntities()) == null) {
                        return;
                    }
                    for (MediaEntity mediaEntity2 : entities) {
                        String kind4 = mediaEntity2.getKind();
                        if (((kind4 != null && Integer.parseInt(kind4) == 489) || ((kind2 = mediaEntity2.getKind()) != null && Integer.parseInt(kind2) == 383)) && (relationships = mediaEntity2.getRelationships()) != null && (relationship2 = relationships.get("contents")) != null && (entities2 = relationship2.getEntities()) != null && (mediaEntity = (MediaEntity) p042bi.n.S(entities2)) != null && (relationships2 = mediaEntity.getRelationships()) != null && (relationship3 = relationships2.get(RadioStation.Relationship.EVENTS)) != null && (entities3 = relationship3.getEntities()) != null) {
                            populateShowsForStation(mediaEntity, entities3, this.mMultiplyStationIdToShowsMap);
                        }
                    }
                    return;
                }
            }
        }
    }

    private final androidx.lifecycle.H<String> getMCipEligibleLiveData() {
        return (androidx.lifecycle.H) this.mCipEligibleLiveData.getValue();
    }

    private final Ah.a getMCompDisposable() {
        return this.mCompDisposableDelegate.getValue();
    }

    private final Bundle getMEpoxyBundle() {
        return (Bundle) this.mEpoxyBundle.getValue();
    }

    private final MutableLiveData<T0<R7.a<w0>>> getMInternalBannerResult() {
        return (MutableLiveData) this.mInternalBannerResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<T0<List<EditorialElement>>> getMInternalGroupingsLiveResult() {
        return (MutableLiveData) this.mInternalGroupingsLiveResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<T0<MediaEntity[]>> getMInternalRecentsLiveResult() {
        return (MutableLiveData) this.mInternalRecentsLiveResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getMMediaApi() {
        return (InterfaceC6589a) this.mMediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Q0 getMStateInterpreter() {
        return (Q0) this.mStateInterpreter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.H mCipEligibleLiveData_delegate$lambda$2() {
        a1.f60659a.getClass();
        return C2916n.b(a1.a(), null, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ah.a mCompDisposableDelegate$lambda$10() {
        return new Ah.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle mEpoxyBundle_delegate$lambda$3() {
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mInternalBannerResult_delegate$lambda$9() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mInternalGroupingsLiveResult_delegate$lambda$6(RadioViewModel radioViewModel) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.observeForever(radioViewModel.mInternalGroupingsObs);
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mInternalGroupingsObs$lambda$4(RadioViewModel radioViewModel, T0 groupingsResult) {
        kotlin.jvm.internal.l.g(groupingsResult, "groupingsResult");
        if (groupingsResult.f40702a == U0.SUCCESS) {
            radioViewModel.buildMultiplyRadioShowsMap((List) groupingsResult.f40704c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mInternalRecentsLiveResult_delegate$lambda$8(RadioViewModel radioViewModel) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        radioViewModel.fetchRadioRecentlyPlayed();
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6589a mMediaApi_delegate$lambda$1() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q0 mStateInterpreter_delegate$lambda$0() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a();
        return new Q0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x010e, code lost:
    
        if (((com.apple.android.music.utils.C4187z0.b) r5.getValue()).f51494a.equals(r10) != false) goto L97;
     */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void populateShowsForStation(com.apple.android.music.mediaapi.models.MediaEntity r11, com.apple.android.music.mediaapi.models.MediaEntity[] r12, java.util.Map<java.lang.String, com.apple.android.music.utils.C4187z0<java.lang.Long, com.apple.android.music.mediaapi.models.StationEvent>> r13) {
        /*
            Method dump skipped, instruction units count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.radio2.RadioViewModel.populateShowsForStation(com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.mediaapi.models.MediaEntity[], java.util.Map):void");
    }

    private final void purgeSubscriptionUpsell() {
        R7.a<w0> aVar;
        T0<R7.a<w0>> value = getMInternalBannerResult().getValue();
        if (value == null || (aVar = value.f40704c) == null || aVar.getItemCount() <= 0 || aVar.f(0) != 1112) {
            return;
        }
        getMInternalBannerResult().setValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refreshForBanner$lambda$26(RadioViewModel radioViewModel, C c10, String str) {
        if (C4153i.s() != EnumC4182x.CIP_CHECK_IN_PROGRESS) {
            radioViewModel.getMCipEligibleLiveData().removeObservers(c10);
            radioViewModel.refreshForBanner(c10);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ah.b refreshForBanner$lambda$30(RadioViewModel radioViewModel) {
        Q7.n.a aVar = Q7.n.f15730a;
        T0<R7.a<w0>> value = radioViewModel.getMInternalBannerResult().getValue();
        R7.a<w0> aVar2 = value != null ? value.f40704c : null;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        aVar.getClass();
        Q7.n.a.a(aVar2, contextA);
        Ah.e eVarD = Q7.n.a.d(w.f48228U, radioViewModel.getMInternalBannerResult());
        radioViewModel.getMCompDisposable().c(eVarD);
        return eVarD;
    }

    public final void fetchRadioRecentlyPlayed() {
        getMStateInterpreter().getClass();
        Qb.a.f15781a.getClass();
        if (!Qb.a.h()) {
            getMStateInterpreter().getClass();
            Qb.a.h();
        } else {
            b bVar = new b(this);
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            C1699g.c(aVarA, Xj.b.f26480b.plus(bVar), null, new c(null), 2);
        }
    }

    public final androidx.lifecycle.H<T0<R7.a<w0>>> getBannerLiveResult() {
        return getMInternalBannerResult();
    }

    public final StationEvent getCurrentlyPlayingShow(String stationId) {
        if (stationId == null) {
            return null;
        }
        new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "h:mm a")).format(new Date());
        C4187z0<Long, StationEvent> c4187z0 = this.mMultiplyStationIdToShowsMap.get(stationId);
        if (c4187z0 != null) {
            return c4187z0.a(Long.valueOf(System.currentTimeMillis()));
        }
        return null;
    }

    public final void getGenreStationId(String genreStationUrl) {
        d dVar = new d(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(dVar), null, new e(genreStationUrl, this, null), 2);
    }

    public final String getMediaApiDefaultDomain() {
        return getMMediaApi().Z();
    }

    public final Date getNextLiveRadioUpdateTime() {
        return this.nextLiveRadioUpdateTime;
    }

    public final androidx.lifecycle.H<o0> getPageIdResult() {
        return this.mInternalPageIdResult;
    }

    public final MutableLiveData<T0<MediaEntity>> getPersonalGenreStationItemResult() {
        return this.mInternalGenreStationItemResult;
    }

    public final void getPersonalStationItem(String url) {
        f fVar = new f(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(fVar), null, new g(url, this, null), 2);
    }

    public final androidx.lifecycle.H<T0<List<EditorialElement>>> getRadioGroupingsLiveResult() {
        return getMInternalGroupingsLiveResult();
    }

    public final androidx.lifecycle.H<T0<MediaEntity[]>> getRadioRecentsLiveResult() {
        return getMInternalRecentsLiveResult();
    }

    public final ArrayList<? extends RadioShow> getUpcomingShows(String stationId) {
        C4187z0<Long, StationEvent> c4187z0;
        if (stationId == null || (c4187z0 = this.mMultiplyStationIdToShowsMap.get(stationId)) == null) {
            return null;
        }
        TreeMap<B, C4187z0.b<B, StationEvent>> treeMap = c4187z0.f51493a;
        ArrayList<? extends RadioShow> arrayList = new ArrayList<>(treeMap.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        Set<Map.Entry> setEntrySet = treeMap.entrySet();
        kotlin.jvm.internal.l.f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            if (arrayList.size() >= 12) {
                break;
            }
            if (((Number) entry.getKey()).longValue() > jCurrentTimeMillis || ((Number) ((C4187z0.b) entry.getValue()).f51494a).longValue() >= jCurrentTimeMillis) {
                CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default((MediaEntity) ((C4187z0.b) entry.getValue()).f51495b, null, 1, null);
                RadioShow radioShow = collectionItemView$default instanceof RadioShow ? (RadioShow) collectionItemView$default : null;
                if (radioShow != null) {
                    arrayList.add(radioShow);
                    radioShow.setId(stationId);
                }
            }
        }
        return arrayList;
    }

    public final androidx.lifecycle.H<T0<List<EditorialElement>>> loadRadioGroupings() {
        h hVar = new h(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(hVar), null, new i(null), 2);
        return getRadioGroupingsLiveResult();
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        getRadioGroupingsLiveResult().removeObserver(this.mInternalGroupingsObs);
        if (this.mCompDisposableDelegate.isInitialized()) {
            getMCompDisposable().d();
        }
    }

    public final void onRestoreInstanceState(RadioEpoxyController epoxyCtrl) {
        if (!getMEpoxyBundle().containsKey("saved_state_view_holders") || epoxyCtrl == null) {
            return;
        }
        epoxyCtrl.onRestoreInstanceState(getMEpoxyBundle());
    }

    public final void onSaveInstanceState(RadioEpoxyController epoxyCtrl) {
        if (epoxyCtrl != null) {
            epoxyCtrl.onSaveInstanceState(getMEpoxyBundle());
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void refreshForBanner(C owner) {
        T0<R7.a<w0>> value;
        R7.a<w0> aVar;
        kotlin.jvm.internal.l.g(owner, "owner");
        if (C4153i.s() == EnumC4182x.CIP_CHECK_IN_PROGRESS) {
            getMCipEligibleLiveData().observe(owner, new RadioViewModel$sam$androidx_lifecycle_Observer$0(new C3457e0(this, 2, owner)));
            return;
        }
        Object[] objArr = C4153i.s() == EnumC4182x.NOT_CIP_ELIGIBLE;
        Boolean boolValueOf = null;
        boolValueOf = null;
        if (getMStateInterpreter().a()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.i() && !Qb.a.j()) {
                if (objArr != false) {
                    value = getMInternalBannerResult().getValue();
                    if (value != null && (aVar = value.f40704c) != null) {
                        boolValueOf = Boolean.valueOf(aVar.getItemCount() <= 0 && aVar.f(0) == 1112);
                    }
                    if (kotlin.jvm.internal.l.c(boolValueOf, Boolean.TRUE)) {
                        return;
                    }
                    Q7.n.a aVar2 = Q7.n.f15730a;
                    BannerTargetLocation bannerTargetLocation = w.f48228U;
                    MutableLiveData<T0<R7.a<w0>>> mInternalBannerResult = getMInternalBannerResult();
                    aVar2.getClass();
                    getMCompDisposable().c(Q7.n.a.d(bannerTargetLocation, mInternalBannerResult));
                    return;
                }
            }
        } else if (objArr != false) {
            value = getMInternalBannerResult().getValue();
            if (value != null) {
                boolValueOf = Boolean.valueOf(aVar.getItemCount() <= 0 && aVar.f(0) == 1112);
            }
            if (kotlin.jvm.internal.l.c(boolValueOf, Boolean.TRUE)) {
                Q7.n.a aVar3 = Q7.n.f15730a;
                BannerTargetLocation bannerTargetLocation2 = w.f48228U;
                MutableLiveData<T0<R7.a<w0>>> mInternalBannerResult2 = getMInternalBannerResult();
                aVar3.getClass();
                getMCompDisposable().c(Q7.n.a.d(bannerTargetLocation2, mInternalBannerResult2));
                return;
            }
            return;
        }
        purgeSubscriptionUpsell();
        Aa.e eVar = new Aa.e(this, 7);
        Q7.n.a aVar4 = Q7.n.f15730a;
        BannerTargetLocation bannerTargetLocation3 = w.f48228U;
        T0<R7.a<w0>> value2 = getMInternalBannerResult().getValue();
        R7.a<w0> aVar5 = value2 != null ? value2.f40704c : null;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        aVar4.getClass();
        Q7.n.a.c(bannerTargetLocation3, aVar5, eVar, owner, contextA);
    }

    public final void setNextLiveRadioUpdateTime(Date date) {
        this.nextLiveRadioUpdateTime = date;
    }
}
