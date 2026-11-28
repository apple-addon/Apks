package com.apple.android.music.replay;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import androidx.core.content.FileProvider;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15483B0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p031B9.C0277h;
import p031B9.InterfaceC0270a;
import p035Bd.C0354c;
import p067D1.C0767v;
import p134G4.C1505A;
import p149Gj.C1732w;
import p195J3.C2505j;
import p203Jb.C2858b;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p334Pj.InterfaceC4696v;
import p347Qb.C4777a;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21237p;
import va.C23716c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 22\u00020\u0001:\u0003345B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\rJ\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001aJ'\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u001aR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00066"}, m26487d2 = {"Lcom/apple/android/music/replay/ReplayViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "getDevToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payload", "callbackFn", "", "callBridgeReply", "(Ljava/lang/String;Ljava/lang/String;)V", "js", "getJSParameter", "(Ljava/lang/String;)Ljava/lang/String;", "url", "fetchPageData", "Lcom/apple/android/music/replay/ReplayViewModel$b;", "callback", "setCallbacks", "(Lcom/apple/android/music/replay/ReplayViewModel$b;)V", "close", "()V", "openURLInApp", "(Ljava/lang/String;)V", "openURLInBrowser", "base64String", "type", "shareFromWebView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "shareMetricsData", "LPj/h;", "_postJsChannel", "LPj/h;", "LPj/v;", "postJsChannel", "LPj/v;", "getPostJsChannel", "()LPj/v;", "Lcom/apple/android/music/replay/ReplayViewModel$b;", "devToken", "Ljava/lang/String;", "LB9/a;", "tokenProvider", "LB9/a;", "LNj/D;", "exceptionHandler", "LNj/D;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "c", "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReplayViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "ReplayViewModel";
    private final InterfaceC4682h<String> _postJsChannel;
    private InterfaceC14447b callback;
    private String devToken;
    private final InterfaceC4046D exceptionHandler;
    private final InterfaceC4696v<String> postJsChannel;
    private InterfaceC0270a tokenProvider;

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC14447b {
        /* JADX INFO: renamed from: J */
        void mo18787J(String str);

        /* JADX INFO: renamed from: R */
        void mo18788R(String str);

        /* JADX INFO: renamed from: a */
        void mo18789a();

        /* JADX INFO: renamed from: s0 */
        void mo18793s0(Bitmap bitmap);

        /* JADX INFO: renamed from: w0 */
        void mo18794w0(Uri uri);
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
    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC14448c {
        IMAGE(TtmlNode.TAG_IMAGE),
        VIDEO(MimeTypes.BASE_TYPE_VIDEO);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private final String value;

        static {
            $ENTRIES = C17167h0.m21477e(enumC14448cArr);
        }

        public EnumC14448c(String str) {
            super(str, i);
            this.value = str;
        }

        public static EnumC14448c valueOf(String str) {
            return (EnumC14448c) Enum.valueOf(EnumC14448c.class, str);
        }

        public static EnumC14448c[] values() {
            return (EnumC14448c[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public final String m18796a() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replay.ReplayViewModel$callBridgeReply$1", m24904f = "ReplayViewModel.kt", m24905l = {C13449BR.hideEllipse}, m24906m = "invokeSuspend")
    public static final class C14449d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49722a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f49724c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14449d(String str, Continuation<? super C14449d> continuation) {
            super(2, continuation);
            this.f49724c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayViewModel.this.new C14449d(this.f49724c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14449d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49722a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = ReplayViewModel.this._postJsChannel;
                this.f49722a = 1;
                if (interfaceC4682h.mo6942I(this.f49724c, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replay.ReplayViewModel$fetchPageData$1", m24904f = "ReplayViewModel.kt", m24905l = {54, 55}, m24906m = "invokeSuspend")
    public static final class C14450e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49725a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f49727c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f49728d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14450e(String str, String str2, Continuation<? super C14450e> continuation) {
            super(2, continuation);
            this.f49727c = str;
            this.f49728d = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayViewModel.this.new C14450e(this.f49727c, this.f49728d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14450e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
        
            if (r6 == r0) goto L19;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49725a;
            ReplayViewModel replayViewModel = ReplayViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f49725a = 1;
                obj = replayViewModel.getDevToken(this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            replayViewModel.callBridgeReply((String) obj, this.f49728d);
            return Unit.f64582a;
            String str = (String) obj;
            if (str == null) {
                return Unit.f64582a;
            }
            C0767v.m1394e();
            this.f49725a = 2;
            obj = C2858b.m4703a(this.f49727c, str, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replay.ReplayViewModel", m24904f = "ReplayViewModel.kt", m24905l = {68}, m24906m = "getDevToken")
    public static final class C14451f extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public ReplayViewModel f49729a;

        /* JADX INFO: renamed from: b */
        public ReplayViewModel f49730b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f49731c;

        /* JADX INFO: renamed from: e */
        public int f49733e;

        public C14451f(Continuation<? super C14451f> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f49731c = obj;
            this.f49733e |= Integer.MIN_VALUE;
            return ReplayViewModel.this.getDevToken(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replay.ReplayViewModel$shareFromWebView$1", m24904f = "ReplayViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14452g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f49734a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f49735b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ReplayViewModel f49736c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f49737d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14452g(String str, String str2, ReplayViewModel replayViewModel, String str3, Continuation<? super C14452g> continuation) {
            super(2, continuation);
            this.f49734a = str;
            this.f49735b = str2;
            this.f49736c = replayViewModel;
            this.f49737d = str3;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14452g(this.f49734a, this.f49735b, this.f49736c, this.f49737d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14452g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String str = this.f49734a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            try {
                boolean zEquals = str.equals(EnumC14448c.IMAGE.m18796a());
                String str2 = this.f49735b;
                ReplayViewModel replayViewModel = this.f49736c;
                if (zEquals) {
                    byte[] bArrDecode = Base64.decode(str2, 0);
                    C19981l.m26524f(bArrDecode, "decode(...)");
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    C19981l.m26524f(bitmapDecodeByteArray, "decodeByteArray(...)");
                    InterfaceC14447b interfaceC14447b = replayViewModel.callback;
                    if (interfaceC14447b != null) {
                        interfaceC14447b.mo18793s0(bitmapDecodeByteArray);
                    }
                } else if (str.equals(EnumC14448c.VIDEO.m18796a())) {
                    byte[] bArrDecode2 = Base64.decode(str2, 0);
                    C19981l.m26524f(bArrDecode2, "decode(...)");
                    Context applicationContext = replayViewModel.getApplication().getApplicationContext();
                    File file = new File(applicationContext.getExternalCacheDir(), "REPLAY_SHARE_VIDEO_" + System.currentTimeMillis() + ".mp4");
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            fileOutputStream.write(bArrDecode2);
                            Unit unit = Unit.f64582a;
                            fileOutputStream.close();
                            Uri uriM11633d = FileProvider.m11633d(applicationContext, file, applicationContext.getPackageName() + ".provider");
                            InterfaceC14447b interfaceC14447b2 = replayViewModel.callback;
                            if (interfaceC14447b2 != null) {
                                C19981l.m26522d(uriM11633d);
                                interfaceC14447b2.mo18794w0(uriM11633d);
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                C0354c.m563g(fileOutputStream, th2);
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
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replay.ReplayViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14453h extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ReplayViewModel.TAG;
            th2.getStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        C4677c c4677cM6971a = C4685k.m6971a(Log.LOG_LEVEL_OFF, 6, null);
        this._postJsChannel = c4677cM6971a;
        this.postJsChannel = c4677cM6971a;
        this.tokenProvider = new C0277h();
        this.exceptionHandler = new C14453h(InterfaceC4046D.a.f13735a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callBridgeReply(String payload, String callbackFn) {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14449d(C2505j.m3999e("javascript:", callbackFn, "('", getJSParameter(payload), "');"), null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getDevToken(Continuation<? super String> continuation) {
        C14451f c14451f;
        ReplayViewModel replayViewModel;
        if (continuation instanceof C14451f) {
            c14451f = (C14451f) continuation;
            int i10 = c14451f.f49733e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14451f.f49733e = i10 - Integer.MIN_VALUE;
            } else {
                c14451f = new C14451f(continuation);
            }
        } else {
            c14451f = new C14451f(continuation);
        }
        Object objMo524b = c14451f.f49731c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14451f.f49733e;
        if (i11 == 0) {
            C8541r.m11034b(objMo524b);
            if (this.devToken == null) {
                InterfaceC0270a interfaceC0270a = this.tokenProvider;
                c14451f.f49729a = this;
                c14451f.f49730b = this;
                c14451f.f49733e = 1;
                objMo524b = interfaceC0270a.mo524b(c14451f);
                if (objMo524b == enumC18475a) {
                    return enumC18475a;
                }
                replayViewModel = this;
            }
            return this.devToken;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = c14451f.f49730b;
        replayViewModel = c14451f.f49729a;
        C8541r.m11034b(objMo524b);
        this.devToken = C1505A.m2595b(objMo524b, "Bearer ");
        this = replayViewModel;
        return this.devToken;
    }

    private final String getJSParameter(String js) {
        return C1732w.m2970B(C1732w.m2970B(js, "\\", "\\\\"), "'", "\\'");
    }

    public final void close() {
        InterfaceC14447b interfaceC14447b = this.callback;
        if (interfaceC14447b != null) {
            interfaceC14447b.mo18789a();
        }
    }

    public final void fetchPageData(String url, String callbackFn) {
        C19981l.m26525g(callbackFn, "callbackFn");
        if (url == null || url.length() == 0) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(this), this.exceptionHandler, null, new C14450e(url, callbackFn, null), 2);
    }

    public final InterfaceC4696v<String> getPostJsChannel() {
        return this.postJsChannel;
    }

    public final void openURLInApp(String url) {
        C19981l.m26525g(url, "url");
        InterfaceC14447b interfaceC14447b = this.callback;
        if (interfaceC14447b != null) {
            interfaceC14447b.mo18787J(url);
        }
    }

    public final void openURLInBrowser(String url) {
        C19981l.m26525g(url, "url");
        InterfaceC14447b interfaceC14447b = this.callback;
        if (interfaceC14447b != null) {
            interfaceC14447b.mo18788R(url);
        }
    }

    public final void setCallbacks(InterfaceC14447b callback) {
        C19981l.m26525g(callback, "callback");
        this.callback = callback;
    }

    public final void shareFromWebView(String base64String, String type, String url) {
        C19981l.m26525g(base64String, "base64String");
        C19981l.m26525g(type, "type");
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14452g(type, base64String, this, url, null), 3);
    }

    public final void shareMetricsData(String callbackFn) {
        C19981l.m26525g(callbackFn, "callbackFn");
        C23716c c23716c = new C23716c();
        c23716c.f79342a = String.valueOf(C0767v.m1394e().m26791a().dsid());
        c23716c.f79344c = Boolean.valueOf(C0767v.m1394e().m26791a().isLoggedIn());
        C4777a.f15977a.getClass();
        c23716c.f79343b = Boolean.valueOf(C4777a.m7056j());
        c23716c.f79345d = C0767v.m1394e().m26792d().countryCodeOrDefault();
        callBridgeReply(C15483B0.m19291v(c23716c), callbackFn);
    }
}
