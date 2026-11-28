package com.apple.android.music.connect.activity;

import D1.v;
import E1.M;
import F9.j;
import Fj.n;
import Gj.A;
import H.C1151a;
import N5.U;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.R;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.QueryContextRequestBody;
import com.apple.android.music.mediaapi.models.ReportAConcernRequestBody;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.QueryContext;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.social.ReportConcernResponse;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.B0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.L0;
import com.apple.mediaservices.amsfacade.MetricsClientId;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.messaging.Constants;
import gk.y;
import gk.z;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.k;
import p020ai.r;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\nJ9\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010!\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001f\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R/\u0010>\u001a\u0004\u0018\u00010\u000f2\b\u00108\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\u0012R\u001d\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0?8F¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020.0?8F¢\u0006\u0006\u001a\u0004\bC\u0010A¨\u0006G"}, d2 = {"Lcom/apple/android/music/connect/activity/ReportConcernViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Ll8/c;", "params", "", "postConcernMediaApi", "(Ll8/c;)V", "Lgk/z;", "buildConcernForm", "(Lgk/z;Ll8/c;)V", "postConcernMZStoreElements", "", "id", "notifyConcernSelected", "(Ljava/lang/String;)V", "Ll8/a;", "concernItemType", "requestConcernsFromBag", "(Ll8/a;)V", "postConcern", "kind", "reason", "comments", ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "postConcernForSongCredits", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/apple/android/music/model/QueryContext;", "queryContext", "postConcernForQueryContext", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/QueryContext;)V", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "_responseLiveData", "Landroidx/lifecycle/MutableLiveData;", "Ll8/b;", "liveConcernBagResponse", "LQj/j0;", "selectedConcernState", "LQj/j0;", "LQj/x0;", "selectedConcernFlow", "LQj/x0;", "getSelectedConcernFlow", "()LQj/x0;", "<set-?>", "concernComments$delegate", "Lz0/t0;", "getConcernComments", "()Ljava/lang/String;", "setConcernComments", "concernComments", "Landroidx/lifecycle/H;", "getResponseLiveData", "()Landroidx/lifecycle/H;", "responseLiveData", "getConcernBagResponseLiveResult", "concernBagResponseLiveResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    private final MutableLiveData<T0<MediaApiResponse>> _responseLiveData;

    /* JADX INFO: renamed from: concernComments$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 concernComments;
    private final MutableLiveData<p240l8.b> liveConcernBagResponse;

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final k mediaApi;
    private final x0<String> selectedConcernFlow;
    private final j0<String> selectedConcernState;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42909a;

        static {
            int[] iArr = new int[p240l8.a.values().length];
            try {
                iArr[p240l8.a.CONCERN_TYPE_SHARED_PLAYLIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p240l8.a.CONCERN_TYPE_PROFILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p240l8.a.CONCERN_TYPE_LYRICS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p240l8.a.CONCERN_TYPE_CREDITS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p240l8.a.CONCERN_TYPE_CREDIT_ARTIST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p240l8.a.CONCERN_TYPE_QUERY_CONTEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p240l8.a.CONCERN_TYPE_PLAYLIST_EDIT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f42909a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernForQueryContext$1", f = "ReportConcernViewModel.kt", l = {BR.textColor}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42910a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f42912c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f42912c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReportConcernViewModel.this.new c(this.f42912c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Integer httpStatusCode;
            Integer httpStatusCode2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42910a;
            ReportConcernViewModel reportConcernViewModel = ReportConcernViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC6589a mediaApi = reportConcernViewModel.getMediaApi();
                this.f42910a = 1;
                obj = mediaApi.N(this.f42912c, this);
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
            ExtensionsKt.x(reportConcernViewModel._responseLiveData, new T0(((mediaApiResponse == null || (httpStatusCode2 = mediaApiResponse.getHttpStatusCode()) == null || httpStatusCode2.intValue() != 202) && (mediaApiResponse == null || (httpStatusCode = mediaApiResponse.getHttpStatusCode()) == null || httpStatusCode.intValue() != 200)) ? U0.FAIL : U0.SUCCESS, mediaApiResponse, null));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernForSongCredits$1", f = "ReportConcernViewModel.kt", l = {BR.softKeyboardHeight}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42913a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f42915c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f42915c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReportConcernViewModel.this.new d(this.f42915c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Integer httpStatusCode;
            Integer httpStatusCode2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42913a;
            ReportConcernViewModel reportConcernViewModel = ReportConcernViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC6589a mediaApi = reportConcernViewModel.getMediaApi();
                this.f42913a = 1;
                obj = mediaApi.N(this.f42915c, this);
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
            ExtensionsKt.x(reportConcernViewModel._responseLiveData, new T0(((mediaApiResponse == null || (httpStatusCode2 = mediaApiResponse.getHttpStatusCode()) == null || httpStatusCode2.intValue() != 202) && (mediaApiResponse == null || (httpStatusCode = mediaApiResponse.getHttpStatusCode()) == null || httpStatusCode.intValue() != 200)) ? U0.FAIL : U0.SUCCESS, mediaApiResponse, null));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ReportConcernViewModel f42916a;

        /* JADX WARN: Illegal instructions before constructor call */
        public e(ReportConcernViewModel reportConcernViewModel) {
            D.a aVar = D.a.f13561a;
            this.f42916a = reportConcernViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ReportConcernViewModel.TAG;
            ExtensionsKt.x(this.f42916a._responseLiveData, new T0(U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernMZStoreElements$1", f = "ReportConcernViewModel.kt", l = {BR.secondarySubtitle}, m = "invokeSuspend")
    public static final class f extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f42918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p240l8.c f42919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ReportConcernViewModel f42920d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f42921e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, p240l8.c cVar, ReportConcernViewModel reportConcernViewModel, String str2, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f42918b = str;
            this.f42919c = cVar;
            this.f42920d = reportConcernViewModel;
            this.f42921e = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f42918b, this.f42919c, this.f42920d, this.f42921e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42917a;
            ReportConcernViewModel reportConcernViewModel = this.f42920d;
            if (i10 == 0) {
                r.b(obj);
                v.e();
                p240l8.c cVar = this.f42919c;
                String str = cVar.f63441b;
                String str2 = str == null ? "" : str;
                String strA = cVar.f63440a.a();
                String value = reportConcernViewModel.getSelectedConcernFlow().getValue();
                String concernComments = reportConcernViewModel.getConcernComments();
                String string = concernComments != null ? A.k0(concernComments).toString() : null;
                String str3 = this.f42921e;
                String str4 = str3 == null ? "" : str3;
                this.f42917a = 1;
                obj = Mb.b.a(this.f42918b, str2, strA, value, string, str4, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            ExtensionsKt.x(reportConcernViewModel._responseLiveData, new T0(((ReportConcernResponse) obj).isSuccess() ? U0.SUCCESS : U0.FAIL, null, null));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernMediaApi$1", f = "ReportConcernViewModel.kt", l = {BR.monthTextColor}, m = "invokeSuspend")
    public static final class g extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42922a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ y f42924c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(y yVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f42924c = yVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReportConcernViewModel.this.new g(this.f42924c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Integer httpStatusCode;
            Integer httpStatusCode2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42922a;
            ReportConcernViewModel reportConcernViewModel = ReportConcernViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC6589a mediaApi = reportConcernViewModel.getMediaApi();
                String string = this.f42924c.toString();
                this.f42922a = 1;
                obj = mediaApi.N(string, this);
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
            ExtensionsKt.x(reportConcernViewModel._responseLiveData, new T0(((mediaApiResponse == null || (httpStatusCode2 = mediaApiResponse.getHttpStatusCode()) == null || httpStatusCode2.intValue() != 202) && (mediaApiResponse == null || (httpStatusCode = mediaApiResponse.getHttpStatusCode()) == null || httpStatusCode.intValue() != 200)) ? U0.FAIL : U0.SUCCESS, mediaApiResponse, null));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportConcernViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.mediaApi = p020ai.l.b(new U(4));
        this._responseLiveData = new MutableLiveData<>();
        this.liveConcernBagResponse = new MutableLiveData<>();
        y0 y0VarA = z0.a(null);
        this.selectedConcernState = y0VarA;
        this.selectedConcernFlow = Q0.f(y0VarA);
        this.concernComments = C4.f.h(null);
    }

    private final void buildConcernForm(z zVar, p240l8.c cVar) {
        int i10 = b.f42909a[cVar.f63440a.ordinal()];
        if (i10 != 3) {
            if (i10 == 7) {
                M.q(zVar, RAC_REQUEST_PARAM_SESSION_ID, cVar.f63451m);
                M.q(zVar, RAC_REQUEST_PARAM_REVISION_ID, cVar.f63452n);
                return;
            } else {
                throw new IllegalArgumentException("Concern type (" + cVar.f63440a + ") not yet supported for MediaApi Concerns endpoint (POST /v1/catalog/us/concerns)");
            }
        }
        M.q(zVar, REQUEST_PARAM_LANG_TAG, v.e().d().storeFrontLanguageOrDefault());
        M.q(zVar, REQUEST_PARAM_LYRICS_VER, cVar.f63445f);
        M.q(zVar, REQUEST_PARAM_LINE_ID, cVar.f63446g);
        String cachedId = MetricsClientId.INSTANCE.getCachedId();
        if (cachedId == null) {
            cachedId = UUID.randomUUID().toString();
            l.f(cachedId, "toString(...)");
        }
        M.q(zVar, REQUEST_PARAM_DEVICE_ID, cachedId);
        M.q(zVar, REQUEST_PARAM_LYRICS_TRANSLATION_LOCALE, cVar.f63447h);
        if (Qd.b.g().b() != null) {
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getMediaApi() {
        return (InterfaceC6589a) this.mediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6589a mediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    private final void postConcernMZStoreElements(p240l8.c params) {
        String str;
        p240l8.b value = getConcernBagResponseLiveResult().getValue();
        if (value == null || (str = value.f63436a) == null) {
            throw new IllegalStateException("ReportConcernUrl not found in the bag. Check requestConcernsFromBag() for errors.");
        }
        int i10 = b.f42909a[params.f63440a.ordinal()];
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException("Concern type unrecognized: " + params.f63440a + "    postConcernMediaApi() should have been used instead?");
        }
        e eVar = new e(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(eVar), null, new f(str, params, this, params.f63441b, null), 2);
    }

    private final void postConcernMediaApi(p240l8.c params) {
        z zVar = new z();
        gk.e eVar = new gk.e();
        postConcernMediaApi$lambda$12$lambda$9(this, params, eVar);
        zVar.b(eVar.b(), "contents");
        z zVar2 = new z();
        postConcernMediaApi$lambda$12$lambda$10(params, this, zVar2);
        zVar.b(zVar2.a(), "concern");
        z zVar3 = new z();
        postConcernMediaApi$lambda$12$lambda$11(this, params, zVar3);
        zVar.b(zVar3.a(), "form");
        y yVarA = zVar.a();
        yVarA.toString();
        C1699g.c(c0.a(this), null, null, new g(yVarA, null), 3);
    }

    private static final Unit postConcernMediaApi$lambda$12$lambda$10(p240l8.c cVar, ReportConcernViewModel reportConcernViewModel, z putJsonObject) {
        l.g(putJsonObject, "$this$putJsonObject");
        String lowerCase = cVar.f63440a.a().toLowerCase(Locale.ROOT);
        l.f(lowerCase, "toLowerCase(...)");
        M.q(putJsonObject, "kind", lowerCase);
        M.q(putJsonObject, "reason", reportConcernViewModel.selectedConcernFlow.getValue());
        String concernComments = reportConcernViewModel.getConcernComments();
        if (concernComments == null) {
            concernComments = "";
        }
        M.q(putJsonObject, "comments", concernComments);
        return Unit.f62964a;
    }

    private static final Unit postConcernMediaApi$lambda$12$lambda$11(ReportConcernViewModel reportConcernViewModel, p240l8.c cVar, z putJsonObject) {
        l.g(putJsonObject, "$this$putJsonObject");
        reportConcernViewModel.buildConcernForm(putJsonObject, cVar);
        return Unit.f62964a;
    }

    private static final Unit postConcernMediaApi$lambda$12$lambda$9(ReportConcernViewModel reportConcernViewModel, p240l8.c cVar, gk.e putJsonArray) {
        l.g(putJsonArray, "$this$putJsonArray");
        z zVar = new z();
        postConcernMediaApi$lambda$12$lambda$9$lambda$8(reportConcernViewModel, cVar, zVar);
        putJsonArray.a(zVar.a());
        return Unit.f62964a;
    }

    private static final Unit postConcernMediaApi$lambda$12$lambda$9$lambda$8(ReportConcernViewModel reportConcernViewModel, p240l8.c cVar, z addJsonObject) {
        l.g(addJsonObject, "$this$addJsonObject");
        M.q(addJsonObject, "type", L0.b(reportConcernViewModel.getApplication().getApplicationContext(), cVar.f63444e));
        M.q(addJsonObject, "id", cVar.f63441b);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit requestConcernsFromBag$lambda$1(String str, ReportConcernViewModel reportConcernViewModel, int i10, F f10, BagConfig bagConfig) {
        l.g(bagConfig, "bagConfig");
        String reportConcernUrl = bagConfig.getReportConcernUrl();
        List<Map<String, Object>> reportConcernCategories = bagConfig.getReportConcernCategories(str);
        List<Map<String, Object>> list = reportConcernCategories;
        if (list == null || list.isEmpty()) {
            ExtensionsKt.x(reportConcernViewModel._responseLiveData, new T0(U0.NONE, null, null));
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
            ExtensionsKt.x(reportConcernViewModel.liveConcernBagResponse, new p240l8.b(reportConcernUrl, i10, (Integer) f10.f62969a, linkedHashMap));
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestConcernsFromBag$lambda$5$lambda$3(p308oi.l lVar, BagConfig config) {
        l.g(config, "config");
        lVar.invoke(config);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestConcernsFromBag$lambda$5$lambda$4(ReportConcernViewModel reportConcernViewModel, Throwable ex, G lifecycleScope) {
        l.g(ex, "ex");
        l.g(lifecycleScope, "lifecycleScope");
        ExtensionsKt.x(reportConcernViewModel._responseLiveData, new T0(U0.NONE, null, ex));
        return Unit.f62964a;
    }

    public final H<p240l8.b> getConcernBagResponseLiveResult() {
        return this.liveConcernBagResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getConcernComments() {
        return (String) this.concernComments.getValue();
    }

    public final H<T0<MediaApiResponse>> getResponseLiveData() {
        return this._responseLiveData;
    }

    public final x0<String> getSelectedConcernFlow() {
        return this.selectedConcernFlow;
    }

    public final void notifyConcernSelected(String id2) {
        this.selectedConcernState.setValue(id2);
    }

    public final void postConcern(p240l8.c params) {
        l.g(params, "params");
        ExtensionsKt.x(this._responseLiveData, new T0(U0.LOADING, null, null));
        int i10 = b.f42909a[params.f63440a.ordinal()];
        if (i10 != 3) {
            if (i10 == 4 || i10 == 5) {
                String value = this.selectedConcernFlow.getValue();
                String str = value == null ? "" : value;
                String concernComments = getConcernComments();
                postConcernForSongCredits(Relationship.CREDITS_RELATIONSHIP_KEY, str, concernComments == null ? "" : concernComments, params.f63449j, params.f63450k);
                return;
            }
            if (i10 == 6) {
                QueryContext queryContext = params.l;
                if (queryContext == null) {
                    throw new IllegalStateException(j.c("Mandatory (intent_key_report_a_concern_item) argument missing from arguments passed into ", ReportConcernFragment.class.getSimpleName(), "!"));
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
        l.g(kind, "kind");
        l.g(reason, "reason");
        l.g(comments, "comments");
        l.g(queryContext, "queryContext");
        gk.r rVar = B0.f51059a;
        QueryContextRequestBody queryContextRequestBody = new QueryContextRequestBody(kind, reason, comments, queryContext);
        rVar.getClass();
        C1699g.c(c0.a(this), null, null, new c(rVar.d(QueryContextRequestBody.INSTANCE.serializer(), queryContextRequestBody), null), 3);
    }

    public final void postConcernForSongCredits(String kind, String reason, String comments, String songId, String artistId) {
        l.g(kind, "kind");
        l.g(reason, "reason");
        l.g(comments, "comments");
        gk.r rVar = B0.f51059a;
        ReportAConcernRequestBody reportAConcernRequestBody = new ReportAConcernRequestBody(kind, reason, comments, songId, artistId);
        rVar.getClass();
        C1699g.c(c0.a(this), null, null, new d(rVar.d(ReportAConcernRequestBody.INSTANCE.serializer(), reportAConcernRequestBody), null), 3);
    }

    /* JADX WARN: Type inference failed for: r11v13, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r11v6, types: [T, java.lang.Integer] */
    public final void requestConcernsFromBag(p240l8.a concernItemType) {
        final String str;
        final F f10 = new F();
        int i10 = concernItemType == null ? -1 : b.f42909a[concernItemType.ordinal()];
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
                f10.f62969a = Integer.valueOf(R.string.report_concern_more_additional_details_hint);
                str = "reasonsForQueryContext";
                break;
            case 7:
                f10.f62969a = Integer.valueOf(R.string.report_concern_more_additional_details_hint);
                str = "reasonsForIntelligentPlaylistEdit";
                break;
            default:
                throw new IllegalArgumentException("concernItemType not recognized: " + concernItemType + "!");
        }
        p308oi.l lVar = new p308oi.l() { // from class: com.apple.android.music.connect.activity.a
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                return ReportConcernViewModel.requestConcernsFromBag$lambda$1(str, this, i11, f10, (BagConfig) obj);
            }
        };
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB != null) {
            lVar.invoke(bagConfigB);
        } else {
            ConfigurationStore.awaitBagConfigWithTimeout$default(v.e().d(), c0.a(this), new n(lVar, 5), new com.apple.android.music.connect.activity.b(this, 0), 0L, 8, null);
        }
    }

    public final void setConcernComments(String str) {
        this.concernComments.setValue(str);
    }
}
