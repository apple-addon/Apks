package com.apple.android.music.mli;

import C3.f0;
import Ck.h0;
import D1.v;
import H.C1151a;
import I.Q;
import J3.I;
import Kh.t;
import Kh.w;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.K;
import Nj.S;
import O.C1785y;
import O4.C1791a;
import Rb.C1877f;
import Sa.a0;
import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse;
import com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.mli.MliProgress;
import com.apple.android.music.mediaapi.models.mli.ProgressAction;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.P0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import gk.AbstractC5005c;
import gk.s;
import java.lang.ref.WeakReference;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p024b0.C3056x1;
import p042bi.H;
import p202ja.C5105b;
import p202ja.E0;
import p202ja.Y;
import p202ja.a1;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u0089\u00012\u00020\u0001:\u0006\u008a\u0001\u008b\u0001\u008c\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u000eJ\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u000eJ#\u0010\"\u001a\u00020\b2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\b0\u001f¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b%\u0010\nJ\u0015\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J!\u0010-\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u00062\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\b¢\u0006\u0004\b/\u0010\u0011J\r\u00100\u001a\u00020\b¢\u0006\u0004\b0\u0010\u0011J!\u00103\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u00010+2\b\u00102\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\b2\u0006\u00105\u001a\u00020\u0012¢\u0006\u0004\b6\u00107J#\u00109\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u00062\b\u00108\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b9\u0010.J\u0017\u0010:\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b:\u0010\u000eJ\u001f\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020;2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0012H\u0002¢\u0006\u0004\b?\u0010@J\u001d\u0010C\u001a\u00020\b2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\b0AH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0006H\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\bH\u0002¢\u0006\u0004\bG\u0010\u0011J\u0017\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR$\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010N\u001a\u0004\bO\u0010F\"\u0004\bP\u0010\nR\"\u0010Q\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010@\"\u0004\bT\u00107R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010NR\u0018\u0010W\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010NR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00060X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R$\u0010]\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010N\u001a\u0004\b^\u0010F\"\u0004\b_\u0010\nR$\u0010`\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\b0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010b\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010M\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010g\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010M\u001a\u0004\bh\u0010d\"\u0004\bi\u0010fR\"\u0010j\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010M\u001a\u0004\bk\u0010d\"\u0004\bl\u0010fR$\u0010m\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010N\u001a\u0004\bn\u0010F\"\u0004\bo\u0010\nR\"\u0010q\u001a\u00020p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010RR\u0016\u0010\u007f\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010RR\u001c\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R!\u0010\u0088\u0001\u001a\u00030\u0083\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008d\u0001"}, d2 = {"Lcom/apple/android/music/mli/MLIViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "data", "", "parseData", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mli/MLIViewModel$a;", "listener", "startMliWithDelay", "(Lcom/apple/android/music/mli/MLIViewModel$a;)V", "onNetworkRestarted", "onNoNetwork", "()V", "", "hasNetwork", "onNetworkStateChanged", "(ZLcom/apple/android/music/mli/MLIViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mli/o;", "evaluateStartupAction", "()Lcom/apple/android/music/mli/o;", "evaluateResumeAction", "postInitialTransferBanner", "sessionId", "startProgressBanner", "(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel$a;)V", "startFlow", "Lkotlin/Function1;", "LQ7/e;", "action", "setBannerHandler", "(Loi/l;)V", "params", "setServiceAuthParams", "Lcom/apple/android/music/mli/MLIViewModel$c;", "callback", "setCallbacks", "(Lcom/apple/android/music/mli/MLIViewModel$c;)V", "replyId", "", "reply", "sendCloseButtonClickNotification", "(Ljava/lang/String;Ljava/lang/Integer;)V", "reset", "close", "response", "replyIdentifier", "setSimpleResponse", "(Ljava/lang/Integer;Ljava/lang/String;)V", "isStarted", "notifyLifecycleStarted", "(Z)V", "payloadReason", "presentErrorAlert", "startMli", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "result", "showCompletionBanner", "(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;Lcom/apple/android/music/mli/MLIViewModel$a;)V", "shouldShowInitialTransferBanner", "()Z", "Lkotlin/Function0;", "block", "whenLibraryReady", "(Loi/a;)V", "getLang", "()Ljava/lang/String;", "deleteSessionId", "", "payload", "callBridgeReply", "(Ljava/lang/Object;)V", "closeReason", "I", "Ljava/lang/String;", "getSessionId", "setSessionId", "closeButtonWithAlert", "Z", "getCloseButtonWithAlert", "setCloseButtonWithAlert", "Lcom/apple/android/music/mli/MLIViewModel$c;", "authenticatonSessionFinishedReplyId", "closeButtonReplyId", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "postJsLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getPostJsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "metricsRefUrl", "getMetricsRefUrl", "setMetricsRefUrl", "postBannerAction", "Loi/l;", "songs", "getSongs", "()I", "setSongs", "(I)V", Relationship.ALBUMS_RELATIONSHIP_KEY, "getAlbums", "setAlbums", "callLog", "getCallLog", "setCallLog", "metricsActionUrl", "getMetricsActionUrl", "setMetricsActionUrl", "Lcom/apple/android/music/mli/n;", "progressStatus", "Lcom/apple/android/music/mli/n;", "getProgressStatus", "()Lcom/apple/android/music/mli/n;", "setProgressStatus", "(Lcom/apple/android/music/mli/n;)V", "", "progress", "F", "getProgress", "()F", "setProgress", "(F)V", "isLifecycleStarted", "isInNeedForDelay", "LNj/r0;", "progressStartBannerTimer", "LNj/r0;", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "Companion", "b", "c", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MLIViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final long PROGRESS_START_BANNER_DELAY = 2000;
    private static final String TAG = "MLIViewModel";
    private int albums;
    private String authenticatonSessionFinishedReplyId;
    private int callLog;
    private c callback;
    private String closeButtonReplyId;
    private boolean closeButtonWithAlert;
    private int closeReason;
    private boolean isInNeedForDelay;
    private boolean isLifecycleStarted;

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final p020ai.k mediaApi;
    private String metricsActionUrl;
    private String metricsRefUrl;
    private p308oi.l<? super Q7.e, Unit> postBannerAction;
    private final SingleLiveEventObservable<String> postJsLiveData;
    private float progress;
    private InterfaceC1721r0 progressStartBannerTimer;
    private n progressStatus;
    private String sessionId;
    private int songs;
    private static final AbstractC5005c parseJson = s.a(new Q9.k(6));
    private static final AbstractC5005c replyJson = s.a(new C3056x1(1));

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void C(String str);

        void j();

        void l();

        void m();

        void t();

        void x(String str, String str2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a();

        void g(String str);

        void h(String str, Integer num);
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f45440b;

        static {
            int[] iArr = new int[com.apple.android.music.mli.f.b.values().length];
            try {
                iArr[com.apple.android.music.mli.f.b.generateAuthorizationCode.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.apple.android.music.mli.f.b.dismissWebView.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.apple.android.music.mli.f.b.listenToAuthenticationSessionDidDismiss.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.apple.android.music.mli.f.b.listenToDismissSelected.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[com.apple.android.music.mli.f.b.showAlert.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f45439a = iArr;
            int[] iArr2 = new int[ProgressAction.values().length];
            try {
                iArr2[ProgressAction.start.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ProgressAction.close.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ProgressAction.review.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            f45440b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mli.MLIViewModel", f = "MLIViewModel.kt", l = {565}, m = "onNetworkStateChanged")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MLIViewModel f45441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f45442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f45443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f45444d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f45446f;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f45444d = obj;
            this.f45446f |= Integer.MIN_VALUE;
            return MLIViewModel.this.onNetworkStateChanged(false, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mli.MLIViewModel$parseData$1", f = "MLIViewModel.kt", l = {114}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ITunesAuthApiImpl f45448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f45449c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f45450d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f45451e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f45452f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ MLIViewModel f45453g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ITunesAuthApiImpl iTunesAuthApiImpl, String str, String str2, String str3, String str4, MLIViewModel mLIViewModel, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f45448b = iTunesAuthApiImpl;
            this.f45449c = str;
            this.f45450d = str2;
            this.f45451e = str3;
            this.f45452f = str4;
            this.f45453g = mLIViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f45448b, this.f45449c, this.f45450d, this.f45451e, this.f45452f, this.f45453g, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45447a;
            if (i10 == 0) {
                r.b(obj);
                this.f45447a = 1;
                obj = this.f45448b.getBabyToken(this.f45449c, this.f45450d, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            ITunesAuthBaseResponse iTunesAuthBaseResponse = (ITunesAuthBaseResponse) obj;
            if ((iTunesAuthBaseResponse != null ? iTunesAuthBaseResponse.getError() : null) == null) {
                String code = iTunesAuthBaseResponse != null ? iTunesAuthBaseResponse.getCode() : null;
                String unused = MLIViewModel.TAG;
                if (code != null && code.length() != 0) {
                    com.apple.android.music.mli.g gVar = new com.apple.android.music.mli.g();
                    com.apple.android.music.mli.g.c cVar = new com.apple.android.music.mli.g.c();
                    gVar.f45493a = cVar;
                    cVar.f45496a = code;
                    cVar.f45497b = this.f45451e;
                    gVar.f45494b = this.f45452f;
                    this.f45453g.callBridgeReply(gVar);
                }
            } else {
                K.c(Log.i(MLIViewModel.TAG, "Itunes auth = getBaby token error " + iTunesAuthBaseResponse.getError()));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mli.MLIViewModel$reset$1", f = "MLIViewModel.kt", l = {865}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f45455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MLIViewModel f45456c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, MLIViewModel mLIViewModel, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f45455b = str;
            this.f45456c = mLIViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f45455b, this.f45456c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45454a;
            if (i10 == 0) {
                r.b(obj);
                Y.v(false);
                String str = this.f45455b;
                if (str != null) {
                    InterfaceC6589a mediaApi = this.f45456c.getMediaApi();
                    this.f45454a = 1;
                    if (mediaApi.W(str, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Y.f60604a.getClass();
            Y.j().h(Y.f60627z, null);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mli.MLIViewModel$startMli$1$1", f = "MLIViewModel.kt", l = {BR.progressContentItem, BR.showShareButtons}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MLIViewModel f45457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f45458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public MliProgress.MliProgressResult f45459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f45460d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f45461e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ MLIViewModel f45462f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ a f45463g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, MLIViewModel mLIViewModel, a aVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f45461e = str;
            this.f45462f = mLIViewModel;
            this.f45463g = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f45461e, this.f45462f, this.f45463g, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:58:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:61:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:64:0x0258  */
        /* JADX WARN: Code duplicated, block: B:71:0x027a  */
        /* JADX WARN: Code duplicated, block: B:72:0x028f  */
        /* JADX WARN: Code duplicated, block: B:75:0x029e  */
        /* JADX WARN: Instruction removed from duplicated block: B:61:0x01ef, please report this as an issue */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object objK;
            MliProgress.MliProgressResult results;
            a aVar;
            Object objE;
            MliProgress.MliProgressResult mliProgressResult;
            a aVar2;
            Integer nextRefreshInSeconds;
            MliProgress.ReviewItems itemsToReview;
            BagConfig bagConfigB;
            p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45460d;
            MLIViewModel mLIViewModel = this.f45462f;
            if (i10 == 0) {
                r.b(obj);
                Y.f60604a.getClass();
                E0 e0J = Y.j();
                O2.e.a<String> aVar4 = Y.f60627z;
                String str = this.f45461e;
                e0J.h(aVar4, str);
                LinkedHashMap linkedHashMapT = H.t(new Pair("l", mLIViewModel.getLang()), new Pair("acceptLanguage", Locale.getDefault().toLanguageTag()), new Pair("platform", "android"));
                InterfaceC6589a mediaApi = mLIViewModel.getMediaApi();
                this.f45460d = 1;
                objK = mediaApi.K(str, linkedHashMapT, this);
                if (objK != aVar3) {
                }
                return aVar3;
            }
            if (i10 == 1) {
                r.b(obj);
                objK = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mliProgressResult = this.f45459c;
                aVar2 = this.f45458b;
                mLIViewModel = this.f45457a;
                r.b(obj);
                objE = obj;
            }
            if (((CharSequence) objE).length() == 0) {
                String strG = C4153i.g();
                Y.f60604a.getClass();
                Y.j().h(Y.f60626y, strG);
            }
            itemsToReview = mliProgressResult.getItemsToReview();
            if (itemsToReview != null) {
                mLIViewModel.setSongs(itemsToReview.getSongs() + itemsToReview.getMusicVideos());
                mLIViewModel.setAlbums(itemsToReview.getAlbums());
                int songs = mLIViewModel.getSongs();
                Y.f60604a.getClass();
                Y.j().h(Y.f60589A, Integer.valueOf(songs));
                Y.j().h(Y.f60623u, Integer.valueOf(mLIViewModel.getAlbums()));
                K.c(Log.d(MLIViewModel.TAG, "Songs " + mLIViewModel.getSongs() + " Albums " + mLIViewModel.getAlbums()));
            }
            bagConfigB = C1151a.b();
            if (bagConfigB != null) {
                mLIViewModel.setMetricsActionUrl(bagConfigB.getMliReviewMatchesUrl());
            }
            mLIViewModel.setProgressStatus(n.REQUIRES_REVIEW);
            aVar = aVar2;
            results = mliProgressResult;
            if (mLIViewModel.isInNeedForDelay) {
                new Handler(Looper.getMainLooper()).postDelayed(new androidx.work.impl.utils.a(mLIViewModel, results, aVar, 1), 1000L);
            } else {
                mLIViewModel.showCompletionBanner(results, aVar);
            }
            String unused = MLIViewModel.TAG;
            results.getNextRefreshInSeconds();
            nextRefreshInSeconds = results.getNextRefreshInSeconds();
            if (nextRefreshInSeconds != null) {
                new Handler(Looper.getMainLooper()).postDelayed(new f0(mLIViewModel, 2, aVar), ((long) nextRefreshInSeconds.intValue()) * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
            }
            return Unit.f62964a;
            MliProgress mliProgress = (MliProgress) objK;
            if (mliProgress != null) {
                Error[] errors = mliProgress.getErrors();
                Error error = errors != null ? (Error) p042bi.n.W(0, errors) : null;
                if (error != null) {
                    InterfaceC1721r0 interfaceC1721r0 = mLIViewModel.progressStartBannerTimer;
                    if (interfaceC1721r0 != null) {
                        I.a(interfaceC1721r0, "Transfer error received.");
                    }
                    String unused2 = MLIViewModel.TAG;
                    error.getStatus();
                    mLIViewModel.deleteSessionId();
                    mLIViewModel.postBannerAction.invoke(null);
                } else {
                    results = mliProgress.getResults();
                    if (results != null) {
                        ProgressAction action = results.getAction();
                        int length = results.getTitle().length();
                        aVar = this.f45463g;
                        if (length > 0 && results.getProgress() <= 0.0f && action == null) {
                            p308oi.l lVar = mLIViewModel.postBannerAction;
                            String message = results.getTitle();
                            kotlin.jvm.internal.l.g(message, "message");
                            lVar.invoke(new Q7.e(Q7.e.a.MLI_PROGRESS_INDICATOR, message, null, null, Float.valueOf(0.0f), null, null, null, null, null, 2012));
                        } else if (results.getTitle().length() > 0 && results.getProgress() > 0.0f) {
                            String unused3 = MLIViewModel.TAG;
                            results.getProgress();
                            mLIViewModel.setProgressStatus(n.TRANSFERRING);
                            InterfaceC1721r0 interfaceC1721r1 = mLIViewModel.progressStartBannerTimer;
                            if (interfaceC1721r1 != null) {
                                I.a(interfaceC1721r1, "Positive transfer progress received.");
                            }
                            mLIViewModel.setProgress(results.getProgress());
                            p308oi.l lVar2 = mLIViewModel.postBannerAction;
                            String message2 = results.getTitle();
                            Float f10 = new Float(mLIViewModel.getProgress() * 100);
                            kotlin.jvm.internal.l.g(message2, "message");
                            lVar2.invoke(new Q7.e(Q7.e.a.MLI_PROGRESS_INDICATOR, message2, null, null, f10, null, null, null, null, null, 2012));
                        } else if (action != null) {
                            ProgressAction progressAction = ProgressAction.review;
                            if ((action == progressAction || action == ProgressAction.close) && mLIViewModel.getProgress() < 1.0f) {
                                p308oi.l lVar3 = mLIViewModel.postBannerAction;
                                String message3 = results.getTitle();
                                Float f11 = new Float(100.0f);
                                kotlin.jvm.internal.l.g(message3, "message");
                                lVar3.invoke(new Q7.e(Q7.e.a.MLI_PROGRESS_INDICATOR, message3, null, null, f11, null, null, null, null, null, 2012));
                                mLIViewModel.isInNeedForDelay = true;
                            }
                            InterfaceC1721r0 interfaceC1721r2 = mLIViewModel.progressStartBannerTimer;
                            if (interfaceC1721r2 != null) {
                                I.a(interfaceC1721r2, "Positive transfer progress received.");
                            }
                            if (progressAction == action) {
                                Y.v(true);
                                String unused4 = MLIViewModel.TAG;
                                C4153i.g();
                                Y y10 = Y.f60604a;
                                this.f45457a = mLIViewModel;
                                this.f45458b = aVar;
                                this.f45459c = results;
                                this.f45460d = 2;
                                y10.getClass();
                                objE = Y.j().e(Y.f60626y, "", this);
                                if (objE != aVar3) {
                                    mliProgressResult = results;
                                    aVar2 = aVar;
                                    if (((CharSequence) objE).length() == 0) {
                                        String strG2 = C4153i.g();
                                        Y.f60604a.getClass();
                                        Y.j().h(Y.f60626y, strG2);
                                    }
                                    itemsToReview = mliProgressResult.getItemsToReview();
                                    if (itemsToReview != null) {
                                        mLIViewModel.setSongs(itemsToReview.getSongs() + itemsToReview.getMusicVideos());
                                        mLIViewModel.setAlbums(itemsToReview.getAlbums());
                                        int songs2 = mLIViewModel.getSongs();
                                        Y.f60604a.getClass();
                                        Y.j().h(Y.f60589A, Integer.valueOf(songs2));
                                        Y.j().h(Y.f60623u, Integer.valueOf(mLIViewModel.getAlbums()));
                                        K.c(Log.d(MLIViewModel.TAG, "Songs " + mLIViewModel.getSongs() + " Albums " + mLIViewModel.getAlbums()));
                                    }
                                    bagConfigB = C1151a.b();
                                    if (bagConfigB != null) {
                                        mLIViewModel.setMetricsActionUrl(bagConfigB.getMliReviewMatchesUrl());
                                    }
                                    mLIViewModel.setProgressStatus(n.REQUIRES_REVIEW);
                                    aVar = aVar2;
                                    results = mliProgressResult;
                                }
                                return aVar3;
                            }
                            if (ProgressAction.close == results.getAction()) {
                                mLIViewModel.setProgressStatus(n.COMPLETE);
                            }
                            if (mLIViewModel.isInNeedForDelay) {
                                new Handler(Looper.getMainLooper()).postDelayed(new androidx.work.impl.utils.a(mLIViewModel, results, aVar, 1), 1000L);
                            } else {
                                mLIViewModel.showCompletionBanner(results, aVar);
                            }
                        }
                        String unused5 = MLIViewModel.TAG;
                        results.getNextRefreshInSeconds();
                        nextRefreshInSeconds = results.getNextRefreshInSeconds();
                        if (nextRefreshInSeconds != null) {
                            new Handler(Looper.getMainLooper()).postDelayed(new f0(mLIViewModel, 2, aVar), ((long) nextRefreshInSeconds.intValue()) * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
                        }
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mli.MLIViewModel$startMliWithDelay$1", f = "MLIViewModel.kt", l = {BR.navTabsHeight}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45464a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f45466c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z10, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f45466c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MLIViewModel.this.new i(this.f45466c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String mliProgressText;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45464a;
            if (i10 == 0) {
                r.b(obj);
                this.f45464a = 1;
                if (S.b(2000L, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            BagConfig bagConfigB = C1151a.b();
            MLIViewModel mLIViewModel = MLIViewModel.this;
            if (bagConfigB != null) {
                p308oi.l lVar = mLIViewModel.postBannerAction;
                if (this.f45466c) {
                    mliProgressText = bagConfigB.getMliProgressText();
                } else {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    mliProgressText = AppleMusicApplication.a.a().getString(R.string.mli_start_soon);
                }
                String str = mliProgressText;
                kotlin.jvm.internal.l.d(str);
                lVar.invoke(new Q7.e(Q7.e.a.MLI_PROGRESS_INDICATOR, str, null, null, Float.valueOf(0.0f), null, null, null, null, null, 2012));
            }
            mLIViewModel.setProgressStatus(n.STARTED);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mli.MLIViewModel$whenLibraryReady$1", f = "MLIViewModel.kt", l = {786}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaLibrary f45468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f45469c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Dh.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<T> f45470a = new a<>();

            @Override // Dh.h
            public final boolean test(Object obj) {
                MediaLibrary.MediaLibraryState it = (MediaLibrary.MediaLibraryState) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return it == MediaLibrary.MediaLibraryState.INITIALIZED;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Dh.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b<T> f45471a = new b<>();

            @Override // Dh.h
            public final boolean test(Object obj) {
                Boolean bool = (Boolean) obj;
                kotlin.jvm.internal.l.d(bool);
                return bool.booleanValue();
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c<T, R> implements Dh.g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c<T, R> f45472a = new c<>();

            @Override // Dh.g
            /* JADX INFO: renamed from: apply */
            public final Object mo3apply(Object obj) {
                return MediaLibrary.MediaLibraryState.INITIALIZED;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d<T, R> implements Dh.g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d<T, R> f45473a = new d<>();

            @Override // Dh.g
            /* JADX INFO: renamed from: apply */
            public final Object mo3apply(Object obj) {
                MediaLibrary.MediaLibraryState it = (MediaLibrary.MediaLibraryState) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(MediaLibrary mediaLibrary, p308oi.a<Unit> aVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f45468b = mediaLibrary;
            this.f45469c = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f45468b, this.f45469c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i10 = 1;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = this.f45467a;
            try {
                if (i11 == 0) {
                    r.b(obj);
                    MediaLibrary mediaLibrary = this.f45468b;
                    p522zh.i iVarG = new Kh.l(new p522zh.j[]{mediaLibrary.f().f(a.f45470a), new Kh.o(new Kh.m(new com.apple.android.music.library.a(mediaLibrary, i10)).f(b.f45471a), c.f45472a)}).g(Fh.a.f4428a, 2);
                    iVarG.getClass();
                    t tVar = new t(new Kh.o(new w(iVarG), d.f45473a), Boolean.FALSE);
                    this.f45467a = 1;
                    obj = P0.a(tVar, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                Boolean bool = (Boolean) obj;
                kotlin.jvm.internal.l.d(bool);
                if (bool.booleanValue()) {
                    this.f45469c.invoke();
                    return Unit.f62964a;
                }
                String unused = MLIViewModel.TAG;
                return Unit.f62964a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused2) {
                String unused3 = MLIViewModel.TAG;
                return Unit.f62964a;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLIViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.closeReason = -1;
        this.postJsLiveData = new SingleLiveEventObservable<>();
        this.postBannerAction = new C1791a(2);
        this.progressStatus = n.UNKNOWN;
        this.isLifecycleStarted = true;
        this.mediaApi = p020ai.l.b(new C1877f(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callBridgeReply(Object payload) {
        String string;
        if (payload instanceof com.apple.android.music.mli.g) {
            string = replyJson.d(com.apple.android.music.mli.g.Companion.serializer(), payload);
        } else if (payload instanceof com.apple.android.music.mli.e) {
            string = replyJson.d(com.apple.android.music.mli.e.Companion.serializer(), payload);
        } else {
            payload.getClass();
            string = payload.toString();
        }
        this.postJsLiveData.postValue(F9.j.c("javascript:bridgeReply('", string, "');"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteSessionId() {
        this.sessionId = null;
        Y.f60604a.getClass();
        Y.j().h(Y.f60627z, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getLang() {
        return v.e().d().storeFrontLanguageOrDefault();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getMediaApi() {
        return (InterfaceC6589a) this.mediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6589a mediaApi_delegate$lambda$1() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit parseJson$lambda$14(gk.g Json) {
        kotlin.jvm.internal.l.g(Json, "$this$Json");
        Json.f58912c = true;
        Json.f58913d = true;
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit postBannerAction$lambda$0(Q7.e eVar) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit postInitialTransferBanner$lambda$11(WeakReference weakReference, MLIViewModel mLIViewModel) {
        a aVar = (a) weakReference.get();
        if (aVar == null) {
            return Unit.f62964a;
        }
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB == null) {
            return Unit.f62964a;
        }
        if (!bagConfigB.getIsMliEnabled()) {
            return Unit.f62964a;
        }
        mLIViewModel.metricsActionUrl = bagConfigB.getMliEntryUrl();
        p308oi.l<? super Q7.e, Unit> lVar = mLIViewModel.postBannerAction;
        String title = bagConfigB.getMliEntryBannerTitle();
        Q q2 = new Q(aVar, 4);
        h0 h0Var = new h0(mLIViewModel, 6);
        String str = mLIViewModel.metricsActionUrl;
        kotlin.jvm.internal.l.g(title, "title");
        Q7.e.a aVar2 = Q7.e.a.MLI_INITIATE_IMPORT;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        lVar.invoke(new Q7.e(aVar2, title, null, AppleMusicApplication.a.a().getString(R.string.mli_entry_action_text), null, q2, h0Var, null, str, null, 1312));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit postInitialTransferBanner$lambda$11$lambda$10(MLIViewModel mLIViewModel) {
        Y.f60604a.getClass();
        Y.j().h(Y.f60621s, Boolean.TRUE);
        mLIViewModel.postBannerAction.invoke(null);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit postInitialTransferBanner$lambda$11$lambda$9(a aVar) {
        aVar.t();
        Y.f60604a.getClass();
        Y.j().h(Y.f60621s, Boolean.TRUE);
        return Unit.f62964a;
    }

    private final void presentErrorAlert(String replyId, Integer payloadReason) {
        c cVar;
        if (!this.isLifecycleStarted || (cVar = this.callback) == null) {
            return;
        }
        cVar.h(replyId, payloadReason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit replyJson$lambda$15(gk.g Json) {
        kotlin.jvm.internal.l.g(Json, "$this$Json");
        Json.f58910a = true;
        Json.f58912c = true;
        Json.f58913d = true;
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x002e  */
    private final boolean shouldShowInitialTransferBanner() {
        BagConfig bagConfigB;
        boolean z10;
        O2.e.a<String> aVar;
        String str;
        boolean z11;
        long jBetween;
        int mliBannerDays;
        Integer numValueOf;
        boolean z12;
        int iIntValue;
        O2.e eVar;
        boolean zBooleanValue;
        boolean z13;
        Boolean bool;
        Application context = getApplication();
        C4153i c4153i = C4153i.f51285a;
        kotlin.jvm.internal.l.g(context, "context");
        if (C4153i.w(context)) {
            C5105b.f60694a.getClass();
            if (((Number) C5105b.a().d(C5105b.f60699f, -1)).intValue() != -1) {
                if (!C4153i.y(context) && (bagConfigB = C1151a.b()) != null && bagConfigB.getMliShowInitialBanner()) {
                    Y.f60604a.getClass();
                    if (((Boolean) Y.j().d(Y.f60621s, Boolean.FALSE)).booleanValue()) {
                        z10 = false;
                    } else {
                        Qb.a.f15781a.getClass();
                        a1.f60659a.getClass();
                        eVar = (O2.e) a1.f60657H.getValue();
                        if (eVar != null || (bool = (Boolean) eVar.c(a1.f60679v)) == null) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                        if (!zBooleanValue || (Qb.a.j() && a1.d())) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    if (z10) {
                        E0 e0J = Y.j();
                        aVar = Y.f60625x;
                        str = (String) e0J.d(aVar, "");
                        if (str.length() > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            try {
                                ChronoUnit chronoUnit = ChronoUnit.DAYS;
                                LocalDate localDateH = C4153i.h(str);
                                LocalDate localDateNow = LocalDate.now();
                                kotlin.jvm.internal.l.f(localDateNow, "now(...)");
                                jBetween = chronoUnit.between(localDateH, localDateNow);
                            } catch (Exception unused) {
                            }
                        } else {
                            Y.j().h(aVar, C4153i.g());
                            jBetween = 0;
                        }
                        mliBannerDays = bagConfigB.getMliBannerDays();
                        numValueOf = Integer.valueOf(mliBannerDays);
                        if (mliBannerDays != 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (!z12) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 30;
                        }
                        if (jBetween <= iIntValue) {
                            return true;
                        }
                    }
                }
            }
        } else if (!C4153i.y(context)) {
            Y.f60604a.getClass();
            if (((Boolean) Y.j().d(Y.f60621s, Boolean.FALSE)).booleanValue()) {
                Qb.a.f15781a.getClass();
                a1.f60659a.getClass();
                eVar = (O2.e) a1.f60657H.getValue();
                if (eVar != null) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                if (z13) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (z10) {
                E0 e0J2 = Y.j();
                aVar = Y.f60625x;
                str = (String) e0J2.d(aVar, "");
                if (str.length() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    ChronoUnit chronoUnit2 = ChronoUnit.DAYS;
                    LocalDate localDateH2 = C4153i.h(str);
                    LocalDate localDateNow2 = LocalDate.now();
                    kotlin.jvm.internal.l.f(localDateNow2, "now(...)");
                    jBetween = chronoUnit2.between(localDateH2, localDateNow2);
                } else {
                    Y.j().h(aVar, C4153i.g());
                    jBetween = 0;
                }
                mliBannerDays = bagConfigB.getMliBannerDays();
                numValueOf = Integer.valueOf(mliBannerDays);
                if (mliBannerDays != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 30;
                }
                if (jBetween <= iIntValue) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    public final void showCompletionBanner(final MliProgress.MliProgressResult result, final a listener) {
        String str;
        String str2;
        final ProgressAction action = result.getAction();
        p308oi.l<? super Q7.e, Unit> lVar = this.postBannerAction;
        String title = result.getTitle();
        String desc = result.getSubtitle();
        String actionStr = result.getActionString();
        com.apple.android.music.mli.i iVar = new com.apple.android.music.mli.i(action, this, listener, result, 0);
        p308oi.a aVar = new p308oi.a() { // from class: com.apple.android.music.mli.j
            @Override // p308oi.a
            public final Object invoke() {
                return MLIViewModel.showCompletionBanner$lambda$7(action, listener, this, result);
            }
        };
        int i10 = action == null ? -1 : d.f45440b[action.ordinal()];
        String str3 = null;
        if (i10 == 1) {
            str = null;
        } else {
            if (i10 == 2) {
                str2 = "OK";
            } else if (i10 != 3) {
                str = null;
            } else {
                str2 = "ReviewNow";
            }
            str = str2;
        }
        String str4 = result.getAction() == ProgressAction.review ? this.metricsActionUrl : null;
        ProgressAction action2 = result.getAction();
        int i11 = action2 != null ? d.f45440b[action2.ordinal()] : -1;
        if (i11 == 1) {
            str3 = "mli_error";
        } else if (i11 == 2) {
            str3 = "mli_complete";
        } else if (i11 == 3) {
            str3 = "mli_review";
        }
        String str5 = str3;
        kotlin.jvm.internal.l.g(title, "title");
        kotlin.jvm.internal.l.g(desc, "desc");
        kotlin.jvm.internal.l.g(actionStr, "actionStr");
        lVar.invoke(new Q7.e(Q7.e.a.MLI_COMPLETION, title, desc, actionStr, null, iVar, aVar, str, str4, str5, 36));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCompletionBanner$lambda$6(ProgressAction progressAction, MLIViewModel mLIViewModel, a aVar, MliProgress.MliProgressResult mliProgressResult) {
        int i10 = progressAction == null ? -1 : d.f45440b[progressAction.ordinal()];
        if (i10 == 1) {
            mLIViewModel.reset();
            aVar.t();
        } else if (i10 == 2) {
            Y.t(false);
            aVar.l();
            mLIViewModel.deleteSessionId();
        } else if (i10 == 3 && mliProgressResult.getItemsToReview() != null) {
            aVar.j();
        }
        mLIViewModel.postBannerAction.invoke(null);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCompletionBanner$lambda$7(ProgressAction progressAction, a aVar, MLIViewModel mLIViewModel, MliProgress.MliProgressResult mliProgressResult) {
        if (progressAction == ProgressAction.close) {
            aVar.l();
            mLIViewModel.deleteSessionId();
        } else if (progressAction == ProgressAction.start) {
            mLIViewModel.reset();
        }
        if (Y.p()) {
            aVar.x(mliProgressResult.getDismissTitle(), mliProgressResult.getDismissSubtitle());
        } else {
            mLIViewModel.postBannerAction.invoke(null);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startMli(a listener) {
        String str = this.sessionId;
        if (str != null) {
            p262mb.a aVarF = Oc.c.h().f();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            if (((p262mb.b) aVarF).h(AppleMusicApplication.a.a())) {
                C1699g.c(c0.a(this), null, null, new h(str, this, listener, null), 3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startMliWithDelay$lambda$3$lambda$2(MLIViewModel mLIViewModel, boolean z10, a aVar, Throwable th2) {
        mLIViewModel.progressStartBannerTimer = null;
        if (z10) {
            mLIViewModel.startMli(aVar);
        }
        if (th2 != null) {
            boolean z11 = th2 instanceof CancellationException;
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startProgressBanner$lambda$12(WeakReference weakReference, String str, MLIViewModel mLIViewModel) {
        a aVar = (a) weakReference.get();
        if (aVar == null) {
            return Unit.f62964a;
        }
        mLIViewModel.sessionId = str;
        mLIViewModel.postBannerAction.invoke(null);
        mLIViewModel.startMliWithDelay(aVar);
        return Unit.f62964a;
    }

    private final void whenLibraryReady(p308oi.a<Unit> block) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        if (((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            block.invoke();
        } else {
            C1699g.c(c0.a(this), null, null, new j(mediaLibraryD0, block, null), 3);
        }
    }

    public final void close() {
        c cVar;
        if (this.isLifecycleStarted && (cVar = this.callback) != null) {
            cVar.a();
        }
        this.closeReason = -1;
    }

    public final o evaluateResumeAction() {
        String strK = Y.k();
        return (strK.length() <= 0 || Y.p()) ? o.a.f45519a : new o.c(strK);
    }

    public final o evaluateStartupAction() {
        BagConfig bagConfigB;
        String strK = Y.k();
        boolean zP = Y.p();
        int length = strK.length();
        o.a aVar = o.a.f45519a;
        if (length == 0) {
            if (shouldShowInitialTransferBanner()) {
                return o.b.f45520a;
            }
        } else {
            if (!zP) {
                return new o.c(strK);
            }
            Y y10 = Y.f60604a;
            y10.getClass();
            E0 e0J = Y.j();
            O2.e.a<String> aVar2 = Y.f60626y;
            String str = (String) e0J.d(aVar2, "");
            if (str.length() != 0 && (bagConfigB = C1151a.b()) != null) {
                try {
                    ChronoUnit chronoUnit = ChronoUnit.DAYS;
                    LocalDate localDateH = C4153i.h(str);
                    LocalDate localDateNow = LocalDate.now();
                    kotlin.jvm.internal.l.f(localDateNow, "now(...)");
                    long jBetween = chronoUnit.between(localDateH, localDateNow);
                    int mliReviewDays = bagConfigB.getMliReviewDays();
                    Integer numValueOf = Integer.valueOf(mliReviewDays);
                    if (mliReviewDays == 0) {
                        numValueOf = null;
                    }
                    if (jBetween > (numValueOf != null ? numValueOf.intValue() : 30)) {
                        y10.getClass();
                        Y.j().h(aVar2, null);
                        Y.v(false);
                        this.sessionId = strK;
                        reset();
                        return aVar;
                    }
                    y10.getClass();
                    if (!((Boolean) Y.j().d(Y.f60622t, Boolean.FALSE)).booleanValue()) {
                        return new o.c(strK);
                    }
                } catch (Exception unused) {
                }
            }
        }
        return aVar;
    }

    public final int getAlbums() {
        return this.albums;
    }

    public final int getCallLog() {
        return this.callLog;
    }

    public final boolean getCloseButtonWithAlert() {
        return this.closeButtonWithAlert;
    }

    public final String getMetricsActionUrl() {
        return this.metricsActionUrl;
    }

    public final String getMetricsRefUrl() {
        return this.metricsRefUrl;
    }

    public final SingleLiveEventObservable<String> getPostJsLiveData() {
        return this.postJsLiveData;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final n getProgressStatus() {
        return this.progressStatus;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final int getSongs() {
        return this.songs;
    }

    public final void notifyLifecycleStarted(boolean isStarted) {
        this.isLifecycleStarted = isStarted;
    }

    public final void onNetworkRestarted(a listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        startMli(listener);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onNetworkStateChanged(boolean z10, a aVar, Continuation<? super Unit> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f45446f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f45446f = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objE = eVar.f45444d;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f45446f;
        if (i11 == 0) {
            r.b(objE);
            Y y10 = Y.f60604a;
            eVar.f45441a = this;
            eVar.f45442b = aVar;
            eVar.f45443c = z10;
            eVar.f45446f = 1;
            y10.getClass();
            objE = Y.j().e(Y.f60627z, "", eVar);
            if (objE == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = eVar.f45443c;
            aVar = eVar.f45442b;
            this = eVar.f45441a;
            r.b(objE);
        }
        if (((CharSequence) objE).length() == 0) {
            return Unit.f62964a;
        }
        if (z10) {
            this.onNetworkRestarted(aVar);
        } else {
            this.onNoNetwork();
        }
        return Unit.f62964a;
    }

    public final void onNoNetwork() {
        p308oi.l<? super Q7.e, Unit> lVar = this.postBannerAction;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        lVar.invoke(new Q7.e(Q7.e.a.MLI_CONNECTIVITY, J3.r.e(R.string.mli_network_error_title, "getString(...)"), J3.r.e(R.string.mli_network_error_message, "getString(...)"), null, null, null, null, null, null, null, 2036));
    }

    public final void parseData(String data) {
        c cVar;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        ITunesAuthApiImpl iTunesAuthApiImpl = new ITunesAuthApiImpl(AppleMusicApplication.a.a(), new B9.h());
        if (data == null || data.length() == 0) {
            return;
        }
        AbstractC5005c abstractC5005c = parseJson;
        abstractC5005c.getClass();
        com.apple.android.music.mli.f fVar = (com.apple.android.music.mli.f) abstractC5005c.b(com.apple.android.music.mli.f.Companion.serializer(), data);
        Objects.toString(fVar.f45485a);
        com.apple.android.music.mli.f.b bVar = fVar.f45485a;
        int i10 = bVar == null ? -1 : d.f45439a[bVar.ordinal()];
        String str = fVar.f45487c;
        if (i10 == 1) {
            C1699g.c(c0.a(this), null, null, new f(iTunesAuthApiImpl, fVar.f45490f, fVar.f45491g, fVar.f45489e, str, this, null), 3);
            return;
        }
        Integer num = fVar.f45488d;
        if (i10 == 2) {
            this.closeReason = num != null ? num.intValue() : -1;
            String str2 = fVar.f45486b;
            if (str2 != null || !kotlin.jvm.internal.l.c(str2, "null")) {
                this.sessionId = str2;
            }
            int i11 = this.closeReason;
            if (i11 == 1 || i11 == 2) {
                this.progressStatus = n.REVIEWED;
                Y.v(false);
                Y.t(true);
            } else if (i11 == 4) {
                Y.v(false);
                Y.t(true);
            }
            close();
            return;
        }
        if (i10 == 3) {
            this.authenticatonSessionFinishedReplyId = str;
            return;
        }
        if (i10 == 4) {
            this.closeButtonReplyId = str;
            return;
        }
        if (i10 != 5) {
            return;
        }
        if (num != null && num.intValue() == 1) {
            presentErrorAlert(str, num);
            return;
        }
        if (num != null && num.intValue() == 2) {
            presentErrorAlert(str, num);
            return;
        }
        if (num != null && num.intValue() == 3) {
            presentErrorAlert(str, num);
            return;
        }
        if (num != null && num.intValue() == 4) {
            presentErrorAlert(str, num);
            return;
        }
        if (num != null && num.intValue() == 5) {
            presentErrorAlert(str, num);
            return;
        }
        if (num != null && num.intValue() == 20 && this.isLifecycleStarted && (cVar = this.callback) != null) {
            kotlin.jvm.internal.l.d(str);
            cVar.g(str);
        }
    }

    public final void postInitialTransferBanner(a listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        whenLibraryReady(new a0(new WeakReference(listener), 1, this));
    }

    public final void reset() {
        String str = this.sessionId;
        this.sessionId = null;
        C1699g.c(c0.a(this), null, null, new g(str, this, null), 3);
    }

    public final void sendCloseButtonClickNotification(String replyId, Integer reply) {
        setSimpleResponse(reply, replyId);
    }

    public final void setAlbums(int i10) {
        this.albums = i10;
    }

    public final void setBannerHandler(p308oi.l<? super Q7.e, Unit> action) {
        kotlin.jvm.internal.l.g(action, "action");
        this.postBannerAction = action;
    }

    public final void setCallLog(int i10) {
        this.callLog = i10;
    }

    public final void setCallbacks(c callback) {
        kotlin.jvm.internal.l.g(callback, "callback");
        this.callback = callback;
    }

    public final void setCloseButtonWithAlert(boolean z10) {
        this.closeButtonWithAlert = z10;
    }

    public final void setMetricsActionUrl(String str) {
        this.metricsActionUrl = str;
    }

    public final void setMetricsRefUrl(String str) {
        this.metricsRefUrl = str;
    }

    public final void setProgress(float f10) {
        this.progress = f10;
    }

    public final void setProgressStatus(n nVar) {
        kotlin.jvm.internal.l.g(nVar, "<set-?>");
        this.progressStatus = nVar;
    }

    public final void setServiceAuthParams(String params) {
        if (this.authenticatonSessionFinishedReplyId != null) {
            com.apple.android.music.mli.g gVar = new com.apple.android.music.mli.g();
            com.apple.android.music.mli.g.c cVar = new com.apple.android.music.mli.g.c();
            gVar.f45493a = cVar;
            cVar.f45498c = A.b.e("?", params);
            gVar.f45494b = this.authenticatonSessionFinishedReplyId;
            callBridgeReply(gVar);
        }
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setSimpleResponse(Integer response, String replyIdentifier) {
        com.apple.android.music.mli.e eVar = new com.apple.android.music.mli.e();
        if (response == null) {
            response = 0;
        }
        eVar.f45480a = response;
        if (replyIdentifier == null) {
            replyIdentifier = "";
        }
        eVar.f45481b = replyIdentifier;
        callBridgeReply(eVar);
    }

    public final void setSongs(int i10) {
        this.songs = i10;
    }

    public final void startFlow(a listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
        if (bagConfigLastBagConfig == null || !bagConfigLastBagConfig.getIsMliEnabled()) {
            listener.m();
            return;
        }
        Qb.a.f15781a.getClass();
        if (!Qb.a.h()) {
            String mliKBArticleLink = bagConfigLastBagConfig.getMliKBArticleLink();
            if (mliKBArticleLink != null) {
                listener.C(mliKBArticleLink);
                return;
            } else {
                listener.m();
                return;
            }
        }
        String strK = Y.k();
        if (strK.length() == 0) {
            listener.t();
        } else if (Y.p()) {
            listener.j();
        } else {
            startProgressBanner(strK, listener);
        }
    }

    public final void startMliWithDelay(final a listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        if (this.sessionId != null) {
            Y.f60604a.getClass();
            final boolean zBooleanValue = ((Boolean) Y.j().d(Y.f60622t, Boolean.FALSE)).booleanValue();
            if (!zBooleanValue) {
                Y.v(false);
            }
            if (this.progressStartBannerTimer == null) {
                J0 j0C = C1699g.c(c0.a(this), null, null, new i(zBooleanValue, null), 3);
                j0C.G(new p308oi.l() { // from class: com.apple.android.music.mli.h
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return MLIViewModel.startMliWithDelay$lambda$3$lambda$2(this.f45500a, zBooleanValue, listener, (Throwable) obj);
                    }
                });
                this.progressStartBannerTimer = j0C;
            }
            if (!zBooleanValue) {
                startMli(listener);
            }
            Y.t(false);
        }
    }

    public final void startProgressBanner(String sessionId, a listener) {
        kotlin.jvm.internal.l.g(sessionId, "sessionId");
        kotlin.jvm.internal.l.g(listener, "listener");
        whenLibraryReady(new C1785y(new WeakReference(listener), sessionId, this, 1));
    }
}
