package com.apple.android.music.replay;

import G4.A;
import Gj.w;
import J3.C1344j;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Pj.k;
import Pj.v;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import androidx.core.content.FileProvider;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.B0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C4609h0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 22\u00020\u0001:\u0003345B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\rJ\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001aJ'\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u001aR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00066"}, d2 = {"Lcom/apple/android/music/replay/ReplayViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "getDevToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payload", "callbackFn", "", "callBridgeReply", "(Ljava/lang/String;Ljava/lang/String;)V", "js", "getJSParameter", "(Ljava/lang/String;)Ljava/lang/String;", "url", "fetchPageData", "Lcom/apple/android/music/replay/ReplayViewModel$b;", "callback", "setCallbacks", "(Lcom/apple/android/music/replay/ReplayViewModel$b;)V", "close", "()V", "openURLInApp", "(Ljava/lang/String;)V", "openURLInBrowser", "base64String", "type", "shareFromWebView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "shareMetricsData", "LPj/h;", "_postJsChannel", "LPj/h;", "LPj/v;", "postJsChannel", "LPj/v;", "getPostJsChannel", "()LPj/v;", "Lcom/apple/android/music/replay/ReplayViewModel$b;", "devToken", "Ljava/lang/String;", "LB9/a;", "tokenProvider", "LB9/a;", "LNj/D;", "exceptionHandler", "LNj/D;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "c", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "ReplayViewModel";
    private final Pj.h<String> _postJsChannel;
    private b callback;
    private String devToken;
    private final D exceptionHandler;
    private final v<String> postJsChannel;
    private B9.a tokenProvider;

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void J(String str);

        void R(String str);

        void a();

        void s0(Bitmap bitmap);

        void w0(Uri uri);
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.apple.android.music.replay.ReplayViewModel$c[], still in use, count: 1, list:
      (r0v1 com.apple.android.music.replay.ReplayViewModel$c[]) from 0x001e: INVOKE (r0v1 com.apple.android.music.replay.ReplayViewModel$c[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:31)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        IMAGE(TtmlNode.TAG_IMAGE),
        VIDEO(MimeTypes.BASE_TYPE_VIDEO);

        private static final /* synthetic */ p169hi.a $ENTRIES;
        private final String value;

        static {
            $ENTRIES = C4609h0.e(cVarArr);
        }

        public c(String str) {
            super(str, i);
            this.value = str;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        public final String a() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replay.ReplayViewModel$callBridgeReply$1", f = "ReplayViewModel.kt", l = {BR.hideEllipse}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48364a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48366c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f48366c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayViewModel.this.new d(this.f48366c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48364a;
            if (i10 == 0) {
                r.b(obj);
                Pj.h hVar = ReplayViewModel.this._postJsChannel;
                this.f48364a = 1;
                if (hVar.I(this.f48366c, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.replay.ReplayViewModel$fetchPageData$1", f = "ReplayViewModel.kt", l = {54, 55}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48367a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f48370d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, String str2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f48369c = str;
            this.f48370d = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayViewModel.this.new e(this.f48369c, this.f48370d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
        
            if (r6 == r0) goto L19;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Exception {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f48367a
                com.apple.android.music.replay.ReplayViewModel r2 = com.apple.android.music.replay.ReplayViewModel.this
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r6)
                goto L3f
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)
                goto L2a
            L1e:
                p020ai.r.b(r6)
                r5.f48367a = r4
                java.lang.Object r6 = com.apple.android.music.replay.ReplayViewModel.access$getDevToken(r2, r5)
                if (r6 != r0) goto L2a
                goto L3e
            L2a:
                java.lang.String r6 = (java.lang.String) r6
                if (r6 != 0) goto L31
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L31:
                D1.v.e()
                r5.f48367a = r3
                java.lang.String r1 = r5.f48369c
                java.lang.Object r6 = Jb.b.a(r1, r6, r5)
                if (r6 != r0) goto L3f
            L3e:
                return r0
            L3f:
                java.lang.String r6 = (java.lang.String) r6
                java.lang.String r5 = r5.f48370d
                com.apple.android.music.replay.ReplayViewModel.access$callBridgeReply(r2, r6, r5)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.replay.ReplayViewModel.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replay.ReplayViewModel", f = "ReplayViewModel.kt", l = {68}, m = "getDevToken")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ReplayViewModel f48371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ReplayViewModel f48372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f48373c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48375e;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f48373c = obj;
            this.f48375e |= Integer.MIN_VALUE;
            return ReplayViewModel.this.getDevToken(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replay.ReplayViewModel$shareFromWebView$1", f = "ReplayViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class g extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f48376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f48377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ReplayViewModel f48378c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f48379d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, ReplayViewModel replayViewModel, String str3, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f48376a = str;
            this.f48377b = str2;
            this.f48378c = replayViewModel;
            this.f48379d = str3;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f48376a, this.f48377b, this.f48378c, this.f48379d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String str = this.f48376a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            try {
                boolean zEquals = str.equals(c.IMAGE.a());
                String str2 = this.f48377b;
                ReplayViewModel replayViewModel = this.f48378c;
                if (zEquals) {
                    byte[] bArrDecode = Base64.decode(str2, 0);
                    l.f(bArrDecode, "decode(...)");
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    l.f(bitmapDecodeByteArray, "decodeByteArray(...)");
                    b bVar = replayViewModel.callback;
                    if (bVar != null) {
                        bVar.s0(bitmapDecodeByteArray);
                    }
                } else if (str.equals(c.VIDEO.a())) {
                    byte[] bArrDecode2 = Base64.decode(str2, 0);
                    l.f(bArrDecode2, "decode(...)");
                    Context applicationContext = replayViewModel.getApplication().getApplicationContext();
                    File file = new File(applicationContext.getExternalCacheDir(), "REPLAY_SHARE_VIDEO_" + System.currentTimeMillis() + ".mp4");
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            fileOutputStream.write(bArrDecode2);
                            Unit unit = Unit.f62964a;
                            fileOutputStream.close();
                            Uri uriD = FileProvider.d(applicationContext, file, applicationContext.getPackageName() + ".provider");
                            b bVar2 = replayViewModel.callback;
                            if (bVar2 != null) {
                                l.d(uriD);
                                bVar2.w0(uriD);
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                Bd.c.g(fileOutputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (IOException e10) {
                        String unused = ReplayViewModel.TAG;
                        e10.getMessage();
                    }
                }
            } catch (IllegalArgumentException e11) {
                String unused2 = ReplayViewModel.TAG;
                e11.getMessage();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ReplayViewModel.TAG;
            th2.getStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayViewModel(Application application) {
        super(application);
        l.g(application, "application");
        Pj.c cVarA = k.a(Log.LOG_LEVEL_OFF, 6, null);
        this._postJsChannel = cVarA;
        this.postJsChannel = cVarA;
        this.tokenProvider = new B9.h();
        this.exceptionHandler = new h(D.a.f13561a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callBridgeReply(String payload, String callbackFn) {
        C1699g.c(c0.a(this), null, null, new d(C1344j.e("javascript:", callbackFn, "('", getJSParameter(payload), "');"), null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getDevToken(Continuation<? super String> continuation) {
        f fVar;
        ReplayViewModel replayViewModel;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f48375e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f48375e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objB = fVar.f48373c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f48375e;
        if (i11 == 0) {
            r.b(objB);
            if (this.devToken == null) {
                B9.a aVar2 = this.tokenProvider;
                fVar.f48371a = this;
                fVar.f48372b = this;
                fVar.f48375e = 1;
                objB = aVar2.b(fVar);
                if (objB == aVar) {
                    return aVar;
                }
                replayViewModel = this;
            }
            return this.devToken;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = fVar.f48372b;
        replayViewModel = fVar.f48371a;
        r.b(objB);
        this.devToken = A.b(objB, "Bearer ");
        this = replayViewModel;
        return this.devToken;
    }

    private final String getJSParameter(String js) {
        return w.B(w.B(js, "\\", "\\\\"), "'", "\\'");
    }

    public final void close() {
        b bVar = this.callback;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final void fetchPageData(String url, String callbackFn) {
        l.g(callbackFn, "callbackFn");
        if (url == null || url.length() == 0) {
            return;
        }
        C1699g.c(c0.a(this), this.exceptionHandler, null, new e(url, callbackFn, null), 2);
    }

    public final v<String> getPostJsChannel() {
        return this.postJsChannel;
    }

    public final void openURLInApp(String url) {
        l.g(url, "url");
        b bVar = this.callback;
        if (bVar != null) {
            bVar.J(url);
        }
    }

    public final void openURLInBrowser(String url) {
        l.g(url, "url");
        b bVar = this.callback;
        if (bVar != null) {
            bVar.R(url);
        }
    }

    public final void setCallbacks(b callback) {
        l.g(callback, "callback");
        this.callback = callback;
    }

    public final void shareFromWebView(String base64String, String type, String url) {
        l.g(base64String, "base64String");
        l.g(type, "type");
        C1699g.c(c0.a(this), null, null, new g(type, base64String, this, url, null), 3);
    }

    public final void shareMetricsData(String callbackFn) {
        l.g(callbackFn, "callbackFn");
        p437va.c cVar = new p437va.c();
        cVar.f77583a = String.valueOf(D1.v.e().a().dsid());
        cVar.f77585c = Boolean.valueOf(D1.v.e().a().isLoggedIn());
        Qb.a.f15781a.getClass();
        cVar.f77584b = Boolean.valueOf(Qb.a.j());
        cVar.f77586d = D1.v.e().d().countryCodeOrDefault();
        callBridgeReply(B0.v(cVar), callbackFn);
    }
}
