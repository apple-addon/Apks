package com.apple.android.music.commerce.billing.network;

import ai.C8541r;
import android.content.Context;
import bi.C10056H;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import p031B9.InterfaceC0270a;
import p067D1.C0767v;
import p137G7.C1574b;
import p195J3.C2454F;
import p199J7.C2849a;
import p306Oc.C4446c;
import p569bk.InterfaceC10091c;
import p660gk.C18818m;
import p660gk.C18823r;
import p660gk.C18830y;
import p803oi.InterfaceC21233l;
import p929w9.C24478b;
import p950x9.C25009d1;
import p972y9.C25345k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00016B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010!\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u0010.\u001a\n -*\u0004\u0018\u00010,0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;", "Lcom/apple/android/music/commerce/billing/network/ITunesAuthApi;", "LG7/b$a;", "Landroid/content/Context;", "context", "LB9/a;", "tokenProvider", "<init>", "(Landroid/content/Context;LB9/a;)V", "", "getDSID", "()J", "", "getUserAgent", "()Ljava/lang/String;", "", "getCommonHeaders", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CarPlaybackEvent.CLIENT_ID, "scope", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "getBabyToken", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "httpStatusCode", "", "shouldRetryApiCall", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Ljava/lang/Class;", "cls", "LJ7/a;", "exception", "responseFromException", "(Ljava/lang/Class;LJ7/a;)Ljava/lang/Object;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "LB9/a;", Event.USER_AGENT, "Ljava/lang/String;", "LG7/b;", "api", "LG7/b;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "executorService", "Ljava/util/concurrent/ExecutorService;", "Lw9/b;", "cookieJar", "Lw9/b;", "Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;", "iTunesAuthApi", "Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ITunesAuthApiImpl implements ITunesAuthApi, C1574b.a {
    private static final int NUMBER_OF_THREADS = 2;
    private static final String TAG = "ITunesAuthApi";
    private C1574b api;
    private final Context context;
    private final C24478b cookieJar;
    private final ExecutorService executorService;
    private final ITunesOkHttpApiImpl iTunesAuthApi;
    private final InterfaceC0270a tokenProvider;
    private String userAgent;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl", m24904f = "ITunesAuthApiImpl.kt", m24905l = {C13449BR.hasArtistLink, C13449BR.heroArtwork, C13449BR.hideEllipse, C13449BR.highlighted}, m24906m = "getBabyToken")
    public static final class C112791 extends AbstractC18775c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C112791(Continuation<? super C112791> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ITunesAuthApiImpl.this.getBabyToken(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m26487d2 = {"<anonymous>", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$2", m24904f = "ITunesAuthApiImpl.kt", m24905l = {59, 59}, m24906m = "invokeSuspend")
    public static final class C112802 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super ITunesAuthBaseResponse>, Object> {
        final /* synthetic */ String $clientId;
        final /* synthetic */ String $scope;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C112802(String str, String str2, Continuation<? super C112802> continuation) {
            super(1, continuation);
            this.$clientId = str;
            this.$scope = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ITunesAuthApiImpl.this.new C112802(this.$clientId, this.$scope, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            ITunesOkHttpApiImpl iTunesOkHttpApiImpl;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                iTunesOkHttpApiImpl = ITunesAuthApiImpl.this.iTunesAuthApi;
                ITunesAuthApiImpl iTunesAuthApiImpl = ITunesAuthApiImpl.this;
                this.L$0 = iTunesOkHttpApiImpl;
                this.label = 1;
                obj = iTunesAuthApiImpl.getCommonHeaders(this);
                if (obj != enumC18475a) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            iTunesOkHttpApiImpl = (ITunesOkHttpApiImpl) this.L$0;
            C8541r.m11034b(obj);
            String str = this.$clientId;
            C19981l.m26522d(str);
            String str2 = this.$scope;
            C19981l.m26522d(str2);
            this.L$0 = null;
            this.label = 2;
            Object babyToken = iTunesOkHttpApiImpl.getBabyToken((Map) obj, str, str2, this);
            return babyToken == enumC18475a ? enumC18475a : babyToken;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super ITunesAuthBaseResponse> continuation) {
            return ((C112802) create(continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getCommonHeaders$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl", m24904f = "ITunesAuthApiImpl.kt", m24905l = {142}, m24906m = "getCommonHeaders")
    public static final class C112811 extends AbstractC18775c {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C112811(Continuation<? super C112811> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ITunesAuthApiImpl.this.getCommonHeaders(this);
        }
    }

    public ITunesAuthApiImpl(Context context, InterfaceC0270a tokenProvider) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(tokenProvider, "tokenProvider");
        this.context = context;
        this.tokenProvider = tokenProvider;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.api = new C1574b(AppleMusicApplication.C10541a.m15193a(), this);
        this.executorService = Executors.newFixedThreadPool(2);
        C24478b c24478b = new C24478b();
        this.cookieJar = c24478b;
        this.iTunesAuthApi = new ITunesOkHttpApiImpl(new C25345k(null, false, c24478b, null, C13449BR.isPreviewPlaying));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getCommonHeaders(Continuation<? super Map<String, String>> continuation) {
        C112811 c112811;
        HashMap map;
        if (continuation instanceof C112811) {
            c112811 = (C112811) continuation;
            int i10 = c112811.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c112811.label = i10 - Integer.MIN_VALUE;
            } else {
                c112811 = new C112811(continuation);
            }
        } else {
            c112811 = new C112811(continuation);
        }
        Object obj = c112811.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c112811.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            HashMap map2 = new HashMap();
            long dsid = getDSID();
            map2.put(AppleHeaderName.XDsid, String.valueOf(dsid));
            String userAgent = getUserAgent();
            if (userAgent != null) {
                map2.put(AppleHeaderName.UserAgent, userAgent);
            }
            try {
                map2.put(AppleHeaderName.XAppleStoreFront, C0767v.m1394e().m26799k());
            } catch (Exception unused) {
            }
            InterfaceC0270a interfaceC0270a = this.tokenProvider;
            c112811.L$0 = map2;
            c112811.L$1 = userAgent;
            c112811.J$0 = dsid;
            c112811.label = 1;
            Object objMo524b = interfaceC0270a.mo524b(c112811);
            if (objMo524b == enumC18475a) {
                return enumC18475a;
            }
            obj = objMo524b;
            map = map2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (HashMap) c112811.L$0;
            C8541r.m11034b(obj);
        }
        map.put("Authorization", "Bearer " + obj);
        Objects.toString(map);
        return map;
    }

    private final long getDSID() {
        return C2454F.m3864b();
    }

    private final String getUserAgent() {
        if (this.userAgent == null) {
            C4446c.m6770h();
            this.userAgent = C20306a.m26775j();
        }
        return this.userAgent;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0111 -> B:48:0x0115). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0150 -> B:50:0x011d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0181 -> B:50:0x011d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.apple.android.music.commerce.billing.network.ITunesAuthApi
    public java.lang.Object getBabyToken(java.lang.String r13, java.lang.String r14, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r15) {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.getBabyToken(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // p137G7.C1574b.a
    public <T> T responseFromException(Class<T> cls, C2849a exception) {
        InterfaceC10091c interfaceC10091cSerializer;
        Object objM25051b;
        C19981l.m26525g(cls, "cls");
        C19981l.m26525g(exception, "exception");
        exception.getMessage();
        String message = exception.getMessage();
        if (message == null) {
            return null;
        }
        C18823r c18823r = C25009d1.a.f85259a;
        if (cls.equals(MediaApiResponse.class)) {
            interfaceC10091cSerializer = MediaApiResponse.INSTANCE.serializer();
            C19981l.m26523e(interfaceC10091cSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.responseFromException>");
        } else if (cls.equals(MediaEntity.class)) {
            interfaceC10091cSerializer = MediaEntity.INSTANCE.serializer();
            C19981l.m26523e(interfaceC10091cSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.responseFromException>");
        } else {
            if (!cls.equals(ITunesAuthBaseResponse.class)) {
                return null;
            }
            interfaceC10091cSerializer = ITunesAuthBaseResponse.INSTANCE.serializer();
            C19981l.m26523e(interfaceC10091cSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.responseFromException>");
        }
        try {
            try {
                Object objM25054e = c18823r.m25054e(message);
                objM25051b = objM25054e instanceof C18830y ? c18823r.m25050a(interfaceC10091cSerializer, new C18830y(C10056H.m14328w((Map) objM25054e, new Pair("responseCode", C18818m.m25060b(0))))) : c18823r.m25051b(interfaceC10091cSerializer, message);
            } catch (Exception unused) {
                objM25051b = c18823r.m25051b(interfaceC10091cSerializer, message);
            }
            return (T) objM25051b;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p137G7.C1574b.a
    public Object shouldRetryApiCall(int i10, Continuation<? super Boolean> continuation) {
        boolean z10 = true;
        if (i10 != 401 && (i10 == 403 || i10 != 503)) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
