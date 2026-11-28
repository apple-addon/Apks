package com.apple.android.music.mli;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.work.impl.utils.RunnableC9557a;
import bi.C10056H;
import bi.C10075n;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse;
import com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl;
import com.apple.android.music.library.CallableC12614a;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.mli.MliProgress;
import com.apple.android.music.mediaapi.models.mli.ProgressAction;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p031B9.C0277h;
import p047C3.RunnableC0523f0;
import p064Ck.C0693h0;
import p067D1.C0767v;
import p083Dh.InterfaceC0875g;
import p083Dh.InterfaceC0876h;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25924j;
import p118F9.C1364j;
import p126Fh.C1434a;
import p150H.C1787a;
import p170I.C2073Q;
import p195J3.C2460I;
import p195J3.C2521r;
import p230Kh.C3331l;
import p230Kh.C3332m;
import p230Kh.C3334o;
import p230Kh.C3339t;
import p230Kh.C3342w;
import p292Nj.C4059J0;
import p292Nj.C4060K;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p293O.C4266y;
import p296O2.AbstractC4310e;
import p298O4.C4368a;
import p306Oc.C4446c;
import p343Q7.C4746e;
import p345Q9.C4767k;
import p347Qb.C4777a;
import p368Rb.C5060f;
import p388Sa.C5790a0;
import p558b0.C9733x1;
import p660gk.AbstractC18808c;
import p660gk.C18812g;
import p660gk.C18824s;
import p712ja.C19374E0;
import p712ja.C19412Y;
import p712ja.C19418a1;
import p712ja.C19419b;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u0089\u00012\u00020\u0001:\u0006\u008a\u0001\u008b\u0001\u008c\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u000eJ\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u000eJ#\u0010\"\u001a\u00020\b2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\b0\u001f¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b%\u0010\nJ\u0015\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J!\u0010-\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u00062\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\b¢\u0006\u0004\b/\u0010\u0011J\r\u00100\u001a\u00020\b¢\u0006\u0004\b0\u0010\u0011J!\u00103\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u00010+2\b\u00102\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\b2\u0006\u00105\u001a\u00020\u0012¢\u0006\u0004\b6\u00107J#\u00109\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u00062\b\u00108\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b9\u0010.J\u0017\u0010:\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b:\u0010\u000eJ\u001f\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020;2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0012H\u0002¢\u0006\u0004\b?\u0010@J\u001d\u0010C\u001a\u00020\b2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\b0AH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0006H\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\bH\u0002¢\u0006\u0004\bG\u0010\u0011J\u0017\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR$\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010N\u001a\u0004\bO\u0010F\"\u0004\bP\u0010\nR\"\u0010Q\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010@\"\u0004\bT\u00107R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010NR\u0018\u0010W\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010NR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00060X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R$\u0010]\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010N\u001a\u0004\b^\u0010F\"\u0004\b_\u0010\nR$\u0010`\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\b0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010b\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010M\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010g\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010M\u001a\u0004\bh\u0010d\"\u0004\bi\u0010fR\"\u0010j\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010M\u001a\u0004\bk\u0010d\"\u0004\bl\u0010fR$\u0010m\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010N\u001a\u0004\bn\u0010F\"\u0004\bo\u0010\nR\"\u0010q\u001a\u00020p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010RR\u0016\u0010\u007f\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010RR\u001c\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R!\u0010\u0088\u0001\u001a\u00030\u0083\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008d\u0001"}, m26487d2 = {"Lcom/apple/android/music/mli/MLIViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "data", "", "parseData", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mli/MLIViewModel$a;", "listener", "startMliWithDelay", "(Lcom/apple/android/music/mli/MLIViewModel$a;)V", "onNetworkRestarted", "onNoNetwork", "()V", "", "hasNetwork", "onNetworkStateChanged", "(ZLcom/apple/android/music/mli/MLIViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mli/o;", "evaluateStartupAction", "()Lcom/apple/android/music/mli/o;", "evaluateResumeAction", "postInitialTransferBanner", "sessionId", "startProgressBanner", "(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel$a;)V", "startFlow", "Lkotlin/Function1;", "LQ7/e;", "action", "setBannerHandler", "(Loi/l;)V", "params", "setServiceAuthParams", "Lcom/apple/android/music/mli/MLIViewModel$c;", "callback", "setCallbacks", "(Lcom/apple/android/music/mli/MLIViewModel$c;)V", "replyId", "", "reply", "sendCloseButtonClickNotification", "(Ljava/lang/String;Ljava/lang/Integer;)V", "reset", "close", "response", "replyIdentifier", "setSimpleResponse", "(Ljava/lang/Integer;Ljava/lang/String;)V", "isStarted", "notifyLifecycleStarted", "(Z)V", "payloadReason", "presentErrorAlert", "startMli", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "result", "showCompletionBanner", "(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;Lcom/apple/android/music/mli/MLIViewModel$a;)V", "shouldShowInitialTransferBanner", "()Z", "Lkotlin/Function0;", "block", "whenLibraryReady", "(Loi/a;)V", "getLang", "()Ljava/lang/String;", "deleteSessionId", "", "payload", "callBridgeReply", "(Ljava/lang/Object;)V", "closeReason", "I", "Ljava/lang/String;", "getSessionId", "setSessionId", "closeButtonWithAlert", "Z", "getCloseButtonWithAlert", "setCloseButtonWithAlert", "Lcom/apple/android/music/mli/MLIViewModel$c;", "authenticatonSessionFinishedReplyId", "closeButtonReplyId", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "postJsLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getPostJsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "metricsRefUrl", "getMetricsRefUrl", "setMetricsRefUrl", "postBannerAction", "Loi/l;", "songs", "getSongs", "()I", "setSongs", "(I)V", Relationship.ALBUMS_RELATIONSHIP_KEY, "getAlbums", "setAlbums", "callLog", "getCallLog", "setCallLog", "metricsActionUrl", "getMetricsActionUrl", "setMetricsActionUrl", "Lcom/apple/android/music/mli/n;", "progressStatus", "Lcom/apple/android/music/mli/n;", "getProgressStatus", "()Lcom/apple/android/music/mli/n;", "setProgressStatus", "(Lcom/apple/android/music/mli/n;)V", "", "progress", "F", "getProgress", "()F", "setProgress", "(F)V", "isLifecycleStarted", "isInNeedForDelay", "LNj/r0;", "progressStartBannerTimer", "LNj/r0;", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "Companion", "b", "c", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MLIViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final long PROGRESS_START_BANNER_DELAY = 2000;
    private static final String TAG = "MLIViewModel";
    private int albums;
    private String authenticatonSessionFinishedReplyId;
    private int callLog;
    private InterfaceC13344c callback;
    private String closeButtonReplyId;
    private boolean closeButtonWithAlert;
    private int closeReason;
    private boolean isInNeedForDelay;
    private boolean isLifecycleStarted;

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mediaApi;
    private String metricsActionUrl;
    private String metricsRefUrl;
    private InterfaceC21233l<? super C4746e, Unit> postBannerAction;
    private final SingleLiveEventObservable<String> postJsLiveData;
    private float progress;
    private InterfaceC4124r0 progressStartBannerTimer;
    private EnumC13365n progressStatus;
    private String sessionId;
    private int songs;
    private static final AbstractC18808c parseJson = C18824s.m25077a(new C4767k(6));
    private static final AbstractC18808c replyJson = C18824s.m25077a(new C9733x1(1));

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC13342a {
        /* JADX INFO: renamed from: C */
        void mo15790C(String str);

        /* JADX INFO: renamed from: j */
        void mo15798j();

        /* JADX INFO: renamed from: l */
        void mo15800l();

        /* JADX INFO: renamed from: m */
        void mo15802m();

        /* JADX INFO: renamed from: t */
        void mo15805t();

        /* JADX INFO: renamed from: x */
        void mo15806x(String str, String str2);
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC13344c {
        /* JADX INFO: renamed from: a */
        void mo16946a();

        /* JADX INFO: renamed from: g */
        void mo16951g(String str);

        /* JADX INFO: renamed from: h */
        void mo16952h(String str, Integer num);
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C13345d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f46682a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f46683b;

        static {
            int[] iArr = new int[C13357f.b.values().length];
            try {
                iArr[C13357f.b.generateAuthorizationCode.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C13357f.b.dismissWebView.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C13357f.b.listenToAuthenticationSessionDidDismiss.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C13357f.b.listenToDismissSelected.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C13357f.b.showAlert.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f46682a = iArr;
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
            f46683b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mli.MLIViewModel", m24904f = "MLIViewModel.kt", m24905l = {565}, m24906m = "onNetworkStateChanged")
    public static final class C13346e extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public MLIViewModel f46684a;

        /* JADX INFO: renamed from: b */
        public InterfaceC13342a f46685b;

        /* JADX INFO: renamed from: c */
        public boolean f46686c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f46687d;

        /* JADX INFO: renamed from: f */
        public int f46689f;

        public C13346e(Continuation<? super C13346e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f46687d = obj;
            this.f46689f |= Integer.MIN_VALUE;
            return MLIViewModel.this.onNetworkStateChanged(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mli.MLIViewModel$parseData$1", m24904f = "MLIViewModel.kt", m24905l = {114}, m24906m = "invokeSuspend")
    public static final class C13347f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46690a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ITunesAuthApiImpl f46691b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f46692c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f46693d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f46694e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f46695f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ MLIViewModel f46696g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13347f(ITunesAuthApiImpl iTunesAuthApiImpl, String str, String str2, String str3, String str4, MLIViewModel mLIViewModel, Continuation<? super C13347f> continuation) {
            super(2, continuation);
            this.f46691b = iTunesAuthApiImpl;
            this.f46692c = str;
            this.f46693d = str2;
            this.f46694e = str3;
            this.f46695f = str4;
            this.f46696g = mLIViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13347f(this.f46691b, this.f46692c, this.f46693d, this.f46694e, this.f46695f, this.f46696g, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13347f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46690a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f46690a = 1;
                obj = this.f46691b.getBabyToken(this.f46692c, this.f46693d, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            ITunesAuthBaseResponse iTunesAuthBaseResponse = (ITunesAuthBaseResponse) obj;
            if ((iTunesAuthBaseResponse != null ? iTunesAuthBaseResponse.getError() : null) == null) {
                String code = iTunesAuthBaseResponse != null ? iTunesAuthBaseResponse.getCode() : null;
                String unused = MLIViewModel.TAG;
                if (code != null && code.length() != 0) {
                    C13358g c13358g = new C13358g();
                    C13358g.c cVar = new C13358g.c();
                    c13358g.f46736a = cVar;
                    cVar.f46739a = code;
                    cVar.f46740b = this.f46694e;
                    c13358g.f46737b = this.f46695f;
                    this.f46696g.callBridgeReply(c13358g);
                }
            } else {
                C4060K.m6151c(Log.i(MLIViewModel.TAG, "Itunes auth = getBaby token error " + iTunesAuthBaseResponse.getError()));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mli.MLIViewModel$reset$1", m24904f = "MLIViewModel.kt", m24905l = {865}, m24906m = "invokeSuspend")
    public static final class C13348g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46697a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f46698b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MLIViewModel f46699c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13348g(String str, MLIViewModel mLIViewModel, Continuation<? super C13348g> continuation) {
            super(2, continuation);
            this.f46698b = str;
            this.f46699c = mLIViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13348g(this.f46698b, this.f46699c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13348g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46697a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19412Y.m25752v(false);
                String str = this.f46698b;
                if (str != null) {
                    InterfaceC24474a mediaApi = this.f46699c.getMediaApi();
                    this.f46697a = 1;
                    if (mediaApi.mo30594W(str, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C19412Y.f62180a.getClass();
            C19412Y.m25741j().m25683h(C19412Y.f62205z, null);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mli.MLIViewModel$startMli$1$1", m24904f = "MLIViewModel.kt", m24905l = {C13449BR.progressContentItem, C13449BR.showShareButtons}, m24906m = "invokeSuspend")
    public static final class C13349h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MLIViewModel f46700a;

        /* JADX INFO: renamed from: b */
        public InterfaceC13342a f46701b;

        /* JADX INFO: renamed from: c */
        public MliProgress.MliProgressResult f46702c;

        /* JADX INFO: renamed from: d */
        public int f46703d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f46704e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ MLIViewModel f46705f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC13342a f46706g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13349h(String str, MLIViewModel mLIViewModel, InterfaceC13342a interfaceC13342a, Continuation<? super C13349h> continuation) {
            super(2, continuation);
            this.f46704e = str;
            this.f46705f = mLIViewModel;
            this.f46706g = interfaceC13342a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13349h(this.f46704e, this.f46705f, this.f46706g, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13349h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:58:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:61:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:64:0x0258  */
        /* JADX WARN: Code duplicated, block: B:71:0x027a  */
        /* JADX WARN: Code duplicated, block: B:72:0x028f  */
        /* JADX WARN: Code duplicated, block: B:75:0x029e  */
        /* JADX WARN: Instruction removed from duplicated block: B:61:0x01ef, please report this as an issue */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object objMo30579K;
            MliProgress.MliProgressResult results;
            InterfaceC13342a interfaceC13342a;
            Object objM25680e;
            MliProgress.MliProgressResult mliProgressResult;
            InterfaceC13342a interfaceC13342a2;
            Integer nextRefreshInSeconds;
            MliProgress.ReviewItems itemsToReview;
            BagConfig bagConfigM3016b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46703d;
            MLIViewModel mLIViewModel = this.f46705f;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19412Y.f62180a.getClass();
                C19374E0 c19374e0M25741j = C19412Y.m25741j();
                AbstractC4310e.a<String> aVar = C19412Y.f62205z;
                String str = this.f46704e;
                c19374e0M25741j.m25683h(aVar, str);
                LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("l", mLIViewModel.getLang()), new Pair("acceptLanguage", Locale.getDefault().toLanguageTag()), new Pair("platform", "android"));
                InterfaceC24474a mediaApi = mLIViewModel.getMediaApi();
                this.f46703d = 1;
                objMo30579K = mediaApi.mo30579K(str, linkedHashMapM14325t, this);
                if (objMo30579K != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                objMo30579K = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mliProgressResult = this.f46702c;
                interfaceC13342a2 = this.f46701b;
                mLIViewModel = this.f46700a;
                C8541r.m11034b(obj);
                objM25680e = obj;
            }
            if (((CharSequence) objM25680e).length() == 0) {
                String strM19424g = C15564i.m19424g();
                C19412Y.f62180a.getClass();
                C19412Y.m25741j().m25683h(C19412Y.f62204y, strM19424g);
            }
            itemsToReview = mliProgressResult.getItemsToReview();
            if (itemsToReview != null) {
                mLIViewModel.setSongs(itemsToReview.getSongs() + itemsToReview.getMusicVideos());
                mLIViewModel.setAlbums(itemsToReview.getAlbums());
                int songs = mLIViewModel.getSongs();
                C19412Y.f62180a.getClass();
                C19412Y.m25741j().m25683h(C19412Y.f62165A, Integer.valueOf(songs));
                C19412Y.m25741j().m25683h(C19412Y.f62200u, Integer.valueOf(mLIViewModel.getAlbums()));
                C4060K.m6151c(Log.d(MLIViewModel.TAG, "Songs " + mLIViewModel.getSongs() + " Albums " + mLIViewModel.getAlbums()));
            }
            bagConfigM3016b = C1787a.m3016b();
            if (bagConfigM3016b != null) {
                mLIViewModel.setMetricsActionUrl(bagConfigM3016b.getMliReviewMatchesUrl());
            }
            mLIViewModel.setProgressStatus(EnumC13365n.REQUIRES_REVIEW);
            interfaceC13342a = interfaceC13342a2;
            results = mliProgressResult;
            if (mLIViewModel.isInNeedForDelay) {
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC9557a(mLIViewModel, results, interfaceC13342a, 1), 1000L);
            } else {
                mLIViewModel.showCompletionBanner(results, interfaceC13342a);
            }
            String unused = MLIViewModel.TAG;
            results.getNextRefreshInSeconds();
            nextRefreshInSeconds = results.getNextRefreshInSeconds();
            if (nextRefreshInSeconds != null) {
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0523f0(mLIViewModel, 2, interfaceC13342a), ((long) nextRefreshInSeconds.intValue()) * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
            }
            return Unit.f64582a;
            MliProgress mliProgress = (MliProgress) objMo30579K;
            if (mliProgress != null) {
                Error[] errors = mliProgress.getErrors();
                Error error = errors != null ? (Error) C10075n.m14363W(0, errors) : null;
                if (error != null) {
                    InterfaceC4124r0 interfaceC4124r0 = mLIViewModel.progressStartBannerTimer;
                    if (interfaceC4124r0 != null) {
                        C2460I.m3873a(interfaceC4124r0, "Transfer error received.");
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
                        interfaceC13342a = this.f46706g;
                        if (length > 0 && results.getProgress() <= 0.0f && action == null) {
                            InterfaceC21233l interfaceC21233l = mLIViewModel.postBannerAction;
                            String message = results.getTitle();
                            C19981l.m26525g(message, "message");
                            interfaceC21233l.invoke(new C4746e(C4746e.a.MLI_PROGRESS_INDICATOR, message, null, null, Float.valueOf(0.0f), null, null, null, null, null, 2012));
                        } else if (results.getTitle().length() > 0 && results.getProgress() > 0.0f) {
                            String unused3 = MLIViewModel.TAG;
                            results.getProgress();
                            mLIViewModel.setProgressStatus(EnumC13365n.TRANSFERRING);
                            InterfaceC4124r0 interfaceC4124r1 = mLIViewModel.progressStartBannerTimer;
                            if (interfaceC4124r1 != null) {
                                C2460I.m3873a(interfaceC4124r1, "Positive transfer progress received.");
                            }
                            mLIViewModel.setProgress(results.getProgress());
                            InterfaceC21233l interfaceC21233l2 = mLIViewModel.postBannerAction;
                            String message2 = results.getTitle();
                            Float f10 = new Float(mLIViewModel.getProgress() * 100);
                            C19981l.m26525g(message2, "message");
                            interfaceC21233l2.invoke(new C4746e(C4746e.a.MLI_PROGRESS_INDICATOR, message2, null, null, f10, null, null, null, null, null, 2012));
                        } else if (action != null) {
                            ProgressAction progressAction = ProgressAction.review;
                            if ((action == progressAction || action == ProgressAction.close) && mLIViewModel.getProgress() < 1.0f) {
                                InterfaceC21233l interfaceC21233l3 = mLIViewModel.postBannerAction;
                                String message3 = results.getTitle();
                                Float f11 = new Float(100.0f);
                                C19981l.m26525g(message3, "message");
                                interfaceC21233l3.invoke(new C4746e(C4746e.a.MLI_PROGRESS_INDICATOR, message3, null, null, f11, null, null, null, null, null, 2012));
                                mLIViewModel.isInNeedForDelay = true;
                            }
                            InterfaceC4124r0 interfaceC4124r2 = mLIViewModel.progressStartBannerTimer;
                            if (interfaceC4124r2 != null) {
                                C2460I.m3873a(interfaceC4124r2, "Positive transfer progress received.");
                            }
                            if (progressAction == action) {
                                C19412Y.m25752v(true);
                                String unused4 = MLIViewModel.TAG;
                                C15564i.m19424g();
                                C19412Y c19412y = C19412Y.f62180a;
                                this.f46700a = mLIViewModel;
                                this.f46701b = interfaceC13342a;
                                this.f46702c = results;
                                this.f46703d = 2;
                                c19412y.getClass();
                                objM25680e = C19412Y.m25741j().m25680e(C19412Y.f62204y, "", this);
                                if (objM25680e != enumC18475a) {
                                    mliProgressResult = results;
                                    interfaceC13342a2 = interfaceC13342a;
                                    if (((CharSequence) objM25680e).length() == 0) {
                                        String strM19424g2 = C15564i.m19424g();
                                        C19412Y.f62180a.getClass();
                                        C19412Y.m25741j().m25683h(C19412Y.f62204y, strM19424g2);
                                    }
                                    itemsToReview = mliProgressResult.getItemsToReview();
                                    if (itemsToReview != null) {
                                        mLIViewModel.setSongs(itemsToReview.getSongs() + itemsToReview.getMusicVideos());
                                        mLIViewModel.setAlbums(itemsToReview.getAlbums());
                                        int songs2 = mLIViewModel.getSongs();
                                        C19412Y.f62180a.getClass();
                                        C19412Y.m25741j().m25683h(C19412Y.f62165A, Integer.valueOf(songs2));
                                        C19412Y.m25741j().m25683h(C19412Y.f62200u, Integer.valueOf(mLIViewModel.getAlbums()));
                                        C4060K.m6151c(Log.d(MLIViewModel.TAG, "Songs " + mLIViewModel.getSongs() + " Albums " + mLIViewModel.getAlbums()));
                                    }
                                    bagConfigM3016b = C1787a.m3016b();
                                    if (bagConfigM3016b != null) {
                                        mLIViewModel.setMetricsActionUrl(bagConfigM3016b.getMliReviewMatchesUrl());
                                    }
                                    mLIViewModel.setProgressStatus(EnumC13365n.REQUIRES_REVIEW);
                                    interfaceC13342a = interfaceC13342a2;
                                    results = mliProgressResult;
                                }
                                return enumC18475a;
                            }
                            if (ProgressAction.close == results.getAction()) {
                                mLIViewModel.setProgressStatus(EnumC13365n.COMPLETE);
                            }
                            if (mLIViewModel.isInNeedForDelay) {
                                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC9557a(mLIViewModel, results, interfaceC13342a, 1), 1000L);
                            } else {
                                mLIViewModel.showCompletionBanner(results, interfaceC13342a);
                            }
                        }
                        String unused5 = MLIViewModel.TAG;
                        results.getNextRefreshInSeconds();
                        nextRefreshInSeconds = results.getNextRefreshInSeconds();
                        if (nextRefreshInSeconds != null) {
                            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0523f0(mLIViewModel, 2, interfaceC13342a), ((long) nextRefreshInSeconds.intValue()) * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
                        }
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mli.MLIViewModel$startMliWithDelay$1", m24904f = "MLIViewModel.kt", m24905l = {C13449BR.navTabsHeight}, m24906m = "invokeSuspend")
    public static final class C13350i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46707a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f46709c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13350i(boolean z10, Continuation<? super C13350i> continuation) {
            super(2, continuation);
            this.f46709c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MLIViewModel.this.new C13350i(this.f46709c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13350i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String mliProgressText;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46707a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f46707a = 1;
                if (C4075S.m6178b(2000L, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            BagConfig bagConfigM3016b = C1787a.m3016b();
            MLIViewModel mLIViewModel = MLIViewModel.this;
            if (bagConfigM3016b != null) {
                InterfaceC21233l interfaceC21233l = mLIViewModel.postBannerAction;
                if (this.f46709c) {
                    mliProgressText = bagConfigM3016b.getMliProgressText();
                } else {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    mliProgressText = AppleMusicApplication.C10541a.m15193a().getString(R.string.mli_start_soon);
                }
                String str = mliProgressText;
                C19981l.m26522d(str);
                interfaceC21233l.invoke(new C4746e(C4746e.a.MLI_PROGRESS_INDICATOR, str, null, null, Float.valueOf(0.0f), null, null, null, null, null, 2012));
            }
            mLIViewModel.setProgressStatus(EnumC13365n.STARTED);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mli.MLIViewModel$whenLibraryReady$1", m24904f = "MLIViewModel.kt", m24905l = {786}, m24906m = "invokeSuspend")
    public static final class C13351j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46710a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaLibrary f46711b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21222a<Unit> f46712c;

        /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$j$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC0876h {

            /* JADX INFO: renamed from: a */
            public static final a<T> f46713a = new a<>();

            @Override // p083Dh.InterfaceC0876h
            public final boolean test(Object obj) {
                MediaLibrary.MediaLibraryState it = (MediaLibrary.MediaLibraryState) obj;
                C19981l.m26525g(it, "it");
                return it == MediaLibrary.MediaLibraryState.INITIALIZED;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$j$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC0876h {

            /* JADX INFO: renamed from: a */
            public static final b<T> f46714a = new b<>();

            @Override // p083Dh.InterfaceC0876h
            public final boolean test(Object obj) {
                Boolean bool = (Boolean) obj;
                C19981l.m26522d(bool);
                return bool.booleanValue();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$j$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c<T, R> implements InterfaceC0875g {

            /* JADX INFO: renamed from: a */
            public static final c<T, R> f46715a = new c<>();

            @Override // p083Dh.InterfaceC0875g
            /* JADX INFO: renamed from: apply */
            public final Object mo32311apply(Object obj) {
                return MediaLibrary.MediaLibraryState.INITIALIZED;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.mli.MLIViewModel$j$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d<T, R> implements InterfaceC0875g {

            /* JADX INFO: renamed from: a */
            public static final d<T, R> f46716a = new d<>();

            @Override // p083Dh.InterfaceC0875g
            /* JADX INFO: renamed from: apply */
            public final Object mo32311apply(Object obj) {
                MediaLibrary.MediaLibraryState it = (MediaLibrary.MediaLibraryState) obj;
                C19981l.m26525g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13351j(MediaLibrary mediaLibrary, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super C13351j> continuation) {
            super(2, continuation);
            this.f46711b = mediaLibrary;
            this.f46712c = interfaceC21222a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13351j(this.f46711b, this.f46712c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13351j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i10 = 1;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.f46710a;
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    MediaLibrary mediaLibrary = this.f46711b;
                    AbstractC25923i abstractC25923iM32277g = new C3331l(new InterfaceC25924j[]{mediaLibrary.mo15083f().m32276f(a.f46713a), new C3334o(new C3332m(new CallableC12614a(mediaLibrary, i10)).m32276f(b.f46714a), c.f46715a)}).m32277g(C1434a.f4448a, 2);
                    abstractC25923iM32277g.getClass();
                    C3339t c3339t = new C3339t(new C3334o(new C3342w(abstractC25923iM32277g), d.f46716a), Boolean.FALSE);
                    this.f46710a = 1;
                    obj = C15515P0.m19376a(c3339t, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                Boolean bool = (Boolean) obj;
                C19981l.m26522d(bool);
                if (bool.booleanValue()) {
                    this.f46712c.invoke();
                    return Unit.f64582a;
                }
                String unused = MLIViewModel.TAG;
                return Unit.f64582a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused2) {
                String unused3 = MLIViewModel.TAG;
                return Unit.f64582a;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLIViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.closeReason = -1;
        this.postJsLiveData = new SingleLiveEventObservable<>();
        this.postBannerAction = new C4368a(2);
        this.progressStatus = EnumC13365n.UNKNOWN;
        this.isLifecycleStarted = true;
        this.mediaApi = C8535l.m11031b(new C5060f(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callBridgeReply(Object payload) {
        String string;
        if (payload instanceof C13358g) {
            string = replyJson.m25053d(C13358g.Companion.serializer(), payload);
        } else if (payload instanceof C13356e) {
            string = replyJson.m25053d(C13356e.Companion.serializer(), payload);
        } else {
            payload.getClass();
            string = payload.toString();
        }
        this.postJsLiveData.postValue(C1364j.m2297c("javascript:bridgeReply('", string, "');"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteSessionId() {
        this.sessionId = null;
        C19412Y.f62180a.getClass();
        C19412Y.m25741j().m25683h(C19412Y.f62205z, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getLang() {
        return C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC24474a getMediaApi() {
        return (InterfaceC24474a) this.mediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC24474a mediaApi_delegate$lambda$1() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit parseJson$lambda$14(C18812g Json) {
        C19981l.m26525g(Json, "$this$Json");
        Json.f60472c = true;
        Json.f60473d = true;
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit postBannerAction$lambda$0(C4746e c4746e) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit postInitialTransferBanner$lambda$11(WeakReference weakReference, MLIViewModel mLIViewModel) {
        InterfaceC13342a interfaceC13342a = (InterfaceC13342a) weakReference.get();
        if (interfaceC13342a == null) {
            return Unit.f64582a;
        }
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b == null) {
            return Unit.f64582a;
        }
        if (!bagConfigM3016b.getIsMliEnabled()) {
            return Unit.f64582a;
        }
        mLIViewModel.metricsActionUrl = bagConfigM3016b.getMliEntryUrl();
        InterfaceC21233l<? super C4746e, Unit> interfaceC21233l = mLIViewModel.postBannerAction;
        String title = bagConfigM3016b.getMliEntryBannerTitle();
        C2073Q c2073q = new C2073Q(interfaceC13342a, 4);
        C0693h0 c0693h0 = new C0693h0(mLIViewModel, 6);
        String str = mLIViewModel.metricsActionUrl;
        C19981l.m26525g(title, "title");
        C4746e.a aVar = C4746e.a.MLI_INITIATE_IMPORT;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        interfaceC21233l.invoke(new C4746e(aVar, title, null, AppleMusicApplication.C10541a.m15193a().getString(R.string.mli_entry_action_text), null, c2073q, c0693h0, null, str, null, 1312));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit postInitialTransferBanner$lambda$11$lambda$10(MLIViewModel mLIViewModel) {
        C19412Y.f62180a.getClass();
        C19412Y.m25741j().m25683h(C19412Y.f62198s, Boolean.TRUE);
        mLIViewModel.postBannerAction.invoke(null);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit postInitialTransferBanner$lambda$11$lambda$9(InterfaceC13342a interfaceC13342a) {
        interfaceC13342a.mo15805t();
        C19412Y.f62180a.getClass();
        C19412Y.m25741j().m25683h(C19412Y.f62198s, Boolean.TRUE);
        return Unit.f64582a;
    }

    private final void presentErrorAlert(String replyId, Integer payloadReason) {
        InterfaceC13344c interfaceC13344c;
        if (!this.isLifecycleStarted || (interfaceC13344c = this.callback) == null) {
            return;
        }
        interfaceC13344c.mo16952h(replyId, payloadReason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit replyJson$lambda$15(C18812g Json) {
        C19981l.m26525g(Json, "$this$Json");
        Json.f60470a = true;
        Json.f60472c = true;
        Json.f60473d = true;
        return Unit.f64582a;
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
        BagConfig bagConfigM3016b;
        boolean z10;
        AbstractC4310e.a<String> aVar;
        String str;
        boolean z11;
        long jBetween;
        int mliBannerDays;
        Integer numValueOf;
        boolean z12;
        int iIntValue;
        AbstractC4310e abstractC4310e;
        boolean zBooleanValue;
        boolean z13;
        Boolean bool;
        Application context = getApplication();
        C15564i c15564i = C15564i.f52666a;
        C19981l.m26525g(context, "context");
        if (C15564i.m19440w(context)) {
            C19419b.f62274a.getClass();
            if (((Number) C19419b.m25773a().m25679d(C19419b.f62279f, -1)).intValue() != -1) {
                if (!C15564i.m19442y(context) && (bagConfigM3016b = C1787a.m3016b()) != null && bagConfigM3016b.getMliShowInitialBanner()) {
                    C19412Y.f62180a.getClass();
                    if (((Boolean) C19412Y.m25741j().m25679d(C19412Y.f62198s, Boolean.FALSE)).booleanValue()) {
                        z10 = false;
                    } else {
                        C4777a.f15977a.getClass();
                        C19418a1.f62237a.getClass();
                        abstractC4310e = (AbstractC4310e) C19418a1.f62235H.getValue();
                        if (abstractC4310e != null || (bool = (Boolean) abstractC4310e.mo6534c(C19418a1.f62258v)) == null) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                        if (!zBooleanValue || (C4777a.m7056j() && C19418a1.m25763d())) {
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
                        C19374E0 c19374e0M25741j = C19412Y.m25741j();
                        aVar = C19412Y.f62203x;
                        str = (String) c19374e0M25741j.m25679d(aVar, "");
                        if (str.length() > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            try {
                                ChronoUnit chronoUnit = ChronoUnit.DAYS;
                                LocalDate localDateM19425h = C15564i.m19425h(str);
                                LocalDate localDateNow = LocalDate.now();
                                C19981l.m26524f(localDateNow, "now(...)");
                                jBetween = chronoUnit.between(localDateM19425h, localDateNow);
                            } catch (Exception unused) {
                            }
                        } else {
                            C19412Y.m25741j().m25683h(aVar, C15564i.m19424g());
                            jBetween = 0;
                        }
                        mliBannerDays = bagConfigM3016b.getMliBannerDays();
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
        } else if (!C15564i.m19442y(context)) {
            C19412Y.f62180a.getClass();
            if (((Boolean) C19412Y.m25741j().m25679d(C19412Y.f62198s, Boolean.FALSE)).booleanValue()) {
                C4777a.f15977a.getClass();
                C19418a1.f62237a.getClass();
                abstractC4310e = (AbstractC4310e) C19418a1.f62235H.getValue();
                if (abstractC4310e != null) {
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
                C19374E0 c19374e0M25741j2 = C19412Y.m25741j();
                aVar = C19412Y.f62203x;
                str = (String) c19374e0M25741j2.m25679d(aVar, "");
                if (str.length() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    ChronoUnit chronoUnit2 = ChronoUnit.DAYS;
                    LocalDate localDateM19425h2 = C15564i.m19425h(str);
                    LocalDate localDateNow2 = LocalDate.now();
                    C19981l.m26524f(localDateNow2, "now(...)");
                    jBetween = chronoUnit2.between(localDateM19425h2, localDateNow2);
                } else {
                    C19412Y.m25741j().m25683h(aVar, C15564i.m19424g());
                    jBetween = 0;
                }
                mliBannerDays = bagConfigM3016b.getMliBannerDays();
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
    public final void showCompletionBanner(final MliProgress.MliProgressResult result, final InterfaceC13342a listener) {
        String str;
        String str2;
        final ProgressAction action = result.getAction();
        InterfaceC21233l<? super C4746e, Unit> interfaceC21233l = this.postBannerAction;
        String title = result.getTitle();
        String desc = result.getSubtitle();
        String actionStr = result.getActionString();
        C13360i c13360i = new C13360i(action, this, listener, result, 0);
        InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: com.apple.android.music.mli.j
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return MLIViewModel.showCompletionBanner$lambda$7(action, listener, this, result);
            }
        };
        int i10 = action == null ? -1 : C13345d.f46683b[action.ordinal()];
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
        int i11 = action2 != null ? C13345d.f46683b[action2.ordinal()] : -1;
        if (i11 == 1) {
            str3 = "mli_error";
        } else if (i11 == 2) {
            str3 = "mli_complete";
        } else if (i11 == 3) {
            str3 = "mli_review";
        }
        String str5 = str3;
        C19981l.m26525g(title, "title");
        C19981l.m26525g(desc, "desc");
        C19981l.m26525g(actionStr, "actionStr");
        interfaceC21233l.invoke(new C4746e(C4746e.a.MLI_COMPLETION, title, desc, actionStr, null, c13360i, interfaceC21222a, str, str4, str5, 36));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCompletionBanner$lambda$6(ProgressAction progressAction, MLIViewModel mLIViewModel, InterfaceC13342a interfaceC13342a, MliProgress.MliProgressResult mliProgressResult) {
        int i10 = progressAction == null ? -1 : C13345d.f46683b[progressAction.ordinal()];
        if (i10 == 1) {
            mLIViewModel.reset();
            interfaceC13342a.mo15805t();
        } else if (i10 == 2) {
            C19412Y.m25750t(false);
            interfaceC13342a.mo15800l();
            mLIViewModel.deleteSessionId();
        } else if (i10 == 3 && mliProgressResult.getItemsToReview() != null) {
            interfaceC13342a.mo15798j();
        }
        mLIViewModel.postBannerAction.invoke(null);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCompletionBanner$lambda$7(ProgressAction progressAction, InterfaceC13342a interfaceC13342a, MLIViewModel mLIViewModel, MliProgress.MliProgressResult mliProgressResult) {
        if (progressAction == ProgressAction.close) {
            interfaceC13342a.mo15800l();
            mLIViewModel.deleteSessionId();
        } else if (progressAction == ProgressAction.start) {
            mLIViewModel.reset();
        }
        if (C19412Y.m25746p()) {
            interfaceC13342a.mo15806x(mliProgressResult.getDismissTitle(), mliProgressResult.getDismissSubtitle());
        } else {
            mLIViewModel.postBannerAction.invoke(null);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startMli(InterfaceC13342a listener) {
        String str = this.sessionId;
        if (str != null) {
            InterfaceC20601a interfaceC20601aM26781f = C4446c.m6770h().m26781f();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            if (((C20602b) interfaceC20601aM26781f).mo27165h(AppleMusicApplication.C10541a.m15193a())) {
                C4101g.m6221c(C9161c0.m12808a(this), null, null, new C13349h(str, this, listener, null), 3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startMliWithDelay$lambda$3$lambda$2(MLIViewModel mLIViewModel, boolean z10, InterfaceC13342a interfaceC13342a, Throwable th2) {
        mLIViewModel.progressStartBannerTimer = null;
        if (z10) {
            mLIViewModel.startMli(interfaceC13342a);
        }
        if (th2 != null) {
            boolean z11 = th2 instanceof CancellationException;
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startProgressBanner$lambda$12(WeakReference weakReference, String str, MLIViewModel mLIViewModel) {
        InterfaceC13342a interfaceC13342a = (InterfaceC13342a) weakReference.get();
        if (interfaceC13342a == null) {
            return Unit.f64582a;
        }
        mLIViewModel.sessionId = str;
        mLIViewModel.postBannerAction.invoke(null);
        mLIViewModel.startMliWithDelay(interfaceC13342a);
        return Unit.f64582a;
    }

    private final void whenLibraryReady(InterfaceC21222a<Unit> block) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        if (((C10503a) mediaLibraryM15114d0).isReady()) {
            block.invoke();
        } else {
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C13351j(mediaLibraryM15114d0, block, null), 3);
        }
    }

    public final void close() {
        InterfaceC13344c interfaceC13344c;
        if (this.isLifecycleStarted && (interfaceC13344c = this.callback) != null) {
            interfaceC13344c.mo16946a();
        }
        this.closeReason = -1;
    }

    public final InterfaceC13366o evaluateResumeAction() {
        String strM25742k = C19412Y.m25742k();
        return (strM25742k.length() <= 0 || C19412Y.m25746p()) ? InterfaceC13366o.a.f46762a : new InterfaceC13366o.c(strM25742k);
    }

    public final InterfaceC13366o evaluateStartupAction() {
        BagConfig bagConfigM3016b;
        String strM25742k = C19412Y.m25742k();
        boolean zM25746p = C19412Y.m25746p();
        int length = strM25742k.length();
        InterfaceC13366o.a aVar = InterfaceC13366o.a.f46762a;
        if (length == 0) {
            if (shouldShowInitialTransferBanner()) {
                return InterfaceC13366o.b.f46763a;
            }
        } else {
            if (!zM25746p) {
                return new InterfaceC13366o.c(strM25742k);
            }
            C19412Y c19412y = C19412Y.f62180a;
            c19412y.getClass();
            C19374E0 c19374e0M25741j = C19412Y.m25741j();
            AbstractC4310e.a<String> aVar2 = C19412Y.f62204y;
            String str = (String) c19374e0M25741j.m25679d(aVar2, "");
            if (str.length() != 0 && (bagConfigM3016b = C1787a.m3016b()) != null) {
                try {
                    ChronoUnit chronoUnit = ChronoUnit.DAYS;
                    LocalDate localDateM19425h = C15564i.m19425h(str);
                    LocalDate localDateNow = LocalDate.now();
                    C19981l.m26524f(localDateNow, "now(...)");
                    long jBetween = chronoUnit.between(localDateM19425h, localDateNow);
                    int mliReviewDays = bagConfigM3016b.getMliReviewDays();
                    Integer numValueOf = Integer.valueOf(mliReviewDays);
                    if (mliReviewDays == 0) {
                        numValueOf = null;
                    }
                    if (jBetween > (numValueOf != null ? numValueOf.intValue() : 30)) {
                        c19412y.getClass();
                        C19412Y.m25741j().m25683h(aVar2, null);
                        C19412Y.m25752v(false);
                        this.sessionId = strM25742k;
                        reset();
                        return aVar;
                    }
                    c19412y.getClass();
                    if (!((Boolean) C19412Y.m25741j().m25679d(C19412Y.f62199t, Boolean.FALSE)).booleanValue()) {
                        return new InterfaceC13366o.c(strM25742k);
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

    public final EnumC13365n getProgressStatus() {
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

    public final void onNetworkRestarted(InterfaceC13342a listener) {
        C19981l.m26525g(listener, "listener");
        startMli(listener);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onNetworkStateChanged(boolean z10, InterfaceC13342a interfaceC13342a, Continuation<? super Unit> continuation) {
        C13346e c13346e;
        if (continuation instanceof C13346e) {
            c13346e = (C13346e) continuation;
            int i10 = c13346e.f46689f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c13346e.f46689f = i10 - Integer.MIN_VALUE;
            } else {
                c13346e = new C13346e(continuation);
            }
        } else {
            c13346e = new C13346e(continuation);
        }
        Object objM25680e = c13346e.f46687d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c13346e.f46689f;
        if (i11 == 0) {
            C8541r.m11034b(objM25680e);
            C19412Y c19412y = C19412Y.f62180a;
            c13346e.f46684a = this;
            c13346e.f46685b = interfaceC13342a;
            c13346e.f46686c = z10;
            c13346e.f46689f = 1;
            c19412y.getClass();
            objM25680e = C19412Y.m25741j().m25680e(C19412Y.f62205z, "", c13346e);
            if (objM25680e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c13346e.f46686c;
            interfaceC13342a = c13346e.f46685b;
            this = c13346e.f46684a;
            C8541r.m11034b(objM25680e);
        }
        if (((CharSequence) objM25680e).length() == 0) {
            return Unit.f64582a;
        }
        if (z10) {
            this.onNetworkRestarted(interfaceC13342a);
        } else {
            this.onNoNetwork();
        }
        return Unit.f64582a;
    }

    public final void onNoNetwork() {
        InterfaceC21233l<? super C4746e, Unit> interfaceC21233l = this.postBannerAction;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        interfaceC21233l.invoke(new C4746e(C4746e.a.MLI_CONNECTIVITY, C2521r.m4026e(R.string.mli_network_error_title, "getString(...)"), C2521r.m4026e(R.string.mli_network_error_message, "getString(...)"), null, null, null, null, null, null, null, 2036));
    }

    public final void parseData(String data) {
        InterfaceC13344c interfaceC13344c;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        ITunesAuthApiImpl iTunesAuthApiImpl = new ITunesAuthApiImpl(AppleMusicApplication.C10541a.m15193a(), new C0277h());
        if (data == null || data.length() == 0) {
            return;
        }
        AbstractC18808c abstractC18808c = parseJson;
        abstractC18808c.getClass();
        C13357f c13357f = (C13357f) abstractC18808c.m25051b(C13357f.Companion.serializer(), data);
        Objects.toString(c13357f.f46728a);
        C13357f.b bVar = c13357f.f46728a;
        int i10 = bVar == null ? -1 : C13345d.f46682a[bVar.ordinal()];
        String str = c13357f.f46730c;
        if (i10 == 1) {
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C13347f(iTunesAuthApiImpl, c13357f.f46733f, c13357f.f46734g, c13357f.f46732e, str, this, null), 3);
            return;
        }
        Integer num = c13357f.f46731d;
        if (i10 == 2) {
            this.closeReason = num != null ? num.intValue() : -1;
            String str2 = c13357f.f46729b;
            if (str2 != null || !C19981l.m26521c(str2, "null")) {
                this.sessionId = str2;
            }
            int i11 = this.closeReason;
            if (i11 == 1 || i11 == 2) {
                this.progressStatus = EnumC13365n.REVIEWED;
                C19412Y.m25752v(false);
                C19412Y.m25750t(true);
            } else if (i11 == 4) {
                C19412Y.m25752v(false);
                C19412Y.m25750t(true);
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
        if (num != null && num.intValue() == 20 && this.isLifecycleStarted && (interfaceC13344c = this.callback) != null) {
            C19981l.m26522d(str);
            interfaceC13344c.mo16951g(str);
        }
    }

    public final void postInitialTransferBanner(InterfaceC13342a listener) {
        C19981l.m26525g(listener, "listener");
        whenLibraryReady(new C5790a0(new WeakReference(listener), 1, this));
    }

    public final void reset() {
        String str = this.sessionId;
        this.sessionId = null;
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C13348g(str, this, null), 3);
    }

    public final void sendCloseButtonClickNotification(String replyId, Integer reply) {
        setSimpleResponse(reply, replyId);
    }

    public final void setAlbums(int i10) {
        this.albums = i10;
    }

    public final void setBannerHandler(InterfaceC21233l<? super C4746e, Unit> action) {
        C19981l.m26525g(action, "action");
        this.postBannerAction = action;
    }

    public final void setCallLog(int i10) {
        this.callLog = i10;
    }

    public final void setCallbacks(InterfaceC13344c callback) {
        C19981l.m26525g(callback, "callback");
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

    public final void setProgressStatus(EnumC13365n enumC13365n) {
        C19981l.m26525g(enumC13365n, "<set-?>");
        this.progressStatus = enumC13365n;
    }

    public final void setServiceAuthParams(String params) {
        if (this.authenticatonSessionFinishedReplyId != null) {
            C13358g c13358g = new C13358g();
            C13358g.c cVar = new C13358g.c();
            c13358g.f46736a = cVar;
            cVar.f46741c = C0001b.m5e("?", params);
            c13358g.f46737b = this.authenticatonSessionFinishedReplyId;
            callBridgeReply(c13358g);
        }
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setSimpleResponse(Integer response, String replyIdentifier) {
        C13356e c13356e = new C13356e();
        if (response == null) {
            response = 0;
        }
        c13356e.f46723a = response;
        if (replyIdentifier == null) {
            replyIdentifier = "";
        }
        c13356e.f46724b = replyIdentifier;
        callBridgeReply(c13356e);
    }

    public final void setSongs(int i10) {
        this.songs = i10;
    }

    public final void startFlow(InterfaceC13342a listener) {
        C19981l.m26525g(listener, "listener");
        BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
        if (bagConfigLastBagConfig == null || !bagConfigLastBagConfig.getIsMliEnabled()) {
            listener.mo15802m();
            return;
        }
        C4777a.f15977a.getClass();
        if (!C4777a.m7054h()) {
            String mliKBArticleLink = bagConfigLastBagConfig.getMliKBArticleLink();
            if (mliKBArticleLink != null) {
                listener.mo15790C(mliKBArticleLink);
                return;
            } else {
                listener.mo15802m();
                return;
            }
        }
        String strM25742k = C19412Y.m25742k();
        if (strM25742k.length() == 0) {
            listener.mo15805t();
        } else if (C19412Y.m25746p()) {
            listener.mo15798j();
        } else {
            startProgressBanner(strM25742k, listener);
        }
    }

    public final void startMliWithDelay(final InterfaceC13342a listener) {
        C19981l.m26525g(listener, "listener");
        if (this.sessionId != null) {
            C19412Y.f62180a.getClass();
            final boolean zBooleanValue = ((Boolean) C19412Y.m25741j().m25679d(C19412Y.f62199t, Boolean.FALSE)).booleanValue();
            if (!zBooleanValue) {
                C19412Y.m25752v(false);
            }
            if (this.progressStartBannerTimer == null) {
                C4059J0 c4059j0M6221c = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C13350i(zBooleanValue, null), 3);
                c4059j0M6221c.mo6129G(new InterfaceC21233l() { // from class: com.apple.android.music.mli.h
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return MLIViewModel.startMliWithDelay$lambda$3$lambda$2(this.f46743a, zBooleanValue, listener, (Throwable) obj);
                    }
                });
                this.progressStartBannerTimer = c4059j0M6221c;
            }
            if (!zBooleanValue) {
                startMli(listener);
            }
            C19412Y.m25750t(false);
        }
    }

    public final void startProgressBanner(String sessionId, InterfaceC13342a listener) {
        C19981l.m26525g(sessionId, "sessionId");
        C19981l.m26525g(listener, "listener");
        whenLibraryReady(new C4266y(new WeakReference(listener), sessionId, this, 1));
    }
}
