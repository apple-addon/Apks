package com.apple.android.music.commerce.billing.network;

import B9.a;
import D1.v;
import G7.b;
import J3.F;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import gk.m;
import gk.y;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.H;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p455w9.C6592b;
import p474x9.C6790d1;
import p495y9.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00016B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010!\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u0010.\u001a\n -*\u0004\u0018\u00010,0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;", "Lcom/apple/android/music/commerce/billing/network/ITunesAuthApi;", "LG7/b$a;", "Landroid/content/Context;", "context", "LB9/a;", "tokenProvider", "<init>", "(Landroid/content/Context;LB9/a;)V", "", "getDSID", "()J", "", "getUserAgent", "()Ljava/lang/String;", "", "getCommonHeaders", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CarPlaybackEvent.CLIENT_ID, "scope", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "getBabyToken", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "httpStatusCode", "", "shouldRetryApiCall", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Ljava/lang/Class;", "cls", "LJ7/a;", "exception", "responseFromException", "(Ljava/lang/Class;LJ7/a;)Ljava/lang/Object;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "LB9/a;", Event.USER_AGENT, "Ljava/lang/String;", "LG7/b;", "api", "LG7/b;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "executorService", "Ljava/util/concurrent/ExecutorService;", "Lw9/b;", "cookieJar", "Lw9/b;", "Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;", "iTunesAuthApi", "Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ITunesAuthApiImpl implements ITunesAuthApi, b.a {
    private static final int NUMBER_OF_THREADS = 2;
    private static final String TAG = "ITunesAuthApi";
    private b api;
    private final Context context;
    private final C6592b cookieJar;
    private final ExecutorService executorService;
    private final ITunesOkHttpApiImpl iTunesAuthApi;
    private final a tokenProvider;
    private String userAgent;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl", f = "ITunesAuthApiImpl.kt", l = {BR.hasArtistLink, BR.heroArtwork, BR.hideEllipse, BR.highlighted}, m = "getBabyToken")
    public static final class AnonymousClass1 extends c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ITunesAuthApiImpl.this.getBabyToken(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$2", f = "ITunesAuthApiImpl.kt", l = {59, 59}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements l<Continuation<? super ITunesAuthBaseResponse>, Object> {
        final /* synthetic */ String $clientId;
        final /* synthetic */ String $scope;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$clientId = str;
            this.$scope = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ITunesAuthApiImpl.this.new AnonymousClass2(this.$clientId, this.$scope, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            ITunesOkHttpApiImpl iTunesOkHttpApiImpl;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                iTunesOkHttpApiImpl = ITunesAuthApiImpl.this.iTunesAuthApi;
                ITunesAuthApiImpl iTunesAuthApiImpl = ITunesAuthApiImpl.this;
                this.L$0 = iTunesOkHttpApiImpl;
                this.label = 1;
                obj = iTunesAuthApiImpl.getCommonHeaders(this);
                if (obj != aVar) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            iTunesOkHttpApiImpl = (ITunesOkHttpApiImpl) this.L$0;
            r.b(obj);
            String str = this.$clientId;
            kotlin.jvm.internal.l.d(str);
            String str2 = this.$scope;
            kotlin.jvm.internal.l.d(str2);
            this.L$0 = null;
            this.label = 2;
            Object babyToken = iTunesOkHttpApiImpl.getBabyToken((Map) obj, str, str2, this);
            return babyToken == aVar ? aVar : babyToken;
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super ITunesAuthBaseResponse> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getCommonHeaders$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl", f = "ITunesAuthApiImpl.kt", l = {142}, m = "getCommonHeaders")
    public static final class C33511 extends c {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C33511(Continuation<? super C33511> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ITunesAuthApiImpl.this.getCommonHeaders(this);
        }
    }

    public ITunesAuthApiImpl(Context context, a tokenProvider) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(tokenProvider, "tokenProvider");
        this.context = context;
        this.tokenProvider = tokenProvider;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        this.api = new b(AppleMusicApplication.a.a(), this);
        this.executorService = Executors.newFixedThreadPool(2);
        C6592b c6592b = new C6592b();
        this.cookieJar = c6592b;
        this.iTunesAuthApi = new ITunesOkHttpApiImpl(new k(null, false, c6592b, null, BR.isPreviewPlaying));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getCommonHeaders(Continuation<? super Map<String, String>> continuation) {
        C33511 c33511;
        HashMap map;
        if (continuation instanceof C33511) {
            c33511 = (C33511) continuation;
            int i10 = c33511.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c33511.label = i10 - Integer.MIN_VALUE;
            } else {
                c33511 = new C33511(continuation);
            }
        } else {
            c33511 = new C33511(continuation);
        }
        Object obj = c33511.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c33511.label;
        if (i11 == 0) {
            r.b(obj);
            HashMap map2 = new HashMap();
            long dsid = getDSID();
            map2.put(AppleHeaderName.XDsid, String.valueOf(dsid));
            String userAgent = getUserAgent();
            if (userAgent != null) {
                map2.put(AppleHeaderName.UserAgent, userAgent);
            }
            try {
                map2.put(AppleHeaderName.XAppleStoreFront, v.e().k());
            } catch (Exception unused) {
            }
            a aVar2 = this.tokenProvider;
            c33511.L$0 = map2;
            c33511.L$1 = userAgent;
            c33511.J$0 = dsid;
            c33511.label = 1;
            Object objB = aVar2.b(c33511);
            if (objB == aVar) {
                return aVar;
            }
            obj = objB;
            map = map2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (HashMap) c33511.L$0;
            r.b(obj);
        }
        map.put("Authorization", "Bearer " + obj);
        Objects.toString(map);
        return map;
    }

    private final long getDSID() {
        return F.b();
    }

    private final String getUserAgent() {
        if (this.userAgent == null) {
            Oc.c.h();
            this.userAgent = p243lb.a.j();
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

    @Override // G7.b.a
    public <T> T responseFromException(Class<T> cls, J7.a exception) {
        p044bk.c cVarSerializer;
        Object objB;
        kotlin.jvm.internal.l.g(cls, "cls");
        kotlin.jvm.internal.l.g(exception, "exception");
        exception.getMessage();
        String message = exception.getMessage();
        if (message == null) {
            return null;
        }
        gk.r rVar = C6790d1.a.f83405a;
        if (cls.equals(MediaApiResponse.class)) {
            cVarSerializer = MediaApiResponse.INSTANCE.serializer();
            kotlin.jvm.internal.l.e(cVarSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.responseFromException>");
        } else if (cls.equals(MediaEntity.class)) {
            cVarSerializer = MediaEntity.INSTANCE.serializer();
            kotlin.jvm.internal.l.e(cVarSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.responseFromException>");
        } else {
            if (!cls.equals(ITunesAuthBaseResponse.class)) {
                return null;
            }
            cVarSerializer = ITunesAuthBaseResponse.INSTANCE.serializer();
            kotlin.jvm.internal.l.e(cVarSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.responseFromException>");
        }
        try {
            try {
                Object objE = rVar.e(message);
                objB = objE instanceof y ? rVar.a(cVarSerializer, new y(H.w((Map) objE, new Pair("responseCode", m.b(0))))) : rVar.b(cVarSerializer, message);
            } catch (Exception unused) {
                objB = rVar.b(cVarSerializer, message);
            }
            return (T) objB;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // G7.b.a
    public Object shouldRetryApiCall(int i10, Continuation<? super Boolean> continuation) {
        boolean z10 = true;
        if (i10 != 401 && (i10 == 403 || i10 != 503)) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
