package com.apple.android.music.radio2;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.accounts.NetworkErrorException;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.format.DateFormat;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10075n;
import bi.C10086y;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.C11562Q0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11841e0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.groupings.C12439a;
import com.apple.android.music.library3.librarypin.C13017o;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15600z0;
import com.apple.android.music.utils.EnumC15595x;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p010Aa.C0099e;
import p017Ah.C0135a;
import p017Ah.C0139e;
import p017Ah.InterfaceC0136b;
import p032Ba.C0287J;
import p032Ba.C0288K;
import p064Ck.C0708p;
import p118F9.C1364j;
import p135G5.C1552h;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p343Q7.C4755n;
import p347Qb.C4777a;
import p364R7.C5034a;
import p388Sa.C5795d;
import p388Sa.C5799f;
import p388Sa.C5801g;
import p388Sa.C5803h;
import p485X8.C7739o0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19418a1;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n0\t¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0018\u001a\u001a\u0012\u0006\b\u0001\u0012\u00020\u0016\u0018\u00010\u0015j\f\u0012\u0006\b\u0001\u0012\u00020\u0016\u0018\u0001`\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b'\u0010%J\r\u0010(\u001a\u00020\u0010¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u00062\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002¢\u0006\u0004\b+\u0010,JE\u00105\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020-0/2\u001e\u00104\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00120201H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u0010\bR\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b@\u0010AR!\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00100\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010:\u001a\u0004\bD\u0010\u000eR\u001b\u0010J\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010:\u001a\u0004\bH\u0010IR,\u0010K\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u001202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR(\u0010N\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR/\u0010T\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n0P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010:\u001a\u0004\bR\u0010SR/\u0010W\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010/0\n0P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010:\u001a\u0004\bV\u0010SR/\u0010\\\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020Y\u0018\u00010X0\n0P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010:\u001a\u0004\b[\u0010SR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020]0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\"\u0010`\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010-0\n0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010_R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020b0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010:R$\u0010e\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR%\u0010l\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n0\t8F¢\u0006\u0006\u001a\u0004\bk\u0010\u000eR%\u0010n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010/0\n0\t8F¢\u0006\u0006\u001a\u0004\bm\u0010\u000eR%\u0010p\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020Y\u0018\u00010X0\n0\t8F¢\u0006\u0006\u001a\u0004\bo\u0010\u000eR\u001f\u0010r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010-0\n0P8F¢\u0006\u0006\u001a\u0004\bq\u0010SR\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020]0\t8F¢\u0006\u0006\u001a\u0004\bs\u0010\u000eR\u001b\u0010y\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\bu\u0010v*\u0004\bw\u0010x¨\u0006|"}, m26487d2 = {"Lcom/apple/android/music/radio2/RadioViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "loadRadioGroupings", "()Landroidx/lifecycle/H;", "fetchRadioRecentlyPlayed", "", "stationId", "Lcom/apple/android/music/mediaapi/models/StationEvent;", "getCurrentlyPlayingShow", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/StationEvent;", "Ljava/util/ArrayList;", "Lcom/apple/android/music/model/RadioShow;", "Lkotlin/collections/ArrayList;", "getUpcomingShows", "(Ljava/lang/String;)Ljava/util/ArrayList;", "Lcom/apple/android/music/radio2/RadioEpoxyController;", "epoxyCtrl", "onSaveInstanceState", "(Lcom/apple/android/music/radio2/RadioEpoxyController;)V", "onRestoreInstanceState", "Landroidx/lifecycle/C;", "owner", "refreshForBanner", "(Landroidx/lifecycle/C;)V", "url", "getPersonalStationItem", "(Ljava/lang/String;)V", "genreStationUrl", "getGenreStationId", "getMediaApiDefaultDomain", "()Ljava/lang/String;", "groupings", "buildMultiplyRadioShowsMap", "(Ljava/util/List;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", Relationship.STATION_RELATIONSHIP_KEY, "", "eventsArray", "", "Lcom/apple/android/music/utils/z0;", "", "stationIdToShowsMap", "populateShowsForStation", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V", "purgeSubscriptionUpsell", "Lcom/apple/android/music/common/Q0;", "mStateInterpreter$delegate", "Lai/k;", "getMStateInterpreter", "()Lcom/apple/android/music/common/Q0;", "mStateInterpreter", "Lw9/a;", "mMediaApi$delegate", "getMMediaApi", "()Lw9/a;", "mMediaApi", "mCipEligibleLiveData$delegate", "getMCipEligibleLiveData", "mCipEligibleLiveData", "Landroid/os/Bundle;", "mEpoxyBundle$delegate", "getMEpoxyBundle", "()Landroid/os/Bundle;", "mEpoxyBundle", "mMultiplyStationIdToShowsMap", "Ljava/util/Map;", "Landroidx/lifecycle/K;", "mInternalGroupingsObs", "Landroidx/lifecycle/K;", "Landroidx/lifecycle/MutableLiveData;", "mInternalGroupingsLiveResult$delegate", "getMInternalGroupingsLiveResult", "()Landroidx/lifecycle/MutableLiveData;", "mInternalGroupingsLiveResult", "mInternalRecentsLiveResult$delegate", "getMInternalRecentsLiveResult", "mInternalRecentsLiveResult", "LR7/a;", "Lcom/apple/android/music/common/w0;", "mInternalBannerResult$delegate", "getMInternalBannerResult", "mInternalBannerResult", "LX8/o0;", "mInternalPageIdResult", "Landroidx/lifecycle/MutableLiveData;", "mInternalGenreStationItemResult", "Lai/k;", "LAh/a;", "mCompDisposableDelegate", "Ljava/util/Date;", "nextLiveRadioUpdateTime", "Ljava/util/Date;", "getNextLiveRadioUpdateTime", "()Ljava/util/Date;", "setNextLiveRadioUpdateTime", "(Ljava/util/Date;)V", "getRadioGroupingsLiveResult", "radioGroupingsLiveResult", "getRadioRecentsLiveResult", "radioRecentsLiveResult", "getBannerLiveResult", "bannerLiveResult", "getPersonalGenreStationItemResult", "personalGenreStationItemResult", "getPageIdResult", "pageIdResult", "getMCompDisposable", "()LAh/a;", "getMCompDisposable$delegate", "(Lcom/apple/android/music/radio2/RadioViewModel;)Ljava/lang/Object;", "mCompDisposable", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RadioViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final boolean DEBUG = false;
    private static final int MAX_FUTURE_SHOWS_RETURNED = 12;
    private static final String TAG = "RadioViewModel";

    /* JADX INFO: renamed from: mCipEligibleLiveData$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mCipEligibleLiveData;
    private final InterfaceC8534k<C0135a> mCompDisposableDelegate;

    /* JADX INFO: renamed from: mEpoxyBundle$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mEpoxyBundle;

    /* JADX INFO: renamed from: mInternalBannerResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mInternalBannerResult;
    private final MutableLiveData<C11590T0<MediaEntity>> mInternalGenreStationItemResult;

    /* JADX INFO: renamed from: mInternalGroupingsLiveResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mInternalGroupingsLiveResult;
    private final InterfaceC9141K<C11590T0<List<EditorialElement>>> mInternalGroupingsObs;
    private final MutableLiveData<C7739o0> mInternalPageIdResult;

    /* JADX INFO: renamed from: mInternalRecentsLiveResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mInternalRecentsLiveResult;

    /* JADX INFO: renamed from: mMediaApi$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mMediaApi;
    private final Map<String, C15600z0<Long, StationEvent>> mMultiplyStationIdToShowsMap;

    /* JADX INFO: renamed from: mStateInterpreter$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mStateInterpreter;
    private Date nextLiveRadioUpdateTime;

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14231b extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioViewModel f49431a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14231b(RadioViewModel radioViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f49431a = radioViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = RadioViewModel.TAG;
            this.f49431a.getMInternalRecentsLiveResult().postValue(new C11590T0(EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio2.RadioViewModel$fetchRadioRecentlyPlayed$1", m24904f = "RadioViewModel.kt", m24905l = {C13449BR.isDownloading}, m24906m = "invokeSuspend")
    public static final class C14232c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49432a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f49433b;

        public C14232c(Continuation<? super C14232c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14232c c14232c = RadioViewModel.this.new C14232c(continuation);
            c14232c.f49433b = obj;
            return c14232c;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14232c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49432a;
            RadioViewModel radioViewModel = RadioViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f49433b;
                InterfaceC24474a mMediaApi = radioViewModel.getMMediaApi();
                this.f49433b = interfaceC4052G;
                this.f49432a = 1;
                obj = mMediaApi.mo30604d(C10086y.f36820a, this);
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
                Exception exc = new Exception("Null response for Radio recently played stations. Server response: " + (mediaApiResponse != null ? mediaApiResponse.getData() : null));
                String unused = RadioViewModel.TAG;
                exc.getMessage();
                radioViewModel.getMInternalRecentsLiveResult().postValue(new C11590T0(EnumC11592U0.FAIL, null, exc));
            } else {
                radioViewModel.getMInternalRecentsLiveResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, data, null));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14233d extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioViewModel f49435a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14233d(RadioViewModel radioViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f49435a = radioViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = RadioViewModel.TAG;
            this.f49435a.getPersonalGenreStationItemResult().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio2.RadioViewModel$getGenreStationId$1", m24904f = "RadioViewModel.kt", m24905l = {528}, m24906m = "invokeSuspend")
    public static final class C14234e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public HashMap f49436a;

        /* JADX INFO: renamed from: b */
        public int f49437b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f49438c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ RadioViewModel f49439d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14234e(String str, RadioViewModel radioViewModel, Continuation<? super C14234e> continuation) {
            super(2, continuation);
            this.f49438c = str;
            this.f49439d = radioViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14234e(this.f49438c, this.f49439d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14234e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            HashMap map;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49437b;
            RadioViewModel radioViewModel = this.f49439d;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Uri uri = Uri.parse(this.f49438c);
                HashMap map2 = new HashMap();
                for (String str : uri.getQueryParameterNames()) {
                    String strM2297c = C1364j.m2297c("filter[", str, "]");
                    if (uri.getQueryParameter(str) != null) {
                        String queryParameter = uri.getQueryParameter(str);
                        C19981l.m26522d(queryParameter);
                        map2.put(strM2297c, queryParameter);
                    }
                }
                map2.put("with", "broadcastStations");
                InterfaceC24474a mMediaApi = radioViewModel.getMMediaApi();
                this.f49436a = map2;
                this.f49437b = 1;
                obj = mMediaApi.mo30625n0(map2, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
                map = map2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = this.f49436a;
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14357Q(data);
            String unused = RadioViewModel.TAG;
            if (mediaApiResponse != null) {
                mediaApiResponse.getData();
            }
            Objects.toString(mediaEntity);
            Objects.toString(map);
            if (mediaEntity != null) {
                radioViewModel.getPersonalGenreStationItemResult().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, mediaEntity, null));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14235f extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioViewModel f49440a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14235f(RadioViewModel radioViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f49440a = radioViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = RadioViewModel.TAG;
            this.f49440a.getPersonalGenreStationItemResult().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio2.RadioViewModel$getPersonalStationItem$1", m24904f = "RadioViewModel.kt", m24905l = {498}, m24906m = "invokeSuspend")
    public static final class C14236g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49441a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f49442b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RadioViewModel f49443c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14236g(String str, RadioViewModel radioViewModel, Continuation<? super C14236g> continuation) {
            super(2, continuation);
            this.f49442b = str;
            this.f49443c = radioViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14236g(this.f49442b, this.f49443c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14236g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            MediaEntity mediaEntity;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49441a;
            RadioViewModel radioViewModel = this.f49443c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                HashMap map = new HashMap();
                String str = this.f49442b;
                map.put("filter[identity]", UtilsKt.m15594c(str) ? String.valueOf(Uri.parse(str).getLastPathSegment()) : "personal");
                InterfaceC24474a mMediaApi = radioViewModel.getMMediaApi();
                this.f49441a = 1;
                obj = mMediaApi.mo30571G("stations", map, this);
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
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(data)) != null) {
                String unused = RadioViewModel.TAG;
                mediaEntity.getId();
                mediaEntity.getTitle();
                radioViewModel.getPersonalGenreStationItemResult().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, mediaEntity, null));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14237h extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioViewModel f49444a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14237h(RadioViewModel radioViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f49444a = radioViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = RadioViewModel.TAG;
            boolean z10 = th2 instanceof SocketTimeoutException;
            RadioViewModel radioViewModel = this.f49444a;
            if (z10 || (th2.getCause() instanceof SocketTimeoutException)) {
                radioViewModel.getMInternalGroupingsLiveResult().postValue(new C11590T0(EnumC11592U0.FAIL_RETRY_SUGGESTED, null, th2));
                return;
            }
            if ((th2 instanceof NetworkErrorException) || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (th2.getCause() instanceof ConnectException)) {
                radioViewModel.getMInternalGroupingsLiveResult().postValue(new C11590T0(EnumC11592U0.NETWORK_FAIL, null, th2));
            } else {
                radioViewModel.getMInternalGroupingsLiveResult().postValue(new C11590T0(EnumC11592U0.FAIL, null, th2));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio2.RadioViewModel$loadRadioGroupings$1", m24904f = "RadioViewModel.kt", m24905l = {C13449BR.imageAspectRatio}, m24906m = "invokeSuspend")
    public static final class C14238i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public String f49445a;

        /* JADX INFO: renamed from: b */
        public int f49446b;

        public C14238i(Continuation<? super C14238i> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadioViewModel.this.new C14238i(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14238i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String str;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49446b;
            RadioViewModel radioViewModel = RadioViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                radioViewModel.getMStateInterpreter().getClass();
                C4777a.f15977a.getClass();
                String str2 = C4777a.m7054h() ? "subscriber" : "nonsubscriber";
                String unused = RadioViewModel.TAG;
                radioViewModel.getMStateInterpreter().getClass();
                C4777a.m7054h();
                InterfaceC24474a mMediaApi = radioViewModel.getMMediaApi();
                Map mapM14324s = C10056H.m14324s(new Pair("name", "radio"), new Pair("platform", "android"), new Pair(Grouping.Relationship.TABS, str2), new Pair("extend[stations]", "editorialArtwork"), new Pair("include[stations]", RadioStation.Relationship.EVENTS), new Pair("art[station-events:url]", "c"));
                this.f49445a = str2;
                this.f49446b = 1;
                Object objMo30615i0 = mMediaApi.mo30615i0(mapM14324s, this);
                if (objMo30615i0 == enumC18475a) {
                    return enumC18475a;
                }
                str = str2;
                obj = objMo30615i0;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str3 = this.f49445a;
                C8541r.m11034b(obj);
                str = str3;
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            C12439a.a aVar = C12439a.f44494a;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
            C14265z c14265z = new C14265z();
            MutableLiveData mInternalGroupingsLiveResult = radioViewModel.getMInternalGroupingsLiveResult();
            MutableLiveData mutableLiveData = radioViewModel.mInternalPageIdResult;
            aVar.getClass();
            C12439a.a.m16365a(mediaEntity, c14265z, mInternalGroupingsLiveResult, mutableLiveData, str, "Radio");
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14239j<T> implements Comparator {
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
            return C13017o.m16732g(lValueOf, Long.valueOf(time));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.mStateInterpreter = C8535l.m11031b(new C5799f(3));
        this.mMediaApi = C8535l.m11031b(new C0708p(5));
        this.mCipEligibleLiveData = C8535l.m11031b(new C5801g(3));
        this.mEpoxyBundle = C8535l.m11031b(new C5803h(4));
        this.mMultiplyStationIdToShowsMap = new LinkedHashMap();
        this.mInternalGroupingsObs = new InterfaceC9141K() { // from class: com.apple.android.music.radio2.y
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                RadioViewModel.mInternalGroupingsObs$lambda$4(this.f49555a, (C11590T0) obj);
            }
        };
        this.mInternalGroupingsLiveResult = C8535l.m11031b(new C0287J(this, 6));
        this.mInternalRecentsLiveResult = C8535l.m11031b(new C0288K(this, 4));
        this.mInternalBannerResult = C8535l.m11031b(new C1552h(4));
        this.mInternalPageIdResult = new MutableLiveData<>();
        this.mInternalGenreStationItemResult = new MutableLiveData<>();
        this.mCompDisposableDelegate = C8535l.m11031b(new C5795d(4));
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
                        if (((kind4 != null && Integer.parseInt(kind4) == 489) || ((kind2 = mediaEntity2.getKind()) != null && Integer.parseInt(kind2) == 383)) && (relationships = mediaEntity2.getRelationships()) != null && (relationship2 = relationships.get("contents")) != null && (entities2 = relationship2.getEntities()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(entities2)) != null && (relationships2 = mediaEntity.getRelationships()) != null && (relationship3 = relationships2.get(RadioStation.Relationship.EVENTS)) != null && (entities3 = relationship3.getEntities()) != null) {
                            populateShowsForStation(mediaEntity, entities3, this.mMultiplyStationIdToShowsMap);
                        }
                    }
                    return;
                }
            }
        }
    }

    private final AbstractC9138H<String> getMCipEligibleLiveData() {
        return (AbstractC9138H) this.mCipEligibleLiveData.getValue();
    }

    private final C0135a getMCompDisposable() {
        return this.mCompDisposableDelegate.getValue();
    }

    private final Bundle getMEpoxyBundle() {
        return (Bundle) this.mEpoxyBundle.getValue();
    }

    private final MutableLiveData<C11590T0<C5034a<C12174w0>>> getMInternalBannerResult() {
        return (MutableLiveData) this.mInternalBannerResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<C11590T0<List<EditorialElement>>> getMInternalGroupingsLiveResult() {
        return (MutableLiveData) this.mInternalGroupingsLiveResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<C11590T0<MediaEntity[]>> getMInternalRecentsLiveResult() {
        return (MutableLiveData) this.mInternalRecentsLiveResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC24474a getMMediaApi() {
        return (InterfaceC24474a) this.mMediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C11562Q0 getMStateInterpreter() {
        return (C11562Q0) this.mStateInterpreter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC9138H mCipEligibleLiveData_delegate$lambda$2() {
        C19418a1.f62237a.getClass();
        return C9180n.m12819b(C19418a1.m25760a(), null, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0135a mCompDisposableDelegate$lambda$10() {
        return new C0135a();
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
    public static final void mInternalGroupingsObs$lambda$4(RadioViewModel radioViewModel, C11590T0 groupingsResult) {
        C19981l.m26525g(groupingsResult, "groupingsResult");
        if (groupingsResult.f41890a == EnumC11592U0.SUCCESS) {
            radioViewModel.buildMultiplyRadioShowsMap((List) groupingsResult.f41892c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mInternalRecentsLiveResult_delegate$lambda$8(RadioViewModel radioViewModel) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        radioViewModel.fetchRadioRecentlyPlayed();
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC24474a mMediaApi_delegate$lambda$1() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C11562Q0 mStateInterpreter_delegate$lambda$0() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a();
        return new C11562Q0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x010e, code lost:
    
        if (((com.apple.android.music.utils.C15600z0.b) r5.getValue()).f52878a.equals(r10) != false) goto L97;
     */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void populateShowsForStation(MediaEntity station, MediaEntity[] eventsArray, Map<String, C15600z0<Long, StationEvent>> stationIdToShowsMap) {
        C15600z0<Long, StationEvent> c15600z0;
        Date endTime;
        Date startTime;
        Date endTime2;
        Date startTime2;
        if (eventsArray.length == 0) {
            return;
        }
        if (eventsArray.length > 1) {
            C20236f0.m26717H(eventsArray, new C14239j());
        }
        int length = eventsArray.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            } else if (eventsArray[i10] instanceof StationEvent) {
                break;
            } else {
                i10++;
            }
        }
        int length2 = eventsArray.length - 1;
        if (length2 < 0) {
            length2 = -1;
            break;
        }
        while (true) {
            int i11 = length2 - 1;
            if (eventsArray[length2] instanceof StationEvent) {
                break;
            }
            if (i11 < 0) {
                length2 = -1;
                break;
            }
            length2 = i11;
        }
        if (i10 == -1 || length2 == -1) {
            Objects.toString(C10075n.m14359S(eventsArray));
            return;
        }
        MediaEntity mediaEntity = eventsArray[i10];
        StationEvent stationEvent = mediaEntity instanceof StationEvent ? (StationEvent) mediaEntity : null;
        Long lValueOf = (stationEvent == null || (startTime2 = stationEvent.getStartTime()) == null) ? null : Long.valueOf(startTime2.getTime());
        MediaEntity mediaEntity2 = eventsArray[i10];
        StationEvent stationEvent2 = mediaEntity2 instanceof StationEvent ? (StationEvent) mediaEntity2 : null;
        Long lValueOf2 = (stationEvent2 == null || (endTime2 = stationEvent2.getEndTime()) == null) ? null : Long.valueOf(endTime2.getTime());
        MediaEntity mediaEntity3 = eventsArray[length2];
        StationEvent stationEvent3 = mediaEntity3 instanceof StationEvent ? (StationEvent) mediaEntity3 : null;
        Long lValueOf3 = (stationEvent3 == null || (startTime = stationEvent3.getStartTime()) == null) ? null : Long.valueOf(startTime.getTime());
        MediaEntity mediaEntity4 = eventsArray[length2];
        StationEvent stationEvent4 = mediaEntity4 instanceof StationEvent ? (StationEvent) mediaEntity4 : null;
        Long lValueOf4 = (stationEvent4 == null || (endTime = stationEvent4.getEndTime()) == null) ? null : Long.valueOf(endTime.getTime());
        if (lValueOf != null && lValueOf2 != null && lValueOf3 != null && lValueOf4 != null) {
            C15600z0<Long, StationEvent> c15600z1 = stationIdToShowsMap.get(station.getId());
            if (c15600z1 != null) {
                Map.Entry entryFirstEntry = c15600z1.f52877a.firstEntry();
                if (C19981l.m26521c(entryFirstEntry != null ? (Comparable) entryFirstEntry.getKey() : null, lValueOf) && ((C15600z0.b) entryFirstEntry.getValue()).f52878a.equals(lValueOf2) && (c15600z0 = stationIdToShowsMap.get(station.getId())) != null) {
                    Map.Entry entryLastEntry = c15600z0.f52877a.lastEntry();
                    if (C19981l.m26521c(entryLastEntry != null ? (Comparable) entryLastEntry.getKey() : null, lValueOf3)) {
                    }
                }
            }
            station.getTitle();
            C15600z0<Long, StationEvent> c15600z2 = new C15600z0<>();
            String id2 = station.getId();
            C19981l.m26522d(id2);
            stationIdToShowsMap.put(id2, c15600z2);
            for (MediaEntity mediaEntity5 : eventsArray) {
                if (mediaEntity5 instanceof StationEvent) {
                    StationEvent stationEvent5 = (StationEvent) mediaEntity5;
                    Date startTime3 = stationEvent5.getStartTime();
                    Date endTime3 = stationEvent5.getEndTime();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "h:mm a"));
                    if (startTime3 == null || endTime3 == null) {
                        station.getTitle();
                        stationEvent5.getTitle();
                        simpleDateFormat.format(startTime3);
                        simpleDateFormat.format(endTime3);
                    } else {
                        station.getId();
                        station.getTitle();
                        simpleDateFormat.format(startTime3);
                        simpleDateFormat.format(endTime3);
                        stationEvent5.getTitle();
                    }
                }
            }
            return;
        }
        if (lValueOf == null || lValueOf2 == null || lValueOf3 == null || lValueOf4 == null) {
            return;
        }
        station.getTitle();
    }

    private final void purgeSubscriptionUpsell() {
        C5034a<C12174w0> c5034a;
        C11590T0<C5034a<C12174w0>> value = getMInternalBannerResult().getValue();
        if (value == null || (c5034a = value.f41892c) == null || c5034a.getItemCount() <= 0 || c5034a.mo7344f(0) != 1112) {
            return;
        }
        getMInternalBannerResult().setValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refreshForBanner$lambda$26(RadioViewModel radioViewModel, InterfaceC9131C interfaceC9131C, String str) {
        if (C15564i.m19436s() != EnumC15595x.CIP_CHECK_IN_PROGRESS) {
            radioViewModel.getMCipEligibleLiveData().removeObservers(interfaceC9131C);
            radioViewModel.refreshForBanner(interfaceC9131C);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC0136b refreshForBanner$lambda$30(RadioViewModel radioViewModel) {
        C4755n.a aVar = C4755n.f15926a;
        C11590T0<C5034a<C12174w0>> value = radioViewModel.getMInternalBannerResult().getValue();
        C5034a<C12174w0> c5034a = value != null ? value.f41892c : null;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        aVar.getClass();
        C4755n.a.m7035a(c5034a, contextM15193a);
        C0139e c0139eM7037d = C4755n.a.m7037d(C14262w.f49528U, radioViewModel.getMInternalBannerResult());
        radioViewModel.getMCompDisposable().mo316c(c0139eM7037d);
        return c0139eM7037d;
    }

    public final void fetchRadioRecentlyPlayed() {
        getMStateInterpreter().getClass();
        C4777a.f15977a.getClass();
        if (!C4777a.m7054h()) {
            getMStateInterpreter().getClass();
            C4777a.m7054h();
        } else {
            C14231b c14231b = new C14231b(this);
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14231b), null, new C14232c(null), 2);
        }
    }

    public final AbstractC9138H<C11590T0<C5034a<C12174w0>>> getBannerLiveResult() {
        return getMInternalBannerResult();
    }

    public final StationEvent getCurrentlyPlayingShow(String stationId) {
        if (stationId == null) {
            return null;
        }
        new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "h:mm a")).format(new Date());
        C15600z0<Long, StationEvent> c15600z0 = this.mMultiplyStationIdToShowsMap.get(stationId);
        if (c15600z0 != null) {
            return c15600z0.m19499a(Long.valueOf(System.currentTimeMillis()));
        }
        return null;
    }

    public final void getGenreStationId(String genreStationUrl) {
        C14233d c14233d = new C14233d(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14233d), null, new C14234e(genreStationUrl, this, null), 2);
    }

    public final String getMediaApiDefaultDomain() {
        return getMMediaApi().mo30597Z();
    }

    public final Date getNextLiveRadioUpdateTime() {
        return this.nextLiveRadioUpdateTime;
    }

    public final AbstractC9138H<C7739o0> getPageIdResult() {
        return this.mInternalPageIdResult;
    }

    public final MutableLiveData<C11590T0<MediaEntity>> getPersonalGenreStationItemResult() {
        return this.mInternalGenreStationItemResult;
    }

    public final void getPersonalStationItem(String url) {
        C14235f c14235f = new C14235f(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14235f), null, new C14236g(url, this, null), 2);
    }

    public final AbstractC9138H<C11590T0<List<EditorialElement>>> getRadioGroupingsLiveResult() {
        return getMInternalGroupingsLiveResult();
    }

    public final AbstractC9138H<C11590T0<MediaEntity[]>> getRadioRecentsLiveResult() {
        return getMInternalRecentsLiveResult();
    }

    public final ArrayList<? extends RadioShow> getUpcomingShows(String stationId) {
        C15600z0<Long, StationEvent> c15600z0;
        if (stationId == null || (c15600z0 = this.mMultiplyStationIdToShowsMap.get(stationId)) == null) {
            return null;
        }
        TreeMap<B, C15600z0.b<B, StationEvent>> treeMap = c15600z0.f52877a;
        ArrayList<? extends RadioShow> arrayList = new ArrayList<>(treeMap.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        Set<Map.Entry> setEntrySet = treeMap.entrySet();
        C19981l.m26524f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            if (arrayList.size() >= 12) {
                break;
            }
            if (((Number) entry.getKey()).longValue() > jCurrentTimeMillis || ((Number) ((C15600z0.b) entry.getValue()).f52878a).longValue() >= jCurrentTimeMillis) {
                CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default((MediaEntity) ((C15600z0.b) entry.getValue()).f52879b, null, 1, null);
                RadioShow radioShow = collectionItemView$default instanceof RadioShow ? (RadioShow) collectionItemView$default : null;
                if (radioShow != null) {
                    arrayList.add(radioShow);
                    radioShow.setId(stationId);
                }
            }
        }
        return arrayList;
    }

    public final AbstractC9138H<C11590T0<List<EditorialElement>>> loadRadioGroupings() {
        C14237h c14237h = new C14237h(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14237h), null, new C14238i(null), 2);
        return getRadioGroupingsLiveResult();
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        getRadioGroupingsLiveResult().removeObserver(this.mInternalGroupingsObs);
        if (this.mCompDisposableDelegate.isInitialized()) {
            getMCompDisposable().m317d();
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
    public final void refreshForBanner(InterfaceC9131C owner) {
        C11590T0<C5034a<C12174w0>> value;
        C5034a<C12174w0> c5034a;
        C19981l.m26525g(owner, "owner");
        if (C15564i.m19436s() == EnumC15595x.CIP_CHECK_IN_PROGRESS) {
            getMCipEligibleLiveData().observe(owner, new RadioViewModel$sam$androidx_lifecycle_Observer$0(new C11841e0(this, 2, owner)));
            return;
        }
        Object[] objArr = C15564i.m19436s() == EnumC15595x.NOT_CIP_ELIGIBLE;
        Boolean boolValueOf = null;
        boolValueOf = null;
        if (getMStateInterpreter().m15838a()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7055i() && !C4777a.m7056j()) {
                if (objArr != false) {
                    value = getMInternalBannerResult().getValue();
                    if (value != null && (c5034a = value.f41892c) != null) {
                        boolValueOf = Boolean.valueOf(c5034a.getItemCount() <= 0 && c5034a.mo7344f(0) == 1112);
                    }
                    if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                        return;
                    }
                    C4755n.a aVar = C4755n.f15926a;
                    BannerTargetLocation bannerTargetLocation = C14262w.f49528U;
                    MutableLiveData<C11590T0<C5034a<C12174w0>>> mInternalBannerResult = getMInternalBannerResult();
                    aVar.getClass();
                    getMCompDisposable().mo316c(C4755n.a.m7037d(bannerTargetLocation, mInternalBannerResult));
                    return;
                }
            }
        } else if (objArr != false) {
            value = getMInternalBannerResult().getValue();
            if (value != null) {
                boolValueOf = Boolean.valueOf(c5034a.getItemCount() <= 0 && c5034a.mo7344f(0) == 1112);
            }
            if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                C4755n.a aVar2 = C4755n.f15926a;
                BannerTargetLocation bannerTargetLocation2 = C14262w.f49528U;
                MutableLiveData<C11590T0<C5034a<C12174w0>>> mInternalBannerResult2 = getMInternalBannerResult();
                aVar2.getClass();
                getMCompDisposable().mo316c(C4755n.a.m7037d(bannerTargetLocation2, mInternalBannerResult2));
                return;
            }
            return;
        }
        purgeSubscriptionUpsell();
        C0099e c0099e = new C0099e(this, 7);
        C4755n.a aVar3 = C4755n.f15926a;
        BannerTargetLocation bannerTargetLocation3 = C14262w.f49528U;
        C11590T0<C5034a<C12174w0>> value2 = getMInternalBannerResult().getValue();
        C5034a<C12174w0> c5034a2 = value2 != null ? value2.f41892c : null;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        aVar3.getClass();
        C4755n.a.m7036c(bannerTargetLocation3, c5034a2, c0099e, owner, contextM15193a);
    }

    public final void setNextLiveRadioUpdateTime(Date date) {
        this.nextLiveRadioUpdateTime = date;
    }
}
