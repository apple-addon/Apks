package com.apple.android.music.connect.activity;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.QueryContextRequestBody;
import com.apple.android.music.mediaapi.models.ReportAConcernRequestBody;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.QueryContext;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.social.ReportConcernResponse;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.C15483B0;
import com.apple.android.music.utils.C15506L0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsfacade.MetricsClientId;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.messaging.Constants;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p067D1.C0767v;
import p089E1.C0953M;
import p118F9.C1364j;
import p128Fj.C1465n;
import p149Gj.C1708A;
import p150H.C1787a;
import p264Mb.C3679b;
import p279N5.C3865U;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p349Qd.C4787b;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p660gk.C18810e;
import p660gk.C18823r;
import p660gk.C18830y;
import p660gk.C18831z;
import p748l8.C20134b;
import p748l8.C20135c;
import p748l8.EnumC20133a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\nJ9\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010!\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001f\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R/\u0010>\u001a\u0004\u0018\u00010\u000f2\b\u00108\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\u0012R\u001d\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0?8F¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020.0?8F¢\u0006\u0006\u001a\u0004\bC\u0010A¨\u0006G"}, m26487d2 = {"Lcom/apple/android/music/connect/activity/ReportConcernViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Ll8/c;", "params", "", "postConcernMediaApi", "(Ll8/c;)V", "Lgk/z;", "buildConcernForm", "(Lgk/z;Ll8/c;)V", "postConcernMZStoreElements", "", "id", "notifyConcernSelected", "(Ljava/lang/String;)V", "Ll8/a;", "concernItemType", "requestConcernsFromBag", "(Ll8/a;)V", "postConcern", "kind", "reason", "comments", ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "postConcernForSongCredits", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/apple/android/music/model/QueryContext;", "queryContext", "postConcernForQueryContext", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/QueryContext;)V", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "_responseLiveData", "Landroidx/lifecycle/MutableLiveData;", "Ll8/b;", "liveConcernBagResponse", "LQj/j0;", "selectedConcernState", "LQj/j0;", "LQj/x0;", "selectedConcernFlow", "LQj/x0;", "getSelectedConcernFlow", "()LQj/x0;", "<set-?>", "concernComments$delegate", "Lz0/t0;", "getConcernComments", "()Ljava/lang/String;", "setConcernComments", "concernComments", "Landroidx/lifecycle/H;", "getResponseLiveData", "()Landroidx/lifecycle/H;", "responseLiveData", "getConcernBagResponseLiveResult", "concernBagResponseLiveResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReportConcernViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    public static final String BUNDLE_KEY_CONCERN_TYPE = "concern_type";
    public static final String BUNDLE_KEY_ID = "connect_post_id";
    public static final String BUNDLE_KEY_POST_COMMENT_ID = "connect_post_comment_id";
    public static final String BUNDLE_KEY_POST_TARGET_AUC_TYPE = "connect_post_target_auc_type";
    public static final String BUNDLE_KEY_POST_TARGET_ID = "connect_post_target_id";
    public static final String BUNDLE_KEY_POST_TARGET_TYPE = "connect_post_target_type";
    public static final String RAC_REQUEST_PARAM_REVISION_ID = "revisionID";
    public static final String RAC_REQUEST_PARAM_SESSION_ID = "sessionID";
    public static final String REQUEST_PARAM_CREDITS_ARTIST_ID = "artistId";
    public static final String REQUEST_PARAM_CREDITS_SONG_ID = "songId";
    private static final String REQUEST_PARAM_DEVICE_ID = "deviceId";
    private static final String REQUEST_PARAM_ITEM_ID = "concernItemId";
    private static final String REQUEST_PARAM_LANG_TAG = "languageTag";
    public static final String REQUEST_PARAM_LINE_ID = "lyricsLineId";
    private static final String REQUEST_PARAM_LYRICS_TRANSLATION_LOCALE = "lyricsTranslationLocale";
    public static final String REQUEST_PARAM_LYRICS_VER = "lyricsVersion";
    private static final String REQUEST_PARAM_VA_MODEL_VER = "vocalAttenuationModelVersion";
    private static final String TAG = "ReportConcernViewModel";
    private final MutableLiveData<C11590T0<MediaApiResponse>> _responseLiveData;

    /* JADX INFO: renamed from: concernComments$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 concernComments;
    private final MutableLiveData<C20134b> liveConcernBagResponse;

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mediaApi;
    private final InterfaceC4899x0<String> selectedConcernFlow;
    private final InterfaceC4871j0<String> selectedConcernState;

    /* JADX INFO: renamed from: com.apple.android.music.connect.activity.ReportConcernViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12281b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44117a;

        static {
            int[] iArr = new int[EnumC20133a.values().length];
            try {
                iArr[EnumC20133a.CONCERN_TYPE_SHARED_PLAYLIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC20133a.CONCERN_TYPE_PROFILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC20133a.CONCERN_TYPE_LYRICS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC20133a.CONCERN_TYPE_CREDITS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC20133a.CONCERN_TYPE_CREDIT_ARTIST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC20133a.CONCERN_TYPE_QUERY_CONTEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC20133a.CONCERN_TYPE_PLAYLIST_EDIT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f44117a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.activity.ReportConcernViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernForQueryContext$1", m24904f = "ReportConcernViewModel.kt", m24905l = {C13449BR.textColor}, m24906m = "invokeSuspend")
    public static final class C12282c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44118a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f44120c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12282c(String str, Continuation<? super C12282c> continuation) {
            super(2, continuation);
            this.f44120c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReportConcernViewModel.this.new C12282c(this.f44120c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12282c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Integer httpStatusCode;
            Integer httpStatusCode2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44118a;
            ReportConcernViewModel reportConcernViewModel = ReportConcernViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mediaApi = reportConcernViewModel.getMediaApi();
                this.f44118a = 1;
                obj = mediaApi.mo30585N(this.f44120c, this);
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
            ExtensionsKt.m19318x(reportConcernViewModel._responseLiveData, new C11590T0(((mediaApiResponse == null || (httpStatusCode2 = mediaApiResponse.getHttpStatusCode()) == null || httpStatusCode2.intValue() != 202) && (mediaApiResponse == null || (httpStatusCode = mediaApiResponse.getHttpStatusCode()) == null || httpStatusCode.intValue() != 200)) ? EnumC11592U0.FAIL : EnumC11592U0.SUCCESS, mediaApiResponse, null));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.activity.ReportConcernViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernForSongCredits$1", m24904f = "ReportConcernViewModel.kt", m24905l = {C13449BR.softKeyboardHeight}, m24906m = "invokeSuspend")
    public static final class C12283d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44121a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f44123c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12283d(String str, Continuation<? super C12283d> continuation) {
            super(2, continuation);
            this.f44123c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReportConcernViewModel.this.new C12283d(this.f44123c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12283d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Integer httpStatusCode;
            Integer httpStatusCode2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44121a;
            ReportConcernViewModel reportConcernViewModel = ReportConcernViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mediaApi = reportConcernViewModel.getMediaApi();
                this.f44121a = 1;
                obj = mediaApi.mo30585N(this.f44123c, this);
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
            ExtensionsKt.m19318x(reportConcernViewModel._responseLiveData, new C11590T0(((mediaApiResponse == null || (httpStatusCode2 = mediaApiResponse.getHttpStatusCode()) == null || httpStatusCode2.intValue() != 202) && (mediaApiResponse == null || (httpStatusCode = mediaApiResponse.getHttpStatusCode()) == null || httpStatusCode.intValue() != 200)) ? EnumC11592U0.FAIL : EnumC11592U0.SUCCESS, mediaApiResponse, null));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.activity.ReportConcernViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12284e extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ReportConcernViewModel f44124a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C12284e(ReportConcernViewModel reportConcernViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f44124a = reportConcernViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ReportConcernViewModel.TAG;
            ExtensionsKt.m19318x(this.f44124a._responseLiveData, new C11590T0(EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.activity.ReportConcernViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernMZStoreElements$1", m24904f = "ReportConcernViewModel.kt", m24905l = {C13449BR.secondarySubtitle}, m24906m = "invokeSuspend")
    public static final class C12285f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44125a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f44126b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C20135c f44127c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ReportConcernViewModel f44128d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f44129e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12285f(String str, C20135c c20135c, ReportConcernViewModel reportConcernViewModel, String str2, Continuation<? super C12285f> continuation) {
            super(2, continuation);
            this.f44126b = str;
            this.f44127c = c20135c;
            this.f44128d = reportConcernViewModel;
            this.f44129e = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12285f(this.f44126b, this.f44127c, this.f44128d, this.f44129e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12285f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44125a;
            ReportConcernViewModel reportConcernViewModel = this.f44128d;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C0767v.m1394e();
                C20135c c20135c = this.f44127c;
                String str = c20135c.f65065b;
                String str2 = str == null ? "" : str;
                String strM26667a = c20135c.f65064a.m26667a();
                String value = reportConcernViewModel.getSelectedConcernFlow().getValue();
                String concernComments = reportConcernViewModel.getConcernComments();
                String string = concernComments != null ? C1708A.m2880k0(concernComments).toString() : null;
                String str3 = this.f44129e;
                String str4 = str3 == null ? "" : str3;
                this.f44125a = 1;
                obj = C3679b.m5703a(this.f44126b, str2, strM26667a, value, string, str4, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            ExtensionsKt.m19318x(reportConcernViewModel._responseLiveData, new C11590T0(((ReportConcernResponse) obj).isSuccess() ? EnumC11592U0.SUCCESS : EnumC11592U0.FAIL, null, null));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.activity.ReportConcernViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernMediaApi$1", m24904f = "ReportConcernViewModel.kt", m24905l = {C13449BR.monthTextColor}, m24906m = "invokeSuspend")
    public static final class C12286g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44130a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C18830y f44132c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12286g(C18830y c18830y, Continuation<? super C12286g> continuation) {
            super(2, continuation);
            this.f44132c = c18830y;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReportConcernViewModel.this.new C12286g(this.f44132c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12286g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Integer httpStatusCode;
            Integer httpStatusCode2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44130a;
            ReportConcernViewModel reportConcernViewModel = ReportConcernViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mediaApi = reportConcernViewModel.getMediaApi();
                String string = this.f44132c.toString();
                this.f44130a = 1;
                obj = mediaApi.mo30585N(string, this);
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
            ExtensionsKt.m19318x(reportConcernViewModel._responseLiveData, new C11590T0(((mediaApiResponse == null || (httpStatusCode2 = mediaApiResponse.getHttpStatusCode()) == null || httpStatusCode2.intValue() != 202) && (mediaApiResponse == null || (httpStatusCode = mediaApiResponse.getHttpStatusCode()) == null || httpStatusCode.intValue() != 200)) ? EnumC11592U0.FAIL : EnumC11592U0.SUCCESS, mediaApiResponse, null));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportConcernViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.mediaApi = C8535l.m11031b(new C3865U(4));
        this._responseLiveData = new MutableLiveData<>();
        this.liveConcernBagResponse = new MutableLiveData<>();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this.selectedConcernState = c4901y0M7132a;
        this.selectedConcernFlow = C12947Q0.m16676f(c4901y0M7132a);
        this.concernComments = C0558f.m1093h(null);
    }

    private final void buildConcernForm(C18831z c18831z, C20135c c20135c) {
        int i10 = C12281b.f44117a[c20135c.f65064a.ordinal()];
        if (i10 != 3) {
            if (i10 == 7) {
                C0953M.m1676q(c18831z, RAC_REQUEST_PARAM_SESSION_ID, c20135c.f65076m);
                C0953M.m1676q(c18831z, RAC_REQUEST_PARAM_REVISION_ID, c20135c.f65077n);
                return;
            } else {
                throw new IllegalArgumentException("Concern type (" + c20135c.f65064a + ") not yet supported for MediaApi Concerns endpoint (POST /v1/catalog/us/concerns)");
            }
        }
        C0953M.m1676q(c18831z, REQUEST_PARAM_LANG_TAG, C0767v.m1394e().m26792d().storeFrontLanguageOrDefault());
        C0953M.m1676q(c18831z, REQUEST_PARAM_LYRICS_VER, c20135c.f65069f);
        C0953M.m1676q(c18831z, REQUEST_PARAM_LINE_ID, c20135c.f65070g);
        String cachedId = MetricsClientId.INSTANCE.getCachedId();
        if (cachedId == null) {
            cachedId = UUID.randomUUID().toString();
            C19981l.m26524f(cachedId, "toString(...)");
        }
        C0953M.m1676q(c18831z, REQUEST_PARAM_DEVICE_ID, cachedId);
        C0953M.m1676q(c18831z, REQUEST_PARAM_LYRICS_TRANSLATION_LOCALE, c20135c.f65071h);
        if (C4787b.m7063g().m19185b() != null) {
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC24474a getMediaApi() {
        return (InterfaceC24474a) this.mediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC24474a mediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    private final void postConcernMZStoreElements(C20135c params) {
        String str;
        C20134b value = getConcernBagResponseLiveResult().getValue();
        if (value == null || (str = value.f65060a) == null) {
            throw new IllegalStateException("ReportConcernUrl not found in the bag. Check requestConcernsFromBag() for errors.");
        }
        int i10 = C12281b.f44117a[params.f65064a.ordinal()];
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException("Concern type unrecognized: " + params.f65064a + "    postConcernMediaApi() should have been used instead?");
        }
        C12284e c12284e = new C12284e(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c12284e), null, new C12285f(str, params, this, params.f65065b, null), 2);
    }

    private final void postConcernMediaApi(C20135c params) {
        C18831z c18831z = new C18831z();
        C18810e c18810e = new C18810e();
        postConcernMediaApi$lambda$12$lambda$9(this, params, c18810e);
        c18831z.m25080b(c18810e.m25056b(), "contents");
        C18831z c18831z2 = new C18831z();
        postConcernMediaApi$lambda$12$lambda$10(params, this, c18831z2);
        c18831z.m25080b(c18831z2.m25079a(), "concern");
        C18831z c18831z3 = new C18831z();
        postConcernMediaApi$lambda$12$lambda$11(this, params, c18831z3);
        c18831z.m25080b(c18831z3.m25079a(), "form");
        C18830y c18830yM25079a = c18831z.m25079a();
        c18830yM25079a.toString();
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12286g(c18830yM25079a, null), 3);
    }

    private static final Unit postConcernMediaApi$lambda$12$lambda$10(C20135c c20135c, ReportConcernViewModel reportConcernViewModel, C18831z putJsonObject) {
        C19981l.m26525g(putJsonObject, "$this$putJsonObject");
        String lowerCase = c20135c.f65064a.m26667a().toLowerCase(Locale.ROOT);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        C0953M.m1676q(putJsonObject, "kind", lowerCase);
        C0953M.m1676q(putJsonObject, "reason", reportConcernViewModel.selectedConcernFlow.getValue());
        String concernComments = reportConcernViewModel.getConcernComments();
        if (concernComments == null) {
            concernComments = "";
        }
        C0953M.m1676q(putJsonObject, "comments", concernComments);
        return Unit.f64582a;
    }

    private static final Unit postConcernMediaApi$lambda$12$lambda$11(ReportConcernViewModel reportConcernViewModel, C20135c c20135c, C18831z putJsonObject) {
        C19981l.m26525g(putJsonObject, "$this$putJsonObject");
        reportConcernViewModel.buildConcernForm(putJsonObject, c20135c);
        return Unit.f64582a;
    }

    private static final Unit postConcernMediaApi$lambda$12$lambda$9(ReportConcernViewModel reportConcernViewModel, C20135c c20135c, C18810e putJsonArray) {
        C19981l.m26525g(putJsonArray, "$this$putJsonArray");
        C18831z c18831z = new C18831z();
        postConcernMediaApi$lambda$12$lambda$9$lambda$8(reportConcernViewModel, c20135c, c18831z);
        putJsonArray.m25055a(c18831z.m25079a());
        return Unit.f64582a;
    }

    private static final Unit postConcernMediaApi$lambda$12$lambda$9$lambda$8(ReportConcernViewModel reportConcernViewModel, C20135c c20135c, C18831z addJsonObject) {
        C19981l.m26525g(addJsonObject, "$this$addJsonObject");
        C0953M.m1676q(addJsonObject, "type", C15506L0.m19367b(reportConcernViewModel.getApplication().getApplicationContext(), c20135c.f65068e));
        C0953M.m1676q(addJsonObject, "id", c20135c.f65065b);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit requestConcernsFromBag$lambda$1(String str, ReportConcernViewModel reportConcernViewModel, int i10, C19964F c19964f, BagConfig bagConfig) {
        C19981l.m26525g(bagConfig, "bagConfig");
        String reportConcernUrl = bagConfig.getReportConcernUrl();
        List<Map<String, Object>> reportConcernCategories = bagConfig.getReportConcernCategories(str);
        List<Map<String, Object>> list = reportConcernCategories;
        if (list == null || list.isEmpty()) {
            ExtensionsKt.m19318x(reportConcernViewModel._responseLiveData, new C11590T0(EnumC11592U0.NONE, null, null));
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Map<String, Object> map = reportConcernCategories.get(i11);
                Object obj = map.get("id");
                String string = obj != null ? obj.toString() : null;
                Object obj2 = map.get(Constants.ScionAnalytics.PARAM_LABEL);
                String string2 = obj2 != null ? obj2.toString() : null;
                if (string != null && string2 != null) {
                    linkedHashMap.put(string, string2);
                }
            }
            ExtensionsKt.m19318x(reportConcernViewModel.liveConcernBagResponse, new C20134b(reportConcernUrl, i10, (Integer) c19964f.f64587a, linkedHashMap));
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestConcernsFromBag$lambda$5$lambda$3(InterfaceC21233l interfaceC21233l, BagConfig config) {
        C19981l.m26525g(config, "config");
        interfaceC21233l.invoke(config);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestConcernsFromBag$lambda$5$lambda$4(ReportConcernViewModel reportConcernViewModel, Throwable ex, InterfaceC4052G lifecycleScope) {
        C19981l.m26525g(ex, "ex");
        C19981l.m26525g(lifecycleScope, "lifecycleScope");
        ExtensionsKt.m19318x(reportConcernViewModel._responseLiveData, new C11590T0(EnumC11592U0.NONE, null, ex));
        return Unit.f64582a;
    }

    public final AbstractC9138H<C20134b> getConcernBagResponseLiveResult() {
        return this.liveConcernBagResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getConcernComments() {
        return (String) this.concernComments.getValue();
    }

    public final AbstractC9138H<C11590T0<MediaApiResponse>> getResponseLiveData() {
        return this._responseLiveData;
    }

    public final InterfaceC4899x0<String> getSelectedConcernFlow() {
        return this.selectedConcernFlow;
    }

    public final void notifyConcernSelected(String id2) {
        this.selectedConcernState.setValue(id2);
    }

    public final void postConcern(C20135c params) {
        C19981l.m26525g(params, "params");
        ExtensionsKt.m19318x(this._responseLiveData, new C11590T0(EnumC11592U0.LOADING, null, null));
        int i10 = C12281b.f44117a[params.f65064a.ordinal()];
        if (i10 != 3) {
            if (i10 == 4 || i10 == 5) {
                String value = this.selectedConcernFlow.getValue();
                String str = value == null ? "" : value;
                String concernComments = getConcernComments();
                postConcernForSongCredits(Relationship.CREDITS_RELATIONSHIP_KEY, str, concernComments == null ? "" : concernComments, params.f65073j, params.f65074k);
                return;
            }
            if (i10 == 6) {
                QueryContext queryContext = params.f65075l;
                if (queryContext == null) {
                    throw new IllegalStateException(C1364j.m2297c("Mandatory (intent_key_report_a_concern_item) argument missing from arguments passed into ", ReportConcernFragment.class.getSimpleName(), "!"));
                }
                String value2 = this.selectedConcernFlow.getValue();
                if (value2 == null) {
                    value2 = "";
                }
                String concernComments2 = getConcernComments();
                postConcernForQueryContext("query-context", value2, concernComments2 != null ? concernComments2 : "", queryContext);
                return;
            }
            if (i10 != 7) {
                postConcernMZStoreElements(params);
                return;
            }
        }
        postConcernMediaApi(params);
    }

    public final void postConcernForQueryContext(String kind, String reason, String comments, QueryContext queryContext) {
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(reason, "reason");
        C19981l.m26525g(comments, "comments");
        C19981l.m26525g(queryContext, "queryContext");
        C18823r c18823r = C15483B0.f52437a;
        QueryContextRequestBody queryContextRequestBody = new QueryContextRequestBody(kind, reason, comments, queryContext);
        c18823r.getClass();
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12282c(c18823r.m25053d(QueryContextRequestBody.INSTANCE.serializer(), queryContextRequestBody), null), 3);
    }

    public final void postConcernForSongCredits(String kind, String reason, String comments, String songId, String artistId) {
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(reason, "reason");
        C19981l.m26525g(comments, "comments");
        C18823r c18823r = C15483B0.f52437a;
        ReportAConcernRequestBody reportAConcernRequestBody = new ReportAConcernRequestBody(kind, reason, comments, songId, artistId);
        c18823r.getClass();
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12283d(c18823r.m25053d(ReportAConcernRequestBody.INSTANCE.serializer(), reportAConcernRequestBody), null), 3);
    }

    /* JADX WARN: Type inference failed for: r11v13, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r11v6, types: [T, java.lang.Integer] */
    public final void requestConcernsFromBag(EnumC20133a concernItemType) {
        final String str;
        final C19964F c19964f = new C19964F();
        int i10 = concernItemType == null ? -1 : C12281b.f44117a[concernItemType.ordinal()];
        final int i11 = R.string.report_concern_activity_title;
        switch (i10) {
            case 1:
                str = "reasonsForSharedPlaylist";
                break;
            case 2:
                str = "reasonsForSocialProfile";
                break;
            case 3:
                i11 = R.string.report_concern_activity_title_lyrics;
                str = "reasonsForLyrics";
                break;
            case 4:
                str = "reasonForCreditsOnSongCTA";
                break;
            case 5:
                str = "reasonForCreditsOnArtistCTA";
                break;
            case 6:
                c19964f.f64587a = Integer.valueOf(R.string.report_concern_more_additional_details_hint);
                str = "reasonsForQueryContext";
                break;
            case 7:
                c19964f.f64587a = Integer.valueOf(R.string.report_concern_more_additional_details_hint);
                str = "reasonsForIntelligentPlaylistEdit";
                break;
            default:
                throw new IllegalArgumentException("concernItemType not recognized: " + concernItemType + "!");
        }
        InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: com.apple.android.music.connect.activity.a
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                return ReportConcernViewModel.requestConcernsFromBag$lambda$1(str, this, i11, c19964f, (BagConfig) obj);
            }
        };
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b != null) {
            interfaceC21233l.invoke(bagConfigM3016b);
        } else {
            ConfigurationStore.awaitBagConfigWithTimeout$default(C0767v.m1394e().m26792d(), C9161c0.m12808a(this), new C1465n(interfaceC21233l, 5), new C12290b(this, 0), 0L, 8, null);
        }
    }

    public final void setConcernComments(String str) {
        this.concernComments.setValue(str);
    }
}
